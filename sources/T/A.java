package T;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Serializable f2261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2264g;

    public boolean a(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        if ((i2 & (-2097152)) != -2097152 || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return false;
        }
        this.f2258a = i3;
        this.f2261d = AbstractC0099b.f2314s[3 - i4];
        int i7 = AbstractC0099b.f2315t[i6];
        this.f2260c = i7;
        if (i3 == 2) {
            this.f2260c = i7 / 2;
        } else if (i3 == 0) {
            this.f2260c = i7 / 4;
        }
        int i8 = (i2 >>> 9) & 1;
        int i9 = 1152;
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalArgumentException();
                }
                i9 = 384;
            }
        } else if (i3 != 3) {
            i9 = 576;
        }
        this.f2264g = i9;
        if (i4 == 3) {
            int i10 = i3 == 3 ? AbstractC0099b.f2316u[i5 - 1] : AbstractC0099b.f2317v[i5 - 1];
            this.f2263f = i10;
            this.f2259b = (((i10 * 12) / this.f2260c) + i8) * 4;
        } else {
            if (i3 == 3) {
                int i11 = i4 == 2 ? AbstractC0099b.f2318w[i5 - 1] : AbstractC0099b.f2319x[i5 - 1];
                this.f2263f = i11;
                this.f2259b = ((i11 * 144) / this.f2260c) + i8;
            } else {
                int i12 = AbstractC0099b.f2320y[i5 - 1];
                this.f2263f = i12;
                this.f2259b = (((i4 == 1 ? 72 : 144) * i12) / this.f2260c) + i8;
            }
        }
        this.f2262e = ((i2 >> 6) & 3) == 3 ? 1 : 2;
        return true;
    }
}
