package p060z0;

import T.C0109l;
import T.K;
import T.o;
import T.p;
import T.q;
import T.s;
import Y.b;
import android.util.SparseArray;
import java.io.EOFException;
import java.io.InterruptedIOException;
import p031l1.n;
import p044r.k;
import p044r.t;

/* JADX INFO: loaded from: classes.dex */
public final class z implements o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6226h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f6227i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public q f6228j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6229k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f6219a = new t(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p044r.o f6221c = new p044r.o(4096);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray f6220b = new SparseArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f6222d = new x(0);

    @Override // T.o
    public final void a(long j2, long j3) {
        long j4;
        SparseArray sparseArray = this.f6220b;
        t tVar = this.f6219a;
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
        b bVar = this.f6227i;
        if (bVar != null) {
            bVar.d(j3);
        }
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            y yVar = (y) sparseArray.valueAt(i2);
            yVar.f6217f = false;
            yVar.f6212a.a();
        }
    }

    @Override // T.o
    public final void c(q qVar) {
        this.f6228j = qVar;
    }

    @Override // T.o
    public final boolean g(p pVar) throws EOFException, InterruptedIOException {
        byte[] bArr = new byte[14];
        C0109l c0109l = (C0109l) pVar;
        c0109l.x(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            c0109l.a(bArr[13] & 7, false);
            c0109l.x(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Failed to calculate best type for var: r1v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v2 ??, new type: z0.h
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v2 ??, new type: z0.h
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
    /* JADX WARN: Failed to calculate best type for var: r27v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v0 ??, new type: T.p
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
    /* JADX WARN: Failed to calculate best type for var: r4v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v8 ??, new type: T.K
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v8 ??, new type: T.K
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
    /* JADX WARN: Failed to set immutable type for var: r27v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v0 ??, new type: T.p
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v0 T.p, new type: T.p
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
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
    @Override // T.o
    public final int i(p pVar, s sVar) {
        t tVar;
        h jVar;
        long j2;
        k.h(this.f6228j);
        long length = pVar.getLength();
        long j3 = -9223372036854775807L;
        x xVar = this.f6222d;
        if (length != -1 && !xVar.f6206d) {
            t tVar2 = xVar.f6204b;
            p044r.o oVar = xVar.f6205c;
            if (!xVar.f6208f) {
                long length2 = pVar.getLength();
                int iMin = (int) Math.min(20000L, length2);
                long j4 = length2 - ((long) iMin);
                if (pVar.getPosition() != j4) {
                    sVar.f2383a = j4;
                    return 1;
                }
                oVar.D(iMin);
                pVar.o();
                pVar.B(oVar.f4528a, 0, iMin);
                int i2 = oVar.f4529b;
                for (int i3 = oVar.f4530c - 4; i3 >= i2; i3--) {
                    if (x.b(oVar.f4528a, i3) == 442) {
                        oVar.G(i3 + 4);
                        long jC = x.c(oVar);
                        if (jC != -9223372036854775807L) {
                            j3 = jC;
                            break;
                        }
                    }
                }
                xVar.f6210h = j3;
                xVar.f6208f = true;
                return 0;
            }
            if (xVar.f6210h == -9223372036854775807L) {
                xVar.a(pVar);
                return 0;
            }
            if (xVar.f6207e) {
                long j5 = xVar.f6209g;
                if (j5 == -9223372036854775807L) {
                    xVar.a(pVar);
                    return 0;
                }
                xVar.f6211i = tVar2.c(xVar.f6210h) - tVar2.b(j5);
                xVar.a(pVar);
                return 0;
            }
            int iMin2 = (int) Math.min(20000L, pVar.getLength());
            long j6 = 0;
            if (pVar.getPosition() != j6) {
                sVar.f2383a = j6;
                return 1;
            }
            oVar.D(iMin2);
            pVar.o();
            pVar.B(oVar.f4528a, 0, iMin2);
            int i4 = oVar.f4530c;
            for (int i5 = oVar.f4529b; i5 < i4 - 3; i5++) {
                if (x.b(oVar.f4528a, i5) == 442) {
                    oVar.G(i5 + 4);
                    long jC2 = x.c(oVar);
                    if (jC2 != -9223372036854775807L) {
                        j2 = jC2;
                        xVar.f6209g = j2;
                        xVar.f6207e = true;
                        return 0;
                    }
                }
            }
            j2 = -9223372036854775807L;
            xVar.f6209g = j2;
            xVar.f6207e = true;
            return 0;
        }
        if (!this.f6229k) {
            this.f6229k = true;
            long j7 = xVar.f6211i;
            if (j7 != -9223372036854775807L) {
                t tVar3 = xVar.f6204b;
                B.k kVar = new B.k(19);
                n nVar = new n();
                nVar.f3665j = tVar3;
                nVar.f3666k = new p044r.o();
                b bVar = new b(kVar, nVar, j7, j7 + 1, 0L, length, 188L, 1000);
                this.f6227i = bVar;
                this.f6228j.s(bVar.f2498a);
            } else {
                this.f6228j.s(new T.t(j7));
            }
        }
        b bVar2 = this.f6227i;
        if (bVar2 != null && bVar2.f2500c != null) {
            return bVar2.b(pVar, sVar);
        }
        pVar.o();
        long jZ = length != -1 ? length - pVar.z() : -1L;
        if (jZ != -1 && jZ < 4) {
            return -1;
        }
        p044r.o oVar2 = this.f6221c;
        if (!pVar.x(oVar2.f4528a, 0, r9, true)) {
            return -1;
        }
        oVar2.G(0);
        int iH = oVar2.h();
        if (iH == 441) {
            return -1;
        }
        if (iH == 442) {
            pVar.B(oVar2.f4528a, 0, 10);
            oVar2.G(9);
            pVar.q((oVar2.u() & 7) + 14);
            return 0;
        }
        if (iH == 443) {
            pVar.B(oVar2.f4528a, 0, 2);
            oVar2.G(0);
            pVar.q(oVar2.A() + 6);
            return 0;
        }
        if (((iH & (-256)) >> 8) != 1) {
            pVar.q(1);
            return 0;
        }
        int i6 = iH & 255;
        SparseArray sparseArray = this.f6220b;
        y yVar = (y) sparseArray.get(i6);
        if (!this.f6223e) {
            if (yVar == null) {
                if (i6 == 189) {
                    jVar = new C0178b();
                    this.f6224f = true;
                    this.f6226h = pVar.getPosition();
                } else if ((iH & 224) == 192) {
                    jVar = new t(null, 0);
                    this.f6224f = true;
                    this.f6226h = pVar.getPosition();
                } else if ((iH & 240) == 224) {
                    jVar = new j(null);
                    this.f6225g = true;
                    this.f6226h = pVar.getPosition();
                } else {
                    jVar = null;
                }
                if (jVar != null) {
                    jVar.f(this.f6228j, new E(i6, 256));
                    yVar = new y(jVar, this.f6219a);
                    sparseArray.put(i6, yVar);
                }
            }
            if (pVar.getPosition() > ((this.f6224f && this.f6225g) ? this.f6226h + 8192 : 1048576L)) {
                this.f6223e = true;
                this.f6228j.k();
            }
        }
        pVar.B(oVar2.f4528a, 0, 2);
        oVar2.G(0);
        int iA = oVar2.A() + 6;
        if (yVar == null) {
            pVar.q(iA);
            return 0;
        }
        oVar2.D(iA);
        pVar.readFully(oVar2.f4528a, 0, iA);
        oVar2.G(6);
        h hVar = yVar.f6212a;
        K k2 = yVar.f6214c;
        oVar2.f(k2.f2289b, 0, 3);
        k2.q(0);
        k2.t(8);
        yVar.f6215d = k2.h();
        yVar.f6216e = k2.h();
        k2.t(6);
        oVar2.f(k2.f2289b, 0, k2.i(8));
        k2.q(0);
        t tVar4 = yVar.f6213b;
        yVar.f6218g = 0L;
        if (yVar.f6215d) {
            k2.t(r9);
            long jI = ((long) k2.i(3)) << 30;
            k2.t(1);
            long jI2 = jI | ((long) (k2.i(15) << 15));
            k2.t(1);
            long jI3 = jI2 | ((long) k2.i(15));
            k2.t(1);
            if (yVar.f6217f || !yVar.f6216e) {
                tVar = tVar4;
            } else {
                k2.t(4);
                long jI4 = ((long) k2.i(3)) << 30;
                k2.t(1);
                tVar = tVar4;
                long jI5 = ((long) (k2.i(15) << 15)) | jI4;
                k2.t(1);
                long jI6 = jI5 | ((long) k2.i(15));
                k2.t(1);
                tVar.b(jI6);
                yVar.f6217f = true;
            }
            yVar.f6218g = tVar.b(jI3);
        }
        hVar.e(yVar.f6218g, r9);
        hVar.c(oVar2);
        hVar.d(false);
        oVar2.F(oVar2.f4528a.length);
        return 0;
    }

    @Override // T.o
    public final void release() {
    }
}
