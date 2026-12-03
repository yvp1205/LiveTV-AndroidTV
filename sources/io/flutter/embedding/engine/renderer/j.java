package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$ImageTextureEntry;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.flutter.view.y;
import io.flutter.view.z;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import p001a1.C0115f;
import p052v.D;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FlutterJNI f3055a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Surface f3057c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0115f f3062h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicLong f3056b = new AtomicLong(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3058d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f3059e = new Handler();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f3060f = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f3061g = new ArrayList();

    public j(FlutterJNI flutterJNI) {
        C0115f c0115f = new C0115f(this, 3);
        this.f3062h = c0115f;
        this.f3055a = flutterJNI;
        flutterJNI.addIsDisplayingFlutterUiListener(c0115f);
    }

    public final void a(k kVar) {
        this.f3055a.addIsDisplayingFlutterUiListener(kVar);
        if (this.f3058d) {
            kVar.b();
        }
    }

    public final void b(y yVar) {
        HashSet hashSet = this.f3060f;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((y) ((WeakReference) it.next()).get()) == null) {
                it.remove();
            }
        }
        hashSet.add(new WeakReference(yVar));
    }

    public final TextureRegistry$ImageTextureEntry c() {
        FlutterRenderer$ImageTextureRegistryEntry flutterRenderer$ImageTextureRegistryEntry = new FlutterRenderer$ImageTextureRegistryEntry(this, this.f3056b.getAndIncrement());
        flutterRenderer$ImageTextureRegistryEntry.id();
        this.f3055a.registerImageTexture(flutterRenderer$ImageTextureRegistryEntry.id(), flutterRenderer$ImageTextureRegistryEntry, false);
        return flutterRenderer$ImageTextureRegistryEntry;
    }

    public final TextureRegistry$SurfaceProducer d(int i2) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 29 || (i3 <= 29 && "HUAWEI".equalsIgnoreCase(Build.MANUFACTURER))) {
            g gVarE = e();
            return new n(gVarE.f3023a, this.f3059e, this.f3055a, gVarE);
        }
        long andIncrement = this.f3056b.getAndIncrement();
        FlutterRenderer$ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer = new FlutterRenderer$ImageReaderSurfaceProducer(this, andIncrement);
        boolean z2 = i2 == 2;
        this.f3055a.registerImageTexture(andIncrement, flutterRenderer$ImageReaderSurfaceProducer, z2);
        if (z2) {
            b(flutterRenderer$ImageReaderSurfaceProducer);
        }
        this.f3061g.add(flutterRenderer$ImageReaderSurfaceProducer);
        return flutterRenderer$ImageReaderSurfaceProducer;
    }

    public final g e() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        long andIncrement = this.f3056b.getAndIncrement();
        surfaceTexture.detachFromGLContext();
        g gVar = new g(this, andIncrement, surfaceTexture);
        this.f3055a.registerTexture(gVar.f3023a, gVar.f3024b);
        b(gVar);
        return gVar;
    }

    public final void f(int i2) {
        Iterator it = this.f3060f.iterator();
        while (it.hasNext()) {
            y yVar = (y) ((WeakReference) it.next()).get();
            if (yVar != null) {
                yVar.onTrimMemory(i2);
            } else {
                it.remove();
            }
        }
    }

    public final void g(k kVar) {
        this.f3055a.removeIsDisplayingFlutterUiListener(kVar);
    }

    public final void h(y yVar) {
        HashSet<WeakReference> hashSet = this.f3060f;
        for (WeakReference weakReference : hashSet) {
            if (weakReference.get() == yVar) {
                hashSet.remove(weakReference);
                return;
            }
        }
    }

    public final void i() {
        ArrayList arrayList = this.f3061g;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            FlutterRenderer$ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer = (FlutterRenderer$ImageReaderSurfaceProducer) obj;
            z zVar = flutterRenderer$ImageReaderSurfaceProducer.callback;
            if (zVar != null && flutterRenderer$ImageReaderSurfaceProducer.notifiedDestroy) {
                flutterRenderer$ImageReaderSurfaceProducer.notifiedDestroy = false;
                s1.b bVar = (s1.b) zVar;
                if (bVar.f4770e) {
                    ((D) bVar.f4479d).y(bVar.f4477b.getSurface());
                    bVar.f4770e = false;
                }
            }
        }
    }

    public final void j() {
        if (this.f3057c != null) {
            this.f3055a.onSurfaceDestroyed();
            if (this.f3058d) {
                this.f3062h.a();
            }
            this.f3058d = false;
            this.f3057c = null;
        }
    }
}
