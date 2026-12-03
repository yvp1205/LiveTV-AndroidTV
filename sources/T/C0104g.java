package T;

/* JADX INFO: renamed from: T.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0104g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2354d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f2356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f2357g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2358h;

    public C0104g(long j2, long j3, long j4, long j5, long j6, long j7) {
        this.f2351a = j2;
        this.f2352b = j3;
        this.f2355e = j4;
        this.f2356f = j5;
        this.f2357g = j6;
        this.f2353c = j7;
        this.f2358h = a(j3, 0L, j4, j5, j6, j7);
    }

    public static long a(long j2, long j3, long j4, long j5, long j6, long j7) {
        if (j5 + 1 >= j6 || j3 + 1 >= j4) {
            return j5;
        }
        long j8 = (long) ((j2 - j3) * ((j6 - j5) / (j4 - j3)));
        return p044r.w.j(((j8 + j5) - j7) - (j8 / 20), j5, j6 - 1);
    }
}
