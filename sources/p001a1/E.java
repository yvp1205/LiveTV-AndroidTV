package p001a1;

import io.flutter.embedding.engine.renderer.j;
import io.flutter.embedding.engine.renderer.k;

/* JADX INFO: loaded from: classes.dex */
public final class E implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f2563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G f2564b;

    public E(G g2, Runnable runnable) {
        this.f2564b = g2;
        this.f2563a = runnable;
    }

    @Override // io.flutter.embedding.engine.renderer.k
    public final void b() {
        this.f2563a.run();
        j jVar = this.f2564b.f2568b;
        if (jVar != null) {
            jVar.g(this);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.k
    public final void a() {
    }
}
