package p029l;

import android.view.View;
import android.view.Window;
import p012e1.d;

/* JADX INFO: loaded from: classes.dex */
public class r extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Window f3527a;

    public r(Window window) {
        this.f3527a = window;
    }

    @Override // p012e1.d
    public final void F(boolean z2) {
        Window window = this.f3527a;
        if (!z2) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
        } else {
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 8192);
        }
    }
}
