package p060z0;

import T.AbstractC0099b;
import T.C0098a;
import T.I;
import T.K;
import T.q;
import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicInteger;
import p000a.a;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p037o.D;
import p044r.k;
import p044r.o;
import p044r.w;

/* JADX INFO: renamed from: z0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0182f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f5994a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f5998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public I f5999f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6001h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6002i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f6003j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C0136n f6004k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6005l;
    public int m;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6000g = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f6008p = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f5995b = new AtomicInteger();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f6006n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6007o = -1;

    public C0182f(int i2, int i3, String str) {
        this.f5994a = new o(new byte[i3]);
        this.f5996c = str;
        this.f5997d = i2;
    }

    @Override // p060z0.h
    public final void a() {
        this.f6000g = 0;
        this.f6001h = 0;
        this.f6002i = 0;
        this.f6008p = -9223372036854775807L;
        this.f5995b.set(0);
    }

    public final boolean b(o oVar, byte[] bArr, int i2) {
        int iMin = Math.min(oVar.a(), i2 - this.f6001h);
        oVar.f(bArr, this.f6001h, iMin);
        int i3 = this.f6001h + iMin;
        this.f6001h = i3;
        return i3 == i2;
    }

    /* JADX WARN: Code duplicated, block: B:178:0x0478  */
    /* JADX WARN: Code duplicated, block: B:181:0x0480  */
    /* JADX WARN: Code duplicated, block: B:183:0x0483 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x0485  */
    /* JADX WARN: Code duplicated, block: B:187:0x0495  */
    /* JADX WARN: Code duplicated, block: B:189:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:190:0x04b2  */
    @Override // p060z0.h
    public final void c(o oVar) throws D {
        int i2;
        int i3;
        byte b2;
        boolean z2;
        int i4;
        int i5;
        byte b3;
        int i6;
        byte b4;
        int i7;
        byte b5;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        long jR;
        int i14;
        long jR2;
        int i15;
        int i16;
        int i17;
        int i18;
        k.h(this.f5999f);
        while (oVar.a() > 0) {
            int i19 = this.f6000g;
            int i20 = 8;
            o oVar2 = this.f5994a;
            switch (i19) {
                case 0:
                    while (oVar.a() > 0) {
                        int i21 = this.f6002i << 8;
                        this.f6002i = i21;
                        int iU = i21 | oVar.u();
                        this.f6002i = iU;
                        if (iU == 2147385345 || iU == -25230976 || iU == 536864768 || iU == -14745368) {
                            i2 = 1;
                        } else if (iU == 1683496997 || iU == 622876772) {
                            i2 = 2;
                        } else if (iU == 1078008818 || iU == -233094848) {
                            i2 = 3;
                        } else {
                            i2 = (iU == 1908687592 || iU == -398277519) ? 4 : 0;
                        }
                        this.m = i2;
                        if (i2 != 0) {
                            byte[] bArr = oVar2.f4528a;
                            bArr[0] = (byte) ((iU >> 24) & 255);
                            bArr[1] = (byte) ((iU >> 16) & 255);
                            bArr[2] = (byte) ((iU >> 8) & 255);
                            bArr[3] = (byte) (iU & 255);
                            this.f6001h = 4;
                            this.f6002i = 0;
                            if (i2 != 3 && i2 != 4) {
                                if (i2 == 1) {
                                    this.f6000g = 1;
                                } else {
                                    this.f6000g = 2;
                                }
                            }
                            this.f6000g = 4;
                        }
                        break;
                    }
                    break;
                case 1:
                    if (b(oVar, oVar2.f4528a, 18)) {
                        byte[] bArr2 = oVar2.f4528a;
                        if (this.f6004k == null) {
                            String str = this.f5998e;
                            K k2 = AbstractC0099b.k(bArr2);
                            k2.t(60);
                            int i22 = AbstractC0099b.f2306j[k2.i(6)];
                            int i23 = AbstractC0099b.f2307k[k2.i(4)];
                            int i24 = k2.i(5);
                            int i25 = i24 >= 29 ? -1 : (AbstractC0099b.f2308l[i24] * 1000) / 2;
                            k2.t(10);
                            int i26 = i22 + (k2.i(2) > 0 ? 1 : 0);
                            C0135m c0135m = new C0135m();
                            c0135m.f4089a = str;
                            c0135m.m = C.m("audio/vnd.dts");
                            c0135m.f4096h = i25;
                            c0135m.f4079B = i26;
                            c0135m.f4080C = i23;
                            c0135m.f4104q = null;
                            c0135m.f4092d = this.f5996c;
                            c0135m.f4094f = this.f5997d;
                            C0136n c0136n = new C0136n(c0135m);
                            this.f6004k = c0136n;
                            this.f5999f.a(c0136n);
                        }
                        byte b6 = bArr2[0];
                        if (b6 != -2) {
                            if (b6 == -1) {
                                i7 = ((bArr2[7] & 3) << 12) | ((bArr2[6] & 255) << 4);
                                b5 = bArr2[9];
                            } else if (b6 != 31) {
                                i3 = ((bArr2[5] & 3) << 12) | ((bArr2[6] & 255) << 4);
                                b2 = bArr2[7];
                            } else {
                                i7 = ((bArr2[6] & 3) << 12) | ((bArr2[7] & 255) << 4);
                                b5 = bArr2[8];
                            }
                            i4 = (i7 | ((b5 & 60) >> 2)) + 1;
                            z2 = true;
                            if (z2) {
                                i4 = (i4 * 16) / 14;
                            }
                            this.f6005l = i4;
                            if (b6 != -2) {
                                if (b6 != -1) {
                                    i5 = (bArr2[4] & 7) << 4;
                                    b4 = bArr2[7];
                                } else if (b6 != 31) {
                                    i5 = (bArr2[4] & 1) << 6;
                                    b3 = bArr2[5];
                                } else {
                                    i5 = (bArr2[5] & 7) << 4;
                                    b4 = bArr2[6];
                                }
                                i6 = b4 & 60;
                                this.f6003j = a.k(w.P((((i6 >> 2) | i5) + 1) * 32, this.f6004k.f4117D));
                                oVar2.G(0);
                                this.f5999f.c(oVar2, 18, 0);
                                this.f6000g = 6;
                            } else {
                                i5 = (bArr2[5] & 1) << 6;
                                b3 = bArr2[4];
                            }
                            i6 = b3 & 252;
                            this.f6003j = a.k(w.P((((i6 >> 2) | i5) + 1) * 32, this.f6004k.f4117D));
                            oVar2.G(0);
                            this.f5999f.c(oVar2, 18, 0);
                            this.f6000g = 6;
                        } else {
                            i3 = ((bArr2[4] & 3) << 12) | ((bArr2[7] & 255) << 4);
                            b2 = bArr2[6];
                        }
                        i4 = (i3 | ((b2 & 240) >> 4)) + 1;
                        z2 = false;
                        if (z2) {
                            i4 = (i4 * 16) / 14;
                        }
                        this.f6005l = i4;
                        if (b6 != -2) {
                            if (b6 != -1) {
                                i5 = (bArr2[4] & 7) << 4;
                                b4 = bArr2[7];
                            } else if (b6 != 31) {
                                i5 = (bArr2[4] & 1) << 6;
                                b3 = bArr2[5];
                            } else {
                                i5 = (bArr2[5] & 7) << 4;
                                b4 = bArr2[6];
                            }
                            i6 = b4 & 60;
                            this.f6003j = a.k(w.P((((i6 >> 2) | i5) + 1) * 32, this.f6004k.f4117D));
                            oVar2.G(0);
                            this.f5999f.c(oVar2, 18, 0);
                            this.f6000g = 6;
                        } else {
                            i5 = (bArr2[5] & 1) << 6;
                            b3 = bArr2[4];
                        }
                        i6 = b3 & 252;
                        this.f6003j = a.k(w.P((((i6 >> 2) | i5) + 1) * 32, this.f6004k.f4117D));
                        oVar2.G(0);
                        this.f5999f.c(oVar2, 18, 0);
                        this.f6000g = 6;
                        break;
                    }
                    break;
                case 2:
                    if (b(oVar, oVar2.f4528a, 7)) {
                        K k3 = AbstractC0099b.k(oVar2.f4528a);
                        k3.t(42);
                        this.f6006n = k3.i(k3.h() ? 12 : 8) + 1;
                        this.f6000g = 3;
                    }
                    break;
                case 3:
                    if (b(oVar, oVar2.f4528a, this.f6006n)) {
                        K k4 = AbstractC0099b.k(oVar2.f4528a);
                        k4.t(40);
                        int i27 = k4.i(2);
                        if (k4.h()) {
                            i8 = 20;
                            i9 = 12;
                        } else {
                            i8 = 16;
                            i9 = 8;
                        }
                        k4.t(i9);
                        int i28 = k4.i(i8) + 1;
                        boolean zH = k4.h();
                        if (zH) {
                            i10 = k4.i(2);
                            i11 = (k4.i(3) + 1) * 512;
                            if (k4.h()) {
                                k4.t(36);
                            }
                            int i29 = k4.i(3) + 1;
                            int i30 = k4.i(3) + 1;
                            if (i29 != 1 || i30 != 1) {
                                throw D.c("Multiple audio presentations or assets not supported");
                            }
                            int i31 = i27 + 1;
                            int i32 = k4.i(i31);
                            int i33 = 0;
                            while (i33 < i31) {
                                if (((i32 >> i33) & 1) == 1) {
                                    k4.t(i20);
                                }
                                i33++;
                                i20 = 8;
                            }
                            if (k4.h()) {
                                k4.t(2);
                                int i34 = (k4.i(2) + 1) << 2;
                                int i35 = k4.i(2) + 1;
                                for (int i36 = 0; i36 < i35; i36++) {
                                    k4.t(i34);
                                }
                            }
                        } else {
                            i10 = -1;
                            i11 = 0;
                        }
                        k4.t(i8);
                        k4.t(12);
                        if (zH) {
                            if (k4.h()) {
                                k4.t(4);
                            }
                            if (k4.h()) {
                                k4.t(24);
                            }
                            if (k4.h()) {
                                k4.u(k4.i(10) + 1);
                            }
                            k4.t(5);
                            i13 = AbstractC0099b.m[k4.i(4)];
                            i12 = k4.i(8) + 1;
                        } else {
                            i12 = -1;
                            i13 = -2147483647;
                        }
                        if (zH) {
                            if (i10 == 0) {
                                i14 = 32000;
                            } else if (i10 == 1) {
                                i14 = 44100;
                            } else {
                                if (i10 != 2) {
                                    throw D.a(null, "Unsupported reference clock code in DTS HD header: " + i10);
                                }
                                i14 = 48000;
                            }
                            int i37 = w.f4543a;
                            jR = w.R(i11, 1000000L, i14, RoundingMode.DOWN);
                        } else {
                            jR = -9223372036854775807L;
                        }
                        g(new C0098a("audio/vnd.dts.hd;profile=lbr", i12, i13, i28, jR));
                        this.f6005l = i28;
                        this.f6003j = jR == -9223372036854775807L ? 0L : jR;
                        oVar2.G(0);
                        this.f5999f.c(oVar2, this.f6006n, 0);
                        this.f6000g = 6;
                    } else {
                        continue;
                    }
                    break;
                case 4:
                    if (b(oVar, oVar2.f4528a, 6)) {
                        K k5 = AbstractC0099b.k(oVar2.f4528a);
                        k5.t(32);
                        int iS = AbstractC0099b.s(k5, AbstractC0099b.f2313r) + 1;
                        this.f6007o = iS;
                        int i38 = this.f6001h;
                        if (i38 > iS) {
                            int i39 = i38 - iS;
                            this.f6001h = i38 - i39;
                            oVar.G(oVar.f4529b - i39);
                        }
                        this.f6000g = 5;
                    }
                    break;
                case 5:
                    if (b(oVar, oVar2.f4528a, this.f6007o)) {
                        byte[] bArr3 = oVar2.f4528a;
                        K k6 = AbstractC0099b.k(bArr3);
                        int i40 = k6.i(32) == 1078008818 ? 1 : 0;
                        int iS2 = AbstractC0099b.s(k6, AbstractC0099b.f2309n);
                        int i41 = iS2 + 1;
                        if (i40 == 0) {
                            jR2 = -9223372036854775807L;
                            i15 = -2147483647;
                        } else {
                            if (!k6.h()) {
                                throw D.c("Only supports full channel mask-based audio presentation");
                            }
                            int i42 = iS2 - 1;
                            int i43 = ((bArr3[i42] << 8) & 65535) | (bArr3[iS2] & 255);
                            int i44 = w.f4543a;
                            int i45 = 65535;
                            for (int i46 = 0; i46 < i42; i46++) {
                                byte b7 = bArr3[i46];
                                int i47 = (((i45 >> 12) & 255) ^ ((b7 & 255) >> 4)) & 255;
                                int i48 = (i45 << 4) & 65535;
                                int[] iArr = w.f4556o;
                                int i49 = (iArr[i47] ^ i48) & 65535;
                                i45 = (((i49 << 4) & 65535) ^ iArr[((b7 & 15) ^ ((i49 >> 12) & 255)) & 255]) & 65535;
                            }
                            if (i43 != i45) {
                                throw D.a(null, "CRC check failed");
                            }
                            int i50 = k6.i(2);
                            if (i50 != 0) {
                                if (i50 == 1) {
                                    i17 = 480;
                                } else {
                                    if (i50 != 2) {
                                        throw D.a(null, "Unsupported base duration index in DTS UHD header: " + i50);
                                    }
                                    i17 = 384;
                                }
                                i16 = 3;
                            } else {
                                i16 = 3;
                                i17 = 512;
                            }
                            int i51 = (k6.i(i16) + 1) * i17;
                            int i52 = k6.i(2);
                            if (i52 == 0) {
                                i18 = 32000;
                            } else if (i52 == 1) {
                                i18 = 44100;
                            } else {
                                if (i52 != 2) {
                                    throw D.a(null, "Unsupported clock rate index in DTS UHD header: " + i52);
                                }
                                i18 = 48000;
                            }
                            if (k6.h()) {
                                k6.t(36);
                            }
                            int i53 = i18 * (1 << k6.i(2));
                            jR2 = w.R(i51, 1000000L, i18, RoundingMode.DOWN);
                            i15 = i53;
                        }
                        int iS3 = 0;
                        for (int i54 = 0; i54 < i40; i54++) {
                            iS3 += AbstractC0099b.s(k6, AbstractC0099b.f2310o);
                        }
                        AtomicInteger atomicInteger = this.f5995b;
                        if (i40 != 0) {
                            atomicInteger.set(AbstractC0099b.s(k6, AbstractC0099b.f2311p));
                        }
                        int iS4 = iS3 + (atomicInteger.get() != 0 ? AbstractC0099b.s(k6, AbstractC0099b.f2312q) : 0) + i41;
                        C0098a c0098a = new C0098a("audio/vnd.dts.uhd;profile=p2", 2, i15, iS4, jR2);
                        if (this.m == 3) {
                            g(c0098a);
                        }
                        this.f6005l = iS4;
                        this.f6003j = jR2 == -9223372036854775807L ? 0L : jR2;
                        oVar2.G(0);
                        this.f5999f.c(oVar2, this.f6007o, 0);
                        this.f6000g = 6;
                    } else {
                        continue;
                    }
                    break;
                case 6:
                    int iMin = Math.min(oVar.a(), this.f6005l - this.f6001h);
                    this.f5999f.c(oVar, iMin, 0);
                    int i55 = this.f6001h + iMin;
                    this.f6001h = i55;
                    if (i55 == this.f6005l) {
                        k.g(this.f6008p != -9223372036854775807L);
                        this.f5999f.d(this.f6008p, this.m == 4 ? 0 : 1, this.f6005l, 0, null);
                        this.f6008p += this.f6003j;
                        this.f6000g = 0;
                    }
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // p060z0.h
    public final void e(long j2, int i2) {
        this.f6008p = j2;
    }

    @Override // p060z0.h
    public final void f(q qVar, E e2) {
        e2.a();
        e2.b();
        this.f5998e = e2.f5943e;
        e2.b();
        this.f5999f = qVar.E(e2.f5942d, 1);
    }

    public final void g(C0098a c0098a) {
        int i2 = c0098a.f2295b;
        String str = c0098a.f2294a;
        int i3 = c0098a.f2296c;
        if (i2 == -2147483647 || i3 == -1) {
            return;
        }
        C0136n c0136n = this.f6004k;
        if (c0136n != null && i3 == c0136n.f4116C && i2 == c0136n.f4117D && str.equals(c0136n.f4139n)) {
            return;
        }
        C0136n c0136n2 = this.f6004k;
        C0135m c0135m = c0136n2 == null ? new C0135m() : c0136n2.a();
        c0135m.f4089a = this.f5998e;
        c0135m.m = C.m(str);
        c0135m.f4079B = i3;
        c0135m.f4080C = i2;
        c0135m.f4092d = this.f5996c;
        c0135m.f4094f = this.f5997d;
        C0136n c0136n3 = new C0136n(c0135m);
        this.f6004k = c0136n3;
        this.f5999f.a(c0136n3);
    }

    @Override // p060z0.h
    public final void d(boolean z2) {
    }
}
