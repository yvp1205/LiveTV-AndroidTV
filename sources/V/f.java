package V;

import B.z;
import S0.G;
import S0.I;
import S0.Z;
import S0.r;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p044r.k;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f2478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2479b;

    public f(int i2, Z z2) {
        this.f2479b = i2;
        this.f2478a = z2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static f c(int i2, o oVar) {
        String str;
        a gVar;
        String str2;
        int i3;
        int i4 = 4;
        r.d("initialCapacity", 4);
        Object[] objArrCopyOf = new Object[4];
        int i5 = oVar.f4530c;
        int i6 = 0;
        int i7 = -2;
        int i8 = 0;
        while (oVar.a() > 8) {
            int iJ = oVar.j();
            int iJ2 = oVar.f4529b + oVar.j();
            oVar.F(iJ2);
            if (iJ != 1414744396) {
                d dVar = null;
                switch (iJ) {
                    case 1718776947:
                        if (i7 != 2) {
                            if (i7 == 1) {
                                int iN = oVar.n();
                                if (iN == 1) {
                                    str = "audio/raw";
                                } else if (iN == 85) {
                                    str = "audio/mpeg";
                                } else if (iN == 255) {
                                    str = "audio/mp4a-latm";
                                } else if (iN != 8192) {
                                    str = iN != 8193 ? null : "audio/vnd.dts";
                                } else {
                                    str = "audio/ac3";
                                }
                                if (str != null) {
                                    int iN2 = oVar.n();
                                    int iJ3 = oVar.j();
                                    oVar.H(6);
                                    int iY = w.y(oVar.n());
                                    int iN3 = oVar.a() > 0 ? oVar.n() : i6;
                                    byte[] bArr = new byte[iN3];
                                    oVar.f(bArr, i6, iN3);
                                    C0135m c0135m = new C0135m();
                                    c0135m.m = C.m(str);
                                    c0135m.f4079B = iN2;
                                    c0135m.f4080C = iJ3;
                                    if ("audio/raw".equals(str) && iY != 0) {
                                        c0135m.f4081D = iY;
                                    }
                                    if ("audio/mp4a-latm".equals(str) && iN3 > 0) {
                                        c0135m.f4103p = I.n(bArr);
                                    }
                                    gVar = new g(new C0136n(c0135m));
                                } else {
                                    z.k(iN, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                k.w("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + w.C(i7));
                            }
                            gVar = dVar;
                            break;
                        } else {
                            oVar.H(i4);
                            int iJ4 = oVar.j();
                            int iJ5 = oVar.j();
                            oVar.H(i4);
                            int iJ6 = oVar.j();
                            switch (iJ6) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str2 = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str2 = "video/avc";
                                    break;
                                case 842289229:
                                    str2 = "video/mp42";
                                    break;
                                case 859066445:
                                    str2 = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str2 = "video/mjpeg";
                                    break;
                                default:
                                    str2 = null;
                                    break;
                            }
                            if (str2 != null) {
                                C0135m c0135m2 = new C0135m();
                                c0135m2.f4107t = iJ4;
                                c0135m2.f4108u = iJ5;
                                c0135m2.m = C.m(str2);
                                gVar = new g(new C0136n(c0135m2));
                            } else {
                                z.k(iJ6, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                gVar = dVar;
                            }
                        }
                        break;
                    case 1751742049:
                        int iJ7 = oVar.j();
                        oVar.H(8);
                        int iJ8 = oVar.j();
                        int iJ9 = oVar.j();
                        oVar.H(i4);
                        oVar.j();
                        oVar.H(12);
                        gVar = new c(iJ7, iJ8, iJ9);
                        break;
                    case 1752331379:
                        int iJ10 = oVar.j();
                        oVar.H(12);
                        oVar.j();
                        int iJ11 = oVar.j();
                        int iJ12 = oVar.j();
                        oVar.H(i4);
                        int iJ13 = oVar.j();
                        int iJ14 = oVar.j();
                        oVar.H(8);
                        dVar = new d(iJ10, iJ11, iJ12, iJ13, iJ14);
                        gVar = dVar;
                        break;
                    case 1852994675:
                        gVar = new h(oVar.s(oVar.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        gVar = dVar;
                        break;
                }
            } else {
                gVar = c(oVar.j(), oVar);
            }
            if (gVar != null) {
                if (gVar.a() == 1752331379) {
                    int i9 = ((d) gVar).f2461a;
                    if (i9 == 1935960438) {
                        i7 = 2;
                    } else if (i9 != 1935963489) {
                        if (i9 != 1937012852) {
                            k.w("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(i9));
                            i3 = -1;
                        } else {
                            i3 = 3;
                        }
                        i7 = i3;
                    } else {
                        i7 = 1;
                    }
                }
                int i10 = i8 + 1;
                int iE = S0.C.e(objArrCopyOf.length, i10);
                if (iE > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iE);
                }
                objArrCopyOf[i8] = gVar;
                i8 = i10;
            }
            oVar.G(iJ2);
            oVar.F(i5);
            i4 = 4;
            i6 = 0;
        }
        return new f(i2, I.h(i8, objArrCopyOf));
    }

    @Override // V.a
    public final int a() {
        return this.f2479b;
    }

    public final a b(Class cls) {
        G gListIterator = this.f2478a.listIterator(0);
        while (gListIterator.hasNext()) {
            a aVar = (a) gListIterator.next();
            if (aVar.getClass() == cls) {
                return aVar;
            }
        }
        return null;
    }
}
