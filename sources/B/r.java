package B;

import android.os.HandlerThread;
import p052v.C0161m;
import p052v.J;
import p052v.e0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f175j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f176k;

    public /* synthetic */ r(Object obj, int i2) {
        this.f175j = i2;
        this.f176k = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f175j) {
            case 0:
                ((A.c) this.f176k).H();
                return;
            case 1:
                E.h hVar = (E.h) this.f176k;
                synchronized (hVar.f502a) {
                    try {
                        if (hVar.m) {
                            return;
                        }
                        long j2 = hVar.f513l - 1;
                        hVar.f513l = j2;
                        if (j2 > 0) {
                            return;
                        }
                        if (j2 >= 0) {
                            hVar.a();
                            return;
                        }
                        IllegalStateException illegalStateException = new IllegalStateException();
                        synchronized (hVar.f502a) {
                            hVar.f514n = illegalStateException;
                            break;
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 2:
                ((HandlerThread) this.f176k).quit();
                return;
            case 3:
                ((J.d) this.f176k).x();
                return;
            case 4:
                ((R.p) this.f176k).m--;
                return;
            case 5:
                androidx.lifecycle.m mVar = (androidx.lifecycle.m) this.f176k;
                androidx.lifecycle.j jVar = mVar.f2708f;
                if (mVar.f2704b == 0) {
                    mVar.f2705c = true;
                    jVar.a(androidx.lifecycle.d.ON_PAUSE);
                }
                if (mVar.f2703a == 0 && mVar.f2705c) {
                    jVar.a(androidx.lifecycle.d.ON_STOP);
                    mVar.f2706d = true;
                    return;
                }
                return;
            case 6:
                ((p015f1.a) this.f176k).f2921b.f2929f.prefetchDefaultFontManager();
                return;
            case 7:
                ((io.flutter.plugin.platform.r) this.f176k).d(false);
                return;
            case 8:
                e0 e0Var = (e0) this.f176k;
                try {
                    synchronized (e0Var) {
                    }
                    try {
                        e0Var.f5165a.b(e0Var.f5168d, e0Var.f5169e);
                        return;
                    } finally {
                        e0Var.b(true);
                    }
                } catch (C0161m e2) {
                    p044r.k.l("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
                    throw new RuntimeException(e2);
                }
            case 9:
                w.c cVar = (w.c) this.f176k;
                cVar.J(cVar.E(), 1028, new w.b(6));
                cVar.f5324f.d();
                return;
            default:
                p055x.v vVar = (p055x.v) this.f176k;
                if (vVar.f5610h0 >= 300000) {
                    ((p055x.y) vVar.f5620r.f5631j).f5643X0 = true;
                    vVar.f5610h0 = 0L;
                    return;
                }
                return;
        }
    }

    public /* synthetic */ r(J j2, e0 e0Var) {
        this.f175j = 8;
        this.f176k = e0Var;
    }
}
