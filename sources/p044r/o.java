package p044r;

import B.z;
import S0.M;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final char[] f4525d = {'\r', '\n'};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final char[] f4526e = {'\n'};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final M f4527f = M.i(5, StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f4528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4530c;

    public o() {
        this.f4528a = w.f4548f;
    }

    public final int A() {
        byte[] bArr = this.f4528a;
        int i2 = this.f4529b;
        int i3 = i2 + 1;
        this.f4529b = i3;
        int i4 = (bArr[i2] & 255) << 8;
        this.f4529b = i2 + 2;
        return (bArr[i3] & 255) | i4;
    }

    public final long B() {
        int i2;
        int i3;
        long j2 = this.f4528a[this.f4529b];
        int i4 = 7;
        while (true) {
            if (i4 >= 0) {
                int i5 = 1 << i4;
                if ((((long) i5) & j2) == 0) {
                    if (i4 < 6) {
                        j2 &= (long) (i5 - 1);
                        i3 = 7 - i4;
                        break;
                    }
                    if (i4 == 7) {
                        i3 = 1;
                        break;
                    }
                } else {
                    i4--;
                }
            }
            i3 = 0;
            break;
        }
        if (i3 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j2);
        }
        for (i2 = 1; i2 < i3; i2++) {
            byte b2 = this.f4528a[this.f4529b + i2];
            if ((b2 & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j2);
            }
            j2 = (j2 << 6) | ((long) (b2 & 63));
        }
        this.f4529b += i3;
        return j2;
    }

    public final Charset C() {
        if (a() >= 3) {
            byte[] bArr = this.f4528a;
            int i2 = this.f4529b;
            if (bArr[i2] == -17 && bArr[i2 + 1] == -69 && bArr[i2 + 2] == -65) {
                this.f4529b = i2 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (a() < 2) {
            return null;
        }
        byte[] bArr2 = this.f4528a;
        int i3 = this.f4529b;
        byte b2 = bArr2[i3];
        if (b2 == -2 && bArr2[i3 + 1] == -1) {
            this.f4529b = i3 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b2 != -1 || bArr2[i3 + 1] != -2) {
            return null;
        }
        this.f4529b = i3 + 2;
        return StandardCharsets.UTF_16LE;
    }

    public final void D(int i2) {
        byte[] bArr = this.f4528a;
        if (bArr.length < i2) {
            bArr = new byte[i2];
        }
        E(bArr, i2);
    }

    public final void E(byte[] bArr, int i2) {
        this.f4528a = bArr;
        this.f4530c = i2;
        this.f4529b = 0;
    }

    public final void F(int i2) {
        k.c(i2 >= 0 && i2 <= this.f4528a.length);
        this.f4530c = i2;
    }

    public final void G(int i2) {
        k.c(i2 >= 0 && i2 <= this.f4530c);
        this.f4529b = i2;
    }

    public final void H(int i2) {
        G(this.f4529b + i2);
    }

    public final int a() {
        return this.f4530c - this.f4529b;
    }

    public final void b(int i2) {
        byte[] bArr = this.f4528a;
        if (i2 > bArr.length) {
            this.f4528a = Arrays.copyOf(bArr, i2);
        }
    }

    public final char c(Charset charset) {
        k.b("Unsupported charset: " + charset, f4527f.contains(charset));
        return (char) (d(charset) >> 16);
    }

    public final int d(Charset charset) {
        byte b2;
        int i2;
        byte b3;
        byte b4;
        if ((charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) && a() >= 1) {
            long j2 = this.f4528a[this.f4529b] & 255;
            char c2 = (char) j2;
            a.c(((long) c2) == j2, "Out of range: %s", j2);
            b2 = (byte) c2;
            i2 = 1;
        } else {
            i2 = 2;
            if ((charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) && a() >= 2) {
                byte[] bArr = this.f4528a;
                int i3 = this.f4529b;
                b3 = bArr[i3];
                b4 = bArr[i3 + 1];
            } else {
                if (!charset.equals(StandardCharsets.UTF_16LE) || a() < 2) {
                    return 0;
                }
                byte[] bArr2 = this.f4528a;
                int i4 = this.f4529b;
                b3 = bArr2[i4 + 1];
                b4 = bArr2[i4];
            }
            b2 = (byte) ((char) ((b4 & 255) | (b3 << 8)));
        }
        long j3 = b2;
        char c3 = (char) j3;
        a.c(((long) c3) == j3, "Out of range: %s", j3);
        return (c3 << 16) + i2;
    }

    public final int e() {
        return this.f4528a[this.f4529b] & 255;
    }

    public final void f(byte[] bArr, int i2, int i3) {
        System.arraycopy(this.f4528a, this.f4529b, bArr, i2, i3);
        this.f4529b += i3;
    }

    public final char g(Charset charset, char[] cArr) {
        int iD = d(charset);
        if (iD != 0) {
            char c2 = (char) (iD >> 16);
            for (char c3 : cArr) {
                if (c3 == c2) {
                    this.f4529b += iD & 65535;
                    return c2;
                }
            }
        }
        return (char) 0;
    }

    public final int h() {
        byte[] bArr = this.f4528a;
        int i2 = this.f4529b;
        int i3 = i2 + 1;
        this.f4529b = i3;
        int i4 = (bArr[i2] & 255) << 24;
        int i5 = i2 + 2;
        this.f4529b = i5;
        int i6 = ((bArr[i3] & 255) << 16) | i4;
        int i7 = i2 + 3;
        this.f4529b = i7;
        int i8 = i6 | ((bArr[i5] & 255) << 8);
        this.f4529b = i2 + 4;
        return (bArr[i7] & 255) | i8;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c6 A[SYNTHETIC] */
    public final String i(Charset charset) {
        int i2;
        byte[] bArr;
        k.b("Unsupported charset: " + charset, f4527f.contains(charset));
        if (a() == 0) {
            return null;
        }
        Charset charset2 = StandardCharsets.US_ASCII;
        if (!charset.equals(charset2)) {
            C();
        }
        if (charset.equals(StandardCharsets.UTF_8) || charset.equals(charset2)) {
            i2 = 1;
        } else {
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i2 = 2;
        }
        int i3 = this.f4529b;
        while (true) {
            int i4 = this.f4530c;
            if (i3 >= i4 - (i2 - 1)) {
                i3 = i4;
                break;
            }
            if ((charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) && w.H(this.f4528a[i3])) {
                break;
            }
            if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                byte[] bArr2 = this.f4528a;
                if (bArr2[i3] == 0 && w.H(bArr2[i3 + 1])) {
                    break;
                }
                if (charset.equals(StandardCharsets.UTF_16LE)) {
                    bArr = this.f4528a;
                    if (bArr[i3 + 1] == 0 && w.H(bArr[i3])) {
                        break;
                    }
                }
                i3 += i2;
            } else {
                if (charset.equals(StandardCharsets.UTF_16LE)) {
                    bArr = this.f4528a;
                    if (bArr[i3 + 1] == 0) {
                        continue;
                    }
                }
                i3 += i2;
            }
        }
        String strS = s(i3 - this.f4529b, charset);
        if (this.f4529b != this.f4530c && g(charset, f4525d) == '\r') {
            g(charset, f4526e);
        }
        return strS;
    }

    public final int j() {
        byte[] bArr = this.f4528a;
        int i2 = this.f4529b;
        int i3 = i2 + 1;
        this.f4529b = i3;
        int i4 = bArr[i2] & 255;
        int i5 = i2 + 2;
        this.f4529b = i5;
        int i6 = ((bArr[i3] & 255) << 8) | i4;
        int i7 = i2 + 3;
        this.f4529b = i7;
        int i8 = i6 | ((bArr[i5] & 255) << 16);
        this.f4529b = i2 + 4;
        return ((bArr[i7] & 255) << 24) | i8;
    }

    public final long k() {
        byte[] bArr = this.f4528a;
        int i2 = this.f4529b;
        int i3 = i2 + 1;
        this.f4529b = i3;
        long j2 = ((long) bArr[i2]) & 255;
        int i4 = i2 + 2;
        this.f4529b = i4;
        long j3 = j2 | ((((long) bArr[i3]) & 255) << 8);
        int i5 = i2 + 3;
        this.f4529b = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 16);
        int i6 = i2 + 4;
        this.f4529b = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 24);
        int i7 = i2 + 5;
        this.f4529b = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 32);
        int i8 = i2 + 6;
        this.f4529b = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 40);
        int i9 = i2 + 7;
        this.f4529b = i9;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 48);
        this.f4529b = i2 + 8;
        return ((((long) bArr[i9]) & 255) << 56) | j8;
    }

    public final long l() {
        byte[] bArr = this.f4528a;
        int i2 = this.f4529b;
        int i3 = i2 + 1;
        this.f4529b = i3;
        long j2 = ((long) bArr[i2]) & 255;
        int i4 = i2 + 2;
        this.f4529b = i4;
        long j3 = j2 | ((((long) bArr[i3]) & 255) << 8);
        int i5 = i2 + 3;
        this.f4529b = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 16);
        this.f4529b = i2 + 4;
        return ((((long) bArr[i5]) & 255) << 24) | j4;
    }

    public final int m() {
        int iJ = j();
        if (iJ >= 0) {
            return iJ;
        }
        throw new IllegalStateException(z.h("Top bit not zero: ", iJ));
    }

    public final int n() {
        byte[] bArr = this.f4528a;
        int i2 = this.f4529b;
        int i3 = i2 + 1;
        this.f4529b = i3;
        int i4 = bArr[i2] & 255;
        this.f4529b = i2 + 2;
        return ((bArr[i3] & 255) << 8) | i4;
    }

    public final long o() {
        byte[] bArr = this.f4528a;
        int i2 = this.f4529b;
        int i3 = i2 + 1;
        this.f4529b = i3;
        long j2 = (((long) bArr[i2]) & 255) << 56;
        int i4 = i2 + 2;
        this.f4529b = i4;
        long j3 = j2 | ((((long) bArr[i3]) & 255) << 48);
        int i5 = i2 + 3;
        this.f4529b = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 40);
        int i6 = i2 + 4;
        this.f4529b = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 32);
        int i7 = i2 + 5;
        this.f4529b = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 24);
        int i8 = i2 + 6;
        this.f4529b = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 16);
        int i9 = i2 + 7;
        this.f4529b = i9;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 8);
        this.f4529b = i2 + 8;
        return (((long) bArr[i9]) & 255) | j8;
    }

    public final String p() {
        if (a() == 0) {
            return null;
        }
        int i2 = this.f4529b;
        while (i2 < this.f4530c && this.f4528a[i2] != 0) {
            i2++;
        }
        byte[] bArr = this.f4528a;
        int i3 = this.f4529b;
        int i4 = w.f4543a;
        String str = new String(bArr, i3, i2 - i3, StandardCharsets.UTF_8);
        this.f4529b = i2;
        if (i2 < this.f4530c) {
            this.f4529b = i2 + 1;
        }
        return str;
    }

    public final String q(int i2) {
        if (i2 == 0) {
            return "";
        }
        int i3 = this.f4529b;
        int i4 = (i3 + i2) - 1;
        int i5 = (i4 >= this.f4530c || this.f4528a[i4] != 0) ? i2 : i2 - 1;
        byte[] bArr = this.f4528a;
        int i6 = w.f4543a;
        String str = new String(bArr, i3, i5, StandardCharsets.UTF_8);
        this.f4529b += i2;
        return str;
    }

    public final short r() {
        byte[] bArr = this.f4528a;
        int i2 = this.f4529b;
        int i3 = i2 + 1;
        this.f4529b = i3;
        int i4 = (bArr[i2] & 255) << 8;
        this.f4529b = i2 + 2;
        return (short) ((bArr[i3] & 255) | i4);
    }

    public final String s(int i2, Charset charset) {
        String str = new String(this.f4528a, this.f4529b, i2, charset);
        this.f4529b += i2;
        return str;
    }

    public final int t() {
        return (u() << 21) | (u() << 14) | (u() << 7) | u();
    }

    public final int u() {
        byte[] bArr = this.f4528a;
        int i2 = this.f4529b;
        this.f4529b = i2 + 1;
        return bArr[i2] & 255;
    }

    public final int v() {
        byte[] bArr = this.f4528a;
        int i2 = this.f4529b;
        int i3 = i2 + 1;
        this.f4529b = i3;
        int i4 = (bArr[i2] & 255) << 8;
        this.f4529b = i2 + 2;
        int i5 = (bArr[i3] & 255) | i4;
        this.f4529b = i2 + 4;
        return i5;
    }

    public final long w() {
        byte[] bArr = this.f4528a;
        int i2 = this.f4529b;
        int i3 = i2 + 1;
        this.f4529b = i3;
        long j2 = (((long) bArr[i2]) & 255) << 24;
        int i4 = i2 + 2;
        this.f4529b = i4;
        long j3 = j2 | ((((long) bArr[i3]) & 255) << 16);
        int i5 = i2 + 3;
        this.f4529b = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 8);
        this.f4529b = i2 + 4;
        return (((long) bArr[i5]) & 255) | j4;
    }

    public final int x() {
        byte[] bArr = this.f4528a;
        int i2 = this.f4529b;
        int i3 = i2 + 1;
        this.f4529b = i3;
        int i4 = (bArr[i2] & 255) << 16;
        int i5 = i2 + 2;
        this.f4529b = i5;
        int i6 = ((bArr[i3] & 255) << 8) | i4;
        this.f4529b = i2 + 3;
        return (bArr[i5] & 255) | i6;
    }

    public final int y() {
        int iH = h();
        if (iH >= 0) {
            return iH;
        }
        throw new IllegalStateException(z.h("Top bit not zero: ", iH));
    }

    public final long z() {
        long jO = o();
        if (jO >= 0) {
            return jO;
        }
        throw new IllegalStateException("Top bit not zero: " + jO);
    }

    public o(int i2) {
        this.f4528a = new byte[i2];
        this.f4530c = i2;
    }

    public o(byte[] bArr) {
        this.f4528a = bArr;
        this.f4530c = bArr.length;
    }

    public o(byte[] bArr, int i2) {
        this.f4528a = bArr;
        this.f4530c = i2;
    }
}
