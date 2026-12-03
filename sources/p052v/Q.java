package p052v;

import E.w;
import H.RunnableC0010f;
import L.C;
import S0.F;
import S0.I;
import android.util.Pair;
import java.util.ArrayList;
import p037o.M;
import p037o.N;
import p037o.O;
import p044r.k;
import p044r.s;
import w.c;

/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f5082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f5083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f5084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f5085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5086g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5087h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public O f5088i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public O f5089j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public O f5090k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public O f5091l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Object f5092n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f5093o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M f5080a = new M();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N f5081b = new N();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList f5094p = new ArrayList();

    public Q(c cVar, s sVar, w wVar, C0163o c0163o) {
        this.f5082c = cVar;
        this.f5083d = sVar;
        this.f5084e = wVar;
    }

    public static C m(O o2, Object obj, long j2, long j3, N n2, M m) {
        o2.g(obj, m);
        o2.n(m.f3970c, n2);
        o2.b(obj);
        int i2 = m.f3974g.f4051a;
        if (i2 != 0) {
            if (i2 == 1) {
                m.f(0);
            }
            m.f3974g.getClass();
            m.g(0);
        }
        o2.g(obj, m);
        int iC = m.c(j2);
        return iC == -1 ? new C(obj, j3, m.b(j2)) : new C(obj, iC, m.e(iC), j3, -1);
    }

    public final O a() {
        O o2 = this.f5088i;
        if (o2 == null) {
            return null;
        }
        if (o2 == this.f5089j) {
            this.f5089j = o2.m;
        }
        o2.i();
        int i2 = this.m - 1;
        this.m = i2;
        if (i2 == 0) {
            this.f5090k = null;
            O o3 = this.f5088i;
            this.f5092n = o3.f5057b;
            this.f5093o = o3.f5062g.f5071a.f1183d;
        }
        this.f5088i = this.f5088i.m;
        k();
        return this.f5088i;
    }

    public final void b() {
        if (this.m == 0) {
            return;
        }
        O o2 = this.f5088i;
        k.h(o2);
        this.f5092n = o2.f5057b;
        this.f5093o = o2.f5062g.f5071a.f1183d;
        while (o2 != null) {
            o2.i();
            o2 = o2.m;
        }
        this.f5088i = null;
        this.f5090k = null;
        this.f5089j = null;
        this.m = 0;
        k();
    }

    public final P c(O o2, O o3, long j2) {
        O o4;
        Object obj;
        long j3;
        long j4;
        long j5;
        long jO;
        P p2 = o3.f5062g;
        long j6 = (o3.f5070p + p2.f5075e) - j2;
        if (!p2.f5077g) {
            C c2 = p2.f5071a;
            Object obj2 = c2.f1180a;
            int i2 = c2.f1184e;
            M m = this.f5080a;
            o2.g(obj2, m);
            if (!c2.b()) {
                if (i2 != -1) {
                    m.f(i2);
                }
                int iE = m.e(i2);
                m.g(i2);
                if (iE != m.f3974g.a(i2).f4043a) {
                    return e(o2, c2.f1180a, c2.f1184e, iE, p2.f5075e, c2.f1183d);
                }
                o2.g(obj2, m);
                m.d(i2);
                m.f3974g.a(i2).getClass();
                return f(o2, c2.f1180a, 0L, p2.f5075e, c2.f1183d);
            }
            int i3 = c2.f1181b;
            int i4 = m.f3974g.a(i3).f4043a;
            if (i4 == -1) {
                return null;
            }
            int iA = m.f3974g.a(i3).a(c2.f1182c);
            if (iA < i4) {
                return e(o2, c2.f1180a, i3, iA, p2.f5073c, c2.f1183d);
            }
            long jLongValue = p2.f5073c;
            if (jLongValue == -9223372036854775807L) {
                Pair pairJ = o2.j(this.f5081b, m, m.f3970c, -9223372036854775807L, Math.max(0L, j6));
                o4 = o2;
                if (pairJ == null) {
                    return null;
                }
                jLongValue = ((Long) pairJ.second).longValue();
            } else {
                o4 = o2;
            }
            int i5 = c2.f1181b;
            o4.g(obj2, m);
            m.d(i5);
            m.f3974g.a(i5).getClass();
            return f(o2, c2.f1180a, Math.max(0L, jLongValue), p2.f5073c, c2.f1183d);
        }
        P p3 = o3.f5062g;
        C c3 = p3.f5071a;
        long j7 = p3.f5073c;
        int iD = o2.d(o2.b(c3.f1180a), this.f5080a, this.f5081b, this.f5086g, this.f5087h);
        if (iD != -1) {
            M m2 = this.f5080a;
            int i6 = o2.f(iD, m2, true).f3970c;
            Object obj3 = m2.f3969b;
            obj3.getClass();
            long j8 = c3.f1183d;
            if (o2.m(i6, this.f5081b, 0L).f3989n == iD) {
                Pair pairJ2 = o2.j(this.f5081b, this.f5080a, i6, -9223372036854775807L, Math.max(0L, j6));
                if (pairJ2 != null) {
                    Object obj4 = pairJ2.first;
                    long jLongValue2 = ((Long) pairJ2.second).longValue();
                    O o5 = o3.m;
                    if (o5 == null || !o5.f5057b.equals(obj4)) {
                        jO = o(obj4);
                        if (jO == -1) {
                            jO = this.f5085f;
                            this.f5085f = 1 + jO;
                        }
                    } else {
                        jO = o5.f5062g.f5071a.f1183d;
                    }
                    obj = obj4;
                    j3 = jLongValue2;
                    j5 = jO;
                    j4 = -9223372036854775807L;
                }
            } else {
                obj = obj3;
                j3 = 0;
                j4 = 0;
                j5 = j8;
            }
            C cM = m(o2, obj, j3, j5, this.f5081b, this.f5080a);
            if (j4 != -9223372036854775807L && j7 != -9223372036854775807L) {
                int i7 = o2.g(c3.f1180a, m2).f3974g.f4051a;
                m2.f3974g.getClass();
                if (i7 > 0) {
                    m2.g(0);
                }
            }
            return d(o2, cM, j4, j3);
        }
        return null;
    }

    public final P d(O o2, C c2, long j2, long j3) {
        o2.g(c2.f1180a, this.f5080a);
        return c2.b() ? e(o2, c2.f1180a, c2.f1181b, c2.f1182c, j2, c2.f1183d) : f(o2, c2.f1180a, j3, j2, c2.f1183d);
    }

    public final P e(O o2, Object obj, int i2, int i3, long j2, long j3) {
        C c2 = new C(obj, i2, i3, j3, -1);
        M m = this.f5080a;
        long jA = o2.g(obj, m).a(i2, i3);
        if (i3 == m.e(i2)) {
            m.f3974g.getClass();
        }
        m.g(i2);
        long jMax = 0;
        if (jA != -9223372036854775807L && 0 >= jA) {
            jMax = Math.max(0L, jA - 1);
        }
        return new P(c2, jMax, j2, -9223372036854775807L, jA, false, false, false, false);
    }

    public final P f(O o2, Object obj, long j2, long j3, long j4) {
        long j5;
        M m = this.f5080a;
        o2.g(obj, m);
        int iB = m.b(j2);
        if (iB != -1) {
            m.f(iB);
        }
        boolean z2 = false;
        if (iB != -1) {
            m.g(iB);
        } else if (m.f3974g.f4051a > 0) {
            m.g(0);
        }
        C c2 = new C(obj, j4, iB);
        if (!c2.b() && iB == -1) {
            z2 = true;
        }
        boolean zI = i(o2, c2);
        boolean zH = h(o2, c2, z2);
        if (iB != -1) {
            m.g(iB);
        }
        if (iB != -1) {
            m.d(iB);
            j5 = 0;
        } else {
            j5 = -9223372036854775807L;
        }
        long j6 = (j5 == -9223372036854775807L || j5 == Long.MIN_VALUE) ? m.f3971d : j5;
        return new P(c2, (j6 == -9223372036854775807L || j2 < j6) ? j2 : Math.max(0L, j6 - ((long) 1)), j3, j5, j6, false, z2, zI, zH);
    }

    public final P g(O o2, P p2) {
        long j2;
        long jA;
        C c2 = p2.f5071a;
        boolean zB = c2.b();
        int i2 = c2.f1184e;
        boolean z2 = !zB && i2 == -1;
        int i3 = c2.f1181b;
        boolean zI = i(o2, c2);
        boolean zH = h(o2, c2, z2);
        Object obj = c2.f1180a;
        M m = this.f5080a;
        o2.g(obj, m);
        if (c2.b() || i2 == -1) {
            j2 = -9223372036854775807L;
        } else {
            m.d(i2);
            j2 = 0;
        }
        if (c2.b()) {
            jA = m.a(i3, c2.f1182c);
        } else {
            jA = (j2 == -9223372036854775807L || j2 == Long.MIN_VALUE) ? m.f3971d : j2;
        }
        if (c2.b()) {
            m.g(i3);
        } else if (i2 != -1) {
            m.g(i2);
        }
        return new P(c2, p2.f5072b, p2.f5073c, j2, jA, false, z2, zI, zH);
    }

    public final boolean h(O o2, C c2, boolean z2) {
        int iB = o2.b(c2.f1180a);
        if (!o2.m(o2.f(iB, this.f5080a, false).f3970c, this.f5081b, 0L).f3985i) {
            if (o2.d(iB, this.f5080a, this.f5081b, this.f5086g, this.f5087h) == -1 && z2) {
                return true;
            }
        }
        return false;
    }

    public final boolean i(O o2, C c2) {
        boolean z2 = !c2.b() && c2.f1184e == -1;
        Object obj = c2.f1180a;
        if (z2) {
            if (o2.m(o2.g(obj, this.f5080a).f3970c, this.f5081b, 0L).f3990o == o2.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void j() {
        O o2 = this.f5091l;
        if (o2 == null || o2.h()) {
            this.f5091l = null;
            for (int i2 = 0; i2 < this.f5094p.size(); i2++) {
                O o3 = (O) this.f5094p.get(i2);
                if (!o3.h()) {
                    this.f5091l = o3;
                    return;
                }
            }
        }
    }

    public final void k() {
        F fI = I.i();
        for (O o2 = this.f5088i; o2 != null; o2 = o2.m) {
            fI.a(o2.f5062g.f5071a);
        }
        O o3 = this.f5089j;
        this.f5083d.c(new RunnableC0010f(this, fI, o3 == null ? null : o3.f5062g.f5071a, 1));
    }

    public final boolean l(O o2) {
        k.h(o2);
        boolean z2 = false;
        if (o2.equals(this.f5090k)) {
            return false;
        }
        this.f5090k = o2;
        while (true) {
            o2 = o2.m;
            if (o2 == null) {
                break;
            }
            if (o2 == this.f5089j) {
                this.f5089j = this.f5088i;
                z2 = true;
            }
            o2.i();
            this.m--;
        }
        O o3 = this.f5090k;
        o3.getClass();
        if (o3.m != null) {
            o3.b();
            o3.m = null;
            o3.c();
        }
        k();
        return z2;
    }

    public final C n(O o2, Object obj, long j2) {
        long jO;
        int iB;
        Object obj2 = obj;
        M m = this.f5080a;
        int i2 = o2.g(obj2, m).f3970c;
        Object obj3 = this.f5092n;
        if (obj3 == null || (iB = o2.b(obj3)) == -1 || o2.f(iB, m, false).f3970c != i2) {
            O o3 = this.f5088i;
            while (true) {
                if (o3 == null) {
                    O o4 = this.f5088i;
                    while (true) {
                        if (o4 == null) {
                            jO = o(obj2);
                            if (jO != -1) {
                                break;
                            }
                            jO = this.f5085f;
                            this.f5085f = 1 + jO;
                            if (this.f5088i != null) {
                                break;
                            }
                            this.f5092n = obj2;
                            this.f5093o = jO;
                            break;
                        }
                        int iB2 = o2.b(o4.f5057b);
                        if (iB2 != -1 && o2.f(iB2, m, false).f3970c == i2) {
                            jO = o4.f5062g.f5071a.f1183d;
                            break;
                        }
                        o4 = o4.m;
                    }
                } else {
                    if (o3.f5057b.equals(obj2)) {
                        jO = o3.f5062g.f5071a.f1183d;
                        break;
                    }
                    o3 = o3.m;
                }
            }
        } else {
            jO = this.f5093o;
        }
        o2.g(obj2, m);
        int i3 = m.f3970c;
        N n2 = this.f5081b;
        o2.n(i3, n2);
        boolean z2 = false;
        for (int iB3 = o2.b(obj); iB3 >= n2.f3989n; iB3--) {
            o2.f(iB3, m, true);
            boolean z3 = m.f3974g.f4051a > 0;
            z2 |= z3;
            if (m.c(m.f3971d) != -1) {
                obj2 = m.f3969b;
                obj2.getClass();
            }
            if (z2 && (!z3 || m.f3971d != 0)) {
                break;
            }
        }
        return m(o2, obj2, j2, jO, this.f5081b, this.f5080a);
    }

    public final long o(Object obj) {
        for (int i2 = 0; i2 < this.f5094p.size(); i2++) {
            O o2 = (O) this.f5094p.get(i2);
            if (o2.f5057b.equals(obj)) {
                return o2.f5062g.f5071a.f1183d;
            }
        }
        return -1L;
    }

    public final boolean p(O o2) {
        O o3;
        O o4;
        O o5 = this.f5088i;
        if (o5 == null) {
            return true;
        }
        int iB = o2.b(o5.f5057b);
        while (true) {
            o3 = o2;
            iB = o3.d(iB, this.f5080a, this.f5081b, this.f5086g, this.f5087h);
            while (true) {
                o5.getClass();
                o4 = o5.m;
                if (o4 == null || o5.f5062g.f5077g) {
                    break;
                }
                o5 = o4;
            }
            if (iB == -1 || o4 == null || o3.b(o4.f5057b) != iB) {
                break;
            }
            o5 = o4;
            o2 = o3;
        }
        boolean zL = l(o5);
        o5.f5062g = g(o3, o5.f5062g);
        return !zL;
    }

    public final boolean q(O o2, long j2, long j3) {
        boolean zL;
        P pG;
        O o3 = this.f5088i;
        O o4 = null;
        while (o3 != null) {
            P p2 = o3.f5062g;
            if (o4 != null) {
                P pC = c(o2, o4, j2);
                if (pC == null) {
                    zL = l(o4);
                } else if (p2.f5072b == pC.f5072b && p2.f5071a.equals(pC.f5071a)) {
                    pG = pC;
                } else {
                    zL = l(o4);
                }
                return !zL;
            }
            pG = g(o2, p2);
            long j4 = pG.f5075e;
            o3.f5062g = pG.a(p2.f5073c);
            long j5 = p2.f5075e;
            if (j5 == -9223372036854775807L || j5 == j4) {
                o4 = o3;
                o3 = o3.m;
            } else {
                o3.k();
                boolean z2 = o3 == this.f5089j && !o3.f5062g.f5076f && (j3 == Long.MIN_VALUE || j3 >= ((j4 > (-9223372036854775807L) ? 1 : (j4 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : o3.f5070p + j4));
                if (l(o3) || z2) {
                    return false;
                }
            }
        }
        return true;
    }
}
