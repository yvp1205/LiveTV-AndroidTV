package p035n0;

import L.T;
import L.X;
import R0.d;
import S0.F;
import S0.I;
import S0.Z;
import T.AbstractC0099b;
import T.C0098a;
import T.C0101d;
import T.C0102e;
import T.K;
import T.x;
import android.util.Pair;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import p037o.C;
import p037o.C0128f;
import p037o.C0133k;
import p037o.C0135m;
import p037o.C0136n;
import p037o.D;
import p044r.a;
import p044r.k;
import p044r.o;
import p044r.w;
import p046s.b;
import p046s.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f3795a;

    static {
        int i2 = w.f4543a;
        f3795a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static X a(int i2, o oVar) {
        oVar.G(i2 + 12);
        oVar.H(1);
        b(oVar);
        oVar.H(2);
        int iU = oVar.u();
        if ((iU & 128) != 0) {
            oVar.H(2);
        }
        if ((iU & 64) != 0) {
            oVar.H(oVar.u());
        }
        if ((iU & 32) != 0) {
            oVar.H(2);
        }
        oVar.H(1);
        b(oVar);
        String strE = C.e(oVar.u());
        if ("audio/mpeg".equals(strE) || "audio/vnd.dts".equals(strE) || "audio/vnd.dts.hd".equals(strE)) {
            return new X(strE, null, -1L, -1L);
        }
        oVar.H(4);
        long jW = oVar.w();
        long jW2 = oVar.w();
        oVar.H(1);
        int iB = b(oVar);
        long j2 = jW2;
        byte[] bArr = new byte[iB];
        oVar.f(bArr, 0, iB);
        if (j2 <= 0) {
            j2 = -1;
        }
        return new X(strE, bArr, j2, jW > 0 ? jW : -1L);
    }

    public static int b(o oVar) {
        int iU = oVar.u();
        int i2 = iU & 127;
        while ((iU & 128) == 128) {
            iU = oVar.u();
            i2 = (i2 << 7) | (iU & 127);
        }
        return i2;
    }

    public static int c(int i2) {
        return (i2 >> 24) & 255;
    }

    public static p046s.f d(o oVar) {
        long jO;
        long jO2;
        oVar.G(8);
        if (c(oVar.h()) == 0) {
            jO = oVar.w();
            jO2 = oVar.w();
        } else {
            jO = oVar.o();
            jO2 = oVar.o();
        }
        return new p046s.f(jO, jO2, oVar.w());
    }

    public static Pair e(o oVar, int i2, int i3) throws D {
        s sVar;
        Pair pairCreate;
        int i4;
        int i5;
        int i6 = oVar.f4529b;
        while (i6 - i2 < i3) {
            oVar.G(i6);
            int iH = oVar.h();
            AbstractC0099b.e("childAtomSize must be positive", iH > 0);
            if (oVar.h() == 1936289382) {
                int i7 = i6 + 8;
                int i8 = 0;
                int i9 = -1;
                Integer numValueOf = null;
                String strS = null;
                while (i7 - i6 < iH) {
                    oVar.G(i7);
                    int iH2 = oVar.h();
                    int iH3 = oVar.h();
                    if (iH3 == 1718775137) {
                        numValueOf = Integer.valueOf(oVar.h());
                    } else if (iH3 == 1935894637) {
                        oVar.H(4);
                        strS = oVar.s(4, StandardCharsets.UTF_8);
                    } else if (iH3 == 1935894633) {
                        i9 = i7;
                        i8 = iH2;
                    }
                    i7 += iH2;
                }
                byte[] bArr = null;
                if ("cenc".equals(strS) || "cbc1".equals(strS) || "cens".equals(strS) || "cbcs".equals(strS)) {
                    AbstractC0099b.e("frma atom is mandatory", numValueOf != null);
                    AbstractC0099b.e("schi atom is mandatory", i9 != -1);
                    int i10 = i9 + 8;
                    while (true) {
                        if (i10 - i9 >= i8) {
                            sVar = null;
                            break;
                        }
                        oVar.G(i10);
                        int iH4 = oVar.h();
                        if (oVar.h() == 1952804451) {
                            int iC = c(oVar.h());
                            oVar.H(1);
                            if (iC == 0) {
                                oVar.H(1);
                                i5 = 0;
                                i4 = 0;
                            } else {
                                int iU = oVar.u();
                                i4 = iU & 15;
                                i5 = (iU & 240) >> 4;
                            }
                            boolean z2 = oVar.u() == 1;
                            int iU2 = oVar.u();
                            byte[] bArr2 = new byte[16];
                            oVar.f(bArr2, 0, 16);
                            if (z2 && iU2 == 0) {
                                int iU3 = oVar.u();
                                byte[] bArr3 = new byte[iU3];
                                oVar.f(bArr3, 0, iU3);
                                bArr = bArr3;
                            }
                            sVar = new s(z2, strS, iU2, bArr2, i5, i4, bArr);
                            break;
                        }
                        i10 += iH4;
                    }
                    AbstractC0099b.e("tenc atom is mandatory", sVar != null);
                    int i11 = w.f4543a;
                    pairCreate = Pair.create(numValueOf, sVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i6 += iH;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:169:0x0284  */
    /* JADX WARN: Code duplicated, block: B:222:0x0371  */
    /* JADX WARN: Code duplicated, block: B:326:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:395:0x0762  */
    /* JADX WARN: Code duplicated, block: B:407:0x0789  */
    /* JADX WARN: Code duplicated, block: B:414:0x0797  */
    /* JADX WARN: Code duplicated, block: B:491:0x089f  */
    /* JADX WARN: Code duplicated, block: B:550:0x0971  */
    /* JADX WARN: Code duplicated, block: B:667:0x099b A[SYNTHETIC] */
    public static d f(o oVar, int i2, int i3, String str, C0133k c0133k, boolean z2) throws D {
        int i4;
        int i5;
        int iA;
        int iH;
        int iRound;
        int i6;
        C0133k c0133k2;
        String str2;
        String str3;
        int i7;
        int i8;
        String str4;
        List listN;
        List listN2;
        String str5;
        Z zN;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z3;
        boolean z4;
        int i16;
        int i17;
        boolean zH;
        int i18;
        int i19;
        boolean z5;
        String str6;
        int i20;
        long j2;
        Z zN2;
        o oVar2 = oVar;
        int[] iArr = AbstractC0099b.f2302f;
        int[] iArr2 = AbstractC0099b.f2300d;
        oVar2.G(12);
        int iH2 = oVar2.h();
        d dVar = new d();
        dVar.f3790c = new s[iH2];
        boolean z6 = false;
        dVar.f3789b = 0;
        int i21 = 0;
        while (i21 < iH2) {
            int i22 = oVar2.f4529b;
            int iH3 = oVar2.h();
            String str7 = "childAtomSize must be positive";
            AbstractC0099b.e("childAtomSize must be positive", iH3 > 0 ? true : z6);
            int iH4 = oVar2.h();
            if (iH4 == 1635148593 || iH4 == 1635148595 || iH4 == 1701733238 || iH4 == 1831958048 || iH4 == 1836070006 || iH4 == 1752589105 || iH4 == 1751479857 || iH4 == 1932670515 || iH4 == 1211250227 || iH4 == 1748121139 || iH4 == 1987063864 || iH4 == 1987063865 || iH4 == 1635135537 || iH4 == 1685479798 || iH4 == 1685479729 || iH4 == 1685481573) {
                oVar2 = oVar;
                c0133k = c0133k;
            } else {
                if (iH4 != 1685481521) {
                    if (iH4 == 1836069985 || iH4 == 1701733217 || iH4 == 1633889587 || iH4 == 1700998451 || iH4 == 1633889588 || iH4 == 1835823201 || iH4 == 1685353315 || iH4 == 1685353317 || iH4 == 1685353320 || iH4 == 1685353324 || iH4 == 1685353336 || iH4 == 1935764850 || iH4 == 1935767394 || iH4 == 1819304813 || iH4 == 1936684916 || iH4 == 1953984371 || iH4 == 778924082 || iH4 == 778924083 || iH4 == 1835557169 || iH4 == 1835560241 || iH4 == 1634492771 || iH4 == 1634492791 || iH4 == 1970037111 || iH4 == 1332770163 || iH4 == 1716281667 || iH4 == 1767992678) {
                        oVar2.G(i22 + 16);
                        if (z2) {
                            int iA2 = oVar2.A();
                            oVar2.H(6);
                            i5 = iA2;
                        } else {
                            oVar2.H(8);
                            i5 = 0;
                        }
                        if (i5 == 0 || i5 == 1) {
                            iA = oVar2.A();
                            oVar2.H(6);
                            int iV = oVar2.v();
                            oVar2.G(oVar2.f4529b - 4);
                            iH = oVar2.h();
                            if (i5 == 1) {
                                oVar2.H(16);
                            }
                            iRound = iV;
                            i6 = -1;
                        } else {
                            if (i5 == 2) {
                                oVar2.H(16);
                                iRound = (int) Math.round(Double.longBitsToDouble(oVar2.o()));
                                iA = oVar2.y();
                                oVar2.H(4);
                                int iY = oVar2.y();
                                int iY2 = oVar2.y();
                                boolean z7 = (iY2 & 1) != 0;
                                boolean z8 = (iY2 & 2) != 0;
                                if (z7) {
                                    if (iY == 32) {
                                        i6 = 4;
                                    } else {
                                        i6 = -1;
                                    }
                                    i20 = 8;
                                } else {
                                    i20 = 8;
                                    if (iY == 8) {
                                        i6 = 3;
                                    } else {
                                        if (iY == 16) {
                                            i6 = z8 ? 268435456 : 2;
                                        } else if (iY == 24) {
                                            i6 = z8 ? 1342177280 : 21;
                                        } else if (iY == 32) {
                                            i6 = z8 ? 1610612736 : 22;
                                        } else {
                                            i6 = -1;
                                        }
                                        i20 = 8;
                                    }
                                }
                                oVar2.H(i20);
                                iH = 0;
                            } else {
                                i22 = i22;
                                i4 = iH3;
                                i21 = i21;
                                iArr = iArr;
                                iArr2 = iArr2;
                                iH2 = iH2;
                                z6 = false;
                            }
                            oVar2 = oVar;
                        }
                        if (iH4 == 1767992678) {
                            iRound = -1;
                            iA = -1;
                        }
                        int i23 = oVar2.f4529b;
                        int i24 = iRound;
                        if (iH4 == 1701733217) {
                            Pair pairE = e(oVar2, i22, iH3);
                            if (pairE != null) {
                                iH4 = ((Integer) pairE.first).intValue();
                                C0133k c0133kD = c0133k == 0 ? null : c0133k.d(((s) pairE.second).f3915b);
                                ((s[]) dVar.f3790c)[i21] = (s) pairE.second;
                                c0133k2 = c0133kD;
                            } else {
                                i22 = i22;
                                c0133k2 = c0133k;
                            }
                            oVar2.G(i23);
                        } else {
                            i22 = i22;
                            c0133k2 = c0133k;
                        }
                        String str8 = "audio/mhm1";
                        if (iH4 == 1633889587) {
                            str2 = "audio/ac3";
                        } else if (iH4 == 1700998451) {
                            str2 = "audio/eac3";
                        } else if (iH4 == 1633889588) {
                            str2 = "audio/ac4";
                        } else if (iH4 == 1685353315) {
                            str2 = "audio/vnd.dts";
                        } else if (iH4 == 1685353320 || iH4 == 1685353324) {
                            str2 = "audio/vnd.dts.hd";
                        } else if (iH4 == 1685353317) {
                            str2 = "audio/vnd.dts.hd;profile=lbr";
                        } else if (iH4 == 1685353336) {
                            str2 = "audio/vnd.dts.uhd;profile=p2";
                        } else if (iH4 == 1935764850) {
                            str2 = "audio/3gpp";
                        } else if (iH4 == 1935767394) {
                            str2 = "audio/amr-wb";
                        } else if (iH4 == 1936684916) {
                            str2 = "audio/raw";
                            i6 = 2;
                        } else if (iH4 == 1953984371) {
                            str2 = "audio/raw";
                            i6 = 268435456;
                        } else if (iH4 == 1819304813) {
                            if (i6 == -1) {
                                str2 = "audio/raw";
                                i6 = 2;
                            } else {
                                str2 = "audio/raw";
                            }
                        } else if (iH4 == 778924082 || iH4 == 778924083) {
                            str2 = "audio/mpeg";
                        } else if (iH4 == 1835557169) {
                            str2 = "audio/mha1";
                        } else if (iH4 == 1835560241) {
                            str2 = "audio/mhm1";
                        } else if (iH4 == 1634492771) {
                            str2 = "audio/alac";
                        } else if (iH4 == 1634492791) {
                            str2 = "audio/g711-alaw";
                        } else if (iH4 == 1970037111) {
                            str2 = "audio/g711-mlaw";
                        } else if (iH4 == 1332770163) {
                            str2 = "audio/opus";
                        } else if (iH4 == 1716281667) {
                            str2 = "audio/flac";
                        } else if (iH4 == 1835823201) {
                            str2 = "audio/true-hd";
                        } else {
                            str2 = iH4 == 1767992678 ? "audio/iamf" : null;
                        }
                        String str9 = str2;
                        iArr = iArr;
                        iArr2 = iArr2;
                        iH2 = iH2;
                        int iIntValue = i24;
                        String str10 = null;
                        List listN3 = null;
                        X x2 = null;
                        while (i23 - i22 < iH3) {
                            oVar2.G(i23);
                            int iH5 = oVar2.h();
                            int i25 = iH3;
                            AbstractC0099b.e(str7, iH5 > 0);
                            int iH6 = oVar2.h();
                            int i26 = i6;
                            if (iH6 == 1835557187) {
                                oVar2.G(i23 + 8);
                                oVar2.H(1);
                                int iU = oVar2.u();
                                oVar2.H(1);
                                str10 = Objects.equals(str9, str8) ? String.format("mhm1.%02X", Integer.valueOf(iU)) : String.format("mha1.%02X", Integer.valueOf(iU));
                                int iA3 = oVar2.A();
                                byte[] bArr = new byte[iA3];
                                str3 = str8;
                                oVar2.f(bArr, 0, iA3);
                                listN3 = listN3 == null ? I.n(bArr) : I.o(bArr, (byte[]) listN3.get(0));
                            } else {
                                str3 = str8;
                                if (iH6 == 1835557200) {
                                    oVar2.G(i23 + 8);
                                    int iU2 = oVar2.u();
                                    if (iU2 > 0) {
                                        byte[] bArr2 = new byte[iU2];
                                        oVar2.f(bArr2, 0, iU2);
                                        listN3 = listN3 == null ? I.n(bArr2) : I.o((byte[]) listN3.get(0), bArr2);
                                    }
                                } else {
                                    if (iH6 == 1702061171) {
                                        i7 = 1702061171;
                                    } else if (z2 && iH6 == 2002876005) {
                                        i7 = 1702061171;
                                    } else {
                                        if (iH6 == 1684103987) {
                                            oVar2.G(i23 + 8);
                                            String string = Integer.toString(i2);
                                            K k2 = new K();
                                            k2.o(oVar2);
                                            int i27 = iArr2[k2.i(2)];
                                            str5 = str9;
                                            k2.t(8);
                                            int i28 = iArr[k2.i(3)];
                                            int i29 = k2.i(1) != 0 ? i28 + 1 : i28;
                                            listN2 = listN3;
                                            int i30 = AbstractC0099b.f2303g[k2.i(5)] * 1000;
                                            k2.c();
                                            oVar2.G(k2.f());
                                            C0135m c0135m = new C0135m();
                                            c0135m.f4089a = string;
                                            c0135m.m = C.m("audio/ac3");
                                            c0135m.f4079B = i29;
                                            c0135m.f4080C = i27;
                                            c0135m.f4104q = c0133k2;
                                            c0135m.f4092d = str;
                                            c0135m.f4096h = i30;
                                            c0135m.f4097i = i30;
                                            dVar.f3791d = new C0136n(c0135m);
                                        } else {
                                            str5 = str9;
                                            listN2 = listN3;
                                            if (iH6 == 1684366131) {
                                                oVar2.G(i23 + 8);
                                                String string2 = Integer.toString(i2);
                                                K k3 = new K();
                                                k3.o(oVar2);
                                                int i31 = k3.i(13) * 1000;
                                                k3.t(3);
                                                int i32 = iArr2[k3.i(2)];
                                                k3.t(10);
                                                int i33 = iArr[k3.i(3)];
                                                if (k3.i(1) != 0) {
                                                    i33++;
                                                }
                                                k3.t(3);
                                                int i34 = k3.i(4);
                                                k3.t(1);
                                                if (i34 > 0) {
                                                    k3.t(6);
                                                    if (k3.i(1) != 0) {
                                                        i33 += 2;
                                                    }
                                                    k3.t(1);
                                                }
                                                int i35 = i33;
                                                if (k3.b() > 7) {
                                                    k3.t(7);
                                                    if (k3.i(1) != 0) {
                                                        str6 = "audio/eac3-joc";
                                                    } else {
                                                        str6 = "audio/eac3";
                                                    }
                                                } else {
                                                    str6 = "audio/eac3";
                                                }
                                                k3.c();
                                                oVar2.G(k3.f());
                                                C0135m c0135m2 = new C0135m();
                                                c0135m2.f4089a = string2;
                                                c0135m2.m = C.m(str6);
                                                c0135m2.f4079B = i35;
                                                c0135m2.f4080C = i32;
                                                c0135m2.f4104q = c0133k2;
                                                c0135m2.f4092d = str;
                                                c0135m2.f4097i = i31;
                                                dVar.f3791d = new C0136n(c0135m2);
                                            } else {
                                                str7 = str7;
                                                str10 = str10;
                                                if (iH6 == 1684103988) {
                                                    oVar2.G(i23 + 8);
                                                    String string3 = Integer.toString(i2);
                                                    K k4 = new K();
                                                    k4.o(oVar2);
                                                    int iB = k4.b();
                                                    int i36 = k4.i(3);
                                                    if (i36 > 1) {
                                                        throw D.c("Unsupported AC-4 DSI version: " + i36);
                                                    }
                                                    int i37 = k4.i(7);
                                                    int i38 = k4.h() ? 48000 : 44100;
                                                    k4.t(4);
                                                    int i39 = k4.i(9);
                                                    if (i37 > 1) {
                                                        if (i36 == 0) {
                                                            throw D.c("Invalid AC-4 DSI version: " + i36);
                                                        }
                                                        if (k4.h()) {
                                                            k4.t(16);
                                                            if (k4.h()) {
                                                                k4.t(128);
                                                            }
                                                        }
                                                    }
                                                    if (i36 == 1) {
                                                        if (k4.b() < 66) {
                                                            throw D.c("Invalid AC-4 DSI bitrate.");
                                                        }
                                                        k4.t(66);
                                                        k4.c();
                                                    }
                                                    C0101d c0101d = new C0101d();
                                                    c0101d.f2330d = true;
                                                    c0101d.f2327a = -1;
                                                    c0101d.f2328b = -1;
                                                    c0101d.f2331e = true;
                                                    c0101d.f2329c = 2;
                                                    c0101d.f2332f = 0;
                                                    int i40 = 0;
                                                    while (true) {
                                                        if (i40 < i39) {
                                                            if (i36 == 0) {
                                                                boolean zH2 = k4.h();
                                                                int i41 = k4.i(5);
                                                                i23 = i23;
                                                                i14 = k4.i(5);
                                                                i15 = 0;
                                                                z3 = false;
                                                                z4 = zH2;
                                                                i16 = i41;
                                                                i17 = 0;
                                                            } else {
                                                                int i42 = i39;
                                                                int i43 = k4.i(8);
                                                                i23 = i23;
                                                                int i44 = k4.i(8);
                                                                int i45 = i44 == 255 ? k4.i(16) + i44 : i44;
                                                                if (i43 > 2) {
                                                                    k4.t(i45 * 8);
                                                                    i40++;
                                                                    i39 = i42;
                                                                    i23 = i23;
                                                                } else {
                                                                    int iB2 = (iB - k4.b()) / 8;
                                                                    i16 = k4.i(5);
                                                                    i17 = iB2;
                                                                    i15 = i45;
                                                                    z3 = i16 == 31;
                                                                    i14 = i43;
                                                                    z4 = false;
                                                                }
                                                            }
                                                            i9 = iIntValue;
                                                            if (z4 || z3 || i16 != 6) {
                                                                c0101d.f2332f = k4.i(3);
                                                                if (k4.h()) {
                                                                    k4.t(5);
                                                                }
                                                                k4.t(2);
                                                                if (i36 == 1 && (i14 == 1 || i14 == 2)) {
                                                                    k4.t(2);
                                                                }
                                                                k4.t(5);
                                                                k4.t(10);
                                                                if (i36 == 1) {
                                                                    if (i14 > 0) {
                                                                        c0101d.f2330d = k4.h();
                                                                    }
                                                                    if (c0101d.f2330d) {
                                                                        if (i14 != 1) {
                                                                            i18 = 2;
                                                                            if (i14 == 2) {
                                                                                i19 = k4.i(5);
                                                                                if (i19 >= 0 && i19 <= 15) {
                                                                                    c0101d.f2327a = i19;
                                                                                }
                                                                                if (i19 >= 11 || i19 > 14) {
                                                                                    i18 = 2;
                                                                                } else {
                                                                                    c0101d.f2331e = k4.h();
                                                                                    i18 = 2;
                                                                                    c0101d.f2329c = k4.i(2);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            i19 = k4.i(5);
                                                                            if (i19 >= 0) {
                                                                                c0101d.f2327a = i19;
                                                                            }
                                                                            if (i19 >= 11) {
                                                                                i18 = 2;
                                                                            } else {
                                                                                i18 = 2;
                                                                            }
                                                                        }
                                                                        k4.t(24);
                                                                    } else {
                                                                        i18 = 2;
                                                                    }
                                                                    if (i14 == 1 || i14 == i18) {
                                                                        if (k4.h() && k4.h()) {
                                                                            k4.t(i18);
                                                                        }
                                                                        if (k4.h()) {
                                                                            k4.s();
                                                                            int i46 = 8;
                                                                            int i47 = k4.i(8);
                                                                            int i48 = 0;
                                                                            while (i48 < i47) {
                                                                                k4.t(i46);
                                                                                i48++;
                                                                                i46 = 8;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                if (!z4 && !z3) {
                                                                    k4.s();
                                                                    if (i16 == 0 || i16 == 1 || i16 == 2) {
                                                                        if (i14 == 0) {
                                                                            for (int i49 = 0; i49 < 2; i49++) {
                                                                                AbstractC0099b.q(k4, c0101d);
                                                                            }
                                                                        } else {
                                                                            for (int i50 = 0; i50 < 2; i50++) {
                                                                                AbstractC0099b.r(k4, c0101d);
                                                                            }
                                                                        }
                                                                    } else if (i16 == 3 || i16 == 4) {
                                                                        if (i14 == 0) {
                                                                            for (int i51 = 0; i51 < 3; i51++) {
                                                                                AbstractC0099b.q(k4, c0101d);
                                                                            }
                                                                        } else {
                                                                            for (int i52 = 0; i52 < 3; i52++) {
                                                                                AbstractC0099b.r(k4, c0101d);
                                                                            }
                                                                        }
                                                                    } else if (i16 != 5) {
                                                                        int i53 = k4.i(7);
                                                                        for (int i54 = 0; i54 < i53; i54++) {
                                                                            k4.t(8);
                                                                        }
                                                                    } else if (i14 == 0) {
                                                                        AbstractC0099b.q(k4, c0101d);
                                                                    } else {
                                                                        int i55 = k4.i(3);
                                                                        for (int i56 = 0; i56 < i55 + 2; i56++) {
                                                                            AbstractC0099b.r(k4, c0101d);
                                                                        }
                                                                    }
                                                                } else if (i14 == 0) {
                                                                    AbstractC0099b.q(k4, c0101d);
                                                                } else {
                                                                    AbstractC0099b.r(k4, c0101d);
                                                                }
                                                                k4.s();
                                                                zH = k4.h();
                                                            } else {
                                                                i14 = i14;
                                                                zH = true;
                                                            }
                                                            if (zH) {
                                                                int i57 = k4.i(7);
                                                                for (int i58 = 0; i58 < i57; i58++) {
                                                                    k4.t(15);
                                                                }
                                                            }
                                                            if (i14 <= 0) {
                                                                i10 = 8;
                                                            } else {
                                                                if (k4.h()) {
                                                                    if (k4.b() < 66) {
                                                                        z5 = false;
                                                                    } else {
                                                                        k4.t(66);
                                                                        z5 = true;
                                                                    }
                                                                    if (!z5) {
                                                                        throw D.c("Can't parse bitrate DSI.");
                                                                    }
                                                                }
                                                                if (k4.h()) {
                                                                    k4.c();
                                                                    k4.u(k4.i(16));
                                                                    int i59 = k4.i(5);
                                                                    for (int i60 = 0; i60 < i59; i60++) {
                                                                        k4.t(3);
                                                                        k4.t(8);
                                                                    }
                                                                    i10 = 8;
                                                                } else {
                                                                    i10 = 8;
                                                                }
                                                            }
                                                            k4.c();
                                                            if (i36 == 1) {
                                                                int iB3 = ((iB - k4.b()) / i10) - i17;
                                                                if (i15 < iB3) {
                                                                    throw D.c("pres_bytes is smaller than presentation bytes read.");
                                                                }
                                                                k4.u(i15 - iB3);
                                                            }
                                                            if (c0101d.f2330d && c0101d.f2327a == -1) {
                                                                throw D.c("Can't determine channel mode of presentation " + i40);
                                                            }
                                                        } else {
                                                            i9 = iIntValue;
                                                            i23 = i23;
                                                            iA = iA;
                                                            i10 = 8;
                                                        }
                                                        if (c0101d.f2330d) {
                                                            int i61 = c0101d.f2327a;
                                                            boolean z9 = c0101d.f2331e;
                                                            int i62 = c0101d.f2329c;
                                                            switch (i61) {
                                                                case 0:
                                                                    i13 = 11;
                                                                    i12 = 1;
                                                                    break;
                                                                case 1:
                                                                    i13 = 11;
                                                                    i12 = 2;
                                                                    break;
                                                                case 2:
                                                                    i13 = 11;
                                                                    i12 = 3;
                                                                    break;
                                                                case 3:
                                                                    i13 = 11;
                                                                    i12 = 5;
                                                                    break;
                                                                case 4:
                                                                    i13 = 11;
                                                                    i12 = 6;
                                                                    break;
                                                                case 5:
                                                                case 7:
                                                                case 9:
                                                                    i13 = 11;
                                                                    i12 = 7;
                                                                    break;
                                                                case 6:
                                                                case 8:
                                                                case 10:
                                                                    i12 = i10;
                                                                    i13 = 11;
                                                                    break;
                                                                case 11:
                                                                    i13 = 11;
                                                                    i12 = 11;
                                                                    break;
                                                                case 12:
                                                                    i13 = 11;
                                                                    i12 = 12;
                                                                    break;
                                                                case 13:
                                                                    i13 = 11;
                                                                    i12 = 13;
                                                                    break;
                                                                case 14:
                                                                    i13 = 11;
                                                                    i12 = 14;
                                                                    break;
                                                                case 15:
                                                                    i13 = 11;
                                                                    i12 = 24;
                                                                    break;
                                                                default:
                                                                    i13 = 11;
                                                                    i12 = -1;
                                                                    break;
                                                            }
                                                            if (i61 == i13 || i61 == 12 || i61 == 13 || i61 == 14) {
                                                                if (!z9) {
                                                                    i12 -= 2;
                                                                }
                                                                if (i62 == 0) {
                                                                    i12 -= 4;
                                                                } else if (i62 == 1) {
                                                                    i12 -= 2;
                                                                }
                                                            }
                                                        } else {
                                                            i11 = c0101d.f2328b + 1;
                                                            if (c0101d.f2332f == 4) {
                                                                i12 = i11 == 17 ? 21 : i11;
                                                            }
                                                            if (i11 > 0) {
                                                                throw D.c("Can't determine channel count of presentation.");
                                                            }
                                                            C0135m c0135m3 = new C0135m();
                                                            c0135m3.f4089a = string3;
                                                            c0135m3.m = C.m("audio/ac4");
                                                            c0135m3.f4079B = i11;
                                                            c0135m3.f4080C = i38;
                                                            c0135m3.f4104q = c0133k2;
                                                            c0135m3.f4092d = str;
                                                            dVar.f3791d = new C0136n(c0135m3);
                                                            iIntValue = i9;
                                                            iA = iA;
                                                            str10 = str10;
                                                            str7 = str7;
                                                            iH5 = iH5;
                                                            i23 = i23;
                                                        }
                                                        i11 = i12;
                                                        if (i11 > 0) {
                                                            throw D.c("Can't determine channel count of presentation.");
                                                        }
                                                        C0135m c0135m4 = new C0135m();
                                                        c0135m4.f4089a = string3;
                                                        c0135m4.m = C.m("audio/ac4");
                                                        c0135m4.f4079B = i11;
                                                        c0135m4.f4080C = i38;
                                                        c0135m4.f4104q = c0133k2;
                                                        c0135m4.f4092d = str;
                                                        dVar.f3791d = new C0136n(c0135m4);
                                                        iIntValue = i9;
                                                        iA = iA;
                                                        str10 = str10;
                                                        str7 = str7;
                                                        iH5 = iH5;
                                                        i23 = i23;
                                                    }
                                                } else {
                                                    int i63 = iIntValue;
                                                    i23 = i23;
                                                    int i64 = iA;
                                                    iH5 = iH5;
                                                    if (iH6 != 1684892784) {
                                                        if (iH6 == 1684305011 || iH6 == 1969517683) {
                                                            C0135m c0135m5 = new C0135m();
                                                            c0135m5.f4089a = Integer.toString(i2);
                                                            c0135m5.m = C.m(str5);
                                                            iA = i64;
                                                            c0135m5.f4079B = iA;
                                                            iIntValue = i63;
                                                            c0135m5.f4080C = iIntValue;
                                                            c0135m5.f4104q = c0133k2;
                                                            c0135m5.f4092d = str;
                                                            dVar.f3791d = new C0136n(c0135m5);
                                                        } else if (iH6 == 1682927731) {
                                                            int i65 = iH5 - 8;
                                                            byte[] bArr3 = f3795a;
                                                            byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + i65);
                                                            oVar2.G(i23 + 8);
                                                            oVar2.f(bArrCopyOf, bArr3.length, i65);
                                                            listN2 = AbstractC0099b.c(bArrCopyOf);
                                                            iIntValue = i63;
                                                            iA = i64;
                                                        } else {
                                                            if (iH6 == 1684425825) {
                                                                byte[] bArr4 = new byte[iH5 - 8];
                                                                bArr4[0] = 102;
                                                                bArr4[1] = 76;
                                                                bArr4[2] = 97;
                                                                bArr4[3] = 67;
                                                                oVar2.G(i23 + 12);
                                                                oVar2.f(bArr4, 4, iH5 - 12);
                                                                zN = I.n(bArr4);
                                                            } else if (iH6 == 1634492771) {
                                                                int i66 = iH5 - 12;
                                                                byte[] bArr5 = new byte[i66];
                                                                oVar2.G(i23 + 12);
                                                                oVar2.f(bArr5, 0, i66);
                                                                byte[] bArr6 = a.f4489a;
                                                                o oVar3 = new o(bArr5);
                                                                oVar3.G(9);
                                                                int iU3 = oVar3.u();
                                                                oVar3.G(20);
                                                                Pair pairCreate = Pair.create(Integer.valueOf(oVar3.y()), Integer.valueOf(iU3));
                                                                iIntValue = ((Integer) pairCreate.first).intValue();
                                                                iA = ((Integer) pairCreate.second).intValue();
                                                                listN2 = I.n(bArr5);
                                                            } else if (iH6 == 1767990114) {
                                                                oVar2.G(i23 + 9);
                                                                long j3 = 0;
                                                                for (int i67 = 0; i67 < 9; i67++) {
                                                                    if (oVar2.f4529b == oVar2.f4530c) {
                                                                        throw new IllegalStateException("Attempting to read a byte over the limit.");
                                                                    }
                                                                    long jU = oVar2.u();
                                                                    j3 |= (jU & 127) << (i67 * 7);
                                                                    if ((jU & 128) == 0) {
                                                                        int iK = p000a.a.k(j3);
                                                                        byte[] bArr7 = new byte[iK];
                                                                        oVar2.f(bArr7, 0, iK);
                                                                        zN = I.n(bArr7);
                                                                    }
                                                                }
                                                                int iK2 = p000a.a.k(j3);
                                                                byte[] bArr8 = new byte[iK2];
                                                                oVar2.f(bArr8, 0, iK2);
                                                                zN = I.n(bArr8);
                                                            } else {
                                                                iIntValue = i63;
                                                                iA = i64;
                                                            }
                                                            listN2 = zN;
                                                            str10 = str10;
                                                            str7 = str7;
                                                            iH5 = iH5;
                                                            i23 = i23;
                                                            iIntValue = i63;
                                                            iA = i64;
                                                        }
                                                        str10 = str10;
                                                        str7 = str7;
                                                        iH5 = iH5;
                                                        i23 = i23;
                                                    } else {
                                                        if (iH <= 0) {
                                                            throw D.a(null, "Invalid sample rate for Dolby TrueHD MLP stream: " + iH);
                                                        }
                                                        iIntValue = iH;
                                                        iA = 2;
                                                    }
                                                }
                                            }
                                        }
                                        str10 = str10;
                                        str7 = str7;
                                        iH5 = iH5;
                                        i23 = i23;
                                    }
                                    if (iH6 == i7) {
                                        str7 = str7;
                                        iH5 = iH5;
                                        i8 = i23;
                                        i23 = i8;
                                    } else {
                                        i8 = oVar2.f4529b;
                                        i23 = i23;
                                        AbstractC0099b.e(null, i8 >= i23);
                                        while (true) {
                                            iH5 = iH5;
                                            if (i8 - i23 < iH5) {
                                                oVar2.G(i8);
                                                int iH7 = oVar2.h();
                                                str7 = str7;
                                                AbstractC0099b.e(str7, iH7 > 0);
                                                if (oVar2.h() != 1702061171) {
                                                    i8 += iH7;
                                                    str7 = str7;
                                                    iH5 = iH5;
                                                }
                                            } else {
                                                str7 = str7;
                                                i8 = -1;
                                            }
                                        }
                                    }
                                    if (i8 != -1) {
                                        X xA = a(i8, oVar2);
                                        str4 = (String) xA.f1300l;
                                        byte[] bArr9 = (byte[]) xA.m;
                                        if (bArr9 == null) {
                                            x2 = xA;
                                        } else if ("audio/vorbis".equals(str4)) {
                                            o oVar4 = new o(bArr9);
                                            oVar4.H(1);
                                            int i68 = 0;
                                            while (oVar4.a() > 0 && oVar4.e() == 255) {
                                                i68 += 255;
                                                oVar4.H(1);
                                            }
                                            int iU4 = oVar4.u() + i68;
                                            int i69 = 0;
                                            while (true) {
                                                if (oVar4.a() > 0) {
                                                    x2 = xA;
                                                    if (oVar4.e() == 255) {
                                                        i69 += 255;
                                                        oVar4.H(1);
                                                        xA = x2;
                                                    }
                                                } else {
                                                    x2 = xA;
                                                }
                                            }
                                            int iU5 = oVar4.u() + i69;
                                            byte[] bArr10 = new byte[iU4];
                                            int i70 = oVar4.f4529b;
                                            System.arraycopy(bArr9, i70, bArr10, 0, iU4);
                                            int i71 = i70 + iU4 + iU5;
                                            int length = bArr9.length - i71;
                                            byte[] bArr11 = new byte[length];
                                            System.arraycopy(bArr9, i71, bArr11, 0, length);
                                            listN = I.o(bArr10, bArr11);
                                            str10 = str10;
                                        } else {
                                            x2 = xA;
                                            if ("audio/mp4a-latm".equals(str4)) {
                                                C0098a c0098aP = AbstractC0099b.p(new K(bArr9, bArr9.length), false);
                                                iIntValue = c0098aP.f2295b;
                                                iA = c0098aP.f2296c;
                                                str10 = c0098aP.f2294a;
                                            } else {
                                                str10 = str10;
                                            }
                                            listN = I.n(bArr9);
                                        }
                                        listN2 = listN;
                                        str5 = str4;
                                    } else {
                                        str4 = str9;
                                    }
                                    listN = listN3;
                                    str10 = str10;
                                    listN2 = listN;
                                    str5 = str4;
                                }
                                i23 += iH5;
                                oVar2 = oVar;
                                str7 = str7;
                                iH3 = i25;
                                i6 = i26;
                                str8 = str3;
                                str9 = str5;
                                listN3 = listN2;
                            }
                            str5 = str9;
                            listN2 = listN3;
                            iH5 = iH5;
                            str7 = str7;
                            i23 += iH5;
                            oVar2 = oVar;
                            str7 = str7;
                            iH3 = i25;
                            i6 = i26;
                            str8 = str3;
                            str9 = str5;
                            listN3 = listN2;
                        }
                        i4 = iH3;
                        String str11 = str9;
                        String str12 = str10;
                        List list = listN3;
                        int i72 = i6;
                        z6 = false;
                        if (((C0136n) dVar.f3791d) == null && str11 != null) {
                            C0135m c0135m6 = new C0135m();
                            c0135m6.f4089a = Integer.toString(i2);
                            c0135m6.m = C.m(str11);
                            c0135m6.f4098j = str12;
                            c0135m6.f4079B = iA;
                            c0135m6.f4080C = iIntValue;
                            c0135m6.f4081D = i72;
                            c0135m6.f4103p = list;
                            c0135m6.f4104q = c0133k2;
                            c0135m6.f4092d = str;
                            if (x2 != null) {
                                X x3 = x2;
                                c0135m6.f4096h = p000a.a.O(x3.f1298j);
                                c0135m6.f4097i = p000a.a.O(x3.f1299k);
                            }
                            dVar.f3791d = new C0136n(c0135m6);
                        }
                        oVar2 = oVar;
                    } else {
                        if (iH4 == 1414810956 || iH4 == 1954034535 || iH4 == 2004251764 || iH4 == 1937010800 || iH4 == 1664495672) {
                            oVar2.G(i22 + 16);
                            String str13 = "application/ttml+xml";
                            if (iH4 == 1414810956) {
                                j2 = Long.MAX_VALUE;
                                zN2 = null;
                            } else if (iH4 == 1954034535) {
                                int i73 = iH3 - 16;
                                byte[] bArr12 = new byte[i73];
                                oVar2.f(bArr12, 0, i73);
                                zN2 = I.n(bArr12);
                                str13 = "application/x-quicktime-tx3g";
                                j2 = Long.MAX_VALUE;
                            } else {
                                if (iH4 == 2004251764) {
                                    str13 = "application/x-mp4-vtt";
                                } else {
                                    if (iH4 == 1937010800) {
                                        j2 = 0;
                                    } else {
                                        if (iH4 != 1664495672) {
                                            throw new IllegalStateException();
                                        }
                                        dVar.f3789b = 1;
                                        str13 = "application/x-mp4-cea-608";
                                    }
                                    zN2 = null;
                                }
                                j2 = Long.MAX_VALUE;
                                zN2 = null;
                            }
                            C0135m c0135m7 = new C0135m();
                            c0135m7.f4089a = Integer.toString(i2);
                            c0135m7.m = C.m(str13);
                            c0135m7.f4092d = str;
                            c0135m7.f4105r = j2;
                            c0135m7.f4103p = zN2;
                            dVar.f3791d = new C0136n(c0135m7);
                        } else if (iH4 == 1835365492) {
                            oVar2.G(i22 + 16);
                            if (iH4 == 1835365492) {
                                oVar2.p();
                                String strP = oVar2.p();
                                if (strP != null) {
                                    C0135m c0135m8 = new C0135m();
                                    c0135m8.f4089a = Integer.toString(i2);
                                    c0135m8.m = C.m(strP);
                                    dVar.f3791d = new C0136n(c0135m8);
                                }
                            }
                        } else if (iH4 == 1667329389) {
                            C0135m c0135m9 = new C0135m();
                            c0135m9.f4089a = Integer.toString(i2);
                            c0135m9.m = C.m("application/x-camera-motion");
                            dVar.f3791d = new C0136n(c0135m9);
                        }
                        i22 = i22;
                        i4 = iH3;
                        i21 = i21;
                        iArr = iArr;
                        iArr2 = iArr2;
                        iH2 = iH2;
                        z6 = false;
                    }
                }
                oVar2.G(i22 + i4);
                i21++;
                z6 = z6;
                iArr = iArr;
                iArr2 = iArr2;
                iH2 = iH2;
            }
            h(oVar2, iH4, i22, iH3, i2, i3, c0133k, dVar, i21);
            i22 = i22;
            i4 = iH3;
            i21 = i21;
            oVar2.G(i22 + i4);
            i21++;
            z6 = z6;
            iArr = iArr;
            iArr2 = iArr2;
            iH2 = iH2;
        }
        return dVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c8 A[LOOP:16: B:90:0x0198->B:100:0x01c8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:104:0x0207  */
    /* JADX WARN: Code duplicated, block: B:129:0x0298  */
    /* JADX WARN: Code duplicated, block: B:133:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:134:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:153:0x038c  */
    /* JADX WARN: Code duplicated, block: B:187:0x045b  */
    /* JADX WARN: Code duplicated, block: B:208:0x0540  */
    /* JADX WARN: Code duplicated, block: B:210:0x0544  */
    /* JADX WARN: Code duplicated, block: B:212:0x054a A[LOOP:12: B:209:0x0542->B:212:0x054a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:217:0x0583 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:218:0x0585  */
    /* JADX WARN: Code duplicated, block: B:220:0x0589 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:225:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:228:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:229:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:232:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:234:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:237:0x05cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:239:0x05da  */
    /* JADX WARN: Code duplicated, block: B:244:0x05f8 A[DONT_INVERT, LOOP:14: B:244:0x05f8->B:248:0x0602, LOOP_START, PHI: r20
  0x05f8: PHI (r20v8 int) = (r20v6 int), (r20v9 int) binds: [B:243:0x05f6, B:248:0x0602] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:245:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:248:0x0602 A[LOOP:14: B:244:0x05f8->B:248:0x0602, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:249:0x0608 A[EDGE_INSN: B:249:0x0608->B:250:0x0609 BREAK  A[LOOP:14: B:244:0x05f8->B:248:0x0602]] */
    /* JADX WARN: Code duplicated, block: B:251:0x060b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:258:0x0619  */
    /* JADX WARN: Code duplicated, block: B:260:0x0655  */
    /* JADX WARN: Code duplicated, block: B:261:0x0658  */
    /* JADX WARN: Code duplicated, block: B:266:0x067d  */
    /* JADX WARN: Code duplicated, block: B:268:0x0693  */
    /* JADX WARN: Code duplicated, block: B:282:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:284:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:297:0x0745  */
    /* JADX WARN: Code duplicated, block: B:299:0x074b  */
    /* JADX WARN: Code duplicated, block: B:302:0x0755 A[LOOP:5: B:300:0x0752->B:302:0x0755, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:304:0x0787  */
    /* JADX WARN: Code duplicated, block: B:305:0x0788 A[PHI: r6
  0x0788: PHI (r6v13 int) = (r6v12 int), (r6v20 int) binds: [B:296:0x0743, B:304:0x0787] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:307:0x0790  */
    /* JADX WARN: Code duplicated, block: B:308:0x0792  */
    /* JADX WARN: Code duplicated, block: B:312:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:314:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:317:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:322:0x07e7 A[LOOP:8: B:322:0x07e7->B:326:0x07f8, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:324:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:326:0x07f8 A[LOOP:8: B:322:0x07e7->B:326:0x07f8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:329:0x0804  */
    /* JADX WARN: Code duplicated, block: B:330:0x0806  */
    /* JADX WARN: Code duplicated, block: B:332:0x080e  */
    /* JADX WARN: Code duplicated, block: B:336:0x0824  */
    /* JADX WARN: Code duplicated, block: B:337:0x0826  */
    /* JADX WARN: Code duplicated, block: B:340:0x082c  */
    /* JADX WARN: Code duplicated, block: B:341:0x082f  */
    /* JADX WARN: Code duplicated, block: B:343:0x0832  */
    /* JADX WARN: Code duplicated, block: B:344:0x0835  */
    /* JADX WARN: Code duplicated, block: B:346:0x0838  */
    /* JADX WARN: Code duplicated, block: B:348:0x083c  */
    /* JADX WARN: Code duplicated, block: B:349:0x083f  */
    /* JADX WARN: Code duplicated, block: B:353:0x084d  */
    /* JADX WARN: Code duplicated, block: B:355:0x0857  */
    /* JADX WARN: Code duplicated, block: B:358:0x0866  */
    /* JADX WARN: Code duplicated, block: B:360:0x088e  */
    /* JADX WARN: Code duplicated, block: B:363:0x0895  */
    /* JADX WARN: Code duplicated, block: B:370:0x08c6  */
    /* JADX WARN: Code duplicated, block: B:371:0x0908  */
    /* JADX WARN: Code duplicated, block: B:382:0x092f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:395:0x07dd A[ADDED_TO_REGION, EDGE_INSN: B:395:0x07dd->B:320:0x07dd BREAK  A[LOOP:7: B:315:0x07cd->B:319:0x07d7], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:397:0x07fb A[EDGE_INSN: B:397:0x07fb->B:327:0x07fb BREAK  A[LOOP:8: B:322:0x07e7->B:326:0x07f8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:398:0x07fb A[EDGE_INSN: B:398:0x07fb->B:327:0x07fb BREAK  A[LOOP:8: B:322:0x07e7->B:326:0x07f8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:402:0x089b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:404:0x05eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:405:0x0567 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:409:0x055f A[EDGE_INSN: B:409:0x055f->B:213:0x055f BREAK  A[LOOP:12: B:209:0x0542->B:212:0x054a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:412:0x0608 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:413:0x0600 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:417:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0131  */
    /* JADX WARN: Code duplicated, block: B:75:0x0134  */
    /* JADX WARN: Code duplicated, block: B:78:0x0142  */
    /* JADX WARN: Code duplicated, block: B:80:0x0149  */
    /* JADX WARN: Code duplicated, block: B:83:0x0183  */
    /* JADX WARN: Code duplicated, block: B:84:0x0186  */
    /* JADX WARN: Code duplicated, block: B:87:0x0193  */
    /* JADX WARN: Code duplicated, block: B:88:0x0195  */
    /* JADX WARN: Code duplicated, block: B:91:0x019a  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ba A[EDGE_INSN: B:99:0x01ba->B:102:0x01d5 BREAK  A[LOOP:16: B:90:0x0198->B:100:0x01c8]] */
    public static ArrayList g(b bVar, T.w wVar, long j2, C0133k c0133k, boolean z2, boolean z3, d dVar) {
        int i2;
        long jW;
        int i3;
        int i4;
        long j3;
        long j4;
        long j5;
        long jR;
        o oVar;
        int iC;
        int i5;
        long jW2;
        int i6;
        int i7;
        int i8;
        ArrayList arrayList;
        long jR2;
        String str;
        c cVarI;
        d dVarF;
        long[] jArr;
        long[] jArr2;
        C0136n c0136n;
        r rVar;
        b bVarH;
        Pair pairCreate;
        long jZ;
        b fVar;
        boolean z4;
        int iY;
        int i9;
        int iY2;
        int iA;
        o oVar2;
        o oVar3;
        int i10;
        ArrayList arrayList2;
        long[] jArrCopyOf;
        int[] iArrCopyOf;
        long[] jArrCopyOf2;
        int[] iArr;
        int i11;
        int iY3;
        long j6;
        long j7;
        int i12;
        int iH;
        int i13;
        int i14;
        int i15;
        int iH2;
        int iY4;
        int i16;
        r rVar2;
        int i17;
        int[] iArrCopyOf2;
        long[] jArr3;
        int i18;
        boolean z5;
        String str2;
        long[] jArr4;
        int[] iArr2;
        int i19;
        long j8;
        boolean zA;
        int i20;
        int iC2;
        int i21;
        int iY5;
        RoundingMode roundingMode;
        long jR3;
        long[] jArr5;
        int[] iArr3;
        int i22;
        long[] jArr6;
        int[] iArr4;
        boolean z6;
        int[] iArr5;
        int[] iArr6;
        int i23;
        boolean z7;
        int i24;
        int i25;
        int[] iArr7;
        int[] iArr8;
        boolean z8;
        boolean z9;
        long[] jArr7;
        int[] iArr9;
        int[] iArr10;
        long[] jArr8;
        int i26;
        int i27;
        boolean z10;
        int i28;
        long j9;
        r rVar3;
        u uVar;
        long j10;
        int i29;
        int i30;
        long jR4;
        int[] iArr11;
        int[] iArr12;
        long j11;
        int[] iArr13;
        int i31;
        int i32;
        long j12;
        int i33;
        boolean z11;
        int i34;
        int i35;
        long j13;
        int i36;
        long j14;
        long jR5;
        long j15;
        boolean z12;
        long jR6;
        long jR7;
        u uVar2;
        b bVar2 = bVar;
        ArrayList arrayList3 = bVar2.f4654n;
        ArrayList arrayList4 = new ArrayList();
        int i37 = 0;
        while (i37 < arrayList3.size()) {
            b bVar3 = (b) arrayList3.get(i37);
            if (bVar3.f4657k != 1953653099) {
                arrayList = arrayList3;
                i37 = i37;
            } else {
                c cVarI2 = bVar2.i(1836476516);
                cVarI2.getClass();
                b bVarH2 = bVar3.h(1835297121);
                bVarH2.getClass();
                c cVarI3 = bVarH2.i(1751411826);
                cVarI3.getClass();
                o oVar4 = cVarI3.f4655l;
                oVar4.G(16);
                int iH3 = oVar4.h();
                if (iH3 == 1936684398) {
                    i2 = 1;
                } else if (iH3 == 1986618469) {
                    i2 = 2;
                } else if (iH3 == 1952807028 || iH3 == 1935832172 || iH3 == 1937072756 || iH3 == 1668047728) {
                    i2 = 3;
                } else {
                    i2 = iH3 == 1835365473 ? 5 : -1;
                }
                if (i2 == -1) {
                    arrayList = arrayList3;
                    i37 = i37;
                    rVar = null;
                } else {
                    c cVarI4 = bVar3.i(1953196132);
                    cVarI4.getClass();
                    o oVar5 = cVarI4.f4655l;
                    oVar5.G(8);
                    int iC3 = c(oVar5.h());
                    oVar5.H(iC3 != 0 ? 16 : 8);
                    int iH4 = oVar5.h();
                    oVar5.H(4);
                    int i38 = oVar5.f4529b;
                    int i39 = iC3 == 0 ? 4 : 8;
                    int i40 = 0;
                    while (true) {
                        if (i40 >= i39) {
                            oVar5.H(i39);
                        } else {
                            if (oVar5.f4528a[i38 + i40] != -1) {
                                jW = iC3 == 0 ? oVar5.w() : oVar5.z();
                                if (jW != 0) {
                                    break;
                                }
                                break;
                            }
                            i40++;
                        }
                        jW = -9223372036854775807L;
                        break;
                    }
                    oVar5.H(16);
                    int iH5 = oVar5.h();
                    int iH6 = oVar5.h();
                    oVar5.H(4);
                    int iH7 = oVar5.h();
                    int iH8 = oVar5.h();
                    if (iH5 == 0 && iH6 == 65536 && iH7 == -65536 && iH8 == 0) {
                        i4 = 90;
                    } else if (iH5 == 0 && iH6 == -65536 && iH7 == 65536 && iH8 == 0) {
                        i4 = 270;
                    } else {
                        if (iH5 == -65536 && iH6 == 0 && iH7 == 0 && iH8 == -65536) {
                            i4 = 180;
                        } else {
                            i3 = 0;
                        }
                        if (j2 == r20) {
                            j3 = jW;
                        } else {
                            j3 = j2;
                        }
                        j4 = d(cVarI2.f4655l).f4662l;
                        if (j3 == r20) {
                            j5 = j4;
                            jR = -9223372036854775807L;
                        } else {
                            int i41 = w.f4543a;
                            j5 = j4;
                            jR = w.R(j3, 1000000L, j5, RoundingMode.DOWN);
                        }
                        b bVarH3 = bVarH2.h(1835626086);
                        bVarH3.getClass();
                        b bVarH4 = bVarH3.h(1937007212);
                        bVarH4.getClass();
                        c cVarI5 = bVarH2.i(1835296868);
                        cVarI5.getClass();
                        oVar = cVarI5.f4655l;
                        oVar.G(8);
                        iC = c(oVar.h());
                        if (iC == 0) {
                            i5 = 8;
                        } else {
                            i5 = 16;
                        }
                        oVar.H(i5);
                        jW2 = oVar.w();
                        i6 = oVar.f4529b;
                        if (iC == 0) {
                            i7 = 4;
                        } else {
                            i7 = 8;
                        }
                        i8 = 0;
                        while (true) {
                            if (i8 < i7) {
                                arrayList = arrayList3;
                                if (oVar.f4528a[i6 + i8] != -1) {
                                    if (iC == 0) {
                                        jZ = oVar.w();
                                    } else {
                                        jZ = oVar.z();
                                    }
                                    if (jZ == 0) {
                                        int i42 = w.f4543a;
                                        jR2 = w.R(jZ, 1000000L, jW2, RoundingMode.DOWN);
                                        break;
                                    }
                                    break;
                                }
                                i8++;
                                arrayList3 = arrayList;
                            } else {
                                arrayList = arrayList3;
                                oVar.H(i7);
                            }
                            jR2 = -9223372036854775807L;
                            break;
                        }
                        int iA2 = oVar.A();
                        str = "" + ((char) (((iA2 >> 10) & 31) + 96)) + ((char) (((iA2 >> 5) & 31) + 96)) + ((char) ((iA2 & 31) + 96));
                        cVarI = bVarH4.i(1937011556);
                        if (cVarI != null) {
                            throw D.a(null, "Malformed sample table (stbl) missing sample description (stsd)");
                        }
                        dVarF = f(cVarI.f4655l, iH4, i3, str, c0133k, z3);
                        if (!z2 || (bVarH = bVar3.h(1701082227)) == null) {
                            i37 = i37;
                        } else {
                            c cVarI6 = bVarH.i(1701606260);
                            if (cVarI6 == null) {
                                pairCreate = null;
                            } else {
                                o oVar6 = cVarI6.f4655l;
                                oVar6.G(8);
                                int iC4 = c(oVar6.h());
                                int iY6 = oVar6.y();
                                long[] jArr9 = new long[iY6];
                                long[] jArr10 = new long[iY6];
                                int i43 = 0;
                                while (i43 < iY6) {
                                    int i44 = i43;
                                    jArr9[i44] = iC4 == 1 ? oVar6.z() : oVar6.w();
                                    jArr10[i44] = iC4 == 1 ? oVar6.o() : oVar6.h();
                                    if (oVar6.r() != 1) {
                                        throw new IllegalArgumentException("Unsupported media rate.");
                                    }
                                    oVar6.H(2);
                                    i43 = i44 + 1;
                                    iC4 = iC4;
                                }
                                pairCreate = Pair.create(jArr9, jArr10);
                            }
                            if (pairCreate != null) {
                                long[] jArr11 = (long[]) pairCreate.first;
                                jArr2 = (long[]) pairCreate.second;
                                jArr = jArr11;
                            }
                            c0136n = (C0136n) dVarF.f3791d;
                            if (c0136n == null) {
                                rVar = null;
                            } else {
                                rVar = new r(iH4, i2, jW2, j5, jR, jR2, c0136n, dVarF.f3789b, (s[]) dVarF.f3790c, dVarF.f3788a, jArr, jArr2);
                            }
                        }
                        jArr = null;
                        jArr2 = null;
                        c0136n = (C0136n) dVarF.f3791d;
                        if (c0136n == null) {
                            rVar = null;
                        } else {
                            rVar = new r(iH4, i2, jW2, j5, jR, jR2, c0136n, dVarF.f3789b, (s[]) dVarF.f3790c, dVarF.f3788a, jArr, jArr2);
                        }
                    }
                    i3 = i4;
                    if (j2 == r20) {
                        j3 = jW;
                    } else {
                        j3 = j2;
                    }
                    j4 = d(cVarI2.f4655l).f4662l;
                    if (j3 == r20) {
                        j5 = j4;
                        jR = -9223372036854775807L;
                    } else {
                        int i45 = w.f4543a;
                        j5 = j4;
                        jR = w.R(j3, 1000000L, j5, RoundingMode.DOWN);
                    }
                    b bVarH5 = bVarH2.h(1835626086);
                    bVarH5.getClass();
                    b bVarH6 = bVarH5.h(1937007212);
                    bVarH6.getClass();
                    c cVarI7 = bVarH2.i(1835296868);
                    cVarI7.getClass();
                    oVar = cVarI7.f4655l;
                    oVar.G(8);
                    iC = c(oVar.h());
                    if (iC == 0) {
                        i5 = 8;
                    } else {
                        i5 = 16;
                    }
                    oVar.H(i5);
                    jW2 = oVar.w();
                    i6 = oVar.f4529b;
                    if (iC == 0) {
                        i7 = 4;
                    } else {
                        i7 = 8;
                    }
                    i8 = 0;
                    while (true) {
                        if (i8 < i7) {
                            arrayList = arrayList3;
                            if (oVar.f4528a[i6 + i8] != -1) {
                                if (iC == 0) {
                                    jZ = oVar.w();
                                } else {
                                    jZ = oVar.z();
                                }
                                if (jZ == 0) {
                                    int i46 = w.f4543a;
                                    jR2 = w.R(jZ, 1000000L, jW2, RoundingMode.DOWN);
                                    break;
                                }
                                break;
                            }
                            i8++;
                            arrayList3 = arrayList;
                        } else {
                            arrayList = arrayList3;
                            oVar.H(i7);
                        }
                        jR2 = -9223372036854775807L;
                        break;
                    }
                    int iA3 = oVar.A();
                    str = "" + ((char) (((iA3 >> 10) & 31) + 96)) + ((char) (((iA3 >> 5) & 31) + 96)) + ((char) ((iA3 & 31) + 96));
                    cVarI = bVarH6.i(1937011556);
                    if (cVarI != null) {
                        throw D.a(null, "Malformed sample table (stbl) missing sample description (stsd)");
                    }
                    dVarF = f(cVarI.f4655l, iH4, i3, str, c0133k, z3);
                    if (z2) {
                        i37 = i37;
                        jArr = null;
                        jArr2 = null;
                    } else {
                        i37 = i37;
                        jArr = null;
                        jArr2 = null;
                    }
                    c0136n = (C0136n) dVarF.f3791d;
                    if (c0136n == null) {
                        rVar = null;
                    } else {
                        rVar = new r(iH4, i2, jW2, j5, jR, jR2, c0136n, dVarF.f3789b, (s[]) dVarF.f3790c, dVarF.f3788a, jArr, jArr2);
                    }
                }
                r rVar4 = (r) dVar.apply(rVar);
                if (rVar4 != null) {
                    C0136n c0136n2 = rVar4.f3908g;
                    b bVarH7 = bVar3.h(1835297121);
                    bVarH7.getClass();
                    b bVarH8 = bVarH7.h(1835626086);
                    bVarH8.getClass();
                    b bVarH9 = bVarH8.h(1937007212);
                    bVarH9.getClass();
                    c cVarI8 = bVarH9.i(1937011578);
                    if (cVarI8 != null) {
                        fVar = new e(cVarI8, c0136n2);
                    } else {
                        c cVarI9 = bVarH9.i(1937013298);
                        if (cVarI9 == null) {
                            throw D.a(null, "Track has no sample table size information");
                        }
                        fVar = new A0.f(cVarI9);
                    }
                    int iB = fVar.b();
                    if (iB == 0) {
                        uVar = new u(rVar4, new long[0], new int[0], 0, new long[0], new int[0], 0L);
                        arrayList4 = arrayList4;
                    } else {
                        if (rVar4.f3903b == 2) {
                            long j16 = rVar4.f3907f;
                            if (j16 > 0) {
                                C0135m c0135mA = c0136n2.a();
                                c0135mA.f4109v = iB / (j16 / 1000000.0f);
                                rVar4 = new r(rVar4.f3902a, rVar4.f3903b, rVar4.f3904c, rVar4.f3905d, rVar4.f3906e, rVar4.f3907f, new C0136n(c0135mA), rVar4.f3909h, rVar4.f3913l, rVar4.f3912k, rVar4.f3910i, rVar4.f3911j);
                            }
                        }
                        long j17 = rVar4.f3904c;
                        int i47 = rVar4.f3903b;
                        long[] jArr12 = rVar4.f3911j;
                        C0136n c0136n3 = rVar4.f3908g;
                        long[] jArr13 = rVar4.f3910i;
                        c cVarI10 = bVarH9.i(1937007471);
                        if (cVarI10 == null) {
                            cVarI10 = bVarH9.i(1668232756);
                            cVarI10.getClass();
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        o oVar7 = cVarI10.f4655l;
                        c cVarI11 = bVarH9.i(1937011555);
                        cVarI11.getClass();
                        o oVar8 = cVarI11.f4655l;
                        c cVarI12 = bVarH9.i(1937011827);
                        cVarI12.getClass();
                        o oVar9 = cVarI12.f4655l;
                        b bVar4 = fVar;
                        c cVarI13 = bVarH9.i(1937011571);
                        o oVar10 = cVarI13 != null ? cVarI13.f4655l : null;
                        c cVarI14 = bVarH9.i(1668576371);
                        o oVar11 = cVarI14 != null ? cVarI14.f4655l : null;
                        a aVar = new a(oVar8, oVar7, z4);
                        oVar9.G(12);
                        int iY7 = oVar9.y() - 1;
                        int iY8 = oVar9.y();
                        int iY9 = oVar9.y();
                        if (oVar11 != null) {
                            oVar11.G(12);
                            iY = oVar11.y();
                        } else {
                            iY = 0;
                        }
                        if (oVar10 != null) {
                            oVar10.G(12);
                            int iY10 = oVar10.y();
                            if (iY10 > 0) {
                                iY2 = oVar10.y() - 1;
                                i9 = iY10;
                            } else {
                                i9 = iY10;
                                oVar10 = null;
                            }
                            iA = bVar4.a();
                            oVar2 = oVar11;
                            String str3 = c0136n3.f4139n;
                            oVar3 = oVar10;
                            i10 = c0136n3.f4117D;
                            if (iA == -1 && (("audio/raw".equals(str3) || "audio/g711-mlaw".equals(str3) || "audio/g711-alaw".equals(str3)) && iY7 == 0 && iY == 0 && i9 == 0)) {
                                int i48 = aVar.f3776a;
                                long[] jArr14 = new long[i48];
                                int[] iArr14 = new int[i48];
                                while (aVar.a()) {
                                    int i49 = aVar.f3777b;
                                    jArr14[i49] = aVar.f3779d;
                                    iArr14[i49] = aVar.f3778c;
                                    arrayList4 = arrayList4;
                                    iA = iA;
                                }
                                int i50 = iA;
                                arrayList2 = arrayList4;
                                long j18 = iY9;
                                int i51 = 8192 / i50;
                                int i52 = 0;
                                int iF = 0;
                                while (i52 < i48) {
                                    iF += w.f(iArr14[i52], i51);
                                    i52++;
                                    j18 = j18;
                                }
                                long j19 = j18;
                                long[] jArr15 = new long[iF];
                                int[] iArr15 = new int[iF];
                                jArr3 = new long[iF];
                                iArrCopyOf2 = new int[iF];
                                int i53 = 0;
                                int i54 = 0;
                                int i55 = 0;
                                int i56 = 0;
                                while (i53 < i48) {
                                    int i57 = iArr14[i53];
                                    long j20 = jArr14[i53];
                                    int i58 = i56;
                                    int i59 = i53;
                                    int iMax = i55;
                                    int i60 = i58;
                                    int i61 = i48;
                                    int i62 = i57;
                                    while (i62 > 0) {
                                        int iMin = Math.min(i51, i62);
                                        jArr15[i60] = j20;
                                        int i63 = i62;
                                        int i64 = i50 * iMin;
                                        iArr15[i60] = i64;
                                        iMax = Math.max(iMax, i64);
                                        jArr3[i60] = ((long) i54) * j19;
                                        iArrCopyOf2[i60] = 1;
                                        j20 += (long) iArr15[i60];
                                        i54 += iMin;
                                        i60++;
                                        jArr14 = jArr14;
                                        i62 = i63 - iMin;
                                        i51 = i51;
                                    }
                                    int i65 = i51;
                                    int i66 = i59 + 1;
                                    i56 = i60;
                                    i48 = i61;
                                    i55 = iMax;
                                    i53 = i66;
                                    i51 = i65;
                                }
                                j8 = ((long) i54) * j19;
                                jArr4 = jArr15;
                                iArr2 = iArr15;
                                i19 = i55;
                            } else {
                                arrayList2 = arrayList4;
                                jArrCopyOf = new long[iB];
                                iArrCopyOf = new int[iB];
                                jArrCopyOf2 = new long[iB];
                                iArr = new int[iB];
                                i11 = i9;
                                iY3 = iY8;
                                j6 = 0;
                                j7 = 0;
                                i12 = 0;
                                iH = 0;
                                i13 = 0;
                                i14 = 0;
                                i15 = iY7;
                                iH2 = iY9;
                                iY4 = iY2;
                                i16 = 0;
                                while (true) {
                                    if (i16 >= iB) {
                                        rVar2 = rVar4;
                                        i17 = i15;
                                        iArrCopyOf2 = iArr;
                                        break;
                                    }
                                    zA = true;
                                    while (i13 == 0) {
                                        zA = aVar.a();
                                        if (!zA) {
                                            break;
                                        }
                                        r rVar5 = rVar4;
                                        long j21 = aVar.f3779d;
                                        i13 = aVar.f3778c;
                                        j7 = j21;
                                        rVar4 = rVar5;
                                        i15 = i15;
                                        iB = iB;
                                    }
                                    i20 = iB;
                                    rVar2 = rVar4;
                                    i17 = i15;
                                    if (!zA) {
                                        k.w("BoxParsers", "Unexpected end of chunk data");
                                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i16);
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i16);
                                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i16);
                                        iArrCopyOf2 = Arrays.copyOf(iArr, i16);
                                        iB = i16;
                                        break;
                                    }
                                    if (oVar2 != null) {
                                        iY5 = i14;
                                        while (iY5 == 0 && iY > 0) {
                                            iY5 = oVar2.y();
                                            iH = oVar2.h();
                                            iY--;
                                        }
                                        i14 = iY5 - 1;
                                    }
                                    jArrCopyOf[i16] = j7;
                                    iC2 = bVar4.c();
                                    iArrCopyOf[i16] = iC2;
                                    if (iC2 > i12) {
                                        i12 = iC2;
                                    }
                                    jArrCopyOf2[i16] = j6 + ((long) iH);
                                    if (oVar3 == null) {
                                        i21 = 1;
                                    } else {
                                        i21 = 0;
                                    }
                                    iArr[i16] = i21;
                                    if (i16 == iY4) {
                                        iArr[i16] = 1;
                                        i11--;
                                        if (i11 > 0) {
                                            oVar3.getClass();
                                            iY4 = oVar3.y() - 1;
                                        }
                                    }
                                    j6 += (long) iH2;
                                    iY3--;
                                    if (iY3 == 0 || i17 <= 0) {
                                        i15 = i17;
                                    } else {
                                        iY3 = oVar9.y();
                                        i15 = i17 - 1;
                                        iH2 = oVar9.h();
                                    }
                                    j7 += (long) iArrCopyOf[i16];
                                    i13--;
                                    i16++;
                                    rVar4 = rVar2;
                                    iB = i20;
                                }
                                jArr3 = jArrCopyOf2;
                                i18 = i13;
                                long j22 = j6 + ((long) iH);
                                if (oVar2 == null) {
                                    z5 = true;
                                    break;
                                }
                                while (true) {
                                    if (iY <= 0) {
                                        z5 = true;
                                        break;
                                    }
                                    if (oVar2.y() != 0) {
                                        z5 = false;
                                        break;
                                    }
                                    oVar2.h();
                                    iY--;
                                }
                                if (i11 != 0 && iY3 == 0 && i18 == 0 && i17 == 0 && i14 == 0 && z5) {
                                    rVar4 = rVar2;
                                } else {
                                    StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
                                    rVar4 = rVar2;
                                    sb.append(rVar4.f3902a);
                                    sb.append(": remainingSynchronizationSamples ");
                                    sb.append(i11);
                                    sb.append(", remainingSamplesAtTimestampDelta ");
                                    sb.append(iY3);
                                    sb.append(", remainingSamplesInChunk ");
                                    sb.append(i18);
                                    sb.append(", remainingTimestampDeltaChanges ");
                                    sb.append(i17);
                                    sb.append(", remainingSamplesAtTimestampOffset ");
                                    sb.append(i14);
                                    if (z5) {
                                        str2 = "";
                                    } else {
                                        str2 = ", ctts invalid";
                                    }
                                    sb.append(str2);
                                    k.w("BoxParsers", sb.toString());
                                }
                                jArr4 = jArrCopyOf;
                                iArr2 = iArrCopyOf;
                                i19 = i12;
                                j8 = j22;
                            }
                            long j23 = rVar4.f3904c;
                            roundingMode = RoundingMode.DOWN;
                            jR3 = w.R(j8, 1000000L, j23, roundingMode);
                            if (jArr13 == 0) {
                                w.Q(jArr3, j17);
                                uVar2 = new u(rVar4, jArr4, iArr2, i19, jArr3, iArrCopyOf2, jR3);
                            } else {
                                jArr5 = jArr13;
                                iArr3 = iArrCopyOf2;
                                if (jArr5.length == 1 && i47 == 1 && jArr3.length >= 2) {
                                    jArr12.getClass();
                                    j14 = jArr12[0];
                                    jR5 = j14 + w.R(jArr5[0], rVar4.f3904c, rVar4.f3905d, roundingMode);
                                    int length = jArr3.length - 1;
                                    int i67 = w.i(4, 0, length);
                                    int i68 = w.i(jArr3.length - 4, 0, length);
                                    j15 = jArr3[0];
                                    if (j15 <= j14 || j14 >= jArr3[i67] || jArr3[i68] >= jR5 || jR5 > j8) {
                                        z12 = false;
                                    } else {
                                        z12 = true;
                                    }
                                    if (z12) {
                                        long j24 = i10;
                                        jR6 = w.R(j14 - j15, j24, rVar4.f3904c, roundingMode);
                                        jR7 = w.R(j8 - jR5, j24, rVar4.f3904c, roundingMode);
                                        if ((jR6 == 0 || jR7 != 0) && jR6 <= 2147483647L && jR7 <= 2147483647L) {
                                            wVar.f2401a = (int) jR6;
                                            wVar.f2402b = (int) jR7;
                                            w.Q(jArr3, j17);
                                            uVar2 = new u(rVar4, jArr4, iArr2, i19, jArr3, iArr3, w.R(jArr5[0], 1000000L, rVar4.f3905d, roundingMode));
                                        }
                                        arrayList4.add(uVar);
                                    }
                                }
                                i22 = 1;
                                if (jArr5.length != 1) {
                                    jArr6 = jArr4;
                                    iArr4 = iArr2;
                                    if (i47 == i22) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    iArr5 = new int[jArr5.length];
                                    iArr6 = new int[jArr5.length];
                                    jArr12.getClass();
                                    i23 = 0;
                                    z7 = false;
                                    i24 = 0;
                                    i25 = 0;
                                    while (i23 < jArr5.length) {
                                        iArr11 = iArr5;
                                        iArr12 = iArr6;
                                        j11 = jArr12[i23];
                                        if (j11 != -1) {
                                            i31 = i23;
                                            boolean z13 = z7;
                                            long jR8 = w.R(jArr5[i23], rVar4.f3904c, rVar4.f3905d, RoundingMode.DOWN);
                                            iArr13 = iArr11;
                                            iArr13[i31] = w.e(jArr3, j11, true);
                                            while (true) {
                                                i32 = iArr13[i31];
                                                if (i32 < 0 || (iArr3[i32] & 1) != 0) {
                                                    break;
                                                }
                                                iArr13[i31] = i32 - 1;
                                            }
                                            j12 = j11 + jR8;
                                            iArr12[i31] = w.a(jArr3, j12, z6);
                                            if (i47 == 2) {
                                                while (true) {
                                                    i34 = iArr12[i31];
                                                    if (i34 < jArr3.length - 1) {
                                                        break;
                                                    }
                                                    i35 = i34 + 1;
                                                    if (jArr3[i35] <= j12) {
                                                        break;
                                                    }
                                                    iArr12[i31] = i35;
                                                }
                                            }
                                            int i69 = iArr12[i31];
                                            i33 = iArr13[i31];
                                            int i70 = (i69 - i33) + i24;
                                            if (i25 != i33) {
                                                z11 = true;
                                            } else {
                                                z11 = false;
                                            }
                                            i25 = i69;
                                            z7 = z13 | z11;
                                            i24 = i70;
                                        } else {
                                            iArr13 = iArr11;
                                            i31 = i23;
                                        }
                                        i23 = i31 + 1;
                                        iArr6 = iArr12;
                                        iArr5 = iArr13;
                                    }
                                    iArr7 = iArr5;
                                    iArr8 = iArr6;
                                    boolean z14 = z7;
                                    if (i24 != iB) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    z9 = z14 | z8;
                                    if (z9) {
                                        jArr7 = new long[i24];
                                    } else {
                                        jArr7 = jArr6;
                                    }
                                    if (z9) {
                                        iArr9 = new int[i24];
                                    } else {
                                        iArr9 = iArr4;
                                    }
                                    if (z9) {
                                        i19 = 0;
                                    }
                                    if (z9) {
                                        iArr10 = new int[i24];
                                    } else {
                                        iArr10 = iArr3;
                                    }
                                    jArr8 = new long[i24];
                                    i26 = i19;
                                    i27 = 0;
                                    z10 = false;
                                    i28 = 0;
                                    j9 = 0;
                                    while (i27 < jArr5.length) {
                                        j10 = jArr12[i27];
                                        i29 = iArr7[i27];
                                        i30 = iArr8[i27];
                                        long[] jArr16 = jArr5;
                                        if (z9) {
                                            int i71 = i30 - i29;
                                            System.arraycopy(jArr6, i29, jArr7, i28, i71);
                                            System.arraycopy(iArr4, i29, iArr9, i28, i71);
                                            System.arraycopy(iArr3, i29, iArr10, i28, i71);
                                        }
                                        int i72 = i26;
                                        while (i29 < i30) {
                                            long[] jArr17 = jArr6;
                                            int[] iArr16 = iArr4;
                                            long j25 = rVar4.f3905d;
                                            RoundingMode roundingMode2 = RoundingMode.DOWN;
                                            long jR9 = w.R(j9, 1000000L, j25, roundingMode2);
                                            jR4 = w.R(jArr3[i29] - j10, 1000000L, rVar4.f3904c, roundingMode2);
                                            if (jR4 < 0) {
                                                z10 = true;
                                            }
                                            jArr8[i28] = jR9 + jR4;
                                            if (!z9 && iArr9[i28] > i72) {
                                                i72 = iArr16[i29];
                                            }
                                            i28++;
                                            i29++;
                                            jArr6 = jArr17;
                                            iArr4 = iArr16;
                                        }
                                        j9 += jArr16[i27];
                                        i27++;
                                        i26 = i72;
                                        jArr6 = jArr6;
                                        iArr4 = iArr4;
                                        jArr5 = jArr16;
                                    }
                                    long jR10 = w.R(j9, 1000000L, rVar4.f3905d, RoundingMode.DOWN);
                                    if (z10) {
                                        C0135m c0135mA2 = c0136n3.a();
                                        c0135mA2.f4106s = true;
                                        rVar3 = new r(rVar4.f3902a, rVar4.f3903b, rVar4.f3904c, rVar4.f3905d, rVar4.f3906e, rVar4.f3907f, new C0136n(c0135mA2), rVar4.f3909h, rVar4.f3913l, rVar4.f3912k, rVar4.f3910i, rVar4.f3911j);
                                    } else {
                                        rVar3 = rVar4;
                                    }
                                    arrayList4 = arrayList2;
                                    uVar = new u(rVar3, jArr7, iArr9, i26, jArr8, iArr10, jR10);
                                } else if (jArr5[0] == 0) {
                                    jArr12.getClass();
                                    j13 = jArr12[0];
                                    for (i36 = 0; i36 < jArr3.length; i36++) {
                                        jArr3[i36] = w.R(jArr3[i36] - j13, 1000000L, rVar4.f3904c, RoundingMode.DOWN);
                                    }
                                    uVar = new u(rVar4, jArr4, iArr2, i19, jArr3, iArr3, w.R(j8 - j13, 1000000L, rVar4.f3904c, RoundingMode.DOWN));
                                    arrayList4 = arrayList2;
                                } else {
                                    i22 = 1;
                                    jArr6 = jArr4;
                                    iArr4 = iArr2;
                                    if (i47 == i22) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    iArr5 = new int[jArr5.length];
                                    iArr6 = new int[jArr5.length];
                                    jArr12.getClass();
                                    i23 = 0;
                                    z7 = false;
                                    i24 = 0;
                                    i25 = 0;
                                    while (i23 < jArr5.length) {
                                        iArr11 = iArr5;
                                        iArr12 = iArr6;
                                        j11 = jArr12[i23];
                                        if (j11 != -1) {
                                            i31 = i23;
                                            boolean z15 = z7;
                                            long jR11 = w.R(jArr5[i23], rVar4.f3904c, rVar4.f3905d, RoundingMode.DOWN);
                                            iArr13 = iArr11;
                                            iArr13[i31] = w.e(jArr3, j11, true);
                                            while (true) {
                                                i32 = iArr13[i31];
                                                if (i32 < 0) {
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr13[i31] = i32 - 1;
                                            }
                                            j12 = j11 + jR11;
                                            iArr12[i31] = w.a(jArr3, j12, z6);
                                            if (i47 == 2) {
                                                while (true) {
                                                    i34 = iArr12[i31];
                                                    if (i34 < jArr3.length - 1) {
                                                        break;
                                                        break;
                                                    }
                                                    i35 = i34 + 1;
                                                    if (jArr3[i35] <= j12) {
                                                        break;
                                                        break;
                                                    }
                                                    iArr12[i31] = i35;
                                                }
                                            }
                                            int i610 = iArr12[i31];
                                            i33 = iArr13[i31];
                                            int i73 = (i610 - i33) + i24;
                                            if (i25 != i33) {
                                                z11 = true;
                                            } else {
                                                z11 = false;
                                            }
                                            i25 = i610;
                                            z7 = z15 | z11;
                                            i24 = i73;
                                        } else {
                                            iArr13 = iArr11;
                                            i31 = i23;
                                        }
                                        i23 = i31 + 1;
                                        iArr6 = iArr12;
                                        iArr5 = iArr13;
                                    }
                                    iArr7 = iArr5;
                                    iArr8 = iArr6;
                                    boolean z16 = z7;
                                    if (i24 != iB) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    z9 = z16 | z8;
                                    if (z9) {
                                        jArr7 = new long[i24];
                                    } else {
                                        jArr7 = jArr6;
                                    }
                                    if (z9) {
                                        iArr9 = new int[i24];
                                    } else {
                                        iArr9 = iArr4;
                                    }
                                    if (z9) {
                                        i19 = 0;
                                    }
                                    if (z9) {
                                        iArr10 = new int[i24];
                                    } else {
                                        iArr10 = iArr3;
                                    }
                                    jArr8 = new long[i24];
                                    i26 = i19;
                                    i27 = 0;
                                    z10 = false;
                                    i28 = 0;
                                    j9 = 0;
                                    while (i27 < jArr5.length) {
                                        j10 = jArr12[i27];
                                        i29 = iArr7[i27];
                                        i30 = iArr8[i27];
                                        long[] jArr18 = jArr5;
                                        if (z9) {
                                            int i74 = i30 - i29;
                                            System.arraycopy(jArr6, i29, jArr7, i28, i74);
                                            System.arraycopy(iArr4, i29, iArr9, i28, i74);
                                            System.arraycopy(iArr3, i29, iArr10, i28, i74);
                                        }
                                        int i75 = i26;
                                        while (i29 < i30) {
                                            long[] jArr19 = jArr6;
                                            int[] iArr17 = iArr4;
                                            long j26 = rVar4.f3905d;
                                            RoundingMode roundingMode3 = RoundingMode.DOWN;
                                            long jR12 = w.R(j9, 1000000L, j26, roundingMode3);
                                            jR4 = w.R(jArr3[i29] - j10, 1000000L, rVar4.f3904c, roundingMode3);
                                            if (jR4 < 0) {
                                                z10 = true;
                                            }
                                            jArr8[i28] = jR12 + jR4;
                                            if (!z9) {
                                            }
                                            i28++;
                                            i29++;
                                            jArr6 = jArr19;
                                            iArr4 = iArr17;
                                        }
                                        j9 += jArr18[i27];
                                        i27++;
                                        i26 = i75;
                                        jArr6 = jArr6;
                                        iArr4 = iArr4;
                                        jArr5 = jArr18;
                                    }
                                    long jR13 = w.R(j9, 1000000L, rVar4.f3905d, RoundingMode.DOWN);
                                    if (z10) {
                                        C0135m c0135mA3 = c0136n3.a();
                                        c0135mA3.f4106s = true;
                                        rVar3 = new r(rVar4.f3902a, rVar4.f3903b, rVar4.f3904c, rVar4.f3905d, rVar4.f3906e, rVar4.f3907f, new C0136n(c0135mA3), rVar4.f3909h, rVar4.f3913l, rVar4.f3912k, rVar4.f3910i, rVar4.f3911j);
                                    } else {
                                        rVar3 = rVar4;
                                    }
                                    arrayList4 = arrayList2;
                                    uVar = new u(rVar3, jArr7, iArr9, i26, jArr8, iArr10, jR13);
                                }
                                arrayList4.add(uVar);
                            }
                            uVar = uVar2;
                            arrayList4 = arrayList2;
                        } else {
                            i9 = 0;
                        }
                        iY2 = -1;
                        iA = bVar4.a();
                        oVar2 = oVar11;
                        String str4 = c0136n3.f4139n;
                        oVar3 = oVar10;
                        i10 = c0136n3.f4117D;
                        if (iA == -1) {
                            arrayList2 = arrayList4;
                            jArrCopyOf = new long[iB];
                            iArrCopyOf = new int[iB];
                            jArrCopyOf2 = new long[iB];
                            iArr = new int[iB];
                            i11 = i9;
                            iY3 = iY8;
                            j6 = 0;
                            j7 = 0;
                            i12 = 0;
                            iH = 0;
                            i13 = 0;
                            i14 = 0;
                            i15 = iY7;
                            iH2 = iY9;
                            iY4 = iY2;
                            i16 = 0;
                            while (true) {
                                if (i16 >= iB) {
                                    rVar2 = rVar4;
                                    i17 = i15;
                                    iArrCopyOf2 = iArr;
                                    break;
                                }
                                zA = true;
                                while (i13 == 0) {
                                    zA = aVar.a();
                                    if (!zA) {
                                        break;
                                        break;
                                    }
                                    r rVar6 = rVar4;
                                    long j27 = aVar.f3779d;
                                    i13 = aVar.f3778c;
                                    j7 = j27;
                                    rVar4 = rVar6;
                                    i15 = i15;
                                    iB = iB;
                                }
                                i20 = iB;
                                rVar2 = rVar4;
                                i17 = i15;
                                if (!zA) {
                                    k.w("BoxParsers", "Unexpected end of chunk data");
                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i16);
                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i16);
                                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i16);
                                    iArrCopyOf2 = Arrays.copyOf(iArr, i16);
                                    iB = i16;
                                    break;
                                }
                                if (oVar2 != null) {
                                    iY5 = i14;
                                    while (iY5 == 0) {
                                        iY5 = oVar2.y();
                                        iH = oVar2.h();
                                        iY--;
                                    }
                                    i14 = iY5 - 1;
                                }
                                jArrCopyOf[i16] = j7;
                                iC2 = bVar4.c();
                                iArrCopyOf[i16] = iC2;
                                if (iC2 > i12) {
                                    i12 = iC2;
                                }
                                jArrCopyOf2[i16] = j6 + ((long) iH);
                                if (oVar3 == null) {
                                    i21 = 1;
                                } else {
                                    i21 = 0;
                                }
                                iArr[i16] = i21;
                                if (i16 == iY4) {
                                    iArr[i16] = 1;
                                    i11--;
                                    if (i11 > 0) {
                                        oVar3.getClass();
                                        iY4 = oVar3.y() - 1;
                                    }
                                }
                                j6 += (long) iH2;
                                iY3--;
                                if (iY3 == 0) {
                                    i15 = i17;
                                } else {
                                    i15 = i17;
                                }
                                j7 += (long) iArrCopyOf[i16];
                                i13--;
                                i16++;
                                rVar4 = rVar2;
                                iB = i20;
                            }
                            jArr3 = jArrCopyOf2;
                            i18 = i13;
                            long j28 = j6 + ((long) iH);
                            if (oVar2 == null) {
                                z5 = true;
                                break;
                            }
                            while (true) {
                                if (iY <= 0) {
                                    z5 = true;
                                    break;
                                }
                                if (oVar2.y() != 0) {
                                    z5 = false;
                                    break;
                                }
                                oVar2.h();
                                iY--;
                            }
                            if (i11 != 0) {
                                StringBuilder sb2 = new StringBuilder("Inconsistent stbl box for track ");
                                rVar4 = rVar2;
                                sb2.append(rVar4.f3902a);
                                sb2.append(": remainingSynchronizationSamples ");
                                sb2.append(i11);
                                sb2.append(", remainingSamplesAtTimestampDelta ");
                                sb2.append(iY3);
                                sb2.append(", remainingSamplesInChunk ");
                                sb2.append(i18);
                                sb2.append(", remainingTimestampDeltaChanges ");
                                sb2.append(i17);
                                sb2.append(", remainingSamplesAtTimestampOffset ");
                                sb2.append(i14);
                                if (z5) {
                                    str2 = ", ctts invalid";
                                } else {
                                    str2 = "";
                                }
                                sb2.append(str2);
                                k.w("BoxParsers", sb2.toString());
                            } else {
                                StringBuilder sb3 = new StringBuilder("Inconsistent stbl box for track ");
                                rVar4 = rVar2;
                                sb3.append(rVar4.f3902a);
                                sb3.append(": remainingSynchronizationSamples ");
                                sb3.append(i11);
                                sb3.append(", remainingSamplesAtTimestampDelta ");
                                sb3.append(iY3);
                                sb3.append(", remainingSamplesInChunk ");
                                sb3.append(i18);
                                sb3.append(", remainingTimestampDeltaChanges ");
                                sb3.append(i17);
                                sb3.append(", remainingSamplesAtTimestampOffset ");
                                sb3.append(i14);
                                if (z5) {
                                    str2 = ", ctts invalid";
                                } else {
                                    str2 = "";
                                }
                                sb3.append(str2);
                                k.w("BoxParsers", sb3.toString());
                            }
                            jArr4 = jArrCopyOf;
                            iArr2 = iArrCopyOf;
                            i19 = i12;
                            j8 = j28;
                        } else {
                            arrayList2 = arrayList4;
                            jArrCopyOf = new long[iB];
                            iArrCopyOf = new int[iB];
                            jArrCopyOf2 = new long[iB];
                            iArr = new int[iB];
                            i11 = i9;
                            iY3 = iY8;
                            j6 = 0;
                            j7 = 0;
                            i12 = 0;
                            iH = 0;
                            i13 = 0;
                            i14 = 0;
                            i15 = iY7;
                            iH2 = iY9;
                            iY4 = iY2;
                            i16 = 0;
                            while (true) {
                                if (i16 >= iB) {
                                    rVar2 = rVar4;
                                    i17 = i15;
                                    iArrCopyOf2 = iArr;
                                    break;
                                }
                                zA = true;
                                while (i13 == 0) {
                                    zA = aVar.a();
                                    if (!zA) {
                                        break;
                                        break;
                                    }
                                    r rVar7 = rVar4;
                                    long j29 = aVar.f3779d;
                                    i13 = aVar.f3778c;
                                    j7 = j29;
                                    rVar4 = rVar7;
                                    i15 = i15;
                                    iB = iB;
                                }
                                i20 = iB;
                                rVar2 = rVar4;
                                i17 = i15;
                                if (!zA) {
                                    k.w("BoxParsers", "Unexpected end of chunk data");
                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i16);
                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i16);
                                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i16);
                                    iArrCopyOf2 = Arrays.copyOf(iArr, i16);
                                    iB = i16;
                                    break;
                                }
                                if (oVar2 != null) {
                                    iY5 = i14;
                                    while (iY5 == 0) {
                                        iY5 = oVar2.y();
                                        iH = oVar2.h();
                                        iY--;
                                    }
                                    i14 = iY5 - 1;
                                }
                                jArrCopyOf[i16] = j7;
                                iC2 = bVar4.c();
                                iArrCopyOf[i16] = iC2;
                                if (iC2 > i12) {
                                    i12 = iC2;
                                }
                                jArrCopyOf2[i16] = j6 + ((long) iH);
                                if (oVar3 == null) {
                                    i21 = 1;
                                } else {
                                    i21 = 0;
                                }
                                iArr[i16] = i21;
                                if (i16 == iY4) {
                                    iArr[i16] = 1;
                                    i11--;
                                    if (i11 > 0) {
                                        oVar3.getClass();
                                        iY4 = oVar3.y() - 1;
                                    }
                                }
                                j6 += (long) iH2;
                                iY3--;
                                if (iY3 == 0) {
                                    i15 = i17;
                                } else {
                                    i15 = i17;
                                }
                                j7 += (long) iArrCopyOf[i16];
                                i13--;
                                i16++;
                                rVar4 = rVar2;
                                iB = i20;
                            }
                            jArr3 = jArrCopyOf2;
                            i18 = i13;
                            long j210 = j6 + ((long) iH);
                            if (oVar2 == null) {
                                z5 = true;
                                break;
                            }
                            while (true) {
                                if (iY <= 0) {
                                    z5 = true;
                                    break;
                                }
                                if (oVar2.y() != 0) {
                                    z5 = false;
                                    break;
                                }
                                oVar2.h();
                                iY--;
                            }
                            if (i11 != 0) {
                                StringBuilder sb4 = new StringBuilder("Inconsistent stbl box for track ");
                                rVar4 = rVar2;
                                sb4.append(rVar4.f3902a);
                                sb4.append(": remainingSynchronizationSamples ");
                                sb4.append(i11);
                                sb4.append(", remainingSamplesAtTimestampDelta ");
                                sb4.append(iY3);
                                sb4.append(", remainingSamplesInChunk ");
                                sb4.append(i18);
                                sb4.append(", remainingTimestampDeltaChanges ");
                                sb4.append(i17);
                                sb4.append(", remainingSamplesAtTimestampOffset ");
                                sb4.append(i14);
                                if (z5) {
                                    str2 = ", ctts invalid";
                                } else {
                                    str2 = "";
                                }
                                sb4.append(str2);
                                k.w("BoxParsers", sb4.toString());
                            } else {
                                StringBuilder sb5 = new StringBuilder("Inconsistent stbl box for track ");
                                rVar4 = rVar2;
                                sb5.append(rVar4.f3902a);
                                sb5.append(": remainingSynchronizationSamples ");
                                sb5.append(i11);
                                sb5.append(", remainingSamplesAtTimestampDelta ");
                                sb5.append(iY3);
                                sb5.append(", remainingSamplesInChunk ");
                                sb5.append(i18);
                                sb5.append(", remainingTimestampDeltaChanges ");
                                sb5.append(i17);
                                sb5.append(", remainingSamplesAtTimestampOffset ");
                                sb5.append(i14);
                                if (z5) {
                                    str2 = ", ctts invalid";
                                } else {
                                    str2 = "";
                                }
                                sb5.append(str2);
                                k.w("BoxParsers", sb5.toString());
                            }
                            jArr4 = jArrCopyOf;
                            iArr2 = iArrCopyOf;
                            i19 = i12;
                            j8 = j210;
                        }
                        long j211 = rVar4.f3904c;
                        roundingMode = RoundingMode.DOWN;
                        jR3 = w.R(j8, 1000000L, j211, roundingMode);
                        if (jArr13 == 0) {
                            w.Q(jArr3, j17);
                            uVar2 = new u(rVar4, jArr4, iArr2, i19, jArr3, iArrCopyOf2, jR3);
                        } else {
                            jArr5 = jArr13;
                            iArr3 = iArrCopyOf2;
                            if (jArr5.length == 1) {
                                jArr12.getClass();
                                j14 = jArr12[0];
                                jR5 = j14 + w.R(jArr5[0], rVar4.f3904c, rVar4.f3905d, roundingMode);
                                int length2 = jArr3.length - 1;
                                int i611 = w.i(4, 0, length2);
                                int i612 = w.i(jArr3.length - 4, 0, length2);
                                j15 = jArr3[0];
                                if (j15 <= j14) {
                                    z12 = false;
                                } else {
                                    z12 = false;
                                }
                                if (z12) {
                                    long j212 = i10;
                                    jR6 = w.R(j14 - j15, j212, rVar4.f3904c, roundingMode);
                                    jR7 = w.R(j8 - jR5, j212, rVar4.f3904c, roundingMode);
                                    if (jR6 == 0) {
                                        wVar.f2401a = (int) jR6;
                                        wVar.f2402b = (int) jR7;
                                        w.Q(jArr3, j17);
                                        uVar2 = new u(rVar4, jArr4, iArr2, i19, jArr3, iArr3, w.R(jArr5[0], 1000000L, rVar4.f3905d, roundingMode));
                                    } else {
                                        wVar.f2401a = (int) jR6;
                                        wVar.f2402b = (int) jR7;
                                        w.Q(jArr3, j17);
                                        uVar2 = new u(rVar4, jArr4, iArr2, i19, jArr3, iArr3, w.R(jArr5[0], 1000000L, rVar4.f3905d, roundingMode));
                                    }
                                }
                            }
                            i22 = 1;
                            if (jArr5.length != 1) {
                                jArr6 = jArr4;
                                iArr4 = iArr2;
                                if (i47 == i22) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                iArr5 = new int[jArr5.length];
                                iArr6 = new int[jArr5.length];
                                jArr12.getClass();
                                i23 = 0;
                                z7 = false;
                                i24 = 0;
                                i25 = 0;
                                while (i23 < jArr5.length) {
                                    iArr11 = iArr5;
                                    iArr12 = iArr6;
                                    j11 = jArr12[i23];
                                    if (j11 != -1) {
                                        i31 = i23;
                                        boolean z17 = z7;
                                        long jR14 = w.R(jArr5[i23], rVar4.f3904c, rVar4.f3905d, RoundingMode.DOWN);
                                        iArr13 = iArr11;
                                        iArr13[i31] = w.e(jArr3, j11, true);
                                        while (true) {
                                            i32 = iArr13[i31];
                                            if (i32 < 0) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                            iArr13[i31] = i32 - 1;
                                        }
                                        j12 = j11 + jR14;
                                        iArr12[i31] = w.a(jArr3, j12, z6);
                                        if (i47 == 2) {
                                            while (true) {
                                                i34 = iArr12[i31];
                                                if (i34 < jArr3.length - 1) {
                                                    break;
                                                    break;
                                                }
                                                i35 = i34 + 1;
                                                if (jArr3[i35] <= j12) {
                                                    break;
                                                    break;
                                                }
                                                iArr12[i31] = i35;
                                            }
                                        }
                                        int i613 = iArr12[i31];
                                        i33 = iArr13[i31];
                                        int i76 = (i613 - i33) + i24;
                                        if (i25 != i33) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        i25 = i613;
                                        z7 = z17 | z11;
                                        i24 = i76;
                                    } else {
                                        iArr13 = iArr11;
                                        i31 = i23;
                                    }
                                    i23 = i31 + 1;
                                    iArr6 = iArr12;
                                    iArr5 = iArr13;
                                }
                                iArr7 = iArr5;
                                iArr8 = iArr6;
                                boolean z18 = z7;
                                if (i24 != iB) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                z9 = z18 | z8;
                                if (z9) {
                                    jArr7 = new long[i24];
                                } else {
                                    jArr7 = jArr6;
                                }
                                if (z9) {
                                    iArr9 = new int[i24];
                                } else {
                                    iArr9 = iArr4;
                                }
                                if (z9) {
                                    i19 = 0;
                                }
                                if (z9) {
                                    iArr10 = new int[i24];
                                } else {
                                    iArr10 = iArr3;
                                }
                                jArr8 = new long[i24];
                                i26 = i19;
                                i27 = 0;
                                z10 = false;
                                i28 = 0;
                                j9 = 0;
                                while (i27 < jArr5.length) {
                                    j10 = jArr12[i27];
                                    i29 = iArr7[i27];
                                    i30 = iArr8[i27];
                                    long[] jArr110 = jArr5;
                                    if (z9) {
                                        int i77 = i30 - i29;
                                        System.arraycopy(jArr6, i29, jArr7, i28, i77);
                                        System.arraycopy(iArr4, i29, iArr9, i28, i77);
                                        System.arraycopy(iArr3, i29, iArr10, i28, i77);
                                    }
                                    int i78 = i26;
                                    while (i29 < i30) {
                                        long[] jArr111 = jArr6;
                                        int[] iArr18 = iArr4;
                                        long j213 = rVar4.f3905d;
                                        RoundingMode roundingMode4 = RoundingMode.DOWN;
                                        long jR15 = w.R(j9, 1000000L, j213, roundingMode4);
                                        jR4 = w.R(jArr3[i29] - j10, 1000000L, rVar4.f3904c, roundingMode4);
                                        if (jR4 < 0) {
                                            z10 = true;
                                        }
                                        jArr8[i28] = jR15 + jR4;
                                        if (!z9) {
                                        }
                                        i28++;
                                        i29++;
                                        jArr6 = jArr111;
                                        iArr4 = iArr18;
                                    }
                                    j9 += jArr110[i27];
                                    i27++;
                                    i26 = i78;
                                    jArr6 = jArr6;
                                    iArr4 = iArr4;
                                    jArr5 = jArr110;
                                }
                                long jR16 = w.R(j9, 1000000L, rVar4.f3905d, RoundingMode.DOWN);
                                if (z10) {
                                    C0135m c0135mA4 = c0136n3.a();
                                    c0135mA4.f4106s = true;
                                    rVar3 = new r(rVar4.f3902a, rVar4.f3903b, rVar4.f3904c, rVar4.f3905d, rVar4.f3906e, rVar4.f3907f, new C0136n(c0135mA4), rVar4.f3909h, rVar4.f3913l, rVar4.f3912k, rVar4.f3910i, rVar4.f3911j);
                                } else {
                                    rVar3 = rVar4;
                                }
                                arrayList4 = arrayList2;
                                uVar = new u(rVar3, jArr7, iArr9, i26, jArr8, iArr10, jR16);
                            } else if (jArr5[0] == 0) {
                                jArr12.getClass();
                                j13 = jArr12[0];
                                while (i36 < jArr3.length) {
                                    jArr3[i36] = w.R(jArr3[i36] - j13, 1000000L, rVar4.f3904c, RoundingMode.DOWN);
                                }
                                uVar = new u(rVar4, jArr4, iArr2, i19, jArr3, iArr3, w.R(j8 - j13, 1000000L, rVar4.f3904c, RoundingMode.DOWN));
                                arrayList4 = arrayList2;
                            } else {
                                i22 = 1;
                                jArr6 = jArr4;
                                iArr4 = iArr2;
                                if (i47 == i22) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                iArr5 = new int[jArr5.length];
                                iArr6 = new int[jArr5.length];
                                jArr12.getClass();
                                i23 = 0;
                                z7 = false;
                                i24 = 0;
                                i25 = 0;
                                while (i23 < jArr5.length) {
                                    iArr11 = iArr5;
                                    iArr12 = iArr6;
                                    j11 = jArr12[i23];
                                    if (j11 != -1) {
                                        i31 = i23;
                                        boolean z19 = z7;
                                        long jR17 = w.R(jArr5[i23], rVar4.f3904c, rVar4.f3905d, RoundingMode.DOWN);
                                        iArr13 = iArr11;
                                        iArr13[i31] = w.e(jArr3, j11, true);
                                        while (true) {
                                            i32 = iArr13[i31];
                                            if (i32 < 0) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                            iArr13[i31] = i32 - 1;
                                        }
                                        j12 = j11 + jR17;
                                        iArr12[i31] = w.a(jArr3, j12, z6);
                                        if (i47 == 2) {
                                            while (true) {
                                                i34 = iArr12[i31];
                                                if (i34 < jArr3.length - 1) {
                                                    break;
                                                    break;
                                                }
                                                i35 = i34 + 1;
                                                if (jArr3[i35] <= j12) {
                                                    break;
                                                    break;
                                                }
                                                iArr12[i31] = i35;
                                            }
                                        }
                                        int i614 = iArr12[i31];
                                        i33 = iArr13[i31];
                                        int i79 = (i614 - i33) + i24;
                                        if (i25 != i33) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        i25 = i614;
                                        z7 = z19 | z11;
                                        i24 = i79;
                                    } else {
                                        iArr13 = iArr11;
                                        i31 = i23;
                                    }
                                    i23 = i31 + 1;
                                    iArr6 = iArr12;
                                    iArr5 = iArr13;
                                }
                                iArr7 = iArr5;
                                iArr8 = iArr6;
                                boolean z110 = z7;
                                if (i24 != iB) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                z9 = z110 | z8;
                                if (z9) {
                                    jArr7 = new long[i24];
                                } else {
                                    jArr7 = jArr6;
                                }
                                if (z9) {
                                    iArr9 = new int[i24];
                                } else {
                                    iArr9 = iArr4;
                                }
                                if (z9) {
                                    i19 = 0;
                                }
                                if (z9) {
                                    iArr10 = new int[i24];
                                } else {
                                    iArr10 = iArr3;
                                }
                                jArr8 = new long[i24];
                                i26 = i19;
                                i27 = 0;
                                z10 = false;
                                i28 = 0;
                                j9 = 0;
                                while (i27 < jArr5.length) {
                                    j10 = jArr12[i27];
                                    i29 = iArr7[i27];
                                    i30 = iArr8[i27];
                                    long[] jArr112 = jArr5;
                                    if (z9) {
                                        int i710 = i30 - i29;
                                        System.arraycopy(jArr6, i29, jArr7, i28, i710);
                                        System.arraycopy(iArr4, i29, iArr9, i28, i710);
                                        System.arraycopy(iArr3, i29, iArr10, i28, i710);
                                    }
                                    int i711 = i26;
                                    while (i29 < i30) {
                                        long[] jArr113 = jArr6;
                                        int[] iArr19 = iArr4;
                                        long j214 = rVar4.f3905d;
                                        RoundingMode roundingMode5 = RoundingMode.DOWN;
                                        long jR18 = w.R(j9, 1000000L, j214, roundingMode5);
                                        jR4 = w.R(jArr3[i29] - j10, 1000000L, rVar4.f3904c, roundingMode5);
                                        if (jR4 < 0) {
                                            z10 = true;
                                        }
                                        jArr8[i28] = jR18 + jR4;
                                        if (!z9) {
                                        }
                                        i28++;
                                        i29++;
                                        jArr6 = jArr113;
                                        iArr4 = iArr19;
                                    }
                                    j9 += jArr112[i27];
                                    i27++;
                                    i26 = i711;
                                    jArr6 = jArr6;
                                    iArr4 = iArr4;
                                    jArr5 = jArr112;
                                }
                                long jR19 = w.R(j9, 1000000L, rVar4.f3905d, RoundingMode.DOWN);
                                if (z10) {
                                    C0135m c0135mA5 = c0136n3.a();
                                    c0135mA5.f4106s = true;
                                    rVar3 = new r(rVar4.f3902a, rVar4.f3903b, rVar4.f3904c, rVar4.f3905d, rVar4.f3906e, rVar4.f3907f, new C0136n(c0135mA5), rVar4.f3909h, rVar4.f3913l, rVar4.f3912k, rVar4.f3910i, rVar4.f3911j);
                                } else {
                                    rVar3 = rVar4;
                                }
                                arrayList4 = arrayList2;
                                uVar = new u(rVar3, jArr7, iArr9, i26, jArr8, iArr10, jR19);
                            }
                            arrayList4.add(uVar);
                        }
                        uVar = uVar2;
                        arrayList4 = arrayList2;
                    }
                    arrayList4.add(uVar);
                }
                i37++;
                arrayList4 = arrayList4;
                arrayList3 = arrayList;
                bVar2 = bVar;
            }
            i37++;
            arrayList4 = arrayList4;
            arrayList3 = arrayList;
            bVar2 = bVar;
        }
        return arrayList4;
    }

    /* JADX WARN: Code duplicated, block: B:212:0x0494  */
    /* JADX WARN: Code duplicated, block: B:214:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:216:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:217:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:222:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:224:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:225:0x0508  */
    /* JADX WARN: Code duplicated, block: B:227:0x050e  */
    /* JADX WARN: Code duplicated, block: B:228:0x051d  */
    /* JADX WARN: Code duplicated, block: B:230:0x0523  */
    /* JADX WARN: Code duplicated, block: B:231:0x0533  */
    /* JADX WARN: Code duplicated, block: B:233:0x053c  */
    /* JADX WARN: Code duplicated, block: B:235:0x0547  */
    /* JADX WARN: Code duplicated, block: B:239:0x056e  */
    /* JADX WARN: Code duplicated, block: B:242:0x057a  */
    /* JADX WARN: Code duplicated, block: B:245:0x0584  */
    /* JADX WARN: Code duplicated, block: B:246:0x0587  */
    /* JADX WARN: Code duplicated, block: B:248:0x058e  */
    /* JADX WARN: Code duplicated, block: B:253:0x059a  */
    /* JADX WARN: Code duplicated, block: B:256:0x05a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:260:0x05af  */
    /* JADX WARN: Code duplicated, block: B:263:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:266:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:268:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:270:0x05d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:273:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:277:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:278:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:280:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:343:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:404:0x054a A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:212:0x0494, please report this as an issue */
    public static void h(o oVar, int i2, int i3, int i4, int i5, int i6, C0133k c0133k, d dVar, int i7) throws D {
        String str;
        int iF;
        int i8;
        int i9;
        String str2;
        int i10;
        C0133k c0133k2;
        T t2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean zH;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean zH2;
        int i22;
        int i23;
        boolean z2;
        int i24;
        int iG;
        C0128f c0128f;
        int i25;
        int i26;
        int i27;
        int i28;
        C0128f c0128f2;
        int i29;
        String str3;
        p012e1.b bVar;
        int i30 = i3;
        int i31 = i4;
        C0133k c0133kD = c0133k;
        d dVar2 = dVar;
        oVar.G(i30 + 16);
        oVar.H(16);
        int iA = oVar.A();
        int iA2 = oVar.A();
        oVar.H(50);
        int i32 = oVar.f4529b;
        int iIntValue = i2;
        if (iIntValue == 1701733238) {
            Pair pairE = e(oVar, i30, i31);
            if (pairE != null) {
                iIntValue = ((Integer) pairE.first).intValue();
                c0133kD = c0133kD == null ? null : c0133kD.d(((s) pairE.second).f3915b);
                ((s[]) dVar2.f3790c)[i7] = (s) pairE.second;
            }
            oVar.G(i32);
        }
        String str4 = "video/3gpp";
        if (iIntValue == 1831958048) {
            str = "video/mpeg";
        } else {
            str = iIntValue == 1211250227 ? "video/3gpp" : null;
        }
        float fY = 1.0f;
        List listN = null;
        String str5 = null;
        byte[] bArrCopyOfRange = null;
        int i33 = -1;
        int i34 = -1;
        ByteBuffer byteBufferOrder = null;
        boolean z3 = false;
        int i35 = -1;
        int i36 = -1;
        int iG2 = -1;
        int i37 = 8;
        int i38 = 8;
        X x2 = null;
        T t3 = null;
        while (i32 - i30 < i31) {
            oVar.G(i32);
            int i39 = oVar.f4529b;
            int iH = oVar.h();
            if (iH == 0 && oVar.f4529b - i30 == i31) {
                break;
            }
            String str6 = "childAtomSize must be positive";
            AbstractC0099b.e("childAtomSize must be positive", iH > 0);
            int iH2 = oVar.h();
            if (iH2 == 1635148611) {
                AbstractC0099b.e(null, str == null);
                oVar.G(i39 + 8);
                C0102e c0102eA = C0102e.a(oVar);
                listN = c0102eA.f2333a;
                dVar2.f3788a = c0102eA.f2334b;
                if (!z3) {
                    fY = c0102eA.f2343k;
                }
                String str7 = c0102eA.f2344l;
                int i40 = c0102eA.f2342j;
                int i41 = c0102eA.f2339g;
                int i42 = c0102eA.f2340h;
                str5 = str7;
                int i43 = c0102eA.f2341i;
                int i44 = c0102eA.f2337e;
                i10 = c0102eA.f2338f;
                i37 = i44;
                c0133k2 = c0133kD;
                i9 = i32;
                iF = i41;
                i12 = iIntValue;
                str2 = str4;
                i8 = i42;
                iG2 = i43;
                i34 = i40;
                str = "video/avc";
            } else {
                int i45 = i32;
                if (iH2 == 1752589123) {
                    AbstractC0099b.e(null, str == null);
                    oVar.G(i39 + 8);
                    x xVarA = x.a(oVar, false, null);
                    listN = xVarA.f2403a;
                    dVar2.f3788a = xVarA.f2404b;
                    if (!z3) {
                        fY = xVarA.f2411i;
                    }
                    int i46 = xVarA.f2412j;
                    String str8 = xVarA.f2413k;
                    int i47 = xVarA.f2410h;
                    if (i47 != -1) {
                        i33 = i47;
                    }
                    int i48 = xVarA.f2407e;
                    int i49 = xVarA.f2408f;
                    int i50 = xVarA.f2409g;
                    int i51 = xVarA.f2405c;
                    i10 = xVarA.f2406d;
                    c0133k2 = c0133kD;
                    t3 = xVarA.f2414l;
                    i12 = iIntValue;
                    str2 = str4;
                    i8 = i49;
                    iG2 = i50;
                    i37 = i51;
                    i9 = i45;
                    str = "video/hevc";
                    iF = i48;
                    i34 = i46;
                    str5 = str8;
                } else {
                    String str9 = str4;
                    if (iH2 == 1818785347) {
                        AbstractC0099b.e("lhvC must follow hvcC atom", "video/hevc".equals(str));
                        T t4 = t3;
                        AbstractC0099b.e("must have at least two layers", t4 != null && ((I) t4.f1237j).size() >= 2);
                        oVar.G(i39 + 8);
                        t4.getClass();
                        x xVarA2 = x.a(oVar, true, t4);
                        AbstractC0099b.e("nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms", dVar2.f3788a == xVarA2.f2404b);
                        int i52 = xVarA2.f2407e;
                        int i53 = i35;
                        if (i52 != -1) {
                            AbstractC0099b.e("colorSpace must be the same for both views", i53 == i52);
                        }
                        int i54 = xVarA2.f2408f;
                        int i55 = i36;
                        if (i54 != -1) {
                            AbstractC0099b.e("colorRange must be the same for both views", i55 == i54);
                        }
                        int i56 = xVarA2.f2409g;
                        int i57 = iG2;
                        if (i56 != -1) {
                            AbstractC0099b.e("colorTransfer must be the same for both views", i57 == i56);
                        }
                        int i58 = i37;
                        AbstractC0099b.e("bitdepthLuma must be the same for both views", i58 == xVarA2.f2405c);
                        int i59 = i38;
                        AbstractC0099b.e("bitdepthChroma must be the same for both views", i59 == xVarA2.f2406d);
                        if (listN != null) {
                            F fI = I.i();
                            fI.c(listN);
                            fI.c(xVarA2.f2403a);
                            listN = fI.f();
                        } else {
                            AbstractC0099b.e("initializationData must be already set from hvcC atom", false);
                        }
                        String str10 = xVarA2.f2413k;
                        t3 = t4;
                        c0133k2 = c0133kD;
                        str = "video/mv-hevc";
                        i12 = iIntValue;
                        iG2 = i57;
                        i37 = i58;
                        iF = i53;
                        i9 = i45;
                        str2 = str9;
                        i10 = i59;
                        str5 = str10;
                        i8 = i55;
                    } else {
                        iF = i35;
                        i8 = i36;
                        iG2 = iG2;
                        t3 = t3;
                        i9 = i45;
                        str2 = str9;
                        i37 = i37;
                        i10 = i38;
                        if (iH2 == 1986361461) {
                            oVar.G(i39 + 8);
                            int i60 = oVar.f4529b;
                            str = str;
                            p012e1.b bVar2 = null;
                            while (i60 - i39 < iH) {
                                oVar.G(i60);
                                int iH3 = oVar.h();
                                int i61 = i60;
                                AbstractC0099b.e(str6, iH3 > 0);
                                if (oVar.h() == 1702454643) {
                                    oVar.G(i61 + 8);
                                    int i62 = oVar.f4529b;
                                    while (true) {
                                        if (i62 - i61 >= iH3) {
                                            str3 = str6;
                                            bVar = null;
                                            break;
                                        }
                                        oVar.G(i62);
                                        int iH4 = oVar.h();
                                        AbstractC0099b.e(str6, iH4 > 0);
                                        str3 = str6;
                                        if (oVar.h() == 1937011305) {
                                            oVar.H(4);
                                            int iU = oVar.u();
                                            boolean z4 = (iU & 1) == 1;
                                            boolean z5 = (iU & 2) == 2;
                                            boolean z6 = (iU & 8) == 8;
                                            c cVar = new c();
                                            cVar.f3785a = z4;
                                            cVar.f3786b = z5;
                                            cVar.f3787c = z6;
                                            bVar = new p012e1.b(cVar, 21);
                                            break;
                                        }
                                        i62 += iH4;
                                        str6 = str3;
                                    }
                                    bVar2 = bVar;
                                } else {
                                    str3 = str6;
                                    c0133kD = c0133kD;
                                    iH3 = iH3;
                                }
                                i60 = i61 + iH3;
                                str6 = str3;
                                c0133kD = c0133kD;
                            }
                            c0133k2 = c0133kD;
                            p012e1.b bVar3 = bVar2 == null ? null : new p012e1.b(bVar2, 22);
                            if (bVar3 != null) {
                                c cVar2 = (c) ((p012e1.b) bVar3.f2888k).f2888k;
                                if (t3 == null || ((I) t3.f1237j).size() < 2) {
                                    i29 = i33;
                                    if (i29 == -1) {
                                        i33 = cVar2.f3787c ? 5 : 4;
                                    } else {
                                        i33 = i29;
                                    }
                                } else {
                                    AbstractC0099b.e("both eye views must be marked as available", cVar2.f3785a && cVar2.f3786b);
                                    AbstractC0099b.e("for MV-HEVC, eye_views_reversed must be set to false", !cVar2.f3787c);
                                    i29 = i33;
                                    i33 = i29;
                                }
                            } else {
                                i29 = i33;
                                i33 = i29;
                            }
                        } else {
                            c0133k2 = c0133kD;
                            str = str;
                            int i63 = i33;
                            if (iH2 == 1685480259 || iH2 == 1685485123) {
                                t2 = t3;
                                i11 = i63;
                                i12 = iIntValue;
                                List list = listN;
                                P1.x xVarC = P1.x.c(oVar);
                                if (xVarC != null) {
                                    str = "video/dolby-vision";
                                    str5 = xVarC.f1914b;
                                } else {
                                    str = str;
                                }
                                iG2 = iG2;
                                listN = list;
                            } else {
                                int i64 = 12;
                                int i65 = 7;
                                if (iH2 == 1987076931) {
                                    AbstractC0099b.e(null, str == null);
                                    String str11 = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                    oVar.G(i39 + 12);
                                    byte bU = (byte) oVar.u();
                                    byte bU2 = (byte) oVar.u();
                                    int iU2 = oVar.u();
                                    int i66 = iU2 >> 4;
                                    byte b2 = (byte) ((iU2 >> 1) & 7);
                                    if (str11.equals("video/x-vnd.on2.vp9")) {
                                        byte[] bArr = a.f4489a;
                                        listN = I.n(new byte[]{1, 1, bU, 2, 1, bU2, 3, 1, (byte) i66, 4, 1, b2});
                                    }
                                    boolean z7 = (iU2 & 1) != 0;
                                    int iU3 = oVar.u();
                                    int iU4 = oVar.u();
                                    iF = C0128f.f(iU3);
                                    int i67 = z7 ? 1 : 2;
                                    iG2 = C0128f.g(iU4);
                                    t3 = t3;
                                    i33 = i63;
                                    i10 = i66;
                                    i37 = i10;
                                    i12 = iIntValue;
                                    i8 = i67;
                                    str = str11;
                                } else if (iH2 == 1635135811) {
                                    int i68 = iH - 8;
                                    byte[] bArr2 = new byte[i68];
                                    oVar.f(bArr2, 0, i68);
                                    listN = I.n(bArr2);
                                    oVar.G(i39 + 8);
                                    byte[] bArr3 = oVar.f4528a;
                                    K k2 = new K(bArr3, bArr3.length);
                                    k2.q(oVar.f4529b * 8);
                                    k2.u(1);
                                    int i69 = k2.i(3);
                                    k2.t(6);
                                    boolean zH3 = k2.h();
                                    boolean zH4 = k2.h();
                                    int i70 = -1;
                                    if (i69 == 2 && zH3) {
                                        int i71 = zH4 ? 12 : 10;
                                        i16 = zH4 ? 12 : 10;
                                        i14 = i71;
                                    } else {
                                        if (i69 <= 2) {
                                            int i72 = zH3 ? 10 : 8;
                                            i16 = zH3 ? 10 : 8;
                                            i14 = i72;
                                        } else {
                                            i14 = -1;
                                            i15 = -1;
                                        }
                                        k2.t(13);
                                        k2.s();
                                        i17 = k2.i(4);
                                        if (i17 != 1) {
                                            k.o("BoxParsers", "Unsupported obu_type: " + i17);
                                            c0128f2 = new C0128f(-1, -1, -1, i14, i15, null);
                                        } else if (k2.h()) {
                                            k.o("BoxParsers", "Unsupported obu_extension_flag");
                                            c0128f2 = new C0128f(-1, -1, -1, i14, i15, null);
                                        } else {
                                            zH = k2.h();
                                            k2.s();
                                            if (zH || k2.i(8) <= 127) {
                                                i18 = k2.i(3);
                                                k2.s();
                                                if (k2.h()) {
                                                    k.o("BoxParsers", "Unsupported reduced_still_picture_header");
                                                    c0128f2 = new C0128f(-1, -1, -1, i14, i15, null);
                                                } else if (k2.h()) {
                                                    k.o("BoxParsers", "Unsupported timing_info_present_flag");
                                                    c0128f2 = new C0128f(-1, -1, -1, i14, i15, null);
                                                } else {
                                                    if (k2.h()) {
                                                        k.o("BoxParsers", "Unsupported initial_display_delay_present_flag");
                                                        c0128f2 = new C0128f(-1, -1, -1, i14, i15, null);
                                                    } else {
                                                        i19 = 5;
                                                        i20 = k2.i(5);
                                                        i21 = 0;
                                                        while (i21 <= i20) {
                                                            k2.t(i64);
                                                            if (k2.i(i19) > i65) {
                                                                k2.s();
                                                            }
                                                            i21++;
                                                            i64 = 12;
                                                            i19 = 5;
                                                            i65 = 7;
                                                        }
                                                        int i73 = k2.i(4);
                                                        int i74 = k2.i(4);
                                                        k2.t(i73 + 1);
                                                        k2.t(i74 + 1);
                                                        if (k2.h()) {
                                                            k2.t(7);
                                                        }
                                                        k2.t(7);
                                                        zH2 = k2.h();
                                                        if (zH2) {
                                                            k2.t(2);
                                                        }
                                                        if (k2.h()) {
                                                            i23 = 2;
                                                            i22 = 1;
                                                        } else {
                                                            i22 = 1;
                                                            i23 = k2.i(1);
                                                        }
                                                        if (i23 > 0 && !k2.h()) {
                                                            k2.t(i22);
                                                        }
                                                        if (zH2) {
                                                            k2.t(3);
                                                        }
                                                        k2.t(3);
                                                        boolean zH5 = k2.h();
                                                        if (i18 == 2 && zH5) {
                                                            k2.s();
                                                        }
                                                        if (i18 == 1 && k2.h()) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                        if (k2.h()) {
                                                            i25 = k2.i(8);
                                                            int i75 = k2.i(8);
                                                            int i76 = k2.i(8);
                                                            if (z2) {
                                                                i26 = 1;
                                                            } else {
                                                                i26 = 1;
                                                                if (i25 != 1 && i75 == 13 && i76 == 0) {
                                                                    i27 = 1;
                                                                }
                                                                int iF2 = C0128f.f(i25);
                                                                if (i27 == i26) {
                                                                    i28 = 1;
                                                                } else {
                                                                    i28 = 2;
                                                                }
                                                                i24 = iF2;
                                                                iG = C0128f.g(i75);
                                                                i70 = i28;
                                                            }
                                                            i27 = k2.i(i26);
                                                            int iF3 = C0128f.f(i25);
                                                            if (i27 == i26) {
                                                                i28 = 1;
                                                            } else {
                                                                i28 = 2;
                                                            }
                                                            i24 = iF3;
                                                            iG = C0128f.g(i75);
                                                            i70 = i28;
                                                        } else {
                                                            i24 = -1;
                                                            iG = -1;
                                                        }
                                                        c0128f = new C0128f(i24, i70, iG, i14, i15, null);
                                                    }
                                                    int i77 = c0128f.f4066e;
                                                    int i78 = c0128f.f4067f;
                                                    int i79 = c0128f.f4062a;
                                                    int i80 = c0128f.f4063b;
                                                    iG2 = c0128f.f4064c;
                                                    t3 = t3;
                                                    i33 = i63;
                                                    i37 = i77;
                                                    i10 = i78;
                                                    iF = i79;
                                                    i12 = iIntValue;
                                                    i8 = i80;
                                                    str = "video/av01";
                                                }
                                            } else {
                                                k.o("BoxParsers", "Excessive obu_size");
                                                c0128f2 = new C0128f(-1, -1, -1, i14, i15, null);
                                            }
                                        }
                                        c0128f = c0128f2;
                                        int i710 = c0128f.f4066e;
                                        int i711 = c0128f.f4067f;
                                        int i712 = c0128f.f4062a;
                                        int i81 = c0128f.f4063b;
                                        iG2 = c0128f.f4064c;
                                        t3 = t3;
                                        i33 = i63;
                                        i37 = i710;
                                        i10 = i711;
                                        iF = i712;
                                        i12 = iIntValue;
                                        i8 = i81;
                                        str = "video/av01";
                                    }
                                    i15 = i16;
                                    k2.t(13);
                                    k2.s();
                                    i17 = k2.i(4);
                                    if (i17 != 1) {
                                        k.o("BoxParsers", "Unsupported obu_type: " + i17);
                                        c0128f2 = new C0128f(-1, -1, -1, i14, i15, null);
                                    } else if (k2.h()) {
                                        k.o("BoxParsers", "Unsupported obu_extension_flag");
                                        c0128f2 = new C0128f(-1, -1, -1, i14, i15, null);
                                    } else {
                                        zH = k2.h();
                                        k2.s();
                                        if (zH) {
                                            i18 = k2.i(3);
                                            k2.s();
                                            if (k2.h()) {
                                                k.o("BoxParsers", "Unsupported reduced_still_picture_header");
                                                c0128f2 = new C0128f(-1, -1, -1, i14, i15, null);
                                            } else if (k2.h()) {
                                                k.o("BoxParsers", "Unsupported timing_info_present_flag");
                                                c0128f2 = new C0128f(-1, -1, -1, i14, i15, null);
                                            } else if (k2.h()) {
                                                k.o("BoxParsers", "Unsupported initial_display_delay_present_flag");
                                                c0128f2 = new C0128f(-1, -1, -1, i14, i15, null);
                                            } else {
                                                i19 = 5;
                                                i20 = k2.i(5);
                                                i21 = 0;
                                                while (i21 <= i20) {
                                                    k2.t(i64);
                                                    if (k2.i(i19) > i65) {
                                                        k2.s();
                                                    }
                                                    i21++;
                                                    i64 = 12;
                                                    i19 = 5;
                                                    i65 = 7;
                                                }
                                                int i713 = k2.i(4);
                                                int i714 = k2.i(4);
                                                k2.t(i713 + 1);
                                                k2.t(i714 + 1);
                                                if (k2.h()) {
                                                    k2.t(7);
                                                }
                                                k2.t(7);
                                                zH2 = k2.h();
                                                if (zH2) {
                                                    k2.t(2);
                                                }
                                                if (k2.h()) {
                                                    i23 = 2;
                                                    i22 = 1;
                                                } else {
                                                    i22 = 1;
                                                    i23 = k2.i(1);
                                                }
                                                if (i23 > 0) {
                                                    k2.t(i22);
                                                }
                                                if (zH2) {
                                                    k2.t(3);
                                                }
                                                k2.t(3);
                                                boolean zH6 = k2.h();
                                                if (i18 == 2) {
                                                    k2.s();
                                                }
                                                if (i18 == 1) {
                                                    z2 = false;
                                                } else {
                                                    z2 = false;
                                                }
                                                if (k2.h()) {
                                                    i25 = k2.i(8);
                                                    int i715 = k2.i(8);
                                                    int i716 = k2.i(8);
                                                    if (z2) {
                                                        i26 = 1;
                                                        if (i25 != 1) {
                                                        }
                                                        int iF4 = C0128f.f(i25);
                                                        if (i27 == i26) {
                                                            i28 = 1;
                                                        } else {
                                                            i28 = 2;
                                                        }
                                                        i24 = iF4;
                                                        iG = C0128f.g(i715);
                                                        i70 = i28;
                                                    } else {
                                                        i26 = 1;
                                                    }
                                                    i27 = k2.i(i26);
                                                    int iF5 = C0128f.f(i25);
                                                    if (i27 == i26) {
                                                        i28 = 1;
                                                    } else {
                                                        i28 = 2;
                                                    }
                                                    i24 = iF5;
                                                    iG = C0128f.g(i715);
                                                    i70 = i28;
                                                } else {
                                                    i24 = -1;
                                                    iG = -1;
                                                }
                                                c0128f = new C0128f(i24, i70, iG, i14, i15, null);
                                            }
                                        } else {
                                            i18 = k2.i(3);
                                            k2.s();
                                            if (k2.h()) {
                                                k.o("BoxParsers", "Unsupported reduced_still_picture_header");
                                                c0128f2 = new C0128f(-1, -1, -1, i14, i15, null);
                                            } else if (k2.h()) {
                                                k.o("BoxParsers", "Unsupported timing_info_present_flag");
                                                c0128f2 = new C0128f(-1, -1, -1, i14, i15, null);
                                            } else if (k2.h()) {
                                                k.o("BoxParsers", "Unsupported initial_display_delay_present_flag");
                                                c0128f2 = new C0128f(-1, -1, -1, i14, i15, null);
                                            } else {
                                                i19 = 5;
                                                i20 = k2.i(5);
                                                i21 = 0;
                                                while (i21 <= i20) {
                                                    k2.t(i64);
                                                    if (k2.i(i19) > i65) {
                                                        k2.s();
                                                    }
                                                    i21++;
                                                    i64 = 12;
                                                    i19 = 5;
                                                    i65 = 7;
                                                }
                                                int i717 = k2.i(4);
                                                int i718 = k2.i(4);
                                                k2.t(i717 + 1);
                                                k2.t(i718 + 1);
                                                if (k2.h()) {
                                                    k2.t(7);
                                                }
                                                k2.t(7);
                                                zH2 = k2.h();
                                                if (zH2) {
                                                    k2.t(2);
                                                }
                                                if (k2.h()) {
                                                    i23 = 2;
                                                    i22 = 1;
                                                } else {
                                                    i22 = 1;
                                                    i23 = k2.i(1);
                                                }
                                                if (i23 > 0) {
                                                    k2.t(i22);
                                                }
                                                if (zH2) {
                                                    k2.t(3);
                                                }
                                                k2.t(3);
                                                boolean zH7 = k2.h();
                                                if (i18 == 2) {
                                                    k2.s();
                                                }
                                                if (i18 == 1) {
                                                    z2 = false;
                                                } else {
                                                    z2 = false;
                                                }
                                                if (k2.h()) {
                                                    i25 = k2.i(8);
                                                    int i719 = k2.i(8);
                                                    int i7110 = k2.i(8);
                                                    if (z2) {
                                                        i26 = 1;
                                                        if (i25 != 1) {
                                                        }
                                                        int iF6 = C0128f.f(i25);
                                                        if (i27 == i26) {
                                                            i28 = 1;
                                                        } else {
                                                            i28 = 2;
                                                        }
                                                        i24 = iF6;
                                                        iG = C0128f.g(i719);
                                                        i70 = i28;
                                                    } else {
                                                        i26 = 1;
                                                    }
                                                    i27 = k2.i(i26);
                                                    int iF7 = C0128f.f(i25);
                                                    if (i27 == i26) {
                                                        i28 = 1;
                                                    } else {
                                                        i28 = 2;
                                                    }
                                                    i24 = iF7;
                                                    iG = C0128f.g(i719);
                                                    i70 = i28;
                                                } else {
                                                    i24 = -1;
                                                    iG = -1;
                                                }
                                                c0128f = new C0128f(i24, i70, iG, i14, i15, null);
                                            }
                                        }
                                        int i7111 = c0128f.f4066e;
                                        int i7112 = c0128f.f4067f;
                                        int i7113 = c0128f.f4062a;
                                        int i82 = c0128f.f4063b;
                                        iG2 = c0128f.f4064c;
                                        t3 = t3;
                                        i33 = i63;
                                        i37 = i7111;
                                        i10 = i7112;
                                        iF = i7113;
                                        i12 = iIntValue;
                                        i8 = i82;
                                        str = "video/av01";
                                    }
                                    c0128f = c0128f2;
                                    int i7114 = c0128f.f4066e;
                                    int i7115 = c0128f.f4067f;
                                    int i7116 = c0128f.f4062a;
                                    int i83 = c0128f.f4063b;
                                    iG2 = c0128f.f4064c;
                                    t3 = t3;
                                    i33 = i63;
                                    i37 = i7114;
                                    i10 = i7115;
                                    iF = i7116;
                                    i12 = iIntValue;
                                    i8 = i83;
                                    str = "video/av01";
                                } else if (iH2 == 1668050025) {
                                    if (byteBufferOrder == null) {
                                        byteBufferOrder = ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
                                    }
                                    ByteBuffer byteBuffer = byteBufferOrder;
                                    byteBuffer.position(21);
                                    byteBuffer.putShort(oVar.r());
                                    byteBuffer.putShort(oVar.r());
                                    byteBufferOrder = byteBuffer;
                                    i33 = i63;
                                } else {
                                    if (iH2 == 1835295606) {
                                        if (byteBufferOrder == null) {
                                            byteBufferOrder = ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
                                        }
                                        ByteBuffer byteBuffer2 = byteBufferOrder;
                                        short sR = oVar.r();
                                        short sR2 = oVar.r();
                                        short sR3 = oVar.r();
                                        short sR4 = oVar.r();
                                        short sR5 = oVar.r();
                                        t2 = t3;
                                        short sR6 = oVar.r();
                                        i12 = iIntValue;
                                        short sR7 = oVar.r();
                                        List list2 = listN;
                                        short sR8 = oVar.r();
                                        long jW = oVar.w();
                                        long jW2 = oVar.w();
                                        i11 = i63;
                                        byteBuffer2.position(1);
                                        byteBuffer2.putShort(sR5);
                                        byteBuffer2.putShort(sR6);
                                        byteBuffer2.putShort(sR);
                                        byteBuffer2.putShort(sR2);
                                        byteBuffer2.putShort(sR3);
                                        byteBuffer2.putShort(sR4);
                                        byteBuffer2.putShort(sR7);
                                        byteBuffer2.putShort(sR8);
                                        byteBuffer2.putShort((short) (jW / 10000));
                                        byteBuffer2.putShort((short) (jW2 / 10000));
                                        byteBufferOrder = byteBuffer2;
                                        listN = list2;
                                    } else {
                                        t2 = t3;
                                        i11 = i63;
                                        i12 = iIntValue;
                                        List list3 = listN;
                                        if (iH2 == 1681012275) {
                                            AbstractC0099b.e(null, str == null);
                                            str = str2;
                                            listN = list3;
                                            iG2 = iG2;
                                        } else if (iH2 == 1702061171) {
                                            AbstractC0099b.e(null, str == null);
                                            X xA = a(i39, oVar);
                                            String str12 = (String) xA.f1300l;
                                            byte[] bArr4 = (byte[]) xA.m;
                                            listN = bArr4 != null ? I.n(bArr4) : list3;
                                            x2 = xA;
                                            str = str12;
                                            t3 = t2;
                                            i37 = i37;
                                            iG2 = iG2;
                                            i33 = i11;
                                        } else {
                                            if (iH2 == 1885434736) {
                                                oVar.G(i39 + 8);
                                                fY = oVar.y() / oVar.y();
                                                str = str;
                                                listN = list3;
                                                iG2 = iG2;
                                                z3 = true;
                                            } else if (iH2 == 1937126244) {
                                                int i84 = i39 + 8;
                                                while (true) {
                                                    if (i84 - i39 >= iH) {
                                                        bArrCopyOfRange = null;
                                                        break;
                                                    }
                                                    oVar.G(i84);
                                                    int iH5 = oVar.h();
                                                    if (oVar.h() == 1886547818) {
                                                        bArrCopyOfRange = Arrays.copyOfRange(oVar.f4528a, i84, iH5 + i84);
                                                        break;
                                                    }
                                                    i84 += iH5;
                                                }
                                                listN = list3;
                                            } else if (iH2 == 1936995172) {
                                                int iU5 = oVar.u();
                                                int i85 = 3;
                                                oVar.H(3);
                                                if (iU5 != 0) {
                                                    i85 = i11;
                                                } else {
                                                    int iU6 = oVar.u();
                                                    if (iU6 == 0) {
                                                        i85 = 0;
                                                    } else if (iU6 == 1) {
                                                        i85 = 1;
                                                    } else if (iU6 == 2) {
                                                        i85 = 2;
                                                    } else if (iU6 != 3) {
                                                        i85 = i11;
                                                    }
                                                }
                                                str = str;
                                                listN = list3;
                                                iG2 = iG2;
                                                t3 = t2;
                                                i37 = i37;
                                                i33 = i85;
                                            } else {
                                                if (iH2 == 1668246642) {
                                                    i13 = iG2;
                                                    if (iF == -1 && i13 == -1) {
                                                        int iH6 = oVar.h();
                                                        if (iH6 == 1852009592 || iH6 == 1852009571) {
                                                            int iA3 = oVar.A();
                                                            int iA4 = oVar.A();
                                                            oVar.H(2);
                                                            boolean z8 = iH == 19 && (oVar.u() & 128) != 0;
                                                            int iF8 = C0128f.f(iA3);
                                                            int i86 = z8 ? 1 : 2;
                                                            iG2 = C0128f.g(iA4);
                                                            iF = iF8;
                                                            i8 = i86;
                                                        } else {
                                                            k.w("BoxParsers", "Unsupported color type: " + p046s.d.c(iH6));
                                                        }
                                                    }
                                                    str = str;
                                                    listN = list3;
                                                } else {
                                                    i13 = iG2;
                                                }
                                                iG2 = i13;
                                                str = str;
                                                listN = list3;
                                            }
                                            t3 = t2;
                                            i37 = i37;
                                            i33 = i11;
                                        }
                                    }
                                    t3 = t2;
                                    i37 = i37;
                                    i33 = i11;
                                }
                            }
                            t3 = t2;
                            i33 = i11;
                        }
                        i12 = iIntValue;
                        str = str;
                        iG2 = iG2;
                        i37 = i37;
                    }
                }
            }
            int i87 = i9 + iH;
            i31 = i4;
            dVar2 = dVar;
            i35 = iF;
            str4 = str2;
            iIntValue = i12;
            c0133kD = c0133k2;
            i32 = i87;
            i38 = i10;
            i36 = i8;
            i30 = i3;
        }
        C0133k c0133k3 = c0133kD;
        List list4 = listN;
        int i88 = i33;
        int i89 = i35;
        int i90 = i36;
        int i91 = iG2;
        int i92 = i37;
        int i93 = i38;
        String str13 = str;
        if (str13 == null) {
            return;
        }
        C0135m c0135m = new C0135m();
        c0135m.f4089a = Integer.toString(i5);
        c0135m.m = C.m(str13);
        c0135m.f4098j = str5;
        c0135m.f4107t = iA;
        c0135m.f4108u = iA2;
        c0135m.f4111x = fY;
        c0135m.f4110w = i6;
        c0135m.f4112y = bArrCopyOfRange;
        c0135m.f4113z = i88;
        c0135m.f4103p = list4;
        c0135m.f4102o = i34;
        c0135m.f4104q = c0133k3;
        c0135m.f4078A = new C0128f(i89, i90, i91, i92, i93, byteBufferOrder != null ? byteBufferOrder.array() : null);
        X x3 = x2;
        if (x3 != null) {
            c0135m.f4096h = p000a.a.O(x3.f1298j);
            c0135m.f4097i = p000a.a.O(x3.f1299k);
        }
        dVar.f3791d = new C0136n(c0135m);
    }
}
