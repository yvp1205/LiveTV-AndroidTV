package p032m0;

import T.A;
import T.AbstractC0099b;
import T.I;
import T.n;
import T.o;
import T.p;
import T.q;
import T.s;
import T.w;
import T.y;
import java.io.EOFException;
import java.math.RoundingMode;
import p000a.a;
import p020h0.h;
import p020h0.l;
import p037o.B;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public final class d implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p044r.o f3689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A f3690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f3691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y f3692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f3693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q f3694g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public I f3695h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public I f3696i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3697j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public B f3698k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f3699l;
    public long m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f3700n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f3701o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3702p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public f f3703q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3704r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3705s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f3706t;

    public d(int i2) {
        this(-9223372036854775807L);
    }

    @Override // T.o
    public final void a(long j2, long j3) {
        this.f3697j = 0;
        this.f3699l = -9223372036854775807L;
        this.m = 0L;
        this.f3702p = 0;
        this.f3706t = j3;
        f fVar = this.f3703q;
        if (fVar instanceof b) {
            ((b) fVar).getClass();
            throw null;
        }
    }

    public final void b() {
        f fVar = this.f3703q;
        if ((fVar instanceof a) && ((a) fVar).f()) {
            long j2 = this.f3701o;
            if (j2 == -1 || j2 == this.f3703q.d()) {
                return;
            }
            a aVar = (a) this.f3703q;
            this.f3703q = new a(this.f3701o, aVar.f3680h, aVar.f3681i, aVar.f3682j, aVar.f3683k);
            q qVar = this.f3694g;
            qVar.getClass();
            qVar.s(this.f3703q);
        }
    }

    @Override // T.o
    public final void c(q qVar) {
        this.f3694g = qVar;
        I iE = qVar.E(0, 1);
        this.f3695h = iE;
        this.f3696i = iE;
        this.f3694g.k();
    }

    public final boolean d(p pVar) {
        f fVar = this.f3703q;
        if (fVar != null) {
            long jD = fVar.d();
            if (jD == -1 || pVar.z() <= jD - 4) {
            }
            return true;
        }
        try {
            return !pVar.x(this.f3689b.f4528a, 0, 4, true);
        } catch (EOFException unused) {
        }
    }

    public final boolean f(p pVar, boolean z2) throws EOFException {
        int iZ;
        int i2;
        int iJ;
        int i3 = z2 ? 32768 : 131072;
        pVar.o();
        if (pVar.getPosition() == 0) {
            p044r.o oVar = this.f3692e.f2415j;
            int i4 = 0;
            B bY = null;
            while (true) {
                try {
                    pVar.B(oVar.f4528a, 0, 10);
                    oVar.G(0);
                    if (oVar.x() != 4801587) {
                        break;
                    }
                    oVar.H(3);
                    int iT = oVar.t();
                    int i5 = iT + 10;
                    if (bY == null) {
                        byte[] bArr = new byte[i5];
                        System.arraycopy(oVar.f4528a, 0, bArr, 0, 10);
                        pVar.B(bArr, 10, iT);
                        bY = new h(null).Y(bArr, i5);
                    } else {
                        pVar.C(iT);
                    }
                    i4 += i5;
                } catch (EOFException unused) {
                }
            }
            pVar.o();
            pVar.C(i4);
            this.f3698k = bY;
            if (bY != null) {
                this.f3691d.b(bY);
            }
            iZ = (int) pVar.z();
            if (!z2) {
                pVar.q(iZ);
            }
            i2 = 0;
        } else {
            iZ = 0;
            i2 = 0;
        }
        int i6 = i2;
        int i7 = i6;
        while (true) {
            if (d(pVar)) {
                if (i6 > 0) {
                    break;
                }
                b();
                throw new EOFException();
            }
            p044r.o oVar2 = this.f3689b;
            oVar2.G(0);
            int iH = oVar2.h();
            if ((i2 == 0 || ((-128000) & iH) == (((long) i2) & (-128000))) && (iJ = AbstractC0099b.j(iH)) != -1) {
                i6++;
                if (i6 != 1) {
                    if (i6 == 4) {
                        break;
                    }
                } else {
                    this.f3690c.a(iH);
                    i2 = iH;
                }
                pVar.C(iJ - 4);
            } else {
                int i8 = i7 + 1;
                if (i7 == i3) {
                    if (z2) {
                        return false;
                    }
                    b();
                    throw new EOFException();
                }
                if (z2) {
                    pVar.o();
                    pVar.C(iZ + i8);
                } else {
                    pVar.q(1);
                }
                i6 = 0;
                i7 = i8;
                i2 = 0;
            }
        }
        if (z2) {
            pVar.q(iZ + i7);
        } else {
            pVar.o();
        }
        this.f3697j = i2;
        return true;
    }

    @Override // T.o
    public final boolean g(p pVar) {
        return f(pVar, true);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x024c  */
    /* JADX WARN: Code duplicated, block: B:113:0x025b  */
    /* JADX WARN: Code duplicated, block: B:119:0x026e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0274  */
    /* JADX WARN: Code duplicated, block: B:123:0x0278  */
    /* JADX WARN: Code duplicated, block: B:126:0x027e  */
    /* JADX WARN: Code duplicated, block: B:129:0x029e  */
    /* JADX WARN: Code duplicated, block: B:135:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:139:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:141:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:143:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:145:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:15:0x0048  */
    /* JADX WARN: Code duplicated, block: B:215:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:216:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:219:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:26:0x0074  */
    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0083  */
    /* JADX WARN: Code duplicated, block: B:31:0x0085  */
    /* JADX WARN: Code duplicated, block: B:72:0x0195  */
    /* JADX WARN: Code duplicated, block: B:74:0x019d  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:84:0x01bc A[LOOP:4: B:83:0x01ba->B:84:0x01bc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:86:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:89:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:92:0x01db  */
    /* JADX WARN: Code duplicated, block: B:93:0x01eb  */
    @Override // T.o
    public final int i(p pVar, s sVar) throws Throwable {
        Throwable th;
        int i2;
        int i3;
        long j2;
        long j3;
        int iB;
        int i4;
        int i5;
        int iH;
        int iH2;
        int iY;
        long jW;
        long[] jArr;
        int i6;
        int i7;
        long j4;
        int i8;
        int i9;
        long position;
        int i10;
        long length;
        long jP;
        long j5;
        f aVar;
        long jP2;
        long[] jArr2;
        int i11;
        c cVar;
        f aVar2;
        long J2;
        int iU;
        k.h(this.f3695h);
        int i12 = p044r.w.f4543a;
        int i13 = this.f3697j;
        A a2 = this.f3690c;
        if (i13 == 0) {
            try {
                f(pVar, false);
            } catch (EOFException unused) {
                th = null;
                i2 = -1;
                i3 = -1;
                j2 = 1000000;
            }
        }
        f fVar = this.f3703q;
        p044r.o oVar = this.f3689b;
        if (fVar == null) {
            p044r.o oVar2 = new p044r.o(a2.f2259b);
            j2 = 1000000;
            pVar.B(oVar2.f4528a, 0, a2.f2259b);
            if ((a2.f2258a & 1) != 0) {
                if (a2.f2262e != 1) {
                    i5 = 36;
                } else {
                    i5 = 21;
                }
            } else if (a2.f2262e != 1) {
                i5 = 21;
            } else {
                i5 = 13;
            }
            th = null;
            j3 = 0;
            if (oVar2.f4530c >= i5 + 4) {
                oVar2.G(i5);
                iH = oVar2.h();
                if (iH != 1483304551 && iH != 1231971951) {
                    if (oVar2.f4530c >= 40) {
                        oVar2.G(36);
                        if (oVar2.h() == 1447187017) {
                            iH = 1447187017;
                        } else {
                            iH = 0;
                        }
                    } else {
                        iH = 0;
                    }
                }
            } else if (oVar2.f4530c >= 40) {
                oVar2.G(36);
                if (oVar2.h() == 1447187017) {
                    iH = 1447187017;
                } else {
                    iH = 0;
                }
            } else {
                iH = 0;
            }
            w wVar = this.f3691d;
            if (iH == 1231971951) {
                iH2 = oVar2.h();
                if ((iH2 & 1) != 0) {
                    iY = oVar2.y();
                } else {
                    iY = -1;
                }
                if ((iH2 & 2) != 0) {
                    jW = oVar2.w();
                } else {
                    jW = -1;
                }
                if ((iH2 & 4) == 4) {
                    jArr2 = new long[100];
                    for (i11 = 0; i11 < 100; i11++) {
                        jArr2[i11] = oVar2.u();
                    }
                    jArr = jArr2;
                } else {
                    jArr = null;
                }
                if ((iH2 & 8) != 0) {
                    oVar2.H(4);
                }
                if (oVar2.a() >= 24) {
                    oVar2.H(21);
                    int iX = oVar2.x();
                    i7 = (16773120 & iX) >> 12;
                    i6 = iX & 4095;
                } else {
                    i6 = -1;
                    i7 = -1;
                }
                j4 = iY;
                i8 = a2.f2259b;
                int i14 = a2.f2260c;
                i9 = a2.f2263f;
                int i15 = a2.f2264g;
                if ((wVar.f2401a != -1 || wVar.f2402b == -1) && i7 != -1 && i6 != -1) {
                    wVar.f2401a = i7;
                    wVar.f2402b = i6;
                }
                position = pVar.getPosition();
                if (pVar.getLength() != -1 || jW == -1) {
                    i10 = i9;
                } else {
                    i10 = i9;
                    long j6 = position + jW;
                    if (pVar.getLength() != j6) {
                        k.o("Mp3Extractor", "Data size mismatch between stream (" + pVar.getLength() + ") and Xing frame (" + j6 + "), using Xing value.");
                    }
                }
                pVar.q(a2.f2259b);
                if (iH == 1483304551) {
                    if (j4 != -1 || j4 == 0) {
                        jP2 = -9223372036854775807L;
                    } else {
                        jP2 = p044r.w.P((j4 * ((long) i15)) - 1, i14);
                    }
                    if (jP2 == -9223372036854775807L) {
                        aVar = null;
                    } else {
                        aVar = (jW != -1 || jArr == null) ? new h(position, i8, jP2, i10, -1L, null) : new h(position, i8, jP2, i10, jW, jArr);
                    }
                } else {
                    length = pVar.getLength();
                    if (j4 != -1 || j4 == 0) {
                        jP = -9223372036854775807L;
                    } else {
                        jP = p044r.w.P((((long) i15) * j4) - 1, i14);
                    }
                    if (jP != -9223372036854775807L) {
                        if (jW != -1) {
                            length = position + jW;
                            j5 = jW - ((long) i8);
                        } else if (length != -1) {
                            j5 = (length - position) - ((long) i8);
                        } else {
                            aVar = null;
                        }
                        long j7 = length;
                        long j8 = j5;
                        RoundingMode roundingMode = RoundingMode.HALF_UP;
                        aVar = new a(j7, position + ((long) i8), a.k(p044r.w.R(j8, 8000000L, jP, roundingMode)), a.k(a.s(j8, j4, roundingMode)), false);
                    } else {
                        aVar = null;
                    }
                }
            } else {
                if (iH == 1447187017) {
                    long length2 = pVar.getLength();
                    long position2 = pVar.getPosition();
                    oVar2.H(6);
                    long jH = ((long) a2.f2259b) + position2 + ((long) oVar2.h());
                    int iH3 = oVar2.h();
                    if (iH3 <= 0) {
                        aVar = null;
                        break;
                    }
                    int i16 = a2.f2260c;
                    long jR = p044r.w.R(iH3, ((long) (i16 >= 32000 ? 1152 : 576)) * 1000000, i16, RoundingMode.DOWN);
                    int iA = oVar2.A();
                    int iA2 = oVar2.A();
                    int iA3 = oVar2.A();
                    oVar2.H(2);
                    long j9 = position2 + ((long) a2.f2259b);
                    long[] jArr3 = new long[iA];
                    long[] jArr4 = new long[iA];
                    int i17 = 0;
                    while (true) {
                        if (i17 >= iA) {
                            long[] jArr5 = jArr3;
                            long[] jArr6 = jArr4;
                            if (length2 != -1 && length2 != jH) {
                                k.w("VbriSeeker", "VBRI data size mismatch: " + length2 + ", " + jH);
                            }
                            if (jH != j9) {
                                k.w("VbriSeeker", "VBRI bytes and ToC mismatch (using max): " + jH + ", " + j9 + "\nSeeking will be inaccurate.");
                                jH = Math.max(jH, j9);
                            }
                            aVar = new g(jArr5, jArr6, jR, jH, a2.f2263f);
                            break;
                        }
                        long[] jArr7 = jArr3;
                        long[] jArr8 = jArr4;
                        jArr7[i17] = (((long) i17) * jR) / ((long) iA);
                        jArr8[i17] = j9;
                        if (iA3 == 1) {
                            iU = oVar2.u();
                        } else if (iA3 == 2) {
                            iU = oVar2.A();
                        } else if (iA3 == 3) {
                            iU = oVar2.x();
                        } else {
                            if (iA3 != 4) {
                                aVar = null;
                                break;
                            }
                            iU = oVar2.y();
                        }
                        j9 += ((long) iU) * ((long) iA2);
                        i17++;
                        iA3 = iA3;
                        jArr3 = jArr7;
                        jArr4 = jArr8;
                    }
                    pVar.q(a2.f2259b);
                } else if (iH != 1483304551) {
                    pVar.o();
                    aVar = null;
                } else {
                    iH2 = oVar2.h();
                    if ((iH2 & 1) != 0) {
                        iY = oVar2.y();
                    } else {
                        iY = -1;
                    }
                    if ((iH2 & 2) != 0) {
                        jW = oVar2.w();
                    } else {
                        jW = -1;
                    }
                    if ((iH2 & 4) == 4) {
                        jArr2 = new long[100];
                        while (i11 < 100) {
                            jArr2[i11] = oVar2.u();
                        }
                        jArr = jArr2;
                    } else {
                        jArr = null;
                    }
                    if ((iH2 & 8) != 0) {
                        oVar2.H(4);
                    }
                    if (oVar2.a() >= 24) {
                        oVar2.H(21);
                        int iX2 = oVar2.x();
                        i7 = (16773120 & iX2) >> 12;
                        i6 = iX2 & 4095;
                    } else {
                        i6 = -1;
                        i7 = -1;
                    }
                    j4 = iY;
                    i8 = a2.f2259b;
                    int i18 = a2.f2260c;
                    i9 = a2.f2263f;
                    int i19 = a2.f2264g;
                    if (wVar.f2401a != -1) {
                        wVar.f2401a = i7;
                        wVar.f2402b = i6;
                    } else {
                        wVar.f2401a = i7;
                        wVar.f2402b = i6;
                    }
                    position = pVar.getPosition();
                    if (pVar.getLength() != -1) {
                        i10 = i9;
                    } else {
                        i10 = i9;
                    }
                    pVar.q(a2.f2259b);
                    if (iH == 1483304551) {
                        if (j4 != -1) {
                            jP2 = -9223372036854775807L;
                        } else {
                            jP2 = -9223372036854775807L;
                        }
                        if (jP2 == -9223372036854775807L) {
                            aVar = null;
                        } else if (jW != -1) {
                        }
                    } else {
                        length = pVar.getLength();
                        if (j4 != -1) {
                            jP = -9223372036854775807L;
                        } else {
                            jP = -9223372036854775807L;
                        }
                        if (jP != -9223372036854775807L) {
                            if (jW != -1) {
                                length = position + jW;
                                j5 = jW - ((long) i8);
                            } else if (length != -1) {
                                j5 = (length - position) - ((long) i8);
                            } else {
                                aVar = null;
                            }
                            long j10 = length;
                            long j11 = j5;
                            RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                            aVar = new a(j10, position + ((long) i8), a.k(p044r.w.R(j11, 8000000L, jP, roundingMode2)), a.k(a.s(j11, j4, roundingMode2)), false);
                        } else {
                            aVar = null;
                        }
                    }
                }
                wVar = wVar;
            }
            B b2 = this.f3698k;
            long position3 = pVar.getPosition();
            if (b2 == null) {
                cVar = null;
                break;
            }
            p037o.A[] aArr = b2.f3943j;
            int length3 = aArr.length;
            int i20 = 0;
            while (true) {
                if (i20 >= length3) {
                    cVar = null;
                    break;
                }
                p037o.A a3 = aArr[i20];
                if (a3 instanceof l) {
                    l lVar = (l) a3;
                    if (b2 == null) {
                        J2 = -9223372036854775807L;
                        break;
                    }
                    p037o.A[] aArr2 = b2.f3943j;
                    int length4 = aArr2.length;
                    int i21 = 0;
                    while (true) {
                        if (i21 >= length4) {
                            J2 = -9223372036854775807L;
                            break;
                        }
                        p037o.A a4 = aArr2[i21];
                        if (a4 instanceof p020h0.n) {
                            p020h0.n nVar = (p020h0.n) a4;
                            if (nVar.f2981j.equals("TLEN")) {
                                J2 = p044r.w.J(Long.parseLong((String) nVar.f2992l.get(0)));
                                break;
                            }
                        }
                        i21++;
                    }
                    int length5 = lVar.f2987n.length;
                    int i22 = length5 + 1;
                    long[] jArr9 = new long[i22];
                    long[] jArr10 = new long[i22];
                    jArr9[0] = position3;
                    jArr10[0] = 0;
                    long j12 = 0;
                    int i23 = 1;
                    while (i23 <= length5) {
                        int i24 = i23 - 1;
                        long j13 = position3 + ((long) (lVar.f2986l + lVar.f2987n[i24]));
                        j12 += (long) (lVar.m + lVar.f2988o[i24]);
                        jArr9[i23] = j13;
                        jArr10[i23] = j12;
                        i23++;
                        length5 = length5;
                        position3 = j13;
                    }
                    cVar = new c(J2, jArr9, jArr10);
                    break;
                }
                i20++;
            }
            if (this.f3704r) {
                aVar2 = new e(-9223372036854775807L);
            } else {
                if (cVar != null) {
                    aVar = cVar;
                } else if (aVar == null) {
                    aVar = null;
                }
                if (aVar != null) {
                    aVar.f();
                    aVar2 = aVar;
                } else {
                    pVar.B(oVar.f4528a, 0, 4);
                    oVar.G(0);
                    a2.a(oVar.h());
                    aVar2 = new a(pVar.getLength(), pVar.getPosition(), a2.f2263f, a2.f2259b, false);
                }
            }
            this.f3703q = aVar2;
            this.f3694g.s(aVar2);
            C0135m c0135m = new C0135m();
            c0135m.m = C.m((String) a2.f2261d);
            c0135m.f4101n = 4096;
            c0135m.f4079B = a2.f2262e;
            c0135m.f4080C = a2.f2260c;
            c0135m.f4082E = wVar.f2401a;
            c0135m.f4083F = wVar.f2402b;
            c0135m.f4099k = this.f3698k;
            if (this.f3703q.j() != -2147483647) {
                c0135m.f4096h = this.f3703q.j();
            }
            this.f3696i.a(new C0136n(c0135m));
            this.f3700n = pVar.getPosition();
        } else {
            th = null;
            j2 = 1000000;
            j3 = 0;
            if (this.f3700n != 0) {
                long position4 = pVar.getPosition();
                long j14 = this.f3700n;
                if (position4 < j14) {
                    pVar.q((int) (j14 - position4));
                }
            }
        }
        if (this.f3702p == 0) {
            pVar.o();
            if (d(pVar)) {
                i2 = -1;
            } else {
                oVar.G(0);
                int iH4 = oVar.h();
                if (((-128000) & iH4) != (((long) this.f3697j) & (-128000)) || AbstractC0099b.j(iH4) == -1) {
                    pVar.q(1);
                    this.f3697j = 0;
                } else {
                    a2.a(iH4);
                    if (this.f3699l == -9223372036854775807L) {
                        this.f3699l = this.f3703q.b(pVar.getPosition());
                        long j15 = this.f3688a;
                        if (j15 != -9223372036854775807L) {
                            this.f3699l = (j15 - this.f3703q.b(j3)) + this.f3699l;
                        }
                    }
                    this.f3702p = a2.f2259b;
                    this.f3701o = pVar.getPosition() + ((long) a2.f2259b);
                    f fVar2 = this.f3703q;
                    if (fVar2 instanceof b) {
                        long j16 = ((this.m + ((long) a2.f2264g)) * j2) / ((long) a2.f2260c);
                        ((b) fVar2).getClass();
                        throw th;
                    }
                    iB = this.f3696i.b(pVar, this.f3702p, true);
                    if (iB == -1) {
                        i2 = -1;
                    } else {
                        i4 = this.f3702p - iB;
                        this.f3702p = i4;
                        if (i4 <= 0) {
                            this.f3696i.d(((this.m * j2) / ((long) a2.f2260c)) + this.f3699l, 1, a2.f2259b, 0, null);
                            this.m += (long) a2.f2264g;
                            this.f3702p = 0;
                            i2 = 0;
                        }
                    }
                }
                i2 = 0;
            }
        } else {
            iB = this.f3696i.b(pVar, this.f3702p, true);
            if (iB == -1) {
                i2 = -1;
            } else {
                i4 = this.f3702p - iB;
                this.f3702p = i4;
                if (i4 <= 0) {
                    i2 = 0;
                } else {
                    this.f3696i.d(((this.m * j2) / ((long) a2.f2260c)) + this.f3699l, 1, a2.f2259b, 0, null);
                    this.m += (long) a2.f2264g;
                    this.f3702p = 0;
                    i2 = 0;
                }
            }
        }
        i3 = -1;
        if (i2 == i3) {
            f fVar3 = this.f3703q;
            if (fVar3 instanceof b) {
                if (fVar3.k() != ((this.m * j2) / ((long) a2.f2260c)) + this.f3699l) {
                    ((b) this.f3703q).getClass();
                    throw th;
                }
            }
        }
        return i2;
    }

    public d(long j2) {
        this.f3688a = j2;
        this.f3689b = new p044r.o(10);
        this.f3690c = new A();
        this.f3691d = new w();
        this.f3699l = -9223372036854775807L;
        this.f3692e = new y(0);
        n nVar = new n();
        this.f3693f = nVar;
        this.f3696i = nVar;
        this.f3701o = -1L;
    }

    @Override // T.o
    public final void release() {
    }
}
