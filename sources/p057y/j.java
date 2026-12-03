package p057y;

import E.B;
import H.E;
import L.C0046b;
import L.T;
import M.d;
import M.e;
import M.f;
import M.g;
import M.k;
import M.n;
import O.t;
import P.i;
import P.q;
import S0.I;
import T.C0108k;
import T.o;
import X.a;
import android.os.SystemClock;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import p037o.C;
import p037o.C0136n;
import p044r.w;
import p048t.h;
import p048t.u;
import p052v.h0;
import p059z.b;
import p059z.c;
import p059z.m;

/* JADX INFO: loaded from: classes.dex */
public final class j implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f5747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f5748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f5749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f5751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f5752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m f5754h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i[] f5755i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public t f5756j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f5757k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5758l;
    public C0046b m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5759n;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, y.j] */
    public j(d dVar, q qVar, c cVar, T t2, int i2, int[] iArr, t tVar, int i3, h hVar, long j2, int i4, boolean z2, ArrayList arrayList, m mVar) {
        int i5;
        o kVar;
        e eVar;
        ?? obj = new Object();
        obj.f5747a = qVar;
        obj.f5757k = cVar;
        obj.f5748b = t2;
        obj.f5749c = iArr;
        obj.f5756j = tVar;
        obj.f5750d = i3;
        obj.f5751e = hVar;
        obj.f5758l = i2;
        obj.f5752f = j2;
        obj.f5753g = i4;
        m mVar2 = mVar;
        obj.f5754h = mVar2;
        long jD = cVar.d(i2);
        ArrayList arrayListH = obj.h();
        obj.f5755i = new i[tVar.length()];
        int i6 = 0;
        int i7 = 0;
        j jVar = obj;
        while (i7 < jVar.f5755i.length) {
            m mVar3 = (m) arrayListH.get(tVar.e(i7));
            b bVarI = t2.i(mVar3.f5892k);
            i[] iVarArr = jVar.f5755i;
            b bVar = bVarI == null ? (b) mVar3.f5892k.get(i6) : bVarI;
            C0136n c0136n = mVar3.f5891j;
            dVar.getClass();
            String str = c0136n.m;
            if (C.k(str)) {
                if (dVar.f1471a) {
                    kVar = new p042q0.h(((p028k1.c) dVar.f1472b).d(c0136n), c0136n);
                } else {
                    eVar = null;
                    i5 = i7;
                    mVar3 = mVar3;
                    iVarArr = iVarArr;
                }
                long j3 = jD;
                iVarArr[i5] = new i(j3, mVar3, bVar, eVar, 0L, mVar3.d());
                i7 = i5 + 1;
                jVar = this;
                mVar2 = mVar;
                jD = j3;
                i6 = 0;
            } else {
                if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                    i5 = i7;
                    kVar = new p030l0.d((p028k1.c) dVar.f1472b, dVar.f1471a ? 1 : 3);
                } else if (Objects.equals(str, "image/jpeg")) {
                    kVar = new a(1);
                } else if (Objects.equals(str, "image/png")) {
                    kVar = new a(1, (byte) 0);
                } else {
                    int i8 = z2 ? 4 : 0;
                    i5 = i7;
                    kVar = new p035n0.k((p028k1.c) dVar.f1472b, dVar.f1471a ? i8 : i8 | 32, null, null, arrayList, mVar2);
                }
                eVar = new e(kVar, i3, c0136n);
                long j4 = jD;
                iVarArr[i5] = new i(j4, mVar3, bVar, eVar, 0L, mVar3.d());
                i7 = i5 + 1;
                jVar = this;
                mVar2 = mVar;
                jD = j4;
                i6 = 0;
            }
            i5 = i7;
            eVar = new e(kVar, i3, c0136n);
            long j5 = jD;
            iVarArr[i5] = new i(j5, mVar3, bVar, eVar, 0L, mVar3.d());
            i7 = i5 + 1;
            jVar = this;
            mVar2 = mVar;
            jD = j5;
            i6 = 0;
        }
    }

    @Override // M.k
    public final void a() throws C0046b {
        C0046b c0046b = this.m;
        if (c0046b != null) {
            throw c0046b;
        }
        this.f5747a.a();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    @Override // M.k
    public final long b(long j2, h0 h0Var) {
        long jF;
        for (i iVar : this.f5755i) {
            h hVar = iVar.f5744d;
            long j3 = iVar.f5746f;
            h hVar2 = iVar.f5744d;
            if (hVar != null) {
                long jD = iVar.d();
                if (jD != 0) {
                    p044r.k.h(hVar2);
                    long jA = hVar2.a(j2, iVar.f5745e) + j3;
                    long jF2 = iVar.f(jA);
                    if (jF2 >= j2) {
                        jF = jF2;
                    } else {
                        if (jD != -1) {
                            p044r.k.h(hVar2);
                            if (jA >= ((hVar2.u() + j3) + jD) - 1) {
                                jF = jF2;
                            }
                        }
                        jF = iVar.f(jA + 1);
                    }
                    return h0Var.a(j2, jF2, jF);
                }
            }
        }
        return j2;
    }

    @Override // M.k
    public final void c(f fVar) {
        if (fVar instanceof M.m) {
            int iA = this.f5756j.a(((M.m) fVar).m);
            i[] iVarArr = this.f5755i;
            i iVar = iVarArr[iA];
            if (iVar.f5744d == null) {
                g gVar = iVar.f5741a;
                p044r.k.h(gVar);
                T.C c2 = ((e) gVar).f1481q;
                C0108k c0108k = c2 instanceof C0108k ? (C0108k) c2 : null;
                if (c0108k != null) {
                    m mVar = iVar.f5742b;
                    iVarArr[iA] = new i(iVar.f5745e, mVar, iVar.f5743c, iVar.f5741a, iVar.f5746f, new E(c0108k, mVar.f5893l));
                }
            }
        }
        m mVar2 = this.f5754h;
        if (mVar2 != null) {
            long j2 = mVar2.f5772d;
            if (j2 == -9223372036854775807L || fVar.f1489q > j2) {
                mVar2.f5772d = fVar.f1489q;
            }
            mVar2.f5773e.f5779p = true;
        }
    }

    @Override // M.k
    public final boolean d(long j2, f fVar, List list) {
        if (this.m != null) {
            return false;
        }
        return this.f5756j.g(j2, fVar, list);
    }

    @Override // M.k
    public final int e(long j2, List list) {
        return (this.m != null || this.f5756j.length() < 2) ? list.size() : this.f5756j.f(j2, list);
    }

    @Override // M.k
    public final boolean f(f fVar, boolean z2, B b2, B.k kVar) {
        long jMax;
        if (z2) {
            m mVar = this.f5754h;
            if (mVar != null) {
                long j2 = mVar.f5772d;
                boolean z3 = j2 != -9223372036854775807L && j2 < fVar.f1488p;
                n nVar = mVar.f5773e;
                if (nVar.f5778o.f5849d) {
                    if (!nVar.f5780q) {
                        if (z3) {
                            if (nVar.f5779p) {
                                nVar.f5780q = true;
                                nVar.f5779p = false;
                                g gVar = nVar.f5775k.f5695k;
                                gVar.f5719M.removeCallbacks(gVar.f5712F);
                                gVar.B();
                                return true;
                            }
                        }
                    }
                    return true;
                }
            }
            boolean z4 = this.f5757k.f5849d;
            i[] iVarArr = this.f5755i;
            if (!z4 && (fVar instanceof n)) {
                IOException iOException = (IOException) b2.f477k;
                if ((iOException instanceof u) && ((u) iOException).m == 404) {
                    i iVar = iVarArr[this.f5756j.a(fVar.m)];
                    long jD = iVar.d();
                    if (jD != -1 && jD != 0) {
                        h hVar = iVar.f5744d;
                        p044r.k.h(hVar);
                        if (((n) fVar).a() > ((hVar.u() + iVar.f5746f) + jD) - 1) {
                            this.f5759n = true;
                            return true;
                        }
                    }
                }
            }
            i iVar2 = iVarArr[this.f5756j.a(fVar.m)];
            m mVar2 = iVar2.f5742b;
            b bVar = iVar2.f5743c;
            I i2 = mVar2.f5892k;
            T t2 = this.f5748b;
            b bVarI = t2.i(i2);
            if (bVarI == null || bVar.equals(bVarI)) {
                t tVar = this.f5756j;
                I i3 = iVar2.f5742b.f5892k;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                int length = tVar.length();
                int i4 = 0;
                for (int i5 = 0; i5 < length; i5++) {
                    if (tVar.s(jElapsedRealtime, i5)) {
                        i4++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i6 = 0; i6 < i3.size(); i6++) {
                    hashSet.add(Integer.valueOf(((b) i3.get(i6)).f5844c));
                }
                int size = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList arrayListA = t2.a(i3);
                for (int i7 = 0; i7 < arrayListA.size(); i7++) {
                    hashSet2.add(Integer.valueOf(((b) arrayListA.get(i7)).f5844c));
                }
                i iVar3 = new i(size, size - hashSet2.size(), length, i4);
                if (iVar3.a(2) || iVar3.a(1)) {
                    kVar.getClass();
                    A0.g gVarF = B.k.F(iVar3, b2);
                    if (gVarF != null) {
                        long j3 = gVarF.f45b;
                        int i8 = gVarF.f44a;
                        if (iVar3.a(i8)) {
                            if (i8 == 2) {
                                t tVar2 = this.f5756j;
                                return tVar2.i(j3, tVar2.a(fVar.m));
                            }
                            if (i8 == 1) {
                                long jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                String str = bVar.f5843b;
                                HashMap map = (HashMap) t2.f1237j;
                                if (map.containsKey(str)) {
                                    Long l2 = (Long) map.get(str);
                                    int i9 = w.f4543a;
                                    jMax = Math.max(jElapsedRealtime2, l2.longValue());
                                } else {
                                    jMax = jElapsedRealtime2;
                                }
                                map.put(str, Long.valueOf(jMax));
                                int i10 = bVar.f5844c;
                                if (i10 != Integer.MIN_VALUE) {
                                    Integer numValueOf = Integer.valueOf(i10);
                                    HashMap map2 = (HashMap) t2.f1238k;
                                    if (map2.containsKey(numValueOf)) {
                                        Long l3 = (Long) map2.get(numValueOf);
                                        int i11 = w.f4543a;
                                        jElapsedRealtime2 = Math.max(jElapsedRealtime2, l3.longValue());
                                    }
                                    map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Failed to calculate best type for var: r15v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v17 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v4 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v4 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v5 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v6 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r22v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v4 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    @Override // M.k
    public final void g(p052v.M r59, long r60, java.util.List r62, M.d r63) {
        /*
            Method dump skipped, instruction units count: 934
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p057y.j.g(v.M, long, java.util.List, M.d):void");
    }

    public final ArrayList h() {
        List list = this.f5757k.b(this.f5758l).f5877c;
        ArrayList arrayList = new ArrayList();
        for (int i2 : this.f5749c) {
            arrayList.addAll(((p059z.a) list.get(i2)).f5838c);
        }
        return arrayList;
    }

    public final i i(int i2) {
        i[] iVarArr = this.f5755i;
        i iVar = iVarArr[i2];
        b bVarI = this.f5748b.i(iVar.f5742b.f5892k);
        if (bVarI == null || bVarI.equals(iVar.f5743c)) {
            return iVar;
        }
        i iVar2 = new i(iVar.f5745e, iVar.f5742b, bVarI, iVar.f5741a, iVar.f5746f, iVar.f5744d);
        iVarArr[i2] = iVar2;
        return iVar2;
    }

    @Override // M.k
    public final void release() {
        for (i iVar : this.f5755i) {
            g gVar = iVar.f5741a;
            if (gVar != null) {
                ((e) gVar).f1475j.release();
            }
        }
    }
}
