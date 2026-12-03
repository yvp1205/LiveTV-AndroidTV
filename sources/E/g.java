package E;

import T.L;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class g implements o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ArrayDeque f494g = new ArrayDeque();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f495h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodec f496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HandlerThread f497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference f499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final L f500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f501f;

    public g(MediaCodec mediaCodec, HandlerThread handlerThread) {
        L l2 = new L();
        this.f496a = mediaCodec;
        this.f497b = handlerThread;
        this.f500e = l2;
        this.f499d = new AtomicReference();
    }

    public static f e() {
        ArrayDeque arrayDeque = f494g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new f();
                }
                return (f) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // E.o
    public final void a(Bundle bundle) {
        d();
        e eVar = this.f498c;
        int i2 = p044r.w.f4543a;
        eVar.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // E.o
    public final void b(int i2, p050u.b bVar, long j2, int i3) {
        d();
        f fVarE = e();
        fVarE.f489a = i2;
        fVarE.f490b = 0;
        fVarE.f492d = j2;
        fVarE.f493e = i3;
        MediaCodec.CryptoInfo cryptoInfo = fVarE.f491c;
        cryptoInfo.numSubSamples = bVar.f4868f;
        int[] iArr = bVar.f4866d;
        int[] iArrCopyOf = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArrCopyOf == null || iArrCopyOf.length < iArr.length) {
                iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArrCopyOf, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArrCopyOf;
        int[] iArr2 = bVar.f4867e;
        int[] iArrCopyOf2 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr2 != null) {
            if (iArrCopyOf2 == null || iArrCopyOf2.length < iArr2.length) {
                iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
            } else {
                System.arraycopy(iArr2, 0, iArrCopyOf2, 0, iArr2.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArrCopyOf2;
        byte[] bArr = bVar.f4864b;
        byte[] bArrCopyOf = cryptoInfo.key;
        if (bArr != null) {
            if (bArrCopyOf == null || bArrCopyOf.length < bArr.length) {
                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArrCopyOf, 0, bArr.length);
            }
        }
        bArrCopyOf.getClass();
        cryptoInfo.key = bArrCopyOf;
        byte[] bArr2 = bVar.f4863a;
        byte[] bArrCopyOf2 = cryptoInfo.iv;
        if (bArr2 != null) {
            if (bArrCopyOf2 == null || bArrCopyOf2.length < bArr2.length) {
                bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
            } else {
                System.arraycopy(bArr2, 0, bArrCopyOf2, 0, bArr2.length);
            }
        }
        bArrCopyOf2.getClass();
        cryptoInfo.iv = bArrCopyOf2;
        cryptoInfo.mode = bVar.f4865c;
        if (p044r.w.f4543a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(bVar.f4869g, bVar.f4870h));
        }
        this.f498c.obtainMessage(2, fVarE).sendToTarget();
    }

    @Override // E.o
    public final void c(int i2, int i3, long j2, int i4) {
        d();
        f fVarE = e();
        fVarE.f489a = i2;
        fVarE.f490b = i3;
        fVarE.f492d = j2;
        fVarE.f493e = i4;
        e eVar = this.f498c;
        int i5 = p044r.w.f4543a;
        eVar.obtainMessage(1, fVarE).sendToTarget();
    }

    @Override // E.o
    public final void d() {
        RuntimeException runtimeException = (RuntimeException) this.f499d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // E.o
    public final void flush() {
        if (this.f501f) {
            try {
                e eVar = this.f498c;
                eVar.getClass();
                eVar.removeCallbacksAndMessages(null);
                L l2 = this.f500e;
                synchronized (l2) {
                    l2.f2293a = false;
                }
                e eVar2 = this.f498c;
                eVar2.getClass();
                eVar2.obtainMessage(3).sendToTarget();
                synchronized (l2) {
                    while (!l2.f2293a) {
                        l2.wait();
                    }
                }
            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e2);
            }
        }
    }

    @Override // E.o
    public final void shutdown() {
        if (this.f501f) {
            flush();
            this.f497b.quit();
        }
        this.f501f = false;
    }

    @Override // E.o
    public final void start() {
        if (this.f501f) {
            return;
        }
        HandlerThread handlerThread = this.f497b;
        handlerThread.start();
        this.f498c = new e(this, handlerThread.getLooper());
        this.f501f = true;
    }
}
