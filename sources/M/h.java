package M;

import L.b0;
import L.c0;

/* JADX INFO: loaded from: classes.dex */
public final class h implements c0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j f1491j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b0 f1492k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f1493l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ j f1494n;

    public h(j jVar, j jVar2, b0 b0Var, int i2) {
        this.f1494n = jVar;
        this.f1491j = jVar2;
        this.f1492k = b0Var;
        this.f1493l = i2;
    }

    public final void b() {
        if (this.m) {
            return;
        }
        j jVar = this.f1494n;
        A.f fVar = jVar.f1508p;
        int[] iArr = jVar.f1504k;
        int i2 = this.f1493l;
        fVar.b(iArr[i2], jVar.f1505l[i2], 0, null, jVar.f1497C);
        this.m = true;
    }

    @Override // L.c0
    public final boolean j() {
        j jVar = this.f1494n;
        return !jVar.y() && this.f1492k.r(jVar.f1502H);
    }

    @Override // L.c0
    public final int k(p031l1.n nVar, p050u.f fVar, int i2) {
        j jVar = this.f1494n;
        if (jVar.y()) {
            return -3;
        }
        a aVar = jVar.f1499E;
        b0 b0Var = this.f1492k;
        if (aVar != null && aVar.c(this.f1493l + 1) <= b0Var.n()) {
            return -3;
        }
        b();
        return b0Var.w(nVar, fVar, i2, jVar.f1502H);
    }

    @Override // L.c0
    public final int s(long j2) {
        j jVar = this.f1494n;
        if (jVar.y()) {
            return 0;
        }
        boolean z2 = jVar.f1502H;
        b0 b0Var = this.f1492k;
        int iP = b0Var.p(j2, z2);
        a aVar = jVar.f1499E;
        if (aVar != null) {
            iP = Math.min(iP, aVar.c(this.f1493l + 1) - b0Var.n());
        }
        b0Var.B(iP);
        if (iP > 0) {
            b();
        }
        return iP;
    }

    @Override // L.c0
    public final void a() {
    }
}
