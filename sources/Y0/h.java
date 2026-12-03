package Y0;

import E.l;
import android.app.Activity;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class h implements p021h1.b, f, p024i1.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public M.d f2522j;

    @Override // p024i1.a
    public final void onAttachedToActivity(p024i1.b bVar) {
        Window window;
        E1.h.e(bVar, "binding");
        M.d dVar = this.f2522j;
        if (dVar != null) {
            Activity activity = (Activity) ((l) bVar).f522a;
            dVar.f1472b = activity;
            if (!dVar.f1471a || activity == null || (window = activity.getWindow()) == null) {
                return;
            }
            if (dVar.f1471a) {
                window.addFlags(128);
            } else {
                window.clearFlags(128);
            }
        }
    }

    @Override // p021h1.b
    public final void onAttachedToEngine(p021h1.a aVar) {
        E1.h.e(aVar, "flutterPluginBinding");
        p031l1.f fVar = aVar.f2997c;
        E1.h.d(fVar, "getBinaryMessenger(...)");
        e.a(f.f2521h, fVar, this);
        this.f2522j = new M.d();
    }

    @Override // p024i1.a
    public final void onDetachedFromActivity() {
        M.d dVar = this.f2522j;
        if (dVar != null) {
            dVar.f1472b = null;
        }
    }

    @Override // p024i1.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // p021h1.b
    public final void onDetachedFromEngine(p021h1.a aVar) {
        E1.h.e(aVar, "binding");
        p031l1.f fVar = aVar.f2997c;
        E1.h.d(fVar, "getBinaryMessenger(...)");
        e.a(f.f2521h, fVar, null);
        this.f2522j = null;
    }

    @Override // p024i1.a
    public final void onReattachedToActivityForConfigChanges(p024i1.b bVar) {
        E1.h.e(bVar, "binding");
        onAttachedToActivity(bVar);
    }
}
