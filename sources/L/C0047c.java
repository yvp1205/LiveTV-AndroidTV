package L;

import p037o.C0135m;
import p037o.C0136n;

/* JADX INFO: renamed from: L.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0047c implements c0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c0 f1348j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1349k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0048d f1350l;

    public C0047c(C0048d c0048d, c0 c0Var) {
        this.f1350l = c0048d;
        this.f1348j = c0Var;
    }

    @Override // L.c0
    public final void a() {
        this.f1348j.a();
    }

    @Override // L.c0
    public final boolean j() {
        return !this.f1350l.c() && this.f1348j.j();
    }

    @Override // L.c0
    public final int k(p031l1.n nVar, p050u.f fVar, int i2) {
        C0048d c0048d = this.f1350l;
        if (c0048d.c()) {
            return -3;
        }
        if (this.f1349k) {
            fVar.f4657k = 4;
            return -4;
        }
        long jP = c0048d.p();
        int iK = this.f1348j.k(nVar, fVar, i2);
        if (iK != -5) {
            long j2 = c0048d.f1355o;
            if (j2 == Long.MIN_VALUE || ((iK != -4 || fVar.f4876p < j2) && !(iK == -3 && jP == Long.MIN_VALUE && !fVar.f4875o))) {
                return iK;
            }
            fVar.h();
            fVar.f4657k = 4;
            this.f1349k = true;
            return -4;
        }
        C0136n c0136n = (C0136n) nVar.f3666k;
        c0136n.getClass();
        int i3 = c0136n.f4120G;
        int i4 = c0136n.f4119F;
        if (i4 == 0 && i3 == 0) {
            return -5;
        }
        if (c0048d.f1354n != 0) {
            i4 = 0;
        }
        if (c0048d.f1355o != Long.MIN_VALUE) {
            i3 = 0;
        }
        C0135m c0135mA = c0136n.a();
        c0135mA.f4082E = i4;
        c0135mA.f4083F = i3;
        nVar.f3666k = new C0136n(c0135mA);
        return -5;
    }

    @Override // L.c0
    public final int s(long j2) {
        if (this.f1350l.c()) {
            return -3;
        }
        return this.f1348j.s(j2);
    }
}
