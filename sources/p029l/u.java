package p029l;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import p012e1.d;

/* JADX INFO: loaded from: classes.dex */
public final class u extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowInsetsController f3528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Window f3529b;

    public u(Window window) {
        this.f3528a = window.getInsetsController();
        this.f3529b = window;
    }

    @Override // p012e1.d
    public final void E(boolean z2) {
        Window window = this.f3529b;
        if (z2) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f3528a.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        this.f3528a.setSystemBarsAppearance(0, 16);
    }

    @Override // p012e1.d
    public final void F(boolean z2) {
        Window window = this.f3529b;
        if (z2) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f3528a.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        this.f3528a.setSystemBarsAppearance(0, 8);
    }
}
