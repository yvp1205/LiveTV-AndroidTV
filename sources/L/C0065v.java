package L;

/* JADX INFO: renamed from: L.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0065v implements A, InterfaceC0069z {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C f1438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f1439k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final P.e f1440l;
    public AbstractC0045a m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public A f1441n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public InterfaceC0069z f1442o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f1443p = -9223372036854775807L;

    public C0065v(C c2, P.e eVar, long j2) {
        this.f1438j = c2;
        this.f1440l = eVar;
        this.f1439k = j2;
    }

    @Override // L.InterfaceC0069z
    public final void a(A a2) {
        InterfaceC0069z interfaceC0069z = this.f1442o;
        int i2 = p044r.w.f4543a;
        interfaceC0069z.a(this);
    }

    @Override // L.A
    public final long b(long j2, p052v.h0 h0Var) {
        A a2 = this.f1441n;
        int i2 = p044r.w.f4543a;
        return a2.b(j2, h0Var);
    }

    public final void c(C c2) {
        long j2 = this.f1443p;
        if (j2 == -9223372036854775807L) {
            j2 = this.f1439k;
        }
        AbstractC0045a abstractC0045a = this.m;
        abstractC0045a.getClass();
        A aB = abstractC0045a.b(c2, this.f1440l, j2);
        this.f1441n = aB;
        if (this.f1442o != null) {
            aB.f(this, j2);
        }
    }

    @Override // L.e0
    public final boolean d() {
        A a2 = this.f1441n;
        return a2 != null && a2.d();
    }

    @Override // L.A
    public final void f(InterfaceC0069z interfaceC0069z, long j2) {
        this.f1442o = interfaceC0069z;
        A a2 = this.f1441n;
        if (a2 != null) {
            long j3 = this.f1443p;
            if (j3 == -9223372036854775807L) {
                j3 = this.f1439k;
            }
            a2.f(this, j3);
        }
    }

    @Override // L.e0
    public final long g() {
        A a2 = this.f1441n;
        int i2 = p044r.w.f4543a;
        return a2.g();
    }

    @Override // L.A
    public final long h() {
        A a2 = this.f1441n;
        int i2 = p044r.w.f4543a;
        return a2.h();
    }

    @Override // L.A
    public final long i(O.t[] tVarArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j2) {
        long j3 = this.f1443p;
        long j4 = (j3 == -9223372036854775807L || j2 != this.f1439k) ? j2 : j3;
        this.f1443p = -9223372036854775807L;
        A a2 = this.f1441n;
        int i2 = p044r.w.f4543a;
        return a2.i(tVarArr, zArr, c0VarArr, zArr2, j4);
    }

    @Override // L.A
    public final k0 n() {
        A a2 = this.f1441n;
        int i2 = p044r.w.f4543a;
        return a2.n();
    }

    @Override // L.e0
    public final boolean o(p052v.M m) {
        A a2 = this.f1441n;
        return a2 != null && a2.o(m);
    }

    @Override // L.e0
    public final long p() {
        A a2 = this.f1441n;
        int i2 = p044r.w.f4543a;
        return a2.p();
    }

    @Override // L.A
    public final void q() {
        A a2 = this.f1441n;
        if (a2 != null) {
            a2.q();
            return;
        }
        AbstractC0045a abstractC0045a = this.m;
        if (abstractC0045a != null) {
            abstractC0045a.k();
        }
    }

    @Override // L.d0
    public final void s(e0 e0Var) {
        InterfaceC0069z interfaceC0069z = this.f1442o;
        int i2 = p044r.w.f4543a;
        interfaceC0069z.s(this);
    }

    @Override // L.A
    public final long t(long j2) {
        A a2 = this.f1441n;
        int i2 = p044r.w.f4543a;
        return a2.t(j2);
    }

    @Override // L.A
    public final void u(long j2) {
        A a2 = this.f1441n;
        int i2 = p044r.w.f4543a;
        a2.u(j2);
    }

    @Override // L.e0
    public final void v(long j2) {
        A a2 = this.f1441n;
        int i2 = p044r.w.f4543a;
        a2.v(j2);
    }
}
