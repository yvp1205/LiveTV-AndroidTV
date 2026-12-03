package C;

import L.C0064u;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p037o.D;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class c implements P.j {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final A0.a f259x = new A0.a(2);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final A.c f260j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final r f261k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final B.k f262l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public A.f f264o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public P.p f265p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Handler f266q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public B.n f267r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public m f268s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Uri f269t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public j f270u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f271v;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final CopyOnWriteArrayList f263n = new CopyOnWriteArrayList();
    public final HashMap m = new HashMap();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f272w = -9223372036854775807L;

    public c(A.c cVar, B.k kVar, r rVar) {
        this.f260j = cVar;
        this.f261k = rVar;
        this.f262l = kVar;
    }

    public final j a(boolean z2, Uri uri) {
        HashMap map = this.m;
        j jVar = ((b) map.get(uri)).m;
        if (jVar != null && z2) {
            if (!uri.equals(this.f269t)) {
                List list = this.f268s.f328e;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (uri.equals(((l) list.get(i2)).f320a)) {
                        j jVar2 = this.f270u;
                        if (jVar2 != null && jVar2.f309o) {
                            break;
                        }
                        this.f269t = uri;
                        b bVar = (b) map.get(uri);
                        j jVar3 = bVar.m;
                        if (jVar3 != null && jVar3.f309o) {
                            this.f270u = jVar3;
                            this.f267r.x(jVar3);
                            break;
                        }
                        bVar.f(b(uri));
                        break;
                    }
                }
            }
            b bVar2 = (b) map.get(uri);
            j jVar4 = bVar2.m;
            if (!bVar2.f257t) {
                bVar2.f257t = true;
                if (jVar4 != null && !jVar4.f309o) {
                    bVar2.d(true);
                }
            }
        }
        return jVar;
    }

    public final Uri b(Uri uri) {
        f fVar;
        j jVar = this.f270u;
        if (jVar == null || !jVar.f316v.f298e || (fVar = (f) jVar.f314t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(fVar.f280b));
        int i2 = fVar.f281c;
        if (i2 != -1) {
            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(i2));
        }
        return builderBuildUpon.build();
    }

    @Override // P.j
    public final A0.g c(P.l lVar, long j2, long j3, IOException iOException, int i2) {
        long jMin;
        P.s sVar = (P.s) lVar;
        long j4 = sVar.f1852j;
        Uri uri = sVar.m.f4853l;
        C0064u c0064u = new C0064u(j3);
        int i3 = sVar.f1854l;
        this.f262l.getClass();
        if (!(iOException instanceof D) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof p048t.r) && !(iOException instanceof P.o)) {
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
        } else {
            jMin = -9223372036854775807L;
            break;
        }
        boolean z2 = jMin == -9223372036854775807L;
        this.f264o.g(c0064u, i3, iOException, z2);
        return z2 ? P.p.f1848o : new A0.g(0, jMin, false);
    }

    public final boolean d(Uri uri) {
        int i2;
        b bVar = (b) this.m.get(uri);
        if (bVar.m == null) {
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jMax = Math.max(30000L, w.V(bVar.m.f315u));
        j jVar = bVar.m;
        return jVar.f309o || (i2 = jVar.f299d) == 2 || i2 == 1 || bVar.f251n + jMax > jElapsedRealtime;
    }

    @Override // P.j
    public final void l(P.l lVar, long j2, long j3) {
        m mVar;
        P.s sVar = (P.s) lVar;
        n nVar = (n) sVar.f1856o;
        boolean z2 = nVar instanceof j;
        if (z2) {
            String str = nVar.f335a;
            m mVar2 = m.f326l;
            Uri uri = Uri.parse(str);
            C0135m c0135m = new C0135m();
            c0135m.f4089a = "0";
            c0135m.f4100l = C.m("application/x-mpegURL");
            List listSingletonList = Collections.singletonList(new l(uri, new C0136n(c0135m), null, null, null, null));
            List list = Collections.EMPTY_LIST;
            mVar = new m("", list, listSingletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list);
        } else {
            mVar = (m) nVar;
        }
        this.f268s = mVar;
        this.f269t = ((l) mVar.f328e.get(0)).f320a;
        this.f263n.add(new a(this));
        List list2 = mVar.f327d;
        int size = list2.size();
        for (int i2 = 0; i2 < size; i2++) {
            Uri uri2 = (Uri) list2.get(i2);
            this.m.put(uri2, new b(this, uri2));
        }
        Uri uri3 = sVar.m.f4853l;
        C0064u c0064u = new C0064u(j3);
        b bVar = (b) this.m.get(this.f269t);
        if (z2) {
            bVar.g((j) nVar, c0064u);
        } else {
            bVar.d(false);
        }
        this.f262l.getClass();
        this.f264o.d(c0064u, 4);
    }

    @Override // P.j
    public final void m(P.l lVar, long j2, long j3, boolean z2) {
        P.s sVar = (P.s) lVar;
        long j4 = sVar.f1852j;
        Uri uri = sVar.m.f4853l;
        C0064u c0064u = new C0064u(j3);
        this.f262l.getClass();
        this.f264o.c(c0064u, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
