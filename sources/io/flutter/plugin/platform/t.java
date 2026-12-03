package io.flutter.plugin.platform;

import android.content.Context;
import android.view.SurfaceView;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class t extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0117a f3219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f3220b;

    public t(Context context, C0117a c0117a, SurfaceView surfaceView) {
        super(context);
        this.f3219a = c0117a;
        this.f3220b = surfaceView;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        io.flutter.view.n nVar = this.f3219a.f3142a;
        if (nVar == null) {
            return false;
        }
        return nVar.a(this.f3220b, view, accessibilityEvent);
    }
}
