package N0;

import android.app.Activity;
import android.os.IBinder;
import android.view.SurfaceView;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import io.flutter.plugin.platform.A;
import io.flutter.plugin.platform.B;
import io.flutter.plugin.platform.m;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class i implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1621a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1623c;

    public i(SurfaceView surfaceView, m mVar) {
        this.f1622b = surfaceView;
        this.f1623c = mVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Window window;
        WindowManager.LayoutParams attributes;
        switch (this.f1621a) {
            case 0:
                E1.h.e(view, "view");
                view.removeOnAttachStateChangeListener(this);
                Activity activity = (Activity) ((WeakReference) this.f1623c).get();
                IBinder iBinder = (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                if (activity != null && iBinder != null) {
                    ((j) this.f1622b).c(iBinder, activity);
                }
                break;
            default:
                View view2 = (View) this.f1622b;
                view2.getViewTreeObserver().addOnDrawListener(new B(view2, new A(this, 0)));
                view2.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f1621a) {
            case 0:
                E1.h.e(view, "view");
                break;
        }
    }

    public i(j jVar, Activity activity) {
        E1.h.e(jVar, "sidecarCompat");
        this.f1622b = jVar;
        this.f1623c = new WeakReference(activity);
    }

    private final void a(View view) {
    }
}
