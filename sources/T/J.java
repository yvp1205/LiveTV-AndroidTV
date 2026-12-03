package T;

/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f2281a = new byte[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2287g;

    public final void a(I i2, H h2) {
        if (this.f2283c > 0) {
            i2.d(this.f2284d, this.f2285e, this.f2286f, this.f2287g, h2);
            this.f2283c = 0;
        }
    }

    public final void b(I i2, long j2, int i3, int i4, int i5, H h2) {
        p044r.k.f("TrueHD chunk samples must be contiguous in the sample queue.", this.f2287g <= i4 + i5);
        if (this.f2282b) {
            int i6 = this.f2283c;
            int i7 = i6 + 1;
            this.f2283c = i7;
            if (i6 == 0) {
                this.f2284d = j2;
                this.f2285e = i3;
                this.f2286f = 0;
            }
            this.f2286f += i4;
            this.f2287g = i5;
            if (i7 >= 16) {
                a(i2, h2);
            }
        }
    }

    public final void c(p pVar) {
        if (this.f2282b) {
            return;
        }
        byte[] bArr = this.f2281a;
        int i2 = 0;
        pVar.B(bArr, 0, 10);
        pVar.o();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b2 = bArr[7];
            if ((b2 & 254) == 186) {
                i2 = 40 << ((bArr[((b2 & 255) == 187 ? 1 : 0) != 0 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (i2 == 0) {
            return;
        }
        this.f2282b = true;
    }
}
