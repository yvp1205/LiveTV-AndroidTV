package p059z;

import java.math.RoundingMode;
import java.util.List;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class n extends s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f5897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f5898g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f5899h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f5900i;

    public n(j jVar, long j2, long j3, long j4, long j5, List list, long j6, long j7, long j8) {
        super(jVar, j2, j3);
        this.f5895d = j4;
        this.f5896e = j5;
        this.f5897f = list;
        this.f5900i = j6;
        this.f5898g = j7;
        this.f5899h = j8;
    }

    public final long b(long j2, long j3) {
        long jD = d(j2);
        return jD != -1 ? jD : (int) (f((j3 - this.f5899h) + this.f5900i, j2) - c(j2, j3));
    }

    public final long c(long j2, long j3) {
        long jD = d(j2);
        long j4 = this.f5895d;
        if (jD == -1) {
            long j5 = this.f5898g;
            if (j5 != -9223372036854775807L) {
                return Math.max(j4, f((j3 - this.f5899h) - j5, j2));
            }
        }
        return j4;
    }

    public abstract long d(long j2);

    public final long e(long j2, long j3) {
        long j4 = this.f5910b;
        long j5 = this.f5895d;
        List list = this.f5897f;
        if (list != null) {
            return (((q) list.get((int) (j2 - j5))).f5906b * 1000000) / j4;
        }
        long jD = d(j3);
        return (jD == -1 || j2 != (j5 + jD) - 1) ? (this.f5896e * 1000000) / j4 : j3 - g(j2);
    }

    public final long f(long j2, long j3) {
        long jD = d(j3);
        long j4 = this.f5895d;
        if (jD != 0) {
            if (this.f5897f != null) {
                long j5 = (jD + j4) - 1;
                long j6 = j4;
                while (j6 <= j5) {
                    long j7 = ((j5 - j6) / 2) + j6;
                    long jG = g(j7);
                    if (jG < j2) {
                        j6 = j7 + 1;
                    } else {
                        if (jG <= j2) {
                            return j7;
                        }
                        j5 = j7 - 1;
                    }
                }
                return j6 == j4 ? j6 : j5;
            }
            long j8 = (j2 / ((this.f5896e * 1000000) / this.f5910b)) + j4;
            if (j8 >= j4) {
                return jD == -1 ? j8 : Math.min(j8, (j4 + jD) - 1);
            }
        }
        return j4;
    }

    public final long g(long j2) {
        long j3 = this.f5895d;
        List list = this.f5897f;
        long j4 = list != null ? ((q) list.get((int) (j2 - j3))).f5905a - this.f5911c : (j2 - j3) * this.f5896e;
        int i2 = w.f4543a;
        return w.R(j4, 1000000L, this.f5910b, RoundingMode.DOWN);
    }

    public abstract j h(k kVar, long j2);

    public boolean i() {
        return this.f5897f != null;
    }
}
