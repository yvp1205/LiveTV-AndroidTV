package io.flutter.plugin.platform;

import android.content.Context;
import android.hardware.display.VirtualDisplay;
import android.view.SurfaceView;
import p001a1.AbstractActivityC0114e;

/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final z f3131i = new z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SingleViewPresentation f3132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f3133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0117a f3134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f3137f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f3138g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public VirtualDisplay f3139h;

    public C(AbstractActivityC0114e abstractActivityC0114e, C0117a c0117a, VirtualDisplay virtualDisplay, r1.a aVar, h hVar, l lVar, int i2) {
        this.f3133b = abstractActivityC0114e;
        this.f3134c = c0117a;
        this.f3137f = hVar;
        this.f3138g = lVar;
        this.f3136e = i2;
        this.f3139h = virtualDisplay;
        this.f3135d = abstractActivityC0114e.getResources().getDisplayMetrics().densityDpi;
        SingleViewPresentation singleViewPresentation = new SingleViewPresentation(abstractActivityC0114e, this.f3139h.getDisplay(), aVar, c0117a, i2, lVar);
        this.f3132a = singleViewPresentation;
        singleViewPresentation.show();
    }

    public final SurfaceView a() {
        SingleViewPresentation singleViewPresentation = this.f3132a;
        if (singleViewPresentation == null) {
            return null;
        }
        return ((r1.a) singleViewPresentation.getView()).f4644a;
    }
}
