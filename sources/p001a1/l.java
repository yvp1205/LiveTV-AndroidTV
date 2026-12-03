package p001a1;

import android.graphics.Region;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.j;
import io.flutter.embedding.engine.renderer.m;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class l extends SurfaceView implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f2612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G f2614e;

    public l(AbstractActivityC0114e abstractActivityC0114e, boolean z2) {
        super(abstractActivityC0114e, null);
        this.f2610a = false;
        this.f2611b = false;
        this.f2613d = false;
        G g2 = new G(new k(this, 0), this, this.f2612c);
        this.f2614e = g2;
        if (z2) {
            getHolder().setFormat(-2);
            setZOrderOnTop(true);
        }
        this.f2613d = a.I(getContext());
        getHolder().addCallback(g2);
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void a() {
        if (this.f2612c == null) {
            Log.w("FlutterSurfaceView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (getWindowToken() != null) {
            j jVar = this.f2612c;
            if (jVar == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            jVar.j();
        }
        F f2 = this.f2614e.f2571e;
        switch (f2.f2565a) {
            case 0:
                f2.f2566b.f2568b = null;
                break;
            default:
                G g2 = f2.f2566b;
                g2.f2567a.setAlpha(0.0f);
                j jVar2 = g2.f2568b;
                if (jVar2 != null) {
                    jVar2.g(g2.f2570d);
                }
                g2.f2568b = null;
                break;
        }
        this.f2612c = null;
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void b() {
        if (this.f2612c == null) {
            Log.w("FlutterSurfaceView", "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        F f2 = this.f2614e.f2571e;
        switch (f2.f2565a) {
            case 0:
                break;
            default:
                G g2 = f2.f2566b;
                j jVar = g2.f2568b;
                if (jVar != null) {
                    jVar.a(g2.f2570d);
                }
                break;
        }
        if (this.f2610a) {
            e();
        }
        this.f2611b = false;
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void c(j jVar) {
        j jVar2 = this.f2612c;
        if (jVar2 != null) {
            jVar2.j();
        }
        this.f2612c = jVar;
        F f2 = this.f2614e.f2571e;
        switch (f2.f2565a) {
            case 0:
                f2.f2566b.f2568b = jVar;
                break;
            default:
                G g2 = f2.f2566b;
                j jVar3 = g2.f2568b;
                if (jVar3 != null) {
                    jVar3.g(g2.f2570d);
                }
                g2.f2568b = jVar;
                break;
        }
        b();
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void d() {
        if (this.f2612c == null) {
            Log.w("FlutterSurfaceView", "pause() invoked when no FlutterRenderer was attached.");
        } else {
            this.f2611b = true;
        }
    }

    public final void e() {
        if (this.f2612c == null || getHolder() == null) {
            throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getHolder() are non-null.");
        }
        j jVar = this.f2612c;
        Surface surface = getHolder().getSurface();
        boolean z2 = this.f2611b;
        FlutterJNI flutterJNI = jVar.f3055a;
        if (!z2) {
            jVar.j();
        }
        jVar.f3057c = surface;
        if (z2) {
            flutterJNI.onSurfaceWindowChanged(surface);
        } else {
            flutterJNI.onSurfaceCreated(surface);
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (getAlpha() < 1.0f) {
            return false;
        }
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        int i2 = iArr[0];
        region.op(i2, iArr[1], (getRight() + i2) - getLeft(), (getBottom() + iArr[1]) - getTop(), Region.Op.DIFFERENCE);
        return true;
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public j getAttachedRenderer() {
        return this.f2612c;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onMeasure(int i2, int i3) {
        if (!this.f2613d) {
            super.onMeasure(i2, i3);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        setMeasuredDimension(Math.max(View.MeasureSpec.getSize(i2), mode == 0 ? 1 : 0), Math.max(View.MeasureSpec.getSize(i3), View.MeasureSpec.getMode(i3) == 0 ? 1 : 0));
    }
}
