package T;

/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f2289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2292e;

    public K() {
        this.f2288a = 1;
        this.f2289b = p044r.w.f4548f;
    }

    public void a() {
        int i2;
        int i3;
        switch (this.f2288a) {
            case 1:
                int i4 = this.f2290c;
                p044r.k.g(i4 >= 0 && (i4 < (i2 = this.f2292e) || (i4 == i2 && this.f2291d == 0)));
                break;
            default:
                int i5 = this.f2291d;
                p044r.k.g(i5 >= 0 && (i5 < (i3 = this.f2290c) || (i5 == i3 && this.f2292e == 0)));
                break;
        }
    }

    public int b() {
        return ((this.f2292e - this.f2290c) * 8) - this.f2291d;
    }

    public void c() {
        if (this.f2291d == 0) {
            return;
        }
        this.f2291d = 0;
        this.f2290c++;
        a();
    }

    public boolean d(int i2) {
        int i3 = this.f2291d;
        int i4 = i2 / 8;
        int i5 = i3 + i4;
        int i6 = (this.f2292e + i2) - (i4 * 8);
        if (i6 > 7) {
            i5++;
            i6 -= 8;
        }
        while (true) {
            i3++;
            if (i3 > i5 || i5 >= this.f2290c) {
                break;
            }
            if (r(i3)) {
                i5++;
                i3 += 2;
            }
        }
        int i7 = this.f2290c;
        if (i5 >= i7) {
            return i5 == i7 && i6 == 0;
        }
        return true;
    }

    public boolean e() {
        int i2 = this.f2291d;
        int i3 = this.f2292e;
        int i4 = 0;
        while (this.f2291d < this.f2290c && !h()) {
            i4++;
        }
        boolean z2 = this.f2291d == this.f2290c;
        this.f2291d = i2;
        this.f2292e = i3;
        return !z2 && d((i4 * 2) + 1);
    }

    public int f() {
        p044r.k.g(this.f2291d == 0);
        return this.f2290c;
    }

    public int g() {
        return (this.f2290c * 8) + this.f2291d;
    }

    public boolean h() {
        switch (this.f2288a) {
            case 0:
                boolean z2 = (((this.f2289b[this.f2291d] & 255) >> this.f2292e) & 1) == 1;
                t(1);
                return z2;
            case 1:
                boolean z3 = (this.f2289b[this.f2290c] & (128 >> this.f2291d)) != 0;
                s();
                return z3;
            default:
                boolean z4 = (this.f2289b[this.f2291d] & (128 >> this.f2292e)) != 0;
                s();
                return z4;
        }
    }

    public int i(int i2) {
        switch (this.f2288a) {
            case 0:
                int i3 = this.f2291d;
                int iMin = Math.min(i2, 8 - this.f2292e);
                byte[] bArr = this.f2289b;
                int i4 = i3 + 1;
                int i5 = ((bArr[i3] & 255) >> this.f2292e) & (255 >> (8 - iMin));
                while (iMin < i2) {
                    i5 |= (bArr[i4] & 255) << iMin;
                    iMin += 8;
                    i4++;
                }
                int i6 = i5 & ((-1) >>> (32 - i2));
                t(i2);
                return i6;
            case 1:
                if (i2 == 0) {
                    return 0;
                }
                this.f2291d += i2;
                int i7 = 0;
                while (true) {
                    int i8 = this.f2291d;
                    if (i8 <= 8) {
                        byte[] bArr2 = this.f2289b;
                        int i9 = this.f2290c;
                        int i10 = ((-1) >>> (32 - i2)) & (i7 | ((bArr2[i9] & 255) >> (8 - i8)));
                        if (i8 == 8) {
                            this.f2291d = 0;
                            this.f2290c = i9 + 1;
                        }
                        a();
                        return i10;
                    }
                    int i11 = i8 - 8;
                    this.f2291d = i11;
                    byte[] bArr3 = this.f2289b;
                    int i12 = this.f2290c;
                    this.f2290c = i12 + 1;
                    i7 |= (bArr3[i12] & 255) << i11;
                }
                break;
            default:
                this.f2292e += i2;
                int i13 = 0;
                while (true) {
                    int i14 = this.f2292e;
                    int i15 = 2;
                    if (i14 <= 8) {
                        byte[] bArr4 = this.f2289b;
                        int i16 = this.f2291d;
                        int i17 = ((-1) >>> (32 - i2)) & (i13 | ((bArr4[i16] & 255) >> (8 - i14)));
                        if (i14 == 8) {
                            this.f2292e = 0;
                            this.f2291d = i16 + (r(i16 + 1) ? 2 : 1);
                        }
                        a();
                        return i17;
                    }
                    int i18 = i14 - 8;
                    this.f2292e = i18;
                    byte[] bArr5 = this.f2289b;
                    int i19 = this.f2291d;
                    i13 |= (bArr5[i19] & 255) << i18;
                    if (!r(i19 + 1)) {
                        i15 = 1;
                    }
                    this.f2291d = i19 + i15;
                }
                break;
        }
    }

    public void j(byte[] bArr, int i2) {
        int i3 = i2 >> 3;
        for (int i4 = 0; i4 < i3; i4++) {
            byte[] bArr2 = this.f2289b;
            int i5 = this.f2290c;
            int i6 = i5 + 1;
            this.f2290c = i6;
            byte b2 = bArr2[i5];
            int i7 = this.f2291d;
            byte b3 = (byte) (b2 << i7);
            bArr[i4] = b3;
            bArr[i4] = (byte) (((255 & bArr2[i6]) >> (8 - i7)) | b3);
        }
        int i8 = i2 & 7;
        if (i8 == 0) {
            return;
        }
        byte b4 = (byte) (bArr[i3] & (255 >> i8));
        bArr[i3] = b4;
        int i9 = this.f2291d;
        if (i9 + i8 > 8) {
            byte[] bArr3 = this.f2289b;
            int i10 = this.f2290c;
            this.f2290c = i10 + 1;
            bArr[i3] = (byte) (b4 | ((bArr3[i10] & 255) << i9));
            this.f2291d = i9 - 8;
        }
        int i11 = this.f2291d + i8;
        this.f2291d = i11;
        byte[] bArr4 = this.f2289b;
        int i12 = this.f2290c;
        bArr[i3] = (byte) (((byte) (((255 & bArr4[i12]) >> (8 - i11)) << (8 - i8))) | bArr[i3]);
        if (i11 == 8) {
            this.f2291d = 0;
            this.f2290c = i12 + 1;
        }
        a();
    }

    public long k(int i2) {
        if (i2 <= 32) {
            int i3 = i(i2);
            int i4 = p044r.w.f4543a;
            return 4294967295L & ((long) i3);
        }
        int i5 = i(i2 - 32);
        int i6 = i(32);
        int i7 = p044r.w.f4543a;
        return (4294967295L & ((long) i6)) | ((((long) i5) & 4294967295L) << 32);
    }

    public void l(byte[] bArr, int i2) {
        p044r.k.g(this.f2291d == 0);
        System.arraycopy(this.f2289b, this.f2290c, bArr, 0, i2);
        this.f2290c += i2;
        a();
    }

    public int m() {
        int i2 = 0;
        while (!h()) {
            i2++;
        }
        return ((1 << i2) - 1) + (i2 > 0 ? i(i2) : 0);
    }

    public int n() {
        int iM = m();
        return ((iM + 1) / 2) * (iM % 2 == 0 ? -1 : 1);
    }

    public void o(p044r.o oVar) {
        p(oVar.f4528a, oVar.f4530c);
        q(oVar.f4529b * 8);
    }

    public void p(byte[] bArr, int i2) {
        this.f2289b = bArr;
        this.f2290c = 0;
        this.f2291d = 0;
        this.f2292e = i2;
    }

    public void q(int i2) {
        int i3 = i2 / 8;
        this.f2290c = i3;
        this.f2291d = i2 - (i3 * 8);
        a();
    }

    public boolean r(int i2) {
        if (2 > i2 || i2 >= this.f2290c) {
            return false;
        }
        byte[] bArr = this.f2289b;
        return bArr[i2] == 3 && bArr[i2 + (-2)] == 0 && bArr[i2 - 1] == 0;
    }

    public void s() {
        switch (this.f2288a) {
            case 1:
                int i2 = this.f2291d + 1;
                this.f2291d = i2;
                if (i2 == 8) {
                    this.f2291d = 0;
                    this.f2290c++;
                }
                a();
                break;
            default:
                int i3 = this.f2292e + 1;
                this.f2292e = i3;
                if (i3 == 8) {
                    this.f2292e = 0;
                    int i4 = this.f2291d;
                    this.f2291d = i4 + (r(i4 + 1) ? 2 : 1);
                }
                a();
                break;
        }
    }

    public void t(int i2) {
        int i3;
        switch (this.f2288a) {
            case 0:
                int i4 = i2 / 8;
                int i5 = this.f2291d + i4;
                this.f2291d = i5;
                int i6 = (i2 - (i4 * 8)) + this.f2292e;
                this.f2292e = i6;
                boolean z2 = true;
                if (i6 > 7) {
                    this.f2291d = i5 + 1;
                    this.f2292e = i6 - 8;
                }
                int i7 = this.f2291d;
                if (i7 < 0 || (i7 >= (i3 = this.f2290c) && (i7 != i3 || this.f2292e != 0))) {
                    z2 = false;
                }
                p044r.k.g(z2);
                break;
            case 1:
                int i8 = i2 / 8;
                int i9 = this.f2290c + i8;
                this.f2290c = i9;
                int i10 = (i2 - (i8 * 8)) + this.f2291d;
                this.f2291d = i10;
                if (i10 > 7) {
                    this.f2290c = i9 + 1;
                    this.f2291d = i10 - 8;
                }
                a();
                break;
            default:
                int i11 = this.f2291d;
                int i12 = i2 / 8;
                int i13 = i11 + i12;
                this.f2291d = i13;
                int i14 = (i2 - (i12 * 8)) + this.f2292e;
                this.f2292e = i14;
                if (i14 > 7) {
                    this.f2291d = i13 + 1;
                    this.f2292e = i14 - 8;
                }
                while (true) {
                    i11++;
                    if (i11 > this.f2291d) {
                        a();
                        break;
                    } else if (r(i11)) {
                        this.f2291d++;
                        i11 += 2;
                    }
                }
                break;
        }
    }

    public void u(int i2) {
        p044r.k.g(this.f2291d == 0);
        this.f2290c += i2;
        a();
    }

    public K(byte[] bArr) {
        this.f2288a = 0;
        this.f2289b = bArr;
        this.f2290c = bArr.length;
    }

    public K(byte[] bArr, int i2, int i3) {
        this.f2288a = 3;
        this.f2289b = bArr;
        this.f2291d = i2;
        this.f2290c = i3;
        this.f2292e = 0;
        a();
    }

    public K(byte[] bArr, int i2) {
        this.f2288a = 1;
        this.f2289b = bArr;
        this.f2292e = i2;
    }

    public K(int i2, int i3) {
        this.f2288a = 2;
        this.f2290c = i2;
        this.f2291d = i3;
        this.f2289b = new byte[(i3 * 2) - 1];
        this.f2292e = 0;
    }
}
