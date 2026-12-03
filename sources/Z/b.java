package Z;

import T.AbstractC0099b;
import T.C0098a;
import T.C0102e;
import T.C0109l;
import T.I;
import T.K;
import T.n;
import T.o;
import T.p;
import T.q;
import T.s;
import T.t;
import T.z;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p037o.C;
import p037o.C0135m;
import p037o.D;
import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public final class b implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p044r.o f2527a = new p044r.o(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p044r.o f2528b = new p044r.o(9);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p044r.o f2529c = new p044r.o(11);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p044r.o f2530d = new p044r.o();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f2531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q f2532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2533g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2534h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f2535i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2536j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2537k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2538l;
    public long m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2539n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f2540o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public e f2541p;

    public b() {
        c cVar = new c(new n());
        cVar.f2542b = -9223372036854775807L;
        cVar.f2543c = new long[0];
        cVar.f2544d = new long[0];
        this.f2531e = cVar;
        this.f2533g = 1;
    }

    @Override // T.o
    public final void a(long j2, long j3) {
        if (j2 == 0) {
            this.f2533g = 1;
            this.f2534h = false;
        } else {
            this.f2533g = 3;
        }
        this.f2536j = 0;
    }

    public final p044r.o b(p pVar) {
        int i2 = this.f2538l;
        p044r.o oVar = this.f2530d;
        byte[] bArr = oVar.f4528a;
        if (i2 > bArr.length) {
            oVar.E(new byte[Math.max(bArr.length * 2, i2)], 0);
        } else {
            oVar.G(0);
        }
        oVar.F(this.f2538l);
        pVar.readFully(oVar.f4528a, 0, this.f2538l);
        return oVar;
    }

    @Override // T.o
    public final void c(q qVar) {
        this.f2532f = qVar;
    }

    @Override // T.o
    public final boolean g(p pVar) throws EOFException, InterruptedIOException {
        p044r.o oVar = this.f2527a;
        C0109l c0109l = (C0109l) pVar;
        c0109l.x(oVar.f4528a, 0, 3, false);
        oVar.G(0);
        if (oVar.x() == 4607062) {
            c0109l.x(oVar.f4528a, 0, 2, false);
            oVar.G(0);
            if ((oVar.A() & 250) == 0) {
                c0109l.x(oVar.f4528a, 0, 4, false);
                oVar.G(0);
                int iH = oVar.h();
                c0109l.f2373o = 0;
                c0109l.a(iH, false);
                c0109l.x(oVar.f4528a, 0, 4, false);
                oVar.G(0);
                if (oVar.h() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x028f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0295  */
    /* JADX WARN: Code duplicated, block: B:147:0x0389  */
    /* JADX WARN: Code duplicated, block: B:148:0x038d  */
    /* JADX WARN: Code duplicated, block: B:186:0x0398 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0165  */
    /* JADX WARN: Code duplicated, block: B:61:0x0169  */
    @Override // T.o
    public final int i(p pVar, s sVar) throws D {
        long j2;
        long j3;
        int i2;
        int i3;
        long j4;
        boolean z2;
        boolean z3;
        boolean z4;
        long j5;
        k.h(this.f2532f);
        while (true) {
            int i4 = this.f2533g;
            if (i4 == 1) {
                p044r.o oVar = this.f2528b;
                if (!pVar.g(oVar.f4528a, 0, 9, true)) {
                    return -1;
                }
                oVar.G(0);
                oVar.H(4);
                int iU = oVar.u();
                boolean z5 = (iU & 4) != 0;
                boolean z6 = (iU & 1) != 0;
                if (z5 && this.f2540o == null) {
                    this.f2540o = new a(this.f2532f.E(8, 1));
                }
                if (z6 && this.f2541p == null) {
                    this.f2541p = new e(this.f2532f.E(9, 2));
                }
                this.f2532f.k();
                this.f2536j = oVar.h() - 5;
                this.f2533g = 2;
            } else if (i4 == 2) {
                pVar.q(this.f2536j);
                this.f2536j = 0;
                this.f2533g = 3;
            } else if (i4 == 3) {
                p044r.o oVar2 = this.f2529c;
                if (!pVar.g(oVar2.f4528a, 0, 11, true)) {
                    return -1;
                }
                oVar2.G(0);
                this.f2537k = oVar2.u();
                this.f2538l = oVar2.x();
                this.m = oVar2.x();
                this.m = (((long) (oVar2.u() << 24)) | this.m) * 1000;
                oVar2.H(3);
                this.f2533g = 4;
            } else {
                if (i4 != 4) {
                    throw new IllegalStateException();
                }
                boolean z7 = this.f2534h;
                c cVar = this.f2531e;
                if (z7) {
                    j2 = this.f2535i + this.m;
                } else {
                    if (cVar.f2542b == -9223372036854775807L) {
                        j3 = 0;
                    } else {
                        j2 = this.m;
                    }
                    i2 = this.f2537k;
                    if (i2 == 8 || this.f2540o == null) {
                        i3 = 0;
                        if (i2 == 9 || this.f2541p == null) {
                            j4 = -9223372036854775807L;
                            if (i2 == 18 || this.f2539n) {
                                pVar.q(this.f2538l);
                                z2 = false;
                                z3 = false;
                            } else {
                                p044r.o oVarB = b(pVar);
                                cVar.getClass();
                                cVar.getClass();
                                if (oVarB.u() == 2 && "onMetaData".equals(c.f(oVarB)) && oVarB.a() != 0 && oVarB.u() == 8) {
                                    HashMap mapE = c.e(oVarB);
                                    Object obj = mapE.get("duration");
                                    double d2 = 1000000.0d;
                                    if (obj instanceof Double) {
                                        double dDoubleValue = ((Double) obj).doubleValue();
                                        if (dDoubleValue > 0.0d) {
                                            cVar.f2542b = (long) (dDoubleValue * 1000000.0d);
                                        }
                                    }
                                    Object obj2 = mapE.get("keyframes");
                                    if (obj2 instanceof Map) {
                                        Map map = (Map) obj2;
                                        Object obj3 = map.get("filepositions");
                                        Object obj4 = map.get("times");
                                        if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                            List list = (List) obj3;
                                            List list2 = (List) obj4;
                                            int size = list2.size();
                                            cVar.f2543c = new long[size];
                                            cVar.f2544d = new long[size];
                                            int i5 = 0;
                                            while (i5 < size) {
                                                Object obj5 = list.get(i5);
                                                Object obj6 = list2.get(i5);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    cVar.f2543c = new long[0];
                                                    cVar.f2544d = new long[0];
                                                    break;
                                                }
                                                double d3 = d2;
                                                cVar.f2543c[i5] = (long) (((Double) obj6).doubleValue() * d3);
                                                cVar.f2544d[i5] = ((Double) obj5).longValue();
                                                i5++;
                                                d2 = d3;
                                            }
                                        }
                                    }
                                }
                                long j6 = cVar.f2542b;
                                if (j6 != -9223372036854775807L) {
                                    this.f2532f.s(new z(j6, cVar.f2544d, cVar.f2543c));
                                    this.f2539n = true;
                                }
                                z3 = false;
                            }
                        } else {
                            if (!this.f2539n) {
                                this.f2532f.s(new t(-9223372036854775807L));
                                this.f2539n = true;
                            }
                            e eVar = this.f2541p;
                            p044r.o oVarB2 = b(pVar);
                            eVar.getClass();
                            int iU2 = oVarB2.u();
                            int i6 = (iU2 >> 4) & 15;
                            int i7 = iU2 & 15;
                            if (i7 != 7) {
                                throw new K.e(B.z.h("Video format not supported: ", i7), 2);
                            }
                            eVar.f2551g = i6;
                            if (i6 != 5) {
                                p044r.o oVar3 = eVar.f2546b;
                                I i8 = (I) eVar.f2545a;
                                p044r.o oVar4 = eVar.f2547c;
                                int iU3 = oVarB2.u();
                                byte[] bArr = oVarB2.f4528a;
                                int i9 = oVarB2.f4529b;
                                j4 = -9223372036854775807L;
                                int i10 = i9 + 1;
                                oVarB2.f4529b = i10;
                                int i11 = ((bArr[i9] & 255) << 24) >> 8;
                                int i12 = i9 + 2;
                                oVarB2.f4529b = i12;
                                int i13 = ((bArr[i10] & 255) << 8) | i11;
                                oVarB2.f4529b = i9 + 3;
                                long j7 = (((long) ((bArr[i12] & 255) | i13)) * 1000) + j3;
                                boolean z8 = false;
                                if (iU3 == 0 && !eVar.f2549e) {
                                    byte[] bArr2 = new byte[oVarB2.a()];
                                    p044r.o oVar5 = new p044r.o(bArr2);
                                    oVarB2.f(bArr2, 0, oVarB2.a());
                                    C0102e c0102eA = C0102e.a(oVar5);
                                    eVar.f2548d = c0102eA.f2334b;
                                    C0135m c0135m = new C0135m();
                                    c0135m.m = C.m("video/avc");
                                    c0135m.f4098j = c0102eA.f2344l;
                                    c0135m.f4107t = c0102eA.f2335c;
                                    c0135m.f4108u = c0102eA.f2336d;
                                    c0135m.f4111x = c0102eA.f2343k;
                                    c0135m.f4103p = c0102eA.f2333a;
                                    B.z.p(c0135m, i8);
                                    eVar.f2549e = true;
                                } else if (iU3 == 1 && eVar.f2549e) {
                                    int i14 = eVar.f2551g == 1 ? 1 : 0;
                                    if (eVar.f2550f || i14 != 0) {
                                        byte[] bArr3 = oVar4.f4528a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i15 = 4 - eVar.f2548d;
                                        int i16 = 0;
                                        while (oVarB2.a() > 0) {
                                            oVarB2.f(oVar4.f4528a, i15, eVar.f2548d);
                                            oVar4.G(0);
                                            int iY = oVar4.y();
                                            oVar3.G(0);
                                            i8.c(oVar3, 4, 0);
                                            i8.c(oVarB2, iY, 0);
                                            i16 = i16 + 4 + iY;
                                        }
                                        ((I) eVar.f2545a).d(j7, i14, i16, 0, null);
                                        eVar.f2550f = true;
                                        z8 = true;
                                    }
                                }
                                if (z8) {
                                    z4 = true;
                                }
                                z3 = z4;
                            } else {
                                j4 = -9223372036854775807L;
                            }
                            z4 = false;
                            z3 = z4;
                        }
                        z2 = true;
                    } else {
                        if (!this.f2539n) {
                            this.f2532f.s(new t(-9223372036854775807L));
                            this.f2539n = true;
                        }
                        a aVar = this.f2540o;
                        p044r.o oVarB3 = b(pVar);
                        I i17 = (I) aVar.f2545a;
                        if (aVar.f2524b) {
                            oVarB3.H(1);
                        } else {
                            int iU4 = oVarB3.u();
                            int i18 = (iU4 >> 4) & 15;
                            aVar.f2526d = i18;
                            if (i18 == 2) {
                                int i19 = a.f2523e[(iU4 >> 2) & 3];
                                C0135m c0135m2 = new C0135m();
                                c0135m2.m = C.m("audio/mpeg");
                                c0135m2.f4079B = 1;
                                c0135m2.f4080C = i19;
                                B.z.p(c0135m2, i17);
                                aVar.f2525c = true;
                            } else if (i18 == 7 || i18 == 8) {
                                String str = i18 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw";
                                C0135m c0135m3 = new C0135m();
                                c0135m3.m = C.m(str);
                                c0135m3.f4079B = 1;
                                c0135m3.f4080C = 8000;
                                B.z.p(c0135m3, i17);
                                aVar.f2525c = true;
                            } else if (i18 != 10) {
                                throw new K.e("Audio format not supported: " + aVar.f2526d, 2);
                            }
                            aVar.f2524b = true;
                        }
                        I i20 = (I) aVar.f2545a;
                        z3 = true;
                        if (aVar.f2526d == 2) {
                            int iA = oVarB3.a();
                            i20.c(oVarB3, iA, 0);
                            ((I) aVar.f2545a).d(j3, 1, iA, 0, null);
                            i3 = 0;
                        } else {
                            int iU5 = oVarB3.u();
                            if (iU5 != 0 || aVar.f2525c) {
                                i3 = 0;
                                if (aVar.f2526d != 10 || iU5 == 1) {
                                    int iA2 = oVarB3.a();
                                    i20.c(oVarB3, iA2, 0);
                                    ((I) aVar.f2545a).d(j3, 1, iA2, 0, null);
                                }
                            } else {
                                int iA3 = oVarB3.a();
                                byte[] bArr4 = new byte[iA3];
                                oVarB3.f(bArr4, 0, iA3);
                                C0098a c0098aP = AbstractC0099b.p(new K(bArr4, iA3), false);
                                C0135m c0135m4 = new C0135m();
                                i3 = 0;
                                c0135m4.m = C.m("audio/mp4a-latm");
                                c0135m4.f4098j = c0098aP.f2294a;
                                c0135m4.f4079B = c0098aP.f2296c;
                                c0135m4.f4080C = c0098aP.f2295b;
                                c0135m4.f4103p = Collections.singletonList(bArr4);
                                B.z.p(c0135m4, i20);
                                aVar.f2525c = true;
                            }
                            z3 = false;
                        }
                        z2 = true;
                        j4 = -9223372036854775807L;
                    }
                    if (!this.f2534h && z3) {
                        this.f2534h = true;
                        if (cVar.f2542b == j4) {
                            j5 = -this.m;
                        } else {
                            j5 = 0;
                        }
                        this.f2535i = j5;
                    }
                    this.f2536j = 4;
                    this.f2533g = 2;
                    if (z2) {
                        return i3;
                    }
                }
                j3 = j2;
                i2 = this.f2537k;
                if (i2 == 8) {
                    i3 = 0;
                    if (i2 == 9) {
                        j4 = -9223372036854775807L;
                        if (i2 == 18) {
                        }
                        pVar.q(this.f2538l);
                        z2 = false;
                        z3 = false;
                    } else {
                        j4 = -9223372036854775807L;
                        if (i2 == 18) {
                        }
                        pVar.q(this.f2538l);
                        z2 = false;
                        z3 = false;
                    }
                } else {
                    i3 = 0;
                    if (i2 == 9) {
                        j4 = -9223372036854775807L;
                        if (i2 == 18) {
                        }
                        pVar.q(this.f2538l);
                        z2 = false;
                        z3 = false;
                    } else {
                        j4 = -9223372036854775807L;
                        if (i2 == 18) {
                        }
                        pVar.q(this.f2538l);
                        z2 = false;
                        z3 = false;
                    }
                }
                if (!this.f2534h) {
                    this.f2534h = true;
                    if (cVar.f2542b == j4) {
                        j5 = -this.m;
                    } else {
                        j5 = 0;
                    }
                    this.f2535i = j5;
                }
                this.f2536j = 4;
                this.f2533g = 2;
                if (z2) {
                    return i3;
                }
            }
        }
    }

    @Override // T.o
    public final void release() {
    }
}
