package p044r;

import java.math.RoundingMode;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f4538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThreadLocal f4541d = new ThreadLocal();

    public t(long j2) {
        f(j2);
    }

    public final synchronized long a(long j2) {
        if (j2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (!e()) {
                long jLongValue = this.f4538a;
                if (jLongValue == 9223372036854775806L) {
                    Long l2 = (Long) this.f4541d.get();
                    l2.getClass();
                    jLongValue = l2.longValue();
                }
                this.f4539b = jLongValue - j2;
                notifyAll();
            }
            this.f4540c = j2;
            return j2 + this.f4539b;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long b(long j2) {
        if (j2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j3 = this.f4540c;
            if (j3 != -9223372036854775807L) {
                int i2 = w.f4543a;
                long jR = w.R(j3, 90000L, 1000000L, RoundingMode.DOWN);
                long j4 = (4294967296L + jR) / 8589934592L;
                long j5 = ((j4 - 1) * 8589934592L) + j2;
                long j6 = (j4 * 8589934592L) + j2;
                j2 = Math.abs(j5 - jR) < Math.abs(j6 - jR) ? j5 : j6;
            }
            long j7 = j2;
            int i3 = w.f4543a;
            return a(w.R(j7, 1000000L, 90000L, RoundingMode.DOWN));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long c(long j2) {
        if (j2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j3 = this.f4540c;
            if (j3 != -9223372036854775807L) {
                int i2 = w.f4543a;
                long jR = w.R(j3, 90000L, 1000000L, RoundingMode.DOWN);
                long j4 = jR / 8589934592L;
                long j5 = (j4 * 8589934592L) + j2;
                j2 = j5 >= jR ? j5 : ((j4 + 1) * 8589934592L) + j2;
            }
            long j6 = j2;
            int i3 = w.f4543a;
            return a(w.R(j6, 1000000L, 90000L, RoundingMode.DOWN));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long d() {
        long j2;
        j2 = this.f4538a;
        if (j2 == Long.MAX_VALUE || j2 == 9223372036854775806L) {
            j2 = -9223372036854775807L;
        }
        return j2;
    }

    public final synchronized boolean e() {
        return this.f4539b != -9223372036854775807L;
    }

    public final synchronized void f(long j2) {
        this.f4538a = j2;
        this.f4539b = j2 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f4540c = -9223372036854775807L;
    }

    public final synchronized void g(long j2, boolean z2) {
        try {
            k.g(this.f4538a == 9223372036854775806L);
            if (e()) {
                return;
            }
            if (z2) {
                this.f4541d.set(Long.valueOf(j2));
            } else {
                while (!e()) {
                    wait();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
