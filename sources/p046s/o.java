package p046s;

import B.z;
import L.T;
import Q1.i;
import S0.C;
import S0.F;
import S0.I;
import S0.Z;
import S0.r;
import T.K;
import U0.c;
import io.flutter.plugin.editing.l;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.util.Arrays;
import p037o.C0128f;
import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f4711a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f4712b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f4713c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int[] f4714d = new int[10];

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static int b(byte[] bArr, int i2, int i3, boolean[] zArr) {
        int i4 = i3 - i2;
        k.g(i4 >= 0);
        if (i4 == 0) {
            return i3;
        }
        if (zArr[0]) {
            a(zArr);
            return i2 - 3;
        }
        if (i4 > 1 && zArr[1] && bArr[i2] == 1) {
            a(zArr);
            return i2 - 2;
        }
        if (i4 > 2 && zArr[2] && bArr[i2] == 0 && bArr[i2 + 1] == 1) {
            a(zArr);
            return i2 - 1;
        }
        int i5 = i3 - 1;
        int i6 = i2 + 2;
        while (i6 < i5) {
            byte b2 = bArr[i6];
            if ((b2 & 254) == 0) {
                int i7 = i6 - 2;
                if (bArr[i7] == 0 && bArr[i6 - 1] == 0 && b2 == 1) {
                    a(zArr);
                    return i7;
                }
                i6 -= 2;
            }
            i6 += 3;
        }
        zArr[0] = i4 <= 2 ? !(i4 != 2 ? !(zArr[1] && bArr[i5] == 1) : !(zArr[2] && bArr[i3 + (-2)] == 0 && bArr[i5] == 1)) : bArr[i3 + (-3)] == 0 && bArr[i3 + (-2)] == 0 && bArr[i5] == 1;
        zArr[1] = i4 <= 1 ? zArr[2] && bArr[i5] == 0 : bArr[i3 + (-2)] == 0 && bArr[i5] == 0;
        zArr[2] = bArr[i5] == 0;
        return i3;
    }

    public static boolean c(byte b2) {
        if (((b2 & 96) >> 5) != 0) {
            return true;
        }
        int i2 = b2 & 31;
        return (i2 == 1 || i2 == 9 || i2 == 14) ? false : true;
    }

    public static l d(K k2) {
        k2.s();
        int i2 = k2.i(6);
        int i3 = k2.i(6);
        k2.i(3);
        return new l(i2, i3);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e A[SYNTHETIC] */
    public static h e(K k2, boolean z2, int i2, h hVar) {
        int[] iArr;
        int i3;
        boolean z3;
        int i4;
        int i5;
        boolean zH;
        int i6;
        int i7;
        int i8;
        int[] iArr2 = new int[6];
        if (!z2) {
            if (hVar != null) {
                int i9 = hVar.f4665a;
                zH = hVar.f4666b;
                i6 = hVar.f4667c;
                i7 = hVar.f4668d;
                iArr2 = hVar.f4669e;
                i3 = i9;
            } else {
                iArr = iArr2;
                i3 = 0;
                z3 = false;
                i4 = 0;
                i5 = 0;
            }
            int i10 = k2.i(8);
            i8 = 0;
            for (int i11 = 0; i11 < i2; i11++) {
                if (k2.h()) {
                    i8 += 88;
                }
                if (k2.h()) {
                    i8 += 8;
                }
            }
            k2.t(i8);
            if (i2 > 0) {
                k2.t((8 - i2) * 2);
            }
            return new h(i3, z3, i4, i5, iArr, i10);
        }
        int i12 = k2.i(2);
        zH = k2.h();
        i6 = k2.i(5);
        i7 = 0;
        for (int i13 = 0; i13 < 32; i13++) {
            if (k2.h()) {
                i7 |= 1 << i13;
            }
        }
        for (int i14 = 0; i14 < 6; i14++) {
            iArr2[i14] = k2.i(8);
        }
        i3 = i12;
        iArr = iArr2;
        z3 = zH;
        i4 = i6;
        i5 = i7;
        int i15 = k2.i(8);
        i8 = 0;
        while (i11 < i2) {
            if (k2.h()) {
                i8 += 88;
            }
            if (k2.h()) {
                i8 += 8;
            }
        }
        k2.t(i8);
        if (i2 > 0) {
            k2.t((8 - i2) * 2);
        }
        return new h(i3, z3, i4, i5, iArr, i15);
    }

    public static i f(byte[] bArr, int i2, int i3) {
        byte b2;
        int i4 = i2 + 2;
        do {
            i3--;
            b2 = bArr[i3];
            if (b2 != 0) {
                break;
            }
        } while (i3 > i4);
        if (b2 == 0 || i3 <= i4) {
            return null;
        }
        K k2 = new K(bArr, i4, i3 + 1);
        while (k2.d(16)) {
            int i5 = k2.i(8);
            int i6 = 0;
            while (i5 == 255) {
                i6 += 255;
                i5 = k2.i(8);
            }
            int i7 = i6 + i5;
            int i8 = k2.i(8);
            int i9 = 0;
            while (i8 == 255) {
                i9 += 255;
                i8 = k2.i(8);
            }
            int i10 = i9 + i8;
            if (i10 == 0 || !k2.d(i10)) {
                return null;
            }
            if (i7 == 176) {
                int iM = k2.m();
                boolean zH = k2.h();
                int iM2 = zH ? k2.m() : 0;
                int iM3 = k2.m();
                int iM4 = -1;
                for (int i11 = 0; i11 <= iM3; i11++) {
                    iM4 = k2.m();
                    k2.m();
                    int i12 = k2.i(6);
                    if (i12 == 63) {
                        return null;
                    }
                    k2.i(i12 == 0 ? Math.max(0, iM - 30) : Math.max(0, (i12 + iM) - 31));
                    if (zH) {
                        int i13 = k2.i(6);
                        if (i13 == 63) {
                            return null;
                        }
                        k2.i(i13 == 0 ? Math.max(0, iM2 - 30) : Math.max(0, (i13 + iM2) - 31));
                    }
                    if (k2.h()) {
                        k2.t(10);
                    }
                }
                return new i(iM4);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:102:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:12:0x004a  */
    /* JADX WARN: Code duplicated, block: B:152:0x0286  */
    /* JADX WARN: Code duplicated, block: B:154:0x0299 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:155:0x029b  */
    /* JADX WARN: Code duplicated, block: B:156:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:160:0x02b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:162:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:168:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:170:0x02ec A[LOOP:12: B:169:0x02ea->B:170:0x02ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:173:0x0300  */
    /* JADX WARN: Code duplicated, block: B:175:0x0306  */
    /* JADX WARN: Code duplicated, block: B:177:0x0310  */
    /* JADX WARN: Code duplicated, block: B:179:0x031c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:181:0x0322  */
    /* JADX WARN: Code duplicated, block: B:183:0x0326  */
    /* JADX WARN: Code duplicated, block: B:184:0x032b  */
    /* JADX WARN: Code duplicated, block: B:187:0x0338  */
    /* JADX WARN: Code duplicated, block: B:190:0x0341  */
    /* JADX WARN: Code duplicated, block: B:192:0x034b  */
    /* JADX WARN: Code duplicated, block: B:193:0x034e  */
    /* JADX WARN: Code duplicated, block: B:196:0x0355  */
    /* JADX WARN: Code duplicated, block: B:197:0x036b  */
    /* JADX WARN: Code duplicated, block: B:198:0x036e  */
    /* JADX WARN: Code duplicated, block: B:199:0x0370  */
    /* JADX WARN: Code duplicated, block: B:204:0x0393  */
    /* JADX WARN: Code duplicated, block: B:207:0x039c  */
    /* JADX WARN: Code duplicated, block: B:210:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:212:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:58:0x010b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0111  */
    /* JADX WARN: Code duplicated, block: B:61:0x0114  */
    /* JADX WARN: Code duplicated, block: B:64:0x011b A[LOOP:0: B:63:0x0119->B:64:0x011b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x0130  */
    /* JADX WARN: Code duplicated, block: B:69:0x014a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x014c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0151  */
    /* JADX WARN: Code duplicated, block: B:74:0x0155  */
    /* JADX WARN: Code duplicated, block: B:76:0x015a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0160  */
    /* JADX WARN: Code duplicated, block: B:80:0x0163  */
    /* JADX WARN: Code duplicated, block: B:82:0x0166  */
    /* JADX WARN: Code duplicated, block: B:84:0x016c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0170  */
    /* JADX WARN: Code duplicated, block: B:87:0x017d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0183 A[LOOP:3: B:89:0x0181->B:90:0x0183, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:92:0x018b  */
    /* JADX WARN: Code duplicated, block: B:93:0x018d  */
    /* JADX WARN: Code duplicated, block: B:98:0x019c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1, types: [int] */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static k g(byte[] bArr, int i2, int i3, T t2) {
        int i4;
        int i5;
        int i6;
        int iM;
        int iM2;
        int i7;
        int i8;
        int i9;
        int i10;
        int iM3;
        int i11;
        int iM4;
        int[] iArr;
        int[] iArrCopyOf;
        int i12;
        int i13;
        int i14;
        boolean z2;
        float f2;
        float f3;
        int i15;
        int i16;
        ?? r20;
        int i17;
        int iF;
        int iG;
        ?? r5;
        i iVar;
        ?? r6;
        int i18;
        int i19;
        int i20;
        int iM5;
        int i21;
        boolean z3;
        int iM6;
        int iM7;
        int[] iArr2;
        int i22;
        int[] iArr3;
        int i23;
        int i24;
        int i25;
        boolean zH;
        int i26;
        int i27;
        int iMin;
        int i28;
        int i29;
        int i30;
        int i31;
        int iMax;
        i iVar2;
        l lVarD = d(new K(bArr, i2, i3));
        K k2 = new K(bArr, i2 + 2, i3);
        k2.t(4);
        int i32 = k2.i(3);
        int i33 = lVarD.f3111b;
        boolean z4 = true;
        boolean z5 = i33 != 0 && i32 == 7;
        if (t2 != null) {
            I i34 = (I) t2.f1237j;
            if (i34.isEmpty()) {
                i4 = 0;
            } else {
                i4 = ((g) i34.get(Math.min(i33, i34.size() - 1))).f4663a;
            }
        } else {
            i4 = 0;
        }
        h hVarE = null;
        if (!z5) {
            k2.s();
            hVarE = e(k2, true, i32, null);
        } else if (t2 != null) {
            i iVar3 = (i) t2.f1238k;
            int[] iArr4 = iVar3.f4672b;
            I i35 = iVar3.f4671a;
            int i36 = iArr4[i4];
            if (i35.size() > i36) {
                hVarE = (h) i35.get(i36);
            }
        }
        h hVar = hVarE;
        k2.m();
        if (z5) {
            int i37 = k2.h() ? k2.i(8) : -1;
            if (t2 != null && (iVar2 = (i) t2.f1239l) != null) {
                I i38 = iVar2.f4671a;
                if (i37 == -1) {
                    i37 = iVar2.f4672b[i4];
                }
                if (i37 != -1 && i38.size() > i37) {
                    j jVar = (j) i38.get(i37);
                    int i39 = jVar.f4673a;
                    i6 = jVar.f4676d;
                    i5 = jVar.f4677e;
                    iM = jVar.f4674b;
                    iM2 = jVar.f4675c;
                }
                iM3 = k2.m();
                if (z5) {
                    i11 = -1;
                } else {
                    if (k2.h()) {
                        i30 = 0;
                    } else {
                        i30 = i32;
                    }
                    iMax = -1;
                    for (i31 = i30; i31 <= i32; i31++) {
                        k2.m();
                        iMax = Math.max(k2.m(), iMax);
                        k2.m();
                    }
                    i11 = iMax;
                }
                k2.m();
                k2.m();
                k2.m();
                k2.m();
                k2.m();
                k2.m();
                if (k2.h()) {
                    if (z5) {
                        zH = k2.h();
                    } else {
                        zH = false;
                    }
                    if (zH) {
                        k2.t(6);
                    } else if (k2.h()) {
                        for (i26 = 0; i26 < 4; i26++) {
                            i27 = 0;
                            while (i27 < 6) {
                                if (k2.h()) {
                                    iMin = Math.min(64, 1 << ((i26 << 1) + 4));
                                    if (i26 > 1) {
                                        k2.n();
                                    }
                                    for (i28 = 0; i28 < iMin; i28++) {
                                        k2.n();
                                    }
                                } else {
                                    k2.m();
                                }
                                if (i26 == 3) {
                                    i29 = 3;
                                } else {
                                    i29 = 1;
                                }
                                i27 += i29;
                            }
                        }
                    }
                }
                k2.t(2);
                if (k2.h()) {
                    k2.t(8);
                    k2.m();
                    k2.m();
                    k2.s();
                }
                iM4 = k2.m();
                iArr = new int[0];
                iArrCopyOf = new int[0];
                i12 = 0;
                i13 = -1;
                i14 = -1;
                while (i12 < iM4) {
                    if (i12 == 0 && k2.h()) {
                        z3 = z4;
                        int i40 = i14 + i13;
                        int iM8 = (1 - ((k2.h() ? 1 : 0) * 2)) * (k2.m() + 1);
                        int i41 = i40 + 1;
                        boolean[] zArr = new boolean[i41];
                        for (int i42 = 0; i42 <= i40; i42++) {
                            if (k2.h()) {
                                zArr[i42] = z3;
                            } else {
                                zArr[i42] = k2.h();
                            }
                        }
                        int[] iArr5 = new int[i41];
                        int[] iArr6 = new int[i41];
                        int i43 = 0;
                        for (int i44 = i13 - 1; i44 >= 0; i44--) {
                            int i45 = iArrCopyOf[i44] + iM8;
                            if (i45 < 0 && zArr[i14 + i44]) {
                                iArr5[i43] = i45;
                                i43++;
                            }
                        }
                        if (iM8 < 0 && zArr[i40]) {
                            iArr5[i43] = iM8;
                            i43++;
                        }
                        int i46 = i43;
                        int[] iArr7 = iArr;
                        for (int i47 = 0; i47 < i14; i47++) {
                            int i48 = iArr7[i47] + iM8;
                            if (i48 < 0 && zArr[i47]) {
                                iArr5[i46] = i48;
                                i46++;
                            }
                        }
                        int[] iArrCopyOf2 = Arrays.copyOf(iArr5, i46);
                        int i49 = 0;
                        for (int i50 = i14 - 1; i50 >= 0; i50--) {
                            int i51 = iArr7[i50] + iM8;
                            if (i51 > 0 && zArr[i50]) {
                                iArr6[i49] = i51;
                                i49++;
                            }
                        }
                        if (iM8 > 0 && zArr[i40]) {
                            iArr6[i49] = iM8;
                            i49++;
                        }
                        int i52 = i49;
                        for (int i53 = 0; i53 < i13; i53++) {
                            int i54 = iArrCopyOf[i53] + iM8;
                            if (i54 > 0 && zArr[i14 + i53]) {
                                iArr6[i52] = i54;
                                i52++;
                            }
                        }
                        iArrCopyOf = Arrays.copyOf(iArr6, i52);
                        i14 = i46;
                        i13 = i52;
                        iArr = iArrCopyOf2;
                    } else {
                        z3 = z4;
                        iM6 = k2.m();
                        iM7 = k2.m();
                        iArr2 = new int[iM6];
                        for (i22 = 0; i22 < iM6; i22++) {
                            if (i22 > 0) {
                                i25 = iArr2[i22 - 1];
                            } else {
                                i25 = 0;
                            }
                            iArr2[i22] = i25 - (k2.m() + 1);
                            k2.s();
                        }
                        iArr3 = new int[iM7];
                        for (i23 = 0; i23 < iM7; i23++) {
                            if (i23 > 0) {
                                i24 = iArr3[i23 - 1];
                            } else {
                                i24 = 0;
                            }
                            iArr3[i23] = k2.m() + 1 + i24;
                            k2.s();
                        }
                        i14 = iM6;
                        iArr = iArr2;
                        iArrCopyOf = iArr3;
                        i13 = iM7;
                    }
                    i12++;
                    z4 = z3;
                    iM4 = iM4;
                    i4 = i4;
                }
                int i55 = i4;
                z2 = z4;
                if (k2.h()) {
                    iM5 = k2.m();
                    for (i21 = 0; i21 < iM5; i21++) {
                        k2.t(iM3 + 5);
                    }
                }
                k2.t(2);
                f2 = 1.0f;
                if (k2.h()) {
                    if (k2.h()) {
                        i18 = k2.i(8);
                        if (i18 == 255) {
                            i19 = k2.i(16);
                            i20 = k2.i(16);
                            if (i19 != 0 && i20 != 0) {
                                f2 = i19 / i20;
                            }
                        } else if (i18 < 17) {
                            f2 = f4712b[i18];
                        } else {
                            z.k(i18, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                        }
                    }
                    if (k2.h()) {
                        k2.s();
                    }
                    if (k2.h()) {
                        k2.t(3);
                        if (k2.h()) {
                            r6 = z2;
                        } else {
                            r6 = 2;
                        }
                        if (k2.h()) {
                            int i56 = k2.i(8);
                            int i57 = k2.i(8);
                            k2.t(8);
                            iF = C0128f.f(i56);
                            iG = C0128f.g(i57);
                            r5 = r6;
                        } else {
                            iF = -1;
                            iG = -1;
                            r5 = r6;
                        }
                    } else if (t2 != null || (iVar = (i) t2.m) == null) {
                        iF = -1;
                        iG = -1;
                        r5 = -1;
                    } else {
                        I i58 = iVar.f4671a;
                        int i59 = iVar.f4672b[i55];
                        if (i58.size() > i59) {
                            l lVar = (l) i58.get(i59);
                            int i60 = lVar.f4688a;
                            int i61 = lVar.f4689b;
                            iG = lVar.f4690c;
                            iF = i60;
                            r5 = i61;
                        } else {
                            iF = -1;
                            iG = -1;
                            r5 = -1;
                        }
                    }
                    if (k2.h()) {
                        k2.m();
                        k2.m();
                    }
                    k2.s();
                    if (k2.h()) {
                        i10 *= 2;
                    }
                    i16 = iF;
                    i17 = iG;
                    f3 = f2;
                    r20 = r5;
                    i15 = i10;
                } else {
                    f3 = 1.0f;
                    i15 = i10;
                    i16 = -1;
                    r20 = -1;
                    i17 = -1;
                }
                return new k(hVar, i9, i8, i7, i15, f3, i11, i16, r20, i17);
            }
            i10 = 0;
            i9 = 0;
            i8 = 0;
            i7 = 0;
            iM3 = k2.m();
            if (z5) {
                if (k2.h()) {
                    i30 = 0;
                } else {
                    i30 = i32;
                }
                iMax = -1;
                while (i31 <= i32) {
                    k2.m();
                    iMax = Math.max(k2.m(), iMax);
                    k2.m();
                }
                i11 = iMax;
            } else {
                i11 = -1;
            }
            k2.m();
            k2.m();
            k2.m();
            k2.m();
            k2.m();
            k2.m();
            if (k2.h()) {
                if (z5) {
                    zH = k2.h();
                } else {
                    zH = false;
                }
                if (zH) {
                    k2.t(6);
                } else if (k2.h()) {
                    while (i26 < 4) {
                        i27 = 0;
                        while (i27 < 6) {
                            if (k2.h()) {
                                k2.m();
                            } else {
                                iMin = Math.min(64, 1 << ((i26 << 1) + 4));
                                if (i26 > 1) {
                                    k2.n();
                                }
                                while (i28 < iMin) {
                                    k2.n();
                                }
                            }
                            if (i26 == 3) {
                                i29 = 3;
                            } else {
                                i29 = 1;
                            }
                            i27 += i29;
                        }
                    }
                }
            }
            k2.t(2);
            if (k2.h()) {
                k2.t(8);
                k2.m();
                k2.m();
                k2.s();
            }
            iM4 = k2.m();
            iArr = new int[0];
            iArrCopyOf = new int[0];
            i12 = 0;
            i13 = -1;
            i14 = -1;
            while (i12 < iM4) {
                if (i12 == 0) {
                    z3 = z4;
                    iM6 = k2.m();
                    iM7 = k2.m();
                    iArr2 = new int[iM6];
                    while (i22 < iM6) {
                        if (i22 > 0) {
                            i25 = iArr2[i22 - 1];
                        } else {
                            i25 = 0;
                        }
                        iArr2[i22] = i25 - (k2.m() + 1);
                        k2.s();
                    }
                    iArr3 = new int[iM7];
                    while (i23 < iM7) {
                        if (i23 > 0) {
                            i24 = iArr3[i23 - 1];
                        } else {
                            i24 = 0;
                        }
                        iArr3[i23] = k2.m() + 1 + i24;
                        k2.s();
                    }
                    i14 = iM6;
                    iArr = iArr2;
                    iArrCopyOf = iArr3;
                    i13 = iM7;
                } else {
                    z3 = z4;
                    iM6 = k2.m();
                    iM7 = k2.m();
                    iArr2 = new int[iM6];
                    while (i22 < iM6) {
                        if (i22 > 0) {
                            i25 = iArr2[i22 - 1];
                        } else {
                            i25 = 0;
                        }
                        iArr2[i22] = i25 - (k2.m() + 1);
                        k2.s();
                    }
                    iArr3 = new int[iM7];
                    while (i23 < iM7) {
                        if (i23 > 0) {
                            i24 = iArr3[i23 - 1];
                        } else {
                            i24 = 0;
                        }
                        iArr3[i23] = k2.m() + 1 + i24;
                        k2.s();
                    }
                    i14 = iM6;
                    iArr = iArr2;
                    iArrCopyOf = iArr3;
                    i13 = iM7;
                }
                i12++;
                z4 = z3;
                iM4 = iM4;
                i4 = i4;
            }
            int i510 = i4;
            z2 = z4;
            if (k2.h()) {
                iM5 = k2.m();
                while (i21 < iM5) {
                    k2.t(iM3 + 5);
                }
            }
            k2.t(2);
            f2 = 1.0f;
            if (k2.h()) {
                if (k2.h()) {
                    i18 = k2.i(8);
                    if (i18 == 255) {
                        i19 = k2.i(16);
                        i20 = k2.i(16);
                        if (i19 != 0) {
                            f2 = i19 / i20;
                        }
                    } else if (i18 < 17) {
                        f2 = f4712b[i18];
                    } else {
                        z.k(i18, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                    }
                }
                if (k2.h()) {
                    k2.s();
                }
                if (k2.h()) {
                    k2.t(3);
                    if (k2.h()) {
                        r6 = z2;
                    } else {
                        r6 = 2;
                    }
                    if (k2.h()) {
                        int i511 = k2.i(8);
                        int i512 = k2.i(8);
                        k2.t(8);
                        iF = C0128f.f(i511);
                        iG = C0128f.g(i512);
                        r5 = r6;
                    } else {
                        iF = -1;
                        iG = -1;
                        r5 = r6;
                    }
                } else if (t2 != null) {
                    iF = -1;
                    iG = -1;
                    r5 = -1;
                } else {
                    iF = -1;
                    iG = -1;
                    r5 = -1;
                }
                if (k2.h()) {
                    k2.m();
                    k2.m();
                }
                k2.s();
                if (k2.h()) {
                    i10 *= 2;
                }
                i16 = iF;
                i17 = iG;
                f3 = f2;
                r20 = r5;
                i15 = i10;
            } else {
                f3 = 1.0f;
                i15 = i10;
                i16 = -1;
                r20 = -1;
                i17 = -1;
            }
            return new k(hVar, i9, i8, i7, i15, f3, i11, i16, r20, i17);
        }
        int iM9 = k2.m();
        if (iM9 == 3) {
            k2.s();
        }
        int iM10 = k2.m();
        int iM11 = k2.m();
        if (k2.h()) {
            int iM12 = k2.m();
            int iM13 = k2.m();
            int iM14 = k2.m();
            int iM15 = k2.m();
            iM10 -= (iM12 + iM13) * ((iM9 == 1 || iM9 == 2) ? 2 : 1);
            iM11 -= (iM14 + iM15) * (iM9 == 1 ? 2 : 1);
        }
        i5 = iM11;
        i6 = iM10;
        iM = k2.m();
        iM2 = k2.m();
        int i62 = iM2;
        i9 = iM;
        i10 = i5;
        i7 = i6;
        i8 = i62;
        iM3 = k2.m();
        if (z5) {
            if (k2.h()) {
                i30 = 0;
            } else {
                i30 = i32;
            }
            iMax = -1;
            while (i31 <= i32) {
                k2.m();
                iMax = Math.max(k2.m(), iMax);
                k2.m();
            }
            i11 = iMax;
        } else {
            i11 = -1;
        }
        k2.m();
        k2.m();
        k2.m();
        k2.m();
        k2.m();
        k2.m();
        if (k2.h()) {
            if (z5) {
                zH = k2.h();
            } else {
                zH = false;
            }
            if (zH) {
                k2.t(6);
            } else if (k2.h()) {
                while (i26 < 4) {
                    i27 = 0;
                    while (i27 < 6) {
                        if (k2.h()) {
                            k2.m();
                        } else {
                            iMin = Math.min(64, 1 << ((i26 << 1) + 4));
                            if (i26 > 1) {
                                k2.n();
                            }
                            while (i28 < iMin) {
                                k2.n();
                            }
                        }
                        if (i26 == 3) {
                            i29 = 3;
                        } else {
                            i29 = 1;
                        }
                        i27 += i29;
                    }
                }
            }
        }
        k2.t(2);
        if (k2.h()) {
            k2.t(8);
            k2.m();
            k2.m();
            k2.s();
        }
        iM4 = k2.m();
        iArr = new int[0];
        iArrCopyOf = new int[0];
        i12 = 0;
        i13 = -1;
        i14 = -1;
        while (i12 < iM4) {
            if (i12 == 0) {
                z3 = z4;
                iM6 = k2.m();
                iM7 = k2.m();
                iArr2 = new int[iM6];
                while (i22 < iM6) {
                    if (i22 > 0) {
                        i25 = iArr2[i22 - 1];
                    } else {
                        i25 = 0;
                    }
                    iArr2[i22] = i25 - (k2.m() + 1);
                    k2.s();
                }
                iArr3 = new int[iM7];
                while (i23 < iM7) {
                    if (i23 > 0) {
                        i24 = iArr3[i23 - 1];
                    } else {
                        i24 = 0;
                    }
                    iArr3[i23] = k2.m() + 1 + i24;
                    k2.s();
                }
                i14 = iM6;
                iArr = iArr2;
                iArrCopyOf = iArr3;
                i13 = iM7;
            } else {
                z3 = z4;
                iM6 = k2.m();
                iM7 = k2.m();
                iArr2 = new int[iM6];
                while (i22 < iM6) {
                    if (i22 > 0) {
                        i25 = iArr2[i22 - 1];
                    } else {
                        i25 = 0;
                    }
                    iArr2[i22] = i25 - (k2.m() + 1);
                    k2.s();
                }
                iArr3 = new int[iM7];
                while (i23 < iM7) {
                    if (i23 > 0) {
                        i24 = iArr3[i23 - 1];
                    } else {
                        i24 = 0;
                    }
                    iArr3[i23] = k2.m() + 1 + i24;
                    k2.s();
                }
                i14 = iM6;
                iArr = iArr2;
                iArrCopyOf = iArr3;
                i13 = iM7;
            }
            i12++;
            z4 = z3;
            iM4 = iM4;
            i4 = i4;
        }
        int i513 = i4;
        z2 = z4;
        if (k2.h()) {
            iM5 = k2.m();
            while (i21 < iM5) {
                k2.t(iM3 + 5);
            }
        }
        k2.t(2);
        f2 = 1.0f;
        if (k2.h()) {
            if (k2.h()) {
                i18 = k2.i(8);
                if (i18 == 255) {
                    i19 = k2.i(16);
                    i20 = k2.i(16);
                    if (i19 != 0) {
                        f2 = i19 / i20;
                    }
                } else if (i18 < 17) {
                    f2 = f4712b[i18];
                } else {
                    z.k(i18, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                }
            }
            if (k2.h()) {
                k2.s();
            }
            if (k2.h()) {
                k2.t(3);
                if (k2.h()) {
                    r6 = z2;
                } else {
                    r6 = 2;
                }
                if (k2.h()) {
                    int i514 = k2.i(8);
                    int i515 = k2.i(8);
                    k2.t(8);
                    iF = C0128f.f(i514);
                    iG = C0128f.g(i515);
                    r5 = r6;
                } else {
                    iF = -1;
                    iG = -1;
                    r5 = r6;
                }
            } else if (t2 != null) {
                iF = -1;
                iG = -1;
                r5 = -1;
            } else {
                iF = -1;
                iG = -1;
                r5 = -1;
            }
            if (k2.h()) {
                k2.m();
                k2.m();
            }
            k2.s();
            if (k2.h()) {
                i10 *= 2;
            }
            i16 = iF;
            i17 = iG;
            f3 = f2;
            r20 = r5;
            i15 = i10;
        } else {
            f3 = 1.0f;
            i15 = i10;
            i16 = -1;
            r20 = -1;
            i17 = -1;
        }
        return new k(hVar, i9, i8, i7, i15, f3, i11, i16, r20, i17);
    }

    /* JADX WARN: Code duplicated, block: B:484:0x015b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0118  */
    /* JADX WARN: Code duplicated, block: B:62:0x011e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0124  */
    /* JADX WARN: Code duplicated, block: B:65:0x012a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0130  */
    /* JADX WARN: Code duplicated, block: B:69:0x013d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0148  */
    /* JADX WARN: Code duplicated, block: B:74:0x014d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0155  */
    /* JADX WARN: Multi-variable type inference failed */
    public static T h(byte[] bArr, int i2, int i3) {
        int[] iArr;
        i iVar;
        int i4;
        int i5;
        int i6;
        boolean z2;
        int i7;
        Z z3;
        boolean[][] zArr;
        int i8;
        boolean[][] zArr2;
        int[] iArr2;
        int[] iArr3;
        boolean z4;
        int i9;
        boolean zH;
        int i10;
        int i11;
        int i12;
        boolean zH2;
        boolean zH3;
        int iM;
        int i13;
        int i14;
        int i15;
        boolean z5;
        boolean z6;
        K k2 = new K(bArr, i2, i3);
        d(k2);
        k2.t(4);
        boolean zH4 = k2.h();
        boolean zH5 = k2.h();
        int i16 = k2.i(6);
        int i17 = i16 + 1;
        int i18 = k2.i(3);
        k2.t(17);
        h hVarE = e(k2, true, i18, null);
        for (int i19 = k2.h() ? 0 : i18; i19 <= i18; i19++) {
            k2.m();
            k2.m();
            k2.m();
        }
        int i20 = k2.i(6);
        int iM2 = k2.m() + 1;
        int i21 = 6;
        int i22 = 1;
        i iVar2 = new i(I.n(hVarE), new int[1], 0);
        boolean z7 = i17 >= 2 && iM2 >= 2;
        boolean z8 = zH4 && zH5;
        int i23 = i20 + 1;
        boolean z9 = i23 >= i17;
        if (!z7 || !z8 || !z9) {
            return new T(null, iVar2, null, null);
        }
        Class cls = Integer.TYPE;
        int[][] iArr4 = (int[][]) Array.newInstance((Class<?>) cls, iM2, i23);
        int[] iArr5 = new int[iM2];
        int[] iArr6 = new int[iM2];
        iArr4[0][0] = 0;
        iArr5[0] = 1;
        iArr6[0] = 0;
        for (int i24 = 1; i24 < iM2; i24++) {
            int i25 = 0;
            for (int i26 = 0; i26 <= i20; i26++) {
                if (k2.h()) {
                    iArr4[i24][i25] = i26;
                    iArr6[i24] = i26;
                    i25++;
                }
                iArr5[i24] = i25;
            }
        }
        if (k2.h()) {
            k2.t(64);
            if (k2.h()) {
                k2.m();
            }
            int iM3 = k2.m();
            int i27 = 0;
            while (i27 < iM3) {
                k2.m();
                if (i27 == 0 || k2.h()) {
                    boolean zH6 = k2.h();
                    boolean zH7 = k2.h();
                    z6 = zH6;
                    z5 = zH7;
                    if (zH6 || zH7) {
                        zH = k2.h();
                        if (zH) {
                            k2.t(19);
                        }
                        k2.t(8);
                        if (zH) {
                            k2.t(4);
                        }
                        k2.t(15);
                        i11 = zH6;
                        i10 = zH7;
                    }
                    i12 = 0;
                    while (i12 <= i18) {
                        zH2 = k2.h();
                        if (!zH2) {
                            zH2 = k2.h();
                        }
                        if (zH2) {
                            k2.m();
                            zH3 = false;
                        } else {
                            zH3 = k2.h();
                        }
                        if (zH3) {
                            iM = 0;
                        } else {
                            iM = k2.m();
                        }
                        int[][] iArr7 = iArr4;
                        i13 = i11 + i10;
                        int[] iArr8 = iArr6;
                        i14 = 0;
                        while (i14 < i13) {
                            int i28 = i13;
                            for (i15 = 0; i15 <= iM; i15++) {
                                k2.m();
                                k2.m();
                                if (zH) {
                                    k2.m();
                                    k2.m();
                                }
                                k2.s();
                            }
                            i14++;
                            i13 = i28;
                        }
                        i12++;
                        i27 = i27;
                        iArr4 = iArr7;
                        iArr6 = iArr8;
                    }
                    i27++;
                } else {
                    z6 = false;
                    z5 = false;
                }
                zH = false;
                i11 = z6;
                i10 = z5;
                i12 = 0;
                while (i12 <= i18) {
                    zH2 = k2.h();
                    if (!zH2) {
                        zH2 = k2.h();
                    }
                    if (zH2) {
                        k2.m();
                        zH3 = false;
                    } else {
                        zH3 = k2.h();
                    }
                    if (zH3) {
                        iM = k2.m();
                    } else {
                        iM = 0;
                    }
                    int[][] iArr9 = iArr4;
                    i13 = i11 + i10;
                    int[] iArr10 = iArr6;
                    i14 = 0;
                    while (i14 < i13) {
                        int i29 = i13;
                        while (i15 <= iM) {
                            k2.m();
                            k2.m();
                            if (zH) {
                                k2.m();
                                k2.m();
                            }
                            k2.s();
                        }
                        i14++;
                        i13 = i29;
                    }
                    i12++;
                    i27 = i27;
                    iArr4 = iArr9;
                    iArr6 = iArr10;
                }
                i27++;
            }
        }
        int[][] iArr11 = iArr4;
        int[] iArr12 = iArr6;
        if (!k2.h()) {
            return new T(null, iVar2, null, null);
        }
        int i30 = k2.f2292e;
        if (i30 > 0) {
            k2.t(8 - i30);
        }
        h hVarE2 = e(k2, false, i18, hVarE);
        boolean zH8 = k2.h();
        boolean[] zArr3 = new boolean[16];
        int i31 = 0;
        for (int i32 = 0; i32 < 16; i32++) {
            boolean zH9 = k2.h();
            zArr3[i32] = zH9;
            if (zH9) {
                i31++;
            }
        }
        if (i31 == 0 || !zArr3[1]) {
            return new T(null, iVar2, null, null);
        }
        int[] iArr13 = new int[i31];
        for (int i33 = 0; i33 < i31 - (zH8 ? 1 : 0); i33++) {
            iArr13[i33] = k2.i(3);
        }
        int[] iArr14 = new int[i31 + 1];
        if (zH8) {
            int i34 = 1;
            while (i34 < i31) {
                int[] iArr15 = iArr14;
                for (int i35 = 0; i35 < i34; i35++) {
                    iArr15[i34] = iArr13[i35] + 1 + iArr15[i34];
                }
                i34++;
                iArr14 = iArr15;
            }
            iArr = iArr14;
            iArr[i31] = 6;
        } else {
            iArr = iArr14;
        }
        int[][] iArr16 = (int[][]) Array.newInstance((Class<?>) cls, i17, i31);
        int[] iArr17 = new int[i17];
        iArr17[0] = 0;
        boolean zH10 = k2.h();
        int i36 = 1;
        while (i36 < i17) {
            if (zH10) {
                i9 = i36;
                iArr17[i9] = k2.i(i21);
            } else {
                i9 = i36;
                iArr17[i9] = i9;
            }
            if (zH8) {
                int i37 = 0;
                while (i37 < i31) {
                    int i38 = i37 + 1;
                    iArr16[i9][i37] = (iArr17[i9] & ((1 << iArr[i38]) - 1)) >> iArr[i37];
                    i37 = i38;
                }
            } else {
                int i39 = 0;
                while (i39 < i31) {
                    int i40 = i39;
                    iArr16[i9][i40] = k2.i(iArr13[i39] + 1);
                    i39 = i40 + 1;
                }
            }
            i36 = i9 + 1;
            i21 = 6;
        }
        int[] iArr18 = new int[i23];
        int i41 = 1;
        int i42 = 0;
        while (i42 < i17) {
            iArr18[iArr17[i42]] = -1;
            int[] iArr19 = iArr18;
            int i43 = 0;
            int i44 = 0;
            while (i43 < 16) {
                if (zArr3[i43]) {
                    if (i43 == i22) {
                        iArr19[iArr17[i42]] = iArr16[i42][i44];
                    }
                    i44++;
                }
                i43++;
                i22 = 1;
            }
            if (i42 > 0) {
                int i45 = 0;
                while (true) {
                    if (i45 >= i42) {
                        z4 = true;
                        break;
                    }
                    int i46 = i45;
                    if (iArr19[iArr17[i42]] == iArr19[iArr17[i45]]) {
                        z4 = false;
                        break;
                    }
                    i45 = i46 + 1;
                }
                if (z4) {
                    i41++;
                }
            }
            i42++;
            iArr18 = iArr19;
            i22 = 1;
        }
        int[] iArr20 = iArr18;
        int i47 = k2.i(4);
        if (i41 < 2 || i47 == 0) {
            return new T(null, iVar2, null, null);
        }
        int[] iArr21 = new int[i41];
        for (int i48 = 0; i48 < i41; i48++) {
            iArr21[i48] = k2.i(i47);
        }
        int[] iArr22 = new int[i23];
        int i49 = 0;
        while (i49 < i17) {
            iArr22[Math.min(iArr17[i49], i20)] = i49;
            i49++;
            iArr21 = iArr21;
        }
        int[] iArr23 = iArr21;
        F fI = I.i();
        int i50 = 0;
        while (i50 <= i20) {
            int i51 = i41;
            int[] iArr24 = iArr17;
            int iMin = Math.min(iArr20[i50], i51 - 1);
            int[] iArr25 = iArr22;
            fI.a(new g(iArr25[i50], iMin >= 0 ? iArr23[iMin] : -1));
            i50++;
            i41 = i51;
            iArr22 = iArr25;
            iArr17 = iArr24;
        }
        int[] iArr26 = iArr17;
        Z zF = fI.f();
        if (((g) zF.get(0)).f4664b == -1) {
            return new T(null, iVar2, null, null);
        }
        int i52 = 1;
        while (true) {
            if (i52 > i20) {
                i52 = -1;
                break;
            }
            if (((g) zF.get(i52)).f4664b != -1) {
                break;
            }
            i52++;
        }
        if (i52 == -1) {
            return new T(null, iVar2, null, null);
        }
        Class cls2 = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i17, i17);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls2, i17, i17);
        int i53 = 1;
        while (i53 < i17) {
            boolean[][] zArr6 = zArr5;
            for (int i54 = 0; i54 < i53; i54++) {
                boolean[] zArr7 = zArr4[i53];
                boolean[] zArr8 = zArr6[i53];
                boolean zH11 = k2.h();
                zArr8[i54] = zH11;
                zArr7[i54] = zH11;
            }
            i53++;
            zArr5 = zArr6;
        }
        boolean[][] zArr9 = zArr5;
        for (int i55 = 1; i55 < i17; i55++) {
            int i56 = 0;
            while (i56 < i16) {
                boolean[][] zArr10 = zArr4;
                for (int i57 = 0; i57 < i55; i57++) {
                    boolean[] zArr11 = zArr9[i55];
                    if (zArr11[i57] && zArr9[i57][i56]) {
                        zArr11[i56] = true;
                        break;
                    }
                }
                i56++;
                zArr4 = zArr10;
            }
        }
        boolean[][] zArr12 = zArr4;
        int[] iArr27 = new int[i23];
        for (int i58 = 0; i58 < i17; i58++) {
            int i59 = 0;
            for (int i60 = 0; i60 < i58; i60++) {
                i59 += zArr12[i58][i60] ? 1 : 0;
            }
            iArr27[iArr26[i58]] = i59;
        }
        int i61 = 0;
        for (int i62 = 0; i62 < i17; i62++) {
            if (iArr27[iArr26[i62]] == 0) {
                i61++;
            }
        }
        if (i61 > 1) {
            return new T(null, iVar2, null, null);
        }
        int[] iArr28 = new int[i17];
        int[] iArr29 = new int[iM2];
        if (k2.h()) {
            int i63 = 0;
            while (i63 < i17) {
                int i64 = i63;
                iArr28[i64] = k2.i(3);
                i63 = i64 + 1;
            }
        } else {
            Arrays.fill(iArr28, 0, i17, i18);
        }
        int i65 = 0;
        while (i65 < iM2) {
            int i66 = i65;
            int[] iArr30 = iArr28;
            int[] iArr31 = iArr29;
            int iMax = 0;
            for (int i67 = 0; i67 < iArr5[i66]; i67++) {
                iMax = Math.max(iMax, iArr30[((g) zF.get(iArr11[i66][i67])).f4663a]);
            }
            iArr31[i66] = iMax + 1;
            i65 = i66 + 1;
            iArr28 = iArr30;
            iArr29 = iArr31;
        }
        int[] iArr32 = iArr29;
        if (k2.h()) {
            int i68 = 0;
            while (i68 < i16) {
                int i69 = i68 + 1;
                int i70 = i69;
                while (i70 < i17) {
                    if (zArr12[i70][i68]) {
                        k2.t(3);
                    }
                    i70++;
                    i16 = i16;
                }
                i68 = i69;
            }
        }
        k2.s();
        int iM4 = k2.m() + 1;
        F fI2 = I.i();
        fI2.a(hVarE);
        if (iM4 > 1) {
            fI2.a(hVarE2);
            for (int i71 = 2; i71 < iM4; i71++) {
                hVarE2 = e(k2, k2.h(), i18, hVarE2);
                fI2.a(hVarE2);
            }
        }
        Z zF2 = fI2.f();
        int iM5 = k2.m() + iM2;
        if (iM5 > iM2) {
            return new T(null, iVar2, null, null);
        }
        int i72 = k2.i(2);
        boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) cls2, iM5, i23);
        int[] iArr33 = new int[iM5];
        int i73 = 0;
        int[] iArr34 = new int[iM5];
        int i74 = 0;
        while (i74 < iM2) {
            iArr33[i74] = i73;
            iArr34[i74] = iArr12[i74];
            if (i72 == 0) {
                i8 = i74;
                zArr2 = zArr13;
                iArr2 = iArr33;
                iArr3 = iArr5;
                Arrays.fill(zArr13[i8], i73, iArr5[i8], true);
                iArr2[i8] = iArr3[i8];
            } else {
                i8 = i74;
                zArr2 = zArr13;
                iArr2 = iArr33;
                iArr3 = iArr5;
                if (i72 == 1) {
                    int i75 = iArr12[i8];
                    for (int i76 = 0; i76 < iArr3[i8]; i76++) {
                        zArr2[i8][i76] = iArr11[i8][i76] == i75;
                    }
                    iArr2[i8] = 1;
                } else {
                    i73 = 0;
                    zArr2[0][0] = true;
                    iArr2[0] = 1;
                }
                i74 = i8 + 1;
                zArr13 = zArr2;
                iArr33 = iArr2;
                iArr5 = iArr3;
            }
            i73 = 0;
            i74 = i8 + 1;
            zArr13 = zArr2;
            iArr33 = iArr2;
            iArr5 = iArr3;
        }
        boolean[][] zArr14 = zArr13;
        int[] iArr35 = iArr33;
        int[] iArr36 = iArr5;
        int[] iArr37 = new int[i23];
        int i77 = 2;
        int[] iArr38 = new int[2];
        iArr38[1] = i23;
        iArr38[i73] = iM5;
        boolean[][] zArr15 = (boolean[][]) Array.newInstance((Class<?>) cls2, iArr38);
        int i78 = 1;
        int i79 = 0;
        while (i78 < iM5) {
            if (i72 == i77) {
                for (int i80 = 0; i80 < iArr36[i78]; i80++) {
                    zArr14[i78][i80] = k2.h();
                    int i81 = iArr35[i78];
                    boolean z10 = zArr14[i78][i80];
                    iArr35[i78] = i81 + (z10 ? 1 : 0);
                    if (z10) {
                        iArr34[i78] = iArr11[i78][i80];
                    }
                }
            }
            if (i79 == 0) {
                i7 = 0;
                if (iArr11[i78][0] == 0 && zArr14[i78][0]) {
                    for (int i82 = 1; i82 < iArr36[i78]; i82++) {
                        if (iArr11[i78][i82] == i52 && zArr14[i78][i52]) {
                            i79 = i78;
                        }
                    }
                }
            } else {
                i7 = 0;
            }
            int i83 = i7;
            while (i83 < iArr36[i78]) {
                if (iM4 > 1) {
                    zArr15[i78][i83] = zArr14[i78][i83];
                    z3 = zF2;
                    zArr = zArr15;
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    int iC = c.c(iM4);
                    if (!zArr[i78][i83]) {
                        int i84 = ((g) zF.get(iArr11[i78][i83])).f4663a;
                        int i85 = i7;
                        while (i85 < i83) {
                            int i86 = i85;
                            if (zArr9[i84][((g) zF.get(iArr11[i78][i86])).f4663a]) {
                                zArr[i78][i83] = true;
                                break;
                            }
                            i85 = i86 + 1;
                        }
                    }
                    if (zArr[i78][i83]) {
                        if (i79 <= 0 || i78 != i79) {
                            k2.t(iC);
                        } else {
                            iArr37[i83] = k2.i(iC);
                        }
                    }
                } else {
                    z3 = zF2;
                    zArr = zArr15;
                }
                i83++;
                zF2 = z3;
                zArr15 = zArr;
            }
            Z z11 = zF2;
            boolean[][] zArr16 = zArr15;
            if (iArr35[i78] == 1 && iArr27[iArr34[i78]] > 0) {
                k2.s();
            }
            i78++;
            zF2 = z11;
            zArr15 = zArr16;
            i77 = 2;
        }
        Z z12 = zF2;
        boolean[][] zArr17 = zArr15;
        if (i79 == 0) {
            return new T(null, iVar2, null, null);
        }
        int iM6 = k2.m();
        int i87 = iM6 + 1;
        r.d("expectedSize", i87);
        r.d("initialCapacity", i87);
        int[] iArr39 = new int[i17];
        Object[] objArrCopyOf = new Object[i87];
        int i88 = 0;
        int i89 = 0;
        boolean z13 = false;
        while (i88 < i87) {
            int i90 = i88;
            int i91 = k2.i(16);
            int i92 = k2.i(16);
            boolean z14 = z13;
            if (k2.h()) {
                i4 = k2.i(2);
                if (i4 == 3) {
                    k2.s();
                }
                i5 = k2.i(4);
                i6 = k2.i(4);
            } else {
                i4 = 0;
                i5 = 0;
                i6 = 0;
            }
            if (k2.h()) {
                int iM7 = k2.m();
                int iM8 = k2.m();
                int iM9 = k2.m();
                int iM10 = k2.m();
                i91 -= (iM7 + iM8) * ((i4 == 1 || i4 == 2) ? 2 : 1);
                i92 -= (iM9 + iM10) * (i4 == 1 ? 2 : 1);
            }
            j jVar = new j(i4, i5, i6, i91, i92);
            int iE = C.e(objArrCopyOf.length, i89 + 1);
            if (iE > objArrCopyOf.length || z14) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iE);
                z2 = false;
            } else {
                z2 = z14;
            }
            objArrCopyOf[i89] = jVar;
            i89++;
            i88 = i90 + 1;
            z13 = z2;
        }
        if (i87 <= 1 || !k2.h()) {
            for (int i93 = 1; i93 < i17; i93++) {
                iArr39[i93] = Math.min(i93, iM6);
            }
        } else {
            RoundingMode roundingMode2 = RoundingMode.CEILING;
            int iC2 = c.c(i87);
            for (int i94 = 1; i94 < i17; i94++) {
                iArr39[i94] = k2.i(iC2);
            }
        }
        i iVar3 = new i(I.h(i89, objArrCopyOf), iArr39, 1);
        k2.t(2);
        for (int i95 = 1; i95 < i17; i95++) {
            if (iArr27[iArr26[i95]] == 0) {
                k2.s();
            }
        }
        for (int i96 = 1; i96 < iM5; i96++) {
            boolean zH12 = k2.h();
            int i97 = 0;
            while (i97 < iArr32[i96]) {
                if ((i97 <= 0 || !zH12) ? i97 == 0 : k2.h()) {
                    for (int i98 = 0; i98 < iArr36[i96]; i98++) {
                        if (zArr17[i96][i98]) {
                            k2.m();
                        }
                    }
                    k2.m();
                    k2.m();
                }
                i97++;
            }
        }
        int iM11 = k2.m() + 2;
        if (k2.h()) {
            k2.t(iM11);
        } else {
            for (int i99 = 1; i99 < i17; i99++) {
                for (int i100 = 0; i100 < i99; i100++) {
                    if (zArr12[i99][i100]) {
                        k2.t(iM11);
                    }
                }
            }
        }
        int iM12 = k2.m();
        for (int i101 = 1; i101 <= iM12; i101++) {
            k2.t(8);
        }
        if (k2.h()) {
            int i102 = k2.f2292e;
            if (i102 > 0) {
                k2.t(8 - i102);
            }
            if (!k2.h() ? k2.h() : true) {
                k2.s();
            }
            boolean zH13 = k2.h();
            boolean zH14 = k2.h();
            if (zH13 || zH14) {
                for (int i103 = 0; i103 < iM2; i103++) {
                    for (int i104 = 0; i104 < iArr32[i103]; i104++) {
                        boolean zH15 = zH13 ? k2.h() : false;
                        boolean zH16 = zH14 ? k2.h() : false;
                        if (zH15) {
                            k2.t(32);
                        }
                        if (zH16) {
                            k2.t(18);
                        }
                    }
                }
            }
            boolean zH17 = k2.h();
            int i105 = zH17 ? k2.i(4) + 1 : i17;
            r.d("expectedSize", i105);
            r.d("initialCapacity", i105);
            int[] iArr40 = new int[i17];
            Object[] objArrCopyOf2 = new Object[i105];
            int i106 = 0;
            int i107 = 0;
            boolean z15 = false;
            while (i106 < i105) {
                k2.t(3);
                int i108 = k2.h() ? 1 : 2;
                int iF = C0128f.f(k2.i(8));
                boolean z16 = zH17;
                int iG = C0128f.g(k2.i(8));
                k2.t(8);
                l lVar = new l(iF, i108, iG);
                int iE2 = C.e(objArrCopyOf2.length, i107 + 1);
                if (iE2 > objArrCopyOf2.length || z15) {
                    objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iE2);
                    z15 = false;
                }
                objArrCopyOf2[i107] = lVar;
                i106++;
                i107++;
                zH17 = z16;
                z15 = z15;
            }
            if (zH17 && i105 > 1) {
                for (int i109 = 0; i109 < i17; i109++) {
                    iArr40[i109] = k2.i(4);
                }
            }
            iVar = new i(I.h(i107, objArrCopyOf2), iArr40, 2);
        } else {
            iVar = null;
        }
        return new T(zF, new i(z12, iArr37, 0), iVar3, iVar);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ae A[PHI: r19
  0x01ae: PHI (r19v6 float) = (r19v3 float), (r19v9 float), (r19v3 float), (r19v3 float), (r19v10 float) binds: [B:94:0x0190, B:104:0x01b5, B:98:0x01a6, B:99:0x01a8, B:100:0x01aa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:102:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:108:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:113:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:114:0x01de  */
    /* JADX WARN: Code duplicated, block: B:117:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:118:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:122:0x0208  */
    /* JADX WARN: Code duplicated, block: B:125:0x0214  */
    /* JADX WARN: Code duplicated, block: B:128:0x021f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0228  */
    /* JADX WARN: Code duplicated, block: B:134:0x022f  */
    /* JADX WARN: Code duplicated, block: B:137:0x023b  */
    /* JADX WARN: Code duplicated, block: B:139:0x0261  */
    /* JADX WARN: Code duplicated, block: B:61:0x011c  */
    /* JADX WARN: Code duplicated, block: B:64:0x012e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0140  */
    /* JADX WARN: Code duplicated, block: B:67:0x0143 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0145  */
    /* JADX WARN: Code duplicated, block: B:69:0x0148  */
    /* JADX WARN: Code duplicated, block: B:71:0x014c  */
    /* JADX WARN: Code duplicated, block: B:72:0x014f  */
    /* JADX WARN: Code duplicated, block: B:93:0x018c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0192  */
    /* JADX WARN: Code duplicated, block: B:97:0x019c  */
    public static n i(byte[] bArr, int i2, int i3) {
        int iM;
        int iM2;
        int i4;
        boolean z2;
        int i5;
        int iM3;
        boolean z3;
        boolean zH;
        int i6;
        int i7;
        int i8;
        int iM4;
        int iF;
        float f2;
        int i9;
        int i10;
        int i11;
        float f3;
        int i12;
        int i13;
        int iG;
        boolean zH2;
        boolean zH3;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        K k2 = new K(bArr, i2 + 1, i3);
        int i19 = k2.i(8);
        int i20 = k2.i(8);
        int i21 = k2.i(8);
        int iM5 = k2.m();
        if (i19 == 100 || i19 == 110 || i19 == 122 || i19 == 244 || i19 == 44 || i19 == 83 || i19 == 86 || i19 == 118 || i19 == 128 || i19 == 138) {
            iM = k2.m();
            boolean zH4 = iM == 3 ? k2.h() : false;
            int iM6 = k2.m();
            iM2 = k2.m();
            k2.s();
            if (k2.h()) {
                int i22 = iM != 3 ? 8 : 12;
                i4 = 16;
                int i23 = 0;
                while (i23 < i22) {
                    if (k2.h()) {
                        int i24 = i23 < 6 ? 16 : 64;
                        int iN = 8;
                        int i25 = 8;
                        for (int i26 = 0; i26 < i24; i26++) {
                            if (iN != 0) {
                                iN = ((k2.n() + i25) + 256) % 256;
                            }
                            if (iN != 0) {
                                i25 = iN;
                            }
                        }
                    }
                    i23++;
                }
            } else {
                i4 = 16;
            }
            z2 = zH4;
            i5 = iM6;
        } else {
            iM = 1;
            i4 = 16;
            i5 = 0;
            z2 = false;
            iM2 = 0;
        }
        int iM7 = k2.m() + 4;
        int iM8 = k2.m();
        if (iM8 != 0) {
            if (iM8 == 1) {
                boolean zH5 = k2.h();
                k2.n();
                k2.n();
                i19 = i19;
                long jM = k2.m();
                iM8 = iM8;
                for (int i27 = 0; i27 < jM; i27++) {
                    k2.m();
                }
                iM2 = iM2;
                z3 = zH5;
                iM3 = 0;
            } else {
                iM3 = 0;
            }
            k2.m();
            k2.s();
            int iM9 = k2.m() + 1;
            int iM10 = k2.m() + 1;
            zH = k2.h();
            i6 = 2 - (zH ? 1 : 0);
            int i28 = iM10 * i6;
            if (!zH) {
                k2.s();
            }
            k2.s();
            i7 = iM9 * 16;
            i8 = i28 * 16;
            if (k2.h()) {
                int iM11 = k2.m();
                int iM12 = k2.m();
                int iM13 = k2.m();
                int iM14 = k2.m();
                if (iM == 0) {
                    i17 = 1;
                } else {
                    if (iM == 3) {
                        i17 = 1;
                    } else {
                        i17 = 2;
                    }
                    if (iM == 1) {
                        i18 = 2;
                    } else {
                        i18 = 1;
                    }
                    i6 *= i18;
                }
                i7 -= (iM11 + iM12) * i17;
                i8 -= (iM13 + iM14) * i6;
            }
            int i29 = i8;
            int i30 = i7;
            int i31 = i19;
            iM4 = ((i31 != 44 || i31 == 86 || i31 == 100 || i31 == 110 || i31 == 122 || i31 == 244) && (i20 & 16) != 0) ? 0 : i4;
            iF = -1;
            f2 = 1.0f;
            if (k2.h()) {
                if (!k2.h()) {
                    i14 = k2.i(8);
                    if (i14 == 255) {
                        int i32 = i4;
                        i15 = k2.i(i32);
                        i16 = k2.i(i32);
                        if (i15 != 0 && i16 != 0) {
                            f2 = i15 / i16;
                        }
                    } else if (i14 < 17) {
                        f2 = f4712b[i14];
                    } else {
                        z.k(i14, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                    }
                }
                if (k2.h()) {
                    k2.s();
                }
                if (k2.h()) {
                    k2.t(3);
                    if (k2.h()) {
                        i13 = 1;
                    } else {
                        i13 = 2;
                    }
                    if (k2.h()) {
                        int i33 = k2.i(8);
                        int i34 = k2.i(8);
                        k2.t(8);
                        iF = C0128f.f(i33);
                        iG = C0128f.g(i34);
                    } else {
                        iG = -1;
                    }
                } else {
                    i13 = -1;
                    iG = -1;
                }
                if (k2.h()) {
                    k2.m();
                    k2.m();
                }
                if (k2.h()) {
                    k2.t(65);
                }
                zH2 = k2.h();
                if (zH2) {
                    j(k2);
                }
                zH3 = k2.h();
                if (zH3) {
                    j(k2);
                }
                if (zH2 || zH3) {
                    k2.s();
                }
                k2.s();
                if (k2.h()) {
                    k2.s();
                    k2.m();
                    k2.m();
                    k2.m();
                    k2.m();
                    iM4 = k2.m();
                    k2.m();
                }
                f3 = f2;
                i12 = iF;
                i10 = i13;
                i11 = iG;
                i9 = iM4;
            } else {
                iM7 = iM7;
                i9 = iM4;
                i10 = -1;
                i11 = -1;
                f3 = 1.0f;
                i12 = -1;
            }
            return new n(i31, i20, i21, iM5, i30, i29, f3, i5, iM2, z2, zH, iM7, iM8, iM3, z3, i12, i10, i11, i9);
        }
        iM3 = k2.m() + 4;
        z3 = false;
        k2.m();
        k2.s();
        int iM15 = k2.m() + 1;
        int iM16 = k2.m() + 1;
        zH = k2.h();
        i6 = 2 - (zH ? 1 : 0);
        int i210 = iM16 * i6;
        if (!zH) {
            k2.s();
        }
        k2.s();
        i7 = iM15 * 16;
        i8 = i210 * 16;
        if (k2.h()) {
            int iM17 = k2.m();
            int iM18 = k2.m();
            int iM19 = k2.m();
            int iM110 = k2.m();
            if (iM == 0) {
                i17 = 1;
            } else {
                if (iM == 3) {
                    i17 = 1;
                } else {
                    i17 = 2;
                }
                if (iM == 1) {
                    i18 = 2;
                } else {
                    i18 = 1;
                }
                i6 *= i18;
            }
            i7 -= (iM17 + iM18) * i17;
            i8 -= (iM19 + iM110) * i6;
        }
        int i211 = i8;
        int i35 = i7;
        int i36 = i19;
        if (i36 != 44) {
        }
        iF = -1;
        f2 = 1.0f;
        if (k2.h()) {
            if (!k2.h()) {
                i14 = k2.i(8);
                if (i14 == 255) {
                    int i37 = i4;
                    i15 = k2.i(i37);
                    i16 = k2.i(i37);
                    if (i15 != 0) {
                        f2 = i15 / i16;
                    }
                } else if (i14 < 17) {
                    f2 = f4712b[i14];
                } else {
                    z.k(i14, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                }
            }
            if (k2.h()) {
                k2.s();
            }
            if (k2.h()) {
                k2.t(3);
                if (k2.h()) {
                    i13 = 1;
                } else {
                    i13 = 2;
                }
                if (k2.h()) {
                    int i38 = k2.i(8);
                    int i39 = k2.i(8);
                    k2.t(8);
                    iF = C0128f.f(i38);
                    iG = C0128f.g(i39);
                } else {
                    iG = -1;
                }
            } else {
                i13 = -1;
                iG = -1;
            }
            if (k2.h()) {
                k2.m();
                k2.m();
            }
            if (k2.h()) {
                k2.t(65);
            }
            zH2 = k2.h();
            if (zH2) {
                j(k2);
            }
            zH3 = k2.h();
            if (zH3) {
                j(k2);
            }
            if (zH2) {
                k2.s();
            } else {
                k2.s();
            }
            k2.s();
            if (k2.h()) {
                k2.s();
                k2.m();
                k2.m();
                k2.m();
                k2.m();
                iM4 = k2.m();
                k2.m();
            }
            f3 = f2;
            i12 = iF;
            i10 = i13;
            i11 = iG;
            i9 = iM4;
        } else {
            iM7 = iM7;
            i9 = iM4;
            i10 = -1;
            i11 = -1;
            f3 = 1.0f;
            i12 = -1;
        }
        return new n(i36, i20, i21, iM5, i35, i211, f3, i5, iM2, z2, zH, iM7, iM8, iM3, z3, i12, i10, i11, i9);
    }

    public static void j(K k2) {
        int iM = k2.m() + 1;
        k2.t(8);
        for (int i2 = 0; i2 < iM; i2++) {
            k2.m();
            k2.m();
            k2.s();
        }
        k2.t(20);
    }

    public static int k(byte[] bArr, int i2) {
        int i3;
        synchronized (f4713c) {
            int i4 = 0;
            int i5 = 0;
            while (i4 < i2) {
                while (true) {
                    if (i4 >= i2 - 2) {
                        i4 = i2;
                        break;
                    }
                    try {
                        if (bArr[i4] == 0 && bArr[i4 + 1] == 0 && bArr[i4 + 2] == 3) {
                            break;
                        }
                        i4++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i4 < i2) {
                    int[] iArr = f4714d;
                    if (iArr.length <= i5) {
                        f4714d = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    f4714d[i5] = i4;
                    i4 += 3;
                    i5++;
                }
            }
            i3 = i2 - i5;
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < i5; i8++) {
                int i9 = f4714d[i8] - i7;
                System.arraycopy(bArr, i7, bArr, i6, i9);
                int i10 = i6 + i9;
                int i11 = i10 + 1;
                bArr[i10] = 0;
                i6 = i10 + 2;
                bArr[i11] = 0;
                i7 += i9 + 3;
            }
            System.arraycopy(bArr, i7, bArr, i6, i3 - i6);
        }
        return i3;
    }
}
