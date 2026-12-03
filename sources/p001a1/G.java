package p001a1;

import android.os.Build;
import android.view.SurfaceHolder;
import io.flutter.embedding.engine.renderer.j;

/* JADX INFO: loaded from: classes.dex */
public final class G implements SurfaceHolder.Callback2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f2567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f2568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f2569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0115f f2570d = new C0115f(this, 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F f2571e;

    public G(k kVar, l lVar, j jVar) {
        boolean z2 = Build.VERSION.SDK_INT < 26;
        this.f2571e = z2 ? new F(this, 1) : new F(this, 0);
        this.f2569c = kVar;
        this.f2568b = jVar;
        this.f2567a = lVar;
        if (z2) {
            lVar.setAlpha(0.0f);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        k kVar = this.f2569c;
        if (kVar != null) {
            kVar.surfaceChanged(surfaceHolder, i2, i3, i4);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        k kVar = this.f2569c;
        if (kVar != null) {
            kVar.surfaceCreated(surfaceHolder);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        k kVar = this.f2569c;
        if (kVar != null) {
            kVar.surfaceDestroyed(surfaceHolder);
        }
    }

    @Override // android.view.SurfaceHolder.Callback2
    public final void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        j jVar = this.f2568b;
        if (jVar == null) {
            return;
        }
        jVar.a(new E(this, runnable));
    }

    @Override // android.view.SurfaceHolder.Callback2
    public final void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }
}
