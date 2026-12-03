package p032m0;

import T.B;
import T.D;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f3707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f3708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3711e;

    public g(long[] jArr, long[] jArr2, long j2, long j3, int i2) {
        this.f3707a = jArr;
        this.f3708b = jArr2;
        this.f3709c = j2;
        this.f3710d = j3;
        this.f3711e = i2;
    }

    @Override // p032m0.f
    public final long b(long j2) {
        return this.f3707a[w.e(this.f3708b, j2, true)];
    }

    @Override // p032m0.f
    public final long d() {
        return this.f3710d;
    }

    @Override // T.C
    public final boolean f() {
        return true;
    }

    @Override // T.C
    public final B h(long j2) {
        long[] jArr = this.f3707a;
        int iE = w.e(jArr, j2, true);
        long j3 = jArr[iE];
        long[] jArr2 = this.f3708b;
        D d2 = new D(j3, jArr2[iE]);
        if (j3 >= j2 || iE == jArr.length - 1) {
            return new B(d2, d2);
        }
        int i2 = iE + 1;
        return new B(d2, new D(jArr[i2], jArr2[i2]));
    }

    @Override // p032m0.f
    public final int j() {
        return this.f3711e;
    }

    @Override // T.C
    public final long k() {
        return this.f3709c;
    }
}
