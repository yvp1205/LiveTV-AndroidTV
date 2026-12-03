package p020h0;

import B.z;
import S0.F;
import S0.I;
import S0.Z;
import T.K;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import p000a.a;
import p037o.B;
import p037o.C;
import p044r.k;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class h extends a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final A0.a f2979p = new A0.a(18);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final A0.a f2980o;

    public h(A0.a aVar) {
        this.f2980o = aVar;
    }

    public static a Z(o oVar, int i2, int i3) {
        int iR0;
        String strConcat;
        int iU = oVar.u();
        Charset charsetO0 = o0(iU);
        int i4 = i2 - 1;
        byte[] bArr = new byte[i4];
        oVar.f(bArr, 0, i4);
        if (i3 == 2) {
            strConcat = "image/" + a.S(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(strConcat)) {
                strConcat = "image/jpeg";
            }
            iR0 = 2;
        } else {
            iR0 = r0(bArr, 0);
            String strS = a.S(new String(bArr, 0, iR0, StandardCharsets.ISO_8859_1));
            strConcat = strS.indexOf(47) == -1 ? "image/".concat(strS) : strS;
        }
        int i5 = bArr[iR0 + 1] & 255;
        int i6 = iR0 + 2;
        int iQ0 = q0(bArr, i6, iU);
        String str = new String(bArr, i6, iQ0 - i6, charsetO0);
        int iN0 = n0(iU) + iQ0;
        return new a(strConcat, str, i5, i4 <= iN0 ? w.f4548f : Arrays.copyOfRange(bArr, iN0, i4));
    }

    public static c a0(o oVar, int i2, int i3, boolean z2, int i4, A0.a aVar) throws Throwable {
        int i5 = oVar.f4529b;
        int iR0 = r0(oVar.f4528a, i5);
        String str = new String(oVar.f4528a, i5, iR0 - i5, StandardCharsets.ISO_8859_1);
        oVar.G(iR0 + 1);
        int iH = oVar.h();
        int iH2 = oVar.h();
        long jW = oVar.w();
        if (jW == 4294967295L) {
            jW = -1;
        }
        long jW2 = oVar.w();
        long j2 = jW2 == 4294967295L ? -1L : jW2;
        ArrayList arrayList = new ArrayList();
        int i6 = i5 + i2;
        while (oVar.f4529b < i6) {
            i iVarD0 = d0(i3, oVar, z2, i4, aVar);
            if (iVarD0 != null) {
                arrayList.add(iVarD0);
            }
        }
        return new c(str, iH, iH2, jW, j2, (i[]) arrayList.toArray(new i[0]));
    }

    public static d b0(o oVar, int i2, int i3, boolean z2, int i4, A0.a aVar) throws Throwable {
        int i5 = oVar.f4529b;
        int iR0 = r0(oVar.f4528a, i5);
        String str = new String(oVar.f4528a, i5, iR0 - i5, StandardCharsets.ISO_8859_1);
        oVar.G(iR0 + 1);
        int iU = oVar.u();
        boolean z3 = (iU & 2) != 0;
        boolean z4 = (iU & 1) != 0;
        int iU2 = oVar.u();
        String[] strArr = new String[iU2];
        for (int i6 = 0; i6 < iU2; i6++) {
            int i7 = oVar.f4529b;
            int iR1 = r0(oVar.f4528a, i7);
            strArr[i6] = new String(oVar.f4528a, i7, iR1 - i7, StandardCharsets.ISO_8859_1);
            oVar.G(iR1 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i8 = i5 + i2;
        while (oVar.f4529b < i8) {
            i iVarD0 = d0(i3, oVar, z2, i4, aVar);
            if (iVarD0 != null) {
                arrayList.add(iVarD0);
            }
        }
        return new d(str, z3, z4, strArr, (i[]) arrayList.toArray(new i[0]));
    }

    public static e c0(int i2, o oVar) {
        if (i2 < 4) {
            return null;
        }
        int iU = oVar.u();
        Charset charsetO0 = o0(iU);
        byte[] bArr = new byte[3];
        oVar.f(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i3 = i2 - 4;
        byte[] bArr2 = new byte[i3];
        oVar.f(bArr2, 0, i3);
        int iQ0 = q0(bArr2, 0, iU);
        String str2 = new String(bArr2, 0, iQ0, charsetO0);
        int iN0 = n0(iU) + iQ0;
        return new e(str, str2, h0(bArr2, iN0, q0(bArr2, iN0, iU), charsetO0));
    }

    /* JADX WARN: Code duplicated, block: B:153:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:161:0x01ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:177:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:183:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:185:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:191:0x020c A[Catch: all -> 0x012c, Exception -> 0x012f, OutOfMemoryError -> 0x0132, TRY_LEAVE, TryCatch #3 {Exception -> 0x012f, OutOfMemoryError -> 0x0132, all -> 0x012c, blocks: (B:107:0x0126, B:115:0x0137, B:122:0x014d, B:124:0x0155, B:132:0x016f, B:141:0x0187, B:152:0x01a2, B:159:0x01b4, B:182:0x01f2, B:190:0x0207, B:191:0x020c), top: B:205:0x011c }] */
    /* JADX WARN: Code duplicated, block: B:198:0x022e  */
    /* JADX WARN: Instruction removed from duplicated block: B:198:0x022e, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Throwable] */
    public static i d0(int i2, o oVar, boolean z2, int i3, A0.a aVar) throws Throwable {
        int iY;
        i iVar;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        Object obj;
        i iVar2;
        ?? r2;
        i bVar;
        boolean z8;
        int i4 = i2;
        o oVar2 = oVar;
        int iU = oVar2.u();
        int iU2 = oVar2.u();
        int iU3 = oVar2.u();
        int iU4 = i4 >= 3 ? oVar2.u() : 0;
        if (i4 == 4) {
            iY = oVar2.y();
            if (!z2) {
                iY = (((iY >> 24) & 255) << 21) | (iY & 255) | (((iY >> 8) & 255) << 7) | (((iY >> 16) & 255) << 14);
            }
        } else {
            iY = i4 == 3 ? oVar2.y() : oVar2.x();
        }
        int iA = i4 >= 3 ? oVar2.A() : 0;
        if (iU == 0 && iU2 == 0 && iU3 == 0 && iU4 == 0 && iY == 0 && iA == 0) {
            oVar2.G(oVar2.f4530c);
            return null;
        }
        int i5 = oVar2.f4529b + iY;
        if (i5 > oVar2.f4530c) {
            k.w("Id3Decoder", "Frame size exceeds remaining tag data");
            oVar2.G(oVar2.f4530c);
            return null;
        }
        if (aVar != null) {
            switch (aVar.f10j) {
                case 18:
                    iVar = null;
                    break;
                default:
                    iVar = null;
                    z8 = (iU == 67 && iU2 == 79 && iU3 == 77 && (iU4 == 77 || i4 == 2)) || (iU == 77 && iU2 == 76 && iU3 == 76 && (iU4 == 84 || i4 == 2));
                    break;
            }
            if (!z8) {
                oVar2.G(i5);
                return iVar;
            }
        } else {
            iVar = null;
        }
        if (i4 == 3) {
            z3 = (iA & 128) != 0;
            z6 = (iA & 64) != 0;
            z7 = false;
            z5 = (iA & 32) != 0;
            z4 = z3;
        } else if (i4 == 4) {
            boolean z9 = (iA & 64) != 0;
            boolean z10 = (iA & 8) != 0;
            z6 = (iA & 4) != 0;
            z7 = (iA & 2) != 0;
            z4 = (iA & 1) != 0;
            boolean z11 = z10;
            z5 = z9;
            z3 = z11;
        } else {
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
        }
        if (z3 || z6) {
            k.w("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            oVar2.G(i5);
            return iVar;
        }
        if (z5) {
            iY--;
            oVar2.H(1);
        }
        if (z4) {
            iY -= 4;
            oVar2.H(4);
        }
        if (z7) {
            iY = s0(iY, oVar2);
        }
        int i6 = iY;
        try {
            if (iU == 84 && iU2 == 88 && iU3 == 88 && (i4 == 2 || iU4 == 88)) {
                bVar = k0(i6, oVar2);
            } else if (iU == 84) {
                bVar = i0(i6, p0(i4, iU, iU2, iU3, iU4), oVar2);
            } else if (iU == 87 && iU2 == 88 && iU3 == 88 && (i4 == 2 || iU4 == 88)) {
                bVar = m0(i6, oVar2);
            } else if (iU == 87) {
                bVar = l0(i6, p0(i4, iU, iU2, iU3, iU4), oVar2);
            } else if (iU == 80 && iU2 == 82 && iU3 == 73 && iU4 == 86) {
                bVar = g0(i6, oVar2);
            } else {
                if (iU != 71 || iU2 != 69 || iU3 != 79 || (iU4 != 66 && i4 != 2)) {
                    if (i4 == 2) {
                        if (iU == 80 && iU2 == 73 && iU3 == 67) {
                            bVar = Z(oVar2, i6, i4);
                        } else if (iU != 67 && iU2 == 79 && iU3 == 77 && (iU4 == 77 || i4 == 2)) {
                            bVar = c0(i6, oVar2);
                        } else if (iU != 67 && iU2 == 72 && iU3 == 65 && iU4 == 80) {
                            try {
                                bVar = a0(oVar2, i6, i4, z2, i3, aVar);
                                i4 = i2;
                                oVar2 = oVar;
                            } catch (Exception e2) {
                                e = e2;
                                i4 = i2;
                                oVar2 = oVar;
                                obj = e;
                                oVar2.G(i5);
                                iVar2 = iVar;
                                r2 = obj;
                            } catch (OutOfMemoryError e3) {
                                e = e3;
                                i4 = i2;
                                oVar2 = oVar;
                                obj = e;
                                oVar2.G(i5);
                                iVar2 = iVar;
                                r2 = obj;
                            } catch (Throwable th) {
                                th = th;
                                oVar2 = oVar;
                                oVar2.G(i5);
                                throw th;
                            }
                        } else if (iU != 67 && iU2 == 84 && iU3 == 79 && iU4 == 67) {
                            i4 = i2;
                            oVar2 = oVar;
                            bVar = b0(oVar2, i6, i4, z2, i3, aVar);
                        } else {
                            i4 = i2;
                            oVar2 = oVar;
                            if (iU != 77 && iU2 == 76 && iU3 == 76 && iU4 == 84) {
                                bVar = f0(i6, oVar2);
                            } else {
                                String strP0 = p0(i4, iU, iU2, iU3, iU4);
                                byte[] bArr = new byte[i6];
                                oVar2.f(bArr, 0, i6);
                                bVar = new b(strP0, bArr);
                            }
                        }
                        oVar2.G(i5);
                        iVar2 = bVar;
                        r2 = iVar;
                    } else if (iU == 65 && iU2 == 80 && iU3 == 73 && iU4 == 67) {
                        bVar = Z(oVar2, i6, i4);
                    } else {
                        if (iU != 67) {
                            if (iU != 67) {
                            }
                            if (iU != 67) {
                                i4 = i2;
                                oVar2 = oVar;
                                if (iU != 77) {
                                    String strP1 = p0(i4, iU, iU2, iU3, iU4);
                                    byte[] bArr2 = new byte[i6];
                                    oVar2.f(bArr2, 0, i6);
                                    bVar = new b(strP1, bArr2);
                                } else {
                                    String strP2 = p0(i4, iU, iU2, iU3, iU4);
                                    byte[] bArr3 = new byte[i6];
                                    oVar2.f(bArr3, 0, i6);
                                    bVar = new b(strP2, bArr3);
                                }
                            } else {
                                i4 = i2;
                                oVar2 = oVar;
                                if (iU != 77) {
                                    String strP3 = p0(i4, iU, iU2, iU3, iU4);
                                    byte[] bArr4 = new byte[i6];
                                    oVar2.f(bArr4, 0, i6);
                                    bVar = new b(strP3, bArr4);
                                } else {
                                    String strP4 = p0(i4, iU, iU2, iU3, iU4);
                                    byte[] bArr5 = new byte[i6];
                                    oVar2.f(bArr5, 0, i6);
                                    bVar = new b(strP4, bArr5);
                                }
                            }
                        } else {
                            if (iU != 67) {
                            }
                            if (iU != 67) {
                                i4 = i2;
                                oVar2 = oVar;
                                if (iU != 77) {
                                    String strP5 = p0(i4, iU, iU2, iU3, iU4);
                                    byte[] bArr6 = new byte[i6];
                                    oVar2.f(bArr6, 0, i6);
                                    bVar = new b(strP5, bArr6);
                                } else {
                                    String strP6 = p0(i4, iU, iU2, iU3, iU4);
                                    byte[] bArr7 = new byte[i6];
                                    oVar2.f(bArr7, 0, i6);
                                    bVar = new b(strP6, bArr7);
                                }
                            } else {
                                i4 = i2;
                                oVar2 = oVar;
                                if (iU != 77) {
                                    String strP7 = p0(i4, iU, iU2, iU3, iU4);
                                    byte[] bArr8 = new byte[i6];
                                    oVar2.f(bArr8, 0, i6);
                                    bVar = new b(strP7, bArr8);
                                } else {
                                    String strP8 = p0(i4, iU, iU2, iU3, iU4);
                                    byte[] bArr9 = new byte[i6];
                                    oVar2.f(bArr9, 0, i6);
                                    bVar = new b(strP8, bArr9);
                                }
                            }
                        }
                        oVar2.G(i5);
                        iVar2 = bVar;
                        r2 = iVar;
                    }
                    if (iVar2 == null) {
                        k.x("Id3Decoder", "Failed to decode frame: id=" + p0(i4, iU, iU2, iU3, iU4) + ", frameSize=" + i6, r2);
                    }
                    return iVar2;
                }
                bVar = e0(i6, oVar2);
            }
            oVar2.G(i5);
            iVar2 = bVar;
            r2 = iVar;
        } catch (Exception e4) {
            obj = e4;
        } catch (OutOfMemoryError e5) {
            obj = e5;
        } catch (Throwable th2) {
            th = th2;
        }
        if (iVar2 == null) {
            k.x("Id3Decoder", "Failed to decode frame: id=" + p0(i4, iU, iU2, iU3, iU4) + ", frameSize=" + i6, r2);
        }
        return iVar2;
    }

    public static f e0(int i2, o oVar) {
        int iU = oVar.u();
        Charset charsetO0 = o0(iU);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        oVar.f(bArr, 0, i3);
        int iR0 = r0(bArr, 0);
        String strM = C.m(new String(bArr, 0, iR0, StandardCharsets.ISO_8859_1));
        int i4 = iR0 + 1;
        int iQ0 = q0(bArr, i4, iU);
        String strH0 = h0(bArr, i4, iQ0, charsetO0);
        int iN0 = n0(iU) + iQ0;
        int iQ1 = q0(bArr, iN0, iU);
        String strH1 = h0(bArr, iN0, iQ1, charsetO0);
        int iN1 = n0(iU) + iQ1;
        return new f(strM, strH0, strH1, i3 <= iN1 ? w.f4548f : Arrays.copyOfRange(bArr, iN1, i3));
    }

    public static l f0(int i2, o oVar) {
        int iA = oVar.A();
        int iX = oVar.x();
        int iX2 = oVar.x();
        int iU = oVar.u();
        int iU2 = oVar.u();
        K k2 = new K();
        k2.o(oVar);
        int i3 = ((i2 - 10) * 8) / (iU + iU2);
        int[] iArr = new int[i3];
        int[] iArr2 = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = k2.i(iU);
            int i6 = k2.i(iU2);
            iArr[i4] = i5;
            iArr2[i4] = i6;
        }
        return new l(iA, iX, iX2, iArr, iArr2);
    }

    public static m g0(int i2, o oVar) {
        byte[] bArr = new byte[i2];
        oVar.f(bArr, 0, i2);
        int iR0 = r0(bArr, 0);
        String str = new String(bArr, 0, iR0, StandardCharsets.ISO_8859_1);
        int i3 = iR0 + 1;
        return new m(str, i2 <= i3 ? w.f4548f : Arrays.copyOfRange(bArr, i3, i2));
    }

    public static String h0(byte[] bArr, int i2, int i3, Charset charset) {
        return (i3 <= i2 || i3 > bArr.length) ? "" : new String(bArr, i2, i3 - i2, charset);
    }

    public static n i0(int i2, String str, o oVar) {
        if (i2 < 1) {
            return null;
        }
        int iU = oVar.u();
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        oVar.f(bArr, 0, i3);
        return new n(str, null, j0(bArr, iU, 0));
    }

    public static Z j0(byte[] bArr, int i2, int i3) {
        if (i3 >= bArr.length) {
            return I.n("");
        }
        F fI = I.i();
        int iQ0 = q0(bArr, i3, i2);
        while (i3 < iQ0) {
            fI.a(new String(bArr, i3, iQ0 - i3, o0(i2)));
            i3 = n0(i2) + iQ0;
            iQ0 = q0(bArr, i3, i2);
        }
        Z zF = fI.f();
        return zF.isEmpty() ? I.n("") : zF;
    }

    public static n k0(int i2, o oVar) {
        if (i2 < 1) {
            return null;
        }
        int iU = oVar.u();
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        oVar.f(bArr, 0, i3);
        int iQ0 = q0(bArr, 0, iU);
        return new n("TXXX", new String(bArr, 0, iQ0, o0(iU)), j0(bArr, iU, n0(iU) + iQ0));
    }

    public static o l0(int i2, String str, o oVar) {
        byte[] bArr = new byte[i2];
        oVar.f(bArr, 0, i2);
        return new o(str, null, new String(bArr, 0, r0(bArr, 0), StandardCharsets.ISO_8859_1));
    }

    public static o m0(int i2, o oVar) {
        if (i2 < 1) {
            return null;
        }
        int iU = oVar.u();
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        oVar.f(bArr, 0, i3);
        int iQ0 = q0(bArr, 0, iU);
        String str = new String(bArr, 0, iQ0, o0(iU));
        int iN0 = n0(iU) + iQ0;
        return new o("WXXX", str, h0(bArr, iN0, r0(bArr, iN0), StandardCharsets.ISO_8859_1));
    }

    public static int n0(int i2) {
        return (i2 == 0 || i2 == 3) ? 1 : 2;
    }

    public static Charset o0(int i2) {
        if (i2 == 1) {
            return StandardCharsets.UTF_16;
        }
        if (i2 != 2) {
            return i2 != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8;
        }
        return StandardCharsets.UTF_16BE;
    }

    public static String p0(int i2, int i3, int i4, int i5, int i6) {
        return i2 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6));
    }

    public static int q0(byte[] bArr, int i2, int i3) {
        int iR0 = r0(bArr, i2);
        if (i3 == 0 || i3 == 3) {
            return iR0;
        }
        while (iR0 < bArr.length - 1) {
            if ((iR0 - i2) % 2 == 0 && bArr[iR0 + 1] == 0) {
                return iR0;
            }
            iR0 = r0(bArr, iR0 + 1);
        }
        return bArr.length;
    }

    public static int r0(byte[] bArr, int i2) {
        while (i2 < bArr.length) {
            if (bArr[i2] == 0) {
                return i2;
            }
            i2++;
        }
        return bArr.length;
    }

    public static int s0(int i2, o oVar) {
        byte[] bArr = oVar.f4528a;
        int i3 = oVar.f4529b;
        int i4 = i3;
        while (true) {
            int i5 = i4 + 1;
            if (i5 >= i3 + i2) {
                return i2;
            }
            if ((bArr[i4] & 255) == 255 && bArr[i5] == 0) {
                System.arraycopy(bArr, i4 + 2, bArr, i5, (i2 - (i4 - i3)) - 2);
                i2--;
            }
            i4 = i5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007a A[PHI: r3
  0x007a: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0087, B:33:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    public static boolean t0(o oVar, int i2, int i3, boolean z2) {
        int iX;
        long jX;
        int iA;
        int i4;
        int i5 = oVar.f4529b;
        while (true) {
            try {
                boolean z3 = true;
                if (oVar.a() < i3) {
                    oVar.G(i5);
                    return true;
                }
                if (i2 >= 3) {
                    iX = oVar.h();
                    jX = oVar.w();
                    iA = oVar.A();
                } else {
                    iX = oVar.x();
                    jX = oVar.x();
                    iA = 0;
                }
                if (iX == 0 && jX == 0 && iA == 0) {
                    oVar.G(i5);
                    return true;
                }
                if (i2 == 4 && !z2) {
                    if ((8421504 & jX) != 0) {
                        oVar.G(i5);
                        return false;
                    }
                    jX = (((jX >> 24) & 255) << 21) | (jX & 255) | (((jX >> 8) & 255) << 7) | (((jX >> 16) & 255) << 14);
                }
                if (i2 == 4) {
                    i4 = (iA & 64) != 0 ? 1 : 0;
                    if ((iA & 1) == 0) {
                        z3 = false;
                    }
                } else if (i2 == 3) {
                    i4 = (iA & 32) != 0 ? 1 : 0;
                    if ((iA & 128) == 0) {
                        z3 = false;
                    }
                } else {
                    i4 = 0;
                    z3 = false;
                }
                if (z3) {
                    i4 += 4;
                }
                if (jX < i4) {
                    oVar.G(i5);
                    return false;
                }
                if (oVar.a() < jX) {
                    oVar.G(i5);
                    return false;
                }
                oVar.H((int) jX);
            } catch (Throwable th) {
                oVar.G(i5);
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008c  */
    /* JADX WARN: Code duplicated, block: B:34:0x009b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x009c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c7 A[SYNTHETIC] */
    public final B Y(byte[] bArr, int i2) {
        boolean z2;
        g gVar;
        int i3;
        int i4;
        int iS0;
        i iVarD0;
        ArrayList arrayList = new ArrayList();
        o oVar = new o(bArr, i2);
        boolean z3 = false;
        if (oVar.a() < 10) {
            k.w("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int iX = oVar.x();
            if (iX == 4801587) {
                int iU = oVar.u();
                oVar.H(1);
                int iU2 = oVar.u();
                int iT = oVar.t();
                if (iU != 2) {
                    if (iU == 3) {
                        if ((iU2 & 64) != 0) {
                            int iH = oVar.h();
                            oVar.H(iH);
                            iT -= iH + 4;
                        }
                    } else if (iU == 4) {
                        if ((iU2 & 64) != 0) {
                            int iT2 = oVar.t();
                            oVar.H(iT2 - 4);
                            iT -= iT2;
                        }
                        if ((iU2 & 16) != 0) {
                            iT -= 10;
                        }
                    } else {
                        z.k(iU, "Skipped ID3 tag with unsupported majorVersion=", "Id3Decoder");
                    }
                    if (iU < 4) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    gVar = new g(iU, iT, z2);
                } else if ((iU2 & 64) != 0) {
                    k.w("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                } else {
                    if (iU < 4 || (iU2 & 128) == 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    gVar = new g(iU, iT, z2);
                }
                if (gVar == null) {
                    return null;
                }
                i3 = gVar.f2976a;
                int i5 = oVar.f4529b;
                i4 = i3 == 2 ? 6 : 10;
                iS0 = gVar.f2978c;
                if (gVar.f2977b) {
                    iS0 = s0(iS0, oVar);
                }
                oVar.F(i5 + iS0);
                if (!t0(oVar, i3, i4, false)) {
                    if (i3 == 4 || !t0(oVar, 4, i4, true)) {
                        z.k(i3, "Failed to validate ID3 tag with majorVersion=", "Id3Decoder");
                        return null;
                    }
                    z3 = true;
                }
                while (oVar.a() >= i4) {
                    iVarD0 = d0(i3, oVar, z3, i4, this.f2980o);
                    if (iVarD0 != null) {
                        arrayList.add(iVarD0);
                    }
                }
                return new B(arrayList);
            }
            k.w("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(iX))));
        }
        gVar = null;
        if (gVar == null) {
            return null;
        }
        i3 = gVar.f2976a;
        int i6 = oVar.f4529b;
        if (i3 == 2) {
        }
        iS0 = gVar.f2978c;
        if (gVar.f2977b) {
            iS0 = s0(iS0, oVar);
        }
        oVar.F(i6 + iS0);
        if (!t0(oVar, i3, i4, false)) {
            if (i3 == 4) {
            }
            z.k(i3, "Failed to validate ID3 tag with majorVersion=", "Id3Decoder");
            return null;
        }
        while (oVar.a() >= i4) {
            iVarD0 = d0(i3, oVar, z3, i4, this.f2980o);
            if (iVarD0 != null) {
                arrayList.add(iVarD0);
            }
        }
        return new B(arrayList);
    }

    @Override // p000a.a
    public final B p(p006c0.a aVar, ByteBuffer byteBuffer) {
        return Y(byteBuffer.array(), byteBuffer.limit());
    }
}
