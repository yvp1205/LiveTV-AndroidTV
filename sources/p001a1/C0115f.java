package p001a1;

import android.os.Build;
import io.flutter.embedding.engine.renderer.j;
import io.flutter.embedding.engine.renderer.k;
import java.util.Iterator;

/* JADX INFO: renamed from: a1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0115f implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2586b;

    public /* synthetic */ C0115f(Object obj, int i2) {
        this.f2585a = i2;
        this.f2586b = obj;
    }

    @Override // io.flutter.embedding.engine.renderer.k
    public final void a() {
        switch (this.f2585a) {
            case 0:
                i iVar = (i) this.f2586b;
                iVar.f2589a.getClass();
                iVar.f2596h = false;
                break;
            case 1:
                r rVar = (r) this.f2586b;
                rVar.f2635h = false;
                Iterator it = rVar.f2634g.iterator();
                while (it.hasNext()) {
                    ((k) it.next()).a();
                }
                break;
            case 2:
                break;
            default:
                ((j) this.f2586b).f3058d = false;
                break;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.k
    public final void b() {
        switch (this.f2585a) {
            case 0:
                i iVar = (i) this.f2586b;
                AbstractActivityC0114e abstractActivityC0114e = iVar.f2589a;
                if (Build.VERSION.SDK_INT >= 29) {
                    abstractActivityC0114e.reportFullyDrawn();
                } else {
                    abstractActivityC0114e.getClass();
                }
                iVar.f2596h = true;
                iVar.f2597i = true;
                break;
            case 1:
                r rVar = (r) this.f2586b;
                rVar.f2635h = true;
                Iterator it = rVar.f2634g.iterator();
                while (it.hasNext()) {
                    ((k) it.next()).b();
                }
                break;
            case 2:
                G g2 = (G) this.f2586b;
                g2.f2567a.setAlpha(1.0f);
                j jVar = g2.f2568b;
                if (jVar != null) {
                    jVar.g(this);
                }
                break;
            default:
                ((j) this.f2586b).f3058d = true;
                break;
        }
    }

    private final void c() {
    }
}
