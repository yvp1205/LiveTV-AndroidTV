package P;

import L.C0064u;
import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import p044r.w;
import p048t.y;

/* JADX INFO: loaded from: classes.dex */
public final class s implements l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f1852j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p048t.k f1853k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f1854l;
    public final y m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final r f1855n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile Object f1856o;

    public s(p048t.h hVar, Uri uri, int i2, r rVar) {
        Map map = Collections.EMPTY_MAP;
        p044r.k.i(uri, "The uri must be set.");
        p048t.k kVar = new p048t.k(uri, 1, null, map, 0L, -1L, null, 1);
        this.m = new y(hVar);
        this.f1853k = kVar;
        this.f1854l = i2;
        this.f1855n = rVar;
        this.f1852j = C0064u.f1436b.getAndIncrement();
    }

    @Override // P.l
    public final void d() {
        this.m.f4852k = 0L;
        p048t.j jVar = new p048t.j(this.m, this.f1853k);
        try {
            jVar.f4800j.c(jVar.f4801k);
            jVar.m = true;
            Uri uriV = this.m.f4851j.v();
            uriV.getClass();
            this.f1856o = this.f1855n.q(uriV, jVar);
        } finally {
            w.g(jVar);
        }
    }

    @Override // P.l
    public final void w() {
    }
}
