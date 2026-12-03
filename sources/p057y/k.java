package p057y;

import C.d;
import L.c0;
import p031l1.n;
import p037o.C0136n;
import p044r.w;
import p050u.f;
import p059z.g;

/* JADX INFO: loaded from: classes.dex */
public final class k implements c0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0136n f5760j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long[] f5762l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public g f5763n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5764o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5765p;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d f5761k = new d(17, (byte) 0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f5766q = -9223372036854775807L;

    public k(g gVar, C0136n c0136n, boolean z2) {
        this.f5760j = c0136n;
        this.f5763n = gVar;
        this.f5762l = gVar.f5872b;
        b(gVar, z2);
    }

    public final void b(g gVar, boolean z2) {
        int i2 = this.f5765p;
        long j2 = -9223372036854775807L;
        long j3 = i2 == 0 ? -9223372036854775807L : this.f5762l[i2 - 1];
        this.m = z2;
        this.f5763n = gVar;
        long[] jArr = gVar.f5872b;
        this.f5762l = jArr;
        long j4 = this.f5766q;
        if (j4 == -9223372036854775807L) {
            if (j3 != -9223372036854775807L) {
                this.f5765p = w.a(jArr, j3, false);
            }
        } else {
            int iA = w.a(jArr, j4, true);
            this.f5765p = iA;
            if (this.m && iA == this.f5762l.length) {
                j2 = j4;
            }
            this.f5766q = j2;
        }
    }

    @Override // L.c0
    public final boolean j() {
        return true;
    }

    @Override // L.c0
    public final int k(n nVar, f fVar, int i2) {
        int i3 = this.f5765p;
        boolean z2 = i3 == this.f5762l.length;
        if (z2 && !this.m) {
            fVar.f4657k = 4;
            return -4;
        }
        if ((i2 & 2) != 0 || !this.f5764o) {
            nVar.f3666k = this.f5760j;
            this.f5764o = true;
            return -5;
        }
        if (z2) {
            return -3;
        }
        if ((i2 & 1) == 0) {
            this.f5765p = i3 + 1;
        }
        if ((i2 & 4) == 0) {
            byte[] bArrV = this.f5761k.V(this.f5763n.f5871a[i3]);
            fVar.j(bArrV.length);
            fVar.f4874n.put(bArrV);
        }
        fVar.f4876p = this.f5762l[i3];
        fVar.f4657k = 1;
        return -4;
    }

    @Override // L.c0
    public final int s(long j2) {
        int iMax = Math.max(this.f5765p, w.a(this.f5762l, j2, true));
        int i2 = iMax - this.f5765p;
        this.f5765p = iMax;
        return i2;
    }

    @Override // L.c0
    public final void a() {
    }
}
