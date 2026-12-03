package p038o0;

import A.c;
import E.B;
import T.K;
import T.L;
import T.q;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p044r.n;
import p044r.o;
import p044r.t;
import p044r.w;
import p060z0.A;
import p060z0.C;
import p060z0.D;
import p060z0.E;
import p060z0.F;

/* JADX INFO: loaded from: classes.dex */
public final class j implements A {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4274j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f4275k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f4276l;
    public final Cloneable m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f4277n;

    /* JADX WARN: Multi-variable type inference failed */
    public j(T.A a2, c cVar, byte[] bArr, L[] lArr, int i2) {
        this.f4275k = a2;
        this.f4276l = cVar;
        this.m = bArr;
        this.f4277n = lArr;
        this.f4274j = i2;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0141  */
    @Override // p060z0.A
    public void c(o oVar) {
        t tVar;
        t tVar2;
        SparseArray sparseArray;
        int i2;
        K k2;
        char c2;
        SparseArray sparseArray2 = (SparseArray) this.f4276l;
        SparseIntArray sparseIntArray = (SparseIntArray) this.m;
        K k3 = (K) this.f4275k;
        C c3 = (C) this.f4277n;
        SparseArray sparseArray3 = c3.f5925h;
        SparseBooleanArray sparseBooleanArray = c3.f5926i;
        B b2 = c3.f5923f;
        List list = c3.f5920c;
        int i3 = c3.f5918a;
        if (oVar.u() == 2) {
            if (i3 == 1 || i3 == 2 || c3.f5930n == 1) {
                tVar = (t) list.get(0);
            } else {
                tVar = new t(((t) list.get(0)).d());
                list.add(tVar);
            }
            if ((oVar.u() & 128) != 0) {
                oVar.H(1);
                int iA = oVar.A();
                oVar.H(3);
                oVar.f(k3.f2289b, 0, 2);
                k3.q(0);
                k3.t(3);
                c3.f5936t = k3.i(13);
                oVar.f(k3.f2289b, 0, 2);
                k3.q(0);
                k3.t(4);
                oVar.H(k3.i(12));
                if (i3 == 2 && c3.f5934r == null) {
                    F fD = b2.d(21, new n(21, null, 0, null, w.f4548f));
                    c3.f5934r = fD;
                    if (fD != null) {
                        fD.b(tVar, c3.m, new E(iA, 21, 8192));
                    }
                }
                sparseArray2.clear();
                sparseIntArray.clear();
                int iA2 = oVar.a();
                while (iA2 > 0) {
                    oVar.f(k3.f2289b, 0, 5);
                    k3.q(0);
                    int i4 = k3.i(8);
                    k3.t(3);
                    int i5 = k3.i(13);
                    k3.t(4);
                    int i6 = k3.i(12);
                    int i7 = oVar.f4529b;
                    int i8 = i7 + i6;
                    int i9 = -1;
                    String strTrim = null;
                    ArrayList arrayList = null;
                    int iU = 0;
                    int i10 = iA2;
                    while (true) {
                        if (oVar.f4529b >= i8) {
                            k2 = k3;
                            break;
                        }
                        int iU2 = oVar.u();
                        k2 = k3;
                        int iU3 = oVar.f4529b + oVar.u();
                        if (iU3 > i8) {
                            break;
                        }
                        SparseArray sparseArray4 = sparseArray3;
                        if (iU2 == 5) {
                            long jW = oVar.w();
                            if (jW == 1094921523) {
                                i9 = 129;
                            } else if (jW == 1161904947) {
                                i9 = 135;
                            } else if (jW == 1094921524) {
                                i9 = 172;
                            } else if (jW == 1212503619) {
                                i9 = 36;
                            }
                        } else if (iU2 == 106) {
                            iU3 = iU3;
                            i9 = 129;
                        } else if (iU2 == 122) {
                            i9 = 135;
                            iU3 = iU3;
                        } else if (iU2 == 127) {
                            int iU4 = oVar.u();
                            if (iU4 == 21) {
                                i9 = 172;
                            } else if (iU4 == 14) {
                                i9 = 136;
                            } else if (iU4 == 33) {
                                i9 = 139;
                            }
                        } else if (iU2 == 123) {
                            i9 = 138;
                        } else if (iU2 == 10) {
                            strTrim = oVar.s(3, StandardCharsets.UTF_8).trim();
                            iU = oVar.u();
                        } else if (iU2 == 89) {
                            ArrayList arrayList2 = new ArrayList();
                            while (oVar.f4529b < iU3) {
                                String strTrim2 = oVar.s(3, StandardCharsets.UTF_8).trim();
                                oVar.u();
                                t tVar3 = tVar;
                                byte[] bArr = new byte[4];
                                oVar.f(bArr, 0, 4);
                                arrayList2.add(new D(strTrim2, bArr));
                                tVar = tVar3;
                                iU3 = iU3;
                                iA = iA;
                            }
                            iU3 = iU3;
                            iA = iA;
                            tVar = tVar;
                            arrayList = arrayList2;
                            i9 = 89;
                        } else {
                            iU3 = iU3;
                            iA = iA;
                            tVar = tVar;
                            if (iU2 == 111) {
                                i9 = 257;
                            }
                        }
                        oVar.H(iU3 - oVar.f4529b);
                        tVar = tVar;
                        k3 = k2;
                        sparseArray3 = sparseArray4;
                        iA = iA;
                    }
                    SparseArray sparseArray5 = sparseArray3;
                    int i11 = iA;
                    t tVar4 = tVar;
                    oVar.G(i8);
                    n nVar = new n(i9, strTrim, iU, arrayList, Arrays.copyOfRange(oVar.f4528a, i7, i8));
                    if (i4 == 6 || i4 == 5) {
                        i4 = i9;
                    }
                    int i12 = i10 - (i6 + 5);
                    int i13 = i3 == 2 ? i4 : i5;
                    if (sparseBooleanArray.get(i13)) {
                        c2 = 21;
                    } else {
                        c2 = 21;
                        F fD2 = (i3 == 2 && i4 == 21) ? c3.f5934r : b2.d(i4, nVar);
                        if (i3 != 2 || i5 < sparseIntArray.get(i13, 8192)) {
                            sparseIntArray.put(i13, i5);
                            sparseArray2.put(i13, fD2);
                        }
                    }
                    iA2 = i12;
                    tVar = tVar4;
                    k3 = k2;
                    sparseArray3 = sparseArray5;
                    iA = i11;
                }
                SparseArray sparseArray6 = sparseArray3;
                int i14 = iA;
                t tVar5 = tVar;
                int size = sparseIntArray.size();
                int i15 = 0;
                while (i15 < size) {
                    int iKeyAt = sparseIntArray.keyAt(i15);
                    int iValueAt = sparseIntArray.valueAt(i15);
                    sparseBooleanArray.put(iKeyAt, true);
                    c3.f5927j.put(iValueAt, true);
                    F f2 = (F) sparseArray2.valueAt(i15);
                    if (f2 != null) {
                        if (f2 != c3.f5934r) {
                            i2 = i14;
                            tVar2 = tVar5;
                            f2.b(tVar2, c3.m, new E(i2, iKeyAt, 8192));
                        } else {
                            tVar2 = tVar5;
                            i2 = i14;
                        }
                        sparseArray = sparseArray6;
                        sparseArray.put(iValueAt, f2);
                    } else {
                        tVar2 = tVar5;
                        sparseArray = sparseArray6;
                        i2 = i14;
                    }
                    i15++;
                    sparseArray6 = sparseArray;
                    i14 = i2;
                    tVar5 = tVar2;
                }
                SparseArray sparseArray7 = sparseArray6;
                if (i3 == 2) {
                    if (c3.f5931o) {
                        return;
                    }
                    c3.m.k();
                    c3.f5930n = 0;
                    c3.f5931o = true;
                    return;
                }
                sparseArray7.remove(this.f4274j);
                int i16 = i3 == 1 ? 0 : c3.f5930n - 1;
                c3.f5930n = i16;
                if (i16 == 0) {
                    c3.m.k();
                    c3.f5931o = true;
                }
            }
        }
    }

    public j(C c2, int i2) {
        this.f4277n = c2;
        this.f4275k = new K(new byte[5], 5);
        this.f4276l = new SparseArray();
        this.m = new SparseIntArray();
        this.f4274j = i2;
    }

    @Override // p060z0.A
    public void b(t tVar, q qVar, E e2) {
    }
}
