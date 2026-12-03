package J;

import E.B;
import L.C0046b;
import M.e;
import M.f;
import M.g;
import M.k;
import M.l;
import M.n;
import M.o;
import O.t;
import P.i;
import P.q;
import S0.Z;
import android.net.Uri;
import android.os.SystemClock;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p035n0.r;
import p035n0.s;
import p037o.C0136n;
import p044r.w;
import p048t.h;
import p052v.M;
import p052v.h0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g[] f983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t f985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public K.c f986f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f987g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0046b f988h;

    public b(q qVar, K.c cVar, int i2, t tVar, h hVar, p028k1.c cVar2, boolean z2) {
        s[] sVarArr;
        this.f981a = qVar;
        this.f986f = cVar;
        this.f982b = i2;
        this.f985e = tVar;
        this.f984d = hVar;
        K.b bVar = cVar.f1044f[i2];
        this.f983c = new g[tVar.length()];
        for (int i3 = 0; i3 < this.f983c.length; i3++) {
            int iE = tVar.e(i3);
            C0136n c0136n = bVar.f1033j[iE];
            if (c0136n.f4143r != null) {
                K.a aVar = cVar.f1043e;
                aVar.getClass();
                sVarArr = aVar.f1023c;
            } else {
                sVarArr = null;
            }
            s[] sVarArr2 = sVarArr;
            int i4 = bVar.f1024a;
            int i5 = i4 == 2 ? 4 : 0;
            long j2 = bVar.f1026c;
            long j3 = cVar.f1045g;
            this.f983c[i3] = new e(new p035n0.k(cVar2, !z2 ? 35 : 3, null, new r(iE, i4, j2, -9223372036854775807L, j3, j3, c0136n, 0, sVarArr2, i5, null, null), Z.f2178n, null), bVar.f1024a, c0136n);
        }
    }

    @Override // M.k
    public final void a() throws C0046b {
        C0046b c0046b = this.f988h;
        if (c0046b != null) {
            throw c0046b;
        }
        this.f981a.a();
    }

    @Override // M.k
    public final long b(long j2, h0 h0Var) {
        K.b bVar = this.f986f.f1044f[this.f982b];
        int iE = w.e(bVar.f1037o, j2, true);
        long[] jArr = bVar.f1037o;
        long j3 = jArr[iE];
        return h0Var.a(j2, j3, (j3 >= j2 || iE >= bVar.f1034k - 1) ? j3 : jArr[iE + 1]);
    }

    @Override // M.k
    public final boolean d(long j2, f fVar, List list) {
        if (this.f988h != null) {
            return false;
        }
        return this.f985e.g(j2, fVar, list);
    }

    @Override // M.k
    public final int e(long j2, List list) {
        return (this.f988h != null || this.f985e.length() < 2) ? list.size() : this.f985e.f(j2, list);
    }

    @Override // M.k
    public final boolean f(f fVar, boolean z2, B b2, B.k kVar) {
        i iVarM = p000a.a.m(this.f985e);
        kVar.getClass();
        A0.g gVarF = B.k.F(iVarM, b2);
        if (!z2 || gVarF == null || gVarF.f44a != 2) {
            return false;
        }
        t tVar = this.f985e;
        return tVar.i(gVarF.f45b, tVar.a(fVar.m));
    }

    @Override // M.k
    public final void g(M m, long j2, List list, M.d dVar) {
        List list2;
        int iA;
        long jB;
        if (this.f988h != null) {
            return;
        }
        K.c cVar = this.f986f;
        K.b[] bVarArr = cVar.f1044f;
        int i2 = this.f982b;
        K.b bVar = bVarArr[i2];
        int i3 = bVar.f1034k;
        long[] jArr = bVar.f1037o;
        if (i3 == 0) {
            dVar.f1471a = !cVar.f1042d;
            return;
        }
        if (list.isEmpty()) {
            iA = w.e(jArr, j2, true);
            list2 = list;
        } else {
            list2 = list;
            iA = (int) (((n) list2.get(list.size() - 1)).a() - ((long) this.f987g));
            if (iA < 0) {
                this.f988h = new C0046b();
                return;
            }
        }
        if (iA >= bVar.f1034k) {
            dVar.f1471a = !this.f986f.f1042d;
            return;
        }
        long j3 = m.f5053a;
        long j4 = j2 - j3;
        K.c cVar2 = this.f986f;
        if (cVar2.f1042d) {
            K.b bVar2 = cVar2.f1044f[i2];
            int i4 = bVar2.f1034k - 1;
            jB = (bVar2.b(i4) + bVar2.f1037o[i4]) - j3;
        } else {
            jB = -9223372036854775807L;
        }
        int length = this.f985e.length();
        o[] oVarArr = new o[length];
        for (int i5 = 0; i5 < length; i5++) {
            this.f985e.e(i5);
            oVarArr[i5] = new a(bVar, iA);
        }
        this.f985e.h(j3, j4, jB, list2, oVarArr);
        long j5 = jArr[iA];
        long jB2 = bVar.b(iA) + j5;
        long j6 = list.isEmpty() ? j2 : -9223372036854775807L;
        int i6 = this.f987g + iA;
        int iO = this.f985e.o();
        g gVar = this.f983c[iO];
        int iE = this.f985e.e(iO);
        List list3 = bVar.f1036n;
        C0136n[] c0136nArr = bVar.f1033j;
        p044r.k.g(c0136nArr != null);
        p044r.k.g(list3 != null);
        p044r.k.g(iA < list3.size());
        String string = Integer.toString(c0136nArr[iE].f4136j);
        String string2 = ((Long) list3.get(iA)).toString();
        Uri uriU = p044r.k.u(bVar.f1035l, bVar.m.replace("{bitrate}", string).replace("{Bitrate}", string).replace("{start time}", string2).replace("{start_time}", string2));
        SystemClock.elapsedRealtime();
        C0136n c0136nM = this.f985e.m();
        int iN = this.f985e.n();
        Object objQ = this.f985e.q();
        Map map = Collections.EMPTY_MAP;
        p044r.k.i(uriU, "The uri must be set.");
        dVar.f1472b = new l(this.f984d, new p048t.k(uriU, 1, null, map, 0L, -1L, null, 0), c0136nM, iN, objQ, j5, jB2, j6, -9223372036854775807L, i6, 1, j5, gVar);
    }

    @Override // M.k
    public final void release() {
        for (g gVar : this.f983c) {
            ((e) gVar).f1475j.release();
        }
    }

    @Override // M.k
    public final void c(f fVar) {
    }
}
