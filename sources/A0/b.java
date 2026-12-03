package A0;

import T.I;
import T.p;
import T.q;
import java.math.RoundingMode;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p037o.D;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f11n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f12a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I f13b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f14c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f16e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o f17f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f18g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0136n f19h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f20i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f21j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f22k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f23l;

    public b(q qVar, I i2, f fVar) throws D {
        this.f12a = qVar;
        this.f13b = i2;
        this.f14c = fVar;
        int i3 = fVar.f40b;
        int iMax = Math.max(1, i3 / 10);
        this.f18g = iMax;
        o oVar = new o((byte[]) fVar.f43e);
        oVar.n();
        int iN = oVar.n();
        this.f15d = iN;
        int i4 = fVar.f39a;
        int i5 = fVar.f41c;
        int i6 = (((i5 - (i4 * 4)) * 8) / (fVar.f42d * i4)) + 1;
        if (iN != i6) {
            throw D.a(null, "Expected frames per block: " + i6 + "; got: " + iN);
        }
        int iF = w.f(iMax, iN);
        this.f16e = new byte[iF * i5];
        this.f17f = new o(iN * 2 * i4 * iF);
        int i7 = ((i5 * i3) * 8) / iN;
        C0135m c0135m = new C0135m();
        c0135m.m = C.m("audio/raw");
        c0135m.f4096h = i7;
        c0135m.f4097i = i7;
        c0135m.f4101n = iMax * 2 * i4;
        c0135m.f4079B = i4;
        c0135m.f4080C = i3;
        c0135m.f4081D = 2;
        this.f19h = new C0136n(c0135m);
    }

    @Override // A0.c
    public final void a(long j2, int i2) {
        this.f12a.s(new h(this.f14c, this.f15d, i2, j2));
        this.f13b.a(this.f19h);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:31:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:37:0x0135  */
    /* JADX WARN: Code duplicated, block: B:43:0x0045 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x010b A[EDGE_INSN: B:47:0x010b->B:35:0x010b BREAK  A[LOOP:1: B:17:0x004b->B:34:0x0101], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003c -> B:4:0x0020). Please report as a decompilation issue!!! */
    @Override // A0.c
    public final boolean b(p pVar, long j2) {
        byte[] bArr;
        int i2;
        int i3;
        int i4;
        o oVar;
        int i5;
        int i6;
        int i7;
        byte[] bArr2;
        int i8;
        int i9;
        int i10;
        int iMin;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        byte b2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20 = this.f22k;
        f fVar = this.f14c;
        int i21 = i20 / (fVar.f39a * 2);
        int i22 = this.f18g;
        int i23 = this.f15d;
        int iF = w.f(i22 - i21, i23);
        int i24 = fVar.f41c;
        int i25 = iF * i24;
        boolean z2 = j2 == 0;
        while (true) {
            bArr = this.f16e;
            if (z2 && (i18 = this.f20i) < i25) {
                i19 = pVar.read(bArr, this.f20i, (int) Math.min(i25 - i18, j2));
                if (i19 == -1) {
                    break;
                }
                this.f20i += i19;
                bArr = this.f16e;
                if (z2) {
                }
            }
            i2 = this.f20i / i24;
            if (i2 > 0) {
                i4 = 0;
                while (true) {
                    oVar = this.f17f;
                    if (i4 < i2) {
                        break;
                    }
                    i6 = 0;
                    while (true) {
                        i7 = fVar.f39a;
                        if (i6 < i7) {
                            bArr2 = oVar.f4528a;
                            int i26 = (i6 * 4) + (i4 * i24);
                            i8 = (i7 * 4) + i26;
                            i9 = (i24 / i7) - 4;
                            i10 = (short) ((bArr[i26] & 255) | ((bArr[i26 + 1] & 255) << 8));
                            int i27 = i2;
                            iMin = Math.min(bArr[i26 + 2] & 255, 88);
                            iArr = f11n;
                            i11 = iArr[iMin];
                            i12 = ((i4 * i23 * i7) + i6) * 2;
                            bArr2[i12] = (byte) (i10 & 255);
                            bArr2[i12 + 1] = (byte) (i10 >> 8);
                            int i28 = i4;
                            i13 = 0;
                            while (i13 < i9 * 2) {
                                b2 = bArr[((i13 / 8) * i7 * 4) + i8 + ((i13 / 2) % 4)];
                                i14 = i13;
                                i15 = b2 & 255;
                                if (i14 % 2 == 0) {
                                    i16 = b2 & 15;
                                } else {
                                    i16 = i15 >> 4;
                                }
                                i17 = ((((i16 & 7) * 2) + 1) * i11) >> 3;
                                if ((i16 & 8) != 0) {
                                    i17 = -i17;
                                }
                                i10 = w.i(i10 + i17, -32768, 32767);
                                i12 = (i7 * 2) + i12;
                                bArr2[i12] = (byte) (i10 & 255);
                                bArr2[i12 + 1] = (byte) (i10 >> 8);
                                iMin = w.i(iMin + m[i16], 0, 88);
                                i11 = iArr[iMin];
                                i13 = i14 + 1;
                            }
                            i6++;
                            i2 = i27;
                            i4 = i28;
                        }
                    }
                    i4++;
                }
                int i29 = i2;
                int i30 = i23 * i29 * 2 * fVar.f39a;
                oVar.G(0);
                oVar.F(i30);
                this.f20i -= i29 * i24;
                int i31 = oVar.f4530c;
                this.f13b.c(oVar, i31, 0);
                i5 = this.f22k + i31;
                this.f22k = i5;
                if (i5 / (fVar.f39a * 2) >= i22) {
                    d(i22);
                }
            }
            if (z2 && (i3 = this.f22k / (fVar.f39a * 2)) > 0) {
                d(i3);
            }
            return z2;
        }
        while (true) {
            bArr = this.f16e;
            if (z2) {
            }
            i2 = this.f20i / i24;
            if (i2 > 0) {
                i4 = 0;
                while (true) {
                    oVar = this.f17f;
                    if (i4 < i2) {
                        break;
                        break;
                    }
                    i6 = 0;
                    while (true) {
                        i7 = fVar.f39a;
                        if (i6 < i7) {
                            bArr2 = oVar.f4528a;
                            int i210 = (i6 * 4) + (i4 * i24);
                            i8 = (i7 * 4) + i210;
                            i9 = (i24 / i7) - 4;
                            i10 = (short) ((bArr[i210] & 255) | ((bArr[i210 + 1] & 255) << 8));
                            int i211 = i2;
                            iMin = Math.min(bArr[i210 + 2] & 255, 88);
                            iArr = f11n;
                            i11 = iArr[iMin];
                            i12 = ((i4 * i23 * i7) + i6) * 2;
                            bArr2[i12] = (byte) (i10 & 255);
                            bArr2[i12 + 1] = (byte) (i10 >> 8);
                            int i212 = i4;
                            i13 = 0;
                            while (i13 < i9 * 2) {
                                b2 = bArr[((i13 / 8) * i7 * 4) + i8 + ((i13 / 2) % 4)];
                                i14 = i13;
                                i15 = b2 & 255;
                                if (i14 % 2 == 0) {
                                    i16 = b2 & 15;
                                } else {
                                    i16 = i15 >> 4;
                                }
                                i17 = ((((i16 & 7) * 2) + 1) * i11) >> 3;
                                if ((i16 & 8) != 0) {
                                    i17 = -i17;
                                }
                                i10 = w.i(i10 + i17, -32768, 32767);
                                i12 = (i7 * 2) + i12;
                                bArr2[i12] = (byte) (i10 & 255);
                                bArr2[i12 + 1] = (byte) (i10 >> 8);
                                iMin = w.i(iMin + m[i16], 0, 88);
                                i11 = iArr[iMin];
                                i13 = i14 + 1;
                            }
                            i6++;
                            i2 = i211;
                            i4 = i212;
                        }
                    }
                    i4++;
                }
                int i213 = i2;
                int i32 = i23 * i213 * 2 * fVar.f39a;
                oVar.G(0);
                oVar.F(i32);
                this.f20i -= i213 * i24;
                int i33 = oVar.f4530c;
                this.f13b.c(oVar, i33, 0);
                i5 = this.f22k + i33;
                this.f22k = i5;
                if (i5 / (fVar.f39a * 2) >= i22) {
                    d(i22);
                }
            }
            if (z2) {
                d(i3);
            }
            return z2;
            this.f20i += i19;
        }
    }

    @Override // A0.c
    public final void c(long j2) {
        this.f20i = 0;
        this.f21j = j2;
        this.f22k = 0;
        this.f23l = 0L;
    }

    public final void d(int i2) {
        long j2 = this.f21j;
        long j3 = this.f23l;
        f fVar = this.f14c;
        long j4 = fVar.f40b;
        int i3 = w.f4543a;
        long jR = j2 + w.R(j3, 1000000L, j4, RoundingMode.DOWN);
        int i4 = i2 * 2 * fVar.f39a;
        this.f13b.d(jR, 1, i4, this.f22k - i4, null);
        this.f23l += (long) i2;
        this.f22k -= i4;
    }
}
