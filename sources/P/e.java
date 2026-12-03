package P;

import java.util.Arrays;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1805d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1802a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1803b = 65536;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1806e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a[] f1807f = new a[100];

    public final synchronized void a(int i2) {
        boolean z2 = i2 < this.f1804c;
        this.f1804c = i2;
        if (z2) {
            b();
        }
    }

    public final synchronized void b() {
        int iMax = Math.max(0, w.f(this.f1804c, this.f1803b) - this.f1805d);
        int i2 = this.f1806e;
        if (iMax >= i2) {
            return;
        }
        Arrays.fill(this.f1807f, iMax, i2, (Object) null);
        this.f1806e = iMax;
    }
}
