package L;

import android.net.Uri;
import android.os.Handler;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p037o.C0135m;
import p037o.C0136n;

/* JADX INFO: loaded from: classes.dex */
public final class U implements A, T.q, P.j, P.m, a0 {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final Map f1240Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final C0136n f1241Z;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public InterfaceC0069z f1242A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public p017g0.b f1243B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public b0[] f1244C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public S[] f1245D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f1246E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f1247F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f1248G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f1249H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public T f1250I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public T.C f1251J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public long f1252K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f1253L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f1254M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f1255N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f1256O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f1257P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f1258Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f1259R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public long f1260S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public long f1261T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f1262U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f1263V;
    public boolean W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f1264X;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Uri f1265j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p048t.h f1266k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final A.j f1267l;
    public final B.k m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final A.f f1268n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final A.f f1269o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final W f1270p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final P.e f1271q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f1272r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f1273s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f1274t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final P.p f1275u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C.p f1276v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final T.L f1277w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final N f1278x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final N f1279y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Handler f1280z;

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        f1240Y = Collections.unmodifiableMap(map);
        C0135m c0135m = new C0135m();
        c0135m.f4089a = "icy";
        c0135m.m = p037o.C.m("application/x-icy");
        f1241Z = new C0136n(c0135m);
    }

    public U(Uri uri, p048t.h hVar, C.p pVar, A.j jVar, A.f fVar, B.k kVar, A.f fVar2, W w2, P.e eVar, int i2, boolean z2, long j2, Q.a aVar) {
        this.f1265j = uri;
        this.f1266k = hVar;
        this.f1267l = jVar;
        this.f1269o = fVar;
        this.m = kVar;
        this.f1268n = fVar2;
        this.f1270p = w2;
        this.f1271q = eVar;
        this.f1272r = i2;
        this.f1273s = z2;
        this.f1275u = aVar != null ? new P.p(aVar) : new P.p("ProgressiveMediaPeriod");
        this.f1276v = pVar;
        this.f1274t = j2;
        this.f1277w = new T.L();
        this.f1278x = new N(this, 1);
        this.f1279y = new N(this, 2);
        this.f1280z = p044r.w.m(null);
        this.f1245D = new S[0];
        this.f1244C = new b0[0];
        this.f1261T = -9223372036854775807L;
        this.f1254M = 1;
    }

    public final void A(int i2) {
        a();
        boolean[] zArr = (boolean[]) this.f1250I.f1238k;
        if (this.f1262U && zArr[i2] && !this.f1244C[i2].r(false)) {
            this.f1261T = 0L;
            this.f1262U = false;
            this.f1256O = true;
            this.f1260S = 0L;
            this.f1263V = 0;
            for (b0 b0Var : this.f1244C) {
                b0Var.y(false);
            }
            InterfaceC0069z interfaceC0069z = this.f1242A;
            interfaceC0069z.getClass();
            interfaceC0069z.s(this);
        }
    }

    public final T.I B(S s2) {
        int length = this.f1244C.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (s2.equals(this.f1245D[i2])) {
                return this.f1244C[i2];
            }
        }
        if (this.f1246E) {
            p044r.k.w("ProgressiveMediaPeriod", "Extractor added new track (id=" + s2.f1235a + ") after finishing tracks.");
            return new T.n();
        }
        A.j jVar = this.f1267l;
        jVar.getClass();
        b0 b0Var = new b0(this.f1271q, jVar, this.f1269o);
        b0Var.f1328f = this;
        int i3 = length + 1;
        S[] sArr = (S[]) Arrays.copyOf(this.f1245D, i3);
        sArr[length] = s2;
        int i4 = p044r.w.f4543a;
        this.f1245D = sArr;
        b0[] b0VarArr = (b0[]) Arrays.copyOf(this.f1244C, i3);
        b0VarArr[length] = b0Var;
        this.f1244C = b0VarArr;
        return b0Var;
    }

    public final void C(T.C c2) {
        this.f1251J = this.f1243B == null ? c2 : new T.t(-9223372036854775807L);
        this.f1252K = c2.k();
        boolean z2 = !this.f1259R && c2.k() == -9223372036854775807L;
        this.f1253L = z2;
        this.f1254M = z2 ? 7 : 1;
        if (this.f1247F) {
            this.f1270p.x(this.f1252K, c2.f(), this.f1253L);
        } else {
            y();
        }
    }

    public final void D() {
        P p2 = new P(this, this.f1265j, this.f1266k, this.f1276v, this, this.f1277w);
        if (this.f1247F) {
            p044r.k.g(x());
            long j2 = this.f1252K;
            if (j2 != -9223372036854775807L && this.f1261T > j2) {
                this.W = true;
                this.f1261T = -9223372036854775807L;
                return;
            }
            T.C c2 = this.f1251J;
            c2.getClass();
            long j3 = c2.h(this.f1261T).f2265a.f2269b;
            long j4 = this.f1261T;
            p2.f1225o.f2383a = j3;
            p2.f1228r = j4;
            p2.f1227q = true;
            p2.f1231u = false;
            for (b0 b0Var : this.f1244C) {
                b0Var.f1341t = this.f1261T;
            }
            this.f1261T = -9223372036854775807L;
        }
        this.f1263V = j();
        this.f1275u.f(p2, this, this.m.H(this.f1254M));
        this.f1268n.h(new C0064u(p2.f1229s), 1, -1, null, 0, null, p2.f1228r, this.f1252K);
    }

    @Override // T.q
    public final T.I E(int i2, int i3) {
        return B(new S(i2, false));
    }

    public final boolean F() {
        return this.f1256O || x();
    }

    public final void a() {
        p044r.k.g(this.f1247F);
        this.f1250I.getClass();
        this.f1251J.getClass();
    }

    @Override // L.A
    public final long b(long j2, p052v.h0 h0Var) {
        a();
        if (!this.f1251J.f()) {
            return 0L;
        }
        T.B bH = this.f1251J.h(j2);
        return h0Var.a(j2, bH.f2265a.f2268a, bH.f2266b.f2268a);
    }

    @Override // P.j
    public final A0.g c(P.l lVar, long j2, long j3, IOException iOException, int i2) {
        long jMin;
        A0.g gVar;
        T.C c2;
        P p2 = (P) lVar;
        Uri uri = p2.f1222k.f4853l;
        C0064u c0064u = new C0064u(j3);
        int i3 = p044r.w.f4543a;
        this.m.getClass();
        if ((iOException instanceof p037o.D) || (iOException instanceof FileNotFoundException) || (iOException instanceof p048t.r) || (iOException instanceof P.o)) {
            jMin = -9223372036854775807L;
            break;
        }
        int i4 = p048t.i.f4798k;
        Throwable cause = iOException;
        while (true) {
            if (cause == null) {
                jMin = Math.min((i2 - 1) * 1000, 5000);
                break;
            }
            if ((cause instanceof p048t.i) && ((p048t.i) cause).f4799j == 2008) {
                jMin = -9223372036854775807L;
                break;
            }
            cause = cause.getCause();
        }
        if (jMin == -9223372036854775807L) {
            gVar = P.p.f1848o;
        } else {
            int iJ = j();
            int i5 = iJ > this.f1263V ? 1 : 0;
            if (this.f1259R || !((c2 = this.f1251J) == null || c2.k() == -9223372036854775807L)) {
                this.f1263V = iJ;
            } else if (!this.f1247F || F()) {
                this.f1256O = this.f1247F;
                this.f1260S = 0L;
                this.f1263V = 0;
                for (b0 b0Var : this.f1244C) {
                    b0Var.y(false);
                }
                p2.f1225o.f2383a = 0L;
                p2.f1228r = 0L;
                p2.f1227q = true;
                p2.f1231u = false;
            } else {
                this.f1262U = true;
                gVar = P.p.f1847n;
            }
            gVar = new A0.g(i5, jMin, false);
        }
        A0.g gVar2 = gVar;
        this.f1268n.f(c0064u, 1, -1, null, 0, null, p2.f1228r, this.f1252K, iOException, !gVar2.a());
        return gVar2;
    }

    @Override // L.e0
    public final boolean d() {
        boolean z2;
        if (!this.f1275u.d()) {
            return false;
        }
        T.L l2 = this.f1277w;
        synchronized (l2) {
            z2 = l2.f2293a;
        }
        return z2;
    }

    @Override // P.m
    public final void e() {
        for (b0 b0Var : this.f1244C) {
            b0Var.x();
        }
        C.p pVar = this.f1276v;
        T.o oVar = (T.o) pVar.f339k;
        if (oVar != null) {
            oVar.release();
            pVar.f339k = null;
        }
        pVar.f340l = null;
    }

    @Override // L.A
    public final void f(InterfaceC0069z interfaceC0069z, long j2) {
        this.f1242A = interfaceC0069z;
        this.f1277w.a();
        D();
    }

    @Override // L.e0
    public final long g() {
        return p();
    }

    @Override // L.A
    public final long h() {
        if (this.f1257P) {
            this.f1257P = false;
            return this.f1260S;
        }
        if (!this.f1256O) {
            return -9223372036854775807L;
        }
        if (!this.W && j() <= this.f1263V) {
            return -9223372036854775807L;
        }
        this.f1256O = false;
        return this.f1260S;
    }

    @Override // L.A
    public final long i(O.t[] tVarArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j2) {
        O.t tVar;
        a();
        T t2 = this.f1250I;
        k0 k0Var = (k0) t2.f1237j;
        boolean[] zArr3 = (boolean[]) t2.f1239l;
        int i2 = this.f1258Q;
        int i3 = 0;
        for (int i4 = 0; i4 < tVarArr.length; i4++) {
            c0 c0Var = c0VarArr[i4];
            if (c0Var != null && (tVarArr[i4] == null || !zArr[i4])) {
                int i5 = ((Q) c0Var).f1233j;
                p044r.k.g(zArr3[i5]);
                this.f1258Q--;
                zArr3[i5] = false;
                c0VarArr[i4] = null;
            }
        }
        boolean z2 = !this.f1255N ? j2 == 0 || this.f1249H : i2 != 0;
        for (int i6 = 0; i6 < tVarArr.length; i6++) {
            if (c0VarArr[i6] == null && (tVar = tVarArr[i6]) != null) {
                p044r.k.g(tVar.length() == 1);
                p044r.k.g(tVar.e(0) == 0);
                int iB = k0Var.b(tVar.l());
                p044r.k.g(!zArr3[iB]);
                this.f1258Q++;
                zArr3[iB] = true;
                this.f1257P = tVar.m().f4145t | this.f1257P;
                c0VarArr[i6] = new Q(this, iB);
                zArr2[i6] = true;
                if (!z2) {
                    b0 b0Var = this.f1244C[iB];
                    z2 = (b0Var.n() == 0 || b0Var.A(j2, true)) ? false : true;
                }
            }
        }
        if (this.f1258Q == 0) {
            this.f1262U = false;
            this.f1256O = false;
            this.f1257P = false;
            P.p pVar = this.f1275u;
            if (pVar.d()) {
                b0[] b0VarArr = this.f1244C;
                int length = b0VarArr.length;
                while (i3 < length) {
                    b0VarArr[i3].g();
                    i3++;
                }
                pVar.b();
            } else {
                this.W = false;
                for (b0 b0Var2 : this.f1244C) {
                    b0Var2.y(false);
                }
            }
        } else if (z2) {
            j2 = t(j2);
            while (i3 < c0VarArr.length) {
                if (c0VarArr[i3] != null) {
                    zArr2[i3] = true;
                }
                i3++;
            }
        }
        this.f1255N = true;
        return j2;
    }

    public final int j() {
        int i2 = 0;
        for (b0 b0Var : this.f1244C) {
            i2 += b0Var.f1338q + b0Var.f1337p;
        }
        return i2;
    }

    @Override // T.q
    public final void k() {
        this.f1246E = true;
        this.f1280z.post(this.f1278x);
    }

    @Override // P.j
    public final void l(P.l lVar, long j2, long j3) {
        T.C c2;
        P p2 = (P) lVar;
        if (this.f1252K == -9223372036854775807L && (c2 = this.f1251J) != null) {
            boolean zF = c2.f();
            long jW = w(true);
            long j4 = jW == Long.MIN_VALUE ? 0L : jW + 10000;
            this.f1252K = j4;
            this.f1270p.x(j4, zF, this.f1253L);
        }
        Uri uri = p2.f1222k.f4853l;
        C0064u c0064u = new C0064u(j3);
        this.m.getClass();
        this.f1268n.e(c0064u, 1, -1, null, 0, null, p2.f1228r, this.f1252K);
        this.W = true;
        InterfaceC0069z interfaceC0069z = this.f1242A;
        interfaceC0069z.getClass();
        interfaceC0069z.s(this);
    }

    @Override // P.j
    public final void m(P.l lVar, long j2, long j3, boolean z2) {
        P p2 = (P) lVar;
        Uri uri = p2.f1222k.f4853l;
        C0064u c0064u = new C0064u(j3);
        this.m.getClass();
        this.f1268n.c(c0064u, 1, -1, null, 0, null, p2.f1228r, this.f1252K);
        if (z2) {
            return;
        }
        for (b0 b0Var : this.f1244C) {
            b0Var.y(false);
        }
        if (this.f1258Q > 0) {
            InterfaceC0069z interfaceC0069z = this.f1242A;
            interfaceC0069z.getClass();
            interfaceC0069z.s(this);
        }
    }

    @Override // L.A
    public final k0 n() {
        a();
        return (k0) this.f1250I.f1237j;
    }

    @Override // L.e0
    public final boolean o(p052v.M m) {
        if (this.W) {
            return false;
        }
        P.p pVar = this.f1275u;
        if (pVar.c() || this.f1262U) {
            return false;
        }
        if (this.f1247F && this.f1258Q == 0) {
            return false;
        }
        boolean zA = this.f1277w.a();
        if (pVar.d()) {
            return zA;
        }
        D();
        return true;
    }

    @Override // L.e0
    public final long p() {
        long jW;
        boolean z2;
        a();
        if (this.W || this.f1258Q == 0) {
            return Long.MIN_VALUE;
        }
        if (x()) {
            return this.f1261T;
        }
        if (this.f1248G) {
            int length = this.f1244C.length;
            jW = Long.MAX_VALUE;
            for (int i2 = 0; i2 < length; i2++) {
                T t2 = this.f1250I;
                if (((boolean[]) t2.f1238k)[i2] && ((boolean[]) t2.f1239l)[i2]) {
                    b0 b0Var = this.f1244C[i2];
                    synchronized (b0Var) {
                        z2 = b0Var.f1344w;
                    }
                    if (!z2) {
                        jW = Math.min(jW, this.f1244C[i2].l());
                    }
                }
            }
        } else {
            jW = Long.MAX_VALUE;
        }
        if (jW == Long.MAX_VALUE) {
            jW = w(false);
        }
        return jW == Long.MIN_VALUE ? this.f1260S : jW;
    }

    @Override // L.A
    public final void q() throws IOException {
        try {
            P.p pVar = this.f1275u;
            int iH = this.m.H(this.f1254M);
            IOException iOException = pVar.f1851l;
            if (iOException != null) {
                throw iOException;
            }
            P.k kVar = pVar.f1850k;
            if (kVar != null) {
                if (iH == Integer.MIN_VALUE) {
                    iH = kVar.f1837j;
                }
                IOException iOException2 = kVar.f1840n;
                if (iOException2 != null && kVar.f1841o > iH) {
                    throw iOException2;
                }
            }
            if (this.W && !this.f1247F) {
                throw p037o.D.a(null, "Loading finished before preparation is complete.");
            }
        } catch (IOException e2) {
            if (!this.f1273s) {
                throw e2;
            }
            p044r.k.l("ProgressiveMediaPeriod", "Suppressing preparation error because suppressPrepareError=true", e2);
            this.f1246E = true;
            C(new T.t(-9223372036854775807L));
        }
    }

    @Override // L.a0
    public final void r() {
        this.f1280z.post(this.f1278x);
    }

    @Override // T.q
    public final void s(T.C c2) {
        this.f1280z.post(new B.p(5, this, c2));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084 A[LOOP:1: B:42:0x0082->B:43:0x0084, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x0090  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099 A[LOOP:2: B:47:0x0097->B:48:0x0099, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x007f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x0090, please report this as an issue */
    @Override // L.A
    public final long t(long j2) {
        int i2;
        a();
        boolean[] zArr = (boolean[]) this.f1250I.f1238k;
        if (!this.f1251J.f()) {
            j2 = 0;
        }
        this.f1256O = false;
        boolean z2 = true;
        boolean z3 = this.f1260S == j2;
        this.f1260S = j2;
        if (x()) {
            this.f1261T = j2;
            return j2;
        }
        int i3 = this.f1254M;
        P.p pVar = this.f1275u;
        if (i3 == 7 || !(this.W || pVar.d())) {
            this.f1262U = false;
            this.f1261T = j2;
            this.W = false;
            this.f1257P = false;
            if (pVar.d()) {
                for (b0 b0Var : this.f1244C) {
                    b0Var.g();
                }
                pVar.b();
                return j2;
            }
            pVar.f1851l = null;
            for (b0 b0Var2 : this.f1244C) {
                b0Var2.y(false);
            }
        } else {
            int length = this.f1244C.length;
            for (int i4 = 0; i4 < length; i4++) {
                b0 b0Var3 = this.f1244C[i4];
                if (b0Var3.n() != 0 || !z3) {
                    if (!(this.f1249H ? b0Var3.z(b0Var3.f1338q) : b0Var3.A(j2, false)) && (zArr[i4] || !this.f1248G)) {
                        z2 = false;
                        break;
                    }
                }
            }
            if (!z2) {
                this.f1262U = false;
                this.f1261T = j2;
                this.W = false;
                this.f1257P = false;
                if (pVar.d()) {
                    while (i < r2) {
                        b0Var.g();
                    }
                    pVar.b();
                    return j2;
                }
                pVar.f1851l = null;
                while (i2 < r2) {
                    b0Var2.y(false);
                }
            }
        }
        return j2;
    }

    @Override // L.A
    public final void u(long j2) throws Throwable {
        if (this.f1249H) {
            return;
        }
        a();
        if (x()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.f1250I.f1239l;
        int length = this.f1244C.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.f1244C[i2].f(j2, zArr[i2]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public final long w(boolean z2) {
        long jMax = Long.MIN_VALUE;
        for (int i2 = 0; i2 < this.f1244C.length; i2++) {
            if (z2) {
                jMax = Math.max(jMax, this.f1244C[i2].l());
            } else {
                T t2 = this.f1250I;
                t2.getClass();
                if (((boolean[]) t2.f1239l)[i2]) {
                    jMax = Math.max(jMax, this.f1244C[i2].l());
                }
            }
        }
        return jMax;
    }

    public final boolean x() {
        return this.f1261T != -9223372036854775807L;
    }

    public final void y() {
        long j2 = this.f1274t;
        if (this.f1264X || this.f1247F || !this.f1246E || this.f1251J == null) {
            return;
        }
        for (b0 b0Var : this.f1244C) {
            if (b0Var.q() == null) {
                return;
            }
        }
        T.L l2 = this.f1277w;
        synchronized (l2) {
            l2.f2293a = false;
        }
        int length = this.f1244C.length;
        p037o.P[] pArr = new p037o.P[length];
        boolean[] zArr = new boolean[length];
        for (int i2 = 0; i2 < length; i2++) {
            C0136n c0136nQ = this.f1244C[i2].q();
            c0136nQ.getClass();
            String str = c0136nQ.f4139n;
            boolean zI = p037o.C.i(str);
            boolean z2 = zI || p037o.C.l(str);
            zArr[i2] = z2;
            this.f1248G = z2 | this.f1248G;
            this.f1249H = j2 != -9223372036854775807L && length == 1 && p037o.C.j(str);
            p017g0.b bVar = this.f1243B;
            if (bVar != null) {
                int i3 = bVar.f2935j;
                if (zI || this.f1245D[i2].f1236b) {
                    p037o.B b2 = c0136nQ.f4138l;
                    p037o.B b3 = b2 == null ? new p037o.B(bVar) : b2.d(bVar);
                    C0135m c0135mA = c0136nQ.a();
                    c0135mA.f4099k = b3;
                    c0136nQ = new C0136n(c0135mA);
                }
                if (zI && c0136nQ.f4134h == -1 && c0136nQ.f4135i == -1 && i3 != -1) {
                    C0135m c0135mA2 = c0136nQ.a();
                    c0135mA2.f4096h = i3;
                    c0136nQ = new C0136n(c0135mA2);
                }
            }
            int iA = this.f1267l.a(c0136nQ);
            C0135m c0135mA3 = c0136nQ.a();
            c0135mA3.f4088K = iA;
            C0136n c0136n = new C0136n(c0135mA3);
            pArr[i2] = new p037o.P(Integer.toString(i2), c0136n);
            this.f1257P = c0136n.f4145t | this.f1257P;
        }
        k0 k0Var = new k0(pArr);
        T t2 = new T();
        t2.f1237j = k0Var;
        t2.f1238k = zArr;
        int i4 = k0Var.f1404a;
        t2.f1239l = new boolean[i4];
        t2.m = new boolean[i4];
        this.f1250I = t2;
        if (this.f1249H && this.f1252K == -9223372036854775807L) {
            this.f1252K = j2;
            this.f1251J = new O(this, this.f1251J);
        }
        this.f1270p.x(this.f1252K, this.f1251J.f(), this.f1253L);
        this.f1247F = true;
        InterfaceC0069z interfaceC0069z = this.f1242A;
        interfaceC0069z.getClass();
        interfaceC0069z.a(this);
    }

    public final void z(int i2) {
        a();
        T t2 = this.f1250I;
        boolean[] zArr = (boolean[]) t2.m;
        if (zArr[i2]) {
            return;
        }
        C0136n c0136n = ((k0) t2.f1237j).a(i2).f3996d[0];
        this.f1268n.b(p037o.C.h(c0136n.f4139n), c0136n, 0, null, this.f1260S);
        zArr[i2] = true;
    }

    @Override // L.e0
    public final void v(long j2) {
    }
}
