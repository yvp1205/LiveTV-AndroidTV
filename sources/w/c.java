package w;

import E.l;
import L.C;
import L.C0064u;
import L.F;
import L.I;
import S0.e0;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
import java.util.List;
import p037o.B;
import p037o.C0125c;
import p037o.C0144w;
import p037o.E;
import p037o.G;
import p037o.H;
import p037o.J;
import p037o.M;
import p037o.N;
import p037o.O;
import p037o.V;
import p037o.Y;
import p037o.z;
import p044r.k;
import p044r.q;
import p044r.s;
import p044r.w;
import p052v.C0161m;
import p052v.C0167t;
import p052v.C0170w;
import p052v.C0172y;
import p052v.D;

/* JADX INFO: loaded from: classes.dex */
public final class c implements H, I, A.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f5319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final M f5320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final N f5321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f5322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray f5323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p044r.j f5324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public J f5325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public s f5326h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5327i;

    public c(q qVar) {
        qVar.getClass();
        this.f5319a = qVar;
        int i2 = w.f4543a;
        Looper looperMyLooper = Looper.myLooper();
        this.f5324f = new p044r.j(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, qVar, new C0167t(22));
        M m = new M();
        this.f5320b = m;
        this.f5321c = new N();
        this.f5322d = new l(m);
        this.f5323e = new SparseArray();
    }

    @Override // L.I
    public final void A(int i2, C c2, I.g gVar) {
        J(H(i2, c2), 1005, new b(11));
    }

    @Override // L.I
    public final void B(int i2, C c2, I.g gVar) {
        a aVarH = H(i2, c2);
        J(aVarH, 1004, new F(5, aVarH, gVar));
    }

    @Override // p037o.H
    public final void C(B b2) {
        J(E(), 28, new C0167t(10));
    }

    @Override // p037o.H
    public final void D(boolean z2) {
        J(E(), 7, new C0167t(12));
    }

    public final a E() {
        return F((C) this.f5322d.f525d);
    }

    public final a F(C c2) {
        this.f5325g.getClass();
        O o2 = c2 == null ? null : (O) ((e0) this.f5322d.f524c).get(c2);
        if (c2 != null && o2 != null) {
            return G(o2, o2.g(c2.f1180a, this.f5320b).f3970c, c2);
        }
        int i2 = ((D) this.f5325g).i();
        O oL = ((D) this.f5325g).l();
        if (i2 >= oL.o()) {
            oL = O.f3992a;
        }
        return G(oL, i2, null);
    }

    public final a G(O o2, int i2, C c2) {
        C c3 = o2.p() ? null : c2;
        this.f5319a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z2 = o2.equals(((D) this.f5325g).l()) && i2 == ((D) this.f5325g).i();
        long jV = 0;
        if (c3 == null || !c3.b()) {
            if (z2) {
                D d2 = (D) this.f5325g;
                d2.D();
                jV = d2.f(d2.f4956b0);
            } else if (!o2.p()) {
                jV = w.V(o2.m(i2, this.f5321c, 0L).f3988l);
            }
        } else if (z2 && ((D) this.f5325g).g() == c3.f1181b && ((D) this.f5325g).h() == c3.f1182c) {
            jV = ((D) this.f5325g).j();
        }
        C c4 = (C) this.f5322d.f525d;
        O oL = ((D) this.f5325g).l();
        int i3 = ((D) this.f5325g).i();
        long j2 = ((D) this.f5325g).j();
        D d3 = (D) this.f5325g;
        d3.D();
        return new a(jElapsedRealtime, o2, i2, c3, jV, oL, i3, c4, j2, w.V(d3.f4956b0.f5150r));
    }

    public final a H(int i2, C c2) {
        this.f5325g.getClass();
        if (c2 != null) {
            return ((O) ((e0) this.f5322d.f524c).get(c2)) != null ? F(c2) : G(O.f3992a, i2, c2);
        }
        O oL = ((D) this.f5325g).l();
        if (i2 >= oL.o()) {
            oL = O.f3992a;
        }
        return G(oL, i2, null);
    }

    public final a I() {
        return F((C) this.f5322d.f527f);
    }

    public final void J(a aVar, int i2, p044r.g gVar) {
        this.f5323e.put(i2, aVar);
        this.f5324f.e(i2, gVar);
    }

    public final void K(D d2, Looper looper) {
        k.g(this.f5325g == null || ((S0.I) this.f5322d.f523b).isEmpty());
        d2.getClass();
        this.f5325g = d2;
        this.f5326h = this.f5319a.a(looper, null);
        p044r.j jVar = this.f5324f;
        this.f5324f = new p044r.j(jVar.f4510d, looper, jVar.f4507a, new F(4, this, d2), jVar.f4515i);
    }

    @Override // p037o.H
    public final void a(int i2) {
        J(E(), 6, new C0167t(15));
    }

    @Override // p037o.H
    public final void b(z zVar) {
        J(E(), 14, new b(10));
    }

    @Override // p037o.H
    public final void c(Y y2) {
        a aVarI = I();
        J(aVarI, 25, new C0172y(aVarI, y2));
    }

    @Override // p037o.H
    public final void d(int i2) {
        J j2 = this.f5325g;
        j2.getClass();
        l lVar = this.f5322d;
        lVar.f525d = l.b(j2, (S0.I) lVar.f523b, (C) lVar.f526e, (M) lVar.f522a);
        lVar.e(((D) j2).l());
        J(E(), 0, new C0167t(4));
    }

    @Override // p037o.H
    public final void e(V v2) {
        J(E(), 2, new C0167t(13));
    }

    @Override // p037o.H
    public final void f(C0125c c0125c) {
        J(I(), 20, new C0167t(9));
    }

    @Override // L.I
    public final void g(int i2, C c2, C0064u c0064u, I.g gVar, IOException iOException, boolean z2) {
        a aVarH = H(i2, c2);
        J(aVarH, 1003, new E.w(aVarH, c0064u, gVar, iOException, z2));
    }

    @Override // p037o.H
    public final void h(E e2) {
        C c2;
        J((!(e2 instanceof C0161m) || (c2 = ((C0161m) e2).f5257q) == null) ? E() : F(c2), 10, new C0167t(18));
    }

    @Override // p037o.H
    public final void i(int i2) {
        J(E(), 8, new b(0));
    }

    @Override // p037o.H
    public final void j(int i2, p037o.I i3, p037o.I i4) {
        if (i2 == 1) {
            this.f5327i = false;
        }
        J j2 = this.f5325g;
        j2.getClass();
        l lVar = this.f5322d;
        lVar.f525d = l.b(j2, (S0.I) lVar.f523b, (C) lVar.f526e, (M) lVar.f522a);
        a aVarE = E();
        J(aVarE, 11, new C0170w(aVarE, i2, i3, i4));
    }

    @Override // p037o.H
    public final void k(boolean z2) {
        J(E(), 3, new b(16));
    }

    @Override // p037o.H
    public final void l(boolean z2) {
        J(I(), 23, new b(12));
    }

    @Override // p037o.H
    public final void m(List list) {
        J(E(), 27, new C0167t(21));
    }

    @Override // p037o.H
    public final void n(p037o.F f2) {
        J(E(), 12, new C0167t(3));
    }

    @Override // p037o.H
    public final void o(int i2, boolean z2) {
        J(E(), -1, new C0167t(8));
    }

    @Override // p037o.H
    public final void p(int i2, boolean z2) {
        J(E(), 5, new C0167t(19));
    }

    @Override // p037o.H
    public final void q(float f2) {
        J(I(), 22, new C0167t(6));
    }

    @Override // L.I
    public final void r(int i2, C c2, C0064u c0064u, I.g gVar) {
        J(H(i2, c2), 1000, new b(18));
    }

    @Override // L.I
    public final void s(int i2, C c2, C0064u c0064u, I.g gVar) {
        J(H(i2, c2), 1001, new b(9));
    }

    @Override // p037o.H
    public final void t(int i2) {
        J(E(), 4, new C0167t(25));
    }

    @Override // L.I
    public final void u(int i2, C c2, C0064u c0064u, I.g gVar) {
        J(H(i2, c2), 1002, new b(8));
    }

    @Override // p037o.H
    public final void v(int i2, int i3) {
        J(I(), 24, new b(5));
    }

    @Override // p037o.H
    public final void w(G g2) {
        J(E(), 13, new b(19));
    }

    @Override // p037o.H
    public final void x(p041q.c cVar) {
        J(E(), 27, new b(1));
    }

    @Override // p037o.H
    public final void y(E e2) {
        C c2;
        a aVarE = (!(e2 instanceof C0161m) || (c2 = ((C0161m) e2).f5257q) == null) ? E() : F(c2);
        J(aVarE, 10, new E.w(aVarE, (Object) e2, 21));
    }

    @Override // p037o.H
    public final void z(C0144w c0144w, int i2) {
        J(E(), 1, new C0167t(5));
    }
}
