package io.flutter.view;

import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public final class v extends B.k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f3380k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v(int i2) {
        super(26);
        this.f3380k = i2;
    }

    @Override // B.k
    public final void A(AccessibilityNodeInfo accessibilityNodeInfo, m mVar) {
        float f2;
        float f3;
        switch (this.f3380k) {
            case 0:
                accessibilityNodeInfo.setClassName("android.widget.Spinner");
                accessibilityNodeInfo.setCanOpenPopup(true);
                break;
            case 1:
                accessibilityNodeInfo.setClassName("android.widget.Spinner");
                accessibilityNodeInfo.setCanOpenPopup(true);
                break;
            default:
                accessibilityNodeInfo.setClassName("android.widget.ProgressBar");
                if (mVar.f3330r != null) {
                    String str = mVar.f3286C;
                    if (str != null) {
                        try {
                            f2 = Float.parseFloat(str);
                        } catch (NumberFormatException unused) {
                            f2 = Float.NEGATIVE_INFINITY;
                        }
                    } else {
                        f2 = Float.NEGATIVE_INFINITY;
                    }
                    String str2 = mVar.f3287D;
                    if (str2 != null) {
                        try {
                            f3 = Float.parseFloat(str2);
                        } catch (NumberFormatException unused2) {
                            f3 = Float.POSITIVE_INFINITY;
                        }
                    } else {
                        f3 = Float.POSITIVE_INFINITY;
                    }
                    try {
                        accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, f2, f3, Float.parseFloat(mVar.f3330r)));
                        break;
                    } catch (NumberFormatException unused3) {
                        if (Build.VERSION.SDK_INT >= 36) {
                            accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(3, 0.0f, 0.0f, 0.0f));
                            return;
                        }
                        accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, 0.0f, 0.0f, 0.0f));
                    }
                }
                break;
        }
    }
}
