package androidx.media3.exoplayer.smoothstreaming;

import A.c;
import B.f;
import B.k;
import J.d;
import L.AbstractC0045a;
import L.B;
import java.util.List;
import p037o.C0144w;
import p048t.g;

/* JADX INFO: loaded from: classes.dex */
public final class SsMediaSource$Factory implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f2733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f2734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f2735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f2736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f2737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f2738f;

    public SsMediaSource$Factory(g gVar) {
        f fVar = new f();
        fVar.f78b = gVar;
        fVar.f79c = new p028k1.c(5);
        this.f2733a = fVar;
        this.f2734b = gVar;
        this.f2736d = new c(0);
        this.f2737e = new k(13);
        this.f2738f = 30000L;
        this.f2735c = new k(10);
        fVar.f77a = true;
    }

    @Override // L.B
    public final void a(p028k1.c cVar) {
        this.f2733a.f79c = cVar;
    }

    @Override // L.B
    public final void b(boolean z2) {
        this.f2733a.f77a = z2;
    }

    @Override // L.B
    public final AbstractC0045a c(C0144w c0144w) {
        c0144w.f4172b.getClass();
        c cVar = new c(14);
        List list = c0144w.f4172b.f4167c;
        return new d(c0144w, this.f2734b, !list.isEmpty() ? new C.d(3, cVar, list) : cVar, this.f2733a, this.f2735c, this.f2736d.y(c0144w), this.f2737e, this.f2738f);
    }
}
