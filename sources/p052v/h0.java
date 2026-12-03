package p052v;

import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h0 f5220c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5222b;

    static {
        h0 h0Var = new h0(0L, 0L);
        new h0(Long.MAX_VALUE, Long.MAX_VALUE);
        new h0(Long.MAX_VALUE, 0L);
        new h0(0L, Long.MAX_VALUE);
        f5220c = h0Var;
    }

    public h0(long j2, long j3) {
        k.c(j2 >= 0);
        k.c(j3 >= 0);
        this.f5221a = j2;
        this.f5222b = j3;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005d A[RETURN] */
    public final long a(long j2, long j3, long j4) {
        long j5 = this.f5221a;
        long j6 = this.f5222b;
        if (j5 == 0 && j6 == 0) {
            return j2;
        }
        int i2 = w.f4543a;
        long j7 = j2 - j5;
        if (((j5 ^ j2) & (j2 ^ j7)) < 0) {
            j7 = Long.MIN_VALUE;
        }
        long j8 = j2 + j6;
        if (((j6 ^ j8) & (j2 ^ j8)) < 0) {
            j8 = Long.MAX_VALUE;
        }
        boolean z2 = false;
        boolean z3 = j7 <= j3 && j3 <= j8;
        if (j7 <= j4 && j4 <= j8) {
            z2 = true;
        }
        if (z3 && z2) {
            if (Math.abs(j3 - j2) <= Math.abs(j4 - j2)) {
                return j3;
            }
            return j4;
        }
        if (!z3) {
            if (z2) {
                return j4;
            }
            return j7;
        }
        return j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h0.class == obj.getClass()) {
            h0 h0Var = (h0) obj;
            if (this.f5221a == h0Var.f5221a && this.f5222b == h0Var.f5222b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f5221a) * 31) + ((int) this.f5222b);
    }
}
