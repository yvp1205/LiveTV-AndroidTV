package J;

import A.j;
import B.f;
import B.k;
import L.A;
import L.C0057m;
import L.InterfaceC0069z;
import L.c0;
import L.d0;
import L.e0;
import L.k0;
import O.t;
import P.e;
import P.q;
import S0.G;
import S0.I;
import S0.Z;
import S0.r;
import java.util.AbstractList;
import java.util.ArrayList;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p037o.P;
import p048t.g;
import p048t.h;
import p048t.z;
import p052v.M;
import p052v.h0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements A, d0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f f989j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final z f990k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q f991l;
    public final j m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final A.f f992n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final k f993o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final A.f f994p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final e f995q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final k0 f996r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final k f997s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public InterfaceC0069z f998t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public K.c f999u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public M.j[] f1000v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public C0057m f1001w;

    public c(K.c cVar, f fVar, z zVar, k kVar, j jVar, A.f fVar2, k kVar2, A.f fVar3, q qVar, e eVar) {
        this.f999u = cVar;
        this.f989j = fVar;
        this.f990k = zVar;
        this.f991l = qVar;
        this.m = jVar;
        this.f992n = fVar2;
        this.f993o = kVar2;
        this.f994p = fVar3;
        this.f995q = eVar;
        this.f997s = kVar;
        P[] pArr = new P[cVar.f1044f.length];
        int i2 = 0;
        while (true) {
            K.b[] bVarArr = cVar.f1044f;
            if (i2 >= bVarArr.length) {
                this.f996r = new k0(pArr);
                this.f1000v = new M.j[0];
                kVar.getClass();
                G g2 = I.f2152k;
                Z z2 = Z.f2178n;
                this.f1001w = new C0057m(z2, z2);
                return;
            }
            C0136n[] c0136nArr = bVarArr[i2].f1033j;
            C0136n[] c0136nArr2 = new C0136n[c0136nArr.length];
            for (int i3 = 0; i3 < c0136nArr.length; i3++) {
                C0136n c0136n = c0136nArr[i3];
                C0135m c0135mA = c0136n.a();
                c0135mA.f4088K = jVar.a(c0136n);
                C0136n c0136n2 = new C0136n(c0135mA);
                if (fVar.f77a && ((p028k1.c) fVar.f79c).a(c0136n2)) {
                    C0135m c0135mA2 = c0136n2.a();
                    c0135mA2.m = C.m("application/x-media3-cues");
                    c0135mA2.f4085H = ((p028k1.c) fVar.f79c).c(c0136n2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(c0136n2.f4139n);
                    String str = c0136n2.f4137k;
                    sb.append(str != null ? " ".concat(str) : "");
                    c0135mA2.f4098j = sb.toString();
                    c0135mA2.f4105r = Long.MAX_VALUE;
                    c0136n2 = new C0136n(c0135mA2);
                }
                c0136nArr2[i3] = c0136n2;
            }
            pArr[i2] = new P(Integer.toString(i2), c0136nArr2);
            i2++;
        }
    }

    @Override // L.A
    public final long b(long j2, h0 h0Var) {
        for (M.j jVar : this.f1000v) {
            if (jVar.f1503j == 2) {
                return jVar.f1506n.b(j2, h0Var);
            }
        }
        return j2;
    }

    @Override // L.e0
    public final boolean d() {
        return this.f1001w.d();
    }

    @Override // L.A
    public final void f(InterfaceC0069z interfaceC0069z, long j2) {
        this.f998t = interfaceC0069z;
        interfaceC0069z.a(this);
    }

    @Override // L.e0
    public final long g() {
        return this.f1001w.g();
    }

    @Override // L.A
    public final long h() {
        return -9223372036854775807L;
    }

    @Override // L.A
    public final long i(t[] tVarArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j2) {
        int i2;
        t tVar;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (i3 < tVarArr.length) {
            c0 c0Var = c0VarArr[i3];
            if (c0Var != null) {
                M.j jVar = (M.j) c0Var;
                t tVar2 = tVarArr[i3];
                if (tVar2 == null || !zArr[i3]) {
                    jVar.B(null);
                    c0VarArr[i3] = null;
                } else {
                    ((b) jVar.f1506n).f985e = tVar2;
                    arrayList.add(jVar);
                }
            }
            if (c0VarArr[i3] != null || (tVar = tVarArr[i3]) == null) {
                i2 = i3;
            } else {
                int iB = this.f996r.b(tVar.l());
                K.c cVar = this.f999u;
                f fVar = this.f989j;
                h hVarE = ((g) fVar.f78b).e();
                z zVar = this.f990k;
                if (zVar != null) {
                    hVarE.p(zVar);
                }
                i2 = i3;
                M.j jVar2 = new M.j(this.f999u.f1044f[iB].f1024a, null, null, new b(this.f991l, cVar, iB, tVar, hVarE, (p028k1.c) fVar.f79c, fVar.f77a), this, this.f995q, j2, this.m, this.f992n, this.f993o, this.f994p, false);
                arrayList.add(jVar2);
                c0VarArr[i2] = jVar2;
                zArr2[i2] = true;
            }
            i3 = i2 + 1;
        }
        M.j[] jVarArr = new M.j[arrayList.size()];
        this.f1000v = jVarArr;
        arrayList.toArray(jVarArr);
        AbstractList abstractListU = r.u(arrayList, new A0.a(4));
        this.f997s.getClass();
        this.f1001w = new C0057m(arrayList, abstractListU);
        return j2;
    }

    @Override // L.A
    public final k0 n() {
        return this.f996r;
    }

    @Override // L.e0
    public final boolean o(M m) {
        return this.f1001w.o(m);
    }

    @Override // L.e0
    public final long p() {
        return this.f1001w.p();
    }

    @Override // L.A
    public final void q() {
        this.f991l.a();
    }

    @Override // L.d0
    public final void s(e0 e0Var) {
        InterfaceC0069z interfaceC0069z = this.f998t;
        interfaceC0069z.getClass();
        interfaceC0069z.s(this);
    }

    @Override // L.A
    public final long t(long j2) throws Throwable {
        for (M.j jVar : this.f1000v) {
            jVar.C(j2);
        }
        return j2;
    }

    @Override // L.A
    public final void u(long j2) throws Throwable {
        for (M.j jVar : this.f1000v) {
            jVar.u(j2);
        }
    }

    @Override // L.e0
    public final void v(long j2) {
        this.f1001w.v(j2);
    }
}
