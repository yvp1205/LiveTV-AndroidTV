package C0;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import io.flutter.plugin.platform.q;
import io.flutter.plugin.platform.r;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;
import p001a1.AbstractActivityC0114e;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Serializable f400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f402h;

    public b(Context context, p004b1.c cVar, p015f1.c cVar2) {
        this.f396b = new HashMap();
        this.f400f = new HashMap();
        this.f395a = false;
        new HashMap();
        new HashMap();
        new HashMap();
        this.f397c = cVar;
        this.f398d = cVar2;
        this.f399e = new p021h1.a(context, cVar, cVar.f2769c, cVar.f2768b, cVar.f2784s.f3201j);
    }

    public void a(p021h1.b bVar) {
        HashMap map = (HashMap) this.f396b;
        t1.a.b("FlutterEngineConnectionRegistry#add ".concat(bVar.getClass().getSimpleName()));
        try {
            if (map.containsKey(bVar.getClass())) {
                Log.w("FlutterEngineCxnRegstry", "Attempted to register plugin (" + bVar + ") but it was already registered with this FlutterEngine (" + ((p004b1.c) this.f397c) + ").");
                Trace.endSection();
                return;
            }
            bVar.toString();
            map.put(bVar.getClass(), bVar);
            bVar.onAttachedToEngine((p021h1.a) this.f399e);
            if (bVar instanceof p024i1.a) {
                p024i1.a aVar = (p024i1.a) bVar;
                ((HashMap) this.f400f).put(bVar.getClass(), aVar);
                if (f()) {
                    aVar.onAttachedToActivity((E.l) this.f402h);
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void b(AbstractActivityC0114e abstractActivityC0114e, androidx.lifecycle.j jVar) {
        this.f402h = new E.l(abstractActivityC0114e, jVar);
        Intent intent = abstractActivityC0114e.getIntent();
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("enable-software-rendering", false) : false;
        if (booleanExtra) {
            String str = p004b1.e.f2800h.f2791b;
        } else {
            booleanExtra = ((p015f1.c) this.f398d).f2924a;
        }
        p004b1.c cVar = (p004b1.c) this.f397c;
        cVar.f2784s.f3199E = booleanExtra;
        C.d dVar = cVar.f2786u;
        io.flutter.embedding.engine.renderer.j jVar2 = cVar.f2768b;
        c1.b bVar = cVar.f2769c;
        r rVar = (r) dVar.f275k;
        if (rVar.f3203l != null) {
            throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
        }
        rVar.f3203l = abstractActivityC0114e;
        rVar.f3205o = jVar2;
        rVar.f3207q = new C.d(bVar, 24);
        q qVar = (q) dVar.f276l;
        if (qVar.f3180l != null) {
            throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
        }
        qVar.f3180l = abstractActivityC0114e;
        C.d dVar2 = new C.d(bVar, 23);
        qVar.f3183p = dVar2;
        dVar2.f276l = qVar.f3193z;
        rVar.f3207q.f276l = dVar;
        for (p024i1.a aVar : ((HashMap) this.f400f).values()) {
            if (this.f395a) {
                aVar.onReattachedToActivityForConfigChanges((E.l) this.f402h);
            } else {
                aVar.onAttachedToActivity((E.l) this.f402h);
            }
        }
        this.f395a = false;
    }

    public void c() {
        if (!f()) {
            Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
            return;
        }
        t1.a.b("FlutterEngineConnectionRegistry#detachFromActivity");
        try {
            Iterator it = ((HashMap) this.f400f).values().iterator();
            while (it.hasNext()) {
                ((p024i1.a) it.next()).onDetachedFromActivity();
            }
            d();
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void d() {
        p004b1.c cVar = (p004b1.c) this.f397c;
        r rVar = cVar.f2784s;
        C.d dVar = rVar.f3207q;
        if (dVar != null) {
            dVar.f276l = null;
        }
        rVar.c();
        rVar.f3207q = null;
        rVar.f3203l = null;
        rVar.f3205o = null;
        q qVar = cVar.f2785t;
        C.d dVar2 = qVar.f3183p;
        if (dVar2 != null) {
            dVar2.f276l = null;
        }
        Surface surface = qVar.f3190w;
        if (surface != null) {
            surface.release();
            qVar.f3190w = null;
            qVar.f3191x = null;
        }
        qVar.f3183p = null;
        qVar.f3180l = null;
        this.f401g = null;
        this.f402h = null;
    }

    public void e() {
        if (f()) {
            c();
        }
    }

    public boolean f() {
        return ((p001a1.i) this.f401g) != null;
    }

    public FileInputStream g(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e2) {
            String message = e2.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            ((e) this.f397c).t();
            return null;
        }
    }

    public void h(int i2, Serializable serializable) {
        ((Executor) this.f396b).execute(new a(this, i2, serializable, 0));
    }

    public b(AssetManager assetManager, Executor executor, e eVar, String str, File file) {
        this.f395a = false;
        this.f396b = executor;
        this.f397c = eVar;
        this.f401g = str;
        this.f400f = file;
        int i2 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i2 <= 34) {
            switch (i2) {
                case 24:
                case 25:
                    bArr = f.f412h;
                    break;
                case 26:
                    bArr = f.f411g;
                    break;
                case 27:
                    bArr = f.f410f;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = f.f409e;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = f.f408d;
                    break;
            }
        }
        this.f398d = bArr;
    }
}
