package p060z0;

import B.z;
import T.I;
import T.K;
import T.q;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import p037o.C;
import p037o.C0128f;
import p037o.C0135m;
import p044r.a;
import p044r.k;
import p044r.o;
import p044r.w;
import p046s.m;
import p046s.n;
import p046s.r;
import p052v.G;

/* JADX INFO: loaded from: classes.dex */
public final class p implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C.p f6096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6098c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f6102g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f6104i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public I f6105j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public o f6106k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f6107l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f6108n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f6103h = new boolean[3];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G f6099d = new G(7);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G f6100e = new G(8);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final G f6101f = new G(6);
    public long m = -9223372036854775807L;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final o f6109o = new o();

    public p(C.p pVar, boolean z2, boolean z3) {
        this.f6096a = pVar;
        this.f6097b = z2;
        this.f6098c = z3;
    }

    @Override // p060z0.h
    public final void a() {
        this.f6102g = 0L;
        this.f6108n = false;
        this.m = -9223372036854775807L;
        p046s.o.a(this.f6103h);
        this.f6099d.d();
        this.f6100e.d();
        this.f6101f.d();
        ((r) this.f6096a.f340l).b(0);
        o oVar = this.f6106k;
        if (oVar != null) {
            oVar.f6088k = false;
            oVar.f6091o = false;
            n nVar = oVar.f6090n;
            nVar.f6064b = false;
            nVar.f6063a = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0102  */
    /* JADX WARN: Code duplicated, block: B:59:0x0104  */
    /* JADX WARN: Code duplicated, block: B:61:0x0107  */
    /* JADX WARN: Code duplicated, block: B:64:0x010e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0113  */
    /* JADX WARN: Code duplicated, block: B:68:0x0118  */
    /* JADX WARN: Code duplicated, block: B:71:0x011f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0135  */
    /* JADX WARN: Code duplicated, block: B:81:0x0137  */
    public final void b(byte[] bArr, int i2, int i3) {
        boolean zH;
        boolean zH2;
        boolean z2;
        boolean z3;
        int iM;
        int i4;
        int iN;
        int iN2;
        int i5;
        int iN3;
        if (!this.f6107l || this.f6106k.f6080c) {
            this.f6099d.a(bArr, i2, i3);
            this.f6100e.a(bArr, i2, i3);
        }
        this.f6101f.a(bArr, i2, i3);
        o oVar = this.f6106k;
        SparseArray sparseArray = oVar.f6082e;
        K k2 = oVar.f6083f;
        if (oVar.f6088k) {
            int i6 = i3 - i2;
            byte[] bArr2 = oVar.f6084g;
            int length = bArr2.length;
            int i7 = oVar.f6085h + i6;
            if (length < i7) {
                oVar.f6084g = Arrays.copyOf(bArr2, i7 * 2);
            }
            System.arraycopy(bArr, i2, oVar.f6084g, oVar.f6085h, i6);
            int i8 = oVar.f6085h + i6;
            oVar.f6085h = i8;
            k2.f2289b = oVar.f6084g;
            k2.f2291d = 0;
            k2.f2290c = i8;
            k2.f2292e = 0;
            k2.a();
            if (k2.d(8)) {
                k2.s();
                int i9 = k2.i(2);
                k2.t(5);
                if (k2.e()) {
                    k2.m();
                    if (k2.e()) {
                        int iM2 = k2.m();
                        if (!oVar.f6080c) {
                            oVar.f6088k = false;
                            n nVar = oVar.f6090n;
                            nVar.f6067e = iM2;
                            nVar.f6064b = true;
                            return;
                        }
                        if (k2.e()) {
                            int iM3 = k2.m();
                            if (sparseArray.indexOfKey(iM3) < 0) {
                                oVar.f6088k = false;
                                return;
                            }
                            m mVar = (m) sparseArray.get(iM3);
                            SparseArray sparseArray2 = oVar.f6081d;
                            int i10 = mVar.f4691a;
                            boolean z4 = mVar.f4692b;
                            n nVar2 = (n) sparseArray2.get(i10);
                            boolean z5 = nVar2.f4702j;
                            int i11 = nVar2.f4705n;
                            int i12 = nVar2.f4704l;
                            if (z5) {
                                if (!k2.d(2)) {
                                    return;
                                } else {
                                    k2.t(2);
                                }
                            }
                            if (k2.d(i12)) {
                                int i13 = k2.i(i12);
                                if (!nVar2.f4703k) {
                                    if (k2.d(1)) {
                                        zH = k2.h();
                                        if (!zH) {
                                            zH2 = false;
                                        } else {
                                            if (!k2.d(1)) {
                                                return;
                                            }
                                            zH2 = k2.h();
                                            z2 = true;
                                        }
                                        if (oVar.f6086i == 5) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            iM = 0;
                                        } else if (!k2.e()) {
                                            return;
                                        } else {
                                            iM = k2.m();
                                        }
                                        i4 = nVar2.m;
                                        if (i4 == 0) {
                                            if (i4 == 1 || nVar2.f4706o) {
                                                iN = 0;
                                                iN2 = 0;
                                                i5 = 0;
                                            } else {
                                                if (!k2.e()) {
                                                    return;
                                                }
                                                iN3 = k2.n();
                                                if (!z4 || zH) {
                                                    iN = 0;
                                                    iN2 = 0;
                                                } else {
                                                    if (!k2.e()) {
                                                        return;
                                                    }
                                                    iN2 = k2.n();
                                                    iN = 0;
                                                }
                                                i5 = 0;
                                            }
                                            n nVar3 = oVar.f6090n;
                                            nVar3.f6065c = nVar2;
                                            nVar3.f6066d = i9;
                                            nVar3.f6067e = iM2;
                                            nVar3.f6068f = i13;
                                            nVar3.f6069g = iM3;
                                            nVar3.f6070h = zH;
                                            nVar3.f6071i = z2;
                                            nVar3.f6072j = zH2;
                                            nVar3.f6073k = z3;
                                            nVar3.f6074l = iM;
                                            nVar3.m = i5;
                                            nVar3.f6075n = iN;
                                            nVar3.f6076o = iN3;
                                            nVar3.f6077p = iN2;
                                            nVar3.f6063a = true;
                                            nVar3.f6064b = true;
                                            oVar.f6088k = false;
                                        }
                                        if (!k2.d(i11)) {
                                            return;
                                        }
                                        i5 = k2.i(i11);
                                        if (z4 || zH) {
                                            iN = 0;
                                        } else if (!k2.e()) {
                                            return;
                                        } else {
                                            iN = k2.n();
                                        }
                                        iN2 = 0;
                                        iN3 = 0;
                                        n nVar4 = oVar.f6090n;
                                        nVar4.f6065c = nVar2;
                                        nVar4.f6066d = i9;
                                        nVar4.f6067e = iM2;
                                        nVar4.f6068f = i13;
                                        nVar4.f6069g = iM3;
                                        nVar4.f6070h = zH;
                                        nVar4.f6071i = z2;
                                        nVar4.f6072j = zH2;
                                        nVar4.f6073k = z3;
                                        nVar4.f6074l = iM;
                                        nVar4.m = i5;
                                        nVar4.f6075n = iN;
                                        nVar4.f6076o = iN3;
                                        nVar4.f6077p = iN2;
                                        nVar4.f6063a = true;
                                        nVar4.f6064b = true;
                                        oVar.f6088k = false;
                                    }
                                    return;
                                }
                                zH = false;
                                zH2 = false;
                                z2 = zH2;
                                if (oVar.f6086i == 5) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    iM = 0;
                                } else if (!k2.e()) {
                                    return;
                                } else {
                                    iM = k2.m();
                                }
                                i4 = nVar2.m;
                                if (i4 == 0) {
                                    if (i4 == 1) {
                                    }
                                    iN = 0;
                                    iN2 = 0;
                                    i5 = 0;
                                } else {
                                    if (!k2.d(i11)) {
                                        return;
                                    }
                                    i5 = k2.i(i11);
                                    if (z4) {
                                        iN = 0;
                                    } else {
                                        iN = 0;
                                    }
                                    iN2 = 0;
                                }
                                iN3 = 0;
                                n nVar5 = oVar.f6090n;
                                nVar5.f6065c = nVar2;
                                nVar5.f6066d = i9;
                                nVar5.f6067e = iM2;
                                nVar5.f6068f = i13;
                                nVar5.f6069g = iM3;
                                nVar5.f6070h = zH;
                                nVar5.f6071i = z2;
                                nVar5.f6072j = zH2;
                                nVar5.f6073k = z3;
                                nVar5.f6074l = iM;
                                nVar5.m = i5;
                                nVar5.f6075n = iN;
                                nVar5.f6076o = iN3;
                                nVar5.f6077p = iN2;
                                nVar5.f6063a = true;
                                nVar5.f6064b = true;
                                oVar.f6088k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0060  */
    /* JADX WARN: Code duplicated, block: B:97:0x027e  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p060z0.h
    public final void c(o oVar) {
        int i2;
        int i3;
        byte[] bArr;
        int i4;
        int i5;
        long j2;
        boolean z2;
        long j3;
        int i6;
        long j4;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z3;
        k.h(this.f6105j);
        int i12 = w.f4543a;
        int i13 = oVar.f4529b;
        int i14 = oVar.f4530c;
        byte[] bArr2 = oVar.f4528a;
        this.f6102g += (long) oVar.a();
        int i15 = 0;
        this.f6105j.c(oVar, oVar.a(), 0);
        while (true) {
            int iB = p046s.o.b(bArr2, i13, i14, this.f6103h);
            if (iB == i14) {
                b(bArr2, i13, i14);
                return;
            }
            int i16 = iB + 3;
            int i17 = bArr2[i16] & 31;
            int i18 = iB - i13;
            if (i18 > 0) {
                b(bArr2, i13, iB);
            }
            int i19 = i14 - iB;
            long j5 = this.f6102g - ((long) i19);
            int i20 = i18 < 0 ? -i18 : i15;
            long j6 = this.m;
            r rVar = (r) this.f6096a.f340l;
            boolean z4 = this.f6107l;
            G g2 = this.f6099d;
            G g3 = this.f6100e;
            if (!z4 || this.f6106k.f6080c) {
                g2.b(i20);
                g3.b(i20);
                if (this.f6107l) {
                    i2 = i19;
                    i3 = i14;
                    bArr = bArr2;
                    i4 = i16;
                    i5 = i17;
                    j2 = j5;
                    if (g2.f4989c) {
                        n nVarI = p046s.o.i((byte[]) g2.f4991e, 3, g2.f4990d);
                        int i21 = nVarI.f4710s;
                        rVar.getClass();
                        k.g(i21 >= 0);
                        rVar.f4721e = i21;
                        rVar.b(i21);
                        this.f6106k.f6081d.append(nVarI.f4696d, nVarI);
                        g2.d();
                    } else if (g3.f4989c) {
                        K k2 = new K((byte[]) g3.f4991e, 4, g3.f4990d);
                        int iM = k2.m();
                        int iM2 = k2.m();
                        k2.s();
                        this.f6106k.f6082e.append(iM, new m(iM, iM2, k2.h()));
                        g3.d();
                    }
                } else if (g2.f4989c && g3.f4989c) {
                    ArrayList arrayList = new ArrayList();
                    i2 = i19;
                    arrayList.add(Arrays.copyOf((byte[]) g2.f4991e, g2.f4990d));
                    arrayList.add(Arrays.copyOf((byte[]) g3.f4991e, g3.f4990d));
                    i3 = i14;
                    n nVarI2 = p046s.o.i((byte[]) g2.f4991e, 3, g2.f4990d);
                    int i22 = nVarI2.f4710s;
                    bArr = bArr2;
                    i4 = i16;
                    j2 = j5;
                    K k3 = new K((byte[]) g3.f4991e, 4, g3.f4990d);
                    int iM3 = k3.m();
                    int iM4 = k3.m();
                    k3.s();
                    m mVar = new m(iM3, iM4, k3.h());
                    String strA = a.a(nVarI2.f4693a, nVarI2.f4694b, nVarI2.f4695c);
                    I i23 = this.f6105j;
                    C0135m c0135m = new C0135m();
                    i5 = i17;
                    c0135m.f4089a = this.f6104i;
                    c0135m.m = C.m("video/avc");
                    c0135m.f4098j = strA;
                    c0135m.f4107t = nVarI2.f4697e;
                    c0135m.f4108u = nVarI2.f4698f;
                    c0135m.f4078A = new C0128f(nVarI2.f4707p, nVarI2.f4708q, nVarI2.f4709r, nVarI2.f4700h + 8, nVarI2.f4701i + 8, null);
                    c0135m.f4111x = nVarI2.f4699g;
                    c0135m.f4103p = arrayList;
                    c0135m.f4102o = i22;
                    z.p(c0135m, i23);
                    this.f6107l = true;
                    rVar.getClass();
                    k.g(i22 >= 0);
                    rVar.f4721e = i22;
                    rVar.b(i22);
                    this.f6106k.f6081d.append(nVarI2.f4696d, nVarI2);
                    this.f6106k.f6082e.append(iM3, mVar);
                    g2.d();
                    g3.d();
                } else {
                    i2 = i19;
                    i3 = i14;
                    bArr = bArr2;
                    i4 = i16;
                    i5 = i17;
                    j2 = j5;
                }
            } else {
                i2 = i19;
                i3 = i14;
                bArr = bArr2;
                i4 = i16;
                i5 = i17;
                j2 = j5;
            }
            G g4 = this.f6101f;
            if (g4.b(i20)) {
                int iK = p046s.o.k((byte[]) g4.f4991e, g4.f4990d);
                byte[] bArr3 = (byte[]) g4.f4991e;
                o oVar2 = this.f6109o;
                oVar2.E(bArr3, iK);
                oVar2.G(4);
                rVar.a(j6, oVar2);
            }
            o oVar3 = this.f6106k;
            boolean z5 = this.f6107l;
            if (oVar3.f6086i == 9) {
                if (z5 && oVar3.f6091o) {
                    j3 = oVar3.f6087j;
                    i6 = i2 + ((int) (j2 - j3));
                    j4 = oVar3.f6093q;
                    if (j4 != -9223372036854775807L) {
                        oVar3.f6078a.d(j4, oVar3.f6094r ? 1 : 0, (int) (j3 - oVar3.f6092p), i6, null);
                    }
                }
                oVar3.f6092p = oVar3.f6087j;
                oVar3.f6093q = oVar3.f6089l;
                z2 = false;
                oVar3.f6094r = false;
                oVar3.f6091o = true;
            } else {
                if (oVar3.f6080c) {
                    n nVar = oVar3.f6090n;
                    n nVar2 = oVar3.m;
                    if (nVar.f6063a) {
                        if (nVar2.f6063a) {
                            n nVar3 = nVar.f6065c;
                            k.h(nVar3);
                            n nVar4 = nVar2.f6065c;
                            k.h(nVar4);
                            int i24 = nVar4.m;
                            if (nVar.f6068f != nVar2.f6068f || nVar.f6069g != nVar2.f6069g || nVar.f6070h != nVar2.f6070h || ((nVar.f6071i && nVar2.f6071i && nVar.f6072j != nVar2.f6072j) || (((i9 = nVar.f6066d) != (i10 = nVar2.f6066d) && (i9 == 0 || i10 == 0)) || (((i11 = nVar3.m) == 0 && i24 == 0 && (nVar.m != nVar2.m || nVar.f6075n != nVar2.f6075n)) || ((i11 == 1 && i24 == 1 && (nVar.f6076o != nVar2.f6076o || nVar.f6077p != nVar2.f6077p)) || (z3 = nVar.f6073k) != nVar2.f6073k || (z3 && nVar.f6074l != nVar2.f6074l)))))) {
                            }
                        }
                        if (z5) {
                            j3 = oVar3.f6087j;
                            i6 = i2 + ((int) (j2 - j3));
                            j4 = oVar3.f6093q;
                            if (j4 != -9223372036854775807L) {
                                oVar3.f6078a.d(j4, oVar3.f6094r ? 1 : 0, (int) (j3 - oVar3.f6092p), i6, null);
                            }
                        }
                        oVar3.f6092p = oVar3.f6087j;
                        oVar3.f6093q = oVar3.f6089l;
                        z2 = false;
                        oVar3.f6094r = false;
                        oVar3.f6091o = true;
                    }
                }
                z2 = false;
            }
            oVar3.a();
            if (oVar3.f6094r) {
                this.f6108n = z2;
            }
            long j7 = this.m;
            if (!this.f6107l || this.f6106k.f6080c) {
                i7 = i5;
                g2.e(i7);
                g3.e(i7);
            } else {
                i7 = i5;
            }
            g4.e(i7);
            o oVar4 = this.f6106k;
            boolean z6 = this.f6108n;
            oVar4.f6086i = i7;
            oVar4.f6089l = j7;
            oVar4.f6087j = j2;
            oVar4.f6095s = z6;
            if ((oVar4.f6079b && i7 == 1) || (oVar4.f6080c && (i7 == 5 || i7 == 1 || i7 == 2))) {
                n nVar5 = oVar4.m;
                oVar4.m = oVar4.f6090n;
                oVar4.f6090n = nVar5;
                i8 = 0;
                nVar5.f6064b = false;
                nVar5.f6063a = false;
                oVar4.f6085h = 0;
                oVar4.f6088k = true;
            } else {
                i8 = 0;
            }
            i15 = i8;
            i14 = i3;
            bArr2 = bArr;
            i13 = i4;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p060z0.h
    public final void d(boolean z2) {
        k.h(this.f6105j);
        int i2 = w.f4543a;
        if (z2) {
            ((r) this.f6096a.f340l).b(0);
            o oVar = this.f6106k;
            long j2 = this.f6102g;
            oVar.a();
            oVar.f6087j = j2;
            long j3 = oVar.f6093q;
            if (j3 != -9223372036854775807L) {
                boolean z3 = oVar.f6094r;
                oVar.f6078a.d(j3, z3 ? 1 : 0, (int) (j2 - oVar.f6092p), 0, null);
            }
            oVar.f6091o = false;
        }
    }

    @Override // p060z0.h
    public final void e(long j2, int i2) {
        this.m = j2;
        this.f6108n |= (i2 & 2) != 0;
    }

    @Override // p060z0.h
    public final void f(q qVar, E e2) {
        e2.a();
        e2.b();
        this.f6104i = e2.f5943e;
        e2.b();
        I iE = qVar.E(e2.f5942d, 2);
        this.f6105j = iE;
        this.f6106k = new o(iE, this.f6097b, this.f6098c);
        this.f6096a.i(qVar, e2);
    }
}
