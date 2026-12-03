package p032m0;

import T.B;
import T.C;
import T.D;

/* JADX INFO: loaded from: classes.dex */
public final class a implements f, C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f3678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f3680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3681i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3682j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f3683k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f3684l;

    public a(long j2, long j3, int i2, int i3, boolean z2) {
        this.f3673a = j2;
        this.f3674b = j3;
        this.f3675c = i3 == -1 ? 1 : i3;
        this.f3677e = i2;
        this.f3679g = z2;
        if (j2 == -1) {
            this.f3676d = -1L;
            this.f3678f = -9223372036854775807L;
        } else {
            long j4 = j2 - j3;
            this.f3676d = j4;
            this.f3678f = (Math.max(0L, j4) * 8000000) / ((long) i2);
        }
        this.f3680h = j3;
        this.f3681i = i2;
        this.f3682j = i3;
        this.f3683k = z2;
        this.f3684l = j2 == -1 ? -1L : j2;
    }

    @Override // p032m0.f
    public final long b(long j2) {
        return (Math.max(0L, j2 - this.f3674b) * 8000000) / ((long) this.f3677e);
    }

    @Override // p032m0.f
    public final long d() {
        return this.f3684l;
    }

    @Override // T.C
    public final boolean f() {
        return this.f3676d != -1 || this.f3679g;
    }

    @Override // T.C
    public final B h(long j2) {
        long j3 = this.f3676d;
        long j4 = this.f3674b;
        if (j3 == -1 && !this.f3679g) {
            D d2 = new D(0L, j4);
            return new B(d2, d2);
        }
        int i2 = this.f3677e;
        long j5 = this.f3675c;
        long jMin = (((((long) i2) * j2) / 8000000) / j5) * j5;
        if (j3 != -1) {
            jMin = Math.min(jMin, j3 - j5);
        }
        long jMax = Math.max(jMin, 0L) + j4;
        long jMax2 = (Math.max(0L, jMax - j4) * 8000000) / ((long) i2);
        D d3 = new D(jMax2, jMax);
        if (j3 != -1 && jMax2 < j2) {
            long j6 = jMax + j5;
            if (j6 < this.f3673a) {
                return new B(d3, new D((Math.max(0L, j6 - j4) * 8000000) / ((long) i2), j6));
            }
        }
        return new B(d3, d3);
    }

    @Override // p032m0.f
    public final int j() {
        return this.f3681i;
    }

    @Override // T.C
    public final long k() {
        return this.f3678f;
    }
}
