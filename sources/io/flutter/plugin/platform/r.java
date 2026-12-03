package io.flutter.plugin.platform;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import p001a1.AbstractActivityC0114e;
import p001a1.C0110a;

/* JADX INFO: loaded from: classes.dex */
public final class r implements j {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final Class[] f3194G = {SurfaceView.class};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final C.d f3198D;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C0110a f3202k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AbstractActivityC0114e f3203l;
    public p001a1.r m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.j f3205o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public io.flutter.plugin.editing.m f3206p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C.d f3207q;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public FlutterJNI f3204n = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f3215y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f3216z = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f3195A = true;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f3199E = false;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final n f3200F = new n(this, 0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final n f3201j = new n(2);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final HashMap f3209s = new HashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0117a f3208r = new C0117a();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final HashMap f3210t = new HashMap();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final SparseArray f3213w = new SparseArray();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final HashSet f3196B = new HashSet();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final HashSet f3197C = new HashSet();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final SparseArray f3214x = new SparseArray();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final SparseArray f3211u = new SparseArray();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final SparseArray f3212v = new SparseArray();

    public r() {
        if (C.d.f273n == null) {
            C.d.f273n = new C.d(16, (byte) 0);
        }
        this.f3198D = C.d.f273n;
    }

    public static void a(r rVar, p028k1.g gVar) {
        int i2 = gVar.f3447g;
        if (i2 == 0 || i2 == 1) {
            return;
        }
        throw new IllegalStateException("Trying to create a view with unknown direction value: " + i2 + "(view id: " + gVar.f3441a + ")");
    }

    public static h g(io.flutter.embedding.engine.renderer.j jVar) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29) {
            return i2 >= 29 ? new C0119c(jVar.c()) : new y(jVar.e());
        }
        TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducerD = jVar.d(i2 <= 34 ? 2 : 1);
        n nVar = new n(4);
        nVar.f3172k = textureRegistry$SurfaceProducerD;
        return nVar;
    }

    @Override // io.flutter.plugin.platform.j
    public final void C() {
        this.f3208r.f3142a = null;
    }

    public final r1.a b(p028k1.g gVar, boolean z2) {
        String str = gVar.f3442b;
        int i2 = gVar.f3441a;
        r1.b bVar = (r1.b) ((HashMap) this.f3201j.f3172k).get(str);
        if (bVar == null) {
            throw new IllegalStateException("Trying to create a platform view of unregistered type: " + str);
        }
        ByteBuffer byteBuffer = gVar.f3449i;
        Object objB = byteBuffer != null ? bVar.f4645a.b(byteBuffer) : null;
        Context mutableContextWrapper = z2 ? new MutableContextWrapper(this.f3203l) : this.f3203l;
        p043q1.h hVar = (p043q1.h) objB;
        Objects.requireNonNull(hVar);
        r1.a aVar = new r1.a(mutableContextWrapper, ((p043q1.o) ((LongSparseArray) bVar.f4646b.f606k).get(hVar.f4465a.longValue())).f4479d);
        SurfaceView surfaceView = aVar.f4644a;
        if (surfaceView == null) {
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        surfaceView.setLayoutDirection(gVar.f3447g);
        this.f3211u.put(i2, aVar);
        return aVar;
    }

    public final void c() {
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.f3213w;
            if (i2 >= sparseArray.size()) {
                return;
            }
            C0120d c0120d = (C0120d) sparseArray.valueAt(i2);
            c0120d.a();
            c0120d.f2601a.close();
            i2++;
        }
    }

    public final void d(boolean z2) {
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.f3213w;
            if (i2 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i2);
            C0120d c0120d = (C0120d) sparseArray.valueAt(i2);
            if (this.f3196B.contains(Integer.valueOf(iKeyAt))) {
                p004b1.c cVar = this.m.f2636i;
                if (cVar != null) {
                    c0120d.c(cVar.f2768b);
                }
                z2 &= c0120d.e();
            } else {
                if (!this.f3216z) {
                    c0120d.a();
                }
                c0120d.setVisibility(8);
                this.m.removeView(c0120d);
            }
            i2++;
        }
        int i3 = 0;
        while (true) {
            SparseArray sparseArray2 = this.f3212v;
            if (i3 >= sparseArray2.size()) {
                return;
            }
            int iKeyAt2 = sparseArray2.keyAt(i3);
            View view = (View) sparseArray2.get(iKeyAt2);
            if (!this.f3197C.contains(Integer.valueOf(iKeyAt2)) || (!z2 && this.f3195A)) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
            i3++;
        }
    }

    public final float e() {
        return this.f3203l.getResources().getDisplayMetrics().density;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, io.flutter.embedding.engine.renderer.m] */
    public final void f() {
        if (!this.f3195A || this.f3216z) {
            return;
        }
        p001a1.r rVar = this.m;
        rVar.f2632e.d();
        p001a1.j jVar = rVar.f2631d;
        if (jVar == null) {
            p001a1.j jVar2 = new p001a1.j(rVar.getContext(), rVar.getWidth(), rVar.getHeight(), 1);
            rVar.f2631d = jVar2;
            rVar.addView(jVar2);
        } else {
            jVar.g(rVar.getWidth(), rVar.getHeight());
        }
        rVar.f2633f = rVar.f2632e;
        p001a1.j jVar3 = rVar.f2631d;
        rVar.f2632e = jVar3;
        p004b1.c cVar = rVar.f2636i;
        if (cVar != null) {
            jVar3.c(cVar.f2768b);
        }
        this.f3216z = true;
    }

    public final void h() {
        for (C c2 : this.f3209s.values()) {
            h hVar = c2.f3137f;
            h hVar2 = c2.f3137f;
            int width = hVar.getWidth();
            int height = hVar2.getHeight();
            boolean zIsFocused = c2.a().isFocused();
            w wVarDetachState = c2.f3132a.detachState();
            c2.f3139h.setSurface(null);
            c2.f3139h.release();
            c2.f3139h = ((DisplayManager) c2.f3133b.getSystemService("display")).createVirtualDisplay("flutter-vd#" + c2.f3136e, width, height, c2.f3135d, hVar2.getSurface(), 0, C.f3131i, null);
            SingleViewPresentation singleViewPresentation = new SingleViewPresentation(c2.f3133b, c2.f3139h.getDisplay(), c2.f3134c, wVarDetachState, c2.f3138g, zIsFocused);
            singleViewPresentation.show();
            c2.f3132a.cancel();
            c2.f3132a = singleViewPresentation;
        }
    }

    @Override // io.flutter.plugin.platform.j
    public final void i(io.flutter.view.n nVar) {
        this.f3208r.f3142a = nVar;
    }

    public final MotionEvent j(float f2, p028k1.h hVar, boolean z2) {
        long j2 = hVar.f3464p;
        int i2 = hVar.f3454e;
        MotionEvent motionEventA0 = this.f3198D.a0(new p001a1.D(j2));
        List<List> list = (List) hVar.f3456g;
        ArrayList arrayList = new ArrayList();
        for (List list2 : list) {
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            pointerCoords.orientation = (float) ((Double) list2.get(0)).doubleValue();
            pointerCoords.pressure = (float) ((Double) list2.get(1)).doubleValue();
            pointerCoords.size = (float) ((Double) list2.get(2)).doubleValue();
            double d2 = f2;
            pointerCoords.toolMajor = (float) (((Double) list2.get(3)).doubleValue() * d2);
            pointerCoords.toolMinor = (float) (((Double) list2.get(4)).doubleValue() * d2);
            pointerCoords.touchMajor = (float) (((Double) list2.get(5)).doubleValue() * d2);
            pointerCoords.touchMinor = (float) (((Double) list2.get(6)).doubleValue() * d2);
            pointerCoords.x = (float) (((Double) list2.get(7)).doubleValue() * d2);
            pointerCoords.y = (float) (((Double) list2.get(8)).doubleValue() * d2);
            arrayList.add(pointerCoords);
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) arrayList.toArray(new MotionEvent.PointerCoords[i2]);
        List<List> list3 = (List) hVar.f3455f;
        ArrayList arrayList2 = new ArrayList();
        for (List list4 : list3) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            pointerProperties.id = ((Integer) list4.get(0)).intValue();
            pointerProperties.toolType = ((Integer) list4.get(1)).intValue();
            arrayList2.add(pointerProperties);
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = (MotionEvent.PointerProperties[]) arrayList2.toArray(new MotionEvent.PointerProperties[i2]);
        if (z2 || motionEventA0 == null) {
            return MotionEvent.obtain(hVar.f3451b.longValue(), hVar.f3452c.longValue(), hVar.f3453d, hVar.f3454e, pointerPropertiesArr, pointerCoordsArr, hVar.f3457h, hVar.f3458i, hVar.f3459j, hVar.f3460k, hVar.f3461l, hVar.m, hVar.f3462n, hVar.f3463o);
        }
        if (motionEventA0.getPointerCount() != i2 || motionEventA0.getAction() != hVar.f3453d) {
            return MotionEvent.obtain(motionEventA0.getDownTime(), motionEventA0.getEventTime(), hVar.f3453d, hVar.f3454e, pointerPropertiesArr, pointerCoordsArr, motionEventA0.getMetaState(), motionEventA0.getButtonState(), motionEventA0.getXPrecision(), motionEventA0.getYPrecision(), motionEventA0.getDeviceId(), motionEventA0.getEdgeFlags(), motionEventA0.getSource(), motionEventA0.getFlags());
        }
        if (pointerCoordsArr.length < 1) {
            return motionEventA0;
        }
        motionEventA0.offsetLocation(pointerCoordsArr[0].x - motionEventA0.getX(), pointerCoordsArr[0].y - motionEventA0.getY());
        return motionEventA0;
    }

    public final int k(double d2) {
        return (int) Math.round(d2 * ((double) e()));
    }

    @Override // io.flutter.plugin.platform.j
    public final boolean n(int i2) {
        return this.f3209s.containsKey(Integer.valueOf(i2));
    }

    @Override // io.flutter.plugin.platform.j
    public final SurfaceView t(int i2) {
        if (n(i2)) {
            return ((C) this.f3209s.get(Integer.valueOf(i2))).a();
        }
        g gVar = (g) this.f3211u.get(i2);
        if (gVar == null) {
            return null;
        }
        return ((r1.a) gVar).f4644a;
    }
}
