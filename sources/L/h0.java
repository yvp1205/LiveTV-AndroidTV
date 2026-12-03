package L;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements c0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c0 f1386j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f1387k;

    public h0(c0 c0Var, long j2) {
        this.f1386j = c0Var;
        this.f1387k = j2;
    }

    @Override // L.c0
    public final void a() {
        this.f1386j.a();
    }

    @Override // L.c0
    public final boolean j() {
        return this.f1386j.j();
    }

    @Override // L.c0
    public final int k(p031l1.n nVar, p050u.f fVar, int i2) {
        int iK = this.f1386j.k(nVar, fVar, i2);
        if (iK == -4) {
            fVar.f4876p += this.f1387k;
        }
        return iK;
    }

    @Override // L.c0
    public final int s(long j2) {
        return this.f1386j.s(j2 - this.f1387k);
    }
}
