package p035n0;

import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f3935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f3937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f3938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f3940f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f3941g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f3942h;

    public u(r rVar, long[] jArr, int[] iArr, int i2, long[] jArr2, int[] iArr2, long j2) {
        k.c(iArr.length == jArr2.length);
        k.c(jArr.length == jArr2.length);
        k.c(iArr2.length == jArr2.length);
        this.f3935a = rVar;
        this.f3937c = jArr;
        this.f3938d = iArr;
        this.f3939e = i2;
        this.f3940f = jArr2;
        this.f3941g = iArr2;
        this.f3942h = j2;
        this.f3936b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public final int a(long j2) {
        long[] jArr = this.f3940f;
        for (int iA = w.a(jArr, j2, true); iA < jArr.length; iA++) {
            if ((this.f3941g[iA] & 1) != 0) {
                return iA;
            }
        }
        return -1;
    }
}
