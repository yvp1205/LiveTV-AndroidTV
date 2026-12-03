package io.flutter.view;

import android.view.accessibility.AccessibilityManager;
import io.flutter.embedding.engine.FlutterJNI;

/* JADX INFO: loaded from: classes.dex */
public final class d implements AccessibilityManager.AccessibilityStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f3244a;

    public d(n nVar) {
        this.f3244a = nVar;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z2) {
        n nVar = this.f3244a;
        C.p pVar = nVar.f3343b;
        if (nVar.f3361u) {
            return;
        }
        if (z2) {
            ((FlutterJNI) pVar.f339k).setSemanticsEnabled(true);
        } else {
            nVar.k(false);
            ((FlutterJNI) pVar.f339k).setSemanticsEnabled(false);
        }
        A.c cVar = nVar.f3359s;
        if (cVar != null) {
            boolean zIsTouchExplorationEnabled = nVar.f3344c.isTouchExplorationEnabled();
            p001a1.r rVar = (p001a1.r) cVar.f1k;
            if (rVar.f2636i.f2768b.f3055a.getIsSoftwareRenderingEnabled()) {
                rVar.setWillNotDraw(false);
            } else {
                rVar.setWillNotDraw((z2 || zIsTouchExplorationEnabled) ? false : true);
            }
        }
    }
}
