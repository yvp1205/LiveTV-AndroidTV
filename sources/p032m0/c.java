package p032m0;

import T.B;
import T.D;
import android.util.Pair;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f3685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f3686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3687c;

    public c(long j2, long[] jArr, long[] jArr2) {
        this.f3685a = jArr;
        this.f3686b = jArr2;
        this.f3687c = j2 == -9223372036854775807L ? w.J(jArr2[jArr2.length - 1]) : j2;
    }

    public static Pair a(long j2, long[] jArr, long[] jArr2) {
        int iE = w.e(jArr, j2, true);
        long j3 = jArr[iE];
        long j4 = jArr2[iE];
        int i2 = iE + 1;
        if (i2 == jArr.length) {
            return Pair.create(Long.valueOf(j3), Long.valueOf(j4));
        }
        long j5 = jArr[i2];
        return Pair.create(Long.valueOf(j2), Long.valueOf(((long) ((j5 == j3 ? 0.0d : (j2 - j3) / (j5 - j3)) * (jArr2[i2] - j4))) + j4));
    }

    @Override // p032m0.f
    public final long b(long j2) {
        return w.J(((Long) a(j2, this.f3685a, this.f3686b).second).longValue());
    }

    @Override // p032m0.f
    public final long d() {
        return -1L;
    }

    @Override // T.C
    public final boolean f() {
        return true;
    }

    @Override // T.C
    public final B h(long j2) {
        Pair pairA = a(w.V(w.j(j2, 0L, this.f3687c)), this.f3686b, this.f3685a);
        D d2 = new D(w.J(((Long) pairA.first).longValue()), ((Long) pairA.second).longValue());
        return new B(d2, d2);
    }

    @Override // p032m0.f
    public final int j() {
        return -2147483647;
    }

    @Override // T.C
    public final long k() {
        return this.f3687c;
    }
}
