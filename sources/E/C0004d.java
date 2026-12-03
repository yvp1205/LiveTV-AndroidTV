package E;

import android.app.Activity;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import android.view.Window;
import java.nio.ByteBuffer;
import java.util.HashSet;
import p001a1.AbstractActivityC0114e;

/* JADX INFO: renamed from: E.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0004d implements n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f483j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f484k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f485l;
    public final Object m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f486n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Object f487o;

    public C0004d(AbstractActivityC0114e abstractActivityC0114e, C.d dVar, AbstractActivityC0114e abstractActivityC0114e2) {
        this.f484k = false;
        io.flutter.plugin.platform.n nVar = new io.flutter.plugin.platform.n(this, 1);
        this.f485l = abstractActivityC0114e;
        this.m = dVar;
        dVar.f276l = nVar;
        this.f486n = abstractActivityC0114e2;
        this.f483j = 1280;
    }

    public static void g(C0004d c0004d, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i2) {
        C.p pVar;
        LoudnessCodecController loudnessCodecController;
        h hVar = (h) c0004d.m;
        MediaCodec mediaCodec = (MediaCodec) c0004d.f485l;
        HandlerThread handlerThread = hVar.f503b;
        p044r.k.g(hVar.f504c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        mediaCodec.setCallback(hVar, handler);
        hVar.f504c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i2);
        Trace.endSection();
        ((o) c0004d.f486n).start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (p044r.w.f4543a >= 35 && (pVar = (C.p) c0004d.f487o) != null && ((loudnessCodecController = (LoudnessCodecController) pVar.f340l) == null || loudnessCodecController.addMediaCodec(mediaCodec))) {
            p044r.k.g(((HashSet) pVar.f338j).add(mediaCodec));
        }
        c0004d.f483j = 1;
    }

    public static String h(String str, int i2) {
        StringBuilder sb = new StringBuilder(str);
        if (i2 == 1) {
            sb.append("Audio");
        } else if (i2 == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i2);
            sb.append(")");
        }
        return sb.toString();
    }

    @Override // E.n
    public ByteBuffer A(int i2) {
        return ((MediaCodec) this.f485l).getInputBuffer(i2);
    }

    @Override // E.n
    public void B(Surface surface) {
        ((MediaCodec) this.f485l).setOutputSurface(surface);
    }

    @Override // E.n
    public ByteBuffer D(int i2) {
        return ((MediaCodec) this.f485l).getOutputBuffer(i2);
    }

    @Override // E.n
    public int H() {
        ((o) this.f486n).d();
        h hVar = (h) this.m;
        synchronized (hVar.f502a) {
            try {
                IllegalStateException illegalStateException = hVar.f514n;
                if (illegalStateException != null) {
                    hVar.f514n = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = hVar.f511j;
                if (codecException != null) {
                    hVar.f511j = null;
                    throw codecException;
                }
                MediaCodec.CryptoException cryptoException = hVar.f512k;
                if (cryptoException != null) {
                    hVar.f512k = null;
                    throw cryptoException;
                }
                int i2 = -1;
                if (hVar.f513l > 0 || hVar.m) {
                    return -1;
                }
                p010e.f fVar = hVar.f505d;
                int i3 = fVar.f2873a;
                int i4 = fVar.f2874b;
                if (!(i3 == i4)) {
                    if (i3 == i4) {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                    i2 = ((int[]) fVar.f2876d)[i3];
                    fVar.f2873a = (i3 + 1) & fVar.f2875c;
                }
                return i2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // E.n
    public void a(Bundle bundle) {
        ((o) this.f486n).a(bundle);
    }

    @Override // E.n
    public void b(int i2, p050u.b bVar, long j2, int i3) {
        ((o) this.f486n).b(i2, bVar, j2, i3);
    }

    @Override // E.n
    public void c(int i2, int i3, long j2, int i4) {
        ((o) this.f486n).c(i2, i3, j2, i4);
    }

    @Override // E.n
    public int d(MediaCodec.BufferInfo bufferInfo) {
        ((o) this.f486n).d();
        h hVar = (h) this.m;
        synchronized (hVar.f502a) {
            try {
                IllegalStateException illegalStateException = hVar.f514n;
                if (illegalStateException != null) {
                    hVar.f514n = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = hVar.f511j;
                if (codecException != null) {
                    hVar.f511j = null;
                    throw codecException;
                }
                MediaCodec.CryptoException cryptoException = hVar.f512k;
                if (cryptoException != null) {
                    hVar.f512k = null;
                    throw cryptoException;
                }
                if (hVar.f513l > 0 || hVar.m) {
                    return -1;
                }
                p010e.f fVar = hVar.f506e;
                int i2 = fVar.f2873a;
                int i3 = fVar.f2874b;
                if (i2 == i3) {
                    return -1;
                }
                if (i2 == i3) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                int i4 = ((int[]) fVar.f2876d)[i2];
                fVar.f2873a = fVar.f2875c & (i2 + 1);
                if (i4 >= 0) {
                    p044r.k.h(hVar.f509h);
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) hVar.f507f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i4 == -2) {
                    hVar.f509h = (MediaFormat) hVar.f508g.remove();
                }
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // E.n
    public void e(long j2, int i2) {
        ((MediaCodec) this.f485l).releaseOutputBuffer(i2, j2);
    }

    @Override // E.n
    public void f(int i2) {
        ((MediaCodec) this.f485l).releaseOutputBuffer(i2, false);
    }

    @Override // E.n
    public void flush() {
        ((o) this.f486n).flush();
        ((MediaCodec) this.f485l).flush();
        h hVar = (h) this.m;
        synchronized (hVar.f502a) {
            hVar.f513l++;
            Handler handler = hVar.f504c;
            int i2 = p044r.w.f4543a;
            handler.post(new B.r(hVar, 1));
        }
        ((MediaCodec) this.f485l).start();
    }

    public void i(p028k1.e eVar) {
        p012e1.d sVar;
        Window window = ((Activity) this.f485l).getWindow();
        window.getDecorView();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            sVar = new p029l.u(window);
        } else {
            sVar = i2 >= 26 ? new p029l.s(window) : new p029l.r(window);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 30) {
            window.addFlags(Integer.MIN_VALUE);
            window.clearFlags(201326592);
        }
        int i4 = eVar.f3432b;
        if (i4 != 0) {
            int iA = C0.c.a(i4);
            if (iA == 0) {
                sVar.F(false);
            } else if (iA == 1) {
                sVar.F(true);
            }
        }
        Integer num = eVar.f3431a;
        if (num != null && i3 < 35) {
            window.setStatusBarColor(num.intValue());
        }
        Boolean bool = eVar.f3433c;
        if (bool != null && i3 >= 29) {
            window.setStatusBarContrastEnforced(bool.booleanValue());
        }
        if (i3 >= 26) {
            int i5 = eVar.f3435e;
            if (i5 != 0) {
                int iA2 = C0.c.a(i5);
                if (iA2 == 0) {
                    sVar.E(false);
                } else if (iA2 == 1) {
                    sVar.E(true);
                }
            }
            Integer num2 = eVar.f3434d;
            if (num2 != null && i3 < 35) {
                window.setNavigationBarColor(num2.intValue());
            }
        }
        Integer num3 = eVar.f3436f;
        if (num3 != null && i3 >= 28 && i3 < 35) {
            window.setNavigationBarDividerColor(num3.intValue());
        }
        Boolean bool2 = eVar.f3437g;
        if (bool2 != null && i3 >= 29) {
            window.setNavigationBarContrastEnforced(bool2.booleanValue());
        }
        this.f487o = eVar;
    }

    public void j() {
        Activity activity = (Activity) this.f485l;
        if (this.f484k) {
            activity.getWindow().getDecorView().setSystemUiVisibility(0);
            p012e1.d.G(activity.getWindow(), false);
        } else {
            activity.getWindow().getDecorView().setSystemUiVisibility(this.f483j);
        }
        p028k1.e eVar = (p028k1.e) this.f487o;
        if (eVar != null) {
            i(eVar);
        }
    }

    @Override // E.n
    public void p(int i2) {
        ((MediaCodec) this.f485l).setVideoScalingMode(i2);
    }

    @Override // E.n
    public void release() {
        C.p pVar;
        C.p pVar2;
        try {
            if (this.f483j == 1) {
                ((o) this.f486n).shutdown();
                h hVar = (h) this.m;
                synchronized (hVar.f502a) {
                    hVar.m = true;
                    hVar.f503b.quit();
                    hVar.a();
                }
            }
            this.f483j = 2;
            if (this.f484k) {
                return;
            }
            try {
                int i2 = p044r.w.f4543a;
                if (i2 >= 30 && i2 < 33) {
                    ((MediaCodec) this.f485l).stop();
                }
            } finally {
                if (p044r.w.f4543a >= 35 && (pVar2 = (C.p) this.f487o) != null) {
                    pVar2.u((MediaCodec) this.f485l);
                }
                ((MediaCodec) this.f485l).release();
                this.f484k = true;
            }
        } catch (Throwable th) {
            if (!this.f484k) {
                try {
                    int i3 = p044r.w.f4543a;
                    if (i3 >= 30 && i3 < 33) {
                        ((MediaCodec) this.f485l).stop();
                    }
                } finally {
                    if (p044r.w.f4543a >= 35 && (pVar = (C.p) this.f487o) != null) {
                        pVar.u((MediaCodec) this.f485l);
                    }
                    ((MediaCodec) this.f485l).release();
                    this.f484k = true;
                }
            }
            throw th;
        }
    }

    @Override // E.n
    public boolean u(A.c cVar) {
        h hVar = (h) this.m;
        synchronized (hVar.f502a) {
            hVar.f515o = cVar;
        }
        return true;
    }

    @Override // E.n
    public void w(R.f fVar, Handler handler) {
        ((MediaCodec) this.f485l).setOnFrameRenderedListener(new C0002b(this, fVar, 0), handler);
    }

    @Override // E.n
    public MediaFormat x() {
        MediaFormat mediaFormat;
        h hVar = (h) this.m;
        synchronized (hVar.f502a) {
            try {
                mediaFormat = hVar.f509h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    @Override // E.n
    public void z() {
        ((MediaCodec) this.f485l).detachOutputSurface();
    }

    public C0004d(MediaCodec mediaCodec, HandlerThread handlerThread, o oVar, C.p pVar) {
        this.f485l = mediaCodec;
        this.m = new h(handlerThread);
        this.f486n = oVar;
        this.f487o = pVar;
        this.f483j = 0;
    }
}
