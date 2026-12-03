package io.flutter.plugin.platform;

import android.app.Presentation;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.SurfaceView;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
class SingleViewPresentation extends Presentation {
    private static final String TAG = "PlatformViewsController";
    private final C0117a accessibilityEventsDelegate;
    private FrameLayout container;
    private final View.OnFocusChangeListener focusChangeListener;
    private final Context outerContext;
    private t rootView;
    private boolean startFocused;
    private final w state;
    private int viewId;

    public SingleViewPresentation(Context context, Display display, g gVar, C0117a c0117a, int i2, View.OnFocusChangeListener onFocusChangeListener) {
        super(new u(context, null), display);
        this.startFocused = false;
        this.accessibilityEventsDelegate = c0117a;
        this.viewId = i2;
        this.focusChangeListener = onFocusChangeListener;
        this.outerContext = context;
        w wVar = new w();
        this.state = wVar;
        wVar.f3225a = gVar;
        getWindow().setFlags(8, 8);
        getWindow().setType(2030);
    }

    public w detachState() {
        FrameLayout frameLayout = this.container;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        t tVar = this.rootView;
        if (tVar != null) {
            tVar.removeAllViews();
        }
        return this.state;
    }

    public g getView() {
        return this.state.f3225a;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        w wVar = this.state;
        if (wVar.f3227c == null) {
            wVar.f3227c = new s(getContext());
        }
        if (this.state.f3226b == null) {
            WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
            w wVar2 = this.state;
            wVar2.f3226b = new D(windowManager, wVar2.f3227c);
        }
        this.container = new FrameLayout(getContext());
        v vVar = new v(getContext(), this.state.f3226b, this.outerContext);
        SurfaceView surfaceView = ((r1.a) this.state.f3225a).f4644a;
        if (surfaceView.getContext() instanceof MutableContextWrapper) {
            ((MutableContextWrapper) surfaceView.getContext()).setBaseContext(vVar);
        } else {
            Log.w(TAG, "Unexpected platform view context for view ID " + this.viewId + "; some functionality may not work correctly. When constructing a platform view in the factory, ensure that the view returned from PlatformViewFactory#create returns the provided context from getContext(). If you are unable to associate the view with that context, consider using Hybrid Composition instead.");
        }
        this.container.addView(surfaceView);
        t tVar = new t(getContext(), this.accessibilityEventsDelegate, surfaceView);
        this.rootView = tVar;
        tVar.addView(this.container);
        this.rootView.addView(this.state.f3227c);
        surfaceView.setOnFocusChangeListener(this.focusChangeListener);
        this.rootView.setFocusableInTouchMode(true);
        if (this.startFocused) {
            surfaceView.requestFocus();
        } else {
            this.rootView.requestFocus();
        }
        setContentView(this.rootView);
    }

    public SingleViewPresentation(Context context, Display display, C0117a c0117a, w wVar, View.OnFocusChangeListener onFocusChangeListener, boolean z2) {
        super(new u(context, null), display);
        this.startFocused = false;
        this.accessibilityEventsDelegate = c0117a;
        this.state = wVar;
        this.focusChangeListener = onFocusChangeListener;
        this.outerContext = context;
        getWindow().setFlags(8, 8);
        this.startFocused = z2;
    }
}
