package M;

import p037o.C0136n;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends n {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f1458t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f1459u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public C.d f1460v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int[] f1461w;

    public a(p048t.h hVar, p048t.k kVar, C0136n c0136n, int i2, Object obj, long j2, long j3, long j4, long j5, long j6) {
        super(hVar, kVar, c0136n, i2, obj, j2, j3, j6);
        this.f1458t = j4;
        this.f1459u = j5;
    }

    public final int c(int i2) {
        int[] iArr = this.f1461w;
        p044r.k.h(iArr);
        return iArr[i2];
    }
}
