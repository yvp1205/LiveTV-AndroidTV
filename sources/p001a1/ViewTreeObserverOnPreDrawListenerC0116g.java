package p001a1;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: a1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0116g implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f2587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f2588b;

    public ViewTreeObserverOnPreDrawListenerC0116g(i iVar, r rVar) {
        this.f2588b = iVar;
        this.f2587a = rVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        i iVar = this.f2588b;
        if (iVar.f2596h && iVar.f2594f != null) {
            this.f2587a.getViewTreeObserver().removeOnPreDrawListener(this);
            iVar.f2594f = null;
        }
        return iVar.f2596h;
    }
}
