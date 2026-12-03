package p035n0;

import B.z;
import S0.I;
import T.G;
import T.p;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.UUID;
import p012e1.b;
import p020h0.e;
import p020h0.i;
import p020h0.n;
import p037o.A;
import p037o.B;
import p044r.k;
import p044r.o;
import p046s.a;
import p046s.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f3901a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    public static byte[] a(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            byteBufferAllocate.putInt(0);
        } else {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    public static a b(B b2, String str) {
        int i2 = 0;
        while (true) {
            A[] aArr = b2.f3943j;
            if (i2 >= aArr.length) {
                return null;
            }
            A a2 = aArr[i2];
            if (a2 instanceof a) {
                a aVar = (a) a2;
                if (aVar.f4650j.equals(str)) {
                    return aVar;
                }
            }
            i2++;
        }
    }

    public static boolean c(int i2, boolean z2) {
        if ((i2 >>> 8) == 3368816) {
            return true;
        }
        if (i2 == 1751476579 && z2) {
            return true;
        }
        for (int i3 = 0; i3 < 29; i3++) {
            if (f3901a[i3] == i2) {
                return true;
            }
        }
        return false;
    }

    public static e d(int i2, o oVar) {
        int iH = oVar.h();
        if (oVar.h() == 1684108385) {
            oVar.H(8);
            String strQ = oVar.q(iH - 16);
            return new e("und", strQ, strQ);
        }
        k.w("MetadataUtil", "Failed to parse comment attribute: " + d.c(i2));
        return null;
    }

    public static p020h0.a e(o oVar) {
        String str;
        int iH = oVar.h();
        if (oVar.h() != 1684108385) {
            k.w("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iH2 = oVar.h();
        byte[] bArr = f.f3795a;
        int i2 = iH2 & 16777215;
        if (i2 == 13) {
            str = "image/jpeg";
        } else {
            str = i2 == 14 ? "image/png" : null;
        }
        if (str == null) {
            z.k(i2, "Unrecognized cover art flags: ", "MetadataUtil");
            return null;
        }
        oVar.H(4);
        int i3 = iH - 16;
        byte[] bArr2 = new byte[i3];
        oVar.f(bArr2, 0, i3);
        return new p020h0.a(str, null, 3, bArr2);
    }

    public static n f(int i2, String str, o oVar) {
        int iH = oVar.h();
        if (oVar.h() == 1684108385 && iH >= 22) {
            oVar.H(10);
            int iA = oVar.A();
            if (iA > 0) {
                String strH = z.h("", iA);
                int iA2 = oVar.A();
                if (iA2 > 0) {
                    strH = strH + "/" + iA2;
                }
                return new n(str, null, I.n(strH));
            }
        }
        k.w("MetadataUtil", "Failed to parse index/count attribute: " + d.c(i2));
        return null;
    }

    public static int g(o oVar) {
        int iH = oVar.h();
        if (oVar.h() == 1684108385) {
            oVar.H(8);
            int i2 = iH - 16;
            if (i2 == 1) {
                return oVar.u();
            }
            if (i2 == 2) {
                return oVar.A();
            }
            if (i2 == 3) {
                return oVar.x();
            }
            if (i2 == 4 && (oVar.e() & 128) == 0) {
                return oVar.y();
            }
        }
        k.w("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static i h(int i2, String str, o oVar, boolean z2, boolean z3) {
        int iG = g(oVar);
        if (z3) {
            iG = Math.min(1, iG);
        }
        if (iG >= 0) {
            return z2 ? new n(str, null, I.n(Integer.toString(iG))) : new e("und", str, Integer.toString(iG));
        }
        k.w("MetadataUtil", "Failed to parse uint8 attribute: " + d.c(i2));
        return null;
    }

    public static b i(byte[] bArr) {
        o oVar = new o(bArr);
        if (oVar.f4530c < 32) {
            return null;
        }
        oVar.G(0);
        int iA = oVar.a();
        int iH = oVar.h();
        if (iH != iA) {
            k.w("PsshAtomUtil", "Advertised atom size (" + iH + ") does not match buffer size: " + iA);
            return null;
        }
        int iH2 = oVar.h();
        if (iH2 != 1886614376) {
            z.k(iH2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int iC = f.c(oVar.h());
        if (iC > 1) {
            z.k(iC, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(oVar.o(), oVar.o());
        if (iC == 1) {
            int iY = oVar.y();
            UUID[] uuidArr = new UUID[iY];
            for (int i2 = 0; i2 < iY; i2++) {
                uuidArr[i2] = new UUID(oVar.o(), oVar.o());
            }
        }
        int iY2 = oVar.y();
        int iA2 = oVar.a();
        if (iY2 == iA2) {
            byte[] bArr2 = new byte[iY2];
            oVar.f(bArr2, 0, iY2);
            return new b(uuid, iC, bArr2);
        }
        k.w("PsshAtomUtil", "Atom data size (" + iY2 + ") does not match the bytes left: " + iA2);
        return null;
    }

    public static n j(int i2, String str, o oVar) {
        int iH = oVar.h();
        if (oVar.h() == 1684108385) {
            oVar.H(8);
            return new n(str, null, I.n(oVar.q(iH - 16)));
        }
        k.w("MetadataUtil", "Failed to parse text attribute: " + d.c(i2));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0077  */
    /* JADX WARN: Code duplicated, block: B:85:0x013d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0140  */
    /* JADX WARN: Code duplicated, block: B:89:0x0144 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0146  */
    /* JADX WARN: Code duplicated, block: B:92:0x0149  */
    /* JADX WARN: Code duplicated, block: B:94:0x014c A[RETURN] */
    public static G k(p pVar, boolean z2, boolean z3) {
        G g2;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        long length = pVar.getLength();
        long j2 = -1;
        long j3 = 4096;
        if (length != -1 && length <= 4096) {
            j3 = length;
        }
        int i5 = (int) j3;
        o oVar = new o(64);
        int i6 = 0;
        int i7 = 0;
        boolean z4 = false;
        while (true) {
            if (i7 < i5) {
                oVar.D(8);
                boolean z5 = true;
                if (pVar.x(oVar.f4528a, i6, 8, true)) {
                    long jW = oVar.w();
                    int iH = oVar.h();
                    if (jW == 1) {
                        j2 = j2;
                        pVar.B(oVar.f4528a, 8, 8);
                        i3 = 16;
                        oVar.F(16);
                        jW = oVar.o();
                        i7 = i7;
                    } else {
                        j2 = j2;
                        if (jW == 0) {
                            long length2 = pVar.getLength();
                            if (length2 != j2) {
                                jW = (length2 - pVar.z()) + ((long) 8);
                            }
                        }
                        i3 = 8;
                    }
                    long j4 = jW;
                    long j5 = i3;
                    if (j4 < j5) {
                        return new l();
                    }
                    int i8 = i7 + i3;
                    g2 = null;
                    if (iH == 1836019574) {
                        i5 += (int) j4;
                        if (length != -1 && i5 > length) {
                            i5 = (int) length;
                        }
                        i7 = i8;
                        i6 = 0;
                    } else if (iH == 1836019558 || iH == 1836475768) {
                        i2 = 1;
                    } else {
                        if (iH == 1835295092) {
                            z4 = true;
                        }
                        long j6 = length;
                        if ((((long) i8) + j4) - j5 >= i5) {
                            i2 = 0;
                        } else {
                            int i9 = (int) (j4 - j5);
                            i7 = i8 + i9;
                            if (iH != 1718909296) {
                                i4 = 0;
                                if (i9 != 0) {
                                    pVar.C(i9);
                                }
                            } else {
                                if (i9 < 8) {
                                    return new l();
                                }
                                oVar.D(i9);
                                i4 = 0;
                                pVar.B(oVar.f4528a, 0, i9);
                                if (c(oVar.h(), z3)) {
                                    z4 = true;
                                }
                                oVar.H(4);
                                int iA = oVar.a() / 4;
                                if (!z4 && iA > 0) {
                                    iArr = new int[iA];
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 >= iA) {
                                            z5 = z4;
                                            break;
                                        }
                                        int iH2 = oVar.h();
                                        iArr[i10] = iH2;
                                        if (c(iH2, z3)) {
                                            break;
                                        }
                                        i10++;
                                    }
                                } else {
                                    z5 = z4;
                                    iArr = null;
                                }
                                if (!z5) {
                                    l lVar = new l();
                                    if (iArr == null) {
                                        int i11 = V0.a.f2482l;
                                        return lVar;
                                    }
                                    int i12 = V0.a.f2482l;
                                    if (iArr.length == 0) {
                                        return lVar;
                                    }
                                    new V0.a(Arrays.copyOf(iArr, iArr.length));
                                    return lVar;
                                }
                                z4 = z5;
                            }
                            i6 = i4;
                            length = j6;
                        }
                    }
                }
                if (!z4) {
                    return l.f3857c;
                }
                if (z2 != i2) {
                    return i2 != 0 ? l.f3855a : l.f3856b;
                }
                return g2;
            }
            g2 = null;
            i2 = i6;
            if (!z4) {
                return l.f3857c;
            }
            if (z2 != i2) {
                if (i2 != 0) {
                }
            }
            return g2;
        }
    }
}
