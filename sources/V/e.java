package V;

import T.B;
import T.D;
import T.I;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f2466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2470e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2471f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2472g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2473h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2474i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2475j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f2476k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long[] f2477l;
    public int[] m;

    public e(int i2, int i3, long j2, int i4, I i5) {
        boolean z2 = true;
        if (i3 != 1 && i3 != 2) {
            z2 = false;
        }
        k.c(z2);
        this.f2469d = j2;
        this.f2470e = i4;
        this.f2466a = i5;
        int i6 = (((i2 % 10) + 48) << 8) | ((i2 / 10) + 48);
        this.f2467b = (i3 == 2 ? 1667497984 : 1651965952) | i6;
        this.f2468c = i3 == 2 ? i6 | 1650720768 : -1;
        this.f2476k = -1L;
        this.f2477l = new long[512];
        this.m = new int[512];
    }

    public final D a(int i2) {
        return new D(((this.f2469d * ((long) 1)) / ((long) this.f2470e)) * ((long) this.m[i2]), this.f2477l[i2]);
    }

    public final B b(long j2) {
        if (this.f2475j == 0) {
            D d2 = new D(0L, this.f2476k);
            return new B(d2, d2);
        }
        int i2 = (int) (j2 / ((this.f2469d * ((long) 1)) / ((long) this.f2470e)));
        int iD = w.d(this.m, i2, true, true);
        if (this.m[iD] == i2) {
            D dA = a(iD);
            return new B(dA, dA);
        }
        D dA2 = a(iD);
        int i3 = iD + 1;
        return i3 < this.f2477l.length ? new B(dA2, a(i3)) : new B(dA2, dA2);
    }
}
