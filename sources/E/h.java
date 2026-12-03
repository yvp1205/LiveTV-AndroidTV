package E;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import p052v.E;

/* JADX INFO: loaded from: classes.dex */
public final class h extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HandlerThread f503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f504c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MediaFormat f509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MediaFormat f510i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public MediaCodec.CodecException f511j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public MediaCodec.CryptoException f512k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f513l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public IllegalStateException f514n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public A.c f515o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f502a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p010e.f f505d = new p010e.f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p010e.f f506e = new p010e.f();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayDeque f507f = new ArrayDeque();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayDeque f508g = new ArrayDeque();

    public h(HandlerThread handlerThread) {
        this.f503b = handlerThread;
    }

    public final void a() {
        ArrayDeque arrayDeque = this.f508g;
        if (!arrayDeque.isEmpty()) {
            this.f510i = (MediaFormat) arrayDeque.getLast();
        }
        p010e.f fVar = this.f505d;
        fVar.f2874b = fVar.f2873a;
        p010e.f fVar2 = this.f506e;
        fVar2.f2874b = fVar2.f2873a;
        this.f507f.clear();
        arrayDeque.clear();
    }

    @Override // android.media.MediaCodec.Callback
    public final void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f502a) {
            this.f512k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f502a) {
            this.f511j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i2) {
        E e2;
        synchronized (this.f502a) {
            this.f505d.a(i2);
            A.c cVar = this.f515o;
            if (cVar != null && (e2 = ((v) cVar.f1k).f570O) != null) {
                e2.a();
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i2, MediaCodec.BufferInfo bufferInfo) {
        E e2;
        synchronized (this.f502a) {
            try {
                MediaFormat mediaFormat = this.f510i;
                if (mediaFormat != null) {
                    this.f506e.a(-2);
                    this.f508g.add(mediaFormat);
                    this.f510i = null;
                }
                this.f506e.a(i2);
                this.f507f.add(bufferInfo);
                A.c cVar = this.f515o;
                if (cVar != null && (e2 = ((v) cVar.f1k).f570O) != null) {
                    e2.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f502a) {
            this.f506e.a(-2);
            this.f508g.add(mediaFormat);
            this.f510i = null;
        }
    }
}
