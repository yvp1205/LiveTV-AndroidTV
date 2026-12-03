package io.flutter.plugin.platform;

import android.graphics.Rect;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

/* JADX INFO: loaded from: classes.dex */
public final class p implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SurfaceView f3173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f3174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Rect f3175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f3177e;

    public p(q qVar, SurfaceView surfaceView, float f2, Rect rect, int i2) {
        this.f3177e = qVar;
        this.f3173a = surfaceView;
        this.f3174b = f2;
        this.f3175c = rect;
        this.f3176d = i2;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        SurfaceView surfaceView = this.f3173a;
        SurfaceControl surfaceControl = surfaceView.getSurfaceControl();
        q qVar = this.f3177e;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            surfaceView.getId();
        } else {
            qVar.getClass();
            SurfaceControl.Transaction transactionD = o.d();
            qVar.f3188u.add(transactionD);
            transactionD.setAlpha(surfaceControl, this.f3174b).setCrop(surfaceControl, this.f3175c);
        }
        qVar.f3181n.scheduleFrame();
        qVar.f3192y.remove(Integer.valueOf(this.f3176d));
        surfaceView.getHolder().removeCallback(this);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f3177e.f3192y.remove(Integer.valueOf(this.f3176d));
        this.f3173a.getHolder().removeCallback(this);
    }
}
