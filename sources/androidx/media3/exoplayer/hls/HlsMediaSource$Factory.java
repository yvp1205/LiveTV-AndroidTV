package androidx.media3.exoplayer.hls;

import A.c;
import A.j;
import A0.a;
import B.k;
import B.n;
import C.d;
import C.r;
import L.AbstractC0045a;
import L.B;
import java.util.List;
import p037o.C0144w;
import p048t.g;

/* JADX INFO: loaded from: classes.dex */
public final class HlsMediaSource$Factory implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f2720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public B.c f2721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p028k1.c f2722c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f2727h = new c(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f2724e = new k(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f2725f = C.c.f259x;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f2728i = new k(13);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f2726g = new k(10);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2730k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f2731l = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f2729j = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2723d = true;

    public HlsMediaSource$Factory(g gVar) {
        this.f2720a = new c(gVar, 2);
    }

    @Override // L.B
    public final void a(p028k1.c cVar) {
        this.f2722c = cVar;
    }

    @Override // L.B
    public final void b(boolean z2) {
        this.f2723d = z2;
    }

    @Override // L.B
    public final AbstractC0045a c(C0144w c0144w) {
        c0144w.f4172b.getClass();
        if (this.f2721b == null) {
            B.c cVar = new B.c();
            cVar.f72a = new p028k1.c(5);
            this.f2721b = cVar;
        }
        p028k1.c cVar2 = this.f2722c;
        if (cVar2 != null) {
            this.f2721b.f72a = cVar2;
        }
        B.c cVar3 = this.f2721b;
        cVar3.f73b = this.f2723d;
        List list = c0144w.f4172b.f4167c;
        boolean zIsEmpty = list.isEmpty();
        r dVar = this.f2724e;
        if (!zIsEmpty) {
            dVar = new d(0, dVar, list);
        }
        j jVarY = this.f2727h.y(c0144w);
        this.f2725f.getClass();
        c cVar4 = this.f2720a;
        k kVar = this.f2728i;
        return new n(c0144w, cVar4, cVar3, this.f2726g, jVarY, kVar, new C.c(cVar4, kVar, dVar), this.f2731l, this.f2729j, this.f2730k);
    }
}
