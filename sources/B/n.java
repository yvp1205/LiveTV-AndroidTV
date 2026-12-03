package B;

import L.AbstractC0045a;
import L.C;
import L.C0064u;
import L.g0;
import S0.I;
import android.net.Uri;
import android.os.Looper;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p037o.AbstractC0145x;
import p037o.C0140s;
import p037o.C0141t;
import p037o.C0144w;

/* JADX INFO: loaded from: classes.dex */
public final class n extends AbstractC0045a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public p048t.z f155A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public C0144w f156B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final c f157q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final A.c f158r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final k f159s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final A.j f160t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final k f161u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f162v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f163w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C.c f164x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final long f165y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public C0140s f166z;

    static {
        AbstractC0145x.a("media3.exoplayer.hls");
    }

    public n(C0144w c0144w, A.c cVar, c cVar2, k kVar, A.j jVar, k kVar2, C.c cVar3, long j2, boolean z2, int i2) {
        this.f156B = c0144w;
        this.f166z = c0144w.f4173c;
        this.f158r = cVar;
        this.f157q = cVar2;
        this.f159s = kVar;
        this.f160t = jVar;
        this.f161u = kVar2;
        this.f164x = cVar3;
        this.f165y = j2;
        this.f162v = z2;
        this.f163w = i2;
    }

    public static C.e w(long j2, List list) {
        C.e eVar = null;
        for (int i2 = 0; i2 < list.size(); i2++) {
            C.e eVar2 = (C.e) list.get(i2);
            long j3 = eVar2.f287n;
            if (j3 > j2 || !eVar2.f277u) {
                if (j3 > j2) {
                    break;
                }
            } else {
                eVar = eVar2;
            }
        }
        return eVar;
    }

    @Override // L.AbstractC0045a
    public final L.A b(C c2, P.e eVar, long j2) {
        A.f fVarA = a(c2);
        A.f fVar = new A.f(this.m.f6c, 0, c2);
        p048t.z zVar = this.f155A;
        w.j jVar = this.f1315p;
        p044r.k.h(jVar);
        return new m(this.f157q, this.f164x, this.f158r, zVar, this.f160t, fVar, this.f161u, fVarA, eVar, this.f159s, this.f162v, this.f163w, jVar);
    }

    @Override // L.AbstractC0045a
    public final synchronized C0144w i() {
        return this.f156B;
    }

    @Override // L.AbstractC0045a
    public final void k() throws IOException {
        C.c cVar = this.f164x;
        P.p pVar = cVar.f265p;
        if (pVar != null) {
            pVar.a();
        }
        Uri uri = cVar.f269t;
        if (uri != null) {
            C.b bVar = (C.b) cVar.m.get(uri);
            bVar.f249k.a();
            IOException iOException = bVar.f256s;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override // L.AbstractC0045a
    public final void o(p048t.z zVar) {
        this.f155A = zVar;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        w.j jVar = this.f1315p;
        p044r.k.h(jVar);
        A.j jVar2 = this.f160t;
        jVar2.c(looperMyLooper, jVar);
        jVar2.b();
        A.f fVarA = a(null);
        C0141t c0141t = i().f4172b;
        c0141t.getClass();
        Uri uri = c0141t.f4165a;
        C.c cVar = this.f164x;
        cVar.getClass();
        cVar.f266q = p044r.w.m(null);
        cVar.f264o = fVarA;
        cVar.f267r = this;
        P.s sVar = new P.s(((p048t.g) cVar.f260j.f1k).e(), uri, 4, cVar.f261k.G());
        p044r.k.g(cVar.f265p == null);
        P.p pVar = new P.p("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        cVar.f265p = pVar;
        k kVar = cVar.f262l;
        int i2 = sVar.f1854l;
        pVar.f(sVar, cVar, kVar.H(i2));
        fVarA.h(new C0064u(sVar.f1853k), i2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // L.AbstractC0045a
    public final void q(L.A a2) {
        m mVar = (m) a2;
        mVar.f140k.f263n.remove(mVar);
        for (u uVar : mVar.f135C) {
            if (uVar.f199M) {
                for (t tVar : uVar.f191E) {
                    tVar.g();
                    A.c cVar = tVar.f1330h;
                    if (cVar != null) {
                        cVar.J(tVar.f1327e);
                        tVar.f1330h = null;
                        tVar.f1329g = null;
                    }
                }
            }
            j jVar = uVar.m;
            C.b bVar = (C.b) jVar.f92g.m.get(jVar.f90e[jVar.f101q.k()]);
            if (bVar != null) {
                bVar.f257t = false;
            }
            jVar.f98n = null;
            uVar.f226s.e(uVar);
            uVar.f187A.removeCallbacksAndMessages(null);
            uVar.f203Q = true;
            uVar.f188B.clear();
        }
        mVar.f154z = null;
    }

    @Override // L.AbstractC0045a
    public final void s() {
        C.c cVar = this.f164x;
        cVar.f269t = null;
        cVar.f270u = null;
        cVar.f268s = null;
        cVar.f272w = -9223372036854775807L;
        cVar.f265p.e(null);
        cVar.f265p = null;
        HashMap map = cVar.m;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((C.b) it.next()).f249k.e(null);
        }
        cVar.f266q.removeCallbacksAndMessages(null);
        cVar.f266q = null;
        map.clear();
        this.f160t.release();
    }

    @Override // L.AbstractC0045a
    public final synchronized void v(C0144w c0144w) {
        this.f156B = c0144w;
    }

    public final void x(C.j jVar) {
        long j2;
        g0 g0Var;
        long j3;
        long J2;
        long j4;
        boolean z2 = jVar.f310p;
        boolean z3 = jVar.f302g;
        I i2 = jVar.f312r;
        long j5 = jVar.f315u;
        long J3 = jVar.f300e;
        int i3 = jVar.f299d;
        long j6 = jVar.f303h;
        long jV = z2 ? p044r.w.V(j6) : -9223372036854775807L;
        long j7 = (i3 == 2 || i3 == 1) ? jV : -9223372036854775807L;
        C.c cVar = this.f164x;
        cVar.f268s.getClass();
        k kVar = new k(0);
        long j8 = 0;
        if (cVar.f271v) {
            C.i iVar = jVar.f316v;
            long j9 = j6 - cVar.f272w;
            boolean z4 = jVar.f309o;
            long j10 = z4 ? j9 + j5 : -9223372036854775807L;
            long J4 = jVar.f310p ? p044r.w.J(p044r.w.x(this.f165y)) - (j6 + j5) : 0L;
            long j11 = this.f166z.f4160a;
            if (j11 != -9223372036854775807L) {
                J2 = p044r.w.J(j11);
            } else {
                if (J3 != -9223372036854775807L) {
                    j3 = j5 - J3;
                } else {
                    j3 = iVar.f297d;
                    if (j3 == -9223372036854775807L || jVar.f308n == -9223372036854775807L) {
                        j3 = iVar.f296c;
                        if (j3 == -9223372036854775807L) {
                            j3 = 3 * jVar.m;
                        }
                    }
                }
                J2 = j3 + J4;
            }
            long j12 = j5 + J4;
            long j13 = p044r.w.j(J2, J4, j12);
            C0140s c0140s = i().f4173c;
            boolean z5 = c0140s.f4163d == -3.4028235E38f && c0140s.f4164e == -3.4028235E38f && iVar.f296c == -9223372036854775807L && iVar.f297d == -9223372036854775807L;
            p037o.r rVar = new p037o.r();
            rVar.f4155a = p044r.w.V(j13);
            rVar.f4158d = z5 ? 1.0f : this.f166z.f4163d;
            rVar.f4159e = z5 ? 1.0f : this.f166z.f4164e;
            C0140s c0140s2 = new C0140s(rVar);
            this.f166z = c0140s2;
            if (J3 == -9223372036854775807L) {
                J3 = j12 - p044r.w.J(c0140s2.f4160a);
            }
            if (z3) {
                j8 = J3;
            } else {
                C.e eVarW = w(J3, jVar.f313s);
                if (eVarW != null) {
                    j4 = eVarW.f287n;
                } else if (!i2.isEmpty()) {
                    C.g gVar = (C.g) i2.get(p044r.w.c(i2, Long.valueOf(J3), true));
                    C.e eVarW2 = w(J3, gVar.f283v);
                    j4 = eVarW2 != null ? eVarW2.f287n : gVar.f287n;
                }
                j8 = j4;
            }
            g0Var = new g0(j7, jV, j10, jVar.f315u, j9, j8, true, !z4, i3 == 2 && jVar.f301f, kVar, i(), this.f166z);
        } else {
            if (J3 == -9223372036854775807L || i2.isEmpty()) {
                j2 = 0;
            } else {
                if (!z3 && J3 != j5) {
                    J3 = ((C.g) i2.get(p044r.w.c(i2, Long.valueOf(J3), true))).f287n;
                }
                j2 = J3;
            }
            long j14 = jVar.f315u;
            g0Var = new g0(j7, jV, j14, j14, 0L, j2, true, false, true, kVar, i(), null);
        }
        p(g0Var);
    }
}
