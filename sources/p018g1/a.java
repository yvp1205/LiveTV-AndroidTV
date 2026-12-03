package p018g1;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import io.flutter.plugin.platform.i;
import p012e1.d;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2943a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View.OnFocusChangeListener f2944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f2945c;

    public a(View.OnFocusChangeListener onFocusChangeListener, b bVar) {
        this.f2944b = onFocusChangeListener;
        this.f2945c = bVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        switch (this.f2943a) {
            case 0:
                b bVar = (b) this.f2945c;
                this.f2944b.onFocusChange(bVar, d.M(bVar, new A0.a(28)));
                break;
            default:
                i iVar = (i) this.f2945c;
                this.f2944b.onFocusChange(iVar, d.M(iVar, new A0.a(28)));
                break;
        }
    }

    public a(i iVar, View.OnFocusChangeListener onFocusChangeListener) {
        this.f2945c = iVar;
        this.f2944b = onFocusChangeListener;
    }
}
