package M;

import E.B;
import L.C0064u;
import L.E;
import L.b0;
import L.c0;
import L.d0;
import L.e0;
import android.net.Uri;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p037o.C;
import p037o.C0136n;
import p044r.w;
import p052v.M;

/* JADX INFO: loaded from: classes.dex */
public final class j implements c0, e0, P.j, P.m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public i f1495A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f1496B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public long f1497C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f1498D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public a f1499E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f1500F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f1501G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f1502H;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1503j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int[] f1504k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0136n[] f1505l;
    public final boolean[] m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final k f1506n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f1507o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final A.f f1508p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final B.k f1509q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final P.p f1510r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final d f1511s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList f1512t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final List f1513u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final b0 f1514v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final b0[] f1515w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C.d f1516x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public f f1517y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public C0136n f1518z;

    public j(int i2, int[] iArr, C0136n[] c0136nArr, k kVar, d0 d0Var, P.e eVar, long j2, A.j jVar, A.f fVar, B.k kVar2, A.f fVar2, boolean z2) {
        this.f1503j = i2;
        int i3 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.f1504k = iArr;
        this.f1505l = c0136nArr == null ? new C0136n[0] : c0136nArr;
        this.f1506n = kVar;
        this.f1507o = d0Var;
        this.f1508p = fVar2;
        this.f1509q = kVar2;
        this.f1500F = z2;
        this.f1510r = new P.p("ChunkSampleStream");
        this.f1511s = new d();
        ArrayList arrayList = new ArrayList();
        this.f1512t = arrayList;
        this.f1513u = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.f1515w = new b0[length];
        this.m = new boolean[length];
        int i4 = length + 1;
        int[] iArr2 = new int[i4];
        b0[] b0VarArr = new b0[i4];
        jVar.getClass();
        b0 b0Var = new b0(eVar, jVar, fVar);
        this.f1514v = b0Var;
        iArr2[0] = i2;
        b0VarArr[0] = b0Var;
        while (i3 < length) {
            b0 b0Var2 = new b0(eVar, null, null);
            this.f1515w[i3] = b0Var2;
            int i5 = i3 + 1;
            b0VarArr[i5] = b0Var2;
            iArr2[i5] = this.f1504k[i3];
            i3 = i5;
        }
        this.f1516x = new C.d(9, iArr2, b0VarArr);
        this.f1496B = j2;
        this.f1497C = j2;
    }

    public final int A(int i2, int i3) {
        ArrayList arrayList;
        do {
            i3++;
            arrayList = this.f1512t;
            if (i3 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((a) arrayList.get(i3)).c(0) <= i2);
        return i3 - 1;
    }

    public final void B(p057y.b bVar) {
        this.f1495A = bVar;
        b0 b0Var = this.f1514v;
        b0Var.g();
        A.c cVar = b0Var.f1330h;
        if (cVar != null) {
            cVar.J(b0Var.f1327e);
            b0Var.f1330h = null;
            b0Var.f1329g = null;
        }
        for (b0 b0Var2 : this.f1515w) {
            b0Var2.g();
            A.c cVar2 = b0Var2.f1330h;
            if (cVar2 != null) {
                cVar2.J(b0Var2.f1327e);
                b0Var2.f1330h = null;
                b0Var2.f1329g = null;
            }
        }
        this.f1510r.e(this);
    }

    public final void C(long j2) throws Throwable {
        ArrayList arrayList;
        a aVar;
        this.f1497C = j2;
        int i2 = 0;
        this.f1500F = false;
        if (y()) {
            this.f1496B = j2;
            return;
        }
        int i3 = 0;
        while (true) {
            arrayList = this.f1512t;
            if (i3 < arrayList.size()) {
                aVar = (a) arrayList.get(i3);
                long j3 = aVar.f1488p;
                if (j3 == j2 && aVar.f1458t == -9223372036854775807L) {
                    break;
                } else if (j3 <= j2) {
                    i3++;
                }
            }
            aVar = null;
            break;
        }
        b0 b0Var = this.f1514v;
        boolean z2 = aVar != null ? b0Var.z(aVar.c(0)) : b0Var.A(j2, j2 < g());
        b0[] b0VarArr = this.f1515w;
        if (z2) {
            this.f1498D = A(b0Var.n(), 0);
            int length = b0VarArr.length;
            while (i2 < length) {
                b0VarArr[i2].A(j2, true);
                i2++;
            }
            return;
        }
        this.f1496B = j2;
        this.f1502H = false;
        arrayList.clear();
        this.f1498D = 0;
        P.p pVar = this.f1510r;
        if (pVar.d()) {
            b0Var.g();
            int length2 = b0VarArr.length;
            while (i2 < length2) {
                b0VarArr[i2].g();
                i2++;
            }
            pVar.b();
            return;
        }
        pVar.f1851l = null;
        b0Var.y(false);
        for (b0 b0Var2 : b0VarArr) {
            b0Var2.y(false);
        }
    }

    @Override // L.c0
    public final void a() throws IOException {
        P.p pVar = this.f1510r;
        pVar.a();
        this.f1514v.t();
        if (pVar.d()) {
            return;
        }
        this.f1506n.a();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [L.d0, java.lang.Object] */
    @Override // P.j
    public final A0.g c(P.l lVar, long j2, long j3, IOException iOException, int i2) {
        A0.g gVar;
        f fVar = (f) lVar;
        long j4 = fVar.f1490r.f4852k;
        boolean z2 = fVar instanceof a;
        ArrayList arrayList = this.f1512t;
        int size = arrayList.size() - 1;
        boolean z3 = (j4 != 0 && z2 && x(size)) ? false : true;
        Uri uri = fVar.f1490r.f4853l;
        C0064u c0064u = new C0064u(j3);
        w.V(fVar.f1488p);
        w.V(fVar.f1489q);
        B b2 = new B(iOException, i2);
        k kVar = this.f1506n;
        B.k kVar2 = this.f1509q;
        if (!kVar.f(fVar, z3, b2, kVar2)) {
            gVar = null;
        } else if (z3) {
            if (z2) {
                p044r.k.g(r(size) == fVar);
                if (arrayList.isEmpty()) {
                    this.f1496B = this.f1497C;
                }
            }
            gVar = P.p.f1847n;
        } else {
            p044r.k.w("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
            gVar = null;
        }
        if (gVar == null) {
            kVar2.getClass();
            long jI = B.k.I(b2);
            gVar = jI != -9223372036854775807L ? new A0.g(0, jI, false) : P.p.f1848o;
        }
        boolean zA = gVar.a();
        this.f1508p.f(c0064u, fVar.f1485l, this.f1503j, fVar.m, fVar.f1486n, fVar.f1487o, fVar.f1488p, fVar.f1489q, iOException, !zA);
        if (!zA) {
            this.f1517y = null;
            kVar2.getClass();
            this.f1507o.s(this);
        }
        return gVar;
    }

    @Override // L.e0
    public final boolean d() {
        return this.f1510r.d();
    }

    @Override // P.m
    public final void e() {
        this.f1514v.x();
        for (b0 b0Var : this.f1515w) {
            b0Var.x();
        }
        this.f1506n.release();
        i iVar = this.f1495A;
        if (iVar != null) {
            p057y.b bVar = (p057y.b) iVar;
            synchronized (bVar) {
                p057y.m mVar = (p057y.m) bVar.f5688w.remove(this);
                if (mVar != null) {
                    mVar.f5769a.x();
                }
            }
        }
    }

    @Override // L.e0
    public final long g() {
        if (y()) {
            return this.f1496B;
        }
        if (this.f1502H) {
            return Long.MIN_VALUE;
        }
        return w().f1489q;
    }

    @Override // L.c0
    public final boolean j() {
        return !y() && this.f1514v.r(this.f1502H);
    }

    @Override // L.c0
    public final int k(p031l1.n nVar, p050u.f fVar, int i2) {
        if (y()) {
            return -3;
        }
        a aVar = this.f1499E;
        b0 b0Var = this.f1514v;
        if (aVar != null && aVar.c(0) <= b0Var.n()) {
            return -3;
        }
        z();
        return b0Var.w(nVar, fVar, i2, this.f1502H);
    }

    /* JADX WARN: Type inference failed for: r13v2, types: [L.d0, java.lang.Object] */
    @Override // P.j
    public final void l(P.l lVar, long j2, long j3) {
        f fVar = (f) lVar;
        this.f1517y = null;
        this.f1506n.c(fVar);
        long j4 = fVar.f1483j;
        Uri uri = fVar.f1490r.f4853l;
        C0064u c0064u = new C0064u(j3);
        this.f1509q.getClass();
        this.f1508p.e(c0064u, fVar.f1485l, this.f1503j, fVar.m, fVar.f1486n, fVar.f1487o, fVar.f1488p, fVar.f1489q);
        this.f1507o.s(this);
    }

    /* JADX WARN: Type inference failed for: r13v5, types: [L.d0, java.lang.Object] */
    @Override // P.j
    public final void m(P.l lVar, long j2, long j3, boolean z2) {
        f fVar = (f) lVar;
        this.f1517y = null;
        this.f1499E = null;
        long j4 = fVar.f1483j;
        Uri uri = fVar.f1490r.f4853l;
        C0064u c0064u = new C0064u(j3);
        this.f1509q.getClass();
        this.f1508p.c(c0064u, fVar.f1485l, this.f1503j, fVar.m, fVar.f1486n, fVar.f1487o, fVar.f1488p, fVar.f1489q);
        if (z2) {
            return;
        }
        if (y()) {
            this.f1514v.y(false);
            for (b0 b0Var : this.f1515w) {
                b0Var.y(false);
            }
        } else if (fVar instanceof a) {
            ArrayList arrayList = this.f1512t;
            r(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.f1496B = this.f1497C;
            }
        }
        this.f1507o.s(this);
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
    @Override // L.e0
    public final boolean o(M m) {
        long j2;
        List list;
        if (!this.f1502H) {
            P.p pVar = this.f1510r;
            if (!pVar.d() && !pVar.c()) {
                boolean zY = y();
                if (zY) {
                    list = Collections.EMPTY_LIST;
                    j2 = this.f1496B;
                } else {
                    j2 = w().f1489q;
                    list = this.f1513u;
                }
                this.f1506n.g(m, j2, list, this.f1511s);
                d dVar = this.f1511s;
                boolean z2 = dVar.f1471a;
                f fVar = (f) dVar.f1472b;
                dVar.f1472b = null;
                dVar.f1471a = false;
                if (z2) {
                    this.f1496B = -9223372036854775807L;
                    this.f1502H = true;
                    return true;
                }
                if (fVar != null) {
                    this.f1517y = fVar;
                    boolean z3 = fVar instanceof a;
                    C.d dVar2 = this.f1516x;
                    if (z3) {
                        a aVar = (a) fVar;
                        if (zY) {
                            long j3 = aVar.f1488p;
                            long j4 = this.f1496B;
                            if (j3 < j4) {
                                this.f1514v.f1341t = j4;
                                for (b0 b0Var : this.f1515w) {
                                    b0Var.f1341t = this.f1496B;
                                }
                                if (this.f1500F) {
                                    C0136n c0136n = aVar.m;
                                    this.f1501G = !C.a(c0136n.f4139n, c0136n.f4137k);
                                }
                            }
                            this.f1500F = false;
                            this.f1496B = -9223372036854775807L;
                        }
                        aVar.f1460v = dVar2;
                        b0[] b0VarArr = (b0[]) dVar2.f276l;
                        int[] iArr = new int[b0VarArr.length];
                        for (int i2 = 0; i2 < b0VarArr.length; i2++) {
                            b0 b0Var2 = b0VarArr[i2];
                            iArr[i2] = b0Var2.f1338q + b0Var2.f1337p;
                        }
                        aVar.f1461w = iArr;
                        this.f1512t.add(aVar);
                    } else if (fVar instanceof m) {
                        ((m) fVar).f1526t = dVar2;
                    }
                    pVar.f(fVar, this, this.f1509q.H(fVar.f1485l));
                    this.f1508p.h(new C0064u(fVar.f1484k), fVar.f1485l, this.f1503j, fVar.m, fVar.f1486n, fVar.f1487o, fVar.f1488p, fVar.f1489q);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // L.e0
    public final long p() {
        if (this.f1502H) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.f1496B;
        }
        long jMax = this.f1497C;
        a aVarW = w();
        if (!aVarW.b()) {
            ArrayList arrayList = this.f1512t;
            aVarW = arrayList.size() > 1 ? (a) arrayList.get(arrayList.size() - 2) : null;
        }
        if (aVarW != null) {
            jMax = Math.max(jMax, aVarW.f1489q);
        }
        return Math.max(jMax, this.f1514v.l());
    }

    public final a r(int i2) {
        ArrayList arrayList = this.f1512t;
        a aVar = (a) arrayList.get(i2);
        w.O(arrayList, i2, arrayList.size());
        this.f1498D = Math.max(this.f1498D, arrayList.size());
        int i3 = 0;
        this.f1514v.i(aVar.c(0));
        while (true) {
            b0[] b0VarArr = this.f1515w;
            if (i3 >= b0VarArr.length) {
                return aVar;
            }
            b0 b0Var = b0VarArr[i3];
            i3++;
            b0Var.i(aVar.c(i3));
        }
    }

    @Override // L.c0
    public final int s(long j2) {
        if (y()) {
            return 0;
        }
        boolean z2 = this.f1502H;
        b0 b0Var = this.f1514v;
        int iP = b0Var.p(j2, z2);
        a aVar = this.f1499E;
        if (aVar != null) {
            iP = Math.min(iP, aVar.c(0) - b0Var.n());
        }
        b0Var.B(iP);
        z();
        return iP;
    }

    public final void u(long j2) throws Throwable {
        long j3;
        if (y()) {
            return;
        }
        b0 b0Var = this.f1514v;
        int i2 = b0Var.f1338q;
        b0Var.f(j2, true);
        b0 b0Var2 = this.f1514v;
        int i3 = b0Var2.f1338q;
        if (i3 > i2) {
            synchronized (b0Var2) {
                j3 = b0Var2.f1337p == 0 ? Long.MIN_VALUE : b0Var2.f1335n[b0Var2.f1339r];
            }
            int i4 = 0;
            while (true) {
                b0[] b0VarArr = this.f1515w;
                if (i4 >= b0VarArr.length) {
                    break;
                }
                b0VarArr[i4].f(j3, this.m[i4]);
                i4++;
            }
        }
        int iMin = Math.min(A(i3, 0), this.f1498D);
        if (iMin > 0) {
            w.O(this.f1512t, 0, iMin);
            this.f1498D -= iMin;
        }
    }

    @Override // L.e0
    public final void v(long j2) {
        P.p pVar = this.f1510r;
        if (pVar.c() || y()) {
            return;
        }
        boolean zD = pVar.d();
        List list = this.f1513u;
        k kVar = this.f1506n;
        ArrayList arrayList = this.f1512t;
        if (zD) {
            f fVar = this.f1517y;
            fVar.getClass();
            boolean z2 = fVar instanceof a;
            if (!(z2 && x(arrayList.size() - 1)) && kVar.d(j2, fVar, list)) {
                pVar.b();
                if (z2) {
                    this.f1499E = (a) fVar;
                    return;
                }
                return;
            }
            return;
        }
        int iE = kVar.e(j2, list);
        if (iE < arrayList.size()) {
            p044r.k.g(!pVar.d());
            int size = arrayList.size();
            while (true) {
                if (iE >= size) {
                    iE = -1;
                    break;
                } else if (!x(iE)) {
                    break;
                } else {
                    iE++;
                }
            }
            if (iE == -1) {
                return;
            }
            long j3 = w().f1489q;
            a aVarR = r(iE);
            if (arrayList.isEmpty()) {
                this.f1496B = this.f1497C;
            }
            this.f1502H = false;
            I.g gVar = new I.g(1, this.f1503j, null, 3, null, w.V(aVarR.f1488p), w.V(j3));
            A.f fVar2 = this.f1508p;
            L.C c2 = fVar2.f5b;
            c2.getClass();
            fVar2.a(new E(fVar2, c2, gVar, 3));
        }
    }

    public final a w() {
        ArrayList arrayList = this.f1512t;
        return (a) arrayList.get(arrayList.size() - 1);
    }

    public final boolean x(int i2) {
        int iN;
        a aVar = (a) this.f1512t.get(i2);
        if (this.f1514v.n() > aVar.c(0)) {
            return true;
        }
        int i3 = 0;
        do {
            b0[] b0VarArr = this.f1515w;
            if (i3 >= b0VarArr.length) {
                return false;
            }
            iN = b0VarArr[i3].n();
            i3++;
        } while (iN <= aVar.c(i3));
        return true;
    }

    public final boolean y() {
        return this.f1496B != -9223372036854775807L;
    }

    public final void z() {
        int iA = A(this.f1514v.n(), this.f1498D - 1);
        while (true) {
            int i2 = this.f1498D;
            if (i2 > iA) {
                return;
            }
            this.f1498D = i2 + 1;
            a aVar = (a) this.f1512t.get(i2);
            C0136n c0136n = aVar.m;
            if (!c0136n.equals(this.f1518z)) {
                this.f1508p.b(this.f1503j, c0136n, aVar.f1486n, aVar.f1487o, aVar.f1488p);
            }
            this.f1518z = c0136n;
        }
    }
}
