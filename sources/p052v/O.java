package p052v;

import H.C0015k;
import L.A;
import L.C;
import L.C0048d;
import L.F;
import L.c0;
import L.k0;
import L.r;
import O.a;
import O.b;
import O.h;
import O.j;
import O.l;
import O.m;
import O.o;
import O.s;
import O.t;
import O.u;
import O.v;
import O.w;
import O.x;
import P.d;
import P.e;
import S0.AbstractC0097z;
import S0.C0086n;
import S0.G;
import S0.I;
import S0.V;
import S0.W;
import S0.X;
import S0.Z;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import p037o.P;
import p037o.U;
import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c0[] f5058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public P f5062g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5063h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean[] f5064i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AbstractC0154f[] f5065j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final w f5066k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a0 f5067l;
    public O m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public k0 f5068n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public x f5069o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f5070p;

    public O(AbstractC0154f[] abstractC0154fArr, long j2, w wVar, e eVar, a0 a0Var, P p2, x xVar) {
        this.f5065j = abstractC0154fArr;
        this.f5070p = j2;
        this.f5066k = wVar;
        this.f5067l = a0Var;
        C c2 = p2.f5071a;
        this.f5057b = c2.f1180a;
        this.f5062g = p2;
        this.f5068n = k0.f1403d;
        this.f5069o = xVar;
        this.f5058c = new c0[abstractC0154fArr.length];
        this.f5064i = new boolean[abstractC0154fArr.length];
        long j3 = p2.f5072b;
        long j4 = p2.f5074d;
        a0Var.getClass();
        Object obj = c2.f1180a;
        int i2 = f0.f5190k;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        C cA = c2.a(pair.second);
        Z z2 = (Z) a0Var.f5124d.get(obj2);
        z2.getClass();
        a0Var.f5127g.add(z2);
        Y y2 = (Y) a0Var.f5126f.get(z2);
        if (y2 != null) {
            y2.f5110a.f(y2.f5111b);
        }
        z2.f5115c.add(cA);
        A aB = z2.f5113a.b(cA, eVar, j3);
        a0Var.f5123c.put(aB, z2);
        a0Var.c();
        this.f5056a = j4 != -9223372036854775807L ? new C0048d(aB, true, 0L, j4) : aB;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [L.A, java.lang.Object] */
    public final long a(x xVar, long j2, boolean z2, boolean[] zArr) {
        AbstractC0154f[] abstractC0154fArr;
        c0[] c0VarArr;
        int i2 = 0;
        while (true) {
            boolean z3 = true;
            if (i2 >= xVar.f1777a) {
                break;
            }
            if (z2 || !xVar.a(this.f5069o, i2)) {
                z3 = false;
            }
            this.f5064i[i2] = z3;
            i2++;
        }
        int i3 = 0;
        while (true) {
            abstractC0154fArr = this.f5065j;
            int length = abstractC0154fArr.length;
            c0VarArr = this.f5058c;
            if (i3 >= length) {
                break;
            }
            if (abstractC0154fArr[i3].f5175k == -2) {
                c0VarArr[i3] = null;
            }
            i3++;
        }
        b();
        this.f5069o = xVar;
        c();
        long jI = this.f5056a.i(xVar.f1779c, this.f5064i, this.f5058c, zArr, j2);
        for (int i4 = 0; i4 < abstractC0154fArr.length; i4++) {
            if (abstractC0154fArr[i4].f5175k == -2 && this.f5069o.b(i4)) {
                c0VarArr[i4] = new r();
            }
        }
        this.f5061f = false;
        for (int i5 = 0; i5 < c0VarArr.length; i5++) {
            if (c0VarArr[i5] != null) {
                k.g(xVar.b(i5));
                if (abstractC0154fArr[i5].f5175k != -2) {
                    this.f5061f = true;
                }
            } else {
                k.g(xVar.f1779c[i5] == null);
            }
        }
        return jI;
    }

    public final void b() {
        if (this.m != null) {
            return;
        }
        int i2 = 0;
        while (true) {
            x xVar = this.f5069o;
            if (i2 >= xVar.f1777a) {
                return;
            }
            boolean zB = xVar.b(i2);
            t tVar = this.f5069o.f1779c[i2];
            if (zB && tVar != null) {
                tVar.j();
            }
            i2++;
        }
    }

    public final void c() {
        if (this.m != null) {
            return;
        }
        int i2 = 0;
        while (true) {
            x xVar = this.f5069o;
            if (i2 >= xVar.f1777a) {
                return;
            }
            boolean zB = xVar.b(i2);
            t tVar = this.f5069o.f1779c[i2];
            if (zB && tVar != null) {
                tVar.d();
            }
            i2++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [L.e0, java.lang.Object] */
    public final long d() {
        if (!this.f5060e) {
            return this.f5062g.f5072b;
        }
        long jP = this.f5061f ? this.f5056a.p() : Long.MIN_VALUE;
        return jP == Long.MIN_VALUE ? this.f5062g.f5075e : jP;
    }

    public final long e() {
        return this.f5062g.f5072b + this.f5070p;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [L.A, java.lang.Object] */
    public final void f(float f2, p037o.O o2, boolean z2) {
        this.f5060e = true;
        this.f5068n = this.f5056a.n();
        x xVarJ = j(f2, o2, z2);
        P p2 = this.f5062g;
        long jMax = p2.f5072b;
        long j2 = p2.f5075e;
        if (j2 != -9223372036854775807L && jMax >= j2) {
            jMax = Math.max(0L, j2 - 1);
        }
        long jA = a(xVarJ, jMax, false, new boolean[this.f5065j.length]);
        long j3 = this.f5070p;
        P p3 = this.f5062g;
        this.f5070p = (p3.f5072b - jA) + j3;
        this.f5062g = p3.b(jA);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [L.e0, java.lang.Object] */
    public final boolean g() {
        if (this.f5060e) {
            return !this.f5061f || this.f5056a.p() == Long.MIN_VALUE;
        }
        return false;
    }

    public final boolean h() {
        if (this.f5060e) {
            return g() || d() - this.f5062g.f5072b >= -9223372036854775807L;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [L.A, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void i() {
        b();
        ?? r2 = this.f5056a;
        try {
            boolean z2 = r2 instanceof C0048d;
            a0 a0Var = this.f5067l;
            if (z2) {
                a0Var.f(((C0048d) r2).f1351j);
            } else {
                a0Var.f(r2);
            }
        } catch (RuntimeException e2) {
            k.l("MediaPeriodHolder", "Period release failed.", e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v22, types: [O.s] */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r4v4, types: [O.s[]] */
    /* JADX WARN: Type inference failed for: r6v39, types: [O.s] */
    /* JADX WARN: Type inference failed for: r7v40, types: [O.s] */
    /* JADX WARN: Type inference failed for: r7v57 */
    /* JADX WARN: Type inference failed for: r7v58, types: [O.h] */
    /* JADX WARN: Type inference failed for: r7v60 */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r7v63 */
    public final x j(float f2, p037o.O o2, boolean z2) {
        final j jVar;
        P p2;
        Pair pairE;
        final boolean z3;
        Object obj;
        boolean z4;
        Z zN;
        t bVar;
        int i2;
        int[] iArr;
        P p3;
        int i3;
        int[] iArr2;
        P p4;
        int[] iArr3;
        m mVar;
        int[] iArr4;
        w wVar = this.f5066k;
        AbstractC0154f[] abstractC0154fArr = this.f5065j;
        k0 k0Var = this.f5068n;
        wVar.getClass();
        int i4 = 1;
        int[] iArr5 = new int[abstractC0154fArr.length + 1];
        int length = abstractC0154fArr.length + 1;
        P[][] pArr = new P[length][];
        int[][][] iArr6 = new int[abstractC0154fArr.length + 1][][];
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = k0Var.f1404a;
            pArr[i5] = new P[i6];
            iArr6[i5] = new int[i6][];
        }
        int length2 = abstractC0154fArr.length;
        final int[] iArr7 = new int[length2];
        for (int i7 = 0; i7 < length2; i7++) {
            iArr7[i7] = abstractC0154fArr[i7].C();
        }
        int i8 = 0;
        while (i8 < k0Var.f1404a) {
            P pA = k0Var.a(i8);
            int i9 = pA.f3995c == 5 ? i4 : 0;
            int length3 = abstractC0154fArr.length;
            int i10 = i4;
            int i11 = 0;
            int i12 = 0;
            while (i11 < abstractC0154fArr.length) {
                AbstractC0154f abstractC0154f = abstractC0154fArr[i11];
                w wVar2 = wVar;
                k0 k0Var2 = k0Var;
                int i13 = i4;
                int iMax = 0;
                for (int i14 = 0; i14 < pA.f3993a; i14++) {
                    iMax = Math.max(iMax, abstractC0154f.B(pA.f3996d[i14]) & 7);
                }
                int i15 = iArr5[i11] == 0 ? i13 : 0;
                if (iMax > i12 || (iMax == i12 && i9 != 0 && i10 == 0 && i15 != 0)) {
                    i12 = iMax;
                    i10 = i15;
                    length3 = i11;
                }
                i11++;
                i4 = i13;
                wVar = wVar2;
                k0Var = k0Var2;
            }
            w wVar3 = wVar;
            k0 k0Var3 = k0Var;
            int i16 = i4;
            if (length3 == abstractC0154fArr.length) {
                iArr4 = new int[pA.f3993a];
            } else {
                AbstractC0154f abstractC0154f2 = abstractC0154fArr[length3];
                int[] iArr8 = new int[pA.f3993a];
                for (int i17 = 0; i17 < pA.f3993a; i17++) {
                    iArr8[i17] = abstractC0154f2.B(pA.f3996d[i17]);
                }
                iArr4 = iArr8;
            }
            int i18 = iArr5[length3];
            pArr[length3][i18] = pA;
            iArr6[length3][i18] = iArr4;
            iArr5[length3] = i18 + 1;
            i8++;
            i4 = i16;
            wVar = wVar3;
            k0Var = k0Var3;
        }
        w wVar4 = wVar;
        int i19 = i4;
        int i20 = 0;
        k0[] k0VarArr = new k0[abstractC0154fArr.length];
        String[] strArr = new String[abstractC0154fArr.length];
        int[] iArr9 = new int[abstractC0154fArr.length];
        for (int i21 = 0; i21 < abstractC0154fArr.length; i21++) {
            int i22 = iArr5[i21];
            k0VarArr[i21] = new k0((P[]) p044r.w.L(i22, pArr[i21]));
            iArr6[i21] = (int[][]) p044r.w.L(i22, iArr6[i21]);
            strArr[i21] = abstractC0154fArr[i21].j();
            iArr9[i21] = abstractC0154fArr[i21].f5175k;
        }
        v vVar = new v(iArr9, k0VarArr, iArr7, iArr6, new k0((P[]) p044r.w.L(iArr5[abstractC0154fArr.length], pArr[abstractC0154fArr.length])));
        final O.r rVar = (O.r) wVar4;
        synchronized (rVar.f1761c) {
            try {
                jVar = rVar.f1764f;
                if (jVar.f1723v && p044r.w.f4543a >= 32 && (mVar = rVar.f1765g) != null) {
                    Looper looperMyLooper = Looper.myLooper();
                    k.h(looperMyLooper);
                    if (mVar.f1732d == null && mVar.f1731c == null) {
                        mVar.f1732d = new l(rVar);
                        Handler handler = new Handler(looperMyLooper);
                        mVar.f1731c = handler;
                        mVar.f1729a.addOnSpatializerStateChangedListener(new p055x.t(handler), mVar.f1732d);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int i23 = vVar.f1769a;
        ?? r4 = new s[i23];
        jVar.m.getClass();
        int i24 = 2;
        Pair pairE2 = O.r.e(2, vVar, iArr6, new F(i19, jVar, iArr7), new C0015k(5));
        int i25 = 3;
        int i26 = 4;
        if (pairE2 == null) {
            p2 = null;
            pairE = O.r.e(4, vVar, iArr6, new E.w(jVar, 3), new C0015k(3));
        } else {
            p2 = null;
            pairE = null;
        }
        if (pairE != null) {
            r4[((Integer) pairE.second).intValue()] = (s) pairE.first;
        } else if (pairE2 != null) {
            r4[((Integer) pairE2.second).intValue()] = (s) pairE2.first;
        }
        int i27 = 0;
        while (true) {
            if (i27 >= vVar.f1769a) {
                z3 = false;
                break;
            }
            if (2 == iArr9[i27] && k0VarArr[i27].f1404a > 0) {
                z3 = true;
                break;
            }
            i27++;
        }
        Pair pairE3 = O.r.e(1, vVar, iArr6, new o() { // from class: O.d
            @Override // O.o
            public final Z e(int i28, P p5, int[] iArr10) {
                r rVar2 = rVar;
                rVar2.getClass();
                e eVar = new e(rVar2);
                int i29 = iArr7[i28];
                S0.F fI = I.i();
                for (int i30 = 0; i30 < p5.f3993a; i30++) {
                    fI.a(new f(i28, p5, i30, jVar, iArr10[i30], z3, eVar, i29));
                }
                return fI.f();
            }
        }, new C0015k(4));
        if (pairE3 != null) {
            r4[((Integer) pairE3.second).intValue()] = (s) pairE3.first;
        }
        if (pairE3 == null) {
            obj = p2;
        } else {
            s sVar = (s) pairE3.first;
            obj = sVar.f1767a.f3996d[sVar.f1768b[0]].f4130d;
        }
        Pair pairE4 = O.r.e(3, vVar, iArr6, new F(i24, jVar, obj), new C0015k(6));
        if (pairE4 != null) {
            r4[((Integer) pairE4.second).intValue()] = (s) pairE4.first;
        }
        int i28 = 0;
        while (i28 < i23) {
            int i29 = iArr9[i28];
            if (i29 == i24 || i29 == 1 || i29 == i25 || i29 == i26) {
                i3 = i28;
                iArr2 = iArr9;
            } else {
                k0 k0Var4 = k0VarArr[i28];
                int[][] iArr10 = iArr6[i28];
                int i30 = i20;
                int i31 = i30;
                P p5 = p2;
                ?? r20 = p5;
                while (i30 < k0Var4.f1404a) {
                    P pA2 = k0Var4.a(i30);
                    int[] iArr11 = iArr10[i30];
                    int i32 = i28;
                    ?? r7 = r20;
                    int i33 = i31;
                    P p6 = p5;
                    int i34 = i20;
                    while (i34 < pA2.f3993a) {
                        int i35 = i34;
                        if (AbstractC0154f.m(iArr11[i34], jVar.f1724w)) {
                            p4 = pA2;
                            h hVar = new h(pA2.f3996d[i35], iArr11[i35]);
                            if (r7 != 0) {
                                iArr3 = iArr9;
                                if (AbstractC0097z.f2255a.c(hVar.f1708k, r7.f1708k).c(hVar.f1707j, r7.f1707j).e() > 0) {
                                }
                            } else {
                                iArr3 = iArr9;
                            }
                            r7 = hVar;
                            i33 = i35;
                            p6 = p4;
                        } else {
                            p4 = pA2;
                            iArr3 = iArr9;
                        }
                        i34 = i35 + 1;
                        pA2 = p4;
                        iArr9 = iArr3;
                        r7 = r7;
                    }
                    i30++;
                    p5 = p6;
                    i31 = i33;
                    i28 = i32;
                    r20 = r7;
                }
                i3 = i28;
                iArr2 = iArr9;
                r4[i3] = p5 == null ? p2 : new s(i20, p5, new int[]{i31});
            }
            i28 = i3 + 1;
            iArr9 = iArr2;
            i20 = 0;
            i25 = 3;
            i24 = 2;
            i26 = 4;
        }
        int i36 = vVar.f1769a;
        HashMap map = new HashMap();
        for (int i37 = 0; i37 < i36; i37++) {
            k0 k0Var5 = vVar.f1771c[i37];
            for (int i38 = 0; i38 < k0Var5.f1404a; i38++) {
                if (jVar.f4029p.get(k0Var5.a(i38)) != null) {
                    throw new ClassCastException();
                }
            }
        }
        k0 k0Var6 = vVar.f1774f;
        for (int i39 = 0; i39 < k0Var6.f1404a; i39++) {
            if (jVar.f4029p.get(k0Var6.a(i39)) != null) {
                throw new ClassCastException();
            }
        }
        for (int i40 = 0; i40 < i36; i40++) {
            if (map.get(Integer.valueOf(vVar.f1770b[i40])) != null) {
                throw new ClassCastException();
            }
        }
        int i41 = vVar.f1769a;
        for (int i42 = 0; i42 < i41; i42++) {
            k0 k0Var7 = vVar.f1771c[i42];
            Map map2 = (Map) jVar.f1726y.get(i42);
            if (map2 != null && map2.containsKey(k0Var7)) {
                Map map3 = (Map) jVar.f1726y.get(i42);
                if (map3 != null && map3.get(k0Var7) != null) {
                    throw new ClassCastException();
                }
                r4[i42] = p2;
            }
        }
        for (int i43 = 0; i43 < i23; i43++) {
            int i44 = vVar.f1770b[i43];
            if (jVar.f1727z.get(i43) || jVar.f4030q.contains(Integer.valueOf(i44))) {
                r4[i43] = p2;
            }
        }
        B.k kVar = rVar.f1762d;
        d dVar = rVar.f1776b;
        k.h(dVar);
        kVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i45 = 0;
        while (i45 < r4.length) {
            ?? r8 = r4[i45];
            if (r8 == 0 || r8.f1768b.length <= 1) {
                p3 = p2;
                arrayList.add(p3);
            } else {
                S0.F fI = I.i();
                fI.a(new a(0L, 0L));
                arrayList.add(fI);
                p3 = p2;
            }
            i45++;
            p2 = p3;
        }
        int length4 = r4.length;
        long[][] jArr = new long[length4][];
        for (int i46 = 0; i46 < r4.length; i46++) {
            ?? r13 = r4[i46];
            if (r13 == 0) {
                jArr[i46] = new long[0];
            } else {
                int[] iArr12 = r13.f1768b;
                jArr[i46] = new long[iArr12.length];
                for (int i47 = 0; i47 < iArr12.length; i47++) {
                    long j2 = r13.f1767a.f3996d[iArr12[i47]].f4136j;
                    long[] jArr2 = jArr[i46];
                    if (j2 == -1) {
                        j2 = 0;
                    }
                    jArr2[i47] = j2;
                }
                Arrays.sort(jArr[i46]);
            }
        }
        int[] iArr13 = new int[length4];
        long[] jArr3 = new long[length4];
        for (int i48 = 0; i48 < length4; i48++) {
            long[] jArr4 = jArr[i48];
            jArr3[i48] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        b.v(arrayList, jArr3);
        S0.r.d("expectedValuesPerKey", 2);
        TreeMap treeMap = new TreeMap(X.f2175k);
        V v2 = new V();
        W w2 = new W(treeMap);
        w2.f2174o = v2;
        int i49 = 0;
        while (i49 < length4) {
            long[] jArr5 = jArr[i49];
            if (jArr5.length <= 1) {
                i2 = length4;
                iArr = iArr13;
            } else {
                int length5 = jArr5.length;
                double[] dArr = new double[length5];
                int i50 = 0;
                while (true) {
                    long[] jArr6 = jArr[i49];
                    i2 = length4;
                    double dLog = 0.0d;
                    if (i50 >= jArr6.length) {
                        break;
                    }
                    int[] iArr14 = iArr13;
                    long j3 = jArr6[i50];
                    if (j3 != -1) {
                        dLog = Math.log(j3);
                    }
                    dArr[i50] = dLog;
                    i50++;
                    length4 = i2;
                    iArr13 = iArr14;
                }
                iArr = iArr13;
                int i51 = length5 - 1;
                double d2 = dArr[i51] - dArr[0];
                int i52 = 0;
                while (i52 < i51) {
                    double d3 = dArr[i52];
                    int i53 = i52 + 1;
                    Double dValueOf = Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i53]) * 0.5d) - dArr[0]) / d2);
                    Integer numValueOf = Integer.valueOf(i49);
                    double d4 = d2;
                    Map map4 = w2.m;
                    Collection collection = (Collection) map4.get(dValueOf);
                    if (collection == null) {
                        Collection collectionD = w2.d();
                        if (!collectionD.add(numValueOf)) {
                            throw new AssertionError("New Collection violated the Collection spec");
                        }
                        w2.f2173n++;
                        map4.put(dValueOf, collectionD);
                    } else if (collection.add(numValueOf)) {
                        w2.f2173n++;
                    }
                    i52 = i53;
                    d2 = d4;
                }
            }
            i49++;
            length4 = i2;
            iArr13 = iArr;
            dVar = dVar;
        }
        d dVar2 = dVar;
        int[] iArr15 = iArr13;
        Collection c0086n = w2.f2230k;
        if (c0086n == null) {
            c0086n = new C0086n(0, w2);
            w2.f2230k = c0086n;
        }
        I iJ = I.j(c0086n);
        for (int i54 = 0; i54 < iJ.size(); i54++) {
            int iIntValue = ((Integer) iJ.get(i54)).intValue();
            int i55 = iArr15[iIntValue] + 1;
            iArr15[iIntValue] = i55;
            jArr3[iIntValue] = jArr[iIntValue][i55];
            b.v(arrayList, jArr3);
        }
        for (int i56 = 0; i56 < r4.length; i56++) {
            if (arrayList.get(i56) != null) {
                jArr3[i56] = jArr3[i56] * 2;
            }
        }
        b.v(arrayList, jArr3);
        S0.F fI2 = I.i();
        for (int i57 = 0; i57 < arrayList.size(); i57++) {
            S0.F f3 = (S0.F) arrayList.get(i57);
            fI2.a(f3 == null ? Z.f2178n : f3.f());
        }
        Z zF = fI2.f();
        t[] tVarArr = new t[r4.length];
        for (int i58 = 0; i58 < r4.length; i58++) {
            ?? r6 = r4[i58];
            if (r6 != 0) {
                int[] iArr16 = r6.f1768b;
                if (iArr16.length != 0) {
                    if (iArr16.length == 1) {
                        bVar = new u(r6.f1767a, new int[]{iArr16[0]});
                    } else {
                        long j4 = 25000;
                        bVar = new b(r6.f1767a, iArr16, dVar2, 10000, j4, j4, (I) zF.get(i58));
                    }
                    tVarArr[i58] = bVar;
                }
            }
        }
        g0[] g0VarArr = new g0[i23];
        for (int i59 = 0; i59 < i23; i59++) {
            g0VarArr[i59] = (jVar.f1727z.get(i59) || jVar.f4030q.contains(Integer.valueOf(vVar.f1770b[i59])) || (vVar.f1770b[i59] != -2 && tVarArr[i59] == null)) ? null : g0.f5212c;
        }
        jVar.m.getClass();
        Pair pairCreate = Pair.create(g0VarArr, tVarArr);
        t[] tVarArr2 = (t[]) pairCreate.second;
        List[] listArr = new List[tVarArr2.length];
        for (int i60 = 0; i60 < tVarArr2.length; i60++) {
            t tVar = tVarArr2[i60];
            if (tVar != null) {
                zN = I.n(tVar);
            } else {
                G g2 = I.f2152k;
                zN = Z.f2178n;
            }
            listArr[i60] = zN;
        }
        S0.F f4 = new S0.F(4);
        int i61 = 0;
        while (true) {
            int i62 = vVar.f1769a;
            k0[] k0VarArr2 = vVar.f1771c;
            if (i61 >= i62) {
                break;
            }
            k0 k0Var8 = k0VarArr2[i61];
            List list = listArr[i61];
            int i63 = 0;
            while (i63 < k0Var8.f1404a) {
                P pA3 = k0Var8.a(i63);
                int i64 = k0VarArr2[i61].a(i63).f3993a;
                int[] iArr17 = new int[i64];
                int i65 = 0;
                int i66 = 0;
                while (i65 < i64) {
                    List[] listArr2 = listArr;
                    if ((vVar.f1773e[i61][i63][i65] & 7) == 4) {
                        iArr17[i66] = i65;
                        i66++;
                    }
                    i65++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] iArrCopyOf = Arrays.copyOf(iArr17, i66);
                k0 k0Var9 = k0Var8;
                int iMin = 16;
                String str = null;
                int i67 = 0;
                boolean z5 = false;
                int i68 = 0;
                while (i67 < iArrCopyOf.length) {
                    int[] iArr18 = iArrCopyOf;
                    String str2 = k0VarArr2[i61].a(i63).f3996d[iArrCopyOf[i67]].f4139n;
                    int i69 = i68 + 1;
                    if (i68 == 0) {
                        str = str2;
                    } else {
                        z5 = (!Objects.equals(str, str2)) | z5;
                    }
                    iMin = Math.min(iMin, vVar.f1773e[i61][i63][i67] & 24);
                    i67++;
                    i68 = i69;
                    iArrCopyOf = iArr18;
                }
                if (z5) {
                    iMin = Math.min(iMin, vVar.f1772d[i61]);
                }
                boolean z6 = iMin != 0;
                int i70 = pA3.f3993a;
                int[] iArr19 = new int[i70];
                boolean[] zArr = new boolean[i70];
                for (int i71 = 0; i71 < pA3.f3993a; i71++) {
                    iArr19[i71] = vVar.f1773e[i61][i63][i71] & 7;
                    int i72 = 0;
                    while (true) {
                        if (i72 >= list.size()) {
                            z4 = false;
                            break;
                        }
                        t tVar2 = (t) list.get(i72);
                        if (tVar2.l().equals(pA3) && tVar2.u(i71) != -1) {
                            z4 = true;
                            break;
                        }
                        i72++;
                    }
                    zArr[i71] = z4;
                }
                f4.a(new U(pA3, z6, iArr19, zArr));
                i63++;
                listArr = listArr3;
                k0Var8 = k0Var9;
            }
            i61++;
        }
        k0 k0Var10 = vVar.f1774f;
        for (int i73 = 0; i73 < k0Var10.f1404a; i73++) {
            P pA4 = k0Var10.a(i73);
            int[] iArr20 = new int[pA4.f3993a];
            Arrays.fill(iArr20, 0);
            f4.a(new U(pA4, false, iArr20, new boolean[pA4.f3993a]));
        }
        x xVar = new x((g0[]) pairCreate.first, (t[]) pairCreate.second, new p037o.V(f4.f()), vVar);
        for (int i74 = 0; i74 < xVar.f1777a; i74++) {
            if (xVar.b(i74)) {
                k.g(xVar.f1779c[i74] != null || this.f5065j[i74].f5175k == -2);
            } else {
                k.g(xVar.f1779c[i74] == null);
            }
        }
        for (t tVar3 : xVar.f1779c) {
            if (tVar3 != null) {
                tVar3.p(f2);
                tVar3.b(z2);
            }
        }
        return xVar;
    }

    public final void k() {
        Object obj = this.f5056a;
        if (obj instanceof C0048d) {
            long j2 = this.f5062g.f5074d;
            if (j2 == -9223372036854775807L) {
                j2 = Long.MIN_VALUE;
            }
            C0048d c0048d = (C0048d) obj;
            c0048d.f1354n = 0L;
            c0048d.f1355o = j2;
        }
    }
}
