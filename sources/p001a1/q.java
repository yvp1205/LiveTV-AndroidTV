package p001a1;

import B.r;
import io.flutter.embedding.engine.renderer.j;
import io.flutter.embedding.engine.renderer.k;

/* JADX INFO: loaded from: classes.dex */
public final class q implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f2623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f2624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f2625c;

    public q(r rVar, j jVar, r rVar2) {
        this.f2625c = rVar;
        this.f2623a = jVar;
        this.f2624b = rVar2;
    }

    @Override // io.flutter.embedding.engine.renderer.k
    public final void b() {
        j jVar;
        this.f2623a.g(this);
        this.f2624b.run();
        r rVar = this.f2625c;
        if ((rVar.f2632e instanceof j) || (jVar = rVar.f2631d) == null) {
            return;
        }
        jVar.a();
        j jVar2 = rVar.f2631d;
        if (jVar2 != null) {
            jVar2.f2601a.close();
            rVar.removeView(rVar.f2631d);
            rVar.f2631d = null;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.k
    public final void a() {
    }
}
