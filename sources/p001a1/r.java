package p001a1;

import C.p;
import K0.k;
import K1.AbstractC0020a;
import K1.AbstractC0038t;
import K1.AbstractC0043y;
import K1.C0036q;
import K1.F;
import K1.K;
import K1.N;
import K1.Y;
import L.T;
import P1.e;
import R.d;
import android.app.Activity;
import android.app.UiModeManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.provider.Settings;
import android.text.Selection;
import android.text.format.DateFormat;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewStructure;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textservice.SpellCheckerInfo;
import android.view.textservice.SpellCheckerSession;
import android.view.textservice.TextServicesManager;
import android.widget.FrameLayout;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.j;
import io.flutter.plugin.editing.h;
import io.flutter.plugin.editing.i;
import io.flutter.plugin.editing.l;
import io.flutter.plugin.editing.m;
import io.flutter.plugin.platform.g;
import io.flutter.plugin.platform.q;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import p004b1.c;
import p018g1.b;
import p028k1.o;
import p031l1.f;
import p031l1.n;
import p036n1.a;

/* JADX INFO: loaded from: classes.dex */
public final class r extends FrameLayout implements a, z {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f2626A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public s f2627B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f2629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f2630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f2631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f2632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f2633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashSet f2634g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2635h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f2636i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashSet f2637j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public n f2638k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public m f2639l;
    public i m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p033m1.a f2640n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p f2641o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C0110a f2642p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public io.flutter.view.n f2643q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public TextServicesManager f2644r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public A.c f2645s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.i f2646t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final A.c f2647u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final o f2648v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final p f2649w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C0115f f2650x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public K0.i f2651y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f2652z;

    public r(AbstractActivityC0114e abstractActivityC0114e, l lVar) {
        super(abstractActivityC0114e, null);
        this.f2628a = false;
        this.f2634g = new HashSet();
        this.f2637j = new HashSet();
        this.f2646t = new io.flutter.embedding.engine.renderer.i();
        this.f2647u = new A.c(this, 25);
        this.f2648v = new o(this, new Handler(Looper.getMainLooper()));
        this.f2649w = new p(this);
        this.f2650x = new C0115f(this, 1);
        this.f2627B = new s();
        this.f2629b = lVar;
        this.f2632e = lVar;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v36, types: [android.view.View, io.flutter.embedding.engine.renderer.m] */
    public final void a() {
        UiModeManager uiModeManager;
        Objects.toString(this.f2636i);
        if (c()) {
            Iterator it = this.f2637j.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
            getContext().getContentResolver().unregisterContentObserver(this.f2648v);
            io.flutter.plugin.platform.r rVar = this.f2636i.f2784s;
            SparseArray sparseArray = rVar.f3211u;
            SparseArray sparseArray2 = rVar.f3212v;
            SparseArray sparseArray3 = rVar.f3214x;
            for (int i2 = 0; i2 < sparseArray3.size(); i2++) {
                rVar.m.removeView((io.flutter.plugin.platform.i) sparseArray3.valueAt(i2));
            }
            for (int i3 = 0; i3 < sparseArray2.size(); i3++) {
                rVar.m.removeView((b) sparseArray2.valueAt(i3));
            }
            rVar.c();
            SparseArray sparseArray4 = rVar.f3213w;
            if (rVar.m == null) {
                Log.e("PlatformViewsController", "removeOverlaySurfaces called while flutter view is null");
            } else {
                for (int i4 = 0; i4 < sparseArray4.size(); i4++) {
                    rVar.m.removeView((View) sparseArray4.valueAt(i4));
                }
                sparseArray4.clear();
            }
            rVar.m = null;
            rVar.f3216z = false;
            for (int i5 = 0; i5 < sparseArray.size(); i5++) {
                ((g) sparseArray.valueAt(i5)).getClass();
            }
            q qVar = this.f2636i.f2785t;
            SparseArray sparseArray5 = qVar.f3185r;
            SparseArray sparseArray6 = qVar.f3186s;
            for (int i6 = 0; i6 < sparseArray6.size(); i6++) {
                qVar.m.removeView((b) sparseArray6.valueAt(i6));
            }
            Surface surface = qVar.f3190w;
            if (surface != null) {
                surface.release();
                qVar.f3190w = null;
                qVar.f3191x = null;
            }
            qVar.m = null;
            for (int i7 = 0; i7 < sparseArray5.size(); i7++) {
                ((g) sparseArray5.valueAt(i7)).getClass();
            }
            this.f2636i.f2784s.C();
            this.f2636i.f2785t.C();
            io.flutter.view.n nVar = this.f2643q;
            nVar.f3361u = true;
            nVar.f3346e.C();
            nVar.f3359s = null;
            AccessibilityManager accessibilityManager = nVar.f3344c;
            accessibilityManager.removeAccessibilityStateChangeListener(nVar.f3362v);
            accessibilityManager.removeTouchExplorationStateChangeListener(nVar.f3363w);
            ContentResolver contentResolver = nVar.f3347f;
            contentResolver.unregisterContentObserver(nVar.f3366z);
            contentResolver.unregisterContentObserver(nVar.f3365y);
            if (Build.VERSION.SDK_INT >= 34 && (uiModeManager = (UiModeManager) nVar.f3342a.getContext().getSystemService("uimode")) != null) {
                uiModeManager.removeContrastChangeListener(h.e(nVar.f3364x));
            }
            p pVar = nVar.f3343b;
            pVar.f340l = null;
            ((FlutterJNI) pVar.f339k).setAccessibilityDelegate(null);
            this.f2643q = null;
            this.f2639l.f3113b.restartInput(this);
            this.f2639l.c();
            int size = ((HashSet) this.f2641o.f339k).size();
            if (size > 0) {
                Log.w("KeyboardManager", "A KeyboardManager was destroyed with " + size + " unhandled redispatch event(s).");
            }
            i iVar = this.m;
            if (iVar != null) {
                iVar.f3097a.f2888k = null;
                SpellCheckerSession spellCheckerSession = iVar.f3099c;
                if (spellCheckerSession != null) {
                    spellCheckerSession.close();
                }
            }
            n nVar2 = this.f2638k;
            if (nVar2 != null) {
                ((p012e1.b) nVar2.f3666k).f2888k = null;
            }
            j jVar = this.f2636i.f2768b;
            this.f2635h = false;
            jVar.g(this.f2650x);
            FlutterJNI flutterJNI = jVar.f3055a;
            if (this.f2628a) {
                flutterJNI.removeResizingFlutterUiListener(this.f2649w);
            }
            jVar.j();
            flutterJNI.setSemanticsEnabled(false);
            View view = this.f2633f;
            if (view != null && this.f2632e == this.f2631d) {
                this.f2632e = view;
            }
            this.f2632e.a();
            j jVar2 = this.f2631d;
            if (jVar2 != null) {
                jVar2.f2601a.close();
                removeView(this.f2631d);
                this.f2631d = null;
            }
            this.f2633f = null;
            this.f2636i = null;
        }
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        o oVar;
        T t2;
        T t3;
        m mVar = this.f2639l;
        if (mVar == null || Build.VERSION.SDK_INT < 26 || (oVar = mVar.f3117f) == null || mVar.f3118g == null || (t2 = oVar.f3491j) == null) {
            return;
        }
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            o oVar2 = (o) mVar.f3118g.get(sparseArray.keyAt(i2));
            if (oVar2 != null && (t3 = oVar2.f3491j) != null) {
                String str = (String) t3.f1237j;
                String string = d.h(sparseArray.valueAt(i2)).getTextValue().toString();
                p028k1.q qVar = new p028k1.q(string, string.length(), string.length(), -1, -1);
                if (str.equals((String) t2.f1237j)) {
                    mVar.f3119h.f(qVar);
                } else {
                    map.put(str, qVar);
                }
            }
        }
        C.d dVar = mVar.f3115d;
        int i3 = mVar.f3116e.f3111b;
        dVar.getClass();
        map.size();
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            p028k1.q qVar2 = (p028k1.q) entry.getValue();
            map2.put((String) entry.getKey(), C.d.U(qVar2.f3497a, qVar2.f3498b, qVar2.f3499c, -1, -1));
        }
        ((p031l1.i) dVar.f275k).a("TextInputClient.updateEditingStateWithTag", Arrays.asList(Integer.valueOf(i3), map2), null);
    }

    public final void b() {
        l lVar = this.f2629b;
        if (lVar != null) {
            addView(lVar);
        } else {
            n nVar = this.f2630c;
            if (nVar != null) {
                addView(nVar);
            } else {
                addView(this.f2631d);
            }
        }
        this.f2628a = p000a.a.I(getContext());
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setImportantForAutofill(1);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, io.flutter.embedding.engine.renderer.m] */
    public final boolean c() {
        c cVar = this.f2636i;
        return cVar != null && cVar.f2768b == this.f2632e.getAttachedRenderer();
    }

    @Override // android.view.View
    public final boolean checkInputConnectionProxy(View view) {
        c cVar = this.f2636i;
        if (cVar == null) {
            return super.checkInputConnectionProxy(view);
        }
        HashMap map = cVar.f2784s.f3210t;
        if (view == null || !map.containsKey(view.getContext())) {
            return false;
        }
        View view2 = (View) map.get(view.getContext());
        if (view2 == view) {
            return true;
        }
        return view2.checkInputConnectionProxy(view);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    public final void d() {
        boolean z2;
        String str;
        boolean z3;
        char c2 = (getResources().getConfiguration().uiMode & 48) == 32 ? (char) 2 : (char) 1;
        TextServicesManager textServicesManager = this.f2644r;
        if (textServicesManager == null) {
            z2 = false;
        } else {
            if (Build.VERSION.SDK_INT >= 31) {
                Iterator it = textServicesManager.getEnabledSpellCheckerInfos().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z3 = false;
                        break;
                    } else if (((SpellCheckerInfo) it.next()).getPackageName().equals("com.google.android.inputmethod.latin")) {
                        z3 = true;
                        break;
                    }
                }
                if (!this.f2644r.isSpellCheckerEnabled() || !z3) {
                    z2 = false;
                }
            }
            z2 = true;
        }
        p028k1.n nVar = this.f2636i.f2780o;
        nVar.getClass();
        p pVar = nVar.f3481b;
        HashMap map = new HashMap();
        map.put("textScaleFactor", Float.valueOf(getResources().getConfiguration().fontScale));
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        map.put("nativeSpellCheckServiceDefined", Boolean.valueOf(z2));
        map.put("brieflyShowPassword", Boolean.valueOf(Settings.System.getInt(getContext().getContentResolver(), "show_password", 1) == 1));
        map.put("alwaysUse24HourFormat", Boolean.valueOf(DateFormat.is24HourFormat(getContext())));
        if (c2 == 1) {
            str = "light";
        } else {
            if (c2 != 2) {
                throw null;
            }
            str = "dark";
        }
        map.put("platformBrightness", str);
        Objects.toString(map.get("textScaleFactor"));
        Objects.toString(map.get("alwaysUse24HourFormat"));
        Objects.toString(map.get("platformBrightness"));
        if (Build.VERSION.SDK_INT < 34 || displayMetrics == null) {
            pVar.v(map, null);
            return;
        }
        p028k1.m mVar = new p028k1.m(displayMetrics);
        p pVar2 = nVar.f3480a;
        ((ConcurrentLinkedQueue) pVar2.f338j).add(mVar);
        p028k1.m mVar2 = (p028k1.m) pVar2.f340l;
        pVar2.f340l = mVar;
        C.d dVar = mVar2 != null ? new C.d(pVar2, mVar2, 26, false) : null;
        map.put("configurationId", Integer.valueOf(mVar.f3478a));
        pVar.v(map, dVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            getKeyDispatcherState().startTracking(keyEvent, this);
        } else if (keyEvent.getAction() == 1) {
            getKeyDispatcherState().handleUpEvent(keyEvent);
        }
        return (c() && this.f2641o.n(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    public final void e() {
        if (!c()) {
            Log.w("FlutterView", "Tried to send viewport metrics from Android to Flutter but this FlutterView was not attached to a FlutterEngine.");
            return;
        }
        float f2 = getResources().getDisplayMetrics().density;
        io.flutter.embedding.engine.renderer.i iVar = this.f2646t;
        iVar.f3030a = f2;
        iVar.f3048t = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        j jVar = this.f2636i.f2768b;
        jVar.getClass();
        int i2 = iVar.f3031b;
        ArrayList arrayList = iVar.f3054z;
        ArrayList arrayList2 = iVar.f3053y;
        if (i2 == 0) {
            int i3 = iVar.f3033d;
            int i4 = iVar.f3034e;
            if (i3 <= 0 && i4 <= 0) {
                return;
            }
        } else {
            int i5 = iVar.f3032c;
            if (i5 == 0) {
                int i6 = iVar.f3035f;
                int i7 = iVar.f3036g;
                if (i6 <= 0 && i7 <= 0) {
                    return;
                }
            } else if (i2 <= 0 || i5 <= 0 || iVar.f3030a <= 0.0f) {
                return;
            }
        }
        arrayList2.size();
        arrayList.size();
        int size = arrayList.size() + arrayList2.size();
        int[] iArr = new int[size * 4];
        int[] iArr2 = new int[size];
        int[] iArr3 = new int[size];
        for (int i8 = 0; i8 < arrayList2.size(); i8++) {
            io.flutter.embedding.engine.renderer.a aVar = (io.flutter.embedding.engine.renderer.a) arrayList2.get(i8);
            int i9 = i8 * 4;
            Rect rect = aVar.f3010a;
            iArr[i9] = rect.left;
            iArr[i9 + 1] = rect.top;
            iArr[i9 + 2] = rect.right;
            iArr[i9 + 3] = rect.bottom;
            iArr2[i8] = C0.c.a(aVar.f3011b);
            iArr3[i8] = C0.c.a(aVar.f3012c);
        }
        int size2 = arrayList2.size() * 4;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            io.flutter.embedding.engine.renderer.a aVar2 = (io.flutter.embedding.engine.renderer.a) arrayList.get(i10);
            int i11 = (i10 * 4) + size2;
            Rect rect2 = aVar2.f3010a;
            iArr[i11] = rect2.left;
            iArr[i11 + 1] = rect2.top;
            iArr[i11 + 2] = rect2.right;
            iArr[i11 + 3] = rect2.bottom;
            iArr2[arrayList2.size() + i10] = C0.c.a(aVar2.f3011b);
            iArr3[arrayList2.size() + i10] = C0.c.a(aVar2.f3012c);
        }
        jVar.f3055a.setViewportMetrics(iVar.f3030a, iVar.f3031b, iVar.f3032c, iVar.f3037h, iVar.f3038i, iVar.f3039j, iVar.f3040k, iVar.f3041l, iVar.m, iVar.f3042n, iVar.f3043o, iVar.f3044p, iVar.f3045q, iVar.f3046r, iVar.f3047s, iVar.f3048t, iArr, iArr2, iArr3, iVar.f3033d, iVar.f3034e, iVar.f3035f, iVar.f3036g, iVar.f3049u, iVar.f3050v, iVar.f3051w, iVar.f3052x);
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        io.flutter.view.n nVar = this.f2643q;
        if (nVar == null || !nVar.f3344c.isEnabled()) {
            return null;
        }
        return this.f2643q;
    }

    public c getAttachedFlutterEngine() {
        return this.f2636i;
    }

    public f getBinaryMessenger() {
        return this.f2636i.f2769c;
    }

    public j getCurrentImageSurface() {
        return this.f2631d;
    }

    public io.flutter.embedding.engine.renderer.i getViewportMetrics() {
        return this.f2646t;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0136  */
    /* JADX WARN: Code duplicated, block: B:56:0x0187  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a4  */
    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        char c2;
        double d2;
        int systemWindowInsetLeft;
        int systemWindowInsetBottom;
        int i2;
        Window window;
        DisplayCutout displayCutout;
        WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        int i3 = Build.VERSION.SDK_INT;
        io.flutter.embedding.engine.renderer.i iVar = this.f2646t;
        if (i3 == 29) {
            Insets systemGestureInsets = windowInsets.getSystemGestureInsets();
            iVar.f3044p = systemGestureInsets.top;
            iVar.f3045q = systemGestureInsets.right;
            iVar.f3046r = systemGestureInsets.bottom;
            iVar.f3047s = systemGestureInsets.left;
        }
        boolean z2 = (getWindowSystemUiVisibility() & 4) == 0;
        boolean z3 = (getWindowSystemUiVisibility() & 2) == 0;
        if (i3 >= 30) {
            Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars());
            iVar.f3037h = insets.top;
            iVar.f3038i = insets.right;
            iVar.f3039j = insets.bottom;
            iVar.f3040k = insets.left;
            Insets insets2 = windowInsets.getInsets(WindowInsets.Type.ime());
            iVar.f3041l = insets2.top;
            iVar.m = insets2.right;
            iVar.f3042n = insets2.bottom;
            iVar.f3043o = insets2.left;
            Insets insets3 = windowInsets.getInsets(WindowInsets.Type.systemGestures());
            iVar.f3044p = insets3.top;
            iVar.f3045q = insets3.right;
            iVar.f3046r = insets3.bottom;
            iVar.f3047s = insets3.left;
            DisplayCutout displayCutout2 = windowInsets.getDisplayCutout();
            if (displayCutout2 != null) {
                Insets waterfallInsets = displayCutout2.getWaterfallInsets();
                iVar.f3037h = Math.max(Math.max(iVar.f3037h, waterfallInsets.top), displayCutout2.getSafeInsetTop());
                iVar.f3038i = Math.max(Math.max(iVar.f3038i, waterfallInsets.right), displayCutout2.getSafeInsetRight());
                iVar.f3039j = Math.max(Math.max(iVar.f3039j, waterfallInsets.bottom), displayCutout2.getSafeInsetBottom());
                iVar.f3040k = Math.max(Math.max(iVar.f3040k, waterfallInsets.left), displayCutout2.getSafeInsetLeft());
            }
            i2 = 0;
        } else {
            if (z3) {
                c2 = 1;
            } else {
                Context context = getContext();
                if (context.getResources().getConfiguration().orientation != 2) {
                    c2 = 1;
                } else {
                    int rotation = ((DisplayManager) context.getSystemService("display")).getDisplay(0).getRotation();
                    if (rotation == 1) {
                        c2 = 3;
                    } else if (rotation == 3) {
                        c2 = 2;
                    } else if (rotation == 0 || rotation == 2) {
                        c2 = 4;
                    } else {
                        c2 = 1;
                    }
                }
            }
            iVar.f3037h = z2 ? windowInsets.getSystemWindowInsetTop() : 0;
            iVar.f3038i = (c2 == 3 || c2 == 4) ? 0 : windowInsets.getSystemWindowInsetRight();
            if (z3) {
                d2 = 0.18d;
                int systemWindowInsetBottom2 = ((((double) windowInsets.getSystemWindowInsetBottom()) > (((double) getRootView().getHeight()) * 0.18d) ? 1 : (((double) windowInsets.getSystemWindowInsetBottom()) == (((double) getRootView().getHeight()) * 0.18d) ? 0 : -1)) < 0 ? 0 : windowInsets.getSystemWindowInsetBottom()) == 0 ? windowInsets.getSystemWindowInsetBottom() : 0;
                iVar.f3039j = systemWindowInsetBottom2;
                if (c2 != 2 || c2 == 4) {
                    systemWindowInsetLeft = 0;
                } else {
                    systemWindowInsetLeft = windowInsets.getSystemWindowInsetLeft();
                }
                iVar.f3040k = systemWindowInsetLeft;
                iVar.f3041l = 0;
                iVar.m = 0;
                if (windowInsets.getSystemWindowInsetBottom() < ((double) getRootView().getHeight()) * d2) {
                    systemWindowInsetBottom = 0;
                } else {
                    systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
                }
                iVar.f3042n = systemWindowInsetBottom;
                i2 = 0;
                iVar.f3043o = 0;
            } else {
                d2 = 0.18d;
            }
            iVar.f3039j = systemWindowInsetBottom2;
            if (c2 != 2) {
                systemWindowInsetLeft = 0;
            } else {
                systemWindowInsetLeft = 0;
            }
            iVar.f3040k = systemWindowInsetLeft;
            iVar.f3041l = 0;
            iVar.m = 0;
            if (windowInsets.getSystemWindowInsetBottom() < ((double) getRootView().getHeight()) * d2) {
                systemWindowInsetBottom = 0;
            } else {
                systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
            }
            iVar.f3042n = systemWindowInsetBottom;
            i2 = 0;
            iVar.f3043o = 0;
        }
        ArrayList arrayList = new ArrayList();
        if (i3 >= 28 && (displayCutout = windowInsets.getDisplayCutout()) != null) {
            for (Rect rect : displayCutout.getBoundingRects()) {
                rect.toString();
                arrayList.add(new io.flutter.embedding.engine.renderer.a(rect, 4, 1));
            }
        }
        ArrayList arrayList2 = iVar.f3054z;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (Build.VERSION.SDK_INT >= 35) {
            s sVar = this.f2627B;
            Context context2 = getContext();
            sVar.getClass();
            Activity activityM = p012e1.d.m(context2);
            WindowInsets rootWindowInsets = null;
            if (activityM != null && (window = activityM.getWindow()) != null) {
                rootWindowInsets = window.getDecorView().getRootWindowInsets();
            }
            List boundingRects = rootWindowInsets == null ? Collections.EMPTY_LIST : rootWindowInsets.getBoundingRects(WindowInsets.Type.captionBar());
            int iMax = iVar.f3037h;
            Iterator it = boundingRects.iterator();
            while (it.hasNext()) {
                iMax = Math.max(iMax, ((Rect) it.next()).bottom);
            }
            iVar.f3037h = iMax;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            RoundedCorner roundedCorner = windowInsets.getRoundedCorner(0);
            RoundedCorner roundedCorner2 = windowInsets.getRoundedCorner(1);
            RoundedCorner roundedCorner3 = windowInsets.getRoundedCorner(2);
            RoundedCorner roundedCorner4 = windowInsets.getRoundedCorner(3);
            iVar.f3049u = roundedCorner != null ? roundedCorner.getRadius() : i2;
            iVar.f3050v = roundedCorner2 != null ? roundedCorner2.getRadius() : i2;
            iVar.f3051w = roundedCorner3 != null ? roundedCorner3.getRadius() : i2;
            iVar.f3052x = roundedCorner4 != null ? roundedCorner4.getRadius() : i2;
        }
        e();
        return windowInsetsOnApplyWindowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        A.c cVar;
        super.onAttachedToWindow();
        try {
            K0.g gVar = K0.h.f1097b;
            Context context = getContext();
            gVar.getClass();
            cVar = new A.c(new C.d(K0.g.a(context)), 26);
        } catch (NoClassDefFoundError unused) {
            cVar = null;
        }
        this.f2645s = cVar;
        Activity activityM = p012e1.d.m(getContext());
        A.c cVar2 = this.f2645s;
        if (cVar2 == null || activityM == null) {
            return;
        }
        this.f2651y = new K0.i(this, 1);
        Context context2 = getContext();
        Executor executorA = Build.VERSION.SDK_INT >= 28 ? p016g.a.a(context2) : new p025j.a(new Handler(context2.getMainLooper()));
        K0.i iVar = this.f2651y;
        C.d dVar = (C.d) cVar2.f1k;
        E1.h.e(executorA, "executor");
        E1.h.e(iVar, "consumer");
        C.d dVar2 = (C.d) dVar.f276l;
        K0.b bVar = (K0.b) dVar.f275k;
        bVar.getClass();
        k kVar = new k(bVar, activityM, null);
        w1.j jVar = w1.j.f5439j;
        N1.b bVar2 = new N1.b(kVar, jVar, -2, 1);
        Q1.d dVar3 = AbstractC0043y.f1178a;
        L1.c cVar3 = P1.p.f1908a;
        if (cVar3.d(C0036q.f1164k) != null) {
            throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + cVar3).toString());
        }
        if (!cVar3.equals(jVar)) {
            w1.i iVarI = cVar3.i(jVar);
            if (!E1.h.a(iVarI, jVar)) {
                bVar2 = new N1.b(bVar2.f1642n, iVarI, -2, 1);
            }
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) dVar2.f276l;
        ReentrantLock reentrantLock = (ReentrantLock) dVar2.f275k;
        reentrantLock.lock();
        try {
            if (linkedHashMap.get(iVar) == null) {
                F f2 = new F(executorA);
                e eVar = new e(f2.d(C0036q.f1164k) != null ? f2 : p012e1.d.u(f2, new N()));
                I0.a aVar = new I0.a(bVar2, iVar, null);
                AbstractC0020a y2 = new Y(AbstractC0038t.e(eVar, jVar), true);
                y2.K(1, y2, aVar);
                linkedHashMap.put(iVar, y2);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Exception {
        super.onConfigurationChanged(configuration);
        if (this.f2636i != null) {
            this.f2640n.b(configuration);
            d();
            p012e1.d.e(getContext(), this.f2636i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0060 A[PHI: r8
  0x0060: PHI (r8v15 int) = (r8v8 int), (r8v18 int) binds: [B:73:0x00bb, B:31:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:71:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:75:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c0  */
    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i2;
        int i3;
        if (!c()) {
            return super.onCreateInputConnection(editorInfo);
        }
        m mVar = this.f2639l;
        p pVar = this.f2641o;
        l lVar = mVar.f3116e;
        int i4 = lVar.f3110a;
        if (i4 == 1) {
            mVar.f3121j = null;
            return null;
        }
        int i5 = 4;
        if (i4 == 4) {
            return null;
        }
        if (i4 == 3) {
            if (mVar.f3126p) {
                return mVar.f3121j;
            }
            InputConnection inputConnectionOnCreateInputConnection = mVar.f3122k.t(lVar.f3111b).onCreateInputConnection(editorInfo);
            mVar.f3121j = inputConnectionOnCreateInputConnection;
            return inputConnectionOnCreateInputConnection;
        }
        o oVar = mVar.f3117f;
        p028k1.p pVar2 = oVar.f3488g;
        boolean z2 = oVar.f3482a;
        boolean z3 = oVar.f3483b;
        boolean z4 = oVar.f3484c;
        boolean z5 = oVar.f3485d;
        int i6 = oVar.f3487f;
        int i7 = pVar2.f3494a;
        if (i7 != 2) {
            if (i7 == 5) {
                i5 = pVar2.f3495b ? 4098 : 2;
                if (pVar2.f3496c) {
                    i5 |= 8192;
                }
            } else if (i7 == 6) {
                i5 = 3;
            } else if (i7 == 11) {
                i5 = 0;
            } else {
                if (i7 == 7) {
                    i2 = 131073;
                } else if (i7 == 8 || i7 == 13) {
                    i2 = 33;
                } else if (i7 == 9 || i7 == 12) {
                    i2 = 17;
                } else if (i7 == 10) {
                    i2 = 145;
                } else if (i7 == 3) {
                    i2 = 97;
                } else {
                    i2 = i7 == 4 ? 113 : 1;
                }
                if (z2) {
                    i3 = 524416;
                } else {
                    if (z3) {
                        i2 |= 32768;
                    }
                    if (z4) {
                        i5 = i2;
                        if (i6 == 1) {
                            i5 |= 4096;
                        } else if (i6 == 2) {
                            i5 |= 8192;
                        } else if (i6 == 3) {
                            i5 |= 16384;
                        }
                    } else {
                        i3 = 524432;
                    }
                }
                i2 |= i3;
                i5 = i2;
                if (i6 == 1) {
                    i5 |= 4096;
                } else if (i6 == 2) {
                    i5 |= 8192;
                } else if (i6 == 3) {
                    i5 |= 16384;
                }
            }
        }
        editorInfo.inputType = i5;
        editorInfo.imeOptions = 33554432;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26 && !z5) {
            editorInfo.imeOptions = 50331648;
        }
        int iIntValue = oVar.f3489h.intValue();
        o oVar2 = mVar.f3117f;
        String str = oVar2.f3490i;
        if (str != null) {
            editorInfo.actionLabel = str;
            editorInfo.actionId = iIntValue;
        }
        editorInfo.imeOptions = iIntValue | editorInfo.imeOptions;
        if (oVar2.m != null) {
            editorInfo.hintLocales = new LocaleList(mVar.f3117f.m);
        }
        String[] strArr = mVar.f3117f.f3492k;
        if (strArr != null) {
            if (i8 >= 25) {
                editorInfo.contentMimeTypes = strArr;
            } else {
                if (editorInfo.extras == null) {
                    editorInfo.extras = new Bundle();
                }
                editorInfo.extras.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArr);
                editorInfo.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArr);
            }
        }
        if (i8 >= 34) {
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", true);
        }
        io.flutter.plugin.editing.d dVar = new io.flutter.plugin.editing.d(this, mVar.f3116e.f3111b, mVar.f3115d, pVar, mVar.f3119h, editorInfo);
        io.flutter.plugin.editing.g gVar = mVar.f3119h;
        gVar.getClass();
        editorInfo.initialSelStart = Selection.getSelectionStart(gVar);
        io.flutter.plugin.editing.g gVar2 = mVar.f3119h;
        gVar2.getClass();
        editorInfo.initialSelEnd = Selection.getSelectionEnd(gVar2);
        mVar.f3121j = dVar;
        return dVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        K0.i iVar;
        A.c cVar = this.f2645s;
        if (cVar != null && (iVar = this.f2651y) != null) {
            C.d dVar = (C.d) ((C.d) cVar.f1k).f276l;
            LinkedHashMap linkedHashMap = (LinkedHashMap) dVar.f276l;
            ReentrantLock reentrantLock = (ReentrantLock) dVar.f275k;
            reentrantLock.lock();
            try {
                K k2 = (K) linkedHashMap.get(iVar);
                if (k2 != null) {
                    k2.b(null);
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        this.f2651y = null;
        this.f2645s = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if (c()) {
            C0110a c0110a = this.f2642p;
            Context context = getContext();
            c0110a.getClass();
            boolean zIsFromSource = motionEvent.isFromSource(2);
            boolean z2 = motionEvent.getActionMasked() == 7 || motionEvent.getActionMasked() == 8;
            if (zIsFromSource && z2) {
                int iB = C0110a.b(motionEvent.getActionMasked());
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(motionEvent.getPointerCount() * 288);
                byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
                c0110a.a(motionEvent, motionEvent.getActionIndex(), iB, 0, C0110a.f2572f, byteBufferAllocateDirect, context);
                if (byteBufferAllocateDirect.position() % 288 != 0) {
                    throw new AssertionError("Packet position is not on field boundary.");
                }
                c0110a.f2573a.f3055a.dispatchPointerDataPacket(byteBufferAllocateDirect, byteBufferAllocateDirect.position());
                return true;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        return !c() ? super.onHoverEvent(motionEvent) : this.f2643q.f(motionEvent, false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        this.f2652z = View.MeasureSpec.getMode(i2);
        this.f2626A = View.MeasureSpec.getMode(i3);
        super.onMeasure(i2, i3);
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i2) {
        Rect rect;
        super.onProvideAutofillVirtualStructure(viewStructure, i2);
        m mVar = this.f2639l;
        if (mVar == null || Build.VERSION.SDK_INT < 26 || mVar.f3118g == null) {
            return;
        }
        String str = (String) mVar.f3117f.f3491j.f1237j;
        AutofillId autofillId = viewStructure.getAutofillId();
        for (int i3 = 0; i3 < mVar.f3118g.size(); i3++) {
            int iKeyAt = mVar.f3118g.keyAt(i3);
            T t2 = ((o) mVar.f3118g.valueAt(i3)).f3491j;
            if (t2 != null) {
                viewStructure.addChildCount(1);
                ViewStructure viewStructureNewChild = viewStructure.newChild(i3);
                viewStructureNewChild.setAutofillId(autofillId, iKeyAt);
                String[] strArr = (String[]) t2.f1238k;
                if (strArr.length > 0) {
                    viewStructureNewChild.setAutofillHints(strArr);
                }
                viewStructureNewChild.setAutofillType(1);
                viewStructureNewChild.setVisibility(0);
                String str2 = (String) t2.m;
                if (str2 != null) {
                    viewStructureNewChild.setHint(str2);
                }
                if (str.hashCode() != iKeyAt || (rect = mVar.m) == null) {
                    viewStructureNewChild.setDimens(0, 0, 0, 0, 1, 1);
                    viewStructureNewChild.setAutofillValue(AutofillValue.forText(((p028k1.q) t2.f1239l).f3497a));
                } else {
                    viewStructureNewChild.setDimens(rect.left, rect.top, 0, 0, rect.width(), mVar.m.height());
                    viewStructureNewChild.setAutofillValue(AutofillValue.forText(mVar.f3119h));
                }
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        io.flutter.embedding.engine.renderer.i iVar = this.f2646t;
        iVar.f3031b = i2;
        iVar.f3032c = i3;
        boolean z2 = this.f2628a;
        if (z2 && this.f2626A == 0) {
            iVar.f3035f = 0;
            iVar.f3036g = 8192;
        } else {
            iVar.f3035f = i3;
            iVar.f3036g = i3;
        }
        if (z2 && this.f2652z == 0) {
            iVar.f3033d = 0;
            iVar.f3034e = 8192;
        } else {
            iVar.f3033d = i2;
            iVar.f3034e = i2;
        }
        e();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!c()) {
            return super.onTouchEvent(motionEvent);
        }
        requestUnbufferedDispatch(motionEvent);
        this.f2642p.d(motionEvent, C0110a.f2572f);
        return true;
    }

    public void setDelegate(s sVar) {
        this.f2627B = sVar;
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        View view = this.f2632e;
        if (view instanceof l) {
            ((l) view).setVisibility(i2);
        }
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, java.util.List] */
    public void setWindowInfoListenerDisplayFeatures(K0.l lVar) {
        K0.b bVar = K0.b.m;
        ?? r9 = lVar.f1106a;
        ArrayList arrayList = new ArrayList();
        for (K0.c cVar : r9) {
            cVar.f1085a.a().toString();
            H0.b bVar2 = cVar.f1085a;
            int i2 = 2;
            int i3 = ((bVar2.f872c - bVar2.f870a == 0 || bVar2.f873d - bVar2.f871b == 0) ? K0.b.f1078l : bVar) == bVar ? 3 : 2;
            K0.b bVar3 = cVar.f1087c;
            if (bVar3 != K0.b.f1079n) {
                i2 = bVar3 == K0.b.f1080o ? 3 : 1;
            }
            arrayList.add(new io.flutter.embedding.engine.renderer.a(bVar2.a(), i3, i2));
        }
        ArrayList arrayList2 = this.f2646t.f3053y;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        e();
    }

    public r(AbstractActivityC0114e abstractActivityC0114e, n nVar) {
        super(abstractActivityC0114e, null);
        this.f2628a = false;
        this.f2634g = new HashSet();
        this.f2637j = new HashSet();
        this.f2646t = new io.flutter.embedding.engine.renderer.i();
        this.f2647u = new A.c(this, 25);
        this.f2648v = new o(this, new Handler(Looper.getMainLooper()));
        this.f2649w = new p(this);
        this.f2650x = new C0115f(this, 1);
        this.f2627B = new s();
        this.f2630c = nVar;
        this.f2632e = nVar;
        b();
    }
}
