package io.flutter.plugin.platform;

import E.C0004d;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.res.AssetFileDescriptor;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.net.Uri;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import p001a1.AbstractActivityC0114e;

/* JADX INFO: loaded from: classes.dex */
public final class n implements p028k1.j, h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3171j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f3172k;

    public /* synthetic */ n(Object obj, int i2) {
        this.f3171j = i2;
        this.f3172k = obj;
    }

    @Override // p028k1.j
    public void F(p028k1.g gVar) {
        throw new IllegalStateException("Trying to create an HC++ platform view from within PlatformViewsController1. Request: " + gVar);
    }

    @Override // p028k1.j
    public void I(int i2) {
        p018g1.a aVar;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        switch (this.f3171j) {
            case 0:
                r rVar = (r) this.f3172k;
                SparseArray sparseArray = rVar.f3212v;
                SparseArray sparseArray2 = rVar.f3214x;
                HashMap map = rVar.f3209s;
                SparseArray sparseArray3 = rVar.f3211u;
                g gVar = (g) sparseArray3.get(i2);
                if (gVar != null) {
                    SurfaceView surfaceView = ((r1.a) gVar).f4644a;
                    if (surfaceView != null && (viewGroup = (ViewGroup) surfaceView.getParent()) != null) {
                        viewGroup.removeView(surfaceView);
                    }
                    sparseArray3.remove(i2);
                    try {
                        ((r1.a) gVar).f4644a.getHolder().getSurface().release();
                    } catch (RuntimeException e2) {
                        Log.e("PlatformViewsController", "Disposing platform view threw an exception", e2);
                    }
                    if (!rVar.n(i2)) {
                        i iVar = (i) sparseArray2.get(i2);
                        if (iVar == null) {
                            p018g1.b bVar = (p018g1.b) sparseArray.get(i2);
                            if (bVar != null) {
                                bVar.removeAllViews();
                                bVar.a();
                                ViewGroup viewGroup3 = (ViewGroup) bVar.getParent();
                                if (viewGroup3 != null) {
                                    viewGroup3.removeView(bVar);
                                }
                                sparseArray.remove(i2);
                            }
                        } else {
                            iVar.removeAllViews();
                            h hVar = iVar.f3160f;
                            if (hVar != null) {
                                hVar.release();
                                iVar.f3160f = null;
                            }
                            ViewTreeObserver viewTreeObserver = iVar.getViewTreeObserver();
                            if (viewTreeObserver.isAlive() && (aVar = iVar.f3161g) != null) {
                                iVar.f3161g = null;
                                viewTreeObserver.removeOnGlobalFocusChangeListener(aVar);
                            }
                            ViewGroup viewGroup4 = (ViewGroup) iVar.getParent();
                            if (viewGroup4 != null) {
                                viewGroup4.removeView(iVar);
                            }
                            sparseArray2.remove(i2);
                        }
                    } else {
                        C c2 = (C) map.get(Integer.valueOf(i2));
                        SurfaceView surfaceViewA = c2.a();
                        if (surfaceViewA != null) {
                            rVar.f3210t.remove(surfaceViewA.getContext());
                        }
                        c2.f3132a.cancel();
                        c2.f3132a.detachState();
                        c2.f3139h.release();
                        c2.f3137f.release();
                        map.remove(Integer.valueOf(i2));
                    }
                } else {
                    Log.e("PlatformViewsController", "Disposing unknown platform view with id: " + i2);
                }
                break;
            default:
                q qVar = (q) this.f3172k;
                SparseArray sparseArray4 = qVar.f3186s;
                qVar.f3192y.remove(Integer.valueOf(i2));
                SparseArray sparseArray5 = qVar.f3185r;
                g gVar2 = (g) sparseArray5.get(i2);
                if (gVar2 != null) {
                    SurfaceView surfaceView2 = ((r1.a) gVar2).f4644a;
                    if (surfaceView2 != null && (viewGroup2 = (ViewGroup) surfaceView2.getParent()) != null) {
                        viewGroup2.removeView(surfaceView2);
                    }
                    sparseArray5.remove(i2);
                    try {
                        ((r1.a) gVar2).f4644a.getHolder().getSurface().release();
                    } catch (RuntimeException e3) {
                        Log.e("PlatformViewsController2", "Disposing platform view threw an exception", e3);
                    }
                    p018g1.b bVar2 = (p018g1.b) sparseArray4.get(i2);
                    if (bVar2 != null) {
                        bVar2.removeAllViews();
                        bVar2.a();
                        ViewGroup viewGroup5 = (ViewGroup) bVar2.getParent();
                        if (viewGroup5 != null) {
                            viewGroup5.removeView(bVar2);
                        }
                        sparseArray4.remove(i2);
                    }
                } else {
                    Log.e("PlatformViewsController2", "Disposing unknown platform view with id: " + i2);
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ad  */
    /* JADX WARN: Type inference failed for: r6v1, types: [io.flutter.plugin.platform.l] */
    @Override // p028k1.j
    public long K(final p028k1.g gVar) {
        i iVar;
        long j2;
        SurfaceView surfaceView;
        final r rVar = (r) this.f3172k;
        r.a(rVar, gVar);
        double d2 = gVar.f3444d;
        double d3 = gVar.f3443c;
        int i2 = gVar.f3441a;
        SparseArray sparseArray = rVar.f3214x;
        if (sparseArray.get(i2) != null) {
            throw new IllegalStateException(B.z.h("Trying to create an already created platform view, view id: ", i2));
        }
        if (rVar.f3205o == null) {
            throw new IllegalStateException(B.z.h("Texture registry is null. This means that platform views controller was detached, view id: ", i2));
        }
        if (rVar.m == null) {
            throw new IllegalStateException(B.z.h("Flutter view is null. This means the platform views controller doesn't have an attached view, view id: ", i2));
        }
        final int i3 = 1;
        r1.a aVarB = rVar.b(gVar, true);
        SurfaceView surfaceView2 = aVarB.f4644a;
        if (surfaceView2.getParent() != null) {
            throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
        }
        if (p012e1.d.M(surfaceView2, new E.w(r.f3194G, 12))) {
            if (gVar.f3448h == 2) {
                if (rVar.f3204n.IsSurfaceControlEnabled()) {
                    throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
                }
                return -2L;
            }
            if (!rVar.f3199E) {
                h hVarG = r.g(rVar.f3205o);
                int iK = rVar.k(d3);
                int iK2 = rVar.k(d2);
                AbstractActivityC0114e abstractActivityC0114e = rVar.f3203l;
                C0117a c0117a = rVar.f3208r;
                int i4 = gVar.f3441a;
                ?? r6 = new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.l
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z2) {
                        switch (i3) {
                            case 0:
                                int i5 = gVar.f3441a;
                                r rVar2 = rVar;
                                if (!z2) {
                                    io.flutter.plugin.editing.m mVar = rVar2.f3206p;
                                    if (mVar != null) {
                                        mVar.b(i5);
                                    }
                                    break;
                                } else {
                                    p031l1.i iVar2 = (p031l1.i) rVar2.f3207q.f275k;
                                    if (iVar2 != null) {
                                        iVar2.a("viewFocused", Integer.valueOf(i5), null);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (z2) {
                                    C.d dVar = rVar.f3207q;
                                    int i6 = gVar.f3441a;
                                    p031l1.i iVar3 = (p031l1.i) dVar.f275k;
                                    if (iVar3 != null) {
                                        iVar3.a("viewFocused", Integer.valueOf(i6), null);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                };
                z zVar = C.f3131i;
                C c2 = null;
                if (iK == 0 || iK2 == 0) {
                    surfaceView = surfaceView2;
                } else {
                    DisplayManager displayManager = (DisplayManager) abstractActivityC0114e.getSystemService("display");
                    DisplayMetrics displayMetrics = abstractActivityC0114e.getResources().getDisplayMetrics();
                    hVarG.a(iK, iK2);
                    VirtualDisplay virtualDisplayCreateVirtualDisplay = displayManager.createVirtualDisplay(B.z.h("flutter-vd#", i4), iK, iK2, displayMetrics.densityDpi, hVarG.getSurface(), 0, C.f3131i, null);
                    if (virtualDisplayCreateVirtualDisplay == null) {
                        surfaceView = surfaceView2;
                    } else {
                        surfaceView = surfaceView2;
                        c2 = new C(abstractActivityC0114e, c0117a, virtualDisplayCreateVirtualDisplay, aVarB, hVarG, r6, i4);
                    }
                }
                if (c2 != null) {
                    rVar.f3209s.put(Integer.valueOf(i2), c2);
                    rVar.f3210t.put(surfaceView.getContext(), surfaceView);
                    return hVarG.getId();
                }
                throw new IllegalStateException("Failed creating virtual display for a " + gVar.f3442b + " with id: " + i2);
            }
        }
        int iK3 = rVar.k(d3);
        int iK4 = rVar.k(d2);
        final int i5 = 0;
        if (rVar.f3199E) {
            iVar = new i(rVar.f3203l);
            j2 = -1;
        } else {
            h hVarG2 = r.g(rVar.f3205o);
            i iVar2 = new i(rVar.f3203l);
            iVar2.f3160f = hVarG2;
            Surface surface = hVarG2.getSurface();
            if (surface != null) {
                Canvas canvasLockHardwareCanvas = surface.lockHardwareCanvas();
                try {
                    canvasLockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                    surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
                } catch (Throwable th) {
                    surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
                    throw th;
                }
            }
            long id = hVarG2.getId();
            iVar = iVar2;
            j2 = id;
        }
        iVar.setTouchProcessor(rVar.f3202k);
        h hVar = iVar.f3160f;
        if (hVar != null) {
            hVar.a(iK3, iK4);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iK3, iK4, 51);
        int iK5 = rVar.k(gVar.f3445e);
        int iK6 = rVar.k(gVar.f3446f);
        layoutParams.topMargin = iK5;
        layoutParams.leftMargin = iK6;
        iVar.setLayoutParams(layoutParams);
        surfaceView2.setLayoutParams(new FrameLayout.LayoutParams(iK3, iK4));
        surfaceView2.setImportantForAccessibility(4);
        iVar.addView(surfaceView2);
        iVar.setOnDescendantFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.flutter.plugin.platform.l
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z2) {
                switch (i5) {
                    case 0:
                        int i6 = gVar.f3441a;
                        r rVar2 = rVar;
                        if (!z2) {
                            io.flutter.plugin.editing.m mVar = rVar2.f3206p;
                            if (mVar != null) {
                                mVar.b(i6);
                            }
                            break;
                        } else {
                            p031l1.i iVar3 = (p031l1.i) rVar2.f3207q.f275k;
                            if (iVar3 != null) {
                                iVar3.a("viewFocused", Integer.valueOf(i6), null);
                                break;
                            }
                        }
                        break;
                    default:
                        if (z2) {
                            C.d dVar = rVar.f3207q;
                            int i7 = gVar.f3441a;
                            p031l1.i iVar4 = (p031l1.i) dVar.f275k;
                            if (iVar4 != null) {
                                iVar4.a("viewFocused", Integer.valueOf(i7), null);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        rVar.m.addView(iVar);
        sparseArray.append(i2, iVar);
        return j2;
    }

    @Override // p028k1.j
    public boolean M() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [io.flutter.plugin.platform.m, java.lang.Runnable] */
    @Override // p028k1.j
    public void N(p028k1.i iVar, final E.w wVar) {
        h hVar;
        r rVar = (r) this.f3172k;
        int iK = rVar.k(iVar.f3466b);
        int iK2 = rVar.k(iVar.f3467c);
        int i2 = iVar.f3465a;
        if (!rVar.n(i2)) {
            g gVar = (g) rVar.f3211u.get(i2);
            i iVar2 = (i) rVar.f3214x.get(i2);
            if (gVar == null || iVar2 == null) {
                Log.e("PlatformViewsController", "Resizing unknown platform view with id: " + i2);
                return;
            }
            if ((iK > iVar2.getRenderTargetWidth() || iK2 > iVar2.getRenderTargetHeight()) && (hVar = iVar2.f3160f) != null) {
                hVar.a(iK, iK2);
            }
            ViewGroup.LayoutParams layoutParams = iVar2.getLayoutParams();
            layoutParams.width = iK;
            layoutParams.height = iK2;
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams).gravity = 51;
            }
            iVar2.setLayoutParams(layoutParams);
            SurfaceView surfaceView = ((r1.a) gVar).f4644a;
            if (surfaceView != null) {
                ViewGroup.LayoutParams layoutParams2 = surfaceView.getLayoutParams();
                layoutParams2.width = iK;
                layoutParams2.height = iK2;
                surfaceView.setLayoutParams(layoutParams2);
            }
            int iRound = (int) Math.round(((double) iVar2.getRenderTargetWidth()) / ((double) rVar.e()));
            int iRound2 = (int) Math.round(((double) iVar2.getRenderTargetHeight()) / ((double) rVar.e()));
            p028k1.k kVar = (p028k1.k) wVar.f606k;
            HashMap map = new HashMap();
            map.put("width", Double.valueOf(iRound));
            map.put("height", Double.valueOf(iRound2));
            kVar.d(map);
            return;
        }
        final float fE = rVar.e();
        final C c2 = (C) rVar.f3209s.get(Integer.valueOf(i2));
        io.flutter.plugin.editing.m mVar = rVar.f3206p;
        if (mVar != null) {
            if (mVar.f3116e.f3110a == 3) {
                mVar.f3126p = true;
            }
            SingleViewPresentation singleViewPresentation = c2.f3132a;
            if (singleViewPresentation != null && singleViewPresentation.getView() != null) {
                c2.f3132a.getView().getClass();
            }
        }
        ?? r3 = new Runnable() { // from class: io.flutter.plugin.platform.m
            @Override // java.lang.Runnable
            public final void run() {
                r rVar2 = (r) this.f3168j.f3172k;
                io.flutter.plugin.editing.m mVar2 = rVar2.f3206p;
                C c3 = c2;
                if (mVar2 != null) {
                    if (mVar2.f3116e.f3110a == 3) {
                        mVar2.f3126p = false;
                    }
                    SingleViewPresentation singleViewPresentation2 = c3.f3132a;
                    if (singleViewPresentation2 != null && singleViewPresentation2.getView() != null) {
                        c3.f3132a.getView().getClass();
                    }
                }
                double dE = rVar2.f3203l == null ? fE : rVar2.e();
                int iRound3 = (int) Math.round(((double) c3.f3137f.getWidth()) / dE);
                int iRound4 = (int) Math.round(((double) c3.f3137f.getHeight()) / dE);
                p028k1.k kVar2 = (p028k1.k) wVar.f606k;
                HashMap map2 = new HashMap();
                map2.put("width", Double.valueOf(iRound3));
                map2.put("height", Double.valueOf(iRound4));
                kVar2.d(map2);
            }
        };
        h hVar2 = c2.f3137f;
        if (iK == hVar2.getWidth() && iK2 == c2.f3137f.getHeight()) {
            c2.a().postDelayed(r3, 0L);
            return;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            SurfaceView surfaceViewA = c2.a();
            hVar2.a(iK, iK2);
            c2.f3139h.resize(iK, iK2, c2.f3135d);
            c2.f3139h.setSurface(hVar2.getSurface());
            surfaceViewA.postDelayed(r3, 0L);
            return;
        }
        boolean zIsFocused = c2.a().isFocused();
        w wVarDetachState = c2.f3132a.detachState();
        c2.f3139h.setSurface(null);
        c2.f3139h.release();
        DisplayManager displayManager = (DisplayManager) c2.f3133b.getSystemService("display");
        hVar2.a(iK, iK2);
        c2.f3139h = displayManager.createVirtualDisplay("flutter-vd#" + c2.f3136e, iK, iK2, c2.f3135d, hVar2.getSurface(), 0, C.f3131i, null);
        SurfaceView surfaceViewA2 = c2.a();
        surfaceViewA2.addOnAttachStateChangeListener(new N0.i(surfaceViewA2, (m) r3));
        SingleViewPresentation singleViewPresentation2 = new SingleViewPresentation(c2.f3133b, c2.f3139h.getDisplay(), c2.f3134c, wVarDetachState, c2.f3138g, zIsFocused);
        singleViewPresentation2.show();
        c2.f3132a.cancel();
        c2.f3132a = singleViewPresentation2;
    }

    @Override // io.flutter.plugin.platform.h
    public void a(int i2, int i3) {
        ((TextureRegistry$SurfaceProducer) this.f3172k).setSize(i2, i3);
    }

    public void b(p028k1.g gVar) {
        q qVar = (q) this.f3172k;
        n nVar = qVar.f3178j;
        String str = gVar.f3442b;
        int i2 = gVar.f3441a;
        r1.b bVar = (r1.b) ((HashMap) nVar.f3172k).get(str);
        if (bVar == null) {
            throw new IllegalStateException("Trying to create a platform view of unregistered type: " + str);
        }
        ByteBuffer byteBuffer = gVar.f3449i;
        Object objB = byteBuffer != null ? bVar.f4645a.b(byteBuffer) : null;
        AbstractActivityC0114e abstractActivityC0114e = qVar.f3180l;
        p043q1.h hVar = (p043q1.h) objB;
        Objects.requireNonNull(hVar);
        r1.a aVar = new r1.a(abstractActivityC0114e, ((p043q1.o) ((LongSparseArray) bVar.f4646b.f606k).get(hVar.f4465a.longValue())).f4479d);
        SurfaceView surfaceView = aVar.f4644a;
        if (surfaceView == null) {
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        surfaceView.setLayoutDirection(gVar.f3447g);
        qVar.f3185r.put(i2, aVar);
    }

    public CharSequence c(p028k1.d dVar) {
        Activity activity = (Activity) ((C0004d) this.f3172k).f485l;
        ClipboardManager clipboardManager = (ClipboardManager) activity.getSystemService("clipboard");
        CharSequence charSequence = null;
        if (clipboardManager.hasPrimaryClip()) {
            try {
                try {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null) {
                        if (dVar != null) {
                            if (dVar == p028k1.d.f3429j) {
                            }
                        }
                        ClipData.Item itemAt = primaryClip.getItemAt(0);
                        CharSequence text = itemAt.getText();
                        if (text != null) {
                            return text;
                        }
                        try {
                            Uri uri = itemAt.getUri();
                            if (uri == null) {
                                Log.w("PlatformPlugin", "Clipboard item contained no textual content nor a URI to retrieve it from.");
                                return null;
                            }
                            String scheme = uri.getScheme();
                            if (!scheme.equals("content")) {
                                Log.w("PlatformPlugin", "Clipboard item contains a Uri with scheme '" + scheme + "'that is unhandled.");
                                return null;
                            }
                            AssetFileDescriptor assetFileDescriptorOpenTypedAssetFileDescriptor = activity.getContentResolver().openTypedAssetFileDescriptor(uri, "text/*", null);
                            CharSequence charSequenceCoerceToText = itemAt.coerceToText(activity);
                            if (assetFileDescriptorOpenTypedAssetFileDescriptor == null) {
                                return charSequenceCoerceToText;
                            }
                            try {
                                assetFileDescriptorOpenTypedAssetFileDescriptor.close();
                                return charSequenceCoerceToText;
                            } catch (IOException e2) {
                                charSequence = charSequenceCoerceToText;
                                e = e2;
                                Log.w("PlatformPlugin", "Failed to close AssetFileDescriptor while trying to read text from URI.", e);
                                return charSequence;
                            }
                        } catch (IOException e3) {
                            e = e3;
                            charSequence = text;
                        }
                    }
                } catch (IOException e4) {
                    e = e4;
                }
            } catch (FileNotFoundException unused) {
                Log.w("PlatformPlugin", "Clipboard text was unable to be received from content URI.");
                return charSequence;
            } catch (SecurityException e5) {
                Log.w("PlatformPlugin", "Attempted to get clipboard data that requires additional permission(s).\nSee the exception details for which permission(s) are required, and consider adding them to your Android Manifest as described in:\nhttps://developer.android.com/guide/topics/permissions/overview", e5);
                return charSequence;
            }
        }
        return null;
    }

    public void d(ArrayList arrayList) {
        C0004d c0004d = (C0004d) this.f3172k;
        if (c0004d.f484k) {
            c0004d.f484k = false;
            p012e1.d.G(((Activity) c0004d.f485l).getWindow(), true);
        }
        int i2 = arrayList.isEmpty() ? 5894 : 1798;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            int iOrdinal = ((p028k1.f) arrayList.get(i3)).ordinal();
            if (iOrdinal == 0) {
                i2 &= -5;
            } else if (iOrdinal == 1) {
                i2 &= -515;
            }
        }
        c0004d.f483j = i2;
        c0004d.j();
    }

    public void e(int i2) {
        int i3;
        C0004d c0004d = (C0004d) this.f3172k;
        Activity activity = (Activity) c0004d.f485l;
        if (i2 != 4 && c0004d.f484k) {
            c0004d.f484k = false;
            p012e1.d.G(activity.getWindow(), true);
        }
        if (i2 == 1) {
            i3 = 1798;
        } else if (i2 == 2) {
            i3 = 3846;
        } else {
            if (i2 != 3) {
                if (i2 != 4 || Build.VERSION.SDK_INT < 29) {
                    return;
                }
                c0004d.f484k = true;
                activity.getWindow().getDecorView().setSystemUiVisibility(0);
                p012e1.d.G(activity.getWindow(), false);
                p028k1.e eVar = (p028k1.e) c0004d.f487o;
                if (eVar != null) {
                    c0004d.i(eVar);
                    return;
                }
                return;
            }
            i3 = 5894;
        }
        c0004d.f483j = i3;
        c0004d.j();
    }

    public void f(int i2) {
        View decorView = ((Activity) ((C0004d) this.f3172k).f485l).getWindow().getDecorView();
        switch (C0.c.a(i2)) {
            case 0:
                decorView.performHapticFeedback(0);
                break;
            case 1:
                decorView.performHapticFeedback(1);
                break;
            case 2:
                decorView.performHapticFeedback(3);
                break;
            case 3:
                decorView.performHapticFeedback(6);
                break;
            case 4:
                decorView.performHapticFeedback(4);
                break;
            case 5:
                if (Build.VERSION.SDK_INT >= 30) {
                    decorView.performHapticFeedback(16);
                }
                break;
            case 6:
                if (Build.VERSION.SDK_INT >= 30) {
                    decorView.performHapticFeedback(3);
                }
                break;
            case 7:
                if (Build.VERSION.SDK_INT >= 30) {
                    decorView.performHapticFeedback(17);
                }
                break;
        }
    }

    @Override // io.flutter.plugin.platform.h
    public int getHeight() {
        return ((TextureRegistry$SurfaceProducer) this.f3172k).getHeight();
    }

    @Override // io.flutter.plugin.platform.h
    public long getId() {
        return ((TextureRegistry$SurfaceProducer) this.f3172k).id();
    }

    @Override // io.flutter.plugin.platform.h
    public Surface getSurface() {
        return ((TextureRegistry$SurfaceProducer) this.f3172k).getSurface();
    }

    @Override // io.flutter.plugin.platform.h
    public int getWidth() {
        return ((TextureRegistry$SurfaceProducer) this.f3172k).getWidth();
    }

    @Override // p028k1.j
    public void h(boolean z2) {
        ((r) this.f3172k).f3195A = z2;
    }

    @Override // p028k1.j
    public void l(int i2, double d2, double d3) {
        r rVar = (r) this.f3172k;
        if (rVar.n(i2)) {
            return;
        }
        i iVar = (i) rVar.f3214x.get(i2);
        if (iVar == null) {
            Log.e("PlatformViewsController", "Setting offset for unknown platform view with id: " + i2);
            return;
        }
        int iK = rVar.k(d2);
        int iK2 = rVar.k(d3);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) iVar.getLayoutParams();
        layoutParams.topMargin = iK;
        layoutParams.leftMargin = iK2;
        layoutParams.gravity = 51;
        iVar.setLayoutParams(layoutParams);
    }

    @Override // p028k1.j
    public void m(int i2, int i3) {
        SurfaceView surfaceViewA;
        switch (this.f3171j) {
            case 0:
                r rVar = (r) this.f3172k;
                if (i3 != 0 && i3 != 1) {
                    throw new IllegalStateException("Trying to set unknown direction value: " + i3 + "(view id: " + i2 + ")");
                }
                if (rVar.n(i2)) {
                    surfaceViewA = ((C) rVar.f3209s.get(Integer.valueOf(i2))).a();
                } else {
                    g gVar = (g) rVar.f3211u.get(i2);
                    if (gVar == null) {
                        Log.e("PlatformViewsController", "Setting direction to an unknown view with id: " + i2);
                        return;
                    }
                    surfaceViewA = ((r1.a) gVar).f4644a;
                }
                if (surfaceViewA != null) {
                    surfaceViewA.setLayoutDirection(i3);
                    return;
                }
                Log.e("PlatformViewsController", "Setting direction to a null view with id: " + i2);
                return;
            default:
                g gVar2 = (g) ((q) this.f3172k).f3185r.get(i2);
                if (gVar2 == null) {
                    Log.e("PlatformViewsController2", "Setting direction to an unknown view with id: " + i2);
                    return;
                }
                SurfaceView surfaceView = ((r1.a) gVar2).f4644a;
                if (surfaceView != null) {
                    surfaceView.setLayoutDirection(i3);
                    return;
                }
                Log.e("PlatformViewsController2", "Setting direction to a null view with id: " + i2);
                return;
        }
    }

    @Override // p028k1.j
    public void r(p028k1.g gVar) {
        r rVar = (r) this.f3172k;
        r.a(rVar, gVar);
        if (rVar.f3204n.IsSurfaceControlEnabled()) {
            throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
        }
        rVar.b(gVar, false);
        if (rVar.f3204n.IsSurfaceControlEnabled()) {
            throw new IllegalStateException("Trying to create a Hybrid Composition view with HC++ enabled.");
        }
    }

    @Override // io.flutter.plugin.platform.h
    public void release() {
        ((TextureRegistry$SurfaceProducer) this.f3172k).release();
        this.f3172k = null;
    }

    @Override // io.flutter.plugin.platform.h
    public void scheduleFrame() {
        ((TextureRegistry$SurfaceProducer) this.f3172k).scheduleFrame();
    }

    @Override // p028k1.j
    public void v(p028k1.h hVar) {
        switch (this.f3171j) {
            case 0:
                int i2 = hVar.f3450a;
                r rVar = (r) this.f3172k;
                float f2 = rVar.f3203l.getResources().getDisplayMetrics().density;
                if (!rVar.n(i2)) {
                    g gVar = (g) rVar.f3211u.get(i2);
                    if (gVar == null) {
                        Log.e("PlatformViewsController", "Sending touch to an unknown view with id: " + i2);
                    } else {
                        SurfaceView surfaceView = ((r1.a) gVar).f4644a;
                        if (surfaceView == null) {
                            Log.e("PlatformViewsController", "Sending touch to a null view with id: " + i2);
                        } else {
                            surfaceView.dispatchTouchEvent(rVar.j(f2, hVar, false));
                        }
                    }
                    break;
                } else {
                    C c2 = (C) rVar.f3209s.get(Integer.valueOf(i2));
                    MotionEvent motionEventJ = rVar.j(f2, hVar, true);
                    SingleViewPresentation singleViewPresentation = c2.f3132a;
                    if (singleViewPresentation != null) {
                        singleViewPresentation.dispatchTouchEvent(motionEventJ);
                        break;
                    }
                }
                break;
            default:
                int i3 = hVar.f3450a;
                q qVar = (q) this.f3172k;
                float f3 = qVar.f3180l.getResources().getDisplayMetrics().density;
                g gVar2 = (g) qVar.f3185r.get(i3);
                if (gVar2 == null) {
                    Log.e("PlatformViewsController2", "Sending touch to an unknown view with id: " + i3);
                } else {
                    SurfaceView surfaceView2 = ((r1.a) gVar2).f4644a;
                    if (surfaceView2 == null) {
                        Log.e("PlatformViewsController2", "Sending touch to a null view with id: " + i3);
                    } else {
                        long j2 = hVar.f3464p;
                        int i4 = hVar.f3454e;
                        MotionEvent motionEventA0 = qVar.f3187t.a0(new p001a1.D(j2));
                        List<List> list = (List) hVar.f3456g;
                        ArrayList arrayList = new ArrayList();
                        for (List list2 : list) {
                            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
                            pointerCoords.orientation = (float) ((Double) list2.get(0)).doubleValue();
                            pointerCoords.pressure = (float) ((Double) list2.get(1)).doubleValue();
                            pointerCoords.size = (float) ((Double) list2.get(2)).doubleValue();
                            double d2 = f3;
                            pointerCoords.toolMajor = (float) (((Double) list2.get(3)).doubleValue() * d2);
                            pointerCoords.toolMinor = (float) (((Double) list2.get(4)).doubleValue() * d2);
                            pointerCoords.touchMajor = (float) (((Double) list2.get(5)).doubleValue() * d2);
                            pointerCoords.touchMinor = (float) (((Double) list2.get(6)).doubleValue() * d2);
                            pointerCoords.x = (float) (((Double) list2.get(7)).doubleValue() * d2);
                            pointerCoords.y = (float) (((Double) list2.get(8)).doubleValue() * d2);
                            arrayList.add(pointerCoords);
                        }
                        MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) arrayList.toArray(new MotionEvent.PointerCoords[i4]);
                        if (motionEventA0 == null) {
                            List<List> list3 = (List) hVar.f3455f;
                            ArrayList arrayList2 = new ArrayList();
                            for (List list4 : list3) {
                                MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
                                pointerProperties.id = ((Integer) list4.get(0)).intValue();
                                pointerProperties.toolType = ((Integer) list4.get(1)).intValue();
                                arrayList2.add(pointerProperties);
                            }
                            motionEventA0 = MotionEvent.obtain(hVar.f3451b.longValue(), hVar.f3452c.longValue(), hVar.f3453d, hVar.f3454e, (MotionEvent.PointerProperties[]) arrayList2.toArray(new MotionEvent.PointerProperties[i4]), pointerCoordsArr, hVar.f3457h, hVar.f3458i, hVar.f3459j, hVar.f3460k, hVar.f3461l, hVar.m, hVar.f3462n, hVar.f3463o);
                        } else if (pointerCoordsArr.length >= 1) {
                            motionEventA0.offsetLocation(pointerCoordsArr[0].x - motionEventA0.getX(), pointerCoordsArr[0].y - motionEventA0.getY());
                        }
                        surfaceView2.dispatchTouchEvent(motionEventA0);
                    }
                }
                break;
        }
    }

    @Override // p028k1.j
    public void y(int i2) {
        SurfaceView surfaceViewA;
        switch (this.f3171j) {
            case 0:
                r rVar = (r) this.f3172k;
                if (rVar.n(i2)) {
                    surfaceViewA = ((C) rVar.f3209s.get(Integer.valueOf(i2))).a();
                } else {
                    g gVar = (g) rVar.f3211u.get(i2);
                    if (gVar == null) {
                        Log.e("PlatformViewsController", "Clearing focus on an unknown view with id: " + i2);
                    } else {
                        surfaceViewA = ((r1.a) gVar).f4644a;
                    }
                }
                if (surfaceViewA != null) {
                    surfaceViewA.clearFocus();
                } else {
                    Log.e("PlatformViewsController", "Clearing focus on a null view with id: " + i2);
                }
                break;
            default:
                g gVar2 = (g) ((q) this.f3172k).f3185r.get(i2);
                if (gVar2 != null) {
                    SurfaceView surfaceView = ((r1.a) gVar2).f4644a;
                    if (surfaceView != null) {
                        surfaceView.clearFocus();
                    } else {
                        Log.e("PlatformViewsController2", "Clearing focus on a null view with id: " + i2);
                    }
                } else {
                    Log.e("PlatformViewsController2", "Clearing focus on an unknown view with id: " + i2);
                }
                break;
        }
    }

    public n(int i2) {
        this.f3171j = i2;
        switch (i2) {
            case 4:
                break;
            default:
                this.f3172k = new HashMap();
                break;
        }
    }
}
