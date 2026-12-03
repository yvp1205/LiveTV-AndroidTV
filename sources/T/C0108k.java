package T;

import java.util.Arrays;

/* JADX INFO: renamed from: T.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0108k implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f2364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f2365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f2366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f2367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f2368f;

    public C0108k(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f2364b = iArr;
        this.f2365c = jArr;
        this.f2366d = jArr2;
        this.f2367e = jArr3;
        int length = iArr.length;
        this.f2363a = length;
        if (length > 0) {
            this.f2368f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f2368f = 0L;
        }
    }

    @Override // T.C
    public final boolean f() {
        return true;
    }

    @Override // T.C
    public final B h(long j2) {
        long[] jArr = this.f2367e;
        int iE = p044r.w.e(jArr, j2, true);
        long j3 = jArr[iE];
        long[] jArr2 = this.f2365c;
        D d2 = new D(j3, jArr2[iE]);
        if (j3 >= j2 || iE == this.f2363a - 1) {
            return new B(d2, d2);
        }
        int i2 = iE + 1;
        return new B(d2, new D(jArr[i2], jArr2[i2]));
    }

    @Override // T.C
    public final long k() {
        return this.f2368f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.f2363a + ", sizes=" + Arrays.toString(this.f2364b) + ", offsets=" + Arrays.toString(this.f2365c) + ", timeUs=" + Arrays.toString(this.f2367e) + ", durationsUs=" + Arrays.toString(this.f2366d) + ")";
    }
}
