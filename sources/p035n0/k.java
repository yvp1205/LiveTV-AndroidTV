package p035n0;

import B.z;
import C.d;
import C.p;
import S0.G;
import S0.Z;
import T.AbstractC0099b;
import T.C0108k;
import T.I;
import T.o;
import T.q;
import T.s;
import android.util.Pair;
import android.util.SparseArray;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import p011e0.a;
import p012e1.b;
import p037o.C;
import p037o.C0132j;
import p037o.C0133k;
import p037o.C0135m;
import p037o.C0136n;
import p037o.D;
import p042q0.j;
import p044r.t;
import p044r.w;
import p046s.c;
import p046s.r;
import p057y.m;

/* JADX INFO: loaded from: classes.dex */
public final class k implements o {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final byte[] f3816M = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final C0136n f3817N;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f3818A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f3819B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public j f3820C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f3821D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f3822E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f3823F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f3824G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f3825H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public q f3826I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public I[] f3827J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public I[] f3828K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f3829L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f3830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f3832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f3833d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f3838i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p044r.o f3839j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final t f3840k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final r f3844p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final I f3845q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Z f3846r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3847s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3848t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f3849u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f3850v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public p044r.o f3851w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f3852x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f3853y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f3854z;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d f3841l = new d(17, (byte) 0);
    public final p044r.o m = new p044r.o(16);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p044r.o f3835f = new p044r.o(p046s.o.f4711a);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p044r.o f3836g = new p044r.o(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p044r.o f3837h = new p044r.o();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayDeque f3842n = new ArrayDeque();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayDeque f3843o = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray f3834e = new SparseArray();

    static {
        C0135m c0135m = new C0135m();
        c0135m.m = C.m("application/x-emsg");
        f3817N = new C0136n(c0135m);
    }

    public k(j jVar, int i2, t tVar, r rVar, List list, m mVar) {
        this.f3830a = jVar;
        this.f3831b = i2;
        this.f3840k = tVar;
        this.f3832c = rVar;
        this.f3833d = Collections.unmodifiableList(list);
        this.f3845q = mVar;
        byte[] bArr = new byte[16];
        this.f3838i = bArr;
        this.f3839j = new p044r.o(bArr);
        G g2 = S0.I.f2152k;
        this.f3846r = Z.f2178n;
        this.f3818A = -9223372036854775807L;
        this.f3854z = -9223372036854775807L;
        this.f3819B = -9223372036854775807L;
        this.f3826I = q.f2382g;
        this.f3827J = new I[0];
        this.f3828K = new I[0];
        this.f3844p = new r(new h(this));
    }

    public static C0133k b(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < size; i2++) {
            c cVar = (c) list.get(i2);
            if (cVar.f4657k == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = cVar.f4655l.f4528a;
                b bVarI = q.i(bArr);
                UUID uuid = bVarI == null ? null : (UUID) bVarI.f2888k;
                if (uuid == null) {
                    p044r.k.w("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new C0132j(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new C0133k(null, false, (C0132j[]) arrayList.toArray(new C0132j[0]));
    }

    public static void d(p044r.o oVar, int i2, t tVar) throws D {
        oVar.G(i2 + 8);
        int iH = oVar.h();
        byte[] bArr = f.f3795a;
        if ((iH & 1) != 0) {
            throw D.c("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z2 = (iH & 2) != 0;
        int iY = oVar.y();
        if (iY == 0) {
            Arrays.fill(tVar.f3930l, 0, tVar.f3923e, false);
            return;
        }
        int i3 = tVar.f3923e;
        p044r.o oVar2 = tVar.f3931n;
        if (iY != i3) {
            throw D.a(null, "Senc sample count " + iY + " is different from fragment sample count" + tVar.f3923e);
        }
        Arrays.fill(tVar.f3930l, 0, iY, z2);
        oVar2.D(oVar.a());
        tVar.f3929k = true;
        tVar.f3932o = true;
        oVar.f(oVar2.f4528a, 0, oVar2.f4530c);
        oVar2.G(0);
        tVar.f3932o = false;
    }

    @Override // T.o
    public final void a(long j2, long j3) {
        SparseArray sparseArray = this.f3834e;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((j) sparseArray.valueAt(i2)).e();
        }
        this.f3843o.clear();
        this.f3853y = 0;
        this.f3844p.b(0);
        this.f3854z = j3;
        this.f3842n.clear();
        this.f3847s = 0;
        this.f3850v = 0;
    }

    @Override // T.o
    public final void c(q qVar) {
        int i2;
        int i3 = this.f3831b;
        if ((i3 & 32) == 0) {
            qVar = new p(qVar, this.f3830a);
        }
        this.f3826I = qVar;
        this.f3847s = 0;
        this.f3850v = 0;
        I[] iArr = new I[2];
        this.f3827J = iArr;
        I i4 = this.f3845q;
        if (i4 != null) {
            iArr[0] = i4;
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i5 = 100;
        if ((i3 & 4) != 0) {
            iArr[i2] = qVar.E(100, 5);
            i5 = 101;
            i2++;
        }
        I[] iArr2 = (I[]) w.L(i2, this.f3827J);
        this.f3827J = iArr2;
        for (I i6 : iArr2) {
            i6.a(f3817N);
        }
        List list = this.f3833d;
        this.f3828K = new I[list.size()];
        int i7 = 0;
        while (i7 < this.f3828K.length) {
            I iE = this.f3826I.E(i5, 3);
            iE.a((C0136n) list.get(i7));
            this.f3828K[i7] = iE;
            i7++;
            i5++;
        }
        r rVar = this.f3832c;
        if (rVar != null) {
            this.f3834e.put(0, new j(this.f3826I.E(0, rVar.f3903b), new u(this.f3832c, new long[0], new int[0], 0, new long[0], new int[0], 0L), new g(0, 0, 0, 0)));
            this.f3826I.k();
        }
    }

    @Override // T.o
    public final List e() {
        return this.f3846r;
    }

    /* JADX WARN: Code duplicated, block: B:157:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:270:0x05f9  */
    public final void f(long j2) throws D {
        g gVar;
        g gVar2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        int i3;
        byte[] bArr;
        int i4;
        boolean z2;
        while (true) {
            ArrayDeque arrayDeque = this.f3842n;
            if (arrayDeque.isEmpty() || ((p046s.b) arrayDeque.peek()).f4653l != j2) {
                break;
            }
            p046s.b bVar = (p046s.b) arrayDeque.pop();
            int i5 = bVar.f4657k;
            ArrayList arrayList4 = bVar.f4654n;
            ArrayList arrayList5 = bVar.m;
            int i6 = this.f3831b;
            int i7 = 12;
            r rVar = this.f3832c;
            SparseArray sparseArray = this.f3834e;
            if (i5 == 1836019574) {
                p044r.k.f("Unexpected moov box.", rVar == null);
                C0133k c0133kB = b(arrayList5);
                p046s.b bVarH = bVar.h(1836475768);
                bVarH.getClass();
                ArrayList arrayList6 = bVarH.m;
                SparseArray sparseArray2 = new SparseArray();
                int size = arrayList6.size();
                int i8 = 0;
                long jW = -9223372036854775807L;
                while (i8 < size) {
                    c cVar = (c) arrayList6.get(i8);
                    int i9 = cVar.f4657k;
                    p044r.o oVar = cVar.f4655l;
                    if (i9 == 1953654136) {
                        oVar.G(i7);
                        arrayList = arrayList6;
                        Pair pairCreate = Pair.create(Integer.valueOf(oVar.h()), new g(oVar.h() - 1, oVar.h(), oVar.h(), oVar.h()));
                        sparseArray2.put(((Integer) pairCreate.first).intValue(), (g) pairCreate.second);
                    } else {
                        arrayList = arrayList6;
                        if (i9 == 1835362404) {
                            oVar.G(8);
                            jW = f.c(oVar.h()) == 0 ? oVar.w() : oVar.z();
                        }
                    }
                    i8++;
                    arrayList6 = arrayList;
                    i7 = 12;
                }
                int i10 = 1;
                ArrayList arrayListG = f.g(bVar, new T.w(), jW, c0133kB, (i6 & 16) != 0, false, new h(this));
                int size2 = arrayListG.size();
                if (sparseArray.size() == 0) {
                    int i11 = 0;
                    while (i11 < size2) {
                        u uVar = (u) arrayListG.get(i11);
                        r rVar2 = uVar.f3935a;
                        q qVar = this.f3826I;
                        int i12 = rVar2.f3903b;
                        int i13 = rVar2.f3902a;
                        I iE = qVar.E(i11, i12);
                        if (sparseArray2.size() == i10) {
                            gVar = (g) sparseArray2.valueAt(0);
                        } else {
                            gVar = (g) sparseArray2.get(i13);
                            gVar.getClass();
                        }
                        sparseArray.put(i13, new j(iE, uVar, gVar));
                        this.f3818A = Math.max(this.f3818A, rVar2.f3906e);
                        i11++;
                        i10 = 1;
                    }
                    this.f3826I.k();
                } else {
                    p044r.k.g(sparseArray.size() == size2);
                    for (int i14 = 0; i14 < size2; i14++) {
                        u uVar2 = (u) arrayListG.get(i14);
                        r rVar3 = uVar2.f3935a;
                        j jVar = (j) sparseArray.get(rVar3.f3902a);
                        int i15 = rVar3.f3902a;
                        if (sparseArray2.size() == 1) {
                            gVar2 = (g) sparseArray2.valueAt(0);
                        } else {
                            gVar2 = (g) sparseArray2.get(i15);
                            gVar2.getClass();
                        }
                        jVar.f3807d = uVar2;
                        jVar.f3808e = gVar2;
                        jVar.f3804a.a(uVar2.f3935a.f3908g);
                        jVar.e();
                    }
                }
            } else {
                int i16 = i6;
                if (i5 == 1836019558) {
                    boolean z3 = rVar != null;
                    int size3 = arrayList4.size();
                    int i17 = 0;
                    while (i17 < size3) {
                        p046s.b bVar2 = (p046s.b) arrayList4.get(i17);
                        if (bVar2.f4657k == 1953653094) {
                            c cVarI = bVar2.i(1952868452);
                            ArrayList arrayList7 = bVar2.m;
                            cVarI.getClass();
                            p044r.o oVar2 = cVarI.f4655l;
                            oVar2.G(8);
                            int iH = oVar2.h();
                            byte[] bArr2 = f.f3795a;
                            j jVar2 = (j) (z3 ? sparseArray.valueAt(0) : sparseArray.get(oVar2.h()));
                            if (jVar2 == null) {
                                size3 = size3;
                                jVar2 = null;
                            } else {
                                t tVar = jVar2.f3805b;
                                if ((iH & 1) != 0) {
                                    long jZ = oVar2.z();
                                    tVar.f3920b = jZ;
                                    tVar.f3921c = jZ;
                                }
                                g gVar3 = jVar2.f3808e;
                                tVar.f3919a = new g((iH & 2) != 0 ? oVar2.h() - 1 : gVar3.f3796a, (iH & 8) != 0 ? oVar2.h() : gVar3.f3797b, (iH & 16) != 0 ? oVar2.h() : gVar3.f3798c, (iH & 32) != 0 ? oVar2.h() : gVar3.f3799d);
                            }
                            if (jVar2 != null) {
                                t tVar2 = jVar2.f3805b;
                                long j3 = tVar2.f3933p;
                                boolean z4 = tVar2.f3934q;
                                jVar2.e();
                                jVar2.f3815l = true;
                                p046s.b bVar3 = bVar2;
                                c cVarI2 = bVar3.i(1952867444);
                                if (cVarI2 == null || (i16 & 2) != 0) {
                                    tVar2.f3933p = j3;
                                    tVar2.f3934q = z4;
                                } else {
                                    p044r.o oVar3 = cVarI2.f4655l;
                                    oVar3.G(8);
                                    tVar2.f3933p = f.c(oVar3.h()) == 1 ? oVar3.z() : oVar3.w();
                                    tVar2.f3934q = true;
                                }
                                int size4 = arrayList7.size();
                                int i18 = 0;
                                int i19 = 0;
                                int i20 = 0;
                                while (true) {
                                    i3 = 1953658222;
                                    if (i18 >= size4) {
                                        break;
                                    }
                                    int i21 = i18;
                                    c cVar2 = (c) arrayList7.get(i18);
                                    ArrayList arrayList8 = arrayList4;
                                    if (cVar2.f4657k == 1953658222) {
                                        p044r.o oVar4 = cVar2.f4655l;
                                        oVar4.G(12);
                                        int iY = oVar4.y();
                                        if (iY > 0) {
                                            i20 += iY;
                                            i19++;
                                        }
                                    }
                                    i18 = i21 + 1;
                                    arrayList4 = arrayList8;
                                }
                                arrayList2 = arrayList4;
                                jVar2.f3811h = 0;
                                jVar2.f3810g = 0;
                                jVar2.f3809f = 0;
                                tVar2.f3922d = i19;
                                tVar2.f3923e = i20;
                                if (tVar2.f3925g.length < i19) {
                                    tVar2.f3924f = new long[i19];
                                    tVar2.f3925g = new int[i19];
                                }
                                if (tVar2.f3926h.length < i20) {
                                    int i22 = (i20 * 125) / 100;
                                    tVar2.f3926h = new int[i22];
                                    tVar2.f3927i = new long[i22];
                                    tVar2.f3928j = new boolean[i22];
                                    tVar2.f3930l = new boolean[i22];
                                }
                                int i23 = 0;
                                int i24 = 0;
                                int i25 = 0;
                                while (true) {
                                    long j4 = 0;
                                    if (i23 >= size4) {
                                        arrayList3 = arrayList5;
                                        i2 = i16;
                                        p046s.b bVar4 = bVar3;
                                        r rVar4 = jVar2.f3807d.f3935a;
                                        g gVar4 = tVar2.f3919a;
                                        gVar4.getClass();
                                        int i26 = gVar4.f3796a;
                                        s[] sVarArr = rVar4.f3913l;
                                        s sVar = sVarArr == null ? null : sVarArr[i26];
                                        c cVarI3 = bVar4.i(1935763834);
                                        if (cVarI3 != null) {
                                            sVar.getClass();
                                            p044r.o oVar5 = cVarI3.f4655l;
                                            int i27 = sVar.f3917d;
                                            oVar5.G(8);
                                            int iH2 = oVar5.h();
                                            byte[] bArr3 = f.f3795a;
                                            if ((iH2 & 1) == 1) {
                                                oVar5.H(8);
                                            }
                                            int iU = oVar5.u();
                                            int iY2 = oVar5.y();
                                            if (iY2 > tVar2.f3923e) {
                                                throw D.a(null, "Saiz sample count " + iY2 + " is greater than fragment sample count" + tVar2.f3923e);
                                            }
                                            if (iU == 0) {
                                                boolean[] zArr = tVar2.f3930l;
                                                i4 = 0;
                                                for (int i28 = 0; i28 < iY2; i28++) {
                                                    int iU2 = oVar5.u();
                                                    i4 += iU2;
                                                    zArr[i28] = iU2 > i27;
                                                }
                                                z2 = false;
                                            } else {
                                                i4 = iU * iY2;
                                                z2 = false;
                                                Arrays.fill(tVar2.f3930l, 0, iY2, iU > i27);
                                            }
                                            Arrays.fill(tVar2.f3930l, iY2, tVar2.f3923e, z2);
                                            if (i4 > 0) {
                                                tVar2.f3931n.D(i4);
                                                tVar2.f3929k = true;
                                                tVar2.f3932o = true;
                                            }
                                        }
                                        c cVarI4 = bVar4.i(1935763823);
                                        if (cVarI4 != null) {
                                            p044r.o oVar6 = cVarI4.f4655l;
                                            oVar6.G(8);
                                            int iH3 = oVar6.h();
                                            byte[] bArr4 = f.f3795a;
                                            if ((iH3 & 1) == 1) {
                                                oVar6.H(8);
                                            }
                                            int iY3 = oVar6.y();
                                            if (iY3 != 1) {
                                                throw D.a(null, "Unexpected saio entry count: " + iY3);
                                            }
                                            tVar2.f3921c += f.c(iH3) == 0 ? oVar6.w() : oVar6.z();
                                        }
                                        c cVarI5 = bVar4.i(1936027235);
                                        if (cVarI5 != null) {
                                            d(cVarI5.f4655l, 0, tVar2);
                                        }
                                        String str = sVar != null ? sVar.f3915b : null;
                                        p044r.o oVar7 = null;
                                        p044r.o oVar8 = null;
                                        for (int i29 = 0; i29 < arrayList7.size(); i29++) {
                                            c cVar3 = (c) arrayList7.get(i29);
                                            p044r.o oVar9 = cVar3.f4655l;
                                            int i30 = cVar3.f4657k;
                                            if (i30 == 1935828848) {
                                                oVar9.G(12);
                                                if (oVar9.h() == 1936025959) {
                                                    oVar7 = oVar9;
                                                }
                                            } else if (i30 == 1936158820) {
                                                oVar9.G(12);
                                                if (oVar9.h() == 1936025959) {
                                                    oVar8 = oVar9;
                                                }
                                            }
                                        }
                                        if (oVar7 != null && oVar8 != null) {
                                            oVar7.G(8);
                                            int iC = f.c(oVar7.h());
                                            oVar7.H(4);
                                            if (iC == 1) {
                                                oVar7.H(4);
                                            }
                                            if (oVar7.h() != 1) {
                                                throw D.c("Entry count in sbgp != 1 (unsupported).");
                                            }
                                            oVar8.G(8);
                                            int iC2 = f.c(oVar8.h());
                                            oVar8.H(4);
                                            if (iC2 == 1) {
                                                if (oVar8.w() == 0) {
                                                    throw D.c("Variable length description in sgpd found (unsupported)");
                                                }
                                            } else if (iC2 >= 2) {
                                                oVar8.H(4);
                                            }
                                            if (oVar8.w() != 1) {
                                                throw D.c("Entry count in sgpd != 1 (unsupported).");
                                            }
                                            oVar8.H(1);
                                            int iU3 = oVar8.u();
                                            int i31 = (iU3 & 240) >> 4;
                                            int i32 = iU3 & 15;
                                            boolean z5 = oVar8.u() == 1;
                                            if (z5) {
                                                int iU4 = oVar8.u();
                                                byte[] bArr5 = new byte[16];
                                                oVar8.f(bArr5, 0, 16);
                                                if (iU4 == 0) {
                                                    int iU5 = oVar8.u();
                                                    byte[] bArr6 = new byte[iU5];
                                                    oVar8.f(bArr6, 0, iU5);
                                                    bArr = bArr6;
                                                } else {
                                                    bArr = null;
                                                }
                                                tVar2.f3929k = true;
                                                tVar2.m = new s(z5, str, iU4, bArr5, i31, i32, bArr);
                                            }
                                        }
                                        int size5 = arrayList7.size();
                                        for (int i33 = 0; i33 < size5; i33++) {
                                            c cVar4 = (c) arrayList7.get(i33);
                                            if (cVar4.f4657k == 1970628964) {
                                                p044r.o oVar10 = cVar4.f4655l;
                                                oVar10.G(8);
                                                byte[] bArr7 = this.f3838i;
                                                oVar10.f(bArr7, 0, 16);
                                                if (Arrays.equals(bArr7, f3816M)) {
                                                    d(oVar10, 16, tVar2);
                                                }
                                            }
                                        }
                                        break;
                                    }
                                    c cVar5 = (c) arrayList7.get(i23);
                                    int i34 = size4;
                                    if (cVar5.f4657k == i3) {
                                        int i35 = i24 + 1;
                                        p044r.o oVar11 = cVar5.f4655l;
                                        oVar11.G(8);
                                        int iH4 = oVar11.h();
                                        byte[] bArr8 = f.f3795a;
                                        r rVar5 = jVar2.f3807d.f3935a;
                                        g gVar5 = tVar2.f3919a;
                                        int i36 = w.f4543a;
                                        int i37 = i24;
                                        tVar2.f3925g[i37] = oVar11.y();
                                        long[] jArr = tVar2.f3924f;
                                        int i38 = i25;
                                        long j5 = tVar2.f3920b;
                                        jArr[i37] = j5;
                                        if ((iH4 & 1) != 0) {
                                            jArr[i37] = j5 + ((long) oVar11.h());
                                        }
                                        boolean z6 = (iH4 & 4) != 0;
                                        int iH5 = gVar5.f3799d;
                                        if (z6) {
                                            iH5 = oVar11.h();
                                        }
                                        boolean z7 = z6;
                                        boolean z8 = (iH4 & 256) != 0;
                                        boolean z9 = (iH4 & 512) != 0;
                                        boolean z10 = (iH4 & 1024) != 0;
                                        boolean z11 = (iH4 & 2048) != 0;
                                        boolean z12 = z10;
                                        long[] jArr2 = rVar5.f3910i;
                                        int i39 = iH5;
                                        long[] jArr3 = rVar5.f3911j;
                                        if (jArr2 != null && jArr2.length == 1 && jArr3 != null) {
                                            long j6 = jArr2[0];
                                            if (j6 == 0) {
                                                j4 = jArr3[0];
                                            } else {
                                                long j7 = rVar5.f3905d;
                                                RoundingMode roundingMode = RoundingMode.DOWN;
                                                if (w.R(j6, 1000000L, j7, roundingMode) + w.R(jArr3[0], 1000000L, rVar5.f3904c, roundingMode) >= rVar5.f3906e) {
                                                    j4 = jArr3[0];
                                                }
                                            }
                                        }
                                        int[] iArr = tVar2.f3926h;
                                        long[] jArr4 = tVar2.f3927i;
                                        boolean[] zArr2 = tVar2.f3928j;
                                        boolean z13 = rVar5.f3903b == 2 && (i16 & 1) != 0;
                                        i25 = i38 + tVar2.f3925g[i37];
                                        long j8 = rVar5.f3904c;
                                        long j9 = tVar2.f3933p;
                                        int i40 = i38;
                                        while (i40 < i25) {
                                            int iH6 = z8 ? oVar11.h() : gVar5.f3797b;
                                            boolean z14 = z13;
                                            if (iH6 < 0) {
                                                throw D.a(null, "Unexpected negative value: " + iH6);
                                            }
                                            int iH7 = z9 ? oVar11.h() : gVar5.f3798c;
                                            if (iH7 < 0) {
                                                throw D.a(null, "Unexpected negative value: " + iH7);
                                            }
                                            int iH8 = z12 ? oVar11.h() : (i40 == 0 && z7) ? i39 : gVar5.f3799d;
                                            long jR = w.R((((long) (z11 ? oVar11.h() : 0)) + j9) - j4, 1000000L, j8, RoundingMode.DOWN);
                                            jArr4[i40] = jR;
                                            if (!tVar2.f3934q) {
                                                jArr4[i40] = jR + jVar2.f3807d.f3942h;
                                            }
                                            iArr[i40] = iH7;
                                            zArr2[i40] = ((iH8 >> 16) & 1) == 0 && (!z14 || i40 == 0);
                                            j9 += (long) iH6;
                                            i40++;
                                            i25 = i25;
                                            z13 = z14;
                                            gVar5 = gVar5;
                                        }
                                        tVar2.f3933p = j9;
                                        i24 = i35;
                                    }
                                    bVar3 = bVar3;
                                    arrayList5 = arrayList5;
                                    i16 = i16;
                                    i3 = 1953658222;
                                    i23++;
                                    size4 = i34;
                                }
                            } else {
                                arrayList2 = arrayList4;
                                arrayList3 = arrayList5;
                                i2 = i16;
                            }
                        } else {
                            size3 = size3;
                            arrayList2 = arrayList4;
                            arrayList3 = arrayList5;
                            i2 = i16;
                        }
                        i17++;
                        arrayList4 = arrayList2;
                        size3 = size3;
                        arrayList5 = arrayList3;
                        i16 = i2;
                    }
                    C0133k c0133kB2 = b(arrayList5);
                    if (c0133kB2 != null) {
                        int size6 = sparseArray.size();
                        for (int i41 = 0; i41 < size6; i41++) {
                            j jVar3 = (j) sparseArray.valueAt(i41);
                            r rVar6 = jVar3.f3807d.f3935a;
                            g gVar6 = jVar3.f3805b.f3919a;
                            int i42 = w.f4543a;
                            int i43 = gVar6.f3796a;
                            s[] sVarArr2 = rVar6.f3913l;
                            s sVar2 = sVarArr2 == null ? null : sVarArr2[i43];
                            C0133k c0133kD = c0133kB2.d(sVar2 != null ? sVar2.f3915b : null);
                            C0135m c0135mA = jVar3.f3807d.f3935a.f3908g.a();
                            c0135mA.f4104q = c0133kD;
                            jVar3.f3804a.a(new C0136n(c0135mA));
                        }
                    }
                    if (this.f3854z != -9223372036854775807L) {
                        int size7 = sparseArray.size();
                        for (int i44 = 0; i44 < size7; i44++) {
                            j jVar4 = (j) sparseArray.valueAt(i44);
                            long j10 = this.f3854z;
                            int i45 = jVar4.f3809f;
                            while (true) {
                                t tVar3 = jVar4.f3805b;
                                if (i45 >= tVar3.f3923e || tVar3.f3927i[i45] > j10) {
                                    break;
                                }
                                if (tVar3.f3928j[i45]) {
                                    jVar4.f3812i = i45;
                                }
                                i45++;
                            }
                        }
                        this.f3854z = -9223372036854775807L;
                    }
                } else if (!arrayDeque.isEmpty()) {
                    ((p046s.b) arrayDeque.peek()).f4654n.add(bVar);
                }
            }
        }
        this.f3847s = 0;
        this.f3850v = 0;
    }

    @Override // T.o
    public final boolean g(T.p pVar) {
        Z zN;
        T.G gK = q.k(pVar, true, false);
        if (gK != null) {
            zN = S0.I.n(gK);
        } else {
            G g2 = S0.I.f2152k;
            zN = Z.f2178n;
        }
        this.f3846r = zN;
        return gK == null;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x023e  */
    /* JADX WARN: Code duplicated, block: B:473:0x0259 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    @Override // T.o
    public final int i(T.p pVar, s sVar) throws D {
        r rVar;
        ArrayDeque arrayDeque;
        t tVar;
        j jVar;
        int i2;
        int i3;
        byte[] bArr;
        int i4;
        int i5;
        r rVar2;
        int iB;
        String strP;
        String strP2;
        long jR;
        long jA;
        long jR2;
        long jW;
        long jZ;
        long jZ2;
        while (true) {
            int i6 = this.f3847s;
            ArrayDeque arrayDeque2 = this.f3842n;
            rVar = this.f3844p;
            SparseArray sparseArray = this.f3834e;
            if (i6 != 0) {
                arrayDeque = this.f3843o;
                tVar = this.f3840k;
                if (i6 != 1) {
                    long j2 = Long.MAX_VALUE;
                    if (i6 != 2) {
                        jVar = this.f3820C;
                        if (jVar != null) {
                            i2 = 8;
                            break;
                        }
                        int size = sparseArray.size();
                        j jVar2 = null;
                        for (int i7 = 0; i7 < size; i7++) {
                            j jVar3 = (j) sparseArray.valueAt(i7);
                            boolean z2 = jVar3.f3815l;
                            t tVar2 = jVar3.f3805b;
                            if ((z2 || jVar3.f3809f != jVar3.f3807d.f3936b) && (!z2 || jVar3.f3811h != tVar2.f3922d)) {
                                long j3 = !z2 ? jVar3.f3807d.f3937c[jVar3.f3809f] : tVar2.f3924f[jVar3.f3811h];
                                if (j3 < j2) {
                                    jVar2 = jVar3;
                                    j2 = j3;
                                }
                            }
                        }
                        i2 = 8;
                        if (jVar2 != null) {
                            int position = (int) ((!jVar2.f3815l ? jVar2.f3807d.f3937c[jVar2.f3809f] : jVar2.f3805b.f3924f[jVar2.f3811h]) - pVar.getPosition());
                            if (position < 0) {
                                p044r.k.w("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                                position = 0;
                            }
                            pVar.q(position);
                            this.f3820C = jVar2;
                            jVar = jVar2;
                            break;
                        }
                        int position2 = (int) (this.f3852x - pVar.getPosition());
                        if (position2 < 0) {
                            throw D.a(null, "Offset to end of mdat was negative.");
                        }
                        pVar.q(position2);
                        this.f3847s = 0;
                        this.f3850v = 0;
                    } else {
                        int size2 = sparseArray.size();
                        j jVar4 = null;
                        for (int i8 = 0; i8 < size2; i8++) {
                            t tVar3 = ((j) sparseArray.valueAt(i8)).f3805b;
                            if (tVar3.f3932o) {
                                long j4 = tVar3.f3921c;
                                if (j4 < j2) {
                                    jVar4 = (j) sparseArray.valueAt(i8);
                                    j2 = j4;
                                }
                            }
                        }
                        if (jVar4 == null) {
                            this.f3847s = 3;
                        } else {
                            int position3 = (int) (j2 - pVar.getPosition());
                            if (position3 < 0) {
                                throw D.a(null, "Offset to encryption data was negative.");
                            }
                            pVar.q(position3);
                            t tVar4 = jVar4.f3805b;
                            p044r.o oVar = tVar4.f3931n;
                            pVar.readFully(oVar.f4528a, 0, oVar.f4530c);
                            oVar.G(0);
                            tVar4.f3932o = false;
                        }
                    }
                } else {
                    int i9 = ((int) this.f3849u) - this.f3850v;
                    p044r.o oVar2 = this.f3851w;
                    if (oVar2 != null) {
                        pVar.readFully(oVar2.f4528a, 8, i9);
                        int i10 = this.f3848t;
                        c cVar = new c(i10, oVar2);
                        long position4 = pVar.getPosition();
                        if (!arrayDeque2.isEmpty()) {
                            ((p046s.b) arrayDeque2.peek()).m.add(cVar);
                        } else if (i10 == 1936286840) {
                            oVar2.G(8);
                            int iC = f.c(oVar2.h());
                            oVar2.H(4);
                            long jW2 = oVar2.w();
                            if (iC == 0) {
                                jZ = oVar2.w();
                                jZ2 = oVar2.w();
                            } else {
                                jZ = oVar2.z();
                                jZ2 = oVar2.z();
                            }
                            long j5 = jZ2 + position4;
                            long j6 = jZ;
                            long j7 = j5;
                            int i11 = w.f4543a;
                            long jR3 = w.R(j6, 1000000L, jW2, RoundingMode.DOWN);
                            oVar2.H(2);
                            int iA = oVar2.A();
                            int[] iArr = new int[iA];
                            long[] jArr = new long[iA];
                            long[] jArr2 = new long[iA];
                            long j8 = jR3;
                            long[] jArr3 = new long[iA];
                            int i12 = 0;
                            while (i12 < iA) {
                                int iH = oVar2.h();
                                if ((iH & Integer.MIN_VALUE) != 0) {
                                    throw D.a(null, "Unhandled indirect reference");
                                }
                                long jW3 = oVar2.w();
                                iArr[i12] = iH & Integer.MAX_VALUE;
                                jArr3[i12] = j7;
                                jArr2[i12] = j8;
                                j6 += jW3;
                                int i13 = i12;
                                long[] jArr4 = jArr;
                                long[] jArr5 = jArr2;
                                long jR4 = w.R(j6, 1000000L, jW2, RoundingMode.DOWN);
                                jArr4[i13] = jR4 - jArr5[i13];
                                oVar2.H(4);
                                jArr3 = jArr3;
                                iA = iA;
                                jArr = jArr4;
                                i12 = i13 + 1;
                                jArr2 = jArr5;
                                j7 += (long) iArr[i13];
                                jR3 = jR3;
                                j8 = jR4;
                            }
                            Pair pairCreate = Pair.create(Long.valueOf(jR3), new C0108k(iArr, jArr3, jArr, jArr2));
                            this.f3819B = ((Long) pairCreate.first).longValue();
                            this.f3826I.s((T.C) pairCreate.second);
                            this.f3829L = true;
                        } else if (i10 == 1701671783 && this.f3827J.length != 0) {
                            oVar2.G(8);
                            int iC2 = f.c(oVar2.h());
                            long j9 = -9223372036854775807L;
                            if (iC2 == 0) {
                                strP = oVar2.p();
                                strP.getClass();
                                strP2 = oVar2.p();
                                strP2.getClass();
                                long jW4 = oVar2.w();
                                long jW5 = oVar2.w();
                                RoundingMode roundingMode = RoundingMode.DOWN;
                                jR = w.R(jW5, 1000000L, jW4, roundingMode);
                                long j10 = this.f3819B;
                                jA = j10 != -9223372036854775807L ? j10 + jR : -9223372036854775807L;
                                jR2 = w.R(oVar2.w(), 1000L, jW4, roundingMode);
                                jW = oVar2.w();
                            } else if (iC2 != 1) {
                                z.k(iC2, "Skipping unsupported emsg version: ", "FragmentedMp4Extractor");
                            } else {
                                long jW6 = oVar2.w();
                                long jZ3 = oVar2.z();
                                RoundingMode roundingMode2 = RoundingMode.DOWN;
                                long jR5 = w.R(jZ3, 1000000L, jW6, roundingMode2);
                                long jR6 = w.R(oVar2.w(), 1000L, jW6, roundingMode2);
                                long jW7 = oVar2.w();
                                strP = oVar2.p();
                                strP.getClass();
                                strP2 = oVar2.p();
                                strP2.getClass();
                                jR2 = jR6;
                                jW = jW7;
                                jA = jR5;
                                jR = -9223372036854775807L;
                            }
                            String str = strP;
                            String str2 = strP2;
                            byte[] bArr2 = new byte[oVar2.a()];
                            oVar2.f(bArr2, 0, oVar2.a());
                            p044r.o oVar3 = new p044r.o(this.f3841l.V(new a(str, str2, jR2, jW, bArr2)));
                            int iA2 = oVar3.a();
                            I[] iArr2 = this.f3827J;
                            int length = iArr2.length;
                            int i14 = 0;
                            while (i14 < length) {
                                I i15 = iArr2[i14];
                                oVar3.G(0);
                                i15.c(oVar3, iA2, 0);
                                i14++;
                                j9 = j9;
                            }
                            if (jA == j9) {
                                arrayDeque.addLast(new i(iA2, jR, true));
                                this.f3853y += iA2;
                            } else if (!arrayDeque.isEmpty()) {
                                arrayDeque.addLast(new i(iA2, jA, false));
                                this.f3853y += iA2;
                            } else if (tVar == null || tVar.e()) {
                                if (tVar != null) {
                                    jA = tVar.a(jA);
                                }
                                long j11 = jA;
                                for (I i16 : this.f3827J) {
                                    i16.d(j11, 1, iA2, 0, null);
                                }
                            } else {
                                arrayDeque.addLast(new i(iA2, jA, false));
                                this.f3853y += iA2;
                            }
                        }
                    } else {
                        pVar.q(i9);
                    }
                    f(pVar.getPosition());
                }
            } else {
                int i17 = this.f3850v;
                p044r.o oVar4 = this.m;
                if (i17 == 0) {
                    if (!pVar.g(oVar4.f4528a, 0, 8, true)) {
                        rVar.b(0);
                        return -1;
                    }
                    this.f3850v = 8;
                    oVar4.G(0);
                    this.f3849u = oVar4.w();
                    this.f3848t = oVar4.h();
                }
                long j12 = this.f3849u;
                if (j12 == 1) {
                    pVar.readFully(oVar4.f4528a, 8, 8);
                    this.f3850v += 8;
                    this.f3849u = oVar4.z();
                } else if (j12 == 0) {
                    long length2 = pVar.getLength();
                    if (length2 == -1 && !arrayDeque2.isEmpty()) {
                        length2 = ((p046s.b) arrayDeque2.peek()).f4653l;
                    }
                    if (length2 != -1) {
                        this.f3849u = (length2 - pVar.getPosition()) + ((long) this.f3850v);
                    }
                }
                if (this.f3849u < this.f3850v) {
                    throw D.c("Atom size less than header length (unsupported).");
                }
                long position5 = pVar.getPosition() - ((long) this.f3850v);
                int i18 = this.f3848t;
                if ((i18 == 1836019558 || i18 == 1835295092) && !this.f3829L) {
                    this.f3826I.s(new T.t(this.f3818A, position5));
                    this.f3829L = true;
                }
                if (this.f3848t == 1836019558) {
                    int size3 = sparseArray.size();
                    for (int i19 = 0; i19 < size3; i19++) {
                        t tVar5 = ((j) sparseArray.valueAt(i19)).f3805b;
                        tVar5.getClass();
                        tVar5.f3921c = position5;
                        tVar5.f3920b = position5;
                    }
                }
                int i20 = this.f3848t;
                if (i20 == 1835295092) {
                    this.f3820C = null;
                    this.f3852x = position5 + this.f3849u;
                    this.f3847s = 2;
                } else if (i20 == 1836019574 || i20 == 1953653099 || i20 == 1835297121 || i20 == 1835626086 || i20 == 1937007212 || i20 == 1836019558 || i20 == 1953653094 || i20 == 1836475768 || i20 == 1701082227) {
                    long position6 = (pVar.getPosition() + this.f3849u) - 8;
                    arrayDeque2.push(new p046s.b(position6, this.f3848t));
                    if (this.f3849u == this.f3850v) {
                        f(position6);
                    } else {
                        this.f3847s = 0;
                        this.f3850v = 0;
                    }
                } else if (i20 == 1751411826 || i20 == 1835296868 || i20 == 1836476516 || i20 == 1936286840 || i20 == 1937011556 || i20 == 1937011827 || i20 == 1668576371 || i20 == 1937011555 || i20 == 1937011578 || i20 == 1937013298 || i20 == 1937007471 || i20 == 1668232756 || i20 == 1937011571 || i20 == 1952867444 || i20 == 1952868452 || i20 == 1953196132 || i20 == 1953654136 || i20 == 1953658222 || i20 == 1886614376 || i20 == 1935763834 || i20 == 1935763823 || i20 == 1936027235 || i20 == 1970628964 || i20 == 1935828848 || i20 == 1936158820 || i20 == 1701606260 || i20 == 1835362404 || i20 == 1701671783) {
                    if (this.f3850v != 8) {
                        throw D.c("Leaf atom defines extended atom size (unsupported).");
                    }
                    if (this.f3849u > 2147483647L) {
                        throw D.c("Leaf atom with length > 2147483647 (unsupported).");
                    }
                    p044r.o oVar5 = new p044r.o((int) this.f3849u);
                    System.arraycopy(oVar4.f4528a, 0, oVar5.f4528a, 0, 8);
                    this.f3851w = oVar5;
                    this.f3847s = 1;
                } else {
                    if (this.f3849u > 2147483647L) {
                        throw D.c("Skipping atom with length > 2147483647 (unsupported).");
                    }
                    this.f3851w = null;
                    this.f3847s = 1;
                }
            }
        }
        t tVar6 = jVar.f3805b;
        int i21 = this.f3847s;
        int i22 = this.f3831b;
        if (i21 == 3) {
            this.f3821D = !jVar.f3815l ? jVar.f3807d.f3938d[jVar.f3809f] : tVar6.f3926h[jVar.f3809f];
            this.f3824G = (i22 & 64) == 0 || !Objects.equals(jVar.f3807d.f3935a.f3908g.f4139n, "video/avc");
            if (jVar.f3809f < jVar.f3812i) {
                pVar.q(this.f3821D);
                s sVarB = jVar.b();
                if (sVarB != null) {
                    p044r.o oVar6 = tVar6.f3931n;
                    int i23 = sVarB.f3917d;
                    if (i23 != 0) {
                        oVar6.H(i23);
                    }
                    int i24 = jVar.f3809f;
                    if (tVar6.f3929k && tVar6.f3930l[i24]) {
                        oVar6.H(oVar6.A() * 6);
                    }
                }
                if (!jVar.c()) {
                    this.f3820C = null;
                }
                this.f3847s = 3;
                return 0;
            }
            if (jVar.f3807d.f3935a.f3909h == 1) {
                this.f3821D -= 8;
                pVar.q(i2);
            }
            if ("audio/ac4".equals(jVar.f3807d.f3935a.f3908g.f4139n)) {
                this.f3822E = jVar.d(this.f3821D, 7);
                int i25 = this.f3821D;
                p044r.o oVar7 = this.f3839j;
                AbstractC0099b.i(i25, oVar7);
                jVar.f3804a.c(oVar7, 7, 0);
                this.f3822E += 7;
            } else {
                this.f3822E = jVar.d(this.f3821D, 0);
            }
            this.f3821D += this.f3822E;
            this.f3847s = 4;
            this.f3823F = 0;
        }
        u uVar = jVar.f3807d;
        r rVar3 = uVar.f3935a;
        I i26 = jVar.f3804a;
        long jA2 = jVar.f3815l ? tVar6.f3927i[jVar.f3809f] : uVar.f3940f[jVar.f3809f];
        if (tVar != null) {
            jA2 = tVar.a(jA2);
        }
        int i27 = rVar3.f3912k;
        C0136n c0136n = rVar3.f3908g;
        if (i27 == 0) {
            i3 = i22;
            while (true) {
                int i28 = this.f3822E;
                int i29 = this.f3821D;
                if (i28 >= i29) {
                    break;
                }
                this.f3822E += i26.b(pVar, i29 - i28, false);
            }
        } else {
            p044r.o oVar8 = this.f3836g;
            byte[] bArr3 = oVar8.f4528a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i30 = i27 + 1;
            int i31 = 4 - i27;
            r rVar4 = rVar;
            while (true) {
                i3 = i22;
                if (this.f3822E >= this.f3821D) {
                    break;
                }
                int i32 = this.f3823F;
                if (i32 == 0) {
                    pVar.readFully(bArr3, i31, i30);
                    oVar8.G(0);
                    int iH2 = oVar8.h();
                    bArr = bArr3;
                    if (iH2 < 1) {
                        throw D.a(null, "Invalid NAL length");
                    }
                    this.f3823F = iH2 - 1;
                    p044r.o oVar9 = this.f3835f;
                    oVar9.G(0);
                    i4 = i31;
                    i26.c(oVar9, 4, 0);
                    i26.c(oVar8, 1, 0);
                    if (this.f3828K.length > 0) {
                        byte b2 = bArr[4];
                        String str3 = c0136n.f4139n;
                        String str4 = c0136n.f4137k;
                        if (Objects.equals(str3, "video/avc") || C.b(str4, "video/avc") != null) {
                            i5 = i30;
                            if ((b2 & 31) != 6) {
                            }
                            this.f3825H = z;
                            this.f3822E += 5;
                            this.f3821D += i4;
                            if (this.f3824G && Objects.equals(jVar.f3807d.f3935a.f3908g.f4139n, "video/avc") && p046s.o.c(bArr[4])) {
                                this.f3824G = true;
                            }
                        } else {
                            i5 = i30;
                        }
                        boolean z3 = (Objects.equals(c0136n.f4139n, "video/hevc") || C.b(str4, "video/hevc") != null) && ((b2 & 126) >> 1) == 39;
                        this.f3825H = z3;
                        this.f3822E += 5;
                        this.f3821D += i4;
                        if (this.f3824G) {
                        }
                    } else {
                        i5 = i30;
                    }
                    this.f3825H = z3;
                    this.f3822E += 5;
                    this.f3821D += i4;
                    if (this.f3824G) {
                    }
                } else {
                    bArr = bArr3;
                    i4 = i31;
                    i5 = i30;
                    if (this.f3825H) {
                        p044r.o oVar10 = this.f3837h;
                        oVar10.D(i32);
                        pVar.readFully(oVar10.f4528a, 0, this.f3823F);
                        i26.c(oVar10, this.f3823F, 0);
                        iB = this.f3823F;
                        int iK = p046s.o.k(oVar10.f4528a, oVar10.f4530c);
                        oVar10.G((Objects.equals(c0136n.f4139n, "video/hevc") || C.b(c0136n.f4137k, "video/hevc") != null) ? 1 : 0);
                        oVar10.F(iK);
                        int i33 = c0136n.f4141p;
                        if (i33 == -1) {
                            rVar2 = rVar4;
                            if (rVar2.f4721e != 0) {
                                rVar2.f4721e = 0;
                                rVar2.b(0);
                            }
                        } else {
                            rVar2 = rVar4;
                            if (rVar2.f4721e != i33) {
                                p044r.k.g(i33 >= 0);
                                rVar2.f4721e = i33;
                                rVar2.b(i33);
                            }
                        }
                        rVar2.a(jA2, oVar10);
                        if ((jVar.a() & 4) != 0) {
                            rVar2.b(0);
                        }
                    } else {
                        rVar2 = rVar4;
                        iB = i26.b(pVar, i32, false);
                    }
                    this.f3822E += iB;
                    this.f3823F -= iB;
                    rVar4 = rVar2;
                }
                i31 = i4;
                i22 = i3;
                bArr3 = bArr;
                i30 = i5;
            }
        }
        int iA3 = jVar.a();
        if ((i3 & 64) != 0 && !this.f3824G) {
            iA3 |= 67108864;
        }
        int i34 = iA3;
        s sVarB2 = jVar.b();
        long j13 = jA2;
        i26.d(j13, i34, this.f3821D, 0, sVarB2 != null ? sVarB2.f3916c : null);
        while (!arrayDeque.isEmpty()) {
            i iVar = (i) arrayDeque.removeFirst();
            this.f3853y -= iVar.f3803c;
            long jA3 = iVar.f3801a;
            if (iVar.f3802b) {
                jA3 += j13;
            }
            if (tVar != null) {
                jA3 = tVar.a(jA3);
            }
            long j14 = jA3;
            for (I i35 : this.f3827J) {
                i35.d(j14, 1, iVar.f3803c, this.f3853y, null);
            }
        }
        if (!jVar.c()) {
            this.f3820C = null;
        }
        this.f3847s = 3;
        return 0;
    }

    @Override // T.o
    public final void release() {
    }
}
