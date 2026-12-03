package p060z0;

import S0.Z;
import T.I;
import T.K;
import T.q;
import p000a.a;
import p012e1.d;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p037o.D;
import p044r.k;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class u implements h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f6172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public I f6173f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6176i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6178k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6179l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f6180n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6181o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f6185s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f6187u;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6171d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f6168a = new o(new byte[15], 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f6169b = new K();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f6170c = new o();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final v f6182p = new v();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f6183q = -2147483647;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f6184r = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f6186t = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f6177j = true;
    public boolean m = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f6174g = -9.223372036854776E18d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f6175h = -9.223372036854776E18d;

    @Override // p060z0.h
    public final void a() {
        this.f6171d = 0;
        this.f6179l = 0;
        this.f6168a.D(2);
        this.f6180n = 0;
        this.f6181o = 0;
        this.f6183q = -2147483647;
        this.f6184r = -1;
        this.f6185s = 0;
        this.f6186t = -1L;
        this.f6187u = false;
        this.f6176i = false;
        this.m = true;
        this.f6177j = true;
        this.f6174g = -9.223372036854776E18d;
        this.f6175h = -9.223372036854776E18d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:155:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:157:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:159:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:162:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:189:0x03b2  */
    /* JADX WARN: Instruction removed from duplicated block: B:155:0x02c1, please report this as an issue */
    @Override // p060z0.h
    public final void c(o oVar) throws D {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        char c2;
        byte[] bArr;
        long j2;
        long j3;
        Z zO;
        int i7;
        long j4;
        boolean z2;
        int i8;
        k.h(this.f6173f);
        while (oVar.a() > 0) {
            int i9 = this.f6171d;
            int i10 = 8;
            int i11 = 3;
            int i12 = 1;
            if (i9 != 0) {
                o oVar2 = this.f6170c;
                v vVar = this.f6182p;
                if (i9 == 1) {
                    int iA = oVar.a();
                    o oVar3 = this.f6168a;
                    int iMin = Math.min(iA, oVar3.a());
                    oVar.f(oVar3.f4528a, oVar3.f4529b, iMin);
                    oVar3.H(iMin);
                    if (oVar3.a() == 0) {
                        int i13 = oVar3.f4530c;
                        byte[] bArr2 = oVar3.f4528a;
                        K k2 = this.f6169b;
                        k2.p(bArr2, i13);
                        k2.f();
                        int iZ = d.z(k2, 3, 8, 8);
                        vVar.f6188a = iZ;
                        if (iZ != -1) {
                            k.c(Math.max(Math.max(2, 8), 32) <= 63);
                            a.j(a.j(3L, 255L), 4294967296L);
                            if (k2.b() < 2) {
                                j4 = -1;
                            } else {
                                long jK = k2.k(2);
                                if (jK == 3) {
                                    if (k2.b() >= 8) {
                                        long jK2 = k2.k(8);
                                        jK += jK2;
                                        if (jK2 == 255) {
                                            if (k2.b() >= 32) {
                                                jK = k2.k(32) + jK;
                                            }
                                        }
                                    }
                                    j4 = -1;
                                }
                                j4 = jK;
                            }
                            vVar.f6189b = j4;
                            if (j4 == -1) {
                                z2 = false;
                            } else {
                                if (j4 > 16) {
                                    throw D.c("Contains sub-stream with an invalid packet label " + vVar.f6189b);
                                }
                                if (j4 == 0) {
                                    int i14 = vVar.f6188a;
                                    if (i14 == 1) {
                                        throw D.a(null, "Mpegh3daConfig packet with invalid packet label 0");
                                    }
                                    if (i14 == 2) {
                                        throw D.a(null, "Mpegh3daFrame packet with invalid packet label 0");
                                    }
                                    if (i14 == 17) {
                                        throw D.a(null, "AudioTruncation packet with invalid packet label 0");
                                    }
                                }
                                int iZ2 = d.z(k2, 11, 24, 24);
                                vVar.f6190c = iZ2;
                                if (iZ2 != -1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            i8 = 0;
                            this.f6180n = 0;
                            this.f6181o = vVar.f6190c + i13 + this.f6181o;
                        } else {
                            i8 = 0;
                        }
                        if (z2) {
                            oVar3.G(i8);
                            this.f6173f.c(oVar3, oVar3.f4530c, i8);
                            oVar3.D(2);
                            oVar2.D(vVar.f6190c);
                            this.m = true;
                            this.f6171d = 2;
                        } else {
                            int i15 = oVar3.f4530c;
                            if (i15 < 15) {
                                oVar3.F(i15 + 1);
                                this.m = false;
                            }
                        }
                    } else {
                        this.m = false;
                    }
                } else {
                    if (i9 != 2) {
                        throw new IllegalStateException();
                    }
                    int i16 = vVar.f6188a;
                    if (i16 == 1 || i16 == 17) {
                        int i17 = oVar.f4529b;
                        int iMin2 = Math.min(oVar.a(), oVar2.a());
                        oVar.f(oVar2.f4528a, oVar2.f4529b, iMin2);
                        oVar2.H(iMin2);
                        oVar.G(i17);
                    }
                    int iMin3 = Math.min(oVar.a(), vVar.f6190c - this.f6180n);
                    this.f6173f.c(oVar, iMin3, 0);
                    int i18 = this.f6180n + iMin3;
                    this.f6180n = i18;
                    if (i18 != vVar.f6190c) {
                        continue;
                    } else {
                        int i19 = vVar.f6188a;
                        if (i19 == 1) {
                            byte[] bArr3 = oVar2.f4528a;
                            K k3 = new K(bArr3, bArr3.length);
                            int i20 = k3.i(8);
                            int i21 = k3.i(5);
                            if (i21 != 31) {
                                switch (i21) {
                                    case 0:
                                        i5 = 96000;
                                        break;
                                    case 1:
                                        i5 = 88200;
                                        break;
                                    case 2:
                                        i5 = 64000;
                                        break;
                                    case 3:
                                        i5 = 48000;
                                        break;
                                    case 4:
                                        i5 = 44100;
                                        break;
                                    case 5:
                                        i5 = 32000;
                                        break;
                                    case 6:
                                        i5 = 24000;
                                        break;
                                    case 7:
                                        i5 = 22050;
                                        break;
                                    case 8:
                                        i5 = 16000;
                                        break;
                                    case 9:
                                        i5 = 12000;
                                        break;
                                    case 10:
                                        i5 = 11025;
                                        break;
                                    case 11:
                                        i5 = 8000;
                                        break;
                                    case 12:
                                        i5 = 7350;
                                        break;
                                    case 13:
                                    case 14:
                                    default:
                                        throw D.c("Unsupported sampling rate index " + i21);
                                    case 15:
                                        i5 = 57600;
                                        break;
                                    case 16:
                                        i5 = 51200;
                                        break;
                                    case 17:
                                        i5 = 40000;
                                        break;
                                    case 18:
                                        i5 = 38400;
                                        break;
                                    case 19:
                                        i5 = 34150;
                                        break;
                                    case 20:
                                        i5 = 28800;
                                        break;
                                    case 21:
                                        i5 = 25600;
                                        break;
                                    case 22:
                                        i5 = 20000;
                                        break;
                                    case 23:
                                        i5 = 19200;
                                        break;
                                    case 24:
                                        i5 = 17075;
                                        break;
                                    case 25:
                                        i5 = 14400;
                                        break;
                                    case 26:
                                        i5 = 12800;
                                        break;
                                    case 27:
                                        i5 = 9600;
                                        break;
                                }
                            } else {
                                i5 = k3.i(24);
                            }
                            int i22 = k3.i(3);
                            if (i22 == 0) {
                                i6 = 768;
                            } else if (i22 == 1) {
                                i6 = 1024;
                            } else if (i22 == 2 || i22 == 3) {
                                i6 = 2048;
                            } else {
                                if (i22 != 4) {
                                    throw D.c("Unsupported coreSbrFrameLengthIndex " + i22);
                                }
                                i6 = 4096;
                            }
                            int i23 = i6;
                            if (i22 == 0 || i22 == 1) {
                                c2 = 0;
                            } else if (i22 == 2) {
                                c2 = 2;
                            } else if (i22 == 3) {
                                c2 = 3;
                            } else {
                                if (i22 != 4) {
                                    throw D.c("Unsupported coreSbrFrameLengthIndex " + i22);
                                }
                                c2 = 1;
                            }
                            k3.t(2);
                            d.I(k3);
                            int i24 = k3.i(5);
                            int i25 = 0;
                            int iZ3 = 0;
                            while (true) {
                                int i26 = i12;
                                int i27 = 16;
                                if (i25 < i24 + 1) {
                                    int i28 = k3.i(3);
                                    iZ3 = d.z(k3, 5, 8, 16) + 1 + iZ3;
                                    if ((i28 == 0 || i28 == 2) && k3.h()) {
                                        d.I(k3);
                                    }
                                    i25++;
                                    i12 = i26;
                                } else {
                                    int iZ4 = d.z(k3, 4, 8, 16) + 1;
                                    k3.s();
                                    int i29 = 0;
                                    while (true) {
                                        double d2 = 2.0d;
                                        if (i29 < iZ4) {
                                            int i30 = k3.i(2);
                                            if (i30 == 0) {
                                                k3.t(i11);
                                                if (k3.h()) {
                                                    k3.t(13);
                                                }
                                                if (c2 > 0) {
                                                    d.H(k3);
                                                }
                                            } else if (i30 == i26) {
                                                k3.t(i11);
                                                boolean zH = k3.h();
                                                if (zH) {
                                                    k3.t(13);
                                                }
                                                if (zH) {
                                                    k3.s();
                                                }
                                                if (c2 > 0) {
                                                    d.H(k3);
                                                    i7 = k3.i(2);
                                                } else {
                                                    i7 = 0;
                                                }
                                                if (i7 > 0) {
                                                    k3.t(6);
                                                    int i31 = k3.i(2);
                                                    k3.t(4);
                                                    if (k3.h()) {
                                                        k3.t(5);
                                                    }
                                                    if (i7 == 2 || i7 == i11) {
                                                        k3.t(6);
                                                    }
                                                    if (i31 == 2) {
                                                        k3.s();
                                                    }
                                                }
                                                int iFloor = ((int) Math.floor(Math.log(iZ3 - 1) / Math.log(2.0d))) + 1;
                                                int i32 = k3.i(2);
                                                if (i32 > 0 && k3.h()) {
                                                    k3.t(iFloor);
                                                }
                                                if (k3.h()) {
                                                    k3.t(iFloor);
                                                }
                                                if (c2 == 0 && i32 == 0) {
                                                    k3.s();
                                                }
                                            } else if (i30 == i11) {
                                                d.z(k3, 4, i10, i27);
                                                int iZ5 = d.z(k3, 4, i10, i27);
                                                if (k3.h()) {
                                                    d.z(k3, i10, i27, 0);
                                                }
                                                k3.s();
                                                if (iZ5 > 0) {
                                                    k3.t(iZ5 * 8);
                                                }
                                            }
                                            i29++;
                                            i10 = 8;
                                            i11 = 3;
                                            i27 = 16;
                                            i26 = 1;
                                        } else {
                                            if (k3.h()) {
                                                int i33 = 8;
                                                int iZ6 = d.z(k3, 2, 4, 8) + 1;
                                                int i34 = 0;
                                                bArr = null;
                                                while (i34 < iZ6) {
                                                    int iZ7 = d.z(k3, 4, i33, 16);
                                                    int iZ8 = d.z(k3, 4, i33, 16);
                                                    if (iZ7 == 7) {
                                                        int i35 = k3.i(4) + 1;
                                                        k3.t(4);
                                                        byte[] bArr4 = new byte[i35];
                                                        for (int i36 = 0; i36 < i35; i36++) {
                                                            bArr4[i36] = (byte) k3.i(i33);
                                                        }
                                                        bArr = bArr4;
                                                    } else {
                                                        k3.t(iZ8 * i33);
                                                    }
                                                    i34++;
                                                    i33 = 8;
                                                }
                                            } else {
                                                bArr = null;
                                            }
                                            switch (i5) {
                                                case 14700:
                                                case 16000:
                                                    d2 = 3.0d;
                                                    this.f6183q = (int) (((double) i5) * d2);
                                                    this.f6184r = (int) (((double) i23) * d2);
                                                    j2 = this.f6186t;
                                                    j3 = vVar.f6189b;
                                                    if (j2 != j3) {
                                                        this.f6186t = j3;
                                                        String strConcat = i20 != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(i20))) : "mhm1";
                                                        if (bArr != null || bArr.length <= 0) {
                                                            zO = null;
                                                        } else {
                                                            zO = S0.I.o(w.f4548f, bArr);
                                                        }
                                                        C0135m c0135m = new C0135m();
                                                        c0135m.f4089a = this.f6172e;
                                                        c0135m.m = C.m("audio/mhm1");
                                                        c0135m.f4080C = this.f6183q;
                                                        c0135m.f4098j = strConcat;
                                                        c0135m.f4103p = zO;
                                                        this.f6173f.a(new C0136n(c0135m));
                                                    }
                                                    i3 = 1;
                                                    this.f6187u = true;
                                                    break;
                                                case 22050:
                                                case 24000:
                                                    this.f6183q = (int) (((double) i5) * d2);
                                                    this.f6184r = (int) (((double) i23) * d2);
                                                    j2 = this.f6186t;
                                                    j3 = vVar.f6189b;
                                                    if (j2 != j3) {
                                                        this.f6186t = j3;
                                                        if (i20 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            zO = null;
                                                        } else {
                                                            zO = null;
                                                        }
                                                        C0135m c0135m2 = new C0135m();
                                                        c0135m2.f4089a = this.f6172e;
                                                        c0135m2.m = C.m("audio/mhm1");
                                                        c0135m2.f4080C = this.f6183q;
                                                        c0135m2.f4098j = strConcat;
                                                        c0135m2.f4103p = zO;
                                                        this.f6173f.a(new C0136n(c0135m2));
                                                    }
                                                    i3 = 1;
                                                    this.f6187u = true;
                                                    break;
                                                case 29400:
                                                case 32000:
                                                case 58800:
                                                case 64000:
                                                    d2 = 1.5d;
                                                    this.f6183q = (int) (((double) i5) * d2);
                                                    this.f6184r = (int) (((double) i23) * d2);
                                                    j2 = this.f6186t;
                                                    j3 = vVar.f6189b;
                                                    if (j2 != j3) {
                                                        this.f6186t = j3;
                                                        if (i20 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            zO = null;
                                                        } else {
                                                            zO = null;
                                                        }
                                                        C0135m c0135m3 = new C0135m();
                                                        c0135m3.f4089a = this.f6172e;
                                                        c0135m3.m = C.m("audio/mhm1");
                                                        c0135m3.f4080C = this.f6183q;
                                                        c0135m3.f4098j = strConcat;
                                                        c0135m3.f4103p = zO;
                                                        this.f6173f.a(new C0136n(c0135m3));
                                                    }
                                                    i3 = 1;
                                                    this.f6187u = true;
                                                    break;
                                                case 44100:
                                                case 48000:
                                                case 88200:
                                                case 96000:
                                                    d2 = 1.0d;
                                                    this.f6183q = (int) (((double) i5) * d2);
                                                    this.f6184r = (int) (((double) i23) * d2);
                                                    j2 = this.f6186t;
                                                    j3 = vVar.f6189b;
                                                    if (j2 != j3) {
                                                        this.f6186t = j3;
                                                        if (i20 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            zO = null;
                                                        } else {
                                                            zO = null;
                                                        }
                                                        C0135m c0135m4 = new C0135m();
                                                        c0135m4.f4089a = this.f6172e;
                                                        c0135m4.m = C.m("audio/mhm1");
                                                        c0135m4.f4080C = this.f6183q;
                                                        c0135m4.f4098j = strConcat;
                                                        c0135m4.f4103p = zO;
                                                        this.f6173f.a(new C0136n(c0135m4));
                                                    }
                                                    i3 = 1;
                                                    this.f6187u = true;
                                                    break;
                                                default:
                                                    throw D.c("Unsupported sampling rate " + i5);
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            if (i19 == 17) {
                                byte[] bArr5 = oVar2.f4528a;
                                K k4 = new K(bArr5, bArr5.length);
                                if (k4.h()) {
                                    k4.t(2);
                                    i4 = k4.i(13);
                                } else {
                                    i4 = 0;
                                }
                                this.f6185s = i4;
                            } else if (i19 == 2) {
                                if (this.f6187u) {
                                    this.f6177j = false;
                                    i2 = 1;
                                } else {
                                    i2 = 0;
                                }
                                double d3 = (((double) (this.f6184r - this.f6185s)) * 1000000.0d) / ((double) this.f6183q);
                                long jRound = Math.round(this.f6174g);
                                if (this.f6176i) {
                                    this.f6176i = false;
                                    this.f6174g = this.f6175h;
                                } else {
                                    this.f6174g += d3;
                                }
                                this.f6173f.d(jRound, i2, this.f6181o, 0, null);
                                this.f6187u = false;
                                this.f6185s = 0;
                                this.f6181o = 0;
                            }
                            i3 = 1;
                        }
                        this.f6171d = i3;
                    }
                }
            } else {
                int i37 = this.f6178k;
                if ((i37 & 2) == 0) {
                    oVar.G(oVar.f4530c);
                } else {
                    if ((i37 & 4) == 0) {
                        while (true) {
                            if (oVar.a() > 0) {
                                int i38 = this.f6179l << 8;
                                this.f6179l = i38;
                                int iU = i38 | oVar.u();
                                this.f6179l = iU;
                                if ((iU & 16777215) == 12583333) {
                                    oVar.G(oVar.f4529b - 3);
                                    this.f6179l = 0;
                                }
                            }
                        }
                    }
                    this.f6171d = 1;
                }
            }
        }
    }

    @Override // p060z0.h
    public final void e(long j2, int i2) {
        this.f6178k = i2;
        if (!this.f6177j && (this.f6181o != 0 || !this.m)) {
            this.f6176i = true;
        }
        if (j2 != -9223372036854775807L) {
            if (this.f6176i) {
                this.f6175h = j2;
            } else {
                this.f6174g = j2;
            }
        }
    }

    @Override // p060z0.h
    public final void f(q qVar, E e2) {
        e2.a();
        e2.b();
        this.f6172e = e2.f5943e;
        e2.b();
        this.f6173f = qVar.E(e2.f5942d, 1);
    }

    @Override // p060z0.h
    public final void d(boolean z2) {
    }
}
