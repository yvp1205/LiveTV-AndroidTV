package io.flutter.view;

import android.opengl.Matrix;
import android.os.Build;
import android.view.SurfaceView;
import android.view.accessibility.AccessibilityEvent;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c implements p004b1.k, p004b1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f3243a;

    public /* synthetic */ c(Object obj) {
        this.f3243a = obj;
    }

    /* JADX WARN: Code duplicated, block: B:228:0x04dc  */
    public void a(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
        int i2;
        int i3;
        m mVar;
        m mVar2;
        int i4;
        int i5;
        m mVar3;
        String str;
        float f2;
        float f3;
        SurfaceView surfaceViewT;
        Integer num;
        SurfaceView surfaceViewT2;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        for (ByteBuffer byteBuffer2 : byteBufferArr) {
            byteBuffer2.order(ByteOrder.LITTLE_ENDIAN);
        }
        n nVar = (n) this.f3243a;
        HashMap map = nVar.f3348g;
        io.flutter.plugin.platform.j jVar = nVar.f3346e;
        ArrayList arrayList = nVar.f3357q;
        ArrayList arrayList2 = new ArrayList();
        while (true) {
            i2 = 16;
            if (!byteBuffer.hasRemaining()) {
                break;
            }
            m mVarC = nVar.c(byteBuffer.getInt());
            ArrayList arrayList3 = mVarC.f3306X;
            n nVar2 = mVarC.f3309a;
            mVarC.f3291H = true;
            mVarC.f3297N = mVarC.f3330r;
            mVarC.f3298O = mVarC.f3328p;
            mVarC.f3292I = mVarC.f3312c;
            mVarC.f3293J = mVarC.f3314d;
            mVarC.f3294K = mVarC.f3320g;
            mVarC.f3295L = mVarC.f3321h;
            mVarC.f3296M = mVarC.f3325l;
            mVarC.f3312c = byteBuffer.getLong();
            mVarC.f3314d = byteBuffer.getInt();
            mVarC.f3316e = byteBuffer.getInt();
            mVarC.f3318f = byteBuffer.getInt();
            mVarC.f3320g = byteBuffer.getInt();
            mVarC.f3321h = byteBuffer.getInt();
            mVarC.f3322i = byteBuffer.getInt();
            mVarC.f3323j = byteBuffer.getInt();
            mVarC.f3324k = byteBuffer.getInt();
            byteBuffer.getInt();
            mVarC.f3325l = byteBuffer.getFloat();
            mVarC.m = byteBuffer.getFloat();
            mVarC.f3326n = byteBuffer.getFloat();
            mVarC.f3288E = byteBuffer.getInt();
            mVarC.f3327o = n.d(byteBuffer, strArr);
            mVarC.f3328p = n.d(byteBuffer, strArr);
            mVarC.f3329q = m.d(byteBuffer, byteBufferArr);
            mVarC.f3330r = n.d(byteBuffer, strArr);
            mVarC.f3331s = m.d(byteBuffer, byteBufferArr);
            mVarC.f3332t = n.d(byteBuffer, strArr);
            mVarC.f3333u = m.d(byteBuffer, byteBufferArr);
            mVarC.f3334v = n.d(byteBuffer, strArr);
            mVarC.f3335w = m.d(byteBuffer, byteBufferArr);
            mVarC.f3336x = n.d(byteBuffer, strArr);
            mVarC.f3337y = m.d(byteBuffer, byteBufferArr);
            mVarC.f3338z = n.d(byteBuffer, strArr);
            mVarC.f3284A = n.d(byteBuffer, strArr);
            mVarC.f3285B = n.d(byteBuffer, strArr);
            mVarC.f3286C = n.d(byteBuffer, strArr);
            mVarC.f3287D = n.d(byteBuffer, strArr);
            mVarC.f3289F = byteBuffer.getInt();
            byteBuffer.getInt();
            mVarC.f3299P = byteBuffer.getFloat();
            mVarC.f3300Q = byteBuffer.getFloat();
            mVarC.f3301R = byteBuffer.getFloat();
            mVarC.f3302S = byteBuffer.getFloat();
            float[] fArr = mVarC.f3303T;
            if (fArr == null) {
                fArr = new float[16];
            }
            for (int i6 = 0; i6 < 16; i6++) {
                fArr[i6] = byteBuffer.getFloat();
            }
            mVarC.f3303T = fArr;
            float[] fArr2 = mVarC.f3304U;
            if (fArr2 == null) {
                fArr2 = new float[16];
            }
            for (int i7 = 0; i7 < 16; i7++) {
                fArr2[i7] = byteBuffer.getFloat();
            }
            mVarC.f3304U = fArr2;
            mVarC.f3311b0 = true;
            mVarC.f3315d0 = true;
            int i8 = byteBuffer.getInt();
            ArrayList arrayList4 = mVarC.W;
            arrayList4.clear();
            for (int i9 = 0; i9 < i8; i9++) {
                m mVarC2 = nVar2.c(byteBuffer.getInt());
                mVarC2.f3305V = mVarC;
                arrayList4.add(mVarC2);
            }
            int i10 = byteBuffer.getInt();
            arrayList3.clear();
            for (int i11 = 0; i11 < i10; i11++) {
                m mVarC3 = nVar2.c(byteBuffer.getInt());
                mVarC3.f3305V = mVarC;
                arrayList3.add(mVarC3);
            }
            int i12 = byteBuffer.getInt();
            if (i12 == 0) {
                mVarC.f3307Y = null;
            } else {
                ArrayList arrayList5 = mVarC.f3307Y;
                if (arrayList5 == null) {
                    mVarC.f3307Y = new ArrayList(i12);
                } else {
                    arrayList5.clear();
                }
                for (int i13 = 0; i13 < i12; i13++) {
                    j jVarB = nVar2.b(byteBuffer.getInt());
                    int i14 = jVarB.f3276c;
                    if (i14 == 1) {
                        mVarC.f3308Z = jVarB;
                    } else if (i14 == 2) {
                        mVarC.a0 = jVarB;
                    } else {
                        mVarC.f3307Y.add(jVarB);
                    }
                    mVarC.f3307Y.add(jVarB);
                }
            }
            if (!mVarC.h(14)) {
                if (mVarC.h(6)) {
                    nVar.f3354n = mVarC;
                }
                if (mVarC.f3291H) {
                    arrayList2.add(mVarC);
                }
                int i15 = mVarC.f3322i;
                if (i15 != -1 && !jVar.n(i15) && (surfaceViewT2 = jVar.t(mVarC.f3322i)) != null) {
                    surfaceViewT2.setImportantForAccessibility(0);
                }
            }
        }
        HashSet hashSet = new HashSet();
        m mVar4 = (m) map.get(0);
        ArrayList arrayList6 = new ArrayList();
        if (mVar4 != null) {
            float[] fArr3 = new float[16];
            Matrix.setIdentityM(fArr3, 0);
            mVar4.l(fArr3, hashSet, false, false);
            mVar4.a(arrayList6);
        }
        int size = arrayList6.size();
        m mVar5 = null;
        int i16 = 0;
        while (i16 < size) {
            Object obj = arrayList6.get(i16);
            i16++;
            m mVar6 = (m) obj;
            if (!arrayList.contains(Integer.valueOf(mVar6.f3310b))) {
                mVar5 = mVar6;
            }
        }
        if (mVar5 == null && !arrayList6.isEmpty()) {
            mVar5 = (m) arrayList6.get(arrayList6.size() - 1);
        }
        int i17 = 28;
        if (mVar5 != null && (mVar5.f3310b != nVar.f3358r || arrayList6.size() != arrayList.size())) {
            nVar.f3358r = mVar5.f3310b;
            String strC = mVar5.c();
            if (strC == null) {
                strC = " ";
            }
            if (Build.VERSION.SDK_INT >= 28) {
                nVar.f3342a.setAccessibilityPaneTitle(strC);
            } else {
                AccessibilityEvent accessibilityEventE = nVar.e(mVar5.f3310b, 32);
                accessibilityEventE.getText().add(strC);
                nVar.i(accessibilityEventE);
            }
        }
        arrayList.clear();
        int size2 = arrayList6.size();
        int i18 = 0;
        while (i18 < size2) {
            Object obj2 = arrayList6.get(i18);
            i18++;
            arrayList.add(Integer.valueOf(((m) obj2).f3310b));
        }
        Iterator it = map.entrySet().iterator();
        while (true) {
            i3 = 4;
            if (!it.hasNext()) {
                break;
            }
            m mVar7 = (m) ((Map.Entry) it.next()).getValue();
            if (!hashSet.contains(mVar7)) {
                mVar7.f3305V = null;
                if (mVar7.f3322i != -1 && (num = nVar.f3351j) != null && nVar.f3345d.platformViewOfNode(num.intValue()) == jVar.t(mVar7.f3322i)) {
                    nVar.h(nVar.f3351j.intValue(), 65536);
                    nVar.f3351j = null;
                }
                int i19 = mVar7.f3322i;
                if (i19 != -1 && (surfaceViewT = jVar.t(i19)) != null) {
                    surfaceViewT.setImportantForAccessibility(4);
                }
                m mVar8 = nVar.f3350i;
                if (mVar8 == mVar7) {
                    nVar.h(mVar8.f3310b, 65536);
                    nVar.f3350i = null;
                }
                if (nVar.f3354n == mVar7) {
                    nVar.f3354n = null;
                }
                if (nVar.f3356p == mVar7) {
                    nVar.f3356p = null;
                }
                it.remove();
            }
        }
        int i20 = 0;
        nVar.j(0, 1);
        int size3 = arrayList2.size();
        int i21 = 0;
        while (i21 < size3) {
            Object obj3 = arrayList2.get(i21);
            i21++;
            m mVar9 = (m) obj3;
            if (!Float.isNaN(mVar9.f3325l) && !Float.isNaN(mVar9.f3296M) && mVar9.f3296M != mVar9.f3325l) {
                AccessibilityEvent accessibilityEventE2 = nVar.e(mVar9.f3310b, 4096);
                float f4 = mVar9.f3325l;
                float f5 = mVar9.m;
                if (Float.isInfinite(f5)) {
                    if (f4 > 70000.0f) {
                        f4 = 70000.0f;
                    }
                    f5 = 100000.0f;
                }
                if (Float.isInfinite(mVar9.f3326n)) {
                    f2 = f5 + 100000.0f;
                    if (f4 < -70000.0f) {
                        f4 = -70000.0f;
                    }
                    f3 = f4 + 100000.0f;
                } else {
                    float f6 = mVar9.f3326n;
                    f2 = f5 - f6;
                    f3 = f4 - f6;
                }
                int i22 = mVar9.f3293J;
                if ((i22 & 16) != 0 || (i22 & 32) != 0) {
                    accessibilityEventE2.setScrollY((int) f3);
                    accessibilityEventE2.setMaxScrollY((int) f2);
                } else if ((i22 & 4) != 0 || (i22 & 8) != 0) {
                    accessibilityEventE2.setScrollX((int) f3);
                    accessibilityEventE2.setMaxScrollX((int) f2);
                }
                int i23 = mVar9.f3323j;
                if (i23 > 0) {
                    accessibilityEventE2.setItemCount(i23);
                    accessibilityEventE2.setFromIndex(mVar9.f3324k);
                    ArrayList arrayList7 = mVar9.f3306X;
                    int size4 = arrayList7.size();
                    int i24 = i20;
                    int i25 = i24;
                    while (i25 < size4) {
                        Object obj4 = arrayList7.get(i25);
                        i25++;
                        if (!((m) obj4).h(14)) {
                            i24++;
                        }
                    }
                    accessibilityEventE2.setToIndex((mVar9.f3324k + i24) - 1);
                }
                nVar.i(accessibilityEventE2);
            }
            if (mVar9.h(i2) && (((str = mVar9.f3328p) != null || mVar9.f3298O != null) && (str == null || !str.equals(mVar9.f3298O)))) {
                nVar.j(mVar9.f3310b, 1);
            }
            if (Build.VERSION.SDK_INT >= 36) {
                if (mVar9.f3291H && (mVar9.h(2) != mVar9.f(2) || mVar9.h(26) != mVar9.f(26) || mVar9.h(18) != mVar9.f(18))) {
                    nVar.j(mVar9.f3310b, 8192);
                }
                if (mVar9.f3291H && (mVar9.h(i17) != mVar9.f(i17) || mVar9.h(27) != mVar9.f(27))) {
                    nVar.j(mVar9.f3310b, 16384);
                }
            }
            m mVar10 = nVar.f3350i;
            if (mVar10 != null && mVar10.f3310b == mVar9.f3310b && !mVar9.f(3) && mVar9.h(3)) {
                AccessibilityEvent accessibilityEventE3 = nVar.e(mVar9.f3310b, i3);
                accessibilityEventE3.getText().add(mVar9.f3328p);
                nVar.i(accessibilityEventE3);
            }
            m mVar11 = nVar.f3354n;
            if (mVar11 == null || (i4 = mVar11.f3310b) != (i5 = mVar9.f3310b) || ((mVar3 = nVar.f3355o) != null && mVar3.f3310b == i4)) {
                if (mVar11 == null) {
                    nVar.f3355o = null;
                }
                mVar = nVar.f3354n;
                if (mVar == null && mVar.f3310b == mVar9.f3310b && mVar9.f(5) && mVar9.h(5) && ((mVar2 = nVar.f3350i) == null || mVar2.f3310b == nVar.f3354n.f3310b)) {
                    String str2 = mVar9.f3297N;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = mVar9.f3330r;
                    String str4 = str3 != null ? str3 : "";
                    AccessibilityEvent accessibilityEventE4 = nVar.e(mVar9.f3310b, i2);
                    accessibilityEventE4.setBeforeText(str2);
                    accessibilityEventE4.getText().add(str4);
                    int i26 = 0;
                    while (i26 < str2.length() && i26 < str4.length() && str2.charAt(i26) == str4.charAt(i26)) {
                        i26++;
                    }
                    if (i26 < str2.length() || i26 < str4.length()) {
                        accessibilityEventE4.setFromIndex(i26);
                        int length = str2.length() - 1;
                        int length2 = str4.length() - 1;
                        while (length >= i26 && length2 >= i26 && str2.charAt(length) == str4.charAt(length2)) {
                            length--;
                            length2--;
                        }
                        accessibilityEventE4.setRemovedCount((length - i26) + 1);
                        accessibilityEventE4.setAddedCount((length2 - i26) + 1);
                    } else {
                        accessibilityEventE4 = null;
                    }
                    if (accessibilityEventE4 != null) {
                        nVar.i(accessibilityEventE4);
                    }
                    if (mVar9.f3294K != mVar9.f3320g || mVar9.f3295L != mVar9.f3321h) {
                        AccessibilityEvent accessibilityEventE5 = nVar.e(mVar9.f3310b, 8192);
                        accessibilityEventE5.getText().add(str4);
                        accessibilityEventE5.setFromIndex(mVar9.f3320g);
                        accessibilityEventE5.setToIndex(mVar9.f3321h);
                        accessibilityEventE5.setItemCount(str4.length());
                        nVar.i(accessibilityEventE5);
                    }
                }
                i17 = 28;
                i3 = 4;
                i20 = 0;
                i2 = 16;
            } else {
                nVar.f3355o = mVar11;
                nVar.i(nVar.e(i5, 8));
            }
            mVar = nVar.f3354n;
            if (mVar == null) {
            }
            i17 = 28;
            i3 = 4;
            i20 = 0;
            i2 = 16;
        }
    }
}
