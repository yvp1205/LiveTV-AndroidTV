package L;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import p037o.C0135m;
import p037o.C0136n;

/* JADX INFO: loaded from: classes.dex */
public final class K implements A, InterfaceC0069z {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final A[] f1199j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final IdentityHashMap f1200k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final B.k f1201l;
    public final ArrayList m = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final HashMap f1202n = new HashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public InterfaceC0069z f1203o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public k0 f1204p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public A[] f1205q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0057m f1206r;

    public K(B.k kVar, long[] jArr, A... aArr) {
        this.f1201l = kVar;
        this.f1199j = aArr;
        kVar.getClass();
        S0.G g2 = S0.I.f2152k;
        S0.Z z2 = S0.Z.f2178n;
        this.f1206r = new C0057m(z2, z2);
        this.f1200k = new IdentityHashMap();
        this.f1205q = new A[0];
        for (int i2 = 0; i2 < aArr.length; i2++) {
            long j2 = jArr[i2];
            if (j2 != 0) {
                this.f1199j[i2] = new i0(aArr[i2], j2);
            }
        }
    }

    @Override // L.InterfaceC0069z
    public final void a(A a2) {
        ArrayList arrayList = this.m;
        arrayList.remove(a2);
        if (arrayList.isEmpty()) {
            A[] aArr = this.f1199j;
            int i2 = 0;
            for (A a3 : aArr) {
                i2 += a3.n().f1404a;
            }
            p037o.P[] pArr = new p037o.P[i2];
            int i3 = 0;
            for (int i4 = 0; i4 < aArr.length; i4++) {
                k0 k0VarN = aArr[i4].n();
                int i5 = k0VarN.f1404a;
                int i6 = 0;
                while (i6 < i5) {
                    p037o.P pA = k0VarN.a(i6);
                    int i7 = pA.f3993a;
                    C0136n[] c0136nArr = new C0136n[i7];
                    for (int i8 = 0; i8 < i7; i8++) {
                        C0136n c0136n = pA.f3996d[i8];
                        C0135m c0135mA = c0136n.a();
                        StringBuilder sb = new StringBuilder();
                        sb.append(i4);
                        sb.append(":");
                        String str = c0136n.f4127a;
                        if (str == null) {
                            str = "";
                        }
                        sb.append(str);
                        c0135mA.f4089a = sb.toString();
                        c0136nArr[i8] = new C0136n(c0135mA);
                    }
                    p037o.P p2 = new p037o.P(i4 + ":" + pA.f3994b, c0136nArr);
                    this.f1202n.put(p2, pA);
                    pArr[i3] = p2;
                    i6++;
                    i3++;
                }
            }
            this.f1204p = new k0(pArr);
            InterfaceC0069z interfaceC0069z = this.f1203o;
            interfaceC0069z.getClass();
            interfaceC0069z.a(this);
        }
    }

    @Override // L.A
    public final long b(long j2, p052v.h0 h0Var) {
        A[] aArr = this.f1205q;
        return (aArr.length > 0 ? aArr[0] : this.f1199j[0]).b(j2, h0Var);
    }

    @Override // L.e0
    public final boolean d() {
        return this.f1206r.d();
    }

    @Override // L.A
    public final void f(InterfaceC0069z interfaceC0069z, long j2) {
        this.f1203o = interfaceC0069z;
        ArrayList arrayList = this.m;
        A[] aArr = this.f1199j;
        Collections.addAll(arrayList, aArr);
        for (A a2 : aArr) {
            a2.f(this, j2);
        }
    }

    @Override // L.e0
    public final long g() {
        return this.f1206r.g();
    }

    @Override // L.A
    public final long h() {
        long j2 = -9223372036854775807L;
        for (A a2 : this.f1205q) {
            long jH = a2.h();
            if (jH == -9223372036854775807L) {
                if (j2 != -9223372036854775807L && a2.t(j2) != j2) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j2 == -9223372036854775807L) {
                for (A a3 : this.f1205q) {
                    if (a3 == a2) {
                        break;
                    }
                    if (a3.t(jH) != jH) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j2 = jH;
            } else if (jH != j2) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j2;
    }

    @Override // L.A
    public final long i(O.t[] tVarArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j2) {
        IdentityHashMap identityHashMap;
        int[] iArr = new int[tVarArr.length];
        int[] iArr2 = new int[tVarArr.length];
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int length = tVarArr.length;
            identityHashMap = this.f1200k;
            if (i3 >= length) {
                break;
            }
            c0 c0Var = c0VarArr[i3];
            Integer num = c0Var == null ? null : (Integer) identityHashMap.get(c0Var);
            iArr[i3] = num == null ? -1 : num.intValue();
            O.t tVar = tVarArr[i3];
            if (tVar != null) {
                String str = tVar.l().f3994b;
                iArr2[i3] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i3] = -1;
            }
            i3++;
        }
        identityHashMap.clear();
        int length2 = tVarArr.length;
        c0[] c0VarArr2 = new c0[length2];
        c0[] c0VarArr3 = new c0[tVarArr.length];
        O.t[] tVarArr2 = new O.t[tVarArr.length];
        A[] aArr = this.f1199j;
        ArrayList arrayList = new ArrayList(aArr.length);
        long j3 = j2;
        int i4 = 0;
        while (i4 < aArr.length) {
            int i5 = i2;
            while (i5 < tVarArr.length) {
                c0VarArr3[i5] = iArr[i5] == i4 ? c0VarArr[i5] : null;
                if (iArr2[i5] == i4) {
                    O.t tVar2 = tVarArr[i5];
                    tVar2.getClass();
                    p037o.P p2 = (p037o.P) this.f1202n.get(tVar2.l());
                    p2.getClass();
                    tVarArr2[i5] = new J(tVar2, p2);
                } else {
                    tVarArr2[i5] = null;
                }
                i5++;
                iArr = iArr;
            }
            int[] iArr3 = iArr;
            A[] aArr2 = aArr;
            int i6 = i4;
            long jI = aArr2[i4].i(tVarArr2, zArr, c0VarArr3, zArr2, j3);
            if (i6 == 0) {
                j3 = jI;
            } else if (jI != j3) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z2 = false;
            for (int i7 = 0; i7 < tVarArr.length; i7++) {
                if (iArr2[i7] == i6) {
                    c0 c0Var2 = c0VarArr3[i7];
                    c0Var2.getClass();
                    c0VarArr2[i7] = c0VarArr3[i7];
                    identityHashMap.put(c0Var2, Integer.valueOf(i6));
                    z2 = true;
                } else if (iArr3[i7] == i6) {
                    p044r.k.g(c0VarArr3[i7] == null);
                }
            }
            if (z2) {
                arrayList.add(aArr2[i6]);
            }
            i4 = i6 + 1;
            aArr = aArr2;
            iArr = iArr3;
            i2 = 0;
        }
        int i8 = i2;
        System.arraycopy(c0VarArr2, i8, c0VarArr, i8, length2);
        this.f1205q = (A[]) arrayList.toArray(new A[i8]);
        AbstractList abstractListU = S0.r.u(arrayList, new A0.a(6));
        this.f1201l.getClass();
        this.f1206r = new C0057m(arrayList, abstractListU);
        return j3;
    }

    @Override // L.A
    public final k0 n() {
        k0 k0Var = this.f1204p;
        k0Var.getClass();
        return k0Var;
    }

    @Override // L.e0
    public final boolean o(p052v.M m) {
        ArrayList arrayList = this.m;
        if (arrayList.isEmpty()) {
            return this.f1206r.o(m);
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((A) arrayList.get(i2)).o(m);
        }
        return false;
    }

    @Override // L.e0
    public final long p() {
        return this.f1206r.p();
    }

    @Override // L.A
    public final void q() {
        for (A a2 : this.f1199j) {
            a2.q();
        }
    }

    @Override // L.d0
    public final void s(e0 e0Var) {
        InterfaceC0069z interfaceC0069z = this.f1203o;
        interfaceC0069z.getClass();
        interfaceC0069z.s(this);
    }

    @Override // L.A
    public final long t(long j2) {
        long jT = this.f1205q[0].t(j2);
        int i2 = 1;
        while (true) {
            A[] aArr = this.f1205q;
            if (i2 >= aArr.length) {
                return jT;
            }
            if (aArr[i2].t(jT) != jT) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i2++;
        }
    }

    @Override // L.A
    public final void u(long j2) {
        for (A a2 : this.f1205q) {
            a2.u(j2);
        }
    }

    @Override // L.e0
    public final void v(long j2) {
        this.f1206r.v(j2);
    }
}
