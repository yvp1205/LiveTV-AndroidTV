package p001a1;

import android.util.Log;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import p004b1.c;
import p028k1.a;

/* JADX INFO: renamed from: a1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0113d implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0114e f2579a;

    public C0113d(AbstractActivityC0114e abstractActivityC0114e) {
        this.f2579a = abstractActivityC0114e;
    }

    public final void onBackCancelled() {
        AbstractActivityC0114e abstractActivityC0114e = this.f2579a;
        if (abstractActivityC0114e.k("cancelBackGesture")) {
            i iVar = abstractActivityC0114e.f2582b;
            iVar.c();
            c cVar = iVar.f2590b;
            if (cVar != null) {
                cVar.f2776j.f3426a.a("cancelBackGesture", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked cancelBackGesture() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    public final void onBackInvoked() {
        AbstractActivityC0114e abstractActivityC0114e = this.f2579a;
        if (abstractActivityC0114e.k("commitBackGesture")) {
            i iVar = abstractActivityC0114e.f2582b;
            iVar.c();
            c cVar = iVar.f2590b;
            if (cVar != null) {
                cVar.f2776j.f3426a.a("commitBackGesture", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked commitBackGesture() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    public final void onBackProgressed(BackEvent backEvent) {
        AbstractActivityC0114e abstractActivityC0114e = this.f2579a;
        if (abstractActivityC0114e.k("updateBackGestureProgress")) {
            i iVar = abstractActivityC0114e.f2582b;
            iVar.c();
            c cVar = iVar.f2590b;
            if (cVar != null) {
                cVar.f2776j.f3426a.a("updateBackGestureProgress", a.a(backEvent), null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked updateBackGestureProgress() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        AbstractActivityC0114e abstractActivityC0114e = this.f2579a;
        if (abstractActivityC0114e.k("startBackGesture")) {
            i iVar = abstractActivityC0114e.f2582b;
            iVar.c();
            c cVar = iVar.f2590b;
            if (cVar != null) {
                cVar.f2776j.f3426a.a("startBackGesture", a.a(backEvent), null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked startBackGesture() before FlutterFragment was attached to an Activity.");
            }
        }
    }
}
