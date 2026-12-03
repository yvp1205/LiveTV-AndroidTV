package p001a1;

import C0.b;
import E.C0004d;
import E.l;
import H.C0017m;
import H.p;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.provider.Settings;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.view.textservice.TextServicesManager;
import android.window.OnBackInvokedCallback;
import androidx.lifecycle.i;
import androidx.lifecycle.j;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.editing.m;
import io.flutter.plugin.platform.C;
import io.flutter.plugin.platform.q;
import io.flutter.plugin.platform.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p004b1.c;
import p004b1.d;
import p004b1.e;
import p004b1.g;
import p004b1.h;
import p028k1.k;
import p031l1.n;
import t1.a;

/* JADX INFO: renamed from: a1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC0114e extends Activity implements h, i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f2580e = View.generateViewId();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2581a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f2582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f2583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OnBackInvokedCallback f2584d;

    public AbstractActivityC0114e() {
        int i2 = Build.VERSION.SDK_INT;
        this.f2584d = i2 < 33 ? null : i2 >= 34 ? new C0113d(this) : new OnBackInvokedCallback() { // from class: a1.c
            public final void onBackInvoked() {
                this.f2578a.onBackPressed();
            }
        };
        this.f2583c = new j(this);
    }

    @Override // androidx.lifecycle.i
    public final j a() {
        return this.f2583c;
    }

    public final String b() {
        String dataString;
        if ((getApplicationInfo().flags & 2) == 0 || !"android.intent.action.RUN".equals(getIntent().getAction()) || (dataString = getIntent().getDataString()) == null) {
            return null;
        }
        return dataString;
    }

    public final int c() {
        if (!getIntent().hasExtra("background_mode")) {
            return 1;
        }
        String stringExtra = getIntent().getStringExtra("background_mode");
        if (stringExtra == null) {
            throw new NullPointerException("Name is null");
        }
        if (stringExtra.equals("opaque")) {
            return 1;
        }
        if (stringExtra.equals("transparent")) {
            return 2;
        }
        throw new IllegalArgumentException("No enum constant io.flutter.embedding.android.FlutterActivityLaunchConfigs.BackgroundMode.".concat(stringExtra));
    }

    public final String d() {
        return getIntent().getStringExtra("cached_engine_id");
    }

    public final String e() {
        if (getIntent().hasExtra("dart_entrypoint")) {
            return getIntent().getStringExtra("dart_entrypoint");
        }
        try {
            Bundle bundleG = g();
            String string = bundleG != null ? bundleG.getString("io.flutter.Entrypoint") : null;
            return string != null ? string : "main";
        } catch (PackageManager.NameNotFoundException unused) {
            return "main";
        }
    }

    public final String f() {
        if (getIntent().hasExtra("route")) {
            return getIntent().getStringExtra("route");
        }
        try {
            Bundle bundleG = g();
            if (bundleG != null) {
                return bundleG.getString("io.flutter.InitialRoute");
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final Bundle g() {
        return getPackageManager().getActivityInfo(getComponentName(), 128).metaData;
    }

    public final void h(boolean z2) {
        if (z2 && !this.f2581a) {
            if (Build.VERSION.SDK_INT >= 33) {
                getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.f2584d);
                this.f2581a = true;
                return;
            }
            return;
        }
        if (z2 || !this.f2581a || Build.VERSION.SDK_INT < 33) {
            return;
        }
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.f2584d);
        this.f2581a = false;
    }

    public final boolean i() {
        boolean booleanExtra = getIntent().getBooleanExtra("destroy_engine_with_activity", false);
        return (d() != null || this.f2582b.f2595g) ? booleanExtra : getIntent().getBooleanExtra("destroy_engine_with_activity", true);
    }

    public final boolean j() {
        if (getIntent().hasExtra("enable_state_restoration")) {
            return getIntent().getBooleanExtra("enable_state_restoration", false);
        }
        return d() == null;
    }

    public final boolean k(String str) {
        i iVar = this.f2582b;
        if (iVar == null) {
            Log.w("FlutterActivity", "FlutterActivity " + hashCode() + " " + str + " called after release.");
            return false;
        }
        if (iVar.f2598j) {
            return true;
        }
        Log.w("FlutterActivity", "FlutterActivity " + hashCode() + " " + str + " called after detach.");
        return false;
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        if (k("onActivityResult")) {
            i iVar = this.f2582b;
            iVar.c();
            if (iVar.f2590b == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onActivityResult() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            Objects.toString(intent);
            b bVar = iVar.f2590b.f2770d;
            if (!bVar.f()) {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onActivityResult, but no Activity was attached.");
                return;
            }
            a.b("FlutterEngineConnectionRegistry#onActivityResult");
            try {
                ((l) bVar.f402h).d(i2, i3, intent);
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
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        if (k("onBackPressed")) {
            i iVar = this.f2582b;
            iVar.c();
            c cVar = iVar.f2590b;
            if (cVar != null) {
                cVar.f2775i.f3426a.a("popRoute", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked onBackPressed() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:213:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:220:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:223:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:225:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:229:0x0621 A[LOOP:1: B:227:0x061b->B:229:0x0621, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:233:0x0636 A[LOOP:2: B:231:0x0630->B:233:0x0636, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:237:0x064b A[LOOP:3: B:235:0x0645->B:237:0x064b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:241:0x0666 A[LOOP:4: B:239:0x0660->B:241:0x0666, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:244:0x067a A[LOOP:5: B:242:0x0674->B:244:0x067a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:247:0x0692  */
    /* JADX WARN: Code duplicated, block: B:249:0x0696  */
    /* JADX WARN: Code duplicated, block: B:265:0x06f3  */
    /* JADX WARN: Type inference failed for: r11v1, types: [android.view.View, io.flutter.embedding.engine.renderer.m] */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        byte[] byteArray;
        io.flutter.embedding.engine.renderer.j jVar;
        boolean zIsEnabled;
        r rVar;
        SparseArray sparseArray;
        SparseArray sparseArray2;
        SparseArray sparseArray3;
        int i2;
        int i3;
        int i4;
        q qVar;
        SparseArray sparseArray4;
        SparseArray sparseArray5;
        int i5;
        Iterator it;
        boolean z2;
        int i6;
        try {
            Bundle bundleG = g();
            if (bundleG != null && (i6 = bundleG.getInt("io.flutter.embedding.android.NormalTheme", -1)) != -1) {
                setTheme(i6);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("FlutterActivity", "Could not read meta-data for FlutterActivity. Using the launch theme as normal theme.");
        }
        super.onCreate(bundle);
        if (bundle != null) {
            h(bundle.getBoolean("enableOnBackInvokedCallbackState"));
        }
        i iVar = new i(this);
        this.f2582b = iVar;
        iVar.c();
        if (iVar.f2590b == null) {
            String strD = iVar.f2589a.d();
            if (strD != null) {
                if (p004b1.i.f2815c == null) {
                    p004b1.i.f2815c = new p004b1.i(1);
                }
                c cVar = (c) p004b1.i.f2815c.f2816a.get(strD);
                iVar.f2590b = cVar;
                iVar.f2595g = true;
                if (cVar == null) {
                    throw new IllegalStateException("The requested cached FlutterEngine did not exist in the FlutterEngineCache: '" + strD + "'");
                }
            } else {
                iVar.f2589a.getClass();
                iVar.f2590b = null;
                String stringExtra = iVar.f2589a.getIntent().getStringExtra("cached_engine_group_id");
                if (stringExtra != null) {
                    if (p004b1.i.f2814b == null) {
                        synchronized (p004b1.i.class) {
                            try {
                                if (p004b1.i.f2814b == null) {
                                    p004b1.i.f2814b = new p004b1.i(0);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    h hVar = (h) p004b1.i.f2814b.f2816a.get(stringExtra);
                    if (hVar == null) {
                        throw new IllegalStateException("The requested cached FlutterEngineGroup did not exist in the FlutterEngineGroupCache: '" + stringExtra + "'");
                    }
                    AbstractActivityC0114e abstractActivityC0114e = iVar.f2589a;
                    abstractActivityC0114e.getClass();
                    g gVar = new g(abstractActivityC0114e);
                    iVar.a(gVar);
                    iVar.f2590b = hVar.a(gVar);
                    iVar.f2595g = false;
                } else {
                    AbstractActivityC0114e abstractActivityC0114e2 = iVar.f2589a;
                    abstractActivityC0114e2.getClass();
                    Intent intent = abstractActivityC0114e2.getIntent();
                    if (intent.getExtras() != null) {
                        for (String str : intent.getExtras().keySet()) {
                            d dVarA = e.a(str);
                            if (dVarA == null) {
                                dVarA = e.a("--".concat(str));
                            }
                            if (dVarA == null) {
                                dVarA = e.a("--" + str + "=");
                            }
                            if (dVarA != null) {
                                break;
                            }
                        }
                    }
                    AbstractActivityC0114e abstractActivityC0114e3 = iVar.f2589a;
                    abstractActivityC0114e3.getClass();
                    Intent intent2 = iVar.f2589a.getIntent();
                    ArrayList arrayList = new ArrayList();
                    if (intent2.getBooleanExtra("trace-startup", false)) {
                        arrayList.add("--trace-startup");
                    }
                    if (intent2.getBooleanExtra("start-paused", false)) {
                        arrayList.add("--start-paused");
                    }
                    int intExtra = intent2.getIntExtra("vm-service-port", 0);
                    if (intExtra > 0) {
                        arrayList.add("--vm-service-port=" + intExtra);
                    }
                    if (intent2.getBooleanExtra("disable-service-auth-codes", false)) {
                        arrayList.add("--disable-service-auth-codes");
                    }
                    if (intent2.getBooleanExtra("endless-trace-buffer", false)) {
                        arrayList.add("--endless-trace-buffer");
                    }
                    if (intent2.getBooleanExtra("use-test-fonts", false)) {
                        arrayList.add("--use-test-fonts");
                    }
                    if (intent2.getBooleanExtra("enable-dart-profiling", false)) {
                        arrayList.add("--enable-dart-profiling");
                    }
                    if (intent2.getBooleanExtra("profile-startup", false)) {
                        arrayList.add("--profile-startup");
                    }
                    if (intent2.getBooleanExtra("enable-software-rendering", false)) {
                        arrayList.add("--enable-software-rendering");
                    }
                    if (intent2.getBooleanExtra("skia-deterministic-rendering", false)) {
                        arrayList.add("--skia-deterministic-rendering");
                    }
                    if (intent2.getBooleanExtra("trace-skia", false)) {
                        arrayList.add("--trace-skia");
                    }
                    String stringExtra2 = intent2.getStringExtra("trace-skia-allowlist");
                    if (stringExtra2 != null) {
                        arrayList.add("--trace-skia-allowlist=".concat(stringExtra2));
                    }
                    if (intent2.getBooleanExtra("trace-systrace", false)) {
                        arrayList.add("--trace-systrace");
                    }
                    if (intent2.hasExtra("trace-to-file")) {
                        arrayList.add("--trace-to-file=" + intent2.getStringExtra("trace-to-file"));
                    }
                    if (intent2.hasExtra("profile-microtasks")) {
                        arrayList.add("--profile-microtasks");
                    }
                    if (intent2.hasExtra("enable-impeller")) {
                        if (intent2.getBooleanExtra("enable-impeller", false)) {
                            arrayList.add("--enable-impeller=true");
                        } else {
                            arrayList.add("--enable-impeller=false");
                        }
                    }
                    if (intent2.getBooleanExtra("enable-flutter-gpu", false)) {
                        arrayList.add("--enable-flutter-gpu");
                    }
                    if (intent2.getBooleanExtra("enable-vulkan-validation", false)) {
                        arrayList.add("--enable-vulkan-validation");
                    }
                    if (intent2.hasExtra("enable-hcpp-and-surface-control")) {
                        if (intent2.getBooleanExtra("enable-hcpp-and-surface-control", false)) {
                            arrayList.add("--enable-hcpp-and-surface-control=true");
                        } else {
                            arrayList.add("--enable-hcpp-and-surface-control=false");
                        }
                    }
                    if (intent2.getBooleanExtra("dump-skp-on-shader-compilation", false)) {
                        arrayList.add("--dump-skp-on-shader-compilation");
                    }
                    if (intent2.getBooleanExtra("cache-sksl", false)) {
                        arrayList.add("--cache-sksl");
                    }
                    if (intent2.getBooleanExtra("purge-persistent-cache", false)) {
                        arrayList.add("--purge-persistent-cache");
                    }
                    if (intent2.getBooleanExtra("verbose-logging", false)) {
                        arrayList.add("--verbose-logging");
                    }
                    if (intent2.getBooleanExtra("test-flag", false)) {
                        arrayList.add("--test-flag");
                    }
                    if (intent2.hasExtra("dart-flags")) {
                        arrayList.add("--dart-flags=" + intent2.getStringExtra("dart-flags"));
                    }
                    HashSet hashSet = new HashSet(arrayList);
                    h hVar2 = new h(abstractActivityC0114e3, (String[]) hashSet.toArray(new String[hashSet.size()]));
                    AbstractActivityC0114e abstractActivityC0114e4 = iVar.f2589a;
                    abstractActivityC0114e4.getClass();
                    g gVar2 = new g(abstractActivityC0114e4);
                    gVar2.f2808j = false;
                    gVar2.f2809k = iVar.f2589a.j();
                    iVar.a(gVar2);
                    iVar.f2590b = hVar2.a(gVar2);
                    iVar.f2595g = false;
                }
            }
        }
        iVar.f2589a.getClass();
        b bVar = iVar.f2590b.f2770d;
        j jVar2 = iVar.f2589a.f2583c;
        bVar.getClass();
        a.b("FlutterEngineConnectionRegistry#attachToActivity");
        try {
            i iVar2 = (i) bVar.f401g;
            if (iVar2 != null) {
                iVar2.b();
            }
            bVar.e();
            bVar.f401g = iVar;
            AbstractActivityC0114e abstractActivityC0114e5 = iVar.f2589a;
            abstractActivityC0114e5.getClass();
            bVar.b(abstractActivityC0114e5, jVar2);
            Trace.endSection();
            AbstractActivityC0114e abstractActivityC0114e6 = iVar.f2589a;
            abstractActivityC0114e6.getClass();
            AbstractActivityC0114e abstractActivityC0114e7 = iVar.f2589a;
            c cVar2 = iVar.f2590b;
            abstractActivityC0114e7.getClass();
            iVar.f2592d = new C0004d(abstractActivityC0114e7, cVar2.f2778l, abstractActivityC0114e7);
            AbstractActivityC0114e abstractActivityC0114e8 = iVar.f2589a;
            c cVar3 = iVar.f2590b;
            abstractActivityC0114e8.getClass();
            int i7 = f2580e;
            p012e1.b bVar2 = cVar3.f2779n;
            p pVar = new p();
            pVar.f803k = abstractActivityC0114e6;
            pVar.f802j = i7;
            pVar.f804l = bVar2;
            bVar2.f2888k = pVar;
            iVar.f2593e = pVar;
            AbstractActivityC0114e abstractActivityC0114e9 = iVar.f2589a;
            c cVar4 = iVar.f2590b;
            if (!abstractActivityC0114e9.f2582b.f2595g) {
                p012e1.d.B(cVar4);
            }
            iVar.f2598j = true;
            i iVar3 = this.f2582b;
            iVar3.c();
            if (bundle != null) {
                bundle.getBundle("plugins");
                byteArray = bundle.getByteArray("framework");
            } else {
                byteArray = null;
            }
            if (iVar3.f2589a.j()) {
                p028k1.l lVar = iVar3.f2590b.f2777k;
                lVar.f3475e = true;
                k kVar = lVar.f3474d;
                if (kVar != null) {
                    kVar.d(p028k1.l.a(byteArray));
                    lVar.f3474d = null;
                    lVar.f3472b = byteArray;
                } else if (lVar.f3476f) {
                    lVar.f3473c.a("push", p028k1.l.a(byteArray), new k(0, lVar, byteArray));
                } else {
                    lVar.f3472b = byteArray;
                }
            }
            iVar3.f2589a.getClass();
            b bVar3 = iVar3.f2590b.f2770d;
            if (bVar3.f()) {
                a.b("FlutterEngineConnectionRegistry#onRestoreInstanceState");
                try {
                    Iterator it2 = ((HashSet) ((l) bVar3.f402h).f527f).iterator();
                    if (it2.hasNext()) {
                        if (it2.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                    Trace.endSection();
                } catch (Throwable th2) {
                    try {
                        Trace.endSection();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } else {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRestoreInstanceState, but no Activity was attached.");
            }
            this.f2583c.a(androidx.lifecycle.d.ON_CREATE);
            if (c() == 2) {
                getWindow().setBackgroundDrawable(new ColorDrawable(0));
            }
            i iVar4 = this.f2582b;
            boolean z3 = (c() == 1 ? (char) 1 : (char) 2) == 1;
            iVar4.c();
            if (iVar4.f2589a.c() == 1) {
                AbstractActivityC0114e abstractActivityC0114e10 = iVar4.f2589a;
                abstractActivityC0114e10.getClass();
                l lVar2 = new l(abstractActivityC0114e10, iVar4.f2589a.c() != 1);
                iVar4.f2589a.getClass();
                AbstractActivityC0114e abstractActivityC0114e11 = iVar4.f2589a;
                abstractActivityC0114e11.getClass();
                iVar4.f2591c = new r(abstractActivityC0114e11, lVar2);
            } else {
                AbstractActivityC0114e abstractActivityC0114e12 = iVar4.f2589a;
                abstractActivityC0114e12.getClass();
                n nVar = new n(abstractActivityC0114e12);
                nVar.setOpaque(iVar4.f2589a.c() == 1);
                iVar4.f2589a.getClass();
                AbstractActivityC0114e abstractActivityC0114e13 = iVar4.f2589a;
                abstractActivityC0114e13.getClass();
                iVar4.f2591c = new r(abstractActivityC0114e13, nVar);
            }
            iVar4.f2591c.f2634g.add(iVar4.f2600l);
            iVar4.f2589a.getClass();
            r rVar2 = iVar4.f2591c;
            c cVar5 = iVar4.f2590b;
            C0115f c0115f = rVar2.f2650x;
            Objects.toString(cVar5);
            if (!rVar2.c()) {
                rVar2.f2636i = cVar5;
                jVar = cVar5.f2768b;
                rVar2.f2635h = jVar.f3058d;
                rVar2.f2632e.c(jVar);
                jVar.a(c0115f);
                if (rVar2.f2628a) {
                    jVar.f3055a.addResizingFlutterUiListener(rVar2.f2649w);
                }
                p012e1.b bVar4 = rVar2.f2636i.f2774h;
                n nVar2 = new n();
                nVar2.f3665j = rVar2;
                nVar2.f3666k = bVar4;
                bVar4.f2888k = new p012e1.b(nVar2, 24);
                rVar2.f2638k = nVar2;
                c cVar6 = rVar2.f2636i;
                rVar2.f2639l = new m(rVar2, cVar6.f2783r, cVar6.m, cVar6.f2784s, cVar6.f2785t);
                try {
                    TextServicesManager textServicesManager = (TextServicesManager) rVar2.getContext().getSystemService("textservices");
                    rVar2.f2644r = textServicesManager;
                    rVar2.m = new io.flutter.plugin.editing.i(textServicesManager, rVar2.f2636i.f2781p);
                } catch (Exception unused2) {
                    Log.e("FlutterView", "TextServicesManager not supported by device, spell check disabled.");
                }
                new C.d(rVar2, rVar2.f2639l.f3113b, rVar2.f2636i.m);
                rVar2.f2640n = rVar2.f2636i.f2771e;
                C.p pVar2 = new C.p();
                pVar2.f339k = new HashSet();
                pVar2.f340l = rVar2;
                pVar2.f338j = new y[]{new w(rVar2.getBinaryMessenger()), new C.d(new p028k1.b(rVar2.getBinaryMessenger()))};
                new p012e1.b(rVar2.getBinaryMessenger()).f2888k = pVar2;
                rVar2.f2641o = pVar2;
                rVar2.f2642p = new C0110a(rVar2.f2636i.f2768b, false);
                io.flutter.view.n nVar3 = new io.flutter.view.n(rVar2, cVar5.f2772f, (AccessibilityManager) rVar2.getContext().getSystemService("accessibility"), rVar2.getContext().getContentResolver(), cVar5.f2786u);
                rVar2.f2643q = nVar3;
                nVar3.f3359s = rVar2.f2647u;
                zIsEnabled = nVar3.f3344c.isEnabled();
                boolean zIsTouchExplorationEnabled = rVar2.f2643q.f3344c.isTouchExplorationEnabled();
                if (rVar2.f2636i.f2768b.f3055a.getIsSoftwareRenderingEnabled()) {
                    rVar2.setWillNotDraw(false);
                } else {
                    if (!zIsEnabled || zIsTouchExplorationEnabled) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    rVar2.setWillNotDraw(z2);
                }
                c cVar7 = rVar2.f2636i;
                r rVar3 = cVar7.f2784s;
                rVar3.f3208r.f3142a = rVar2.f2643q;
                rVar3.f3202k = new C0110a(cVar7.f2768b, true);
                c cVar8 = rVar2.f2636i;
                q qVar2 = cVar8.f2785t;
                qVar2.f3184q.f3142a = rVar2.f2643q;
                qVar2.f3179k = new C0110a(cVar8.f2768b, true);
                rVar2.f2639l.f3113b.restartInput(rVar2);
                rVar2.d();
                rVar2.getContext().getContentResolver().registerContentObserver(Settings.System.getUriFor("show_password"), false, rVar2.f2648v);
                rVar2.e();
                rVar = cVar5.f2784s;
                sparseArray = rVar.f3211u;
                sparseArray2 = rVar.f3212v;
                sparseArray3 = rVar.f3214x;
                rVar.m = rVar2;
                for (i2 = 0; i2 < sparseArray3.size(); i2++) {
                    rVar.m.addView((io.flutter.plugin.platform.i) sparseArray3.valueAt(i2));
                }
                for (i3 = 0; i3 < sparseArray2.size(); i3++) {
                    rVar.m.addView((p018g1.b) sparseArray2.valueAt(i3));
                }
                for (i4 = 0; i4 < sparseArray.size(); i4++) {
                    ((io.flutter.plugin.platform.g) sparseArray.valueAt(i4)).getClass();
                }
                qVar = cVar5.f2785t;
                sparseArray4 = qVar.f3185r;
                sparseArray5 = qVar.f3186s;
                qVar.m = rVar2;
                for (i5 = 0; i5 < sparseArray5.size(); i5++) {
                    qVar.m.addView((p018g1.b) sparseArray5.valueAt(i5));
                }
                for (int i8 = 0; i8 < sparseArray4.size(); i8++) {
                    ((io.flutter.plugin.platform.g) sparseArray4.valueAt(i8)).getClass();
                }
                it = rVar2.f2637j.iterator();
                if (!it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
                if (rVar2.f2635h) {
                    c0115f.b();
                }
            } else if (cVar5 != rVar2.f2636i) {
                rVar2.a();
                rVar2.f2636i = cVar5;
                jVar = cVar5.f2768b;
                rVar2.f2635h = jVar.f3058d;
                rVar2.f2632e.c(jVar);
                jVar.a(c0115f);
                if (rVar2.f2628a) {
                    jVar.f3055a.addResizingFlutterUiListener(rVar2.f2649w);
                }
                p012e1.b bVar5 = rVar2.f2636i.f2774h;
                n nVar4 = new n();
                nVar4.f3665j = rVar2;
                nVar4.f3666k = bVar5;
                bVar5.f2888k = new p012e1.b(nVar4, 24);
                rVar2.f2638k = nVar4;
                c cVar9 = rVar2.f2636i;
                rVar2.f2639l = new m(rVar2, cVar9.f2783r, cVar9.m, cVar9.f2784s, cVar9.f2785t);
                TextServicesManager textServicesManager2 = (TextServicesManager) rVar2.getContext().getSystemService("textservices");
                rVar2.f2644r = textServicesManager2;
                rVar2.m = new io.flutter.plugin.editing.i(textServicesManager2, rVar2.f2636i.f2781p);
                new C.d(rVar2, rVar2.f2639l.f3113b, rVar2.f2636i.m);
                rVar2.f2640n = rVar2.f2636i.f2771e;
                C.p pVar3 = new C.p();
                pVar3.f339k = new HashSet();
                pVar3.f340l = rVar2;
                pVar3.f338j = new y[]{new w(rVar2.getBinaryMessenger()), new C.d(new p028k1.b(rVar2.getBinaryMessenger()))};
                new p012e1.b(rVar2.getBinaryMessenger()).f2888k = pVar3;
                rVar2.f2641o = pVar3;
                rVar2.f2642p = new C0110a(rVar2.f2636i.f2768b, false);
                io.flutter.view.n nVar5 = new io.flutter.view.n(rVar2, cVar5.f2772f, (AccessibilityManager) rVar2.getContext().getSystemService("accessibility"), rVar2.getContext().getContentResolver(), cVar5.f2786u);
                rVar2.f2643q = nVar5;
                nVar5.f3359s = rVar2.f2647u;
                zIsEnabled = nVar5.f3344c.isEnabled();
                boolean zIsTouchExplorationEnabled2 = rVar2.f2643q.f3344c.isTouchExplorationEnabled();
                if (rVar2.f2636i.f2768b.f3055a.getIsSoftwareRenderingEnabled()) {
                    if (zIsEnabled) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    rVar2.setWillNotDraw(z2);
                } else {
                    rVar2.setWillNotDraw(false);
                }
                c cVar10 = rVar2.f2636i;
                r rVar4 = cVar10.f2784s;
                rVar4.f3208r.f3142a = rVar2.f2643q;
                rVar4.f3202k = new C0110a(cVar10.f2768b, true);
                c cVar11 = rVar2.f2636i;
                q qVar3 = cVar11.f2785t;
                qVar3.f3184q.f3142a = rVar2.f2643q;
                qVar3.f3179k = new C0110a(cVar11.f2768b, true);
                rVar2.f2639l.f3113b.restartInput(rVar2);
                rVar2.d();
                rVar2.getContext().getContentResolver().registerContentObserver(Settings.System.getUriFor("show_password"), false, rVar2.f2648v);
                rVar2.e();
                rVar = cVar5.f2784s;
                sparseArray = rVar.f3211u;
                sparseArray2 = rVar.f3212v;
                sparseArray3 = rVar.f3214x;
                rVar.m = rVar2;
                while (i2 < sparseArray3.size()) {
                    rVar.m.addView((io.flutter.plugin.platform.i) sparseArray3.valueAt(i2));
                }
                while (i3 < sparseArray2.size()) {
                    rVar.m.addView((p018g1.b) sparseArray2.valueAt(i3));
                }
                while (i4 < sparseArray.size()) {
                    ((io.flutter.plugin.platform.g) sparseArray.valueAt(i4)).getClass();
                }
                qVar = cVar5.f2785t;
                sparseArray4 = qVar.f3185r;
                sparseArray5 = qVar.f3186s;
                qVar.m = rVar2;
                while (i5 < sparseArray5.size()) {
                    qVar.m.addView((p018g1.b) sparseArray5.valueAt(i5));
                }
                while (i8 < sparseArray4.size()) {
                    ((io.flutter.plugin.platform.g) sparseArray4.valueAt(i8)).getClass();
                }
                it = rVar2.f2637j.iterator();
                if (!it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
                if (rVar2.f2635h) {
                    c0115f.b();
                }
            }
            iVar4.f2591c.setId(i7);
            if (z3) {
                r rVar5 = iVar4.f2591c;
                if (iVar4.f2589a.c() != 1) {
                    throw new IllegalArgumentException("Cannot delay the first Android view draw when the render mode is not set to `RenderMode.surface`.");
                }
                if (iVar4.f2594f != null) {
                    rVar5.getViewTreeObserver().removeOnPreDrawListener(iVar4.f2594f);
                }
                iVar4.f2594f = new ViewTreeObserverOnPreDrawListenerC0116g(iVar4, rVar5);
                rVar5.getViewTreeObserver().addOnPreDrawListener(iVar4.f2594f);
            }
            setContentView(iVar4.f2591c);
            Window window = getWindow();
            window.addFlags(Integer.MIN_VALUE);
            if (Build.VERSION.SDK_INT < 35) {
                window.setStatusBarColor(1073741824);
            }
            window.getDecorView().setSystemUiVisibility(1280);
        } catch (Throwable th4) {
            try {
                Trace.endSection();
                throw th4;
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
                throw th4;
            }
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (k("onDestroy")) {
            this.f2582b.e();
            this.f2582b.f();
        }
        if (Build.VERSION.SDK_INT >= 33) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.f2584d);
            this.f2581a = false;
        }
        i iVar = this.f2582b;
        if (iVar != null) {
            iVar.f2589a = null;
            iVar.f2590b = null;
            iVar.f2591c = null;
            iVar.f2592d = null;
            iVar.f2593e = null;
            this.f2582b = null;
        }
        this.f2583c.a(androidx.lifecycle.d.ON_DESTROY);
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (k("onNewIntent")) {
            i iVar = this.f2582b;
            iVar.c();
            c cVar = iVar.f2590b;
            if (cVar == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onNewIntent() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            b bVar = cVar.f2770d;
            if (bVar.f()) {
                a.b("FlutterEngineConnectionRegistry#onNewIntent");
                try {
                    Iterator it = ((HashSet) ((l) bVar.f402h).f525d).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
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
            } else {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onNewIntent, but no Activity was attached.");
            }
            String strD = iVar.d(intent);
            if (strD == null || strD.isEmpty()) {
                return;
            }
            p028k1.a aVar = iVar.f2590b.f2775i;
            aVar.getClass();
            HashMap map = new HashMap();
            map.put("location", strD);
            aVar.f3426a.a("pushRouteInformation", map, null);
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        if (k("onPause")) {
            i iVar = this.f2582b;
            iVar.c();
            iVar.f2589a.getClass();
            c cVar = iVar.f2590b;
            if (cVar != null) {
                C0017m c0017m = cVar.f2773g;
                c0017m.e(3, c0017m.f792c);
            }
        }
        this.f2583c.a(androidx.lifecycle.d.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        if (k("onPostResume")) {
            i iVar = this.f2582b;
            iVar.c();
            if (iVar.f2590b == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onPostResume() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            C0004d c0004d = iVar.f2592d;
            if (c0004d != null) {
                c0004d.j();
            }
            iVar.f2590b.f2784s.h();
        }
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        if (k("onRequestPermissionsResult")) {
            i iVar = this.f2582b;
            iVar.c();
            if (iVar.f2590b == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onRequestPermissionResult() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            Arrays.toString(strArr);
            Arrays.toString(iArr);
            b bVar = iVar.f2590b.f2770d;
            if (!bVar.f()) {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRequestPermissionsResult, but no Activity was attached.");
                return;
            }
            a.b("FlutterEngineConnectionRegistry#onRequestPermissionsResult");
            try {
                Iterator it = ((HashSet) ((l) bVar.f402h).f523b).iterator();
                if (!it.hasNext()) {
                    Trace.endSection();
                } else {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.f2583c.a(androidx.lifecycle.d.ON_RESUME);
        if (k("onResume")) {
            i iVar = this.f2582b;
            iVar.c();
            iVar.f2590b.f2768b.i();
            iVar.f2589a.getClass();
            c cVar = iVar.f2590b;
            if (cVar != null) {
                C0017m c0017m = cVar.f2773g;
                c0017m.e(2, c0017m.f792c);
            }
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (k("onSaveInstanceState")) {
            i iVar = this.f2582b;
            iVar.c();
            if (iVar.f2589a.j()) {
                bundle.putByteArray("framework", iVar.f2590b.f2777k.f3472b);
            }
            iVar.f2589a.getClass();
            Bundle bundle2 = new Bundle();
            b bVar = iVar.f2590b.f2770d;
            if (bVar.f()) {
                a.b("FlutterEngineConnectionRegistry#onSaveInstanceState");
                try {
                    Iterator it = ((HashSet) ((l) bVar.f402h).f527f).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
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
            } else {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onSaveInstanceState, but no Activity was attached.");
            }
            bundle.putBundle("plugins", bundle2);
            if (iVar.f2589a.d() == null || iVar.f2589a.i()) {
                return;
            }
            bundle.putBoolean("enableOnBackInvokedCallbackState", iVar.f2589a.f2581a);
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        String string;
        super.onStart();
        this.f2583c.a(androidx.lifecycle.d.ON_START);
        if (k("onStart")) {
            i iVar = this.f2582b;
            iVar.c();
            if (iVar.f2589a.d() == null && !iVar.f2590b.f2769c.f2829o) {
                String strF = iVar.f2589a.f();
                if (strF == null) {
                    AbstractActivityC0114e abstractActivityC0114e = iVar.f2589a;
                    abstractActivityC0114e.getClass();
                    strF = iVar.d(abstractActivityC0114e.getIntent());
                    if (strF == null) {
                        strF = "/";
                    }
                }
                AbstractActivityC0114e abstractActivityC0114e2 = iVar.f2589a;
                abstractActivityC0114e2.getClass();
                try {
                    Bundle bundleG = abstractActivityC0114e2.g();
                    string = bundleG != null ? bundleG.getString("io.flutter.EntrypointUri") : null;
                } catch (PackageManager.NameNotFoundException unused) {
                }
                iVar.f2589a.e();
                iVar.f2590b.f2775i.f3426a.a("setInitialRoute", strF, null);
                String strB = iVar.f2589a.b();
                if (strB == null || strB.isEmpty()) {
                    strB = (String) ((p015f1.c) C.d.X().f275k).f2928e.f338j;
                }
                iVar.f2590b.f2769c.a(string == null ? new c1.a(strB, iVar.f2589a.e()) : new c1.a(strB, string, iVar.f2589a.e()), (List) iVar.f2589a.getIntent().getSerializableExtra("dart_entrypoint_args"));
            }
            Integer num = iVar.f2599k;
            if (num != null) {
                iVar.f2591c.setVisibility(num.intValue());
            }
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (k("onStop")) {
            i iVar = this.f2582b;
            iVar.c();
            iVar.f2589a.getClass();
            c cVar = iVar.f2590b;
            if (cVar != null) {
                C0017m c0017m = cVar.f2773g;
                c0017m.e(5, c0017m.f792c);
            }
            iVar.f2599k = Integer.valueOf(iVar.f2591c.getVisibility());
            iVar.f2591c.setVisibility(8);
            c cVar2 = iVar.f2590b;
            if (cVar2 != null) {
                cVar2.f2768b.f(40);
            }
        }
        this.f2583c.a(androidx.lifecycle.d.ON_STOP);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        super.onTrimMemory(i2);
        if (k("onTrimMemory")) {
            i iVar = this.f2582b;
            iVar.c();
            c cVar = iVar.f2590b;
            if (cVar != null) {
                if (iVar.f2597i && i2 >= 10) {
                    FlutterJNI flutterJNI = cVar.f2769c.f2825j;
                    if (flutterJNI.isAttached()) {
                        flutterJNI.notifyLowMemoryWarning();
                    }
                    p028k1.b bVar = iVar.f2590b.f2782q;
                    bVar.getClass();
                    HashMap map = new HashMap(1);
                    map.put("type", "memoryPressure");
                    bVar.f3427a.v(map, null);
                }
                iVar.f2590b.f2768b.f(i2);
                r rVar = iVar.f2590b.f2784s;
                if (i2 < 40) {
                    rVar.getClass();
                    return;
                }
                Iterator it = rVar.f3209s.values().iterator();
                while (it.hasNext()) {
                    ((C) it.next()).f3139h.setSurface(null);
                }
            }
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        if (k("onUserLeaveHint")) {
            i iVar = this.f2582b;
            iVar.c();
            c cVar = iVar.f2590b;
            if (cVar == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onUserLeaveHint() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            b bVar = cVar.f2770d;
            if (!bVar.f()) {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onUserLeaveHint, but no Activity was attached.");
                return;
            }
            a.b("FlutterEngineConnectionRegistry#onUserLeaveHint");
            try {
                Iterator it = ((HashSet) ((l) bVar.f402h).f526e).iterator();
                if (!it.hasNext()) {
                    Trace.endSection();
                } else {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (k("onWindowFocusChanged")) {
            i iVar = this.f2582b;
            iVar.c();
            iVar.f2589a.getClass();
            c cVar = iVar.f2590b;
            if (cVar != null) {
                C0017m c0017m = cVar.f2773g;
                if (z2) {
                    c0017m.e(c0017m.f790a, true);
                } else {
                    c0017m.e(c0017m.f790a, false);
                }
            }
        }
    }
}
