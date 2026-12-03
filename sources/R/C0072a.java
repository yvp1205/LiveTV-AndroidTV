package R;

import java.util.Arrays;

/* JADX INFO: renamed from: R.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0072a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f1966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f1967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f1968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f1969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f1970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f1971f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean[] f1972g = new boolean[15];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1973h;

    public final boolean a() {
        return this.f1969d > 15 && this.f1973h == 0;
    }

    public final void b(long j2) {
        long j3 = this.f1969d;
        if (j3 == 0) {
            this.f1966a = j2;
        } else if (j3 == 1) {
            long j4 = j2 - this.f1966a;
            this.f1967b = j4;
            this.f1971f = j4;
            this.f1970e = 1L;
        } else {
            long j5 = j2 - this.f1968c;
            int i2 = (int) (j3 % 15);
            long jAbs = Math.abs(j5 - this.f1967b);
            boolean[] zArr = this.f1972g;
            if (jAbs <= 1000000) {
                this.f1970e++;
                this.f1971f += j5;
                if (zArr[i2]) {
                    zArr[i2] = false;
                    this.f1973h--;
                }
            } else if (!zArr[i2]) {
                zArr[i2] = true;
                this.f1973h++;
            }
        }
        this.f1969d++;
        this.f1968c = j2;
    }

    public final void c() {
        this.f1969d = 0L;
        this.f1970e = 0L;
        this.f1971f = 0L;
        this.f1973h = 0;
        Arrays.fill(this.f1972g, false);
    }
}
