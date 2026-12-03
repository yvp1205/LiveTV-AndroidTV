package Y0;

import B.z;
import C.p;
import android.app.Activity;
import android.util.Log;
import android.view.Window;
import java.util.List;
import p031l1.m;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ e f2519a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u1.e f2520b = new u1.e(new c());

    public static void a(e eVar, p031l1.f fVar, final h hVar) {
        eVar.getClass();
        E1.h.e(fVar, "binaryMessenger");
        String strConcat = "".length() > 0 ? ".".concat("") : "";
        String strI = z.i("dev.flutter.pigeon.wakelock_plus_platform_interface.WakelockPlusApi.toggle", strConcat);
        u1.e eVar2 = f2520b;
        p pVar = new p(fVar, strI, (m) eVar2.a());
        if (hVar != null) {
            final int i2 = 0;
            pVar.w(new p031l1.b() { // from class: Y0.d
                @Override // p031l1.b
                public final void b(Object obj, C.d dVar) {
                    List listP;
                    Window window;
                    List listP2;
                    switch (i2) {
                        case 0:
                            f fVar2 = hVar;
                            E1.h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            E1.h.c(obj2, "null cannot be cast to non-null type dev.fluttercommunity.plus.wakelock.ToggleMessage");
                            b bVar = (b) obj2;
                            try {
                                h hVar2 = (h) fVar2;
                                hVar2.getClass();
                                M.d dVar2 = hVar2.f2522j;
                                E1.h.b(dVar2);
                                Boolean bool = bVar.f2516a;
                                E1.h.b(bool);
                                dVar2.f1471a = bool.booleanValue();
                                Activity activity = (Activity) dVar2.f1472b;
                                if (activity != null && (window = activity.getWindow()) != null) {
                                    if (dVar2.f1471a) {
                                        window.addFlags(128);
                                    } else {
                                        window.clearFlags(128);
                                    }
                                }
                                listP = p012e1.d.q(null);
                            } catch (Throwable th) {
                                listP = v1.f.P(th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
                            }
                            dVar.J(listP);
                            break;
                        default:
                            try {
                                M.d dVar3 = ((h) hVar).f2522j;
                                E1.h.b(dVar3);
                                listP2 = p012e1.d.q(new a(Boolean.valueOf(dVar3.f1471a)));
                            } catch (Throwable th2) {
                                listP2 = v1.f.P(th2.getClass().getSimpleName(), th2.toString(), "Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2));
                            }
                            dVar.J(listP2);
                            break;
                    }
                }
            });
        } else {
            pVar.w(null);
        }
        p pVar2 = new p(fVar, z.i("dev.flutter.pigeon.wakelock_plus_platform_interface.WakelockPlusApi.isEnabled", strConcat), (m) eVar2.a());
        if (hVar == null) {
            pVar2.w(null);
        } else {
            final int i3 = 1;
            pVar2.w(new p031l1.b() { // from class: Y0.d
                @Override // p031l1.b
                public final void b(Object obj, C.d dVar) {
                    List listP;
                    Window window;
                    List listP2;
                    switch (i3) {
                        case 0:
                            f fVar2 = hVar;
                            E1.h.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            E1.h.c(obj2, "null cannot be cast to non-null type dev.fluttercommunity.plus.wakelock.ToggleMessage");
                            b bVar = (b) obj2;
                            try {
                                h hVar2 = (h) fVar2;
                                hVar2.getClass();
                                M.d dVar2 = hVar2.f2522j;
                                E1.h.b(dVar2);
                                Boolean bool = bVar.f2516a;
                                E1.h.b(bool);
                                dVar2.f1471a = bool.booleanValue();
                                Activity activity = (Activity) dVar2.f1472b;
                                if (activity != null && (window = activity.getWindow()) != null) {
                                    if (dVar2.f1471a) {
                                        window.addFlags(128);
                                    } else {
                                        window.clearFlags(128);
                                    }
                                }
                                listP = p012e1.d.q(null);
                            } catch (Throwable th) {
                                listP = v1.f.P(th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
                            }
                            dVar.J(listP);
                            break;
                        default:
                            try {
                                M.d dVar3 = ((h) hVar).f2522j;
                                E1.h.b(dVar3);
                                listP2 = p012e1.d.q(new a(Boolean.valueOf(dVar3.f1471a)));
                            } catch (Throwable th2) {
                                listP2 = v1.f.P(th2.getClass().getSimpleName(), th2.toString(), "Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2));
                            }
                            dVar.J(listP2);
                            break;
                    }
                }
            });
        }
    }
}
