package V;

import B.k;
import C.p;
import S0.G;
import T.I;
import T.o;
import T.q;
import T.s;
import T.t;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p037o.D;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class b implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p044r.o f2443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final R.e f2444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p028k1.c f2446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q f2448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f2449g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2450h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e[] f2451i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f2452j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f2453k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2454l;
    public long m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f2455n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2456o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2457p;

    public b(int i2, p028k1.c cVar) {
        this.f2446d = cVar;
        this.f2445c = (i2 & 1) == 0;
        this.f2443a = new p044r.o(12);
        this.f2444b = new R.e();
        this.f2448f = new k(21);
        this.f2451i = new e[0];
        this.m = -1L;
        this.f2455n = -1L;
        this.f2454l = -1;
        this.f2450h = -9223372036854775807L;
    }

    @Override // T.o
    public final void a(long j2, long j3) {
        this.f2452j = -1L;
        this.f2453k = null;
        for (e eVar : this.f2451i) {
            if (eVar.f2475j == 0) {
                eVar.f2473h = 0;
            } else {
                eVar.f2473h = eVar.m[w.e(eVar.f2477l, j2, true)];
            }
        }
        if (j2 != 0) {
            this.f2447e = 6;
        } else if (this.f2451i.length == 0) {
            this.f2447e = 0;
        } else {
            this.f2447e = 3;
        }
    }

    @Override // T.o
    public final void c(q qVar) {
        this.f2447e = 0;
        if (this.f2445c) {
            qVar = new p(qVar, this.f2446d);
        }
        this.f2448f = qVar;
        this.f2452j = -1L;
    }

    @Override // T.o
    public final boolean g(T.p pVar) {
        p044r.o oVar = this.f2443a;
        pVar.B(oVar.f4528a, 0, 12);
        oVar.G(0);
        if (oVar.j() == 1179011410) {
            oVar.H(4);
            if (oVar.j() == 541677121) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:164:0x0399  */
    /* JADX WARN: Code duplicated, block: B:65:0x0102  */
    /* JADX WARN: Code duplicated, block: B:67:0x010b  */
    @Override // T.o
    public final int i(T.p pVar, s sVar) throws D {
        boolean z2;
        e eVar;
        long j2;
        int i2;
        e eVar2;
        int i3 = 0;
        if (this.f2452j != -1) {
            long position = pVar.getPosition();
            long j3 = this.f2452j;
            if (j3 < position || j3 > 262144 + position) {
                sVar.f2383a = j3;
                z2 = true;
            } else {
                pVar.q((int) (j3 - position));
                z2 = false;
            }
        } else {
            z2 = false;
        }
        this.f2452j = -1L;
        if (z2) {
            return 1;
        }
        int i4 = this.f2447e;
        e eVar3 = null;
        R.e eVar4 = this.f2444b;
        p044r.o oVar = this.f2443a;
        switch (i4) {
            case 0:
                if (!g(pVar)) {
                    throw D.a(null, "AVI Header List not found");
                }
                pVar.q(12);
                this.f2447e = 1;
                return 0;
            case 1:
                pVar.readFully(oVar.f4528a, 0, 12);
                oVar.G(0);
                eVar4.getClass();
                eVar4.f1979a = oVar.j();
                eVar4.f1980b = oVar.j();
                eVar4.f1981c = 0;
                if (eVar4.f1979a != 1414744396) {
                    throw D.a(null, "LIST expected, found: " + eVar4.f1979a);
                }
                int iJ = oVar.j();
                eVar4.f1981c = iJ;
                if (iJ == 1819436136) {
                    this.f2454l = eVar4.f1980b;
                    this.f2447e = 2;
                    return 0;
                }
                throw D.a(null, "hdrl expected, found: " + eVar4.f1981c);
            case 2:
                int i5 = this.f2454l - 4;
                p044r.o oVar2 = new p044r.o(i5);
                pVar.readFully(oVar2.f4528a, 0, i5);
                f fVarC = f.c(1819436136, oVar2);
                int i6 = fVarC.f2479b;
                if (i6 != 1819436136) {
                    throw D.a(null, "Unexpected header list type " + i6);
                }
                c cVar = (c) fVarC.b(c.class);
                if (cVar == null) {
                    throw D.a(null, "AviHeader not found");
                }
                this.f2449g = cVar;
                this.f2450h = ((long) cVar.f2460c) * ((long) cVar.f2458a);
                ArrayList arrayList = new ArrayList();
                G gListIterator = fVarC.f2478a.listIterator(0);
                int i7 = 0;
                while (gListIterator.hasNext()) {
                    a aVar = (a) gListIterator.next();
                    if (aVar.a() == 1819440243) {
                        f fVar = (f) aVar;
                        int i8 = i7 + 1;
                        d dVar = (d) fVar.b(d.class);
                        g gVar = (g) fVar.b(g.class);
                        if (dVar == null) {
                            p044r.k.w("AviExtractor", "Missing Stream Header");
                        } else if (gVar == null) {
                            p044r.k.w("AviExtractor", "Missing Stream Format");
                        } else {
                            long j4 = dVar.f2464d;
                            long j5 = ((long) dVar.f2462b) * 1000000;
                            long j6 = dVar.f2463c;
                            int i9 = w.f4543a;
                            long jR = w.R(j4, j5, j6, RoundingMode.DOWN);
                            C0136n c0136n = gVar.f2480a;
                            C0135m c0135mA = c0136n.a();
                            c0135mA.f4089a = Integer.toString(i7);
                            int i10 = dVar.f2465e;
                            if (i10 != 0) {
                                c0135mA.f4101n = i10;
                            }
                            h hVar = (h) fVar.b(h.class);
                            if (hVar != null) {
                                c0135mA.f4090b = hVar.f2481a;
                            }
                            int iH = C.h(c0136n.f4139n);
                            if (iH == 1 || iH == 2) {
                                I iE = this.f2448f.E(i7, iH);
                                iE.a(new C0136n(c0135mA));
                                eVar = new e(i7, iH, jR, dVar.f2464d, iE);
                                this.f2450h = Math.max(this.f2450h, jR);
                            }
                            if (eVar != null) {
                                arrayList.add(eVar);
                            }
                            i7 = i8;
                        }
                        eVar = null;
                        if (eVar != null) {
                            arrayList.add(eVar);
                        }
                        i7 = i8;
                    }
                }
                this.f2451i = (e[]) arrayList.toArray(new e[0]);
                this.f2448f.k();
                this.f2447e = 3;
                return 0;
            case 3:
                if (this.m != -1) {
                    long position2 = pVar.getPosition();
                    long j7 = this.m;
                    if (position2 != j7) {
                        this.f2452j = j7;
                        return 0;
                    }
                }
                pVar.B(oVar.f4528a, 0, 12);
                pVar.o();
                oVar.G(0);
                eVar4.getClass();
                eVar4.f1979a = oVar.j();
                eVar4.f1980b = oVar.j();
                eVar4.f1981c = 0;
                int iJ2 = oVar.j();
                int i11 = eVar4.f1979a;
                if (i11 == 1179011410) {
                    pVar.q(12);
                    return 0;
                }
                if (i11 != 1414744396 || iJ2 != 1769369453) {
                    this.f2452j = pVar.getPosition() + ((long) eVar4.f1980b) + 8;
                    return 0;
                }
                long position3 = pVar.getPosition();
                this.m = position3;
                this.f2455n = position3 + ((long) eVar4.f1980b) + 8;
                if (!this.f2457p) {
                    c cVar2 = this.f2449g;
                    cVar2.getClass();
                    if ((cVar2.f2459b & 16) == 16) {
                        this.f2447e = 4;
                        this.f2452j = this.f2455n;
                        return 0;
                    }
                    this.f2448f.s(new t(this.f2450h));
                    this.f2457p = true;
                }
                this.f2452j = pVar.getPosition() + 12;
                this.f2447e = 6;
                return 0;
            case 4:
                pVar.readFully(oVar.f4528a, 0, 8);
                oVar.G(0);
                int iJ3 = oVar.j();
                int iJ4 = oVar.j();
                if (iJ3 != 829973609) {
                    this.f2452j = pVar.getPosition() + ((long) iJ4);
                    return 0;
                }
                this.f2447e = 5;
                this.f2456o = iJ4;
                return 0;
            case 5:
                p044r.o oVar3 = new p044r.o(this.f2456o);
                pVar.readFully(oVar3.f4528a, 0, this.f2456o);
                if (oVar3.a() < 16) {
                    j2 = 0;
                } else {
                    int i12 = oVar3.f4529b;
                    oVar3.H(8);
                    long j8 = oVar3.j();
                    long j9 = this.m;
                    j2 = j8 > j9 ? 0L : j9 + 8;
                    oVar3.G(i12);
                }
                while (oVar3.a() >= 16) {
                    int iJ5 = oVar3.j();
                    int iJ6 = oVar3.j();
                    long j10 = ((long) oVar3.j()) + j2;
                    oVar3.j();
                    e[] eVarArr = this.f2451i;
                    int length = eVarArr.length;
                    int i13 = i3;
                    while (true) {
                        if (i13 < length) {
                            i2 = i3;
                            eVar2 = eVarArr[i13];
                            if (eVar2.f2467b != iJ5 && eVar2.f2468c != iJ5) {
                                i13++;
                                i3 = i2;
                            }
                        } else {
                            i2 = i3;
                            eVar2 = null;
                        }
                    }
                    if (eVar2 != null) {
                        int i14 = (iJ6 & 16) == 16 ? 1 : i2;
                        if (eVar2.f2476k == -1) {
                            eVar2.f2476k = j10;
                        }
                        if (i14 != 0) {
                            if (eVar2.f2475j == eVar2.m.length) {
                                long[] jArr = eVar2.f2477l;
                                eVar2.f2477l = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                int[] iArr = eVar2.m;
                                eVar2.m = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
                            }
                            long[] jArr2 = eVar2.f2477l;
                            int i15 = eVar2.f2475j;
                            jArr2[i15] = j10;
                            eVar2.m[i15] = eVar2.f2474i;
                            eVar2.f2475j = i15 + 1;
                        }
                        eVar2.f2474i++;
                    }
                    i3 = i2;
                }
                int i16 = i3;
                e[] eVarArr2 = this.f2451i;
                int length2 = eVarArr2.length;
                for (int i17 = i16; i17 < length2; i17++) {
                    e eVar5 = eVarArr2[i17];
                    eVar5.f2477l = Arrays.copyOf(eVar5.f2477l, eVar5.f2475j);
                    eVar5.m = Arrays.copyOf(eVar5.m, eVar5.f2475j);
                }
                this.f2457p = true;
                this.f2448f.s(new t(this, this.f2450h, 2));
                this.f2447e = 6;
                this.f2452j = this.m;
                return i16;
            case 6:
                if (pVar.getPosition() >= this.f2455n) {
                    return -1;
                }
                e eVar6 = this.f2453k;
                if (eVar6 != null) {
                    int i18 = eVar6.f2472g;
                    int iB = i18 - eVar6.f2466a.b(pVar, i18, false);
                    eVar6.f2472g = iB;
                    boolean z3 = iB == 0;
                    if (z3) {
                        if (eVar6.f2471f > 0) {
                            I i19 = eVar6.f2466a;
                            int i20 = eVar6.f2473h;
                            i19.d((eVar6.f2469d * ((long) i20)) / ((long) eVar6.f2470e), Arrays.binarySearch(eVar6.m, i20) >= 0 ? 1 : 0, eVar6.f2471f, 0, null);
                        }
                        eVar6.f2473h++;
                    }
                    if (z3) {
                        this.f2453k = null;
                    }
                    return 0;
                }
                if ((pVar.getPosition() & 1) == 1) {
                    pVar.q(1);
                }
                pVar.B(oVar.f4528a, 0, 12);
                oVar.G(0);
                int iJ7 = oVar.j();
                if (iJ7 == 1414744396) {
                    oVar.G(8);
                    pVar.q(oVar.j() == 1769369453 ? 12 : 8);
                    pVar.o();
                    return 0;
                }
                int iJ8 = oVar.j();
                if (iJ7 == 1263424842) {
                    this.f2452j = pVar.getPosition() + ((long) iJ8) + 8;
                    return 0;
                }
                pVar.q(8);
                pVar.o();
                for (e eVar7 : this.f2451i) {
                    if (eVar7.f2467b == iJ7 || eVar7.f2468c == iJ7) {
                        eVar3 = eVar7;
                        if (eVar3 == null) {
                            this.f2452j = pVar.getPosition() + ((long) iJ8);
                            return 0;
                        }
                        eVar3.f2471f = iJ8;
                        eVar3.f2472g = iJ8;
                        this.f2453k = eVar3;
                        return 0;
                    }
                }
                if (eVar3 == null) {
                    this.f2452j = pVar.getPosition() + ((long) iJ8);
                    return 0;
                }
                eVar3.f2471f = iJ8;
                eVar3.f2472g = iJ8;
                this.f2453k = eVar3;
                return 0;
            default:
                throw new AssertionError();
        }
    }

    @Override // T.o
    public final void release() {
    }
}
