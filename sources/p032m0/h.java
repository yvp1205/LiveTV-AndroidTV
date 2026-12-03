package p032m0;

import T.B;
import T.D;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class h implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f3716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f3717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long[] f3718g;

    public h(long j2, int i2, long j3, int i3, long j4, long[] jArr) {
        this.f3712a = j2;
        this.f3713b = i2;
        this.f3714c = j3;
        this.f3715d = i3;
        this.f3716e = j4;
        this.f3718g = jArr;
        this.f3717f = j4 != -1 ? j2 + j4 : -1L;
    }

    @Override // p032m0.f
    public final long b(long j2) {
        long j3 = j2 - this.f3712a;
        if (!f() || j3 <= this.f3713b) {
            return 0L;
        }
        long[] jArr = this.f3718g;
        k.h(jArr);
        double d2 = (j3 * 256.0d) / this.f3716e;
        int iE = w.e(jArr, (long) d2, true);
        long j4 = this.f3714c;
        long j5 = (((long) iE) * j4) / 100;
        long j6 = jArr[iE];
        int i2 = iE + 1;
        long j7 = (j4 * ((long) i2)) / 100;
        long j8 = iE == 99 ? 256L : jArr[i2];
        return Math.round((j6 == j8 ? 0.0d : (d2 - j6) / (j8 - j6)) * (j7 - j5)) + j5;
    }

    @Override // p032m0.f
    public final long d() {
        return this.f3717f;
    }

    @Override // T.C
    public final boolean f() {
        return this.f3718g != null;
    }

    @Override // T.C
    public final B h(long j2) {
        double d2;
        double d3;
        boolean zF = f();
        int i2 = this.f3713b;
        long j3 = this.f3712a;
        if (!zF) {
            D d4 = new D(0L, j3 + ((long) i2));
            return new B(d4, d4);
        }
        long j4 = w.j(j2, 0L, this.f3714c);
        double d5 = (j4 * 100.0d) / this.f3714c;
        double d6 = 0.0d;
        if (d5 <= 0.0d) {
            d2 = 256.0d;
        } else if (d5 >= 100.0d) {
            d2 = 256.0d;
            d6 = 256.0d;
        } else {
            int i3 = (int) d5;
            long[] jArr = this.f3718g;
            k.h(jArr);
            double d7 = jArr[i3];
            if (i3 == 99) {
                d2 = 256.0d;
                d3 = 256.0d;
            } else {
                d2 = 256.0d;
                d3 = jArr[i3 + 1];
            }
            d6 = ((d3 - d7) * (d5 - ((double) i3))) + d7;
        }
        long j5 = this.f3716e;
        D d8 = new D(j4, j3 + w.j(Math.round((d6 / d2) * j5), i2, j5 - 1));
        return new B(d8, d8);
    }

    @Override // p032m0.f
    public final int j() {
        return this.f3715d;
    }

    @Override // T.C
    public final long k() {
        return this.f3714c;
    }
}
