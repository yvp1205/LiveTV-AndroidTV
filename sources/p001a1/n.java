package p001a1;

import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.j;
import io.flutter.embedding.engine.renderer.m;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class n extends TextureView implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f2618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Surface f2619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2620e;

    public n(AbstractActivityC0114e abstractActivityC0114e) {
        super(abstractActivityC0114e, null);
        this.f2616a = false;
        this.f2617b = false;
        this.f2620e = false;
        setSurfaceTextureListener(new m(this));
        this.f2620e = a.I(getContext());
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void a() {
        if (this.f2618c == null) {
            Log.w("FlutterTextureView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (getWindowToken() != null) {
            j jVar = this.f2618c;
            if (jVar == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            jVar.j();
            Surface surface = this.f2619d;
            if (surface != null) {
                surface.release();
                this.f2619d = null;
            }
        }
        this.f2618c = null;
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void b() {
        if (this.f2618c == null) {
            Log.w("FlutterTextureView", "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (this.f2616a) {
            e();
        }
        this.f2617b = false;
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void c(j jVar) {
        j jVar2 = this.f2618c;
        if (jVar2 != null) {
            jVar2.j();
        }
        this.f2618c = jVar;
        b();
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void d() {
        if (this.f2618c == null) {
            Log.w("FlutterTextureView", "pause() invoked when no FlutterRenderer was attached.");
        } else {
            this.f2617b = true;
        }
    }

    public final void e() {
        if (this.f2618c == null || getSurfaceTexture() == null) {
            throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getSurfaceTexture() are non-null.");
        }
        Surface surface = this.f2619d;
        if (surface != null) {
            surface.release();
            this.f2619d = null;
        }
        Surface surface2 = new Surface(getSurfaceTexture());
        this.f2619d = surface2;
        j jVar = this.f2618c;
        boolean z2 = this.f2617b;
        FlutterJNI flutterJNI = jVar.f3055a;
        if (!z2) {
            jVar.j();
        }
        jVar.f3057c = surface2;
        if (z2) {
            flutterJNI.onSurfaceWindowChanged(surface2);
        } else {
            flutterJNI.onSurfaceCreated(surface2);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public j getAttachedRenderer() {
        return this.f2618c;
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        if (!this.f2620e) {
            super.onMeasure(i2, i3);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        setMeasuredDimension(Math.max(View.MeasureSpec.getSize(i2), mode == 0 ? 1 : 0), Math.max(View.MeasureSpec.getSize(i3), View.MeasureSpec.getMode(i3) == 0 ? 1 : 0));
    }

    public void setRenderSurface(Surface surface) {
        this.f2619d = surface;
    }
}
