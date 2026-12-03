package io.flutter.plugin.platform;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class B implements ViewTreeObserver.OnDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f3129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public A f3130b;

    public B(View view, A a2) {
        this.f3129a = view;
        this.f3130b = a2;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        A a2 = this.f3130b;
        if (a2 == null) {
            return;
        }
        a2.run();
        this.f3130b = null;
        this.f3129a.post(new A(this, 1));
    }
}
