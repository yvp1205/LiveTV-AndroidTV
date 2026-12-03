package B;

import L.C0046b;
import L.C0064u;
import L.E;
import L.a0;
import L.e0;
import L.k0;
import S0.F;
import S0.I;
import S0.Z;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import p037o.B;
import p037o.C;
import p037o.C0133k;
import p037o.C0135m;
import p037o.C0136n;
import p037o.P;
import p052v.L;
import p052v.M;

/* JADX INFO: loaded from: classes.dex */
public final class u implements P.j, P.m, e0, T.q, a0 {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final Set f186h0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final Handler f187A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final ArrayList f188B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final Map f189C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public M.f f190D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public t[] f191E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int[] f192F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final HashSet f193G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final SparseIntArray f194H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public s f195I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f196J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f197K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f198L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f199M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f200N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public C0136n f201O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public C0136n f202P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f203Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public k0 f204R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public Set f205S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int[] f206T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f207U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f208V;
    public boolean[] W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean[] f209X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f210Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f211Z;
    public boolean a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f212b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f213c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f214d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f215e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public C0133k f216f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public l f217g0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f218j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f219k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final A.c f220l;
    public final j m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final P.e f221n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0136n f222o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final A.j f223p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final A.f f224q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final k f225r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final P.p f226s = new P.p("Loader:HlsSampleStreamWrapper");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final A.f f227t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f228u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final f f229v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ArrayList f230w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final List f231x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final q f232y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final q f233z;

    /* JADX WARN: Type inference failed for: r1v12, types: [B.q] */
    /* JADX WARN: Type inference failed for: r1v13, types: [B.q] */
    public u(String str, int i2, A.c cVar, j jVar, Map map, P.e eVar, long j2, C0136n c0136n, A.j jVar2, A.f fVar, k kVar, A.f fVar2, int i3) {
        this.f218j = str;
        this.f219k = i2;
        this.f220l = cVar;
        this.m = jVar;
        this.f189C = map;
        this.f221n = eVar;
        this.f222o = c0136n;
        this.f223p = jVar2;
        this.f224q = fVar;
        this.f225r = kVar;
        this.f227t = fVar2;
        this.f228u = i3;
        f fVar3 = new f();
        fVar3.f78b = null;
        final int i4 = 0;
        fVar3.f77a = false;
        fVar3.f79c = null;
        this.f229v = fVar3;
        this.f192F = new int[0];
        Set set = f186h0;
        this.f193G = new HashSet(set.size());
        this.f194H = new SparseIntArray(set.size());
        this.f191E = new t[0];
        this.f209X = new boolean[0];
        this.W = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.f230w = arrayList;
        this.f231x = Collections.unmodifiableList(arrayList);
        this.f188B = new ArrayList();
        this.f232y = new Runnable(this) { // from class: B.q

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public final /* synthetic */ u f174k;

            {
                this.f174k = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i4) {
                    case 0:
                        this.f174k.C();
                        break;
                    default:
                        u uVar = this.f174k;
                        uVar.f198L = true;
                        uVar.C();
                        break;
                }
            }
        };
        final int i5 = 1;
        this.f233z = new Runnable(this) { // from class: B.q

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public final /* synthetic */ u f174k;

            {
                this.f174k = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i5) {
                    case 0:
                        this.f174k.C();
                        break;
                    default:
                        u uVar = this.f174k;
                        uVar.f198L = true;
                        uVar.C();
                        break;
                }
            }
        };
        this.f187A = p044r.w.m(null);
        this.f210Y = j2;
        this.f211Z = j2;
    }

    public static int A(int i2) {
        if (i2 == 1) {
            return 2;
        }
        if (i2 != 2) {
            return i2 != 3 ? 0 : 1;
        }
        return 3;
    }

    public static T.n j(int i2, int i3) {
        p044r.k.w("HlsSampleStreamWrapper", "Unmapped track with id " + i2 + " of type " + i3);
        return new T.n();
    }

    public static C0136n x(C0136n c0136n, C0136n c0136n2, boolean z2) {
        String strB;
        if (c0136n == null) {
            return c0136n2;
        }
        String str = c0136n.f4137k;
        String strD = c0136n2.f4139n;
        int iH = C.h(strD);
        if (p044r.w.s(str, iH) == 1) {
            strB = p044r.w.t(str, iH);
            strD = C.d(strB);
        } else {
            strB = C.b(str, strD);
        }
        C0135m c0135mA = c0136n2.a();
        c0135mA.f4089a = c0136n.f4127a;
        c0135mA.f4090b = c0136n.f4128b;
        c0135mA.f4091c = I.j(c0136n.f4129c);
        c0135mA.f4092d = c0136n.f4130d;
        c0135mA.f4093e = c0136n.f4131e;
        c0135mA.f4094f = c0136n.f4132f;
        c0135mA.f4096h = z2 ? c0136n.f4134h : -1;
        c0135mA.f4097i = z2 ? c0136n.f4135i : -1;
        c0135mA.f4098j = strB;
        if (iH == 2) {
            c0135mA.f4107t = c0136n.f4146u;
            c0135mA.f4108u = c0136n.f4147v;
            c0135mA.f4109v = c0136n.f4148w;
        }
        if (strD != null) {
            c0135mA.m = C.m(strD);
        }
        int i2 = c0136n.f4116C;
        if (i2 != -1 && iH == 1) {
            c0135mA.f4079B = i2;
        }
        B bE = c0136n.f4138l;
        if (bE != null) {
            B b2 = c0136n2.f4138l;
            if (b2 != null) {
                bE = b2.e(bE);
            }
            c0135mA.f4099k = bE;
        }
        return new C0136n(c0135mA);
    }

    public final boolean B() {
        return this.f211Z != -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C() {
        int i2;
        if (!this.f203Q && this.f206T == null && this.f198L) {
            int i3 = 0;
            for (t tVar : this.f191E) {
                if (tVar.q() == null) {
                    return;
                }
            }
            k0 k0Var = this.f204R;
            if (k0Var != null) {
                int i4 = k0Var.f1404a;
                int[] iArr = new int[i4];
                this.f206T = iArr;
                Arrays.fill(iArr, -1);
                for (int i5 = 0; i5 < i4; i5++) {
                    int i6 = 0;
                    while (true) {
                        t[] tVarArr = this.f191E;
                        if (i6 >= tVarArr.length) {
                            break;
                        }
                        C0136n c0136nQ = tVarArr[i6].q();
                        p044r.k.h(c0136nQ);
                        C0136n c0136n = this.f204R.a(i5).f3996d[0];
                        String str = c0136nQ.f4139n;
                        String str2 = c0136n.f4139n;
                        int iH = C.h(str);
                        if (iH == 3) {
                            int i7 = p044r.w.f4543a;
                            if (Objects.equals(str, str2) && (!("application/cea-608".equals(str) || "application/cea-708".equals(str)) || c0136nQ.f4121H == c0136n.f4121H)) {
                                this.f206T[i5] = i6;
                                break;
                                break;
                            }
                            i6++;
                        } else {
                            if (iH == C.h(str2)) {
                                this.f206T[i5] = i6;
                                break;
                            }
                            i6++;
                        }
                    }
                }
                ArrayList arrayList = this.f188B;
                int size = arrayList.size();
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ((o) obj).b();
                }
                return;
            }
            int length = this.f191E.length;
            int i8 = 0;
            int i9 = -1;
            int i10 = -2;
            while (true) {
                int i11 = 1;
                if (i8 >= length) {
                    break;
                }
                C0136n c0136nQ2 = this.f191E[i8].q();
                p044r.k.h(c0136nQ2);
                String str3 = c0136nQ2.f4139n;
                if (C.l(str3)) {
                    i11 = 2;
                } else if (!C.i(str3)) {
                    i11 = C.k(str3) ? 3 : -2;
                }
                if (A(i11) > A(i10)) {
                    i9 = i8;
                    i10 = i11;
                } else if (i11 == i10 && i9 != -1) {
                    i9 = -1;
                }
                i8++;
            }
            P p2 = this.m.f93h;
            int i12 = p2.f3993a;
            this.f207U = -1;
            this.f206T = new int[length];
            for (int i13 = 0; i13 < length; i13++) {
                this.f206T[i13] = i13;
            }
            P[] pArr = new P[length];
            int i14 = 0;
            while (i14 < length) {
                C0136n c0136nQ3 = this.f191E[i14].q();
                p044r.k.h(c0136nQ3);
                String str4 = this.f218j;
                C0136n c0136n2 = this.f222o;
                if (i14 == i9) {
                    C0136n[] c0136nArr = new C0136n[i12];
                    for (int i15 = i3; i15 < i12; i15++) {
                        C0136n c0136nD = p2.f3996d[i15];
                        if (i10 == 1 && c0136n2 != null) {
                            c0136nD = c0136nD.d(c0136n2);
                        }
                        c0136nArr[i15] = i12 == 1 ? c0136nQ3.d(c0136nD) : x(c0136nD, c0136nQ3, true);
                    }
                    pArr[i14] = new P(str4, c0136nArr);
                    this.f207U = i14;
                    i2 = 0;
                } else {
                    if (i10 != 2 || !C.i(c0136nQ3.f4139n)) {
                        c0136n2 = null;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(str4);
                    sb.append(":muxed:");
                    sb.append(i14 < i9 ? i14 : i14 - 1);
                    i2 = 0;
                    pArr[i14] = new P(sb.toString(), x(c0136n2, c0136nQ3, false));
                }
                i14++;
                i3 = i2;
            }
            int i16 = i3;
            this.f204R = w(pArr);
            p044r.k.g(this.f205S == null ? 1 : i16);
            this.f205S = Collections.EMPTY_SET;
            this.f199M = true;
            this.f220l.H();
        }
    }

    public final void D() throws IOException {
        this.f226s.a();
        j jVar = this.m;
        C0046b c0046b = jVar.f98n;
        if (c0046b != null) {
            throw c0046b;
        }
        Uri uri = jVar.f99o;
        if (uri == null || !jVar.f103s) {
            return;
        }
        C.b bVar = (C.b) jVar.f92g.m.get(uri);
        bVar.f249k.a();
        IOException iOException = bVar.f256s;
        if (iOException != null) {
            throw iOException;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [B.t[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [B.t[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [T.I] */
    /* JADX WARN: Type inference failed for: r5v4, types: [B.t, L.b0] */
    /* JADX WARN: Type inference failed for: r5v6, types: [T.n] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // T.q
    public final T.I E(int i2, int i3) {
        Integer numValueOf = Integer.valueOf(i3);
        Set set = f186h0;
        boolean zContains = set.contains(numValueOf);
        HashSet hashSet = this.f193G;
        SparseIntArray sparseIntArray = this.f194H;
        ?? tVar = 0;
        tVar = 0;
        if (zContains) {
            p044r.k.c(set.contains(Integer.valueOf(i3)));
            int i4 = sparseIntArray.get(i3, -1);
            if (i4 != -1) {
                if (hashSet.add(Integer.valueOf(i3))) {
                    this.f192F[i4] = i2;
                }
                tVar = this.f192F[i4] == i2 ? this.f191E[i4] : j(i2, i3);
            }
        } else {
            int i5 = 0;
            while (true) {
                ?? r2 = this.f191E;
                if (i5 >= r2.length) {
                    break;
                }
                if (this.f192F[i5] == i2) {
                    tVar = r2[i5];
                    break;
                }
                i5++;
            }
        }
        if (tVar == 0) {
            if (this.f214d0) {
                return j(i2, i3);
            }
            int length = this.f191E.length;
            boolean z2 = i3 == 1 || i3 == 2;
            tVar = new t(this.f221n, this.f223p, this.f224q, this.f189C);
            tVar.f1341t = this.f210Y;
            if (z2) {
                tVar.f185I = this.f216f0;
                tVar.f1347z = true;
            }
            long j2 = this.f215e0;
            if (tVar.f1321F != j2) {
                tVar.f1321F = j2;
                tVar.f1347z = true;
            }
            l lVar = this.f217g0;
            if (lVar != null) {
                tVar.f1318C = lVar.f126t;
            }
            tVar.f1328f = this;
            int i6 = length + 1;
            int[] iArrCopyOf = Arrays.copyOf(this.f192F, i6);
            this.f192F = iArrCopyOf;
            iArrCopyOf[length] = i2;
            t[] tVarArr = this.f191E;
            int i7 = p044r.w.f4543a;
            ?? CopyOf = Arrays.copyOf(tVarArr, tVarArr.length + 1);
            CopyOf[tVarArr.length] = tVar;
            this.f191E = (t[]) CopyOf;
            boolean[] zArrCopyOf = Arrays.copyOf(this.f209X, i6);
            this.f209X = zArrCopyOf;
            zArrCopyOf[length] = z2;
            this.f208V |= z2;
            hashSet.add(Integer.valueOf(i3));
            sparseIntArray.append(i3, length);
            if (A(i3) > A(this.f196J)) {
                this.f197K = length;
                this.f196J = i3;
            }
            this.W = Arrays.copyOf(this.W, i6);
        }
        if (i3 != 5) {
            return tVar;
        }
        if (this.f195I == null) {
            this.f195I = new s(tVar, this.f228u);
        }
        return this.f195I;
    }

    public final void F(P[] pArr, int... iArr) {
        this.f204R = w(pArr);
        this.f205S = new HashSet();
        for (int i2 : iArr) {
            this.f205S.add(this.f204R.a(i2));
        }
        this.f207U = 0;
        this.f187A.post(new r(this.f220l, 0));
        this.f199M = true;
    }

    public final void G() {
        for (t tVar : this.f191E) {
            tVar.y(this.a0);
        }
        this.a0 = false;
    }

    public final boolean H(long j2, boolean z2) {
        l lVar;
        boolean z3;
        this.f210Y = j2;
        if (B()) {
            this.f211Z = j2;
            return true;
        }
        boolean z4 = this.m.f100p;
        ArrayList arrayList = this.f230w;
        if (!z4) {
            lVar = null;
            break;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                lVar = null;
                break;
            }
            lVar = (l) arrayList.get(i2);
            if (lVar.f1488p == j2) {
                break;
            }
            i2++;
        }
        if (this.f198L && !z2) {
            int length = this.f191E.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    z3 = true;
                    break;
                }
                t tVar = this.f191E[i3];
                if (!(lVar != null ? tVar.z(lVar.f(i3)) : tVar.A(j2, false)) && (this.f209X[i3] || !this.f208V)) {
                    z3 = false;
                    break;
                }
                i3++;
            }
            if (z3) {
                return false;
            }
        }
        this.f211Z = j2;
        this.f213c0 = false;
        arrayList.clear();
        P.p pVar = this.f226s;
        if (!pVar.d()) {
            pVar.f1851l = null;
            G();
            return true;
        }
        if (this.f198L) {
            for (t tVar2 : this.f191E) {
                tVar2.g();
            }
        }
        pVar.b();
        return true;
    }

    public final void a() {
        p044r.k.g(this.f199M);
        this.f204R.getClass();
        this.f205S.getClass();
    }

    @Override // P.j
    public final A0.g c(P.l lVar, long j2, long j3, IOException iOException, int i2) {
        boolean zI;
        A0.g gVar;
        int i3;
        M.f fVar = (M.f) lVar;
        boolean z2 = fVar instanceof l;
        if (z2 && !((l) fVar).f125T && (iOException instanceof p048t.u) && ((i3 = ((p048t.u) iOException).m) == 410 || i3 == 404)) {
            return P.p.m;
        }
        long j4 = fVar.f1490r.f4852k;
        Uri uri = fVar.f1490r.f4853l;
        C0064u c0064u = new C0064u(j3);
        p044r.w.V(fVar.f1488p);
        p044r.w.V(fVar.f1489q);
        E.B b2 = new E.B(iOException, i2);
        j jVar = this.m;
        P.i iVarM = p000a.a.m(jVar.f101q);
        this.f225r.getClass();
        A0.g gVarF = k.F(iVarM, b2);
        if (gVarF == null || gVarF.f44a != 2) {
            zI = false;
        } else {
            long j5 = gVarF.f45b;
            O.t tVar = jVar.f101q;
            zI = tVar.i(j5, tVar.u(jVar.f93h.a(fVar.m)));
        }
        if (zI) {
            if (z2 && j4 == 0) {
                ArrayList arrayList = this.f230w;
                p044r.k.g(((l) arrayList.remove(arrayList.size() - 1)) == fVar);
                if (arrayList.isEmpty()) {
                    this.f211Z = this.f210Y;
                } else {
                    ((l) S0.r.j(arrayList)).f124S = true;
                }
            }
            gVar = P.p.f1847n;
        } else {
            long jI = k.I(b2);
            gVar = jI != -9223372036854775807L ? new A0.g(0, jI, false) : P.p.f1848o;
        }
        A0.g gVar2 = gVar;
        boolean zA = gVar2.a();
        this.f227t.f(c0064u, fVar.f1485l, this.f219k, fVar.m, fVar.f1486n, fVar.f1487o, fVar.f1488p, fVar.f1489q, iOException, !zA);
        if (!zA) {
            this.f190D = null;
        }
        if (zI) {
            if (!this.f199M) {
                L l2 = new L();
                l2.f5050a = this.f210Y;
                o(new M(l2));
                return gVar2;
            }
            this.f220l.s(this);
        }
        return gVar2;
    }

    @Override // L.e0
    public final boolean d() {
        return this.f226s.d();
    }

    @Override // P.m
    public final void e() {
        for (t tVar : this.f191E) {
            tVar.x();
        }
    }

    @Override // L.e0
    public final long g() {
        if (B()) {
            return this.f211Z;
        }
        if (this.f213c0) {
            return Long.MIN_VALUE;
        }
        return z().f1489q;
    }

    @Override // T.q
    public final void k() {
        this.f214d0 = true;
        this.f187A.post(this.f233z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // P.j
    public final void l(P.l lVar, long j2, long j3) {
        M.f fVar = (M.f) lVar;
        this.f190D = null;
        if (fVar instanceof e) {
            e eVar = (e) fVar;
            byte[] bArr = eVar.f74s;
            j jVar = this.m;
            jVar.m = bArr;
            A.c cVar = jVar.f95j;
            Uri uri = eVar.f1484k.f4805a;
            byte[] bArr2 = eVar.f76u;
            bArr2.getClass();
            d dVar = (d) cVar.f1k;
            uri.getClass();
        }
        long j4 = fVar.f1483j;
        Uri uri2 = fVar.f1490r.f4853l;
        C0064u c0064u = new C0064u(j3);
        this.f225r.getClass();
        this.f227t.e(c0064u, fVar.f1485l, this.f219k, fVar.m, fVar.f1486n, fVar.f1487o, fVar.f1488p, fVar.f1489q);
        if (this.f199M) {
            this.f220l.s(this);
            return;
        }
        L l2 = new L();
        l2.f5050a = this.f210Y;
        o(new M(l2));
    }

    @Override // P.j
    public final void m(P.l lVar, long j2, long j3, boolean z2) {
        M.f fVar = (M.f) lVar;
        this.f190D = null;
        long j4 = fVar.f1483j;
        Uri uri = fVar.f1490r.f4853l;
        C0064u c0064u = new C0064u(j3);
        this.f225r.getClass();
        this.f227t.c(c0064u, fVar.f1485l, this.f219k, fVar.m, fVar.f1486n, fVar.f1487o, fVar.f1488p, fVar.f1489q);
        if (z2) {
            return;
        }
        if (B() || this.f200N == 0) {
            G();
        }
        if (this.f200N > 0) {
            this.f220l.s(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:121:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:123:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:125:0x02be  */
    /* JADX WARN: Code duplicated, block: B:129:0x02cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:132:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:137:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:139:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:141:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:146:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:148:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:152:0x0307 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x0329  */
    /* JADX WARN: Code duplicated, block: B:157:0x0334  */
    /* JADX WARN: Code duplicated, block: B:159:0x0346  */
    /* JADX WARN: Code duplicated, block: B:160:0x0348  */
    /* JADX WARN: Code duplicated, block: B:163:0x036b  */
    /* JADX WARN: Code duplicated, block: B:165:0x0372  */
    /* JADX WARN: Code duplicated, block: B:168:0x038f  */
    /* JADX WARN: Code duplicated, block: B:169:0x0392  */
    /* JADX WARN: Code duplicated, block: B:171:0x0396  */
    /* JADX WARN: Code duplicated, block: B:172:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:174:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:175:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:178:0x03b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:180:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:182:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:184:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:187:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:188:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:190:0x0402  */
    /* JADX WARN: Code duplicated, block: B:193:0x0417  */
    /* JADX WARN: Code duplicated, block: B:195:0x041b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:203:0x0436  */
    /* JADX WARN: Code duplicated, block: B:206:0x043f  */
    /* JADX WARN: Code duplicated, block: B:209:0x0445  */
    /* JADX WARN: Code duplicated, block: B:212:0x044c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:218:0x0459  */
    /* JADX WARN: Code duplicated, block: B:221:0x0461  */
    /* JADX WARN: Code duplicated, block: B:224:0x0489  */
    /* JADX WARN: Code duplicated, block: B:228:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:230:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:232:0x04cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:233:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:235:0x04e7 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:238:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:240:0x050e A[LOOP:1: B:239:0x050c->B:240:0x050e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:243:0x052d  */
    /* JADX WARN: Code duplicated, block: B:245:0x053b  */
    /* JADX WARN: Code duplicated, block: B:254:0x053e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x024e  */
    /* JADX WARN: Instruction removed from duplicated block: B:238:0x04ef, please report this as an issue */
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
    @Override // L.e0
    public final boolean o(M m) {
        long jMax;
        List list;
        A.c cVar;
        long j2;
        C.c cVar2;
        f fVar;
        f fVar2;
        j jVar;
        int iIntValue;
        Uri uri;
        int i2;
        i iVar;
        boolean z2;
        C.h hVar;
        C.g gVar;
        long j3;
        Uri uriU;
        e eVarD;
        String str;
        Uri uriU2;
        e eVarD2;
        boolean z3;
        p048t.h hVar2;
        A.c cVar3;
        byte[] bArr;
        byte[] bArr2;
        Map map;
        int i3;
        boolean z4;
        byte[] bArrE;
        p048t.h c0000a;
        C.g gVar2;
        p048t.k kVar;
        p048t.h hVar3;
        boolean z5;
        int i4;
        p020h0.h hVar4;
        p044r.o oVar;
        b bVar;
        SparseArray sparseArray;
        p044r.t tVar;
        p048t.k kVar2;
        boolean z6;
        boolean z7;
        b bVar2;
        boolean z8;
        byte[] bArrE2;
        p048t.h c0000a2;
        String str2;
        boolean z9;
        M.f fVar3;
        Uri uri2;
        l lVar;
        F fI;
        int i5;
        int i6;
        if (!this.f213c0) {
            P.p pVar = this.f226s;
            if (!pVar.d() && !pVar.c()) {
                if (B()) {
                    list = Collections.EMPTY_LIST;
                    jMax = this.f211Z;
                    for (t tVar2 : this.f191E) {
                        tVar2.f1341t = this.f211Z;
                    }
                } else {
                    l lVarZ = z();
                    jMax = lVarZ.f122Q ? lVarZ.f1489q : Math.max(this.f210Y, lVarZ.f1488p);
                    list = this.f231x;
                }
                List list2 = list;
                f fVar4 = this.f229v;
                fVar4.f78b = null;
                fVar4.f77a = false;
                fVar4.f79c = null;
                boolean z10 = this.f199M || !list2.isEmpty();
                j jVar2 = this.m;
                A.c cVar4 = jVar2.f95j;
                Uri[] uriArr = jVar2.f90e;
                C.c cVar5 = jVar2.f92g;
                l lVar2 = list2.isEmpty() ? null : (l) S0.r.j(list2);
                int iA = lVar2 == null ? -1 : jVar2.f93h.a(lVar2.m);
                long j4 = m.f5053a;
                long jMax2 = jMax - j4;
                int i7 = iA;
                long j5 = jVar2.f102r;
                long jMax3 = j5 != -9223372036854775807L ? j5 - j4 : -9223372036854775807L;
                if (lVar2 == null || jVar2.f100p) {
                    cVar = cVar4;
                    j2 = j4;
                    cVar2 = cVar5;
                    fVar = fVar4;
                } else {
                    fVar = fVar4;
                    cVar = cVar4;
                    j2 = j4;
                    long j6 = lVar2.f1489q - lVar2.f1488p;
                    cVar2 = cVar5;
                    jMax2 = Math.max(0L, jMax2 - j6);
                    if (jMax3 != -9223372036854775807L) {
                        jMax3 = Math.max(0L, jMax3 - j6);
                    }
                }
                M.o[] oVarArrA = jVar2.a(lVar2, jMax);
                long j7 = jMax;
                l lVar3 = lVar2;
                A.c cVar6 = cVar;
                C.c cVar7 = cVar2;
                jVar2.f101q.h(j2, jMax2, jMax3, list2, oVarArrA);
                int iK = jVar2.f101q.k();
                boolean z11 = i7 != iK;
                Uri uri3 = uriArr[iK];
                if (cVar7.d(uri3)) {
                    fVar2 = fVar;
                    C.j jVarA = cVar7.a(true, uri3);
                    jVarA.getClass();
                    long j8 = jVarA.f303h;
                    jVar2.f100p = jVarA.f337c;
                    jVar2.f102r = jVarA.f309o ? -9223372036854775807L : (jVarA.f315u + j8) - cVar7.f272w;
                    boolean z12 = z11;
                    C.j jVar3 = jVarA;
                    long j9 = j8 - cVar7.f272w;
                    Pair pairC = jVar2.c(lVar3, z12, jVar3, j9, j7);
                    long jLongValue = ((Long) pairC.first).longValue();
                    int iIntValue2 = ((Integer) pairC.second).intValue();
                    if (jLongValue >= jVar3.f306k || lVar3 == null || !z12) {
                        jVar = jVar2;
                        iIntValue = iIntValue2;
                        uri = uri3;
                        i2 = iK;
                    } else {
                        uri = uriArr[i7];
                        C.j jVarA2 = cVar7.a(true, uri);
                        jVarA2.getClass();
                        j9 = jVarA2.f303h - cVar7.f272w;
                        jVar3 = jVarA2;
                        jVar = jVar2;
                        Pair pairC2 = jVar.c(lVar3, false, jVar3, j9, j7);
                        jLongValue = ((Long) pairC2.first).longValue();
                        iIntValue = ((Integer) pairC2.second).intValue();
                        i2 = i7;
                    }
                    long j10 = j9;
                    C.j jVar4 = jVar3;
                    long j11 = jLongValue;
                    I i8 = jVar4.f312r;
                    long j12 = jVar4.f306k;
                    String str3 = jVar4.f335a;
                    boolean z13 = jVar4.f337c;
                    if (i2 != i7 && i7 != -1) {
                        C.b bVar3 = (C.b) cVar7.m.get(uriArr[i7]);
                        if (bVar3 != null) {
                            bVar3.f257t = false;
                        }
                    }
                    if (j11 >= j12) {
                        I i9 = jVar4.f313s;
                        int i10 = (int) (j11 - j12);
                        if (i10 == i8.size()) {
                            if (iIntValue == -1) {
                                iIntValue = 0;
                            }
                            if (iIntValue < i9.size()) {
                                iVar = new i((C.h) i9.get(iIntValue), j11, iIntValue);
                            } else {
                                iVar = null;
                            }
                        } else {
                            C.g gVar3 = (C.g) i8.get(i10);
                            if (iIntValue == -1) {
                                iVar = new i(gVar3, j11, -1);
                            } else if (iIntValue < gVar3.f283v.size()) {
                                iVar = new i((C.h) gVar3.f283v.get(iIntValue), j11, iIntValue);
                            } else {
                                int i11 = i10 + 1;
                                if (i11 < i8.size()) {
                                    iVar = new i((C.h) i8.get(i11), j11 + 1, -1);
                                } else if (i9.isEmpty()) {
                                    iVar = null;
                                } else {
                                    iVar = new i((C.h) i9.get(0), j11 + 1, 0);
                                }
                            }
                        }
                        if (iVar != null) {
                            z2 = iVar.f85d;
                            hVar = iVar.f82a;
                            jVar.f103s = false;
                            jVar.f99o = null;
                            SystemClock.elapsedRealtime();
                            gVar = hVar.f285k;
                            j3 = hVar.f287n;
                            if (gVar != null || (str2 = gVar.f289p) == null) {
                                uriU = null;
                            } else {
                                uriU = p044r.k.u(str3, str2);
                            }
                            eVarD = jVar.d(uriU, i2, true);
                            fVar2.f78b = eVarD;
                            if (eVarD == null) {
                                str = hVar.f289p;
                                if (str == null) {
                                    uriU2 = null;
                                } else {
                                    uriU2 = p044r.k.u(str3, str);
                                }
                                eVarD2 = jVar.d(uriU2, i2, false);
                                fVar2.f78b = eVarD2;
                                if (eVarD2 == null) {
                                    if (lVar3 == null) {
                                        AtomicInteger atomicInteger = l.f105U;
                                    } else {
                                        if (uri.equals(lVar3.f128v) || !lVar3.f122Q) {
                                            long j13 = j10 + j3;
                                            if (hVar instanceof C.e) {
                                                if (!((C.e) hVar).f277u || (iVar.f84c == 0 && z13)) {
                                                    z13 = true;
                                                } else {
                                                    z13 = false;
                                                }
                                            }
                                            z3 = z13 || j13 < lVar3.f1489q;
                                        }
                                        if (z3 || !z2) {
                                            c cVar8 = jVar.f86a;
                                            hVar2 = jVar.f87b;
                                            C0136n c0136n = jVar.f91f[i2];
                                            List list3 = jVar.f94i;
                                            int iN = jVar.f101q.n();
                                            Object objQ = jVar.f101q.q();
                                            boolean z14 = jVar.f97l;
                                            A.c cVar9 = jVar.f89d;
                                            if (uriU2 == null) {
                                                cVar6.getClass();
                                                bArr = null;
                                                cVar3 = cVar6;
                                            } else {
                                                cVar3 = cVar6;
                                                bArr = (byte[]) ((d) cVar3.f1k).get(uriU2);
                                            }
                                            if (uriU == null) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = (byte[]) ((d) cVar3.f1k).get(uriU);
                                            }
                                            w.j jVar5 = jVar.f96k;
                                            AtomicInteger atomicInteger2 = l.f105U;
                                            map = Collections.EMPTY_MAP;
                                            String str4 = hVar.f284j;
                                            long j14 = hVar.f286l;
                                            Uri uriU3 = p044r.k.u(str3, str4);
                                            long j15 = hVar.f291r;
                                            long j16 = hVar.f292s;
                                            if (z2) {
                                                i3 = 8;
                                            } else {
                                                i3 = 0;
                                            }
                                            p044r.k.i(uriU3, "The uri must be set.");
                                            p048t.k kVar3 = new p048t.k(uriU3, 1, null, map, j15, j16, null, i3);
                                            if (bArr != null) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            if (z4) {
                                                String str5 = hVar.f290q;
                                                str5.getClass();
                                                bArrE = l.e(str5);
                                            } else {
                                                bArrE = null;
                                            }
                                            if (bArr != null) {
                                                bArrE.getClass();
                                                c0000a = new C0000a(hVar2, bArr, bArrE);
                                            } else {
                                                c0000a = hVar2;
                                            }
                                            gVar2 = hVar.f285k;
                                            if (gVar2 != null) {
                                                if (bArr2 != null) {
                                                    z8 = true;
                                                } else {
                                                    z8 = false;
                                                }
                                                if (z8) {
                                                    String str6 = gVar2.f290q;
                                                    str6.getClass();
                                                    bArrE2 = l.e(str6);
                                                } else {
                                                    bArrE2 = null;
                                                }
                                                Uri uriU4 = p044r.k.u(str3, gVar2.f284j);
                                                boolean z15 = z8;
                                                long j17 = gVar2.f291r;
                                                long j18 = gVar2.f292s;
                                                p044r.k.i(uriU4, "The uri must be set.");
                                                p048t.k kVar4 = new p048t.k(uriU4, 1, null, map, j17, j18, null, 0);
                                                if (bArr2 != null) {
                                                    bArrE2.getClass();
                                                    c0000a2 = new C0000a(hVar2, bArr2, bArrE2);
                                                } else {
                                                    c0000a2 = hVar2;
                                                }
                                                z5 = z15;
                                                hVar3 = c0000a2;
                                                kVar = kVar4;
                                            } else {
                                                kVar = null;
                                                hVar3 = null;
                                                z5 = false;
                                            }
                                            long j19 = j10 + j3;
                                            long j20 = j19 + j14;
                                            i4 = jVar4.f305j + hVar.m;
                                            if (lVar3 != null) {
                                                kVar2 = lVar3.f132z;
                                                if (kVar != kVar2 || (kVar != null && kVar2 != null && kVar.f4805a.equals(kVar2.f4805a) && kVar.f4809e == kVar2.f4809e)) {
                                                    z6 = true;
                                                } else {
                                                    z6 = false;
                                                }
                                                if (uri.equals(lVar3.f128v) || !lVar3.f122Q) {
                                                    z7 = false;
                                                } else {
                                                    z7 = true;
                                                }
                                                hVar4 = lVar3.f113H;
                                                oVar = lVar3.f114I;
                                                if (z6 || !z7 || lVar3.f124S || lVar3.f127u != i4) {
                                                    bVar2 = null;
                                                } else {
                                                    bVar2 = lVar3.f117L;
                                                }
                                                bVar = bVar2;
                                            } else {
                                                hVar4 = new p020h0.h(null);
                                                oVar = new p044r.o(10);
                                                bVar = null;
                                            }
                                            p020h0.h hVar5 = hVar4;
                                            p044r.o oVar2 = oVar;
                                            long j21 = iVar.f83b;
                                            int i12 = iVar.f84c;
                                            boolean z16 = !z2;
                                            boolean z17 = hVar.f293t;
                                            sparseArray = (SparseArray) cVar9.f1k;
                                            tVar = (p044r.t) sparseArray.get(i4);
                                            if (tVar == null) {
                                                tVar = new p044r.t(9223372036854775806L);
                                                sparseArray.put(i4, tVar);
                                            }
                                            fVar2.f78b = new l(cVar8, c0000a, kVar3, c0136n, z4, hVar3, kVar, z5, uri, list3, iN, objQ, j19, j20, j21, i12, z16, i4, z17, z14, tVar, hVar.f288o, bVar, hVar5, oVar2, z3, jVar5);
                                        }
                                    }
                                    if (z3) {
                                    }
                                    c cVar10 = jVar.f86a;
                                    hVar2 = jVar.f87b;
                                    C0136n c0136n2 = jVar.f91f[i2];
                                    List list4 = jVar.f94i;
                                    int iN2 = jVar.f101q.n();
                                    Object objQ2 = jVar.f101q.q();
                                    boolean z18 = jVar.f97l;
                                    A.c cVar11 = jVar.f89d;
                                    if (uriU2 == null) {
                                        cVar6.getClass();
                                        bArr = null;
                                        cVar3 = cVar6;
                                    } else {
                                        cVar3 = cVar6;
                                        bArr = (byte[]) ((d) cVar3.f1k).get(uriU2);
                                    }
                                    if (uriU == null) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = (byte[]) ((d) cVar3.f1k).get(uriU);
                                    }
                                    w.j jVar6 = jVar.f96k;
                                    AtomicInteger atomicInteger3 = l.f105U;
                                    map = Collections.EMPTY_MAP;
                                    String str7 = hVar.f284j;
                                    long j110 = hVar.f286l;
                                    Uri uriU5 = p044r.k.u(str3, str7);
                                    long j111 = hVar.f291r;
                                    long j112 = hVar.f292s;
                                    if (z2) {
                                        i3 = 8;
                                    } else {
                                        i3 = 0;
                                    }
                                    p044r.k.i(uriU5, "The uri must be set.");
                                    p048t.k kVar5 = new p048t.k(uriU5, 1, null, map, j111, j112, null, i3);
                                    if (bArr != null) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        String str8 = hVar.f290q;
                                        str8.getClass();
                                        bArrE = l.e(str8);
                                    } else {
                                        bArrE = null;
                                    }
                                    if (bArr != null) {
                                        bArrE.getClass();
                                        c0000a = new C0000a(hVar2, bArr, bArrE);
                                    } else {
                                        c0000a = hVar2;
                                    }
                                    gVar2 = hVar.f285k;
                                    if (gVar2 != null) {
                                        if (bArr2 != null) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        if (z8) {
                                            String str9 = gVar2.f290q;
                                            str9.getClass();
                                            bArrE2 = l.e(str9);
                                        } else {
                                            bArrE2 = null;
                                        }
                                        Uri uriU6 = p044r.k.u(str3, gVar2.f284j);
                                        boolean z19 = z8;
                                        long j113 = gVar2.f291r;
                                        long j114 = gVar2.f292s;
                                        p044r.k.i(uriU6, "The uri must be set.");
                                        p048t.k kVar6 = new p048t.k(uriU6, 1, null, map, j113, j114, null, 0);
                                        if (bArr2 != null) {
                                            bArrE2.getClass();
                                            c0000a2 = new C0000a(hVar2, bArr2, bArrE2);
                                        } else {
                                            c0000a2 = hVar2;
                                        }
                                        z5 = z19;
                                        hVar3 = c0000a2;
                                        kVar = kVar6;
                                    } else {
                                        kVar = null;
                                        hVar3 = null;
                                        z5 = false;
                                    }
                                    long j115 = j10 + j3;
                                    long j22 = j115 + j110;
                                    i4 = jVar4.f305j + hVar.m;
                                    if (lVar3 != null) {
                                        kVar2 = lVar3.f132z;
                                        if (kVar != kVar2) {
                                            z6 = true;
                                        } else {
                                            z6 = true;
                                        }
                                        if (uri.equals(lVar3.f128v)) {
                                            z7 = false;
                                        } else {
                                            z7 = false;
                                        }
                                        hVar4 = lVar3.f113H;
                                        oVar = lVar3.f114I;
                                        if (z6) {
                                            bVar2 = null;
                                        } else {
                                            bVar2 = null;
                                        }
                                        bVar = bVar2;
                                    } else {
                                        hVar4 = new p020h0.h(null);
                                        oVar = new p044r.o(10);
                                        bVar = null;
                                    }
                                    p020h0.h hVar6 = hVar4;
                                    p044r.o oVar3 = oVar;
                                    long j23 = iVar.f83b;
                                    int i13 = iVar.f84c;
                                    boolean z110 = !z2;
                                    boolean z111 = hVar.f293t;
                                    sparseArray = (SparseArray) cVar11.f1k;
                                    tVar = (p044r.t) sparseArray.get(i4);
                                    if (tVar == null) {
                                        tVar = new p044r.t(9223372036854775806L);
                                        sparseArray.put(i4, tVar);
                                    }
                                    fVar2.f78b = new l(cVar10, c0000a, kVar5, c0136n2, z4, hVar3, kVar, z5, uri, list4, iN2, objQ2, j115, j22, j23, i13, z110, i4, z111, z18, tVar, hVar.f288o, bVar, hVar6, oVar3, z3, jVar6);
                                }
                            }
                        } else if (!jVar4.f309o) {
                            fVar2.f79c = uri;
                            jVar.f103s &= uri.equals(jVar.f99o);
                            jVar.f99o = uri;
                        } else if (z10 || i8.isEmpty()) {
                            fVar2.f77a = true;
                        } else {
                            iVar = new i((C.h) S0.r.j(i8), (j12 + ((long) i8.size())) - 1, -1);
                            z2 = iVar.f85d;
                            hVar = iVar.f82a;
                            jVar.f103s = false;
                            jVar.f99o = null;
                            SystemClock.elapsedRealtime();
                            gVar = hVar.f285k;
                            j3 = hVar.f287n;
                            if (gVar != null) {
                                uriU = null;
                            } else {
                                uriU = null;
                            }
                            eVarD = jVar.d(uriU, i2, true);
                            fVar2.f78b = eVarD;
                            if (eVarD == null) {
                                str = hVar.f289p;
                                if (str == null) {
                                    uriU2 = null;
                                } else {
                                    uriU2 = p044r.k.u(str3, str);
                                }
                                eVarD2 = jVar.d(uriU2, i2, false);
                                fVar2.f78b = eVarD2;
                                if (eVarD2 == null) {
                                    if (lVar3 == null) {
                                        AtomicInteger atomicInteger4 = l.f105U;
                                    } else {
                                        if (uri.equals(lVar3.f128v)) {
                                            long j116 = j10 + j3;
                                            if (hVar instanceof C.e) {
                                                if (((C.e) hVar).f277u) {
                                                    z13 = true;
                                                } else {
                                                    z13 = true;
                                                }
                                            }
                                            if (z13) {
                                            }
                                        } else {
                                            long j117 = j10 + j3;
                                            if (hVar instanceof C.e) {
                                                if (((C.e) hVar).f277u) {
                                                    z13 = true;
                                                } else {
                                                    z13 = true;
                                                }
                                            }
                                            if (z13) {
                                            }
                                        }
                                        if (z3) {
                                        }
                                        c cVar12 = jVar.f86a;
                                        hVar2 = jVar.f87b;
                                        C0136n c0136n3 = jVar.f91f[i2];
                                        List list5 = jVar.f94i;
                                        int iN3 = jVar.f101q.n();
                                        Object objQ3 = jVar.f101q.q();
                                        boolean z112 = jVar.f97l;
                                        A.c cVar13 = jVar.f89d;
                                        if (uriU2 == null) {
                                            cVar6.getClass();
                                            bArr = null;
                                            cVar3 = cVar6;
                                        } else {
                                            cVar3 = cVar6;
                                            bArr = (byte[]) ((d) cVar3.f1k).get(uriU2);
                                        }
                                        if (uriU == null) {
                                            bArr2 = null;
                                        } else {
                                            bArr2 = (byte[]) ((d) cVar3.f1k).get(uriU);
                                        }
                                        w.j jVar7 = jVar.f96k;
                                        AtomicInteger atomicInteger5 = l.f105U;
                                        map = Collections.EMPTY_MAP;
                                        String str10 = hVar.f284j;
                                        long j118 = hVar.f286l;
                                        Uri uriU7 = p044r.k.u(str3, str10);
                                        long j119 = hVar.f291r;
                                        long j1110 = hVar.f292s;
                                        if (z2) {
                                            i3 = 8;
                                        } else {
                                            i3 = 0;
                                        }
                                        p044r.k.i(uriU7, "The uri must be set.");
                                        p048t.k kVar7 = new p048t.k(uriU7, 1, null, map, j119, j1110, null, i3);
                                        if (bArr != null) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        if (z4) {
                                            String str11 = hVar.f290q;
                                            str11.getClass();
                                            bArrE = l.e(str11);
                                        } else {
                                            bArrE = null;
                                        }
                                        if (bArr != null) {
                                            bArrE.getClass();
                                            c0000a = new C0000a(hVar2, bArr, bArrE);
                                        } else {
                                            c0000a = hVar2;
                                        }
                                        gVar2 = hVar.f285k;
                                        if (gVar2 != null) {
                                            if (bArr2 != null) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            if (z8) {
                                                String str12 = gVar2.f290q;
                                                str12.getClass();
                                                bArrE2 = l.e(str12);
                                            } else {
                                                bArrE2 = null;
                                            }
                                            Uri uriU8 = p044r.k.u(str3, gVar2.f284j);
                                            boolean z113 = z8;
                                            long j1111 = gVar2.f291r;
                                            long j1112 = gVar2.f292s;
                                            p044r.k.i(uriU8, "The uri must be set.");
                                            p048t.k kVar8 = new p048t.k(uriU8, 1, null, map, j1111, j1112, null, 0);
                                            if (bArr2 != null) {
                                                bArrE2.getClass();
                                                c0000a2 = new C0000a(hVar2, bArr2, bArrE2);
                                            } else {
                                                c0000a2 = hVar2;
                                            }
                                            z5 = z113;
                                            hVar3 = c0000a2;
                                            kVar = kVar8;
                                        } else {
                                            kVar = null;
                                            hVar3 = null;
                                            z5 = false;
                                        }
                                        long j1113 = j10 + j3;
                                        long j24 = j1113 + j118;
                                        i4 = jVar4.f305j + hVar.m;
                                        if (lVar3 != null) {
                                            kVar2 = lVar3.f132z;
                                            if (kVar != kVar2) {
                                                z6 = true;
                                            } else {
                                                z6 = true;
                                            }
                                            if (uri.equals(lVar3.f128v)) {
                                                z7 = false;
                                            } else {
                                                z7 = false;
                                            }
                                            hVar4 = lVar3.f113H;
                                            oVar = lVar3.f114I;
                                            if (z6) {
                                                bVar2 = null;
                                            } else {
                                                bVar2 = null;
                                            }
                                            bVar = bVar2;
                                        } else {
                                            hVar4 = new p020h0.h(null);
                                            oVar = new p044r.o(10);
                                            bVar = null;
                                        }
                                        p020h0.h hVar7 = hVar4;
                                        p044r.o oVar4 = oVar;
                                        long j25 = iVar.f83b;
                                        int i14 = iVar.f84c;
                                        boolean z114 = !z2;
                                        boolean z115 = hVar.f293t;
                                        sparseArray = (SparseArray) cVar13.f1k;
                                        tVar = (p044r.t) sparseArray.get(i4);
                                        if (tVar == null) {
                                            tVar = new p044r.t(9223372036854775806L);
                                            sparseArray.put(i4, tVar);
                                        }
                                        fVar2.f78b = new l(cVar12, c0000a, kVar7, c0136n3, z4, hVar3, kVar, z5, uri, list5, iN3, objQ3, j1113, j24, j25, i14, z114, i4, z115, z112, tVar, hVar.f288o, bVar, hVar7, oVar4, z3, jVar7);
                                    }
                                    if (z3) {
                                    }
                                    c cVar14 = jVar.f86a;
                                    hVar2 = jVar.f87b;
                                    C0136n c0136n4 = jVar.f91f[i2];
                                    List list6 = jVar.f94i;
                                    int iN4 = jVar.f101q.n();
                                    Object objQ4 = jVar.f101q.q();
                                    boolean z116 = jVar.f97l;
                                    A.c cVar15 = jVar.f89d;
                                    if (uriU2 == null) {
                                        cVar6.getClass();
                                        bArr = null;
                                        cVar3 = cVar6;
                                    } else {
                                        cVar3 = cVar6;
                                        bArr = (byte[]) ((d) cVar3.f1k).get(uriU2);
                                    }
                                    if (uriU == null) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = (byte[]) ((d) cVar3.f1k).get(uriU);
                                    }
                                    w.j jVar8 = jVar.f96k;
                                    AtomicInteger atomicInteger6 = l.f105U;
                                    map = Collections.EMPTY_MAP;
                                    String str13 = hVar.f284j;
                                    long j1114 = hVar.f286l;
                                    Uri uriU9 = p044r.k.u(str3, str13);
                                    long j1115 = hVar.f291r;
                                    long j1116 = hVar.f292s;
                                    if (z2) {
                                        i3 = 8;
                                    } else {
                                        i3 = 0;
                                    }
                                    p044r.k.i(uriU9, "The uri must be set.");
                                    p048t.k kVar9 = new p048t.k(uriU9, 1, null, map, j1115, j1116, null, i3);
                                    if (bArr != null) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        String str14 = hVar.f290q;
                                        str14.getClass();
                                        bArrE = l.e(str14);
                                    } else {
                                        bArrE = null;
                                    }
                                    if (bArr != null) {
                                        bArrE.getClass();
                                        c0000a = new C0000a(hVar2, bArr, bArrE);
                                    } else {
                                        c0000a = hVar2;
                                    }
                                    gVar2 = hVar.f285k;
                                    if (gVar2 != null) {
                                        if (bArr2 != null) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        if (z8) {
                                            String str15 = gVar2.f290q;
                                            str15.getClass();
                                            bArrE2 = l.e(str15);
                                        } else {
                                            bArrE2 = null;
                                        }
                                        Uri uriU10 = p044r.k.u(str3, gVar2.f284j);
                                        boolean z117 = z8;
                                        long j1117 = gVar2.f291r;
                                        long j1118 = gVar2.f292s;
                                        p044r.k.i(uriU10, "The uri must be set.");
                                        p048t.k kVar10 = new p048t.k(uriU10, 1, null, map, j1117, j1118, null, 0);
                                        if (bArr2 != null) {
                                            bArrE2.getClass();
                                            c0000a2 = new C0000a(hVar2, bArr2, bArrE2);
                                        } else {
                                            c0000a2 = hVar2;
                                        }
                                        z5 = z117;
                                        hVar3 = c0000a2;
                                        kVar = kVar10;
                                    } else {
                                        kVar = null;
                                        hVar3 = null;
                                        z5 = false;
                                    }
                                    long j1119 = j10 + j3;
                                    long j26 = j1119 + j1114;
                                    i4 = jVar4.f305j + hVar.m;
                                    if (lVar3 != null) {
                                        kVar2 = lVar3.f132z;
                                        if (kVar != kVar2) {
                                            z6 = true;
                                        } else {
                                            z6 = true;
                                        }
                                        if (uri.equals(lVar3.f128v)) {
                                            z7 = false;
                                        } else {
                                            z7 = false;
                                        }
                                        hVar4 = lVar3.f113H;
                                        oVar = lVar3.f114I;
                                        if (z6) {
                                            bVar2 = null;
                                        } else {
                                            bVar2 = null;
                                        }
                                        bVar = bVar2;
                                    } else {
                                        hVar4 = new p020h0.h(null);
                                        oVar = new p044r.o(10);
                                        bVar = null;
                                    }
                                    p020h0.h hVar8 = hVar4;
                                    p044r.o oVar5 = oVar;
                                    long j27 = iVar.f83b;
                                    int i15 = iVar.f84c;
                                    boolean z118 = !z2;
                                    boolean z119 = hVar.f293t;
                                    sparseArray = (SparseArray) cVar15.f1k;
                                    tVar = (p044r.t) sparseArray.get(i4);
                                    if (tVar == null) {
                                        tVar = new p044r.t(9223372036854775806L);
                                        sparseArray.put(i4, tVar);
                                    }
                                    fVar2.f78b = new l(cVar14, c0000a, kVar9, c0136n4, z4, hVar3, kVar, z5, uri, list6, iN4, objQ4, j1119, j26, j27, i15, z118, i4, z119, z116, tVar, hVar.f288o, bVar, hVar8, oVar5, z3, jVar8);
                                }
                            }
                        }
                        z9 = fVar2.f77a;
                        fVar3 = (M.f) fVar2.f78b;
                        uri2 = (Uri) fVar2.f79c;
                        if (z9) {
                            this.f211Z = -9223372036854775807L;
                            this.f213c0 = true;
                            return true;
                        }
                        if (fVar3 == null) {
                            if (uri2 != null) {
                                return false;
                            }
                            ((C.b) ((m) this.f220l.f1k).f140k.m.get(uri2)).d(true);
                            return false;
                        }
                        if (fVar3 instanceof l) {
                            lVar = (l) fVar3;
                            this.f217g0 = lVar;
                            this.f201O = lVar.m;
                            this.f211Z = -9223372036854775807L;
                            this.f230w.add(lVar);
                            fI = I.i();
                            for (t tVar3 : this.f191E) {
                                fI.a(Integer.valueOf(tVar3.f1338q + tVar3.f1337p));
                            }
                            Z zF = fI.f();
                            lVar.f118M = this;
                            lVar.f123R = zF;
                            for (t tVar4 : this.f191E) {
                                tVar4.getClass();
                                tVar4.f1318C = lVar.f126t;
                                if (lVar.f129w) {
                                    tVar4.f1322G = true;
                                }
                            }
                        }
                        this.f190D = fVar3;
                        pVar.f(fVar3, this, this.f225r.H(fVar3.f1485l));
                        this.f227t.h(new C0064u(fVar3.f1484k), fVar3.f1485l, this.f219k, fVar3.m, fVar3.f1486n, fVar3.f1487o, fVar3.f1488p, fVar3.f1489q);
                        return true;
                    }
                    jVar.f98n = new C0046b();
                } else {
                    fVar2 = fVar;
                    fVar2.f79c = uri3;
                    jVar2.f103s &= uri3.equals(jVar2.f99o);
                    jVar2.f99o = uri3;
                }
                z9 = fVar2.f77a;
                fVar3 = (M.f) fVar2.f78b;
                uri2 = (Uri) fVar2.f79c;
                if (z9) {
                    this.f211Z = -9223372036854775807L;
                    this.f213c0 = true;
                    return true;
                }
                if (fVar3 == null) {
                    if (uri2 != null) {
                        return false;
                    }
                    ((C.b) ((m) this.f220l.f1k).f140k.m.get(uri2)).d(true);
                    return false;
                }
                if (fVar3 instanceof l) {
                    lVar = (l) fVar3;
                    this.f217g0 = lVar;
                    this.f201O = lVar.m;
                    this.f211Z = -9223372036854775807L;
                    this.f230w.add(lVar);
                    fI = I.i();
                    while (i5 < r5) {
                        fI.a(Integer.valueOf(tVar3.f1338q + tVar3.f1337p));
                    }
                    Z zF2 = fI.f();
                    lVar.f118M = this;
                    lVar.f123R = zF2;
                    while (i6 < r4) {
                        tVar4.getClass();
                        tVar4.f1318C = lVar.f126t;
                        if (lVar.f129w) {
                            tVar4.f1322G = true;
                        }
                    }
                }
                this.f190D = fVar3;
                pVar.f(fVar3, this, this.f225r.H(fVar3.f1485l));
                this.f227t.h(new C0064u(fVar3.f1484k), fVar3.f1485l, this.f219k, fVar3.m, fVar3.f1486n, fVar3.f1487o, fVar3.f1488p, fVar3.f1489q);
                return true;
            }
        }
        return false;
    }

    @Override // L.e0
    public final long p() {
        if (this.f213c0) {
            return Long.MIN_VALUE;
        }
        if (B()) {
            return this.f211Z;
        }
        long jMax = this.f210Y;
        l lVarZ = z();
        if (!lVarZ.f122Q) {
            ArrayList arrayList = this.f230w;
            lVarZ = arrayList.size() > 1 ? (l) arrayList.get(arrayList.size() - 2) : null;
        }
        if (lVarZ != null) {
            jMax = Math.max(jMax, lVarZ.f1489q);
        }
        if (this.f198L) {
            for (t tVar : this.f191E) {
                jMax = Math.max(jMax, tVar.l());
            }
        }
        return jMax;
    }

    @Override // L.a0
    public final void r() {
        this.f187A.post(this.f232y);
    }

    @Override // L.e0
    public final void v(long j2) {
        P.p pVar = this.f226s;
        if (pVar.c() || B()) {
            return;
        }
        boolean zD = pVar.d();
        j jVar = this.m;
        List list = this.f231x;
        if (zD) {
            this.f190D.getClass();
            if (jVar.f98n != null ? false : jVar.f101q.g(j2, this.f190D, list)) {
                pVar.b();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && jVar.b((l) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            y(size);
        }
        int size2 = (jVar.f98n != null || jVar.f101q.length() < 2) ? list.size() : jVar.f101q.f(j2, list);
        if (size2 < this.f230w.size()) {
            y(size2);
        }
    }

    public final k0 w(P[] pArr) {
        for (int i2 = 0; i2 < pArr.length; i2++) {
            P p2 = pArr[i2];
            C0136n[] c0136nArr = new C0136n[p2.f3993a];
            for (int i3 = 0; i3 < p2.f3993a; i3++) {
                C0136n c0136n = p2.f3996d[i3];
                int iA = this.f223p.a(c0136n);
                C0135m c0135mA = c0136n.a();
                c0135mA.f4088K = iA;
                c0136nArr[i3] = new C0136n(c0135mA);
            }
            pArr[i2] = new P(p2.f3994b, c0136nArr);
        }
        return new k0(pArr);
    }

    public final void y(int i2) {
        ArrayList arrayList;
        p044r.k.g(!this.f226s.d());
        int i3 = i2;
        loop0: while (true) {
            arrayList = this.f230w;
            if (i3 >= arrayList.size()) {
                i3 = -1;
                break;
            }
            int i4 = i3;
            while (true) {
                if (i4 >= arrayList.size()) {
                    l lVar = (l) arrayList.get(i3);
                    int i5 = 0;
                    while (true) {
                        if (i5 >= this.f191E.length) {
                            break loop0;
                        }
                        if (this.f191E[i5].n() > lVar.f(i5)) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                } else if (((l) arrayList.get(i4)).f129w) {
                    break;
                } else {
                    i4++;
                }
            }
            i3++;
        }
        if (i3 == -1) {
            return;
        }
        long j2 = z().f1489q;
        l lVar2 = (l) arrayList.get(i3);
        p044r.w.O(arrayList, i3, arrayList.size());
        for (int i6 = 0; i6 < this.f191E.length; i6++) {
            this.f191E[i6].i(lVar2.f(i6));
        }
        if (arrayList.isEmpty()) {
            this.f211Z = this.f210Y;
        } else {
            ((l) S0.r.j(arrayList)).f124S = true;
        }
        this.f213c0 = false;
        I.g gVar = new I.g(1, this.f196J, null, 3, null, p044r.w.V(lVar2.f1488p), p044r.w.V(j2));
        A.f fVar = this.f227t;
        L.C c2 = fVar.f5b;
        c2.getClass();
        fVar.a(new E(fVar, c2, gVar, 3));
    }

    public final l z() {
        ArrayList arrayList = this.f230w;
        return (l) arrayList.get(arrayList.size() - 1);
    }

    @Override // T.q
    public final void s(T.C c2) {
    }
}
