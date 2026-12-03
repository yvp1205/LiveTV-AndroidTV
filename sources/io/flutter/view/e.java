package io.flutter.view;

import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: classes.dex */
public final class e implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccessibilityManager f3245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f3246b;

    public e(n nVar, AccessibilityManager accessibilityManager) {
        this.f3246b = nVar;
        this.f3245a = accessibilityManager;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z2) {
        n nVar = this.f3246b;
        if (nVar.f3361u) {
            return;
        }
        boolean z3 = false;
        if (!z2) {
            nVar.k(false);
            m mVar = nVar.f3356p;
            if (mVar != null) {
                nVar.h(mVar.f3310b, 256);
                nVar.f3356p = null;
            }
        }
        A.c cVar = nVar.f3359s;
        if (cVar != null) {
            boolean zIsEnabled = this.f3245a.isEnabled();
            p001a1.r rVar = (p001a1.r) cVar.f1k;
            if (rVar.f2636i.f2768b.f3055a.getIsSoftwareRenderingEnabled()) {
                rVar.setWillNotDraw(false);
                return;
            }
            if (!zIsEnabled && !z2) {
                z3 = true;
            }
            rVar.setWillNotDraw(z3);
        }
    }
}
