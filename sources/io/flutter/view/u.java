package io.flutter.view;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public final class u extends B.k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f3379k;

    public u(String str) {
        super(26);
        this.f3379k = str;
    }

    @Override // B.k
    public final void A(AccessibilityNodeInfo accessibilityNodeInfo, m mVar) {
        accessibilityNodeInfo.setClassName(this.f3379k);
    }
}
