package p001a1;

import Z.d;
import android.view.SurfaceHolder;
import io.flutter.embedding.engine.renderer.j;
import p052v.D;
import p052v.InterfaceC0164p;

/* JADX INFO: loaded from: classes.dex */
public final class k implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2609b;

    public /* synthetic */ k(Object obj, int i2) {
        this.f2608a = i2;
        this.f2609b = obj;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        switch (this.f2608a) {
            case 0:
                l lVar = (l) this.f2609b;
                j jVar = lVar.f2612c;
                if (jVar == null || lVar.f2611b) {
                    return;
                }
                if (jVar == null) {
                    throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
                }
                jVar.f3055a.onSurfaceChanged(i3, i4);
                return;
            default:
                return;
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        switch (this.f2608a) {
            case 0:
                l lVar = (l) this.f2609b;
                lVar.f2610a = true;
                if (lVar.f2612c != null && !lVar.f2611b) {
                    lVar.e();
                    break;
                }
                break;
            default:
                Object obj = (InterfaceC0164p) this.f2609b;
                ((D) obj).y(surfaceHolder.getSurface());
                d dVar = (d) obj;
                dVar.getClass();
                dVar.c(1L, ((D) dVar).i());
                break;
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        switch (this.f2608a) {
            case 0:
                l lVar = (l) this.f2609b;
                lVar.f2610a = false;
                j jVar = lVar.f2612c;
                if (jVar == null || lVar.f2611b) {
                    return;
                }
                if (jVar == null) {
                    throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
                }
                jVar.j();
                return;
            default:
                ((D) ((InterfaceC0164p) this.f2609b)).y(null);
                return;
        }
    }

    private final void a(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
    }
}
