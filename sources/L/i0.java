package L;

/* JADX INFO: loaded from: classes.dex */
public final class i0 implements A, InterfaceC0069z {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final A f1392j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f1393k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public InterfaceC0069z f1394l;

    public i0(A a2, long j2) {
        this.f1392j = a2;
        this.f1393k = j2;
    }

    @Override // L.InterfaceC0069z
    public final void a(A a2) {
        InterfaceC0069z interfaceC0069z = this.f1394l;
        interfaceC0069z.getClass();
        interfaceC0069z.a(this);
    }

    @Override // L.A
    public final long b(long j2, p052v.h0 h0Var) {
        long j3 = this.f1393k;
        return this.f1392j.b(j2 - j3, h0Var) + j3;
    }

    @Override // L.e0
    public final boolean d() {
        return this.f1392j.d();
    }

    @Override // L.A
    public final void f(InterfaceC0069z interfaceC0069z, long j2) {
        this.f1394l = interfaceC0069z;
        this.f1392j.f(this, j2 - this.f1393k);
    }

    @Override // L.e0
    public final long g() {
        long jG = this.f1392j.g();
        if (jG == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jG + this.f1393k;
    }

    @Override // L.A
    public final long h() {
        long jH = this.f1392j.h();
        if (jH == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jH + this.f1393k;
    }

    @Override // L.A
    public final long i(O.t[] tVarArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j2) {
        c0[] c0VarArr2 = new c0[c0VarArr.length];
        int i2 = 0;
        while (true) {
            c0 c0Var = null;
            if (i2 >= c0VarArr.length) {
                break;
            }
            h0 h0Var = (h0) c0VarArr[i2];
            if (h0Var != null) {
                c0Var = h0Var.f1386j;
            }
            c0VarArr2[i2] = c0Var;
            i2++;
        }
        A a2 = this.f1392j;
        long j3 = this.f1393k;
        long jI = a2.i(tVarArr, zArr, c0VarArr2, zArr2, j2 - j3);
        for (int i3 = 0; i3 < c0VarArr.length; i3++) {
            c0 c0Var2 = c0VarArr2[i3];
            if (c0Var2 == null) {
                c0VarArr[i3] = null;
            } else {
                c0 c0Var3 = c0VarArr[i3];
                if (c0Var3 == null || ((h0) c0Var3).f1386j != c0Var2) {
                    c0VarArr[i3] = new h0(c0Var2, j3);
                }
            }
        }
        return jI + j3;
    }

    @Override // L.A
    public final k0 n() {
        return this.f1392j.n();
    }

    @Override // L.e0
    public final boolean o(p052v.M m) {
        p052v.L l2 = new p052v.L();
        long j2 = m.f5053a;
        l2.f5051b = m.f5054b;
        l2.f5052c = m.f5055c;
        l2.f5050a = j2 - this.f1393k;
        return this.f1392j.o(new p052v.M(l2));
    }

    @Override // L.e0
    public final long p() {
        long jP = this.f1392j.p();
        if (jP == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jP + this.f1393k;
    }

    @Override // L.A
    public final void q() {
        this.f1392j.q();
    }

    @Override // L.d0
    public final void s(e0 e0Var) {
        InterfaceC0069z interfaceC0069z = this.f1394l;
        interfaceC0069z.getClass();
        interfaceC0069z.s(this);
    }

    @Override // L.A
    public final long t(long j2) {
        long j3 = this.f1393k;
        return this.f1392j.t(j2 - j3) + j3;
    }

    @Override // L.A
    public final void u(long j2) {
        this.f1392j.u(j2 - this.f1393k);
    }

    @Override // L.e0
    public final void v(long j2) {
        this.f1392j.v(j2 - this.f1393k);
    }
}
