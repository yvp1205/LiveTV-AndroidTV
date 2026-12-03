package L;

import android.util.Pair;
import p037o.C0144w;

/* JADX INFO: renamed from: L.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0068y extends l0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f1448A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f1449B;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f1450u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final p037o.N f1451v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final p037o.M f1452w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public C0066w f1453x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C0065v f1454y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1455z;

    public C0068y(AbstractC0045a abstractC0045a, boolean z2) {
        super(abstractC0045a);
        this.f1450u = z2 && abstractC0045a.j();
        this.f1451v = new p037o.N();
        this.f1452w = new p037o.M();
        p037o.O oH = abstractC0045a.h();
        if (oH == null) {
            this.f1453x = new C0066w(new C0067x(abstractC0045a.i()), p037o.N.f3975q, C0066w.f1444e);
        } else {
            this.f1453x = new C0066w(oH, null, null);
            this.f1449B = true;
        }
    }

    @Override // L.l0
    public final C B(C c2) {
        Object obj = c2.f1180a;
        Object obj2 = this.f1453x.f1446d;
        if (obj2 != null && obj2.equals(obj)) {
            obj = C0066w.f1444e;
        }
        return c2.a(obj);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // L.l0
    public final void C(p037o.O o2) {
        long j2;
        C0066w c0066w;
        C cA;
        C0066w c0066w2;
        if (this.f1448A) {
            C0066w c0066w3 = this.f1453x;
            this.f1453x = new C0066w(o2, c0066w3.f1445c, c0066w3.f1446d);
            C0065v c0065v = this.f1454y;
            if (c0065v != null) {
                G(c0065v.f1443p);
            }
        } else {
            if (!o2.p()) {
                p037o.N n2 = this.f1451v;
                o2.n(0, n2);
                long j3 = n2.f3988l;
                Object obj = n2.f3977a;
                C0065v c0065v2 = this.f1454y;
                if (c0065v2 != null) {
                    long j4 = c0065v2.f1439k;
                    C0066w c0066w4 = this.f1453x;
                    Object obj2 = c0065v2.f1438j.f1180a;
                    p037o.M m = this.f1452w;
                    c0066w4.g(obj2, m);
                    long j5 = m.f3972e + j4;
                    this.f1453x.m(0, n2, 0L);
                    if (j5 != n2.f3988l) {
                        j2 = j5;
                    } else {
                        j2 = j3;
                    }
                } else {
                    j2 = j3;
                }
                Pair pairI = o2.i(this.f1451v, this.f1452w, 0, j2);
                Object obj3 = pairI.first;
                long jLongValue = ((Long) pairI.second).longValue();
                if (this.f1449B) {
                    C0066w c0066w5 = this.f1453x;
                    c0066w = new C0066w(o2, c0066w5.f1445c, c0066w5.f1446d);
                } else {
                    c0066w = new C0066w(o2, obj, obj3);
                }
                this.f1453x = c0066w;
                C0065v c0065v3 = this.f1454y;
                if (c0065v3 != null && G(jLongValue)) {
                    C c2 = c0065v3.f1438j;
                    Object obj4 = c2.f1180a;
                    if (this.f1453x.f1446d != null && obj4.equals(C0066w.f1444e)) {
                        obj4 = this.f1453x.f1446d;
                    }
                    cA = c2.a(obj4);
                }
                this.f1449B = true;
                this.f1448A = true;
                p(this.f1453x);
                if (cA != null) {
                    C0065v c0065v4 = this.f1454y;
                    c0065v4.getClass();
                    c0065v4.c(cA);
                }
            }
            if (this.f1449B) {
                C0066w c0066w6 = this.f1453x;
                c0066w2 = new C0066w(o2, c0066w6.f1445c, c0066w6.f1446d);
            } else {
                c0066w2 = new C0066w(o2, p037o.N.f3975q, C0066w.f1444e);
            }
            this.f1453x = c0066w2;
        }
        cA = null;
        this.f1449B = true;
        this.f1448A = true;
        p(this.f1453x);
        if (cA != null) {
            C0065v c0065v5 = this.f1454y;
            c0065v5.getClass();
            c0065v5.c(cA);
        }
    }

    @Override // L.l0
    public final void E() {
        if (this.f1450u) {
            return;
        }
        this.f1455z = true;
        D();
    }

    @Override // L.AbstractC0045a
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public final C0065v b(C c2, P.e eVar, long j2) {
        C0065v c0065v = new C0065v(c2, eVar, j2);
        p044r.k.g(c0065v.m == null);
        c0065v.m = this.f1409t;
        if (!this.f1448A) {
            this.f1454y = c0065v;
            if (!this.f1455z) {
                this.f1455z = true;
                D();
            }
            return c0065v;
        }
        Object obj = c2.f1180a;
        if (this.f1453x.f1446d != null && obj.equals(C0066w.f1444e)) {
            obj = this.f1453x.f1446d;
        }
        c0065v.c(c2.a(obj));
        return c0065v;
    }

    public final boolean G(long j2) {
        C0065v c0065v = this.f1454y;
        int iB = this.f1453x.b(c0065v.f1438j.f1180a);
        if (iB == -1) {
            return false;
        }
        C0066w c0066w = this.f1453x;
        p037o.M m = this.f1452w;
        c0066w.f(iB, m, false);
        long j3 = m.f3971d;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        c0065v.f1443p = j2;
        return true;
    }

    @Override // L.AbstractC0045a
    public final void q(A a2) {
        C0065v c0065v = (C0065v) a2;
        if (c0065v.f1441n != null) {
            AbstractC0045a abstractC0045a = c0065v.m;
            abstractC0045a.getClass();
            abstractC0045a.q(c0065v.f1441n);
        }
        if (a2 == this.f1454y) {
            this.f1454y = null;
        }
    }

    @Override // L.AbstractC0055k, L.AbstractC0045a
    public final void s() {
        this.f1448A = false;
        this.f1455z = false;
        super.s();
    }

    @Override // L.l0, L.AbstractC0045a
    public final void v(C0144w c0144w) {
        if (this.f1449B) {
            C0066w c0066w = this.f1453x;
            this.f1453x = new C0066w(new j0(this.f1453x.f1431b, c0144w), c0066w.f1445c, c0066w.f1446d);
        } else {
            this.f1453x = new C0066w(new C0067x(c0144w), p037o.N.f3975q, C0066w.f1444e);
        }
        this.f1409t.v(c0144w);
    }

    @Override // L.AbstractC0055k, L.AbstractC0045a
    public final void k() {
    }
}
