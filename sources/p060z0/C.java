package p060z0;

import C.p;
import E.B;
import T.C0109l;
import T.K;
import T.o;
import T.q;
import T.s;
import Y.b;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p012e1.d;
import p031l1.n;
import p037o.D;
import p042q0.j;
import p044r.k;
import p044r.t;

/* JADX INFO: loaded from: classes.dex */
public final class C implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f5920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p044r.o f5921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseIntArray f5922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final B f5923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f5924g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SparseArray f5925h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SparseBooleanArray f5926i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SparseBooleanArray f5927j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final x f5928k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f5929l;
    public q m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5930n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5931o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5932p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5933q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public F f5934r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5935s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5936t;

    public C(int i2, int i3, j jVar, t tVar, B b2) {
        this.f5923f = b2;
        this.f5918a = i2;
        this.f5919b = i3;
        this.f5924g = jVar;
        if (i2 == 1 || i2 == 2) {
            this.f5920c = Collections.singletonList(tVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f5920c = arrayList;
            arrayList.add(tVar);
        }
        this.f5921d = new p044r.o(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.f5926i = sparseBooleanArray;
        this.f5927j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.f5925h = sparseArray;
        this.f5922e = new SparseIntArray();
        this.f5928k = new x(1);
        this.m = q.f2382g;
        this.f5936t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i4 = 0; i4 < size; i4++) {
            sparseArray.put(sparseArray2.keyAt(i4), (F) sparseArray2.valueAt(i4));
        }
        n nVar = new n();
        nVar.f3666k = this;
        nVar.f3665j = new K(new byte[4], 4);
        sparseArray.put(0, new B(nVar));
        this.f5934r = null;
    }

    @Override // T.o
    public final void a(long j2, long j3) {
        b bVar;
        long j4;
        SparseArray sparseArray = this.f5925h;
        List list = this.f5920c;
        k.g(this.f5918a != 2);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            t tVar = (t) list.get(i2);
            synchronized (tVar) {
                j4 = tVar.f4539b;
            }
            boolean z2 = j4 == -9223372036854775807L;
            if (!z2) {
                long jD = tVar.d();
                z2 = (jD == -9223372036854775807L || jD == 0 || jD == j3) ? false : true;
            }
            if (z2) {
                tVar.f(j3);
            }
        }
        if (j3 != 0 && (bVar = this.f5929l) != null) {
            bVar.d(j3);
        }
        this.f5921d.D(0);
        this.f5922e.clear();
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            ((F) sparseArray.valueAt(i3)).a();
        }
        this.f5935s = 0;
    }

    @Override // T.o
    public final void c(q qVar) {
        if ((this.f5919b & 1) == 0) {
            qVar = new p(qVar, this.f5924g);
        }
        this.m = qVar;
    }

    @Override // T.o
    public final boolean g(T.p pVar) throws EOFException, InterruptedIOException {
        byte[] bArr = this.f5921d.f4528a;
        C0109l c0109l = (C0109l) pVar;
        c0109l.x(bArr, 0, 940, false);
        for (int i2 = 0; i2 < 188; i2++) {
            int i3 = 0;
            while (true) {
                if (i3 >= 5) {
                    c0109l.q(i2);
                    return true;
                }
                if (bArr[(i3 * 188) + i2] != 71) {
                    break;
                }
                i3++;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [int] */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.util.SparseArray] */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.util.SparseBooleanArray] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [z0.F] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // T.o
    public final int i(T.p pVar, s sVar) throws D {
        T.p pVar2;
        ?? r2;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z2;
        long length = pVar.getLength();
        int i6 = this.f5918a;
        boolean z3 = i6 == 2;
        if (this.f5931o) {
            long j2 = -9223372036854775807L;
            x xVar = this.f5928k;
            if (length != -1 && !z3 && !xVar.f6206d) {
                int i7 = this.f5936t;
                t tVar = xVar.f6204b;
                p044r.o oVar = xVar.f6205c;
                if (i7 <= 0) {
                    xVar.a(pVar);
                    return 0;
                }
                if (xVar.f6208f) {
                    if (xVar.f6210h == -9223372036854775807L) {
                        xVar.a(pVar);
                        return 0;
                    }
                    if (xVar.f6207e) {
                        long j3 = xVar.f6209g;
                        if (j3 == -9223372036854775807L) {
                            xVar.a(pVar);
                            return 0;
                        }
                        xVar.f6211i = tVar.c(xVar.f6210h) - tVar.b(j3);
                        xVar.a(pVar);
                        return 0;
                    }
                    int iMin = (int) Math.min(112800, pVar.getLength());
                    long j4 = 0;
                    if (pVar.getPosition() != j4) {
                        sVar.f2383a = j4;
                        return 1;
                    }
                    oVar.D(iMin);
                    pVar.o();
                    pVar.B(oVar.f4528a, 0, iMin);
                    int i8 = oVar.f4530c;
                    for (int i9 = oVar.f4529b; i9 < i8; i9++) {
                        if (oVar.f4528a[i9] == 71) {
                            long jA = d.A(oVar, i9, i7);
                            if (jA != -9223372036854775807L) {
                                j2 = jA;
                                break;
                            }
                        }
                    }
                    xVar.f6209g = j2;
                    xVar.f6207e = true;
                    return 0;
                }
                long length2 = pVar.getLength();
                int iMin2 = (int) Math.min(112800, length2);
                long j5 = length2 - ((long) iMin2);
                if (pVar.getPosition() != j5) {
                    sVar.f2383a = j5;
                    return 1;
                }
                oVar.D(iMin2);
                pVar.o();
                pVar.B(oVar.f4528a, 0, iMin2);
                int i10 = oVar.f4529b;
                int i11 = oVar.f4530c;
                for (int i12 = i11 - 188; i12 >= i10; i12--) {
                    byte[] bArr = oVar.f4528a;
                    int i13 = 0;
                    for (int i14 = -4; i14 <= 4; i14++) {
                        int i15 = (i14 * 188) + i12;
                        if (i15 >= i10 && i15 < i11 && bArr[i15] == 71) {
                            i13++;
                            if (i13 == 5) {
                                long jA2 = d.A(oVar, i12, i7);
                                if (jA2 == -9223372036854775807L) {
                                    break;
                                }
                                j2 = jA2;
                                break;
                            }
                        } else {
                            i13 = 0;
                        }
                    }
                }
                xVar.f6210h = j2;
                xVar.f6208f = true;
                return 0;
            }
            if (this.f5932p) {
                i2 = 1;
                z2 = false;
                i3 = i6;
            } else {
                this.f5932p = true;
                long j6 = xVar.f6211i;
                if (j6 != -9223372036854775807L) {
                    t tVar2 = xVar.f6204b;
                    int i16 = this.f5936t;
                    B.k kVar = new B.k(19);
                    H.p pVar3 = new H.p();
                    pVar3.f802j = i16;
                    pVar3.f803k = tVar2;
                    pVar3.f804l = new p044r.o();
                    i2 = 1;
                    z2 = false;
                    i3 = i6;
                    b bVar = new b(kVar, pVar3, j6, 1 + j6, 0L, length, 188L, 940);
                    this.f5929l = bVar;
                    this.m.s(bVar.f2498a);
                } else {
                    i2 = 1;
                    z2 = false;
                    i3 = i6;
                    this.m.s(new T.t(j6));
                }
            }
            if (this.f5933q) {
                this.f5933q = z2;
                a(0L, 0L);
                if (pVar.getPosition() != 0) {
                    sVar.f2383a = 0L;
                    return i2;
                }
            }
            b bVar2 = this.f5929l;
            if (bVar2 != null && bVar2.f2500c != null) {
                return bVar2.b(pVar, sVar);
            }
            pVar2 = pVar;
            r2 = z2;
        } else {
            pVar2 = pVar;
            r2 = 0;
            i2 = 1;
            i3 = i6;
        }
        p044r.o oVar2 = this.f5921d;
        byte[] bArr2 = oVar2.f4528a;
        if (9400 - oVar2.f4529b < 188) {
            int iA = oVar2.a();
            if (iA > 0) {
                System.arraycopy(bArr2, oVar2.f4529b, bArr2, r2, iA);
            }
            oVar2.E(bArr2, iA);
        }
        while (true) {
            int iA2 = oVar2.a();
            ?? r7 = this.f5925h;
            if (iA2 >= 188) {
                int i17 = oVar2.f4529b;
                int i18 = oVar2.f4530c;
                byte[] bArr3 = oVar2.f4528a;
                int i19 = i17;
                while (i19 < i18 && bArr3[i19] != 71) {
                    i19++;
                }
                oVar2.G(i19);
                int i20 = i19 + 188;
                if (i20 > i18) {
                    int i21 = (i19 - i17) + this.f5935s;
                    this.f5935s = i21;
                    i4 = i3;
                    i5 = 2;
                    if (i4 == 2 && i21 > 376) {
                        throw D.a(null, "Cannot find sync byte. Most likely not a Transport Stream.");
                    }
                } else {
                    i4 = i3;
                    i5 = 2;
                    this.f5935s = r2;
                }
                int i22 = oVar2.f4530c;
                if (i20 > i22) {
                    return r2;
                }
                int iH = oVar2.h();
                if ((8388608 & iH) != 0) {
                    oVar2.G(i20);
                    return r2;
                }
                ?? r9 = (4194304 & iH) != 0 ? 1 : r2;
                int i23 = (2096896 & iH) >> 8;
                ?? r11 = (iH & 32) != 0 ? 1 : r2;
                ?? r8 = (iH & 16) != 0 ? (F) r7.get(i23) : 0;
                if (r8 == 0) {
                    oVar2.G(i20);
                    return r2;
                }
                if (i4 != i5) {
                    int i24 = iH & 15;
                    SparseIntArray sparseIntArray = this.f5922e;
                    int i25 = sparseIntArray.get(i23, i24 - 1);
                    sparseIntArray.put(i23, i24);
                    if (i25 == i24) {
                        oVar2.G(i20);
                        return r2;
                    }
                    if (i24 != ((i25 + 1) & 15)) {
                        r8.a();
                    }
                }
                if (r11 != 0) {
                    int iU = oVar2.u();
                    r9 = (r9 == true ? 1 : 0) | ((oVar2.u() & 64) != 0 ? i5 : r2);
                    oVar2.H(iU - 1);
                }
                boolean z4 = this.f5931o;
                if (i4 == i5 || z4 || !this.f5927j.get(i23, r2)) {
                    oVar2.F(i20);
                    r8.c(r9, oVar2);
                    oVar2.F(i22);
                }
                if (i4 != i5 && !z4 && this.f5931o && length != -1) {
                    this.f5933q = true;
                }
                oVar2.G(i20);
                return r2;
            }
            int i26 = oVar2.f4530c;
            int i27 = pVar2.read(bArr2, i26, 9400 - i26);
            if (i27 == -1) {
                for (?? r4 = r2; r4 < r7.size(); r4++) {
                    F f2 = (F) r7.valueAt(r4);
                    if (f2 instanceof w) {
                        w wVar = (w) f2;
                        if (wVar.f6193c == 3 && wVar.f6200j == -1 && (!z3 || !(wVar.f6191a instanceof j))) {
                            wVar.c(i2, new p044r.o());
                        }
                    }
                    i2 = 1;
                }
                return -1;
            }
            oVar2.F(i26 + i27);
            i2 = 1;
        }
    }

    @Override // T.o
    public final void release() {
    }
}
