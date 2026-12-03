package r1;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import io.flutter.plugin.platform.g;
import p001a1.k;
import p052v.D;
import p052v.InterfaceC0164p;

/* JADX INFO: loaded from: classes.dex */
public final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SurfaceView f4644a;

    public a(Context context, InterfaceC0164p interfaceC0164p) {
        SurfaceView surfaceView = new SurfaceView(context);
        this.f4644a = surfaceView;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 28) {
            surfaceView.getHolder().addCallback(new k(interfaceC0164p, 1));
            return;
        }
        if (i2 <= 25) {
            surfaceView.setZOrderMediaOverlay(true);
        }
        D d2 = (D) interfaceC0164p;
        d2.D();
        SurfaceHolder holder = surfaceView.getHolder();
        d2.D();
        if (holder == null) {
            d2.D();
            d2.v();
            d2.x(null);
            d2.t(0, 0);
            return;
        }
        d2.v();
        d2.f4945P = true;
        d2.f4944O = holder;
        holder.addCallback(d2.f4977v);
        Surface surface = holder.getSurface();
        if (surface == null || !surface.isValid()) {
            d2.x(null);
            d2.t(0, 0);
        } else {
            d2.x(surface);
            Rect surfaceFrame = holder.getSurfaceFrame();
            d2.t(surfaceFrame.width(), surfaceFrame.height());
        }
    }
}
