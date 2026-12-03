package io.flutter.plugin.platform;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class A implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3127j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f3128k;

    public /* synthetic */ A(Object obj, int i2) {
        this.f3127j = i2;
        this.f3128k = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3127j) {
            case 0:
                N0.i iVar = (N0.i) this.f3128k;
                ((View) iVar.f1622b).postDelayed((m) iVar.f1623c, 128L);
                break;
            default:
                B b2 = (B) this.f3128k;
                b2.f3129a.getViewTreeObserver().removeOnDrawListener(b2);
                break;
        }
    }
}
