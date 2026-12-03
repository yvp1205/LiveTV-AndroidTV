package io.flutter.plugin.platform;

import E.C0004d;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class f implements View.OnSystemUiVisibilityChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f3153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0004d f3154b;

    public f(C0004d c0004d, View view) {
        this.f3154b = c0004d;
        this.f3153a = view;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public final void onSystemUiVisibilityChange(int i2) {
        this.f3153a.post(new e(i2, 0, this));
    }
}
