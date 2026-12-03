package androidx.media3.exoplayer.dash;

import A.c;
import B.k;
import H.p;
import L.AbstractC0045a;
import L.B;
import M.d;
import M.e;
import java.util.List;
import p037o.C0144w;
import p048t.g;

/* JADX INFO: loaded from: classes.dex */
public final class DashMediaSource$Factory implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f2713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f2714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f2715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f2716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f2717e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f2718f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f2719g;

    public DashMediaSource$Factory(g gVar) {
        d dVar = e.f1473s;
        p pVar = new p();
        pVar.f804l = dVar;
        pVar.f803k = gVar;
        pVar.f802j = 1;
        this.f2713a = pVar;
        this.f2714b = gVar;
        this.f2715c = new c(0);
        this.f2717e = new k(13);
        this.f2718f = 30000L;
        this.f2719g = 5000000L;
        this.f2716d = new k(10);
        ((d) pVar.f804l).f1471a = true;
    }

    @Override // L.B
    public final void a(p028k1.c cVar) {
        d dVar = (d) this.f2713a.f804l;
        dVar.getClass();
        dVar.f1472b = cVar;
    }

    @Override // L.B
    public final void b(boolean z2) {
        ((d) this.f2713a.f804l).f1471a = z2;
    }

    @Override // L.B
    public final AbstractC0045a c(C0144w c0144w) {
        c0144w.f4172b.getClass();
        p059z.e eVar = new p059z.e();
        List list = c0144w.f4172b.f4167c;
        return new p057y.g(c0144w, this.f2714b, !list.isEmpty() ? new C.d(3, eVar, list) : eVar, this.f2713a, this.f2716d, this.f2715c.y(c0144w), this.f2717e, this.f2718f, this.f2719g);
    }
}
