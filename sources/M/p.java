package M;

import L.b0;
import T.C0109l;
import T.I;
import p037o.C0136n;
import p048t.y;

/* JADX INFO: loaded from: classes.dex */
public final class p extends a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f1531A;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f1532x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C0136n f1533y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f1534z;

    public p(p048t.h hVar, p048t.k kVar, C0136n c0136n, int i2, Object obj, long j2, long j3, long j4, int i3, C0136n c0136n2) {
        super(hVar, kVar, c0136n, i2, obj, j2, j3, -9223372036854775807L, -9223372036854775807L, j4);
        this.f1532x = i3;
        this.f1533y = c0136n2;
    }

    @Override // M.n
    public final boolean b() {
        return this.f1531A;
    }

    @Override // P.l
    public final void d() {
        y yVar = this.f1490r;
        C.d dVar = this.f1460v;
        p044r.k.h(dVar);
        for (b0 b0Var : (b0[]) dVar.f276l) {
            if (b0Var.f1321F != 0) {
                b0Var.f1321F = 0L;
                b0Var.f1347z = true;
            }
        }
        I iB0 = dVar.b0(this.f1532x);
        iB0.a(this.f1533y);
        try {
            long jC = yVar.c(this.f1484k.a(this.f1534z));
            if (jC != -1) {
                jC += this.f1534z;
            }
            C0109l c0109l = new C0109l(this.f1490r, this.f1534z, jC);
            for (int iB = 0; iB != -1; iB = iB0.b(c0109l, Integer.MAX_VALUE, true)) {
                this.f1534z += (long) iB;
            }
            iB0.d(this.f1488p, 1, (int) this.f1534z, 0, null);
            p012e1.d.i(yVar);
            this.f1531A = true;
        } catch (Throwable th) {
            p012e1.d.i(yVar);
            throw th;
        }
    }

    @Override // P.l
    public final void w() {
    }
}
