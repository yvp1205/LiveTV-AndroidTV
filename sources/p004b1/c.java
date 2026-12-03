package p004b1;

import B.k;
import C.d;
import C.p;
import H.C0017m;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.j;
import io.flutter.plugin.platform.q;
import io.flutter.plugin.platform.r;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import p028k1.l;
import p028k1.n;
import p031l1.f;
import p031l1.m;
import p033m1.a;
import t1.b;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static long f2765y = 1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final HashMap f2766z = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FlutterJNI f2767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f2768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c1.b f2769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0.b f2770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f2771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f2772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0017m f2773g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p012e1.b f2774h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p028k1.a f2775i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p028k1.a f2776j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final l f2777k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d f2778l;
    public final p012e1.b m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p012e1.b f2779n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final n f2780o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p012e1.b f2781p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p028k1.b f2782q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final d f2783r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final r f2784s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final q f2785t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final d f2786u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final long f2788w;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final HashSet f2787v = new HashSet();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final a f2789x = new a(this);

    public c(Context context, FlutterJNI flutterJNI, r rVar, boolean z2, boolean z3) throws Exception {
        AssetManager assets;
        long j2 = f2765y;
        f2765y = 1 + j2;
        this.f2788w = j2;
        f2766z.put(Long.valueOf(j2), this);
        try {
            assets = context.createPackageContext(context.getPackageName(), 0).getAssets();
        } catch (PackageManager.NameNotFoundException unused) {
            assets = context.getAssets();
        }
        d dVarX = d.X();
        if (flutterJNI == null) {
            Object obj = dVarX.f276l;
            flutterJNI = new FlutterJNI();
        }
        this.f2767a = flutterJNI;
        c1.b bVar = new c1.b(flutterJNI, assets, this.f2788w);
        this.f2769c = bVar;
        flutterJNI.setPlatformMessageHandler(bVar.m);
        d.X().getClass();
        p pVar = new p();
        p012e1.b bVar2 = new p012e1.b(pVar, 2);
        p pVar2 = new p((f) bVar, "flutter/accessibility", (m) p031l1.r.f3667a);
        pVar.f338j = pVar2;
        pVar2.w(bVar2);
        pVar.f339k = flutterJNI;
        this.f2772f = pVar;
        new k(bVar);
        this.f2773g = new C0017m(bVar);
        d dVar = new d(bVar, 21);
        this.f2774h = new p012e1.b(bVar, 6);
        this.f2775i = new p028k1.a(bVar, 1);
        this.f2776j = new p028k1.a(bVar, 0);
        this.f2778l = new d(bVar, 22);
        d dVar2 = new d(bVar, context.getPackageManager());
        this.f2777k = new l(bVar, z3);
        this.m = new p012e1.b(bVar, 13);
        this.f2779n = new p012e1.b(bVar, 15);
        n nVar = new n(bVar);
        this.f2780o = nVar;
        this.f2781p = new p012e1.b(bVar, 17);
        this.f2782q = new p028k1.b(bVar);
        this.f2783r = new d(bVar, 27);
        a aVar = new a(context, dVar);
        this.f2771e = aVar;
        p015f1.c cVar = (p015f1.c) dVarX.f275k;
        if (!flutterJNI.isAttached()) {
            cVar.d(context.getApplicationContext());
            cVar.a(context, null);
        }
        q qVar = new q();
        qVar.f3178j = rVar.f3201j;
        qVar.f3181n = flutterJNI;
        rVar.f3204n = flutterJNI;
        flutterJNI.addEngineLifecycleListener(this.f2789x);
        flutterJNI.setPlatformViewsController(rVar);
        flutterJNI.setPlatformViewsController2(qVar);
        flutterJNI.setLocalizationPlugin(aVar);
        dVarX.getClass();
        flutterJNI.setDeferredComponentManager(null);
        flutterJNI.setSettingsChannel(nVar);
        if (!flutterJNI.isAttached()) {
            flutterJNI.attachToNative();
            if (!flutterJNI.isAttached()) {
                throw new RuntimeException("FlutterEngine failed to attach to its native Object reference.");
            }
        }
        this.f2768b = new j(flutterJNI);
        this.f2784s = rVar;
        this.f2785t = qVar;
        d dVar3 = new d(19, (char) 0);
        dVar3.f275k = rVar;
        dVar3.f276l = qVar;
        this.f2786u = dVar3;
        C0.b bVar3 = new C0.b(context.getApplicationContext(), this, cVar);
        this.f2770d = bVar3;
        aVar.b(context.getResources().getConfiguration());
        if (z2) {
            Objects.requireNonNull(cVar.f2928e);
            p012e1.d.B(this);
        }
        p012e1.d.e(context, this);
        bVar3.a(new p039o1.a(dVar2));
    }
}
