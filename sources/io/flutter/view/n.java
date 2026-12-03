package io.flutter.view;

import L.T;
import android.R;
import android.app.UiModeManager;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class n extends AccessibilityNodeProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f3342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C.p f3343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AccessibilityManager f3344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AccessibilityViewEmbedder f3345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.flutter.plugin.platform.j f3346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ContentResolver f3347f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f3348g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f3349h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m f3350i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f3351j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f3352k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3353l;
    public String m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public m f3354n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public m f3355o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public m f3356p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList f3357q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f3358r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public A.c f3359s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3360t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3361u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final d f3362v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final e f3363w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final i f3364x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final l f3365y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final k f3366z;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f3341C = C0.c.b(33);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final int f3339A = 267386881;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int f3340B = -1;

    public n(View view, C.p pVar, AccessibilityManager accessibilityManager, ContentResolver contentResolver, io.flutter.plugin.platform.j jVar) {
        AccessibilityViewEmbedder accessibilityViewEmbedder = new AccessibilityViewEmbedder(view, 65536);
        this.f3348g = new HashMap();
        this.f3349h = new HashMap();
        this.f3353l = 0;
        this.f3357q = new ArrayList();
        this.f3358r = 0;
        this.f3360t = false;
        this.f3361u = false;
        c cVar = new c(this);
        d dVar = new d(this);
        this.f3362v = dVar;
        int i2 = Build.VERSION.SDK_INT;
        i c0121a = i2 >= 34 ? new C0121a(this) : new A0.a(19);
        this.f3364x = c0121a;
        this.f3342a = view;
        this.f3343b = pVar;
        this.f3344c = accessibilityManager;
        this.f3347f = contentResolver;
        this.f3345d = accessibilityViewEmbedder;
        this.f3346e = jVar;
        pVar.f340l = cVar;
        ((FlutterJNI) pVar.f339k).setAccessibilityDelegate(cVar);
        dVar.onAccessibilityStateChanged(accessibilityManager.isEnabled());
        accessibilityManager.addAccessibilityStateChangeListener(dVar);
        e eVar = new e(this, accessibilityManager);
        this.f3363w = eVar;
        eVar.onTouchExplorationStateChanged(accessibilityManager.isTouchExplorationEnabled());
        accessibilityManager.addTouchExplorationStateChangeListener(eVar);
        this.f3353l |= 128;
        k kVar = new k(this);
        this.f3366z = kVar;
        n(kVar.f3247a, kVar.a());
        contentResolver.registerContentObserver(Settings.Global.getUriFor("transition_animation_scale"), false, kVar);
        if (i2 >= 31 && view.getResources() != null) {
            n(4, h.a(view.getResources().getConfiguration()));
        }
        l lVar = new l(this);
        this.f3365y = lVar;
        n(lVar.f3247a, lVar.a());
        contentResolver.registerContentObserver(Settings.Secure.getUriFor("accessibility_display_inversion_enabled"), false, lVar);
        if (i2 >= 34) {
            l();
            Context context = view.getContext();
            UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
            if (uiModeManager != null) {
                uiModeManager.addContrastChangeListener(context.getMainExecutor(), io.flutter.plugin.editing.h.d(c0121a));
            }
        }
        jVar.i(this);
    }

    public static String d(ByteBuffer byteBuffer, String[] strArr) {
        int i2 = byteBuffer.getInt();
        if (i2 == f3340B) {
            return null;
        }
        return strArr[i2];
    }

    public final boolean a(View view, View view2, AccessibilityEvent accessibilityEvent) {
        Integer recordFlutterId;
        AccessibilityViewEmbedder accessibilityViewEmbedder = this.f3345d;
        if (!accessibilityViewEmbedder.requestSendAccessibilityEvent(view, view2, accessibilityEvent) || (recordFlutterId = accessibilityViewEmbedder.getRecordFlutterId(view, accessibilityEvent)) == null) {
            return false;
        }
        int eventType = accessibilityEvent.getEventType();
        if (eventType == 8) {
            this.f3352k = recordFlutterId;
            this.f3354n = null;
            return true;
        }
        if (eventType == 128) {
            this.f3356p = null;
            return true;
        }
        if (eventType == 32768) {
            this.f3351j = recordFlutterId;
            this.f3350i = null;
            return true;
        }
        if (eventType != 65536) {
            return true;
        }
        this.f3352k = null;
        this.f3351j = null;
        return true;
    }

    public final j b(int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = this.f3349h;
        j jVar = (j) map.get(numValueOf);
        if (jVar != null) {
            return jVar;
        }
        j jVar2 = new j();
        jVar2.f3276c = -1;
        jVar2.f3275b = i2;
        jVar2.f3274a = f3339A + i2;
        map.put(Integer.valueOf(i2), jVar2);
        return jVar2;
    }

    public final m c(int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = this.f3348g;
        m mVar = (m) map.get(numValueOf);
        if (mVar != null) {
            return mVar;
        }
        m mVar2 = new m(this);
        mVar2.f3310b = i2;
        map.put(Integer.valueOf(i2), mVar2);
        return mVar2;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i2) {
        B.k kVar;
        boolean zH;
        int i3;
        String str;
        int i4;
        int i5;
        int i6 = 1;
        k(true);
        AccessibilityViewEmbedder accessibilityViewEmbedder = this.f3345d;
        if (i2 >= 65536) {
            return accessibilityViewEmbedder.createAccessibilityNodeInfo(i2);
        }
        HashMap map = this.f3348g;
        View view = this.f3342a;
        if (i2 == -1) {
            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(view);
            view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
            if (map.containsKey(0)) {
                accessibilityNodeInfoObtain.addChild(view, 0);
            }
            accessibilityNodeInfoObtain.setImportantForAccessibility(false);
            return accessibilityNodeInfoObtain;
        }
        m mVar = (m) map.get(Integer.valueOf(i2));
        if (mVar != null) {
            int i7 = mVar.f3322i;
            io.flutter.plugin.platform.j jVar = this.f3346e;
            if (i7 == -1 || !jVar.n(i7)) {
                AccessibilityNodeInfo accessibilityNodeInfoObtain2 = AccessibilityNodeInfo.obtain(view, i2);
                accessibilityNodeInfoObtain2.setImportantForAccessibility((mVar.h(12) || (mVar.e() == null && mVar.f3314d == 0)) ? false : true);
                accessibilityNodeInfoObtain2.setViewIdResourceName("");
                String str2 = mVar.f3327o;
                if (str2 != null) {
                    accessibilityNodeInfoObtain2.setViewIdResourceName(str2);
                }
                accessibilityNodeInfoObtain2.setPackageName(view.getContext().getPackageName());
                accessibilityNodeInfoObtain2.setClassName("android.view.View");
                accessibilityNodeInfoObtain2.setSource(view, i2);
                int iA = C0.c.a(f3341C[mVar.f3288E]);
                if (iA == 12) {
                    kVar = w.f3382b;
                } else if (iA == 23) {
                    kVar = w.f3381a;
                } else if (iA != 25) {
                    switch (iA) {
                        case 14:
                            kVar = w.f3383c;
                            break;
                        case 15:
                        case 16:
                        case 17:
                            kVar = w.f3386f;
                            break;
                        case 18:
                            kVar = w.f3384d;
                            break;
                        default:
                            kVar = w.f3387g;
                            break;
                    }
                } else {
                    kVar = w.f3385e;
                }
                accessibilityNodeInfoObtain2.setFocusable(mVar.j());
                n nVar = mVar.f3309a;
                m mVar2 = nVar.f3354n;
                if (mVar2 != null) {
                    accessibilityNodeInfoObtain2.setFocused(mVar2.f3310b == mVar.f3310b);
                }
                m mVar3 = nVar.f3350i;
                if (mVar3 != null) {
                    accessibilityNodeInfoObtain2.setAccessibilityFocused(mVar3.f3310b == mVar.f3310b);
                }
                m mVar4 = nVar.f3350i;
                if (mVar4 == null || mVar4.f3310b != mVar.f3310b) {
                    accessibilityNodeInfoObtain2.addAction(64);
                } else {
                    accessibilityNodeInfoObtain2.addAction(128);
                }
                if (mVar.g(g.f3268v)) {
                    accessibilityNodeInfoObtain2.addAction(131072);
                }
                if (mVar.g(g.f3269w)) {
                    accessibilityNodeInfoObtain2.addAction(16384);
                }
                if (mVar.g(g.f3270x)) {
                    accessibilityNodeInfoObtain2.addAction(65536);
                }
                if (mVar.g(g.f3271y)) {
                    accessibilityNodeInfoObtain2.addAction(32768);
                }
                if (mVar.g(g.f3254F)) {
                    accessibilityNodeInfoObtain2.addAction(2097152);
                }
                if (mVar.g(g.f3251C)) {
                    accessibilityNodeInfoObtain2.setDismissable(true);
                    accessibilityNodeInfoObtain2.addAction(1048576);
                }
                g gVar = g.f3258k;
                if (mVar.g(gVar)) {
                    if (mVar.f3308Z != null) {
                        accessibilityNodeInfoObtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, mVar.f3308Z.f3278e));
                        accessibilityNodeInfoObtain2.setClickable(true);
                    } else {
                        accessibilityNodeInfoObtain2.addAction(16);
                        accessibilityNodeInfoObtain2.setClickable(true);
                    }
                }
                if (mVar.g(g.f3259l)) {
                    if (mVar.a0 != null) {
                        accessibilityNodeInfoObtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, mVar.a0.f3278e));
                        accessibilityNodeInfoObtain2.setLongClickable(true);
                    } else {
                        accessibilityNodeInfoObtain2.addAction(32);
                        accessibilityNodeInfoObtain2.setLongClickable(true);
                    }
                }
                if (mVar.h(16)) {
                    accessibilityNodeInfoObtain2.setLiveRegion(1);
                }
                accessibilityNodeInfoObtain2.setSelected(mVar.h(3));
                if (Build.VERSION.SDK_INT >= 28) {
                    accessibilityNodeInfoObtain2.setHeading(mVar.f3289F > 0);
                }
                ArrayList arrayList = mVar.f3307Y;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList.get(i8);
                        i8++;
                        j jVar2 = (j) obj;
                        accessibilityNodeInfoObtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(jVar2.f3274a, jVar2.f3277d));
                        i6 = i6;
                    }
                }
                int i9 = i6;
                if (mVar.h(5)) {
                    accessibilityNodeInfoObtain2.setPassword(mVar.h(11));
                    if (!mVar.h(21)) {
                        accessibilityNodeInfoObtain2.setClassName("android.widget.EditText");
                    }
                    accessibilityNodeInfoObtain2.setEditable(!mVar.h(21));
                    int i10 = mVar.f3320g;
                    if (i10 != -1 && (i5 = mVar.f3321h) != -1) {
                        accessibilityNodeInfoObtain2.setTextSelection(i10, i5);
                    }
                    m mVar5 = nVar.f3350i;
                    if (mVar5 != null && mVar5.f3310b == mVar.f3310b) {
                        accessibilityNodeInfoObtain2.setLiveRegion(i9);
                    }
                    if (mVar.g(g.f3266t)) {
                        accessibilityNodeInfoObtain2.addAction(256);
                        i4 = 1;
                    } else {
                        i4 = 0;
                    }
                    if (mVar.g(g.f3267u)) {
                        accessibilityNodeInfoObtain2.addAction(512);
                        i4 = 1;
                    }
                    if (mVar.g(g.f3252D)) {
                        accessibilityNodeInfoObtain2.addAction(256);
                        i4 |= 2;
                    }
                    if (mVar.g(g.f3253E)) {
                        accessibilityNodeInfoObtain2.addAction(512);
                        i4 |= 2;
                    }
                    accessibilityNodeInfoObtain2.setMovementGranularities(i4);
                    if (mVar.f3316e >= 0) {
                        String str3 = mVar.f3330r;
                        accessibilityNodeInfoObtain2.setMaxTextLength(((str3 == null ? 0 : str3.length()) - mVar.f3318f) + mVar.f3316e);
                    }
                }
                if (mVar.h(4)) {
                    zH = true;
                } else {
                    String str4 = mVar.f3284A;
                    zH = (str4 == null || str4.isEmpty()) ? mVar.h(23) : false;
                }
                if (zH) {
                    accessibilityNodeInfoObtain2.setClassName("android.widget.Button");
                }
                if (mVar.h(15)) {
                    accessibilityNodeInfoObtain2.setClassName("android.widget.ImageView");
                }
                if (!mVar.g(gVar) && mVar.h(24)) {
                    accessibilityNodeInfoObtain2.addAction(16);
                    accessibilityNodeInfoObtain2.setClickable(true);
                }
                g gVar2 = g.f3263q;
                boolean zG = mVar.g(gVar2);
                g gVar3 = g.f3264r;
                if (zG || mVar.g(gVar3)) {
                    accessibilityNodeInfoObtain2.setClassName("android.widget.SeekBar");
                    if (mVar.g(gVar2)) {
                        accessibilityNodeInfoObtain2.addAction(4096);
                    }
                    if (mVar.g(gVar3)) {
                        accessibilityNodeInfoObtain2.addAction(8192);
                    }
                }
                g gVar4 = g.m;
                boolean zG2 = mVar.g(gVar4);
                g gVar5 = g.f3262p;
                g gVar6 = g.f3261o;
                g gVar7 = g.f3260n;
                if (zG2 || mVar.g(gVar6) || mVar.g(gVar7) || mVar.g(gVar5)) {
                    accessibilityNodeInfoObtain2.setScrollable(true);
                    if (mVar.h(19)) {
                        if (mVar.g(gVar4) || mVar.g(gVar7)) {
                            accessibilityNodeInfoObtain2.setClassName("android.widget.HorizontalScrollView");
                        } else {
                            accessibilityNodeInfoObtain2.setClassName("android.widget.ScrollView");
                        }
                    }
                }
                if (mVar.g(gVar4) || mVar.g(gVar6)) {
                    accessibilityNodeInfoObtain2.addAction(4096);
                }
                if (mVar.g(gVar7) || mVar.g(gVar5)) {
                    accessibilityNodeInfoObtain2.addAction(8192);
                }
                if (nVar.m(mVar)) {
                    if (mVar.g(gVar4) || mVar.g(gVar7)) {
                        if (Build.VERSION.SDK_INT < 33) {
                            accessibilityNodeInfoObtain2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, mVar.f3323j, false));
                        } else {
                            accessibilityNodeInfoObtain2.setCollectionInfo(O0.a.v(mVar.f3323j));
                        }
                    } else if (Build.VERSION.SDK_INT < 33) {
                        accessibilityNodeInfoObtain2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(mVar.f3323j, 1, false));
                    } else {
                        accessibilityNodeInfoObtain2.setCollectionInfo(O0.a.l(mVar.f3323j));
                    }
                }
                m mVar6 = mVar.f3305V;
                if (mVar6 != null && nVar.m(mVar6) && mVar.f3305V.h(19)) {
                    m mVar7 = mVar.f3305V;
                    ArrayList arrayList2 = mVar7.W;
                    boolean z2 = (mVar7.g(gVar4) || mVar7.g(gVar7)) ? false : true;
                    int iIndexOf = arrayList2.indexOf(mVar);
                    if (z2) {
                        if (Build.VERSION.SDK_INT < 33) {
                            accessibilityNodeInfoObtain2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(iIndexOf, 1, 0, 1, mVar.h(10)));
                        } else {
                            accessibilityNodeInfoObtain2.setCollectionItemInfo(O0.a.m(iIndexOf, mVar.h(10)));
                        }
                    } else if (Build.VERSION.SDK_INT < 33) {
                        accessibilityNodeInfoObtain2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, iIndexOf, 1, mVar.h(10)));
                    } else {
                        accessibilityNodeInfoObtain2.setCollectionItemInfo(O0.a.w(iIndexOf, mVar.h(10)));
                    }
                }
                if (mVar.h(5)) {
                    T t2 = new T();
                    t2.f1237j = mVar.f3330r;
                    t2.f1238k = mVar.f3331s;
                    t2.f1239l = mVar.b();
                    accessibilityNodeInfoObtain2.setText(t2.b());
                    if (Build.VERSION.SDK_INT >= 28) {
                        T t3 = new T();
                        t3.f1237j = mVar.f3328p;
                        t3.f1238k = mVar.f3329q;
                        t3.m = mVar.f3284A;
                        t3.f1239l = mVar.b();
                        SpannableString spannableStringB = t3.b();
                        T t4 = new T();
                        t4.f1237j = mVar.f3336x;
                        t4.f1238k = mVar.f3337y;
                        t4.f1239l = mVar.b();
                        CharSequence[] charSequenceArr = {spannableStringB, t4.b()};
                        CharSequence charSequence = null;
                        for (int i11 = 0; i11 < 2; i11++) {
                            CharSequence charSequenceConcat = charSequenceArr[i11];
                            if (charSequenceConcat != null && charSequenceConcat.length() > 0) {
                                if (charSequence != null && charSequence.length() != 0) {
                                    charSequenceConcat = TextUtils.concat(charSequence, ", ", charSequenceConcat);
                                }
                                charSequence = charSequenceConcat;
                            }
                        }
                        i3 = 3;
                        accessibilityNodeInfoObtain2.setHintText(charSequence);
                    } else {
                        i3 = 3;
                    }
                } else {
                    i3 = 3;
                    if (!mVar.h(12)) {
                        CharSequence charSequenceE = mVar.e();
                        if (Build.VERSION.SDK_INT < 28 && mVar.f3338z != null) {
                            charSequenceE = ((Object) (charSequenceE != null ? charSequenceE : "")) + "\n" + mVar.f3338z;
                        }
                        if (charSequenceE != null) {
                            accessibilityNodeInfoObtain2.setContentDescription(charSequenceE);
                        }
                    }
                }
                int i12 = Build.VERSION.SDK_INT;
                if (i12 >= 28 && (str = mVar.f3338z) != null) {
                    accessibilityNodeInfoObtain2.setTooltipText(str);
                    if (mVar.e() == null) {
                        accessibilityNodeInfoObtain2.setContentDescription(mVar.f3338z);
                    }
                }
                boolean zH2 = mVar.h(1);
                boolean zH3 = mVar.h(17);
                accessibilityNodeInfoObtain2.setCheckable(zH2 || zH3);
                if (zH2) {
                    if (mVar.h(9)) {
                        accessibilityNodeInfoObtain2.setClassName("android.widget.RadioButton");
                    } else {
                        accessibilityNodeInfoObtain2.setClassName("android.widget.CheckBox");
                    }
                    boolean zH4 = mVar.h(2);
                    boolean zH5 = mVar.h(26);
                    if (i12 >= 36) {
                        accessibilityNodeInfoObtain2.setChecked(zH5 ? 2 : zH4 ? 1 : 0);
                    } else {
                        accessibilityNodeInfoObtain2.setChecked(zH4);
                    }
                } else if (zH3) {
                    accessibilityNodeInfoObtain2.setClassName("android.widget.Switch");
                    boolean zH6 = mVar.h(18);
                    if (i12 >= 36) {
                        accessibilityNodeInfoObtain2.setChecked(zH6 ? 1 : 0);
                    } else {
                        accessibilityNodeInfoObtain2.setChecked(zH6);
                    }
                }
                if (i12 >= 36 && mVar.h(27)) {
                    accessibilityNodeInfoObtain2.setExpandedState(mVar.h(28) ? i3 : 1);
                    if (mVar.g(g.f3255G)) {
                        accessibilityNodeInfoObtain2.addAction(262144);
                    }
                    if (mVar.g(g.f3256H)) {
                        accessibilityNodeInfoObtain2.addAction(524288);
                    }
                }
                kVar.A(accessibilityNodeInfoObtain2, mVar);
                m mVar8 = mVar.f3305V;
                if (mVar8 != null) {
                    accessibilityNodeInfoObtain2.setParent(view, mVar8.f3310b);
                } else {
                    accessibilityNodeInfoObtain2.setParent(view);
                }
                int i13 = mVar.f3290G;
                if (i13 != -1) {
                    accessibilityNodeInfoObtain2.setTraversalAfter(view, i13);
                }
                Rect rect = mVar.f3319f0;
                m mVar9 = mVar.f3305V;
                if (mVar9 != null) {
                    Rect rect2 = mVar9.f3319f0;
                    Rect rect3 = new Rect(rect);
                    rect3.offset(-rect2.left, -rect2.top);
                    accessibilityNodeInfoObtain2.setBoundsInParent(rect3);
                } else {
                    accessibilityNodeInfoObtain2.setBoundsInParent(rect);
                }
                Rect rect4 = new Rect(rect);
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                rect4.offset(iArr[0], iArr[1]);
                accessibilityNodeInfoObtain2.setBoundsInScreen(rect4);
                accessibilityNodeInfoObtain2.setVisibleToUser(true);
                accessibilityNodeInfoObtain2.setEnabled(!mVar.h(7) || mVar.h(8));
                ArrayList arrayList3 = mVar.W;
                int size2 = arrayList3.size();
                int i14 = 0;
                while (i14 < size2) {
                    Object obj2 = arrayList3.get(i14);
                    i14++;
                    m mVar10 = (m) obj2;
                    if (!mVar10.h(14)) {
                        int i15 = mVar10.f3322i;
                        if (i15 != -1) {
                            SurfaceView surfaceViewT = jVar.t(i15);
                            if (!jVar.n(mVar10.f3322i) && surfaceViewT != null) {
                                surfaceViewT.setImportantForAccessibility(0);
                                accessibilityNodeInfoObtain2.addChild(surfaceViewT);
                            }
                        }
                        accessibilityNodeInfoObtain2.addChild(view, mVar10.f3310b);
                    }
                }
                return accessibilityNodeInfoObtain2;
            }
            SurfaceView surfaceViewT2 = jVar.t(mVar.f3322i);
            if (surfaceViewT2 != null) {
                return accessibilityViewEmbedder.getRootNode(surfaceViewT2, mVar.f3310b, mVar.f3319f0);
            }
        }
        return null;
    }

    public final AccessibilityEvent e(int i2, int i3) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i3);
        View view = this.f3342a;
        accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
        accessibilityEventObtain.setSource(view, i2);
        return accessibilityEventObtain;
    }

    public final boolean f(MotionEvent motionEvent, boolean z2) {
        m mVarI;
        if (this.f3344c.isTouchExplorationEnabled()) {
            HashMap map = this.f3348g;
            if (!map.isEmpty()) {
                m mVarI2 = ((m) map.get(0)).i(new float[]{motionEvent.getX(), motionEvent.getY(), 0.0f, 1.0f}, z2);
                if (mVarI2 == null || mVarI2.f3322i == -1) {
                    if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
                        float x2 = motionEvent.getX();
                        float y2 = motionEvent.getY();
                        if (!map.isEmpty() && (mVarI = ((m) map.get(0)).i(new float[]{x2, y2, 0.0f, 1.0f}, z2)) != this.f3356p) {
                            if (mVarI != null) {
                                h(mVarI.f3310b, 128);
                            }
                            m mVar = this.f3356p;
                            if (mVar != null) {
                                h(mVar.f3310b, 256);
                            }
                            this.f3356p = mVarI;
                        }
                    } else {
                        if (motionEvent.getAction() != 10) {
                            motionEvent.toString();
                            return false;
                        }
                        m mVar2 = this.f3356p;
                        if (mVar2 != null) {
                            h(mVar2.f3310b, 256);
                            this.f3356p = null;
                        }
                    }
                    return true;
                }
                if (!z2) {
                    return this.f3345d.onAccessibilityHoverEvent(mVarI2.f3310b, motionEvent);
                }
            }
        }
        return false;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i2) {
        if (i2 == 1) {
            m mVar = this.f3354n;
            if (mVar != null) {
                return createAccessibilityNodeInfo(mVar.f3310b);
            }
            Integer num = this.f3352k;
            if (num != null) {
                return createAccessibilityNodeInfo(num.intValue());
            }
        } else if (i2 != 2) {
            return null;
        }
        m mVar2 = this.f3350i;
        if (mVar2 != null) {
            return createAccessibilityNodeInfo(mVar2.f3310b);
        }
        Integer num2 = this.f3351j;
        if (num2 != null) {
            return createAccessibilityNodeInfo(num2.intValue());
        }
        return null;
    }

    public final boolean g(m mVar, int i2, Bundle bundle, boolean z2) {
        int i3;
        int i4 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
        boolean z3 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
        int i5 = mVar.f3320g;
        int i6 = mVar.f3321h;
        if (i6 >= 0 && i5 >= 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 4) {
                        if (i4 == 8 || i4 == 16) {
                            if (z2) {
                                mVar.f3321h = mVar.f3330r.length();
                            } else {
                                mVar.f3321h = 0;
                            }
                        }
                    } else if (z2 && i6 < mVar.f3330r.length()) {
                        Matcher matcher = Pattern.compile("(?!^)(\\n)").matcher(mVar.f3330r.substring(mVar.f3321h));
                        if (matcher.find()) {
                            mVar.f3321h = matcher.start(1) + mVar.f3321h;
                        } else {
                            mVar.f3321h = mVar.f3330r.length();
                        }
                    } else if (!z2 && mVar.f3321h > 0) {
                        Matcher matcher2 = Pattern.compile("(?s:.*)(\\n)").matcher(mVar.f3330r.substring(0, mVar.f3321h));
                        if (matcher2.find()) {
                            mVar.f3321h = matcher2.start(1);
                        } else {
                            mVar.f3321h = 0;
                        }
                    }
                } else if (z2 && i6 < mVar.f3330r.length()) {
                    Matcher matcher3 = Pattern.compile("\\p{L}(\\b)").matcher(mVar.f3330r.substring(mVar.f3321h));
                    matcher3.find();
                    if (matcher3.find()) {
                        mVar.f3321h = matcher3.start(1) + mVar.f3321h;
                    } else {
                        mVar.f3321h = mVar.f3330r.length();
                    }
                } else if (!z2 && mVar.f3321h > 0) {
                    Matcher matcher4 = Pattern.compile("(?s:.*)(\\b)\\p{L}").matcher(mVar.f3330r.substring(0, mVar.f3321h));
                    if (matcher4.find()) {
                        mVar.f3321h = matcher4.start(1);
                    }
                }
            } else if (z2 && i6 < mVar.f3330r.length()) {
                mVar.f3321h++;
            } else if (!z2 && (i3 = mVar.f3321h) > 0) {
                mVar.f3321h = i3 - 1;
            }
            if (!z3) {
                mVar.f3320g = mVar.f3321h;
            }
        }
        if (i5 != mVar.f3320g || i6 != mVar.f3321h) {
            String str = mVar.f3330r;
            if (str == null) {
                str = "";
            }
            AccessibilityEvent accessibilityEventE = e(mVar.f3310b, 8192);
            accessibilityEventE.getText().add(str);
            accessibilityEventE.setFromIndex(mVar.f3320g);
            accessibilityEventE.setToIndex(mVar.f3321h);
            accessibilityEventE.setItemCount(str.length());
            i(accessibilityEventE);
        }
        C.p pVar = this.f3343b;
        if (i4 == 1) {
            if (z2) {
                g gVar = g.f3266t;
                if (mVar.g(gVar)) {
                    pVar.l(i2, gVar, Boolean.valueOf(z3));
                    return true;
                }
            }
            if (!z2) {
                g gVar2 = g.f3267u;
                if (mVar.g(gVar2)) {
                    pVar.l(i2, gVar2, Boolean.valueOf(z3));
                    return true;
                }
            }
        } else if (i4 == 2) {
            if (z2) {
                g gVar3 = g.f3252D;
                if (mVar.g(gVar3)) {
                    pVar.l(i2, gVar3, Boolean.valueOf(z3));
                    return true;
                }
            }
            if (!z2) {
                g gVar4 = g.f3253E;
                if (mVar.g(gVar4)) {
                    pVar.l(i2, gVar4, Boolean.valueOf(z3));
                    return true;
                }
            }
        } else if (i4 == 4 || i4 == 8 || i4 == 16) {
            return true;
        }
        return false;
    }

    public final void h(int i2, int i3) {
        if (this.f3344c.isEnabled()) {
            i(e(i2, i3));
        }
    }

    public final void i(AccessibilityEvent accessibilityEvent) {
        if (this.f3344c.isEnabled()) {
            View view = this.f3342a;
            view.getParent().requestSendAccessibilityEvent(view, accessibilityEvent);
        }
    }

    public final void j(int i2, int i3) {
        AccessibilityEvent accessibilityEventE = e(i2, 2048);
        accessibilityEventE.setContentChangeTypes(i3);
        i(accessibilityEventE);
    }

    public final void k(boolean z2) {
        if (this.f3360t == z2) {
            return;
        }
        this.f3360t = z2;
        n(1, z2);
    }

    public final void l() {
        UiModeManager uiModeManager = (UiModeManager) this.f3342a.getContext().getSystemService("uimode");
        if (uiModeManager == null) {
            n(6, false);
        } else {
            n(6, uiModeManager.getContrast() > 0.0f);
        }
    }

    public final boolean m(m mVar) {
        if (mVar.f3323j > 1) {
            m mVar2 = this.f3350i;
            m mVar3 = null;
            if (mVar2 != null) {
                m mVar4 = mVar2.f3305V;
                while (true) {
                    if (mVar4 == null) {
                        mVar4 = null;
                        break;
                    }
                    if (mVar4 == mVar) {
                        break;
                    }
                    mVar4 = mVar4.f3305V;
                }
                if (mVar4 != null) {
                    return true;
                }
            }
            m mVar5 = this.f3350i;
            C0122b c0122b = new C0122b();
            if (mVar5 != null) {
                for (m mVar6 = mVar5.f3305V; mVar6 != null; mVar6 = mVar6.f3305V) {
                    if (c0122b.test(mVar6)) {
                        mVar3 = mVar6;
                        break;
                    }
                }
                if (mVar3 != null) {
                }
            }
            return true;
        }
        return false;
    }

    public final void n(int i2, boolean z2) {
        if (z2) {
            this.f3353l = B.z.f(i2) | this.f3353l;
        } else {
            this.f3353l = (~B.z.f(i2)) & this.f3353l;
        }
        ((FlutterJNI) this.f3343b.f339k).setAccessibilityFeatures(this.f3353l);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i2, int i3, Bundle bundle) {
        if (i2 >= 65536) {
            boolean zPerformAction = this.f3345d.performAction(i2, i3, bundle);
            if (zPerformAction && i3 == 128) {
                this.f3351j = null;
            }
            return zPerformAction;
        }
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = this.f3348g;
        m mVar = (m) map.get(numValueOf);
        if (mVar != null) {
            g gVar = g.f3263q;
            g gVar2 = g.f3264r;
            C.p pVar = this.f3343b;
            switch (i3) {
                case 16:
                    pVar.j(i2, g.f3258k);
                    return true;
                case 32:
                    pVar.j(i2, g.f3259l);
                    return true;
                case 64:
                    if (this.f3350i == null) {
                        this.f3342a.invalidate();
                    }
                    this.f3350i = mVar;
                    pVar.j(i2, g.f3272z);
                    HashMap map2 = new HashMap();
                    map2.put("type", "didGainFocus");
                    map2.put("nodeId", Integer.valueOf(mVar.f3310b));
                    ((C.p) pVar.f338j).v(map2, null);
                    h(i2, 32768);
                    if (!mVar.g(gVar) && !mVar.g(gVar2)) {
                        return true;
                    }
                    h(i2, 4);
                    return true;
                case 128:
                    m mVar2 = this.f3350i;
                    if (mVar2 != null && mVar2.f3310b == i2) {
                        this.f3350i = null;
                    }
                    Integer num = this.f3351j;
                    if (num != null && num.intValue() == i2) {
                        this.f3351j = null;
                    }
                    pVar.j(i2, g.f3249A);
                    h(i2, 65536);
                    return true;
                case 256:
                    return g(mVar, i2, bundle, true);
                case 512:
                    return g(mVar, i2, bundle, false);
                case 4096:
                    g gVar3 = g.f3261o;
                    if (mVar.g(gVar3)) {
                        pVar.j(i2, gVar3);
                        return true;
                    }
                    g gVar4 = g.m;
                    if (mVar.g(gVar4)) {
                        pVar.j(i2, gVar4);
                        return true;
                    }
                    if (mVar.g(gVar)) {
                        mVar.f3330r = mVar.f3332t;
                        mVar.f3331s = mVar.f3333u;
                        h(i2, 4);
                        pVar.j(i2, gVar);
                        return true;
                    }
                    break;
                case 8192:
                    g gVar5 = g.f3262p;
                    if (mVar.g(gVar5)) {
                        pVar.j(i2, gVar5);
                        return true;
                    }
                    g gVar6 = g.f3260n;
                    if (mVar.g(gVar6)) {
                        pVar.j(i2, gVar6);
                        return true;
                    }
                    if (mVar.g(gVar2)) {
                        mVar.f3330r = mVar.f3334v;
                        mVar.f3331s = mVar.f3335w;
                        h(i2, 4);
                        pVar.j(i2, gVar2);
                        return true;
                    }
                    break;
                case 16384:
                    pVar.j(i2, g.f3269w);
                    return true;
                case 32768:
                    pVar.j(i2, g.f3271y);
                    return true;
                case 65536:
                    pVar.j(i2, g.f3270x);
                    return true;
                case 131072:
                    HashMap map3 = new HashMap();
                    if (bundle != null && bundle.containsKey("ACTION_ARGUMENT_SELECTION_START_INT") && bundle.containsKey("ACTION_ARGUMENT_SELECTION_END_INT")) {
                        map3.put("base", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT")));
                        map3.put("extent", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT")));
                    } else {
                        map3.put("base", Integer.valueOf(mVar.f3321h));
                        map3.put("extent", Integer.valueOf(mVar.f3321h));
                    }
                    pVar.l(i2, g.f3268v, map3);
                    m mVar3 = (m) map.get(Integer.valueOf(i2));
                    mVar3.f3320g = ((Integer) map3.get("base")).intValue();
                    mVar3.f3321h = ((Integer) map3.get("extent")).intValue();
                    return true;
                case 262144:
                    pVar.j(i2, g.f3255G);
                    return true;
                case 524288:
                    pVar.j(i2, g.f3256H);
                    return true;
                case 1048576:
                    pVar.j(i2, g.f3251C);
                    return true;
                case 2097152:
                    String string = (bundle == null || !bundle.containsKey("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE")) ? "" : bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE");
                    pVar.l(i2, g.f3254F, string);
                    mVar.f3330r = string;
                    mVar.f3331s = null;
                    return true;
                case R.id.accessibilityActionShowOnScreen:
                    pVar.j(i2, g.f3265s);
                    return true;
                default:
                    j jVar = (j) this.f3349h.get(Integer.valueOf(i3 - f3339A));
                    if (jVar != null) {
                        pVar.l(i2, g.f3250B, Integer.valueOf(jVar.f3275b));
                        return true;
                    }
                    break;
            }
        }
        return false;
    }
}
