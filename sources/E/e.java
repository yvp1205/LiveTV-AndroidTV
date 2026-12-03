package E;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class e extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f488a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, Looper looper) {
        super(looper);
        this.f488a = gVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        g gVar = this.f488a;
        int i2 = message.what;
        f fVar = null;
        if (i2 == 1) {
            f fVar2 = (f) message.obj;
            try {
                gVar.f496a.queueInputBuffer(fVar2.f489a, 0, fVar2.f490b, fVar2.f492d, fVar2.f493e);
            } catch (RuntimeException e2) {
                AtomicReference atomicReference = gVar.f499d;
                while (!atomicReference.compareAndSet(null, e2) && atomicReference.get() == null) {
                }
            }
            fVar = fVar2;
        } else if (i2 == 2) {
            f fVar3 = (f) message.obj;
            int i3 = fVar3.f489a;
            MediaCodec.CryptoInfo cryptoInfo = fVar3.f491c;
            long j2 = fVar3.f492d;
            int i4 = fVar3.f493e;
            try {
                synchronized (g.f495h) {
                    try {
                        gVar.f496a.queueSecureInputBuffer(i3, 0, cryptoInfo, j2, i4);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (RuntimeException e3) {
                AtomicReference atomicReference2 = gVar.f499d;
                while (!atomicReference2.compareAndSet(null, e3) && atomicReference2.get() == null) {
                }
            }
            fVar = fVar3;
        } else if (i2 == 3) {
            gVar.f500e.a();
        } else if (i2 != 4) {
            AtomicReference atomicReference3 = gVar.f499d;
            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(message.what));
            while (!atomicReference3.compareAndSet(null, illegalStateException) && atomicReference3.get() == null) {
            }
        } else {
            try {
                gVar.f496a.setParameters((Bundle) message.obj);
            } catch (RuntimeException e4) {
                AtomicReference atomicReference4 = gVar.f499d;
                while (!atomicReference4.compareAndSet(null, e4) && atomicReference4.get() == null) {
                }
            }
        }
        if (fVar != null) {
            ArrayDeque arrayDeque = g.f494g;
            synchronized (arrayDeque) {
                arrayDeque.add(fVar);
            }
        }
    }
}
