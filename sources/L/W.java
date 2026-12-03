package L;

import android.net.Uri;
import android.os.Looper;
import p037o.C0141t;
import p037o.C0144w;

/* JADX INFO: loaded from: classes.dex */
public final class W extends AbstractC0045a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public p048t.z f1286A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public C0144w f1287B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p048t.g f1288q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final E.w f1289r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final A.j f1290s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final B.k f1291t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f1292u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f1293v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1294w = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f1295x = -9223372036854775807L;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1296y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1297z;

    public W(C0144w c0144w, p048t.g gVar, E.w wVar, A.j jVar, B.k kVar, int i2, boolean z2) {
        this.f1287B = c0144w;
        this.f1288q = gVar;
        this.f1289r = wVar;
        this.f1290s = jVar;
        this.f1291t = kVar;
        this.f1292u = i2;
        this.f1293v = z2;
    }

    @Override // L.AbstractC0045a
    public final A b(C c2, P.e eVar, long j2) {
        p048t.h hVarE = this.f1288q.e();
        p048t.z zVar = this.f1286A;
        if (zVar != null) {
            hVarE.p(zVar);
        }
        C0141t c0141t = i().f4172b;
        c0141t.getClass();
        Uri uri = c0141t.f4165a;
        p044r.k.h(this.f1315p);
        T.r rVar = (T.r) this.f1289r.f606k;
        C.p pVar = new C.p();
        pVar.f338j = rVar;
        return new U(uri, hVarE, pVar, this.f1290s, new A.f(this.m.f6c, 0, c2), this.f1291t, a(c2), this, eVar, this.f1292u, this.f1293v, p044r.w.J(c0141t.f4169e), null);
    }

    @Override // L.AbstractC0045a
    public final synchronized C0144w i() {
        return this.f1287B;
    }

    @Override // L.AbstractC0045a
    public final void o(p048t.z zVar) {
        this.f1286A = zVar;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        w.j jVar = this.f1315p;
        p044r.k.h(jVar);
        A.j jVar2 = this.f1290s;
        jVar2.c(looperMyLooper, jVar);
        jVar2.b();
        w();
    }

    @Override // L.AbstractC0045a
    public final void q(A a2) {
        U u2 = (U) a2;
        if (u2.f1247F) {
            for (b0 b0Var : u2.f1244C) {
                b0Var.g();
                A.c cVar = b0Var.f1330h;
                if (cVar != null) {
                    cVar.J(b0Var.f1327e);
                    b0Var.f1330h = null;
                    b0Var.f1329g = null;
                }
            }
        }
        u2.f1275u.e(u2);
        u2.f1280z.removeCallbacksAndMessages(null);
        u2.f1242A = null;
        u2.f1264X = true;
    }

    @Override // L.AbstractC0045a
    public final void s() {
        this.f1290s.release();
    }

    @Override // L.AbstractC0045a
    public final synchronized void v(C0144w c0144w) {
        this.f1287B = c0144w;
    }

    public final void w() {
        p037o.O g0Var = new g0(this.f1295x, this.f1296y, this.f1297z, i());
        if (this.f1294w) {
            g0Var = new H.w(g0Var, 1);
        }
        p(g0Var);
    }

    public final void x(long j2, boolean z2, boolean z3) {
        if (j2 == -9223372036854775807L) {
            j2 = this.f1295x;
        }
        if (!this.f1294w && this.f1295x == j2 && this.f1296y == z2 && this.f1297z == z3) {
            return;
        }
        this.f1295x = j2;
        this.f1296y = z2;
        this.f1297z = z3;
        this.f1294w = false;
        w();
    }

    @Override // L.AbstractC0045a
    public final void k() {
    }
}
