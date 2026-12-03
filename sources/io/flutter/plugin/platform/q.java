package io.flutter.plugin.platform;

import android.util.SparseArray;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.SurfaceView;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.ArrayList;
import java.util.HashSet;
import p001a1.AbstractActivityC0114e;
import p001a1.C0110a;

/* JADX INFO: loaded from: classes.dex */
public final class q implements j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public n f3178j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C0110a f3179k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AbstractActivityC0114e f3180l;
    public p001a1.r m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public io.flutter.plugin.editing.m f3182o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C.d f3183p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C.d f3187t;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public FlutterJNI f3181n = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Surface f3190w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public SurfaceControl f3191x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final HashSet f3192y = new HashSet();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final n f3193z = new n(this, 3);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0117a f3184q = new C0117a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final SparseArray f3185r = new SparseArray();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final SparseArray f3186s = new SparseArray();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList f3188u = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ArrayList f3189v = new ArrayList();

    public q() {
        if (C.d.f273n == null) {
            C.d.f273n = new C.d(16, (byte) 0);
        }
        this.f3187t = C.d.f273n;
    }

    @Override // io.flutter.plugin.platform.j
    public final void C() {
        this.f3184q.f3142a = null;
    }

    public final boolean a(int i2) {
        g gVar = (g) this.f3185r.get(i2);
        if (gVar == null) {
            return false;
        }
        SparseArray sparseArray = this.f3186s;
        if (sparseArray.get(i2) != null) {
            return true;
        }
        SurfaceView surfaceView = ((r1.a) gVar).f4644a;
        if (surfaceView == null) {
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        if (surfaceView.getParent() != null) {
            throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
        }
        AbstractActivityC0114e abstractActivityC0114e = this.f3180l;
        p018g1.b bVar = new p018g1.b(abstractActivityC0114e, abstractActivityC0114e.getResources().getDisplayMetrics().density, this.f3179k);
        bVar.setOnDescendantFocusChangeListener(new k(this, i2, 1));
        sparseArray.put(i2, bVar);
        surfaceView.setImportantForAccessibility(4);
        bVar.addView(surfaceView);
        this.m.addView(bVar);
        return true;
    }

    @Override // io.flutter.plugin.platform.j
    public final void i(io.flutter.view.n nVar) {
        this.f3184q.f3142a = nVar;
    }

    @Override // io.flutter.plugin.platform.j
    public final boolean n(int i2) {
        return false;
    }

    @Override // io.flutter.plugin.platform.j
    public final SurfaceView t(int i2) {
        g gVar = (g) this.f3185r.get(i2);
        if (gVar == null) {
            return null;
        }
        return ((r1.a) gVar).f4644a;
    }
}
