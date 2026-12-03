package T;

import android.util.Base64;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: T.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0099b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f2297a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f2298b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f2299c = {1, 2, 3, 6};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f2300d = {48000, 44100, 32000};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f2301e = {24000, 22050, 16000};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f2302f = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f2303g = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f2304h = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f2305i = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f2306j = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f2307k = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f2308l = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    public static final int[] m = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f2309n = {5, 8, 10, 12};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f2310o = {6, 9, 12, 15};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f2311p = {2, 4, 6, 8};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f2312q = {9, 11, 13, 16};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f2313r = {5, 8, 10, 12};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String[] f2314s = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int[] f2315t = {44100, 48000, 32000};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f2316u = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int[] f2317v = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[] f2318w = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f2319x = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f2320y = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    public static byte[] a(int i2, int i3) {
        int i4 = -1;
        for (int i5 = 0; i5 < 13; i5++) {
            if (i2 == f2297a[i5]) {
                i4 = i5;
            }
        }
        int i6 = -1;
        for (int i7 = 0; i7 < 16; i7++) {
            if (i3 == f2298b[i7]) {
                i6 = i7;
            }
        }
        if (i2 != -1 && i6 != -1) {
            return b(2, i4, i6);
        }
        throw new IllegalArgumentException("Invalid sample rate or number of channels: " + i2 + ", " + i3);
    }

    public static byte[] b(int i2, int i3, int i4) {
        return new byte[]{(byte) (((i2 << 3) & 248) | ((i3 >> 1) & 7)), (byte) (((i3 << 7) & 128) | ((i4 << 3) & 120))};
    }

    public static ArrayList c(byte[] bArr) {
        long j2 = (((long) (((bArr[11] & 255) << 8) | (bArr[10] & 255))) * 1000000000) / 48000;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j2).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static boolean d(p044r.o oVar, u uVar, int i2, s sVar) {
        long jW = oVar.w();
        long j2 = jW >>> 16;
        if (j2 != i2) {
            return false;
        }
        boolean z2 = (j2 & 1) == 1;
        int i3 = (int) ((jW >> 12) & 15);
        int i4 = (int) ((jW >> 8) & 15);
        int i5 = (int) ((jW >> 4) & 15);
        int i6 = (int) ((jW >> 1) & 7);
        boolean z3 = (jW & 1) == 1;
        if (i5 <= 7) {
            if (i5 != uVar.f2393g - 1) {
                return false;
            }
        } else if (i5 > 10 || uVar.f2393g != 2) {
            return false;
        }
        if (!(i6 == 0 || i6 == uVar.f2395i) || z3) {
            return false;
        }
        try {
            long jB = oVar.B();
            if (!z2) {
                jB *= (long) uVar.f2388b;
            }
            sVar.f2383a = jB;
            int iV = v(i3, oVar);
            if (iV == -1 || iV > uVar.f2388b) {
                return false;
            }
            int i7 = uVar.f2391e;
            if (i4 != 0) {
                if (i4 <= 11) {
                    if (i4 != uVar.f2392f) {
                        return false;
                    }
                } else if (i4 != 12) {
                    if (i4 > 14) {
                        return false;
                    }
                    int iA = oVar.A();
                    if (i4 == 14) {
                        iA *= 10;
                    }
                    if (iA != i7) {
                        return false;
                    }
                } else if (oVar.u() * 1000 != i7) {
                    return false;
                }
            }
            int iU = oVar.u();
            int i8 = oVar.f4529b;
            byte[] bArr = oVar.f4528a;
            int i9 = i8 - 1;
            int i10 = 0;
            for (int i11 = oVar.f4529b; i11 < i9; i11++) {
                i10 = p044r.w.f4557p[i10 ^ (bArr[i11] & 255)];
            }
            int i12 = p044r.w.f4543a;
            return iU == i10;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static void e(String str, boolean z2) throws p037o.D {
        if (!z2) {
            throw p037o.D.a(null, str);
        }
    }

    public static void f(long j2, p044r.o oVar, I[] iArr) {
        int i2;
        int iU;
        while (true) {
            if (oVar.a() <= 1) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (oVar.a() == 0) {
                    i2 = -1;
                    break;
                }
                int iU2 = oVar.u();
                i3 += iU2;
                if (iU2 != 255) {
                    i2 = i3;
                    break;
                }
            }
            int i4 = 0;
            do {
                if (oVar.a() == 0) {
                    i4 = -1;
                    break;
                } else {
                    iU = oVar.u();
                    i4 += iU;
                }
            } while (iU == 255);
            int i5 = oVar.f4529b + i4;
            if (i4 == -1 || i4 > oVar.a()) {
                p044r.k.w("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i5 = oVar.f4530c;
            } else if (i2 == 4 && i4 >= 8) {
                int iU3 = oVar.u();
                int iA = oVar.A();
                int iH = iA == 49 ? oVar.h() : 0;
                int iU4 = oVar.u();
                if (iA == 47) {
                    oVar.H(1);
                }
                boolean z2 = iU3 == 181 && (iA == 49 || iA == 47) && iU4 == 3;
                if (iA == 49) {
                    z2 &= iH == 1195456820;
                }
                if (z2) {
                    g(j2, oVar, iArr);
                }
            }
            oVar.G(i5);
        }
    }

    public static void g(long j2, p044r.o oVar, I[] iArr) {
        int iU = oVar.u();
        if ((iU & 64) != 0) {
            oVar.H(1);
            int i2 = (iU & 31) * 3;
            int i3 = oVar.f4529b;
            for (I i4 : iArr) {
                oVar.G(i3);
                i4.c(oVar, i2, 0);
                p044r.k.g(j2 != -9223372036854775807L);
                i4.d(j2, 1, i2, 0, null);
            }
        }
    }

    public static int h(int i2, int i3) {
        int i4 = i3 / 2;
        if (i2 < 0 || i2 >= 3 || i3 < 0 || i4 >= 19) {
            return -1;
        }
        int i5 = f2300d[i2];
        if (i5 == 44100) {
            return ((i3 % 2) + f2304h[i4]) * 2;
        }
        int i6 = f2303g[i4];
        return i5 == 32000 ? i6 * 6 : i6 * 4;
    }

    public static void i(int i2, p044r.o oVar) {
        oVar.D(7);
        byte[] bArr = oVar.f4528a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i2 >> 16) & 255);
        bArr[5] = (byte) ((i2 >> 8) & 255);
        bArr[6] = (byte) (i2 & 255);
    }

    public static int j(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if ((i2 & (-2097152)) != -2097152 || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return -1;
        }
        int i8 = f2315t[i6];
        if (i3 == 2) {
            i8 /= 2;
        } else if (i3 == 0) {
            i8 /= 4;
        }
        int i9 = (i2 >>> 9) & 1;
        if (i4 == 3) {
            return ((((i3 == 3 ? f2316u[i5 - 1] : f2317v[i5 - 1]) * 12) / i8) + i9) * 4;
        }
        if (i3 == 3) {
            i7 = i4 == 2 ? f2318w[i5 - 1] : f2319x[i5 - 1];
        } else {
            i7 = f2320y[i5 - 1];
        }
        if (i3 == 3) {
            return ((i7 * 144) / i8) + i9;
        }
        return (((i4 == 1 ? 72 : 144) * i7) / i8) + i9;
    }

    public static K k(byte[] bArr) {
        byte b2 = bArr[0];
        if (b2 == 127 || b2 == 100 || b2 == 64 || b2 == 113) {
            return new K(bArr, bArr.length);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        byte b3 = bArrCopyOf[0];
        if (b3 == -2 || b3 == -1 || b3 == 37 || b3 == -14 || b3 == -24) {
            for (int i2 = 0; i2 < bArrCopyOf.length - 1; i2 += 2) {
                byte b4 = bArrCopyOf[i2];
                int i3 = i2 + 1;
                bArrCopyOf[i2] = bArrCopyOf[i3];
                bArrCopyOf[i3] = b4;
            }
        }
        K k2 = new K(bArrCopyOf, bArrCopyOf.length);
        if (bArrCopyOf[0] == 31) {
            K k3 = new K(bArrCopyOf, bArrCopyOf.length);
            while (k3.b() >= 16) {
                k3.t(2);
                int i4 = k3.i(14) & 16383;
                int iMin = Math.min(8 - k2.f2291d, 14);
                int i5 = k2.f2291d;
                int i6 = (8 - i5) - iMin;
                byte[] bArr2 = k2.f2289b;
                int i7 = k2.f2290c;
                byte b5 = (byte) (((65280 >> i5) | ((1 << i6) - 1)) & bArr2[i7]);
                bArr2[i7] = b5;
                int i8 = 14 - iMin;
                bArr2[i7] = (byte) (b5 | ((i4 >>> i8) << i6));
                int i9 = i7 + 1;
                while (i8 > 8) {
                    k2.f2289b[i9] = (byte) (i4 >>> (i8 - 8));
                    i8 -= 8;
                    i9++;
                }
                int i10 = 8 - i8;
                byte[] bArr3 = k2.f2289b;
                byte b6 = (byte) (bArr3[i9] & ((1 << i10) - 1));
                bArr3[i9] = b6;
                bArr3[i9] = (byte) (((i4 & ((1 << i8) - 1)) << i10) | b6);
                k2.t(14);
                k2.a();
            }
        }
        k2.p(bArrCopyOf, bArrCopyOf.length);
        return k2;
    }

    public static long l(byte b2, byte b3) {
        int i2;
        int i3;
        int i4 = b2 & 255;
        int i5 = b2 & 3;
        if (i5 != 0) {
            i2 = 2;
            if (i5 != 1 && i5 != 2) {
                i2 = b3 & 63;
            }
        } else {
            i2 = 1;
        }
        int i6 = i4 >> 3;
        int i7 = i6 & 3;
        if (i6 >= 16) {
            i3 = 2500 << i7;
        } else if (i6 >= 12) {
            i3 = 10000 << (i6 & 1);
        } else {
            i3 = i7 == 3 ? 60000 : 10000 << i7;
        }
        return ((long) i2) * ((long) i3);
    }

    public static int m(K k2) throws p037o.D {
        int i2 = k2.i(4);
        if (i2 == 15) {
            if (k2.b() >= 24) {
                return k2.i(24);
            }
            throw p037o.D.a(null, "AAC header insufficient data");
        }
        if (i2 < 13) {
            return f2297a[i2];
        }
        throw p037o.D.a(null, "AAC header wrong Sampling Frequency Index");
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0188  */
    public static C0100c n(K k2) {
        int iH;
        int i2;
        int i3;
        int i4;
        String str;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iG = k2.g();
        k2.t(40);
        boolean z2 = k2.i(5) > 10;
        k2.q(iG);
        int[] iArr = f2302f;
        int[] iArr2 = f2300d;
        int i14 = -1;
        if (z2) {
            k2.t(16);
            int i15 = k2.i(2);
            if (i15 == 0) {
                i14 = 0;
            } else if (i15 == 1) {
                i14 = 1;
            } else if (i15 == 2) {
                i14 = 2;
            }
            k2.t(3);
            iH = (k2.i(11) + 1) * 2;
            int i16 = k2.i(2);
            if (i16 == 3) {
                i8 = f2301e[k2.i(2)];
                i7 = 3;
                i9 = 6;
            } else {
                i7 = k2.i(2);
                int i17 = f2299c[i7];
                i8 = iArr2[i16];
                i9 = i17;
            }
            i4 = i9 * 256;
            int i18 = (iH * i8) / (i9 * 32);
            int i19 = k2.i(3);
            boolean zH = k2.h();
            i3 = iArr[i19] + (zH ? 1 : 0);
            k2.t(10);
            if (k2.h()) {
                k2.t(8);
            }
            if (i19 == 0) {
                k2.t(5);
                if (k2.h()) {
                    k2.t(8);
                }
            }
            if (i14 == 1 && k2.h()) {
                k2.t(16);
            }
            if (k2.h()) {
                if (i19 > 2) {
                    k2.t(2);
                }
                if ((i19 & 1) == 0 || i19 <= 2) {
                    i11 = 6;
                } else {
                    i11 = 6;
                    k2.t(6);
                }
                if ((i19 & 4) != 0) {
                    k2.t(i11);
                }
                if (zH && k2.h()) {
                    k2.t(5);
                }
                if (i14 == 0) {
                    if (k2.h()) {
                        i12 = 6;
                        k2.t(6);
                    } else {
                        i12 = 6;
                    }
                    if (i19 == 0 && k2.h()) {
                        k2.t(i12);
                    }
                    if (k2.h()) {
                        k2.t(i12);
                    }
                    int i20 = k2.i(2);
                    if (i20 == 1) {
                        k2.t(5);
                        i13 = 2;
                    } else {
                        if (i20 == 2) {
                            k2.t(12);
                        } else if (i20 == 3) {
                            int i21 = k2.i(5);
                            if (k2.h()) {
                                k2.t(5);
                                if (k2.h()) {
                                    k2.t(4);
                                }
                                if (k2.h()) {
                                    k2.t(4);
                                }
                                if (k2.h()) {
                                    k2.t(4);
                                }
                                if (k2.h()) {
                                    k2.t(4);
                                }
                                if (k2.h()) {
                                    k2.t(4);
                                }
                                if (k2.h()) {
                                    k2.t(4);
                                }
                                if (k2.h()) {
                                    k2.t(4);
                                }
                                if (k2.h()) {
                                    if (k2.h()) {
                                        k2.t(4);
                                    }
                                    if (k2.h()) {
                                        k2.t(4);
                                    }
                                }
                            }
                            if (k2.h()) {
                                k2.t(5);
                                if (k2.h()) {
                                    k2.t(7);
                                    if (k2.h()) {
                                        k2.t(8);
                                        i13 = 2;
                                    } else {
                                        i13 = 2;
                                    }
                                } else {
                                    i13 = 2;
                                }
                            } else {
                                i13 = 2;
                            }
                            k2.t((i21 + i13) * 8);
                            k2.c();
                        }
                        i13 = 2;
                    }
                    if (i19 < i13) {
                        if (k2.h()) {
                            k2.t(14);
                        }
                        if (i19 == 0 && k2.h()) {
                            k2.t(14);
                        }
                    }
                    if (k2.h()) {
                        if (i7 == 0) {
                            k2.t(5);
                        } else {
                            for (int i22 = 0; i22 < i9; i22++) {
                                if (k2.h()) {
                                    k2.t(5);
                                }
                            }
                        }
                    }
                }
            }
            if (k2.h()) {
                k2.t(5);
                if (i19 == 2) {
                    k2.t(4);
                }
                if (i19 >= 6) {
                    k2.t(2);
                }
                if (k2.h()) {
                    k2.t(8);
                }
                if (i19 == 0 && k2.h()) {
                    k2.t(8);
                }
                if (i16 < 3) {
                    k2.s();
                }
            }
            if (i14 == 0 && i7 != 3) {
                k2.s();
            }
            if (i14 == 2 && (i7 == 3 || k2.h())) {
                i10 = 6;
                k2.t(6);
            } else {
                i10 = 6;
            }
            str = (k2.h() && k2.i(i10) == 1 && k2.i(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i6 = i8;
            i5 = i18;
        } else {
            k2.t(32);
            int i23 = k2.i(2);
            String str2 = i23 == 3 ? null : "audio/ac3";
            int i24 = k2.i(6);
            int i25 = f2303g[i24 / 2] * 1000;
            iH = h(i23, i24);
            k2.t(8);
            int i26 = k2.i(3);
            if ((i26 & 1) == 0 || i26 == 1) {
                i2 = 2;
            } else {
                i2 = 2;
                k2.t(2);
            }
            if ((i26 & 4) != 0) {
                k2.t(i2);
            }
            if (i26 == i2) {
                k2.t(i2);
            }
            i14 = i23 < 3 ? iArr2[i23] : -1;
            i3 = iArr[i26] + (k2.h() ? 1 : 0);
            i4 = 1536;
            str = str2;
            i5 = i25;
            i6 = i14;
        }
        return new C0100c(str, i3, i6, iH, i4, i5);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    public static R.e o(K k2) {
        int i2;
        int i3;
        int i4 = k2.i(16);
        int i5 = k2.i(16);
        if (i5 == 65535) {
            i5 = k2.i(24);
            i2 = 7;
        } else {
            i2 = 4;
        }
        int i6 = i5 + i2;
        if (i4 == 44097) {
            i6 += 2;
        }
        if (k2.i(2) == 3) {
            do {
                k2.i(2);
            } while (k2.h());
        }
        int i7 = k2.i(10);
        if (k2.h() && k2.i(3) > 0) {
            k2.t(2);
        }
        int i8 = k2.h() ? 48000 : 44100;
        int i9 = k2.i(4);
        int[] iArr = f2305i;
        if (i8 == 44100 && i9 == 13) {
            i3 = iArr[i9];
        } else if (i8 != 48000 || i9 >= 14) {
            i3 = 0;
        } else {
            int i10 = iArr[i9];
            int i11 = i7 % 5;
            if (i11 == 1) {
                if (i9 != 3 || i9 == 8) {
                    i3 = i10 + 1;
                } else {
                    i3 = i10;
                }
            } else if (i11 != 2) {
                if (i11 == 3) {
                    if (i9 != 3) {
                    }
                    i3 = i10 + 1;
                } else if (i11 == 4 && (i9 == 3 || i9 == 8 || i9 == 11)) {
                    i3 = i10 + 1;
                } else {
                    i3 = i10;
                }
            } else if (i9 == 8 || i9 == 11) {
                i3 = i10 + 1;
            } else {
                i3 = i10;
            }
        }
        return new R.e(i8, i6, i3);
    }

    public static C0098a p(K k2, boolean z2) throws p037o.D {
        int i2 = k2.i(5);
        if (i2 == 31) {
            i2 = k2.i(6) + 32;
        }
        int iM = m(k2);
        int i3 = k2.i(4);
        String strH = B.z.h("mp4a.40.", i2);
        if (i2 == 5 || i2 == 29) {
            iM = m(k2);
            int i4 = k2.i(5);
            if (i4 == 31) {
                i4 = k2.i(6) + 32;
            }
            i2 = i4;
            if (i2 == 22) {
                i3 = k2.i(4);
            }
        }
        if (z2) {
            if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4 && i2 != 6 && i2 != 7 && i2 != 17) {
                switch (i2) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw p037o.D.c("Unsupported audio object type: " + i2);
                }
            }
            if (k2.h()) {
                p044r.k.w("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (k2.h()) {
                k2.t(14);
            }
            boolean zH = k2.h();
            if (i3 == 0) {
                throw new UnsupportedOperationException();
            }
            if (i2 == 6 || i2 == 20) {
                k2.t(3);
            }
            if (zH) {
                if (i2 == 22) {
                    k2.t(16);
                }
                if (i2 == 17 || i2 == 19 || i2 == 20 || i2 == 23) {
                    k2.t(3);
                }
                k2.t(1);
            }
            switch (i2) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int i5 = k2.i(2);
                    if (i5 == 2 || i5 == 3) {
                        throw p037o.D.c("Unsupported epConfig: " + i5);
                    }
                    break;
            }
        }
        int i6 = f2298b[i3];
        if (i6 != -1) {
            return new C0098a(iM, i6, strH);
        }
        throw p037o.D.a(null, null);
    }

    public static void q(K k2, C0101d c0101d) throws p037o.D {
        int i2 = k2.i(5);
        k2.t(2);
        if (k2.h()) {
            k2.t(5);
        }
        if (i2 >= 7 && i2 <= 10) {
            k2.s();
        }
        if (k2.h()) {
            int i3 = k2.i(3);
            if (c0101d.f2327a == -1 && i2 >= 0 && i2 <= 15 && (i3 == 0 || i3 == 1)) {
                c0101d.f2327a = i2;
            }
            if (k2.h()) {
                y(k2);
            }
        }
    }

    public static void r(K k2, C0101d c0101d) throws p037o.D {
        k2.t(2);
        boolean zH = k2.h();
        int i2 = k2.i(8);
        for (int i3 = 0; i3 < i2; i3++) {
            k2.t(2);
            if (k2.h()) {
                k2.t(5);
            }
            if (zH) {
                k2.t(24);
            } else {
                if (k2.h()) {
                    if (!k2.h()) {
                        k2.t(4);
                    }
                    c0101d.f2328b = k2.i(6) + 1;
                }
                k2.t(4);
            }
        }
        if (k2.h()) {
            k2.t(3);
            if (k2.h()) {
                y(k2);
            }
        }
    }

    public static int s(K k2, int[] iArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < 3 && k2.h(); i3++) {
            i2++;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            i4 += 1 << iArr[i5];
        }
        return k2.i(iArr[i2]) + i4;
    }

    public static p037o.B t(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str = (String) list.get(i2);
            int i3 = p044r.w.f4543a;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                p044r.k.w("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(p014f0.a.d(new p044r.o(Base64.decode(strArrSplit[1], 0))));
                } catch (RuntimeException e2) {
                    p044r.k.x("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new p027k0.a(strArrSplit[0], strArrSplit[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new p037o.B(arrayList);
    }

    public static p037o.B u(p pVar, boolean z2) {
        A0.a aVar = z2 ? null : p020h0.h.f2979p;
        p044r.o oVar = new p044r.o(10);
        p037o.B bY = null;
        int i2 = 0;
        while (true) {
            try {
                pVar.B(oVar.f4528a, 0, 10);
                oVar.G(0);
                if (oVar.x() != 4801587) {
                    break;
                }
                oVar.H(3);
                int iT = oVar.t();
                int i3 = iT + 10;
                if (bY == null) {
                    byte[] bArr = new byte[i3];
                    System.arraycopy(oVar.f4528a, 0, bArr, 0, 10);
                    pVar.B(bArr, 10, iT);
                    bY = new p020h0.h(aVar).Y(bArr, i3);
                } else {
                    pVar.C(iT);
                }
                i2 += i3;
            } catch (EOFException unused) {
            }
        }
        pVar.o();
        pVar.C(i2);
        if (bY == null || bY.f3943j.length == 0) {
            return null;
        }
        return bY;
    }

    public static int v(int i2, p044r.o oVar) {
        switch (i2) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i2 - 2);
            case 6:
                return oVar.u() + 1;
            case 7:
                return oVar.A() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i2 - 8);
            default:
                return -1;
        }
    }

    public static C.d w(p044r.o oVar) {
        oVar.H(1);
        int iX = oVar.x();
        long j2 = ((long) oVar.f4529b) + ((long) iX);
        int i2 = iX / 18;
        long[] jArrCopyOf = new long[i2];
        long[] jArrCopyOf2 = new long[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            long jO = oVar.o();
            if (jO == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i3);
                break;
            }
            jArrCopyOf[i3] = jO;
            jArrCopyOf2[i3] = oVar.o();
            oVar.H(2);
        }
        oVar.H((int) (j2 - ((long) oVar.f4529b)));
        return new C.d(13, jArrCopyOf, jArrCopyOf2);
    }

    public static A.c x(p044r.o oVar, boolean z2, boolean z3) throws p037o.D {
        if (z2) {
            z(3, oVar, false);
        }
        oVar.s((int) oVar.l(), StandardCharsets.UTF_8);
        long jL = oVar.l();
        String[] strArr = new String[(int) jL];
        for (int i2 = 0; i2 < jL; i2++) {
            strArr[i2] = oVar.s((int) oVar.l(), StandardCharsets.UTF_8);
        }
        if (z3 && (oVar.u() & 1) == 0) {
            throw p037o.D.a(null, "framing bit expected to be set");
        }
        return new A.c(strArr, 24);
    }

    public static void y(K k2) throws p037o.D {
        int i2 = k2.i(6);
        if (i2 < 2 || i2 > 42) {
            throw p037o.D.c(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(i2)));
        }
        k2.t(i2 * 8);
    }

    public static boolean z(int i2, p044r.o oVar, boolean z2) throws p037o.D {
        if (oVar.a() < 7) {
            if (z2) {
                return false;
            }
            throw p037o.D.a(null, "too short header: " + oVar.a());
        }
        if (oVar.u() != i2) {
            if (z2) {
                return false;
            }
            throw p037o.D.a(null, "expected header type " + Integer.toHexString(i2));
        }
        if (oVar.u() == 118 && oVar.u() == 111 && oVar.u() == 114 && oVar.u() == 98 && oVar.u() == 105 && oVar.u() == 115) {
            return true;
        }
        if (z2) {
            return false;
        }
        throw p037o.D.a(null, "expected characters 'vorbis'");
    }
}
