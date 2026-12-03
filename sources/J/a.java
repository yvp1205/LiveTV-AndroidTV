package J;

import p057y.i;

/* JADX INFO: loaded from: classes.dex */
public final class a extends M.b {
    public final /* synthetic */ int m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f980n;

    public a(K.b bVar, int i2) {
        super(i2, bVar.f1034k - 1);
        this.f980n = bVar;
    }

    @Override // M.o
    public final long b() {
        switch (this.m) {
            case 0:
                return ((K.b) this.f980n).b((int) this.f1464l) + u();
            default:
                a();
                return ((i) this.f980n).e(this.f1464l);
        }
    }

    @Override // M.o
    public final long u() {
        switch (this.m) {
            case 0:
                a();
                K.b bVar = (K.b) this.f980n;
                return bVar.f1037o[(int) this.f1464l];
            default:
                a();
                return ((i) this.f980n).f(this.f1464l);
        }
    }

    public a(i iVar, long j2, long j3) {
        super(j2, j3);
        this.f980n = iVar;
    }
}
