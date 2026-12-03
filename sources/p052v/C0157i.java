package p052v;

/* JADX INFO: renamed from: v.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0157i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f5225c = -9223372036854775807L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f5226d = -9223372036854775807L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f5228f = -9223372036854775807L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f5229g = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f5232j = 0.97f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f5231i = 1.03f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f5233k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f5234l = -9223372036854775807L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f5227e = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f5230h = -9223372036854775807L;
    public long m = -9223372036854775807L;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f5235n = -9223372036854775807L;

    public C0157i(long j2, long j3) {
        this.f5223a = j2;
        this.f5224b = j3;
    }

    public final void a() {
        long j2;
        long j3 = this.f5225c;
        if (j3 != -9223372036854775807L) {
            j2 = this.f5226d;
            if (j2 == -9223372036854775807L) {
                long j4 = this.f5228f;
                if (j4 != -9223372036854775807L && j3 < j4) {
                    j3 = j4;
                }
                j2 = this.f5229g;
                if (j2 == -9223372036854775807L || j3 <= j2) {
                    j2 = j3;
                }
            }
        } else {
            j2 = -9223372036854775807L;
        }
        if (this.f5227e == j2) {
            return;
        }
        this.f5227e = j2;
        this.f5230h = j2;
        this.m = -9223372036854775807L;
        this.f5235n = -9223372036854775807L;
        this.f5234l = -9223372036854775807L;
    }
}
