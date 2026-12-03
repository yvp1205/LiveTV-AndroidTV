package p037o;

import B.z;
import java.util.Arrays;
import p044r.w;

/* JADX INFO: renamed from: o.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0128f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0128f f4061h = new C0128f(1, 2, 3, -1, -1, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f4065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4067f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4068g;

    static {
        z.j(0, 1, 2, 3, 4);
        w.E(5);
    }

    public C0128f(int i2, int i3, int i4, int i5, int i6, byte[] bArr) {
        this.f4062a = i2;
        this.f4063b = i3;
        this.f4064c = i4;
        this.f4065d = bArr;
        this.f4066e = i5;
        this.f4067f = i6;
    }

    public static String a(int i2) {
        if (i2 == -1) {
            return "Unset color range";
        }
        if (i2 != 1) {
            return i2 != 2 ? z.h("Undefined color range ", i2) : "Limited range";
        }
        return "Full range";
    }

    public static String b(int i2) {
        if (i2 == -1) {
            return "Unset color space";
        }
        if (i2 == 6) {
            return "BT2020";
        }
        if (i2 != 1) {
            return i2 != 2 ? z.h("Undefined color space ", i2) : "BT601";
        }
        return "BT709";
    }

    public static String c(int i2) {
        if (i2 == -1) {
            return "Unset color transfer";
        }
        if (i2 == 10) {
            return "Gamma 2.2";
        }
        if (i2 == 1) {
            return "Linear";
        }
        if (i2 == 2) {
            return "sRGB";
        }
        if (i2 == 3) {
            return "SDR SMPTE 170M";
        }
        if (i2 != 6) {
            return i2 != 7 ? z.h("Undefined color transfer ", i2) : "HLG";
        }
        return "ST2084 PQ";
    }

    public static boolean e(C0128f c0128f) {
        if (c0128f == null) {
            return true;
        }
        int i2 = c0128f.f4062a;
        if (i2 != -1 && i2 != 1 && i2 != 2) {
            return false;
        }
        int i3 = c0128f.f4063b;
        if (i3 != -1 && i3 != 2) {
            return false;
        }
        int i4 = c0128f.f4064c;
        if ((i4 != -1 && i4 != 3) || c0128f.f4065d != null) {
            return false;
        }
        int i5 = c0128f.f4067f;
        if (i5 != -1 && i5 != 8) {
            return false;
        }
        int i6 = c0128f.f4066e;
        return i6 == -1 || i6 == 8;
    }

    public static int f(int i2) {
        if (i2 == 1) {
            return 1;
        }
        if (i2 != 9) {
            return (i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int g(int i2) {
        if (i2 == 1) {
            return 3;
        }
        if (i2 == 4) {
            return 10;
        }
        if (i2 == 13) {
            return 2;
        }
        if (i2 == 16) {
            return 6;
        }
        if (i2 != 18) {
            return (i2 == 6 || i2 == 7) ? 3 : -1;
        }
        return 7;
    }

    public final boolean d() {
        return (this.f4062a == -1 || this.f4063b == -1 || this.f4064c == -1) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0128f.class == obj.getClass()) {
            C0128f c0128f = (C0128f) obj;
            if (this.f4062a == c0128f.f4062a && this.f4063b == c0128f.f4063b && this.f4064c == c0128f.f4064c && Arrays.equals(this.f4065d, c0128f.f4065d) && this.f4066e == c0128f.f4066e && this.f4067f == c0128f.f4067f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f4068g == 0) {
            this.f4068g = ((((Arrays.hashCode(this.f4065d) + ((((((527 + this.f4062a) * 31) + this.f4063b) * 31) + this.f4064c) * 31)) * 31) + this.f4066e) * 31) + this.f4067f;
        }
        return this.f4068g;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ColorInfo(");
        sb.append(b(this.f4062a));
        sb.append(", ");
        sb.append(a(this.f4063b));
        sb.append(", ");
        sb.append(c(this.f4064c));
        sb.append(", ");
        sb.append(this.f4065d != null);
        sb.append(", ");
        String str2 = "NA";
        int i2 = this.f4066e;
        if (i2 != -1) {
            str = i2 + "bit Luma";
        } else {
            str = "NA";
        }
        sb.append(str);
        sb.append(", ");
        int i3 = this.f4067f;
        if (i3 != -1) {
            str2 = i3 + "bit Chroma";
        }
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }
}
