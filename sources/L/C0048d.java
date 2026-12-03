package L;

import p037o.C0136n;

/* JADX INFO: renamed from: L.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0048d implements A, InterfaceC0069z {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final A f1351j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public InterfaceC0069z f1352k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0047c[] f1353l = new C0047c[0];
    public long m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f1354n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f1355o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C0050f f1356p;

    public C0048d(A a2, boolean z2, long j2, long j3) {
        this.f1351j = a2;
        this.m = z2 ? j2 : -9223372036854775807L;
        this.f1354n = j2;
        this.f1355o = j3;
    }

    @Override // L.InterfaceC0069z
    public final void a(A a2) {
        if (this.f1356p != null) {
            return;
        }
        InterfaceC0069z interfaceC0069z = this.f1352k;
        interfaceC0069z.getClass();
        interfaceC0069z.a(this);
    }

    @Override // L.A
    public final long b(long j2, p052v.h0 h0Var) {
        long j3 = this.f1354n;
        if (j2 == j3) {
            return j3;
        }
        long j4 = p044r.w.j(h0Var.f5221a, 0L, j2 - j3);
        long j5 = h0Var.f5222b;
        long j6 = this.f1355o;
        long j7 = p044r.w.j(j5, 0L, j6 == Long.MIN_VALUE ? Long.MAX_VALUE : j6 - j2);
        if (j4 != h0Var.f5221a || j7 != h0Var.f5222b) {
            h0Var = new p052v.h0(j4, j7);
        }
        return this.f1351j.b(j2, h0Var);
    }

    public final boolean c() {
        return this.m != -9223372036854775807L;
    }

    @Override // L.e0
    public final boolean d() {
        return this.f1351j.d();
    }

    @Override // L.A
    public final void f(InterfaceC0069z interfaceC0069z, long j2) {
        this.f1352k = interfaceC0069z;
        this.f1351j.f(this, j2);
    }

    @Override // L.e0
    public final long g() {
        long jG = this.f1351j.g();
        if (jG != Long.MIN_VALUE) {
            long j2 = this.f1355o;
            if (j2 == Long.MIN_VALUE || jG < j2) {
                return jG;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // L.A
    public final long h() {
        if (c()) {
            long j2 = this.m;
            this.m = -9223372036854775807L;
            long jH = h();
            return jH != -9223372036854775807L ? jH : j2;
        }
        long jH2 = this.f1351j.h();
        if (jH2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        p044r.k.g(jH2 >= this.f1354n);
        long j3 = this.f1355o;
        p044r.k.g(j3 == Long.MIN_VALUE || jH2 <= j3);
        return jH2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005b A[EDGE_INSN: B:23:0x005b->B:24:0x0060 BREAK  A[LOOP:1: B:16:0x0042->B:22:0x0058]] */
    /* JADX WARN: Code duplicated, block: B:34:0x007b  */
    @Override // L.A
    public final long i(O.t[] tVarArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j2) {
        long j3;
        boolean z2;
        this.f1353l = new C0047c[c0VarArr.length];
        c0[] c0VarArr2 = new c0[c0VarArr.length];
        int i2 = 0;
        while (true) {
            c0 c0Var = null;
            if (i2 >= c0VarArr.length) {
                break;
            }
            C0047c[] c0047cArr = this.f1353l;
            C0047c c0047c = (C0047c) c0VarArr[i2];
            c0047cArr[i2] = c0047c;
            if (c0047c != null) {
                c0Var = c0047c.f1348j;
            }
            c0VarArr2[i2] = c0Var;
            i2++;
        }
        long jI = this.f1351j.i(tVarArr, zArr, c0VarArr2, zArr2, j2);
        if (!c()) {
            j3 = -9223372036854775807L;
            break;
        }
        long j4 = this.f1354n;
        if (j2 != j4 || j4 == 0) {
            j3 = -9223372036854775807L;
            break;
        }
        int length = tVarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                j3 = -9223372036854775807L;
                break;
            }
            O.t tVar = tVarArr[i3];
            if (tVar != null) {
                C0136n c0136nM = tVar.m();
                if (!p037o.C.a(c0136nM.f4139n, c0136nM.f4137k)) {
                    j3 = jI;
                    break;
                }
            }
            i3++;
        }
        this.m = j3;
        if (jI != j2) {
            if (jI >= this.f1354n) {
                long j5 = this.f1355o;
                z2 = j5 == Long.MIN_VALUE || jI <= j5;
            }
        }
        p044r.k.g(z2);
        for (int i4 = 0; i4 < c0VarArr.length; i4++) {
            c0 c0Var2 = c0VarArr2[i4];
            if (c0Var2 == null) {
                this.f1353l[i4] = null;
            } else {
                C0047c[] c0047cArr2 = this.f1353l;
                C0047c c0047c2 = c0047cArr2[i4];
                if (c0047c2 == null || c0047c2.f1348j != c0Var2) {
                    c0047cArr2[i4] = new C0047c(this, c0Var2);
                }
            }
            c0VarArr[i4] = this.f1353l[i4];
        }
        return jI;
    }

    @Override // L.A
    public final k0 n() {
        return this.f1351j.n();
    }

    @Override // L.e0
    public final boolean o(p052v.M m) {
        return this.f1351j.o(m);
    }

    @Override // L.e0
    public final long p() {
        long jP = this.f1351j.p();
        if (jP != Long.MIN_VALUE) {
            long j2 = this.f1355o;
            if (j2 == Long.MIN_VALUE || jP < j2) {
                return jP;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // L.A
    public final void q() throws C0050f {
        C0050f c0050f = this.f1356p;
        if (c0050f != null) {
            throw c0050f;
        }
        this.f1351j.q();
    }

    @Override // L.d0
    public final void s(e0 e0Var) {
        InterfaceC0069z interfaceC0069z = this.f1352k;
        interfaceC0069z.getClass();
        interfaceC0069z.s(this);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    @Override // L.A
    public final long t(long j2) {
        this.m = -9223372036854775807L;
        boolean z2 = false;
        for (C0047c c0047c : this.f1353l) {
            if (c0047c != null) {
                c0047c.f1349k = false;
            }
        }
        long jT = this.f1351j.t(j2);
        if (jT == j2) {
            z2 = true;
        } else if (jT >= this.f1354n) {
            long j3 = this.f1355o;
            if (j3 == Long.MIN_VALUE || jT <= j3) {
                z2 = true;
            }
        }
        p044r.k.g(z2);
        return jT;
    }

    @Override // L.A
    public final void u(long j2) {
        this.f1351j.u(j2);
    }

    @Override // L.e0
    public final void v(long j2) {
        this.f1351j.v(j2);
    }
}
