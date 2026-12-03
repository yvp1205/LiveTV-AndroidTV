package p001a1;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import io.flutter.embedding.engine.renderer.j;

/* JADX INFO: loaded from: classes.dex */
public final class m implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f2615a;

    public m(n nVar) {
        this.f2615a = nVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        n nVar = this.f2615a;
        nVar.f2616a = true;
        if (nVar.f2618c == null || nVar.f2617b) {
            return;
        }
        nVar.e();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        n nVar = this.f2615a;
        nVar.f2616a = false;
        j jVar = nVar.f2618c;
        if (jVar != null && !nVar.f2617b) {
            if (jVar == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            jVar.j();
            Surface surface = nVar.f2619d;
            if (surface != null) {
                surface.release();
                nVar.f2619d = null;
            }
        }
        Surface surface2 = nVar.f2619d;
        if (surface2 == null) {
            return true;
        }
        surface2.release();
        nVar.f2619d = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
        n nVar = this.f2615a;
        j jVar = nVar.f2618c;
        if (jVar == null || nVar.f2617b) {
            return;
        }
        if (jVar == null) {
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
        jVar.f3055a.onSurfaceChanged(i2, i3);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
