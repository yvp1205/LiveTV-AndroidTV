package L;

import T.C0109l;
import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class P implements P.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Uri f1221j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p048t.y f1222k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C.p f1223l;
    public final U m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final T.L f1224n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile boolean f1226p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f1228r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p048t.k f1229s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public T.I f1230t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1231u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ U f1232v;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final T.s f1225o = new T.s();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1227q = true;

    public P(U u2, Uri uri, p048t.h hVar, C.p pVar, U u3, T.L l2) {
        this.f1232v = u2;
        this.f1221j = uri;
        this.f1222k = new p048t.y(hVar);
        this.f1223l = pVar;
        this.m = u3;
        this.f1224n = l2;
        C0064u.f1436b.getAndIncrement();
        this.f1229s = a(0L);
    }

    public final p048t.k a(long j2) {
        Map map = Collections.EMPTY_MAP;
        Map map2 = U.f1240Y;
        Uri uri = this.f1221j;
        p044r.k.i(uri, "The uri must be set.");
        return new p048t.k(uri, 1, null, map2, j2, -1L, null, 6);
    }

    @Override // P.l
    public final void d() {
        p048t.h c0063t;
        T.o oVar;
        int i2;
        int i3 = 0;
        while (i3 == 0 && !this.f1226p) {
            try {
                long j2 = this.f1225o.f2383a;
                p048t.k kVarA = a(j2);
                this.f1229s = kVarA;
                long jC = this.f1222k.c(kVarA);
                if (this.f1226p) {
                    if (i3 != 1 && this.f1223l.m() != -1) {
                        this.f1225o.f2383a = this.f1223l.m();
                    }
                    p012e1.d.i(this.f1222k);
                    return;
                }
                if (jC != -1) {
                    jC += j2;
                    U u2 = this.f1232v;
                    u2.f1280z.post(new N(u2, 0));
                }
                long j3 = jC;
                this.f1232v.f1243B = p017g0.b.d(this.f1222k.f4851j.l());
                p048t.y yVar = this.f1222k;
                p017g0.b bVar = this.f1232v.f1243B;
                if (bVar == null || (i2 = bVar.f2939o) == -1) {
                    c0063t = yVar;
                } else {
                    c0063t = new C0063t(yVar, i2, this);
                    T.I iB = this.f1232v.B(new S(0, true));
                    this.f1230t = iB;
                    iB.a(U.f1241Z);
                }
                this.f1223l.p(c0063t, this.f1221j, this.f1222k.f4851j.l(), j2, j3, this.m);
                if (this.f1232v.f1243B != null && (oVar = (T.o) this.f1223l.f339k) != null && (oVar instanceof p032m0.d)) {
                    ((p032m0.d) oVar).f3704r = true;
                }
                if (this.f1227q) {
                    C.p pVar = this.f1223l;
                    long j4 = this.f1228r;
                    T.o oVar2 = (T.o) pVar.f339k;
                    oVar2.getClass();
                    oVar2.a(j2, j4);
                    this.f1227q = false;
                }
                while (i3 == 0 && !this.f1226p) {
                    try {
                        T.L l2 = this.f1224n;
                        synchronized (l2) {
                            while (!l2.f2293a) {
                                try {
                                    l2.wait();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        C.p pVar2 = this.f1223l;
                        T.s sVar = this.f1225o;
                        T.o oVar3 = (T.o) pVar2.f339k;
                        oVar3.getClass();
                        C0109l c0109l = (C0109l) pVar2.f340l;
                        c0109l.getClass();
                        i3 = oVar3.i(c0109l, sVar);
                        long jM = this.f1223l.m();
                        if (jM > this.f1232v.f1272r + j2) {
                            T.L l3 = this.f1224n;
                            synchronized (l3) {
                                l3.f2293a = false;
                            }
                            U u3 = this.f1232v;
                            u3.f1280z.post(u3.f1279y);
                            j2 = jM;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (i3 == 1) {
                    i3 = 0;
                } else if (this.f1223l.m() != -1) {
                    this.f1225o.f2383a = this.f1223l.m();
                }
                p012e1.d.i(this.f1222k);
            } catch (Throwable th2) {
                if (i3 != 1 && this.f1223l.m() != -1) {
                    this.f1225o.f2383a = this.f1223l.m();
                }
                p012e1.d.i(this.f1222k);
                throw th2;
            }
        }
    }

    @Override // P.l
    public final void w() {
        this.f1226p = true;
    }
}
