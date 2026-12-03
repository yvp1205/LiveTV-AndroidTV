package io.flutter.plugin.platform;

import android.view.MotionEvent;

/* JADX INFO: renamed from: io.flutter.plugin.platform.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0120d extends p001a1.j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0117a f3149h;

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        C0117a c0117a = this.f3149h;
        if (c0117a != null) {
            io.flutter.view.n nVar = c0117a.f3142a;
            if (nVar == null ? false : nVar.f(motionEvent, true)) {
                return true;
            }
        }
        return super.onHoverEvent(motionEvent);
    }
}
