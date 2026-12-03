package L;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class Q implements c0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1233j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ U f1234k;

    public Q(U u2, int i2) {
        this.f1234k = u2;
        this.f1233j = i2;
    }

    @Override // L.c0
    public final void a() throws IOException {
        int i2 = this.f1233j;
        U u2 = this.f1234k;
        u2.f1244C[i2].t();
        P.p pVar = u2.f1275u;
        int iH = u2.m.H(u2.f1254M);
        IOException iOException = pVar.f1851l;
        if (iOException != null) {
            throw iOException;
        }
        P.k kVar = pVar.f1850k;
        if (kVar != null) {
            if (iH == Integer.MIN_VALUE) {
                iH = kVar.f1837j;
            }
            IOException iOException2 = kVar.f1840n;
            if (iOException2 != null && kVar.f1841o > iH) {
                throw iOException2;
            }
        }
    }

    @Override // L.c0
    public final boolean j() {
        U u2 = this.f1234k;
        return !u2.F() && u2.f1244C[this.f1233j].r(u2.W);
    }

    @Override // L.c0
    public final int k(p031l1.n nVar, p050u.f fVar, int i2) {
        U u2 = this.f1234k;
        if (u2.F()) {
            return -3;
        }
        int i3 = this.f1233j;
        u2.z(i3);
        int iW = u2.f1244C[i3].w(nVar, fVar, i2, u2.W);
        if (iW == -3) {
            u2.A(i3);
        }
        return iW;
    }

    @Override // L.c0
    public final int s(long j2) {
        U u2 = this.f1234k;
        if (u2.F()) {
            return 0;
        }
        int i2 = this.f1233j;
        u2.z(i2);
        b0 b0Var = u2.f1244C[i2];
        int iP = b0Var.p(j2, u2.W);
        b0Var.B(iP);
        if (iP == 0) {
            u2.A(i2);
        }
        return iP;
    }
}
