package p040p;

import java.util.Arrays;
import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final short[] f4311i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public short[] f4312j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4313k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public short[] f4314l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public short[] f4315n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4316o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4317p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4318q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4319r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4320s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4321t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4322u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4323v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public double f4324w;

    public f(int i2, int i3, float f2, float f3, int i4) {
        this.f4303a = i2;
        this.f4304b = i3;
        this.f4305c = f2;
        this.f4306d = f3;
        this.f4307e = i2 / i4;
        this.f4308f = i2 / 400;
        int i5 = i2 / 65;
        this.f4309g = i5;
        int i6 = i5 * 2;
        this.f4310h = i6;
        this.f4311i = new short[i6];
        this.f4312j = new short[i6 * i3];
        this.f4314l = new short[i6 * i3];
        this.f4315n = new short[i6 * i3];
    }

    public static void e(int i2, int i3, short[] sArr, int i4, short[] sArr2, int i5, short[] sArr3, int i6) {
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = (i4 * i3) + i7;
            int i9 = (i6 * i3) + i7;
            int i10 = (i5 * i3) + i7;
            for (int i11 = 0; i11 < i2; i11++) {
                sArr[i8] = (short) (((sArr3[i9] * i11) + ((i2 - i11) * sArr2[i10])) / i2);
                i8 += i3;
                i10 += i3;
                i9 += i3;
            }
        }
    }

    public final void a(short[] sArr, int i2, int i3) {
        short[] sArrC = c(this.f4314l, this.m, i3);
        this.f4314l = sArrC;
        int i4 = this.f4304b;
        System.arraycopy(sArr, i2 * i4, sArrC, this.m * i4, i4 * i3);
        this.m += i3;
    }

    public final void b(short[] sArr, int i2, int i3) {
        int i4 = this.f4310h / i3;
        int i5 = this.f4304b;
        int i6 = i3 * i5;
        int i7 = i2 * i5;
        for (int i8 = 0; i8 < i4; i8++) {
            int i9 = 0;
            for (int i10 = 0; i10 < i6; i10++) {
                i9 += sArr[(i8 * i6) + i7 + i10];
            }
            this.f4311i[i8] = (short) (i9 / i6);
        }
    }

    public final short[] c(short[] sArr, int i2, int i3) {
        int length = sArr.length;
        int i4 = this.f4304b;
        int i5 = length / i4;
        return i2 + i3 <= i5 ? sArr : Arrays.copyOf(sArr, (((i5 * 3) / 2) + i3) * i4);
    }

    public final int d(short[] sArr, int i2, int i3, int i4) {
        int i5 = i2 * this.f4304b;
        int i6 = 255;
        int i7 = 1;
        int i8 = 0;
        int i9 = 0;
        while (i3 <= i4) {
            int iAbs = 0;
            for (int i10 = 0; i10 < i3; i10++) {
                iAbs += Math.abs(sArr[i5 + i10] - sArr[(i5 + i3) + i10]);
            }
            if (iAbs * i8 < i7 * i3) {
                i8 = i3;
                i7 = iAbs;
            }
            if (iAbs * i6 > i9 * i3) {
                i6 = i3;
                i9 = iAbs;
            }
            i3++;
        }
        this.f4322u = i7 / i8;
        this.f4323v = i9 / i6;
        return i8;
    }

    public final void f() {
        float f2;
        double d2;
        int iD;
        int i2;
        int i3;
        int iRound;
        int i4;
        int i5;
        int i6;
        long j2;
        long j3;
        int i7 = this.m;
        float f3 = this.f4305c;
        float f4 = this.f4306d;
        double d3 = f3 / f4;
        float f5 = this.f4307e * f4;
        int i8 = this.f4303a;
        int i9 = 1;
        int i10 = this.f4304b;
        int i11 = 0;
        if (d3 > 1.00001d || d3 < 0.99999d) {
            int i12 = this.f4313k;
            int i13 = this.f4310h;
            if (i12 >= i13) {
                int i14 = 0;
                while (true) {
                    int i15 = this.f4319r;
                    if (i15 > 0) {
                        int iMin = Math.min(i13, i15);
                        a(this.f4312j, i14, iMin);
                        this.f4319r -= iMin;
                        i14 += iMin;
                        f2 = f5;
                        d2 = d3;
                        i13 = i13;
                    } else {
                        short[] sArr = this.f4312j;
                        int i16 = i8 > 4000 ? i8 / 4000 : i9;
                        int i17 = this.f4309g;
                        int i18 = this.f4308f;
                        if (i10 == i9 && i16 == i9) {
                            iD = d(sArr, i14, i18, i17);
                            f2 = f5;
                            d2 = d3;
                        } else {
                            b(sArr, i14, i16);
                            f2 = f5;
                            d2 = d3;
                            short[] sArr2 = this.f4311i;
                            int iD2 = d(sArr2, i11, i18 / i16, i17 / i16);
                            if (i16 != 1) {
                                int i19 = iD2 * i16;
                                int i20 = i16 * 4;
                                int i21 = i19 - i20;
                                int i22 = i19 + i20;
                                if (i21 >= i18) {
                                    i18 = i21;
                                }
                                if (i22 <= i17) {
                                    i17 = i22;
                                }
                                if (i10 == 1) {
                                    iD = d(sArr, i14, i18, i17);
                                } else {
                                    b(sArr, i14, 1);
                                    iD = d(sArr2, i11, i18, i17);
                                }
                            } else {
                                iD = iD2;
                            }
                        }
                        int i23 = this.f4322u;
                        int i24 = this.f4323v;
                        if (i23 == 0 || (i2 = this.f4320s) == 0 || i24 > i23 * 3 || i23 * 2 <= this.f4321t * 3) {
                            i2 = iD;
                        }
                        this.f4321t = i23;
                        this.f4320s = iD;
                        if (d2 > 1.0d) {
                            short[] sArr3 = this.f4312j;
                            if (d2 >= 2.0d) {
                                double d4 = (((double) i2) / (d2 - 1.0d)) + this.f4324w;
                                iRound = (int) Math.round(d4);
                                this.f4324w = d4 - ((double) iRound);
                            } else {
                                double d5 = (((2.0d - d2) * ((double) i2)) / (d2 - 1.0d)) + this.f4324w;
                                int iRound2 = (int) Math.round(d5);
                                this.f4319r = iRound2;
                                this.f4324w = d5 - ((double) iRound2);
                                iRound = i2;
                            }
                            short[] sArrC = c(this.f4314l, this.m, iRound);
                            this.f4314l = sArrC;
                            int i25 = i14 + i2;
                            int i26 = i14;
                            int i27 = iRound;
                            e(i27, this.f4304b, sArrC, this.m, sArr3, i26, sArr3, i25);
                            this.m += i27;
                            i14 = i2 + i27 + i26;
                        } else {
                            i13 = i13;
                            int i28 = i14;
                            short[] sArr4 = this.f4312j;
                            if (d2 < 0.5d) {
                                double d6 = ((((double) i2) * d2) / (1.0d - d2)) + this.f4324w;
                                int iRound3 = (int) Math.round(d6);
                                this.f4324w = d6 - ((double) iRound3);
                                i3 = iRound3;
                            } else {
                                double d7 = ((((d2 * 2.0d) - 1.0d) * ((double) i2)) / (1.0d - d2)) + this.f4324w;
                                int iRound4 = (int) Math.round(d7);
                                this.f4319r = iRound4;
                                this.f4324w = d7 - ((double) iRound4);
                                i3 = i2;
                            }
                            int i29 = i2 + i3;
                            short[] sArrC2 = c(this.f4314l, this.m, i29);
                            this.f4314l = sArrC2;
                            System.arraycopy(sArr4, i28 * i10, sArrC2, this.m * i10, i2 * i10);
                            e(i3, this.f4304b, this.f4314l, this.m + i2, sArr4, i28 + i2, sArr4, i28);
                            this.m += i29;
                            i14 = i28 + i3;
                        }
                    }
                    if (i14 + i13 > i12) {
                        break;
                    }
                    i11 = 0;
                    i13 = i13;
                    i9 = 1;
                    f5 = f2;
                    d3 = d2;
                }
                int i30 = this.f4313k - i14;
                short[] sArr5 = this.f4312j;
                System.arraycopy(sArr5, i14 * i10, sArr5, 0, i30 * i10);
                this.f4313k = i30;
            }
            if (f2 != 1.0f || this.m == i7) {
            }
            long j4 = (long) (i8 / f2);
            long j5 = i8;
            while (j4 != 0 && j5 != 0 && j4 % 2 == 0 && j5 % 2 == 0) {
                j4 /= 2;
                j5 /= 2;
            }
            int i31 = this.m - i7;
            short[] sArrC3 = c(this.f4315n, this.f4316o, i31);
            this.f4315n = sArrC3;
            System.arraycopy(this.f4314l, i7 * i10, sArrC3, this.f4316o * i10, i31 * i10);
            this.m = i7;
            this.f4316o += i31;
            int i32 = 0;
            while (true) {
                i4 = this.f4316o;
                i5 = i4 - 1;
                if (i32 >= i5) {
                    break;
                }
                while (true) {
                    i6 = this.f4317p + 1;
                    j2 = i6;
                    long j6 = j2 * j4;
                    j3 = this.f4318q;
                    if (j6 <= j3 * j5) {
                        break;
                    }
                    this.f4314l = c(this.f4314l, this.m, 1);
                    int i33 = 0;
                    while (i33 < i10) {
                        short[] sArr6 = this.f4314l;
                        int i34 = (this.m * i10) + i33;
                        short[] sArr7 = this.f4315n;
                        int i35 = (i32 * i10) + i33;
                        short s2 = sArr7[i35];
                        short s3 = sArr7[i35 + i10];
                        long j7 = ((long) this.f4318q) * j5;
                        int i36 = this.f4317p;
                        long j8 = j4;
                        int i37 = i32;
                        long j9 = ((long) (i36 + 1)) * j8;
                        long j10 = j9 - j7;
                        long j11 = j9 - (((long) i36) * j8);
                        sArr6[i34] = (short) ((((j11 - j10) * ((long) s3)) + (((long) s2) * j10)) / j11);
                        i33++;
                        i32 = i37;
                        j4 = j8;
                    }
                    this.f4318q++;
                    this.m++;
                    i32 = i32;
                    j4 = j4;
                }
                long j12 = j4;
                int i38 = i32;
                this.f4317p = i6;
                if (j2 == j5) {
                    this.f4317p = 0;
                    k.g(j3 == j12);
                    this.f4318q = 0;
                }
                i32 = i38 + 1;
                j4 = j12;
            }
            if (i5 == 0) {
                return;
            }
            short[] sArr8 = this.f4315n;
            System.arraycopy(sArr8, i5 * i10, sArr8, 0, (i4 - i5) * i10);
            this.f4316o -= i5;
            return;
        }
        a(this.f4312j, 0, this.f4313k);
        this.f4313k = 0;
        f2 = f5;
        if (f2 != 1.0f) {
        }
    }
}
