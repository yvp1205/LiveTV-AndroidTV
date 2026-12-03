package p001a1;

import C.d;
import C0.b;
import E.C0004d;
import H.C0017m;
import H.p;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import c1.a;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.platform.q;
import io.flutter.plugin.platform.r;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p004b1.c;
import p004b1.g;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractActivityC0114e f2589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f2590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f2591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0004d f2592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p f2593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewTreeObserverOnPreDrawListenerC0116g f2594f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2595g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2596h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2598j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f2599k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0115f f2600l = new C0115f(this, 0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2597i = false;

    public i(AbstractActivityC0114e abstractActivityC0114e) {
        this.f2589a = abstractActivityC0114e;
    }

    public final void a(g gVar) {
        String strB = this.f2589a.b();
        if (strB == null || strB.isEmpty()) {
            strB = (String) ((p015f1.c) d.X().f275k).f2928e.f338j;
        }
        a aVar = new a(strB, this.f2589a.e());
        String strF = this.f2589a.f();
        if (strF == null) {
            AbstractActivityC0114e abstractActivityC0114e = this.f2589a;
            abstractActivityC0114e.getClass();
            strF = d(abstractActivityC0114e.getIntent());
            if (strF == null) {
                strF = "/";
            }
        }
        gVar.m = aVar;
        gVar.f2811n = strF;
        gVar.f2812o = (List) this.f2589a.getIntent().getSerializableExtra("dart_entrypoint_args");
    }

    public final void b() {
        if (this.f2589a.i()) {
            throw new AssertionError("The internal FlutterEngine created by " + this.f2589a + " has been attached to by another activity. To persist a FlutterEngine beyond the ownership of this activity, explicitly create a FlutterEngine");
        }
        AbstractActivityC0114e abstractActivityC0114e = this.f2589a;
        abstractActivityC0114e.getClass();
        Log.w("FlutterActivity", "FlutterActivity " + abstractActivityC0114e + " connection to the engine " + abstractActivityC0114e.f2582b.f2590b + " evicted by another attaching activity");
        i iVar = abstractActivityC0114e.f2582b;
        if (iVar != null) {
            iVar.e();
            abstractActivityC0114e.f2582b.f();
        }
    }

    public final void c() {
        if (this.f2589a == null) {
            throw new IllegalStateException("Cannot execute method on a destroyed FlutterActivityAndFragmentDelegate.");
        }
    }

    public final String d(Intent intent) {
        boolean z2;
        Uri data;
        AbstractActivityC0114e abstractActivityC0114e = this.f2589a;
        abstractActivityC0114e.getClass();
        try {
            Bundle bundleG = abstractActivityC0114e.g();
            z2 = (bundleG == null || !bundleG.containsKey("flutter_deeplinking_enabled")) ? true : bundleG.getBoolean("flutter_deeplinking_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            z2 = false;
        }
        if (!z2 || (data = intent.getData()) == null) {
            return null;
        }
        return data.toString();
    }

    public final void e() {
        c();
        if (this.f2594f != null) {
            this.f2591c.getViewTreeObserver().removeOnPreDrawListener(this.f2594f);
            this.f2594f = null;
        }
        r rVar = this.f2591c;
        if (rVar != null) {
            rVar.a();
            r rVar2 = this.f2591c;
            rVar2.f2634g.remove(this.f2600l);
        }
    }

    public final void f() {
        if (this.f2598j) {
            c();
            this.f2589a.getClass();
            this.f2589a.getClass();
            AbstractActivityC0114e abstractActivityC0114e = this.f2589a;
            abstractActivityC0114e.getClass();
            if (abstractActivityC0114e.isChangingConfigurations()) {
                b bVar = this.f2590b.f2770d;
                if (bVar.f()) {
                    t1.a.b("FlutterEngineConnectionRegistry#detachFromActivityForConfigChanges");
                    try {
                        bVar.f395a = true;
                        Iterator it = ((HashMap) bVar.f400f).values().iterator();
                        while (it.hasNext()) {
                            ((p024i1.a) it.next()).onDetachedFromActivityForConfigChanges();
                        }
                        bVar.d();
                        Trace.endSection();
                    } catch (Throwable th) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } else {
                    Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
                }
            } else {
                this.f2590b.f2770d.c();
            }
            C0004d c0004d = this.f2592d;
            if (c0004d != null) {
                ((d) c0004d.m).f276l = null;
                this.f2592d = null;
            }
            p pVar = this.f2593e;
            if (pVar != null) {
                ((p012e1.b) pVar.f804l).f2888k = null;
                pVar.f803k = null;
                this.f2593e = null;
            }
            this.f2589a.getClass();
            c cVar = this.f2590b;
            if (cVar != null) {
                C0017m c0017m = cVar.f2773g;
                c0017m.e(1, c0017m.f792c);
            }
            if (this.f2589a.i()) {
                c cVar2 = this.f2590b;
                FlutterJNI flutterJNI = cVar2.f2767a;
                Iterator it2 = cVar2.f2787v.iterator();
                while (it2.hasNext()) {
                    ((p004b1.b) it2.next()).a();
                }
                b bVar2 = cVar2.f2770d;
                bVar2.e();
                HashMap map = (HashMap) bVar2.f396b;
                for (Class cls : new HashSet(map.keySet())) {
                    p021h1.b bVar3 = (p021h1.b) map.get(cls);
                    if (bVar3 != null) {
                        t1.a.b("FlutterEngineConnectionRegistry#remove ".concat(cls.getSimpleName()));
                        try {
                            if (bVar3 instanceof p024i1.a) {
                                if (bVar2.f()) {
                                    ((p024i1.a) bVar3).onDetachedFromActivity();
                                }
                                ((HashMap) bVar2.f400f).remove(cls);
                            }
                            bVar3.onDetachedFromEngine((p021h1.a) bVar2.f399e);
                            map.remove(cls);
                            Trace.endSection();
                        } catch (Throwable th3) {
                            try {
                                Trace.endSection();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    }
                }
                map.clear();
                r rVar = cVar2.f2784s;
                SparseArray sparseArray = rVar.f3211u;
                while (sparseArray.size() > 0) {
                    rVar.f3200F.I(sparseArray.keyAt(0));
                }
                q qVar = cVar2.f2785t;
                SparseArray sparseArray2 = qVar.f3185r;
                while (sparseArray2.size() > 0) {
                    qVar.f3193z.I(sparseArray2.keyAt(0));
                }
                cVar2.f2769c.f2825j.setPlatformMessageHandler(null);
                flutterJNI.removeEngineLifecycleListener(cVar2.f2789x);
                flutterJNI.setDeferredComponentManager(null);
                flutterJNI.detachFromNativeAndReleaseResources();
                d.X().getClass();
                c.f2766z.remove(Long.valueOf(cVar2.f2788w));
                if (this.f2589a.d() != null) {
                    if (p004b1.i.f2815c == null) {
                        p004b1.i.f2815c = new p004b1.i(1);
                    }
                    p004b1.i iVar = p004b1.i.f2815c;
                    iVar.f2816a.remove(this.f2589a.d());
                }
                this.f2590b = null;
            }
            this.f2598j = false;
        }
    }
}
