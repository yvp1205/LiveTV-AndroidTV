package C;

import B.y;
import E.B;
import L.C0064u;
import S0.I;
import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p037o.D;
import p044r.w;
import p048t.u;

/* JADX INFO: loaded from: classes.dex */
public final class b implements P.j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Uri f248j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final P.p f249k = new P.p("DefaultHlsPlaylistTracker:MediaPlaylist");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p048t.h f250l;
    public j m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f251n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f252o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f253p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f254q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f255r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public IOException f256s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f257t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ c f258u;

    public b(c cVar, Uri uri) {
        this.f258u = cVar;
        this.f248j = uri;
        this.f250l = ((p048t.g) cVar.f260j.f1k).e();
    }

    public static boolean a(b bVar, long j2) {
        bVar.f254q = SystemClock.elapsedRealtime() + j2;
        Uri uri = bVar.f248j;
        c cVar = bVar.f258u;
        if (!uri.equals(cVar.f269t)) {
            return false;
        }
        List list = cVar.f268s.f328e;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar2 = (b) cVar.m.get(((l) list.get(i2)).f320a);
            bVar2.getClass();
            if (jElapsedRealtime > bVar2.f254q) {
                Uri uri2 = bVar2.f248j;
                cVar.f269t = uri2;
                bVar2.f(cVar.b(uri2));
                return false;
            }
        }
        return true;
    }

    public final Uri b() {
        j jVar = this.m;
        Uri uri = this.f248j;
        if (jVar != null) {
            i iVar = jVar.f316v;
            if (iVar.f294a != -9223372036854775807L || iVar.f298e) {
                Uri.Builder builderBuildUpon = uri.buildUpon();
                j jVar2 = this.m;
                if (jVar2.f316v.f298e) {
                    builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(jVar2.f306k + ((long) jVar2.f312r.size())));
                    j jVar3 = this.m;
                    if (jVar3.f308n != -9223372036854775807L) {
                        I i2 = jVar3.f313s;
                        int size = i2.size();
                        if (!i2.isEmpty() && ((e) S0.r.j(i2)).f278v) {
                            size--;
                        }
                        builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                i iVar2 = this.m.f316v;
                if (iVar2.f294a != -9223372036854775807L) {
                    builderBuildUpon.appendQueryParameter("_HLS_skip", iVar2.f295b ? "v2" : "YES");
                }
                return builderBuildUpon.build();
            }
        }
        return uri;
    }

    @Override // P.j
    public final A0.g c(P.l lVar, long j2, long j3, IOException iOException, int i2) {
        P.s sVar = (P.s) lVar;
        long j4 = sVar.f1852j;
        int i3 = sVar.f1854l;
        Uri uri = sVar.m.f4853l;
        C0064u c0064u = new C0064u(j3);
        boolean z2 = uri.getQueryParameter("_HLS_msn") != null;
        boolean z3 = iOException instanceof o;
        A0.g gVar = P.p.f1847n;
        c cVar = this.f258u;
        if (z2 || z3) {
            int i4 = iOException instanceof u ? ((u) iOException).m : Integer.MAX_VALUE;
            if (z3 || i4 == 400 || i4 == 503) {
                this.f253p = SystemClock.elapsedRealtime();
                d(false);
                A.f fVar = cVar.f264o;
                int i5 = w.f4543a;
                fVar.g(c0064u, i3, iOException, true);
                return gVar;
            }
        }
        B b2 = new B(iOException, i2);
        Iterator it = cVar.f263n.iterator();
        boolean z4 = false;
        while (it.hasNext()) {
            z4 |= !((s) it.next()).c(this.f248j, b2, false);
        }
        B.k kVar = cVar.f262l;
        if (z4) {
            kVar.getClass();
            long jI = B.k.I(b2);
            gVar = jI != -9223372036854775807L ? new A0.g(0, jI, false) : P.p.f1848o;
        }
        boolean zA = gVar.a();
        cVar.f264o.g(c0064u, i3, iOException, !zA);
        if (!zA) {
            kVar.getClass();
        }
        return gVar;
    }

    public final void d(boolean z2) {
        f(z2 ? b() : this.f248j);
    }

    public final void e(Uri uri) {
        c cVar = this.f258u;
        P.s sVar = new P.s(this.f250l, uri, 4, cVar.f261k.o(cVar.f268s, this.m));
        B.k kVar = cVar.f262l;
        int i2 = sVar.f1854l;
        this.f249k.f(sVar, this, kVar.H(i2));
        cVar.f264o.h(new C0064u(sVar.f1853k), i2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void f(Uri uri) {
        this.f254q = 0L;
        if (this.f255r) {
            return;
        }
        P.p pVar = this.f249k;
        if (pVar.d() || pVar.c()) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.f253p;
        if (jElapsedRealtime >= j2) {
            e(uri);
        } else {
            this.f255r = true;
            this.f258u.f266q.postDelayed(new B.p(1, this, uri), j2 - jElapsedRealtime);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x024d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0263  */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    /* JADX WARN: Code duplicated, block: B:28:0x005f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:45:0x0103  */
    /* JADX WARN: Code duplicated, block: B:47:0x0106  */
    /* JADX WARN: Code duplicated, block: B:49:0x010b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0112  */
    /* JADX WARN: Code duplicated, block: B:54:0x0119  */
    /* JADX WARN: Code duplicated, block: B:55:0x0121  */
    /* JADX WARN: Code duplicated, block: B:57:0x0125  */
    /* JADX WARN: Code duplicated, block: B:58:0x0128  */
    /* JADX WARN: Code duplicated, block: B:60:0x012b  */
    /* JADX WARN: Code duplicated, block: B:61:0x012d  */
    /* JADX WARN: Code duplicated, block: B:63:0x013a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0141  */
    /* JADX WARN: Code duplicated, block: B:66:0x0144  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:73:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:80:0x01dc A[LOOP:0: B:78:0x01d6->B:80:0x01dc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:85:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:86:0x0203  */
    /* JADX WARN: Code duplicated, block: B:88:0x0216  */
    /* JADX WARN: Code duplicated, block: B:90:0x021d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0221  */
    /* JADX WARN: Code duplicated, block: B:95:0x0234 A[LOOP:1: B:93:0x022e->B:95:0x0234, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x0248 A[DONT_INVERT] */
    public final void g(j jVar, C0064u c0064u) {
        boolean z2;
        I i2;
        long j2;
        long j3;
        boolean z3;
        j jVar2;
        long j4;
        long j5;
        I i3;
        long j6;
        int size;
        int i4;
        g gVar;
        long j7;
        j jVar3;
        int i5;
        int i6;
        I i7;
        g gVar2;
        int i8;
        j jVar4;
        y yVar;
        Uri uri;
        long size2;
        j jVar5;
        y yVar2;
        boolean z4;
        B b2;
        Iterator it;
        j jVar6;
        i iVar;
        long j8;
        Iterator it2;
        int size3;
        int size4;
        int size5;
        j jVar7 = this.m;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f251n = jElapsedRealtime;
        c cVar = this.f258u;
        CopyOnWriteArrayList copyOnWriteArrayList = cVar.f263n;
        if (jVar7 != null) {
            long j9 = jVar.f306k;
            long j10 = jVar7.f306k;
            z2 = j9 > j10 || (j9 >= j10 && ((size3 = jVar.f312r.size() - jVar7.f312r.size()) == 0 ? (size4 = jVar.f313s.size()) > (size5 = jVar7.f313s.size()) || (size4 == size5 && jVar.f309o && !jVar7.f309o) : size3 > 0));
            i2 = jVar.f312r;
            j2 = jVar.f306k;
            j3 = 0;
            if (z2) {
                copyOnWriteArrayList = copyOnWriteArrayList;
                z3 = true;
                if (jVar.f310p) {
                    j4 = jVar.f303h;
                } else {
                    jVar2 = cVar.f270u;
                    if (jVar2 != null) {
                        j4 = jVar2.f303h;
                    } else {
                        j4 = 0;
                    }
                    if (jVar7 == null) {
                        long j11 = jVar7.f303h;
                        j5 = jVar7.f306k;
                        i3 = jVar7.f312r;
                        j6 = j4;
                        size = i3.size();
                        i4 = (int) (j2 - j5);
                        if (i4 < i3.size()) {
                            gVar = (g) i3.get(i4);
                        } else {
                            gVar = null;
                        }
                        if (gVar != null) {
                            j7 = gVar.f287n;
                        } else if (size == j2 - j5) {
                            j7 = jVar7.f315u;
                        }
                        j4 = j11 + j7;
                    }
                    if (jVar.f304i) {
                        i8 = jVar.f305j;
                    } else {
                        jVar3 = cVar.f270u;
                        if (jVar3 != null) {
                            i5 = jVar3.f305j;
                        } else {
                            i5 = 0;
                        }
                        if (jVar7 == null) {
                            i6 = (int) (j2 - jVar7.f306k);
                            i7 = jVar7.f312r;
                            if (i6 < i7.size()) {
                                gVar2 = (g) i7.get(i6);
                            } else {
                                gVar2 = null;
                            }
                            if (gVar2 != null) {
                                i5 = (jVar7.f305j + gVar2.m) - ((g) i2.get(0)).m;
                            }
                        }
                        i8 = i5;
                    }
                    yVar = null;
                    j2 = j2;
                    jVar4 = new j(jVar.f299d, jVar.f335a, jVar.f336b, jVar.f300e, jVar.f302g, j6, true, i8, jVar.f306k, jVar.f307l, jVar.m, jVar.f308n, jVar.f337c, jVar.f309o, jVar.f310p, jVar.f311q, i2, jVar.f313s, jVar.f316v, jVar.f314t);
                }
                j6 = j4;
                if (jVar.f304i) {
                    i8 = jVar.f305j;
                } else {
                    jVar3 = cVar.f270u;
                    if (jVar3 != null) {
                        i5 = jVar3.f305j;
                    } else {
                        i5 = 0;
                    }
                    if (jVar7 == null) {
                        i6 = (int) (j2 - jVar7.f306k);
                        i7 = jVar7.f312r;
                        if (i6 < i7.size()) {
                            gVar2 = (g) i7.get(i6);
                        } else {
                            gVar2 = null;
                        }
                        if (gVar2 != null) {
                            i5 = (jVar7.f305j + gVar2.m) - ((g) i2.get(0)).m;
                        }
                    }
                    i8 = i5;
                }
                yVar = null;
                j2 = j2;
                jVar4 = new j(jVar.f299d, jVar.f335a, jVar.f336b, jVar.f300e, jVar.f302g, j6, true, i8, jVar.f306k, jVar.f307l, jVar.m, jVar.f308n, jVar.f337c, jVar.f309o, jVar.f310p, jVar.f311q, i2, jVar.f313s, jVar.f316v, jVar.f314t);
            } else {
                if (jVar.f309o) {
                    z3 = true;
                    jVar4 = jVar7;
                } else if (jVar7.f309o) {
                    jVar4 = jVar7;
                    copyOnWriteArrayList = copyOnWriteArrayList;
                    j2 = j2;
                    yVar = null;
                    z3 = true;
                } else {
                    z3 = true;
                    jVar4 = new j(jVar7.f299d, jVar7.f335a, jVar7.f336b, jVar7.f300e, jVar7.f302g, jVar7.f303h, jVar7.f304i, jVar7.f305j, jVar7.f306k, jVar7.f307l, jVar7.m, jVar7.f308n, jVar7.f337c, true, jVar7.f310p, jVar7.f311q, jVar7.f312r, jVar7.f313s, jVar7.f316v, jVar7.f314t);
                }
                yVar = null;
            }
            this.m = jVar4;
            uri = this.f248j;
            if (jVar4 != jVar7) {
                this.f256s = yVar;
                this.f252o = jElapsedRealtime;
                if (uri.equals(cVar.f269t)) {
                    if (cVar.f270u == null) {
                        cVar.f271v = !jVar4.f309o;
                        cVar.f272w = jVar4.f303h;
                    }
                    cVar.f270u = jVar4;
                    cVar.f267r.x(jVar4);
                }
                it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    ((s) it2.next()).a();
                }
            } else if (!jVar4.f309o) {
                size2 = j2 + ((long) jVar.f312r.size());
                jVar5 = this.m;
                if (size2 < jVar5.f306k) {
                    yVar2 = new y();
                    z4 = z3;
                } else {
                    if (jElapsedRealtime - this.f252o > w.V(jVar5.m) * 3.5d) {
                        yVar2 = new y();
                    } else {
                        yVar2 = yVar;
                    }
                    z4 = false;
                }
                if (yVar2 != null) {
                    this.f256s = yVar2;
                    b2 = new B(yVar2, z3 ? 1 : 0);
                    it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((s) it.next()).c(uri, b2, z4);
                    }
                }
            }
            jVar6 = this.m;
            iVar = jVar6.f316v;
            j8 = jVar6.m;
            if (!iVar.f298e) {
                if (jVar6 == jVar7) {
                    j8 /= 2;
                }
                j3 = j8;
            }
            this.f253p = (w.V(j3) + jElapsedRealtime) - c0064u.f1437a;
            if (this.m.f309o) {
            }
            if (!uri.equals(cVar.f269t) || this.f257t) {
                f(b());
            }
            return;
        }
        jVar.getClass();
        i2 = jVar.f312r;
        j2 = jVar.f306k;
        j3 = 0;
        if (z2) {
            if (jVar.f309o) {
                z3 = true;
                jVar4 = jVar7;
            } else if (jVar7.f309o) {
                jVar4 = jVar7;
                copyOnWriteArrayList = copyOnWriteArrayList;
                j2 = j2;
                yVar = null;
                z3 = true;
            } else {
                z3 = true;
                jVar4 = new j(jVar7.f299d, jVar7.f335a, jVar7.f336b, jVar7.f300e, jVar7.f302g, jVar7.f303h, jVar7.f304i, jVar7.f305j, jVar7.f306k, jVar7.f307l, jVar7.m, jVar7.f308n, jVar7.f337c, true, jVar7.f310p, jVar7.f311q, jVar7.f312r, jVar7.f313s, jVar7.f316v, jVar7.f314t);
            }
            yVar = null;
        } else {
            copyOnWriteArrayList = copyOnWriteArrayList;
            z3 = true;
            if (jVar.f310p) {
                j4 = jVar.f303h;
            } else {
                jVar2 = cVar.f270u;
                if (jVar2 != null) {
                    j4 = jVar2.f303h;
                } else {
                    j4 = 0;
                }
                if (jVar7 == null) {
                    long j12 = jVar7.f303h;
                    j5 = jVar7.f306k;
                    i3 = jVar7.f312r;
                    j6 = j4;
                    size = i3.size();
                    i4 = (int) (j2 - j5);
                    if (i4 < i3.size()) {
                        gVar = (g) i3.get(i4);
                    } else {
                        gVar = null;
                    }
                    if (gVar != null) {
                        j7 = gVar.f287n;
                    } else if (size == j2 - j5) {
                        j7 = jVar7.f315u;
                    }
                    j4 = j12 + j7;
                }
                if (jVar.f304i) {
                    i8 = jVar.f305j;
                } else {
                    jVar3 = cVar.f270u;
                    if (jVar3 != null) {
                        i5 = jVar3.f305j;
                    } else {
                        i5 = 0;
                    }
                    if (jVar7 == null) {
                        i6 = (int) (j2 - jVar7.f306k);
                        i7 = jVar7.f312r;
                        if (i6 < i7.size()) {
                            gVar2 = (g) i7.get(i6);
                        } else {
                            gVar2 = null;
                        }
                        if (gVar2 != null) {
                            i5 = (jVar7.f305j + gVar2.m) - ((g) i2.get(0)).m;
                        }
                    }
                    i8 = i5;
                }
                yVar = null;
                j2 = j2;
                jVar4 = new j(jVar.f299d, jVar.f335a, jVar.f336b, jVar.f300e, jVar.f302g, j6, true, i8, jVar.f306k, jVar.f307l, jVar.m, jVar.f308n, jVar.f337c, jVar.f309o, jVar.f310p, jVar.f311q, i2, jVar.f313s, jVar.f316v, jVar.f314t);
            }
            j6 = j4;
            if (jVar.f304i) {
                i8 = jVar.f305j;
            } else {
                jVar3 = cVar.f270u;
                if (jVar3 != null) {
                    i5 = jVar3.f305j;
                } else {
                    i5 = 0;
                }
                if (jVar7 == null) {
                    i6 = (int) (j2 - jVar7.f306k);
                    i7 = jVar7.f312r;
                    if (i6 < i7.size()) {
                        gVar2 = (g) i7.get(i6);
                    } else {
                        gVar2 = null;
                    }
                    if (gVar2 != null) {
                        i5 = (jVar7.f305j + gVar2.m) - ((g) i2.get(0)).m;
                    }
                }
                i8 = i5;
            }
            yVar = null;
            j2 = j2;
            jVar4 = new j(jVar.f299d, jVar.f335a, jVar.f336b, jVar.f300e, jVar.f302g, j6, true, i8, jVar.f306k, jVar.f307l, jVar.m, jVar.f308n, jVar.f337c, jVar.f309o, jVar.f310p, jVar.f311q, i2, jVar.f313s, jVar.f316v, jVar.f314t);
        }
        this.m = jVar4;
        uri = this.f248j;
        if (jVar4 != jVar7) {
            this.f256s = yVar;
            this.f252o = jElapsedRealtime;
            if (uri.equals(cVar.f269t)) {
                if (cVar.f270u == null) {
                    cVar.f271v = !jVar4.f309o;
                    cVar.f272w = jVar4.f303h;
                }
                cVar.f270u = jVar4;
                cVar.f267r.x(jVar4);
            }
            it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                ((s) it2.next()).a();
            }
        } else if (!jVar4.f309o) {
            size2 = j2 + ((long) jVar.f312r.size());
            jVar5 = this.m;
            if (size2 < jVar5.f306k) {
                yVar2 = new y();
                z4 = z3;
            } else {
                if (jElapsedRealtime - this.f252o > w.V(jVar5.m) * 3.5d) {
                    yVar2 = new y();
                } else {
                    yVar2 = yVar;
                }
                z4 = false;
            }
            if (yVar2 != null) {
                this.f256s = yVar2;
                b2 = new B(yVar2, z3 ? 1 : 0);
                it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    ((s) it.next()).c(uri, b2, z4);
                }
            }
        }
        jVar6 = this.m;
        iVar = jVar6.f316v;
        j8 = jVar6.m;
        if (!iVar.f298e) {
            if (jVar6 == jVar7) {
                j8 /= 2;
            }
            j3 = j8;
        }
        this.f253p = (w.V(j3) + jElapsedRealtime) - c0064u.f1437a;
        if (this.m.f309o) {
            if (uri.equals(cVar.f269t)) {
            }
            f(b());
        }
    }

    @Override // P.j
    public final void l(P.l lVar, long j2, long j3) {
        P.s sVar = (P.s) lVar;
        n nVar = (n) sVar.f1856o;
        Uri uri = sVar.m.f4853l;
        C0064u c0064u = new C0064u(j3);
        if (nVar instanceof j) {
            g((j) nVar, c0064u);
            this.f258u.f264o.d(c0064u, 4);
        } else {
            D dB = D.b("Loaded playlist has unexpected type.", null);
            this.f256s = dB;
            this.f258u.f264o.g(c0064u, 4, dB, true);
        }
        this.f258u.f262l.getClass();
    }

    @Override // P.j
    public final void m(P.l lVar, long j2, long j3, boolean z2) {
        P.s sVar = (P.s) lVar;
        long j4 = sVar.f1852j;
        Uri uri = sVar.m.f4853l;
        C0064u c0064u = new C0064u(j3);
        c cVar = this.f258u;
        cVar.f262l.getClass();
        cVar.f264o.c(c0064u, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
