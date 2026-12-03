package p012e1;

import B.z;
import E.C0004d;
import E.w;
import H.p;
import T.H;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.Rect;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.Size;
import android.util.SparseArray;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.autofill.AutofillManager;
import android.view.inputmethod.InputMethodManager;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.editing.l;
import io.flutter.plugin.editing.m;
import io.flutter.plugin.platform.f;
import io.flutter.view.c;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p001a1.A;
import p001a1.AbstractActivityC0114e;
import p001a1.h;
import p001a1.r;
import p028k1.g;
import p028k1.i;
import p028k1.j;
import p028k1.k;
import p028k1.q;
import p030l0.e;
import p031l1.n;
import p031l1.o;
import p031l1.s;
import p036n1.a;
import p037o.C0125c;
import p037o.C0128f;
import p037o.D;
import p042q0.d;

/* JADX INFO: loaded from: classes.dex */
public class b implements p031l1.b, o, d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2887j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f2888k;

    public /* synthetic */ b(Object obj, int i2) {
        this.f2887j = i2;
        this.f2888k = obj;
    }

    public static int c(b bVar, int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (i2 == 1) {
            return 1;
        }
        if (i2 == 2) {
            return 2;
        }
        throw new IllegalArgumentException("contentSensitivityIndex " + i2 + " not known to the SensitiveContentChannel.");
    }

    public static boolean n(int i2) {
        return (48 <= i2 && i2 <= 57) || i2 == 35 || i2 == 42;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00c8  */
    private final void o(n nVar, k kVar) {
        p028k1.d dVarA;
        ClipDescription primaryClipDescription;
        C.d dVar = (C.d) this.f2888k;
        if (((io.flutter.plugin.platform.n) dVar.f276l) == null) {
            return;
        }
        String str = (String) nVar.f3665j;
        Object obj = nVar.f3666k;
        try {
            boolean zHasMimeType = false;
            switch (str) {
                case "SystemSound.play":
                    try {
                        int iD = z.d((String) obj);
                        C0004d c0004d = (C0004d) ((io.flutter.plugin.platform.n) dVar.f276l).f3172k;
                        if (iD == 1) {
                            ((Activity) c0004d.f485l).getWindow().getDecorView().playSoundEffect(0);
                        }
                        kVar.d(null);
                        return;
                    } catch (NoSuchFieldException e2) {
                        kVar.a("error", e2.getMessage(), null);
                        return;
                    }
                case "HapticFeedback.vibrate":
                    try {
                        ((io.flutter.plugin.platform.n) dVar.f276l).f(z.c((String) obj));
                        kVar.d(null);
                        return;
                    } catch (NoSuchFieldException e3) {
                        kVar.a("error", e3.getMessage(), null);
                        return;
                    }
                case "SystemChrome.setPreferredOrientations":
                    try {
                        ((Activity) ((C0004d) ((io.flutter.plugin.platform.n) dVar.f276l).f3172k).f485l).setRequestedOrientation(C.d.P(dVar, (JSONArray) obj));
                        kVar.d(null);
                        return;
                    } catch (NoSuchFieldException | JSONException e4) {
                        kVar.a("error", e4.getMessage(), null);
                        return;
                    }
                case "SystemChrome.setApplicationSwitcherDescription":
                    try {
                        JSONObject jSONObject = (JSONObject) obj;
                        int i2 = jSONObject.getInt("primaryColor");
                        if (i2 != 0) {
                            i2 |= -16777216;
                        }
                        String string = jSONObject.getString("label");
                        Activity activity = (Activity) ((C0004d) ((io.flutter.plugin.platform.n) dVar.f276l).f3172k).f485l;
                        if (Build.VERSION.SDK_INT < 28) {
                            activity.setTaskDescription(new ActivityManager.TaskDescription(string, (Bitmap) null, i2));
                        } else {
                            activity.setTaskDescription(K0.o.c(string, i2));
                        }
                        kVar.d(null);
                        return;
                    } catch (JSONException e5) {
                        kVar.a("error", e5.getMessage(), null);
                        return;
                    }
                case "SystemChrome.setEnabledSystemUIOverlays":
                    try {
                        ((io.flutter.plugin.platform.n) dVar.f276l).d(C.d.Q(dVar, (JSONArray) obj));
                        kVar.d(null);
                        return;
                    } catch (NoSuchFieldException | JSONException e6) {
                        kVar.a("error", e6.getMessage(), null);
                        return;
                    }
                case "SystemChrome.setEnabledSystemUIMode":
                    try {
                        ((io.flutter.plugin.platform.n) dVar.f276l).e(C.d.R(dVar, (String) obj));
                        kVar.d(null);
                        return;
                    } catch (NoSuchFieldException | JSONException e7) {
                        kVar.a("error", e7.getMessage(), null);
                        return;
                    }
                case "SystemChrome.setSystemUIChangeListener":
                    C0004d c0004d2 = (C0004d) ((io.flutter.plugin.platform.n) dVar.f276l).f3172k;
                    View decorView = ((Activity) c0004d2.f485l).getWindow().getDecorView();
                    decorView.setOnSystemUiVisibilityChangeListener(new f(c0004d2, decorView));
                    kVar.d(null);
                    return;
                case "SystemChrome.restoreSystemUIOverlays":
                    ((C0004d) ((io.flutter.plugin.platform.n) dVar.f276l).f3172k).j();
                    kVar.d(null);
                    return;
                case "SystemChrome.setSystemUIOverlayStyle":
                    try {
                        ((C0004d) ((io.flutter.plugin.platform.n) dVar.f276l).f3172k).i(C.d.S(dVar, (JSONObject) obj));
                        kVar.d(null);
                        return;
                    } catch (NoSuchFieldException | JSONException e8) {
                        kVar.a("error", e8.getMessage(), null);
                        return;
                    }
                case "SystemNavigator.setFrameworkHandlesBack":
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    h hVar = (h) ((C0004d) ((io.flutter.plugin.platform.n) dVar.f276l).f3172k).f486n;
                    if (hVar != null) {
                        ((AbstractActivityC0114e) hVar).h(zBooleanValue);
                    }
                    kVar.d(null);
                    return;
                case "SystemNavigator.pop":
                    ((Activity) ((C0004d) ((io.flutter.plugin.platform.n) dVar.f276l).f3172k).f485l).finish();
                    kVar.d(null);
                    return;
                case "Clipboard.getData":
                    String str2 = (String) obj;
                    if (str2 != null) {
                        try {
                            dVarA = p028k1.d.a(str2);
                        } catch (NoSuchFieldException unused) {
                            kVar.a("error", "No such clipboard content format: ".concat(str2), null);
                            dVarA = null;
                        }
                        break;
                    } else {
                        dVarA = null;
                    }
                    CharSequence charSequenceC = ((io.flutter.plugin.platform.n) dVar.f276l).c(dVarA);
                    if (charSequenceC == null) {
                        kVar.d(null);
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("text", charSequenceC);
                    kVar.d(jSONObject2);
                    return;
                case "Clipboard.setData":
                    ((ClipboardManager) ((Activity) ((C0004d) ((io.flutter.plugin.platform.n) dVar.f276l).f3172k).f485l).getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", ((JSONObject) obj).getString("text")));
                    kVar.d(null);
                    return;
                case "Clipboard.hasStrings":
                    ClipboardManager clipboardManager = (ClipboardManager) ((Activity) ((C0004d) ((io.flutter.plugin.platform.n) dVar.f276l).f3172k).f485l).getSystemService("clipboard");
                    if (clipboardManager.hasPrimaryClip() && (primaryClipDescription = clipboardManager.getPrimaryClipDescription()) != null) {
                        zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("value", zHasMimeType);
                    kVar.d(jSONObject3);
                    return;
                case "Share.invoke":
                    C0004d c0004d3 = (C0004d) ((io.flutter.plugin.platform.n) dVar.f276l).f3172k;
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", (String) obj);
                    ((Activity) c0004d3.f485l).startActivity(Intent.createChooser(intent, null));
                    kVar.d(null);
                    return;
                default:
                    kVar.b();
                    return;
            }
        } catch (JSONException e9) {
            kVar.a("error", "JSON error: " + e9.getMessage(), null);
        }
        kVar.a("error", "JSON error: " + e9.getMessage(), null);
    }

    private final void p(n nVar, k kVar) {
        b bVar = (b) this.f2888k;
        if (((C.d) bVar.f2888k) == null) {
            return;
        }
        String str = (String) nVar.f3665j;
        str.getClass();
        boolean z2 = true;
        switch (str) {
            case "Scribe.isFeatureAvailable":
                try {
                    C.d dVar = (C.d) bVar.f2888k;
                    if (Build.VERSION.SDK_INT >= 34) {
                        if (((InputMethodManager) dVar.f275k).isStylusHandwritingAvailable()) {
                        }
                        kVar.d(Boolean.valueOf(z2));
                        break;
                    } else {
                        dVar.getClass();
                    }
                    z2 = false;
                    kVar.d(Boolean.valueOf(z2));
                    break;
                } catch (IllegalStateException e2) {
                    kVar.a("error", e2.getMessage(), null);
                    return;
                }
                break;
            case "Scribe.startStylusHandwriting":
                if (Build.VERSION.SDK_INT >= 33) {
                    try {
                        C.d dVar2 = (C.d) bVar.f2888k;
                        ((InputMethodManager) dVar2.f275k).startStylusHandwriting((View) dVar2.f276l);
                        kVar.d(null);
                    } catch (IllegalStateException e3) {
                        kVar.a("error", e3.getMessage(), null);
                        return;
                    }
                    break;
                } else {
                    kVar.a("error", "Requires API level 33 or higher.", null);
                    break;
                }
                break;
            case "Scribe.isStylusHandwritingAvailable":
                if (Build.VERSION.SDK_INT >= 34) {
                    try {
                        kVar.d(Boolean.valueOf(((InputMethodManager) ((C.d) bVar.f2888k).f275k).isStylusHandwritingAvailable()));
                    } catch (IllegalStateException e4) {
                        kVar.a("error", e4.getMessage(), null);
                        return;
                    }
                    break;
                } else {
                    kVar.a("error", "Requires API level 34 or higher.", null);
                    break;
                }
                break;
            default:
                kVar.b();
                break;
        }
    }

    private final void q(n nVar, k kVar) {
        b bVar = (b) this.f2888k;
        if (((p) bVar.f2888k) == null) {
            return;
        }
        String str = (String) nVar.f3665j;
        str.getClass();
        int i2 = 2;
        switch (str) {
            case "SensitiveContent.getContentSensitivity":
                try {
                    int iD = ((p) bVar.f2888k).d();
                    if (iD == 0) {
                        i2 = 0;
                    } else if (iD == 1) {
                        i2 = 1;
                    } else if (iD != 2) {
                        i2 = 3;
                    }
                    kVar.d(Integer.valueOf(i2));
                    break;
                } catch (IllegalArgumentException | IllegalStateException e2) {
                    kVar.a("error", e2.getMessage(), null);
                    return;
                }
                break;
            case "SensitiveContent.setContentSensitivity":
                try {
                    ((p) bVar.f2888k).j(c(bVar, ((Integer) nVar.f3666k).intValue()));
                    break;
                } catch (IllegalArgumentException | IllegalStateException e3) {
                    kVar.a("error", e3.getMessage(), null);
                    return;
                }
                break;
            case "SensitiveContent.isSupported":
                ((p) bVar.f2888k).getClass();
                kVar.d(Boolean.valueOf(Build.VERSION.SDK_INT >= 35));
                break;
            default:
                kVar.b();
                break;
        }
    }

    @Override // p042q0.d
    public int a(long j2) {
        return j2 < 0 ? 0 : -1;
    }

    @Override // p031l1.b
    public void b(Object obj, C.d dVar) {
        C.p pVar = (C.p) this.f2888k;
        if (((c) pVar.f340l) == null) {
            dVar.J(null);
            return;
        }
        HashMap map = (HashMap) obj;
        String str = (String) map.get("type");
        HashMap map2 = (HashMap) map.get("data");
        str.getClass();
        switch (str) {
            case "tooltip":
                String str2 = (String) map2.get("message");
                if (str2 != null) {
                    io.flutter.view.n nVar = (io.flutter.view.n) ((c) pVar.f340l).f3243a;
                    if (Build.VERSION.SDK_INT < 28) {
                        AccessibilityEvent accessibilityEventE = nVar.e(0, 32);
                        accessibilityEventE.getText().add(str2);
                        nVar.i(accessibilityEventE);
                    }
                    break;
                }
                break;
            case "announce":
                String str3 = (String) map2.get("message");
                if (str3 != null) {
                    c cVar = (c) pVar.f340l;
                    if (Build.VERSION.SDK_INT >= 36) {
                        cVar.getClass();
                        Log.w("AccessibilityBridge", "Using AnnounceSemanticsEvent for accessibility is deprecated on Android. Migrate to using semantic properties for a more robust and accessible user experience.\nFlutter: If you are unsure why you are seeing this bug, it might be because you are using a widget that calls this method. See https://github.com/flutter/flutter/issues/165510 for more details.\nAndroid documentation: https://developer.android.com/reference/android/view/View#announceForAccessibility(java.lang.CharSequence)");
                    }
                    ((io.flutter.view.n) cVar.f3243a).f3342a.announceForAccessibility(str3);
                    break;
                }
                break;
            case "tap":
                Integer num = (Integer) map.get("nodeId");
                if (num != null) {
                    c cVar2 = (c) pVar.f340l;
                    ((io.flutter.view.n) cVar2.f3243a).h(num.intValue(), 1);
                    break;
                }
                break;
            case "focus":
                Integer num2 = (Integer) map.get("nodeId");
                if (num2 != null) {
                    c cVar3 = (c) pVar.f340l;
                    ((io.flutter.view.n) cVar3.f3243a).h(num2.intValue(), 8);
                    break;
                }
                break;
            case "longPress":
                Integer num3 = (Integer) map.get("nodeId");
                if (num3 != null) {
                    c cVar4 = (c) pVar.f340l;
                    ((io.flutter.view.n) cVar4.f3243a).h(num3.intValue(), 2);
                    break;
                }
                break;
        }
        dVar.J(null);
    }

    @Override // p042q0.d
    public long d(int i2) {
        p044r.k.c(i2 == 0);
        return 0L;
    }

    @Override // p042q0.d
    public List e(long j2) {
        return j2 >= 0 ? (List) this.f2888k : Collections.EMPTY_LIST;
    }

    @Override // p042q0.d
    public int f() {
        return 1;
    }

    public void g(String str) {
        a aVar = (a) ((n) this.f2888k).f3665j;
        if (n.f3664l == null) {
            A a2 = new A();
            a2.put("alias", 1010);
            a2.put("allScroll", 1013);
            a2.put("basic", 1000);
            a2.put("cell", 1006);
            a2.put("click", 1002);
            a2.put("contextMenu", 1001);
            a2.put("copy", 1011);
            a2.put("forbidden", 1012);
            a2.put("grab", 1020);
            a2.put("grabbing", 1021);
            a2.put("help", 1003);
            a2.put("move", 1013);
            a2.put("none", 0);
            a2.put("noDrop", 1012);
            a2.put("precise", 1007);
            a2.put("text", 1008);
            a2.put("resizeColumn", 1014);
            a2.put("resizeDown", 1015);
            a2.put("resizeUpLeft", 1016);
            a2.put("resizeDownRight", 1017);
            a2.put("resizeLeft", 1014);
            a2.put("resizeLeftRight", 1014);
            a2.put("resizeRight", 1014);
            a2.put("resizeRow", 1015);
            a2.put("resizeUp", 1015);
            a2.put("resizeUpDown", 1015);
            a2.put("resizeUpLeft", 1017);
            a2.put("resizeUpRight", 1016);
            a2.put("resizeUpLeftDownRight", 1017);
            a2.put("resizeUpRightDownLeft", 1016);
            a2.put("verticalText", 1009);
            a2.put("wait", 1004);
            a2.put("zoomIn", 1018);
            a2.put("zoomOut", 1019);
            n.f3664l = a2;
        }
        aVar.setPointerIcon(PointerIcon.getSystemIcon(((r) aVar).getContext(), ((Integer) n.f3664l.getOrDefault(str, 1000)).intValue()));
    }

    public void h(int i2, boolean z2) {
        M.d dVar = (M.d) this.f2888k;
        if (z2) {
            dVar.a(i2);
        } else {
            dVar.getClass();
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x029c  */
    /* JADX WARN: Multi-variable type inference failed */
    public void i(int i2, int i3, T.p pVar) throws D {
        int i4;
        int i5;
        int i6;
        long j2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        p030l0.d dVar = (p030l0.d) this.f2888k;
        e eVar = dVar.f3621b;
        SparseArray sparseArray = dVar.f3623c;
        p044r.o oVar = dVar.f3633k;
        p044r.o oVar2 = dVar.f3631i;
        int i12 = 1;
        int i13 = 0;
        if (i2 != 161 && i2 != 163) {
            if (i2 == 165) {
                if (dVar.f3603I != 2) {
                    return;
                }
                p030l0.c cVar = (p030l0.c) sparseArray.get(dVar.f3609O);
                int i14 = dVar.f3612R;
                p044r.o oVar3 = dVar.f3637p;
                if (i14 != 4 || !"V_VP9".equals(cVar.f3565b)) {
                    pVar.q(i3);
                    return;
                } else {
                    oVar3.D(i3);
                    pVar.readFully(oVar3.f4528a, 0, i3);
                    return;
                }
            }
            if (i2 == 16877) {
                dVar.d(i2);
                p030l0.c cVar2 = dVar.f3644w;
                int i15 = cVar2.f3570g;
                if (i15 != 1685485123 && i15 != 1685480259) {
                    pVar.q(i3);
                    return;
                }
                byte[] bArr = new byte[i3];
                cVar2.f3553O = bArr;
                pVar.readFully(bArr, 0, i3);
                return;
            }
            if (i2 == 16981) {
                dVar.d(i2);
                byte[] bArr2 = new byte[i3];
                dVar.f3644w.f3572i = bArr2;
                pVar.readFully(bArr2, 0, i3);
                return;
            }
            if (i2 == 18402) {
                byte[] bArr3 = new byte[i3];
                pVar.readFully(bArr3, 0, i3);
                dVar.d(i2);
                dVar.f3644w.f3573j = new H(1, 0, 0, bArr3);
                return;
            }
            if (i2 == 21419) {
                Arrays.fill(oVar.f4528a, (byte) 0);
                pVar.readFully(oVar.f4528a, 4 - i3, i3);
                oVar.G(0);
                dVar.f3646y = (int) oVar.w();
                return;
            }
            if (i2 == 25506) {
                dVar.d(i2);
                byte[] bArr4 = new byte[i3];
                dVar.f3644w.f3574k = bArr4;
                pVar.readFully(bArr4, 0, i3);
                return;
            }
            if (i2 != 30322) {
                throw D.a(null, "Unexpected id: " + i2);
            }
            dVar.d(i2);
            byte[] bArr5 = new byte[i3];
            dVar.f3644w.f3585w = bArr5;
            pVar.readFully(bArr5, 0, i3);
            return;
        }
        if (dVar.f3603I == 0) {
            dVar.f3609O = (int) eVar.b(pVar, false, true, 8);
            dVar.f3610P = eVar.f3651c;
            dVar.f3605K = -9223372036854775807L;
            dVar.f3603I = 1;
            oVar2.D(0);
        }
        p030l0.c cVar3 = (p030l0.c) sparseArray.get(dVar.f3609O);
        if (cVar3 == null) {
            pVar.q(i3 - dVar.f3610P);
            dVar.f3603I = 0;
            return;
        }
        cVar3.f3562Y.getClass();
        if (dVar.f3603I == 1) {
            dVar.j(pVar, 3);
            int i16 = (oVar2.f4528a[2] & 6) >> 1;
            int i17 = 255;
            if (i16 == 0) {
                dVar.f3607M = 1;
                int[] iArr = dVar.f3608N;
                if (iArr == null) {
                    iArr = new int[1];
                } else if (iArr.length < 1) {
                    iArr = new int[Math.max(iArr.length * 2, 1)];
                }
                dVar.f3608N = iArr;
                iArr[0] = (i3 - dVar.f3610P) - 3;
            } else {
                dVar.j(pVar, 4);
                int i18 = (oVar2.f4528a[3] & 255) + 1;
                dVar.f3607M = i18;
                int[] iArr2 = dVar.f3608N;
                if (iArr2 == null) {
                    iArr2 = new int[i18];
                } else if (iArr2.length < i18) {
                    iArr2 = new int[Math.max(iArr2.length * 2, i18)];
                }
                dVar.f3608N = iArr2;
                if (i16 == 2) {
                    int i19 = (i3 - dVar.f3610P) - 4;
                    int i20 = dVar.f3607M;
                    Arrays.fill(iArr2, 0, i20, i19 / i20);
                } else {
                    if (i16 == 1) {
                        int i21 = 0;
                        int i22 = 0;
                        int i23 = 4;
                        while (true) {
                            i8 = dVar.f3607M - 1;
                            if (i21 >= i8) {
                                break;
                            }
                            dVar.f3608N[i21] = 0;
                            while (true) {
                                i9 = i23 + 1;
                                dVar.j(pVar, i9);
                                int i24 = oVar2.f4528a[i23] & 255;
                                int[] iArr3 = dVar.f3608N;
                                i10 = iArr3[i21] + i24;
                                iArr3[i21] = i10;
                                if (i24 != 255) {
                                    break;
                                } else {
                                    i23 = i9;
                                }
                            }
                            i22 += i10;
                            i21++;
                            i23 = i9;
                        }
                        dVar.f3608N[i8] = ((i3 - dVar.f3610P) - i23) - i22;
                    } else {
                        if (i16 != 3) {
                            throw D.a(null, "Unexpected lacing value: " + i16);
                        }
                        int i25 = 0;
                        int i26 = 0;
                        int i27 = 4;
                        while (true) {
                            int i28 = dVar.f3607M - i12;
                            if (i25 >= i28) {
                                i4 = i12;
                                i5 = i13;
                                dVar.f3608N[i28] = ((i3 - dVar.f3610P) - i27) - i26;
                                break;
                            }
                            dVar.f3608N[i25] = i13;
                            int i29 = i27 + 1;
                            dVar.j(pVar, i29);
                            if (oVar2.f4528a[i27] == 0) {
                                throw D.a(null, "No valid varint length mask found");
                            }
                            int i30 = i12;
                            int i31 = i13;
                            while (true) {
                                if (i31 >= 8) {
                                    i6 = i13;
                                    j2 = 0;
                                    i7 = i29;
                                    break;
                                }
                                int i32 = i30 << (7 - i31);
                                i6 = i13;
                                if ((oVar2.f4528a[i27] & i32) != 0) {
                                    i7 = i29 + i31;
                                    dVar.j(pVar, i7);
                                    j2 = oVar2.f4528a[i27] & i17 & (~i32);
                                    while (i29 < i7) {
                                        j2 = (j2 << 8) | ((long) (oVar2.f4528a[i29] & i17));
                                        i29++;
                                        i17 = 255;
                                    }
                                    if (i25 <= 0) {
                                        break;
                                    }
                                    j2 -= (1 << ((i31 * 7) + 6)) - 1;
                                    break;
                                }
                                i31++;
                                i13 = i6;
                                i17 = 255;
                            }
                            if (j2 < -2147483648L || j2 > 2147483647L) {
                                throw D.a(null, "EBML lacing sample size out of range.");
                            }
                            int i33 = (int) j2;
                            int[] iArr4 = dVar.f3608N;
                            if (i25 != 0) {
                                i33 += iArr4[i25 - 1];
                            }
                            iArr4[i25] = i33;
                            i26 += i33;
                            i25++;
                            i27 = i7;
                            i12 = i30;
                            i13 = i6;
                            i17 = 255;
                        }
                    }
                    byte[] bArr6 = oVar2.f4528a;
                    dVar.f3604J = dVar.l((bArr6[i4] & 255) | (bArr6[i5] << 8)) + dVar.f3598D;
                    if (cVar3.f3567d != 2 || (i2 == 163 && (oVar2.f4528a[2] & 128) == 128)) {
                        i11 = i4;
                    } else {
                        i11 = i5;
                    }
                    dVar.f3611Q = i11;
                    dVar.f3603I = 2;
                    dVar.f3606L = i5;
                }
            }
            i4 = 1;
            i5 = 0;
            byte[] bArr7 = oVar2.f4528a;
            dVar.f3604J = dVar.l((bArr7[i4] & 255) | (bArr7[i5] << 8)) + dVar.f3598D;
            if (cVar3.f3567d != 2) {
                i11 = i4;
            } else {
                i11 = i4;
            }
            dVar.f3611Q = i11;
            dVar.f3603I = 2;
            dVar.f3606L = i5;
        } else {
            i4 = 1;
        }
        if (i2 == 163) {
            while (true) {
                int i34 = dVar.f3606L;
                if (i34 >= dVar.f3607M) {
                    dVar.f3603I = 0;
                    return;
                }
                dVar.f(cVar3, ((long) ((dVar.f3606L * cVar3.f3568e) / 1000)) + dVar.f3604J, dVar.f3611Q, dVar.m(pVar, cVar3, dVar.f3608N[i34], false), 0);
                dVar.f3606L++;
            }
        } else {
            while (true) {
                int i35 = dVar.f3606L;
                if (i35 >= dVar.f3607M) {
                    return;
                }
                int[] iArr5 = dVar.f3608N;
                boolean z2 = i4;
                iArr5[i35] = dVar.m(pVar, cVar3, iArr5[i35], z2);
                dVar.f3606L += z2 ? 1 : 0;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:183:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:249:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:9:0x0040  */
    @Override // p031l1.o
    public void j(n nVar, k kVar) {
        Bundle bundle;
        switch (this.f2887j) {
            case 4:
                C.d dVar = (C.d) this.f2888k;
                if (((b) dVar.f276l) == null) {
                    return;
                }
                String str = (String) nVar.f3665j;
                str.getClass();
                if (!str.equals("Localization.getStringResource")) {
                    kVar.b();
                    return;
                }
                JSONObject jSONObject = (JSONObject) nVar.f3666k;
                try {
                    kVar.d(((b) dVar.f276l).l(jSONObject.getString("key"), jSONObject.has("locale") ? jSONObject.getString("locale") : null));
                    return;
                } catch (JSONException e2) {
                    kVar.a("error", e2.getMessage(), null);
                    return;
                }
            case 5:
                b bVar = (b) this.f2888k;
                if (((b) bVar.f2888k) == null) {
                    return;
                }
                String str2 = (String) nVar.f3665j;
                try {
                    if (str2.hashCode() == -1307105544 && str2.equals("activateSystemCursor")) {
                        try {
                            ((b) bVar.f2888k).g((String) ((HashMap) nVar.f3666k).get("kind"));
                            kVar.d(Boolean.TRUE);
                        } catch (Exception e3) {
                            kVar.a("error", "Error when setting cursors: " + e3.getMessage(), null);
                        }
                    }
                    return;
                } catch (Exception e4) {
                    kVar.a("error", "Unhandled error: " + e4.getMessage(), null);
                    return;
                }
            case 6:
            case 13:
            case 15:
            default:
                C.d dVar2 = (C.d) this.f2888k;
                if (((io.flutter.plugin.editing.k) dVar2.f276l) == null) {
                    return;
                }
                String str3 = (String) nVar.f3665j;
                Object obj = nVar.f3666k;
                str3.getClass();
                switch (str3) {
                    case "TextInput.setPlatformViewClient":
                        try {
                            JSONObject jSONObject2 = (JSONObject) obj;
                            int i2 = jSONObject2.getInt("platformViewId");
                            boolean zOptBoolean = jSONObject2.optBoolean("usesVirtualDisplay", false);
                            m mVar = ((io.flutter.plugin.editing.k) dVar2.f276l).f3109a;
                            View view = mVar.f3112a;
                            if (zOptBoolean) {
                                view.requestFocus();
                                mVar.f3116e = new l(3, i2);
                                mVar.f3113b.restartInput(view);
                                mVar.f3120i = false;
                            } else {
                                mVar.f3116e = new l(4, i2);
                                mVar.f3121j = null;
                            }
                            kVar.d(null);
                            return;
                        } catch (JSONException e5) {
                            kVar.a("error", e5.getMessage(), null);
                            return;
                        }
                    case "TextInput.setEditingState":
                        try {
                            ((io.flutter.plugin.editing.k) dVar2.f276l).c(q.a((JSONObject) obj));
                            kVar.d(null);
                            return;
                        } catch (JSONException e6) {
                            kVar.a("error", e6.getMessage(), null);
                            return;
                        }
                    case "TextInput.setClient":
                        try {
                            JSONArray jSONArray = (JSONArray) obj;
                            ((io.flutter.plugin.editing.k) dVar2.f276l).a(jSONArray.getInt(0), p028k1.o.a(jSONArray.getJSONObject(1)));
                            kVar.d(null);
                            return;
                        } catch (NoSuchFieldException | JSONException e7) {
                            kVar.a("error", e7.getMessage(), null);
                            return;
                        }
                    case "TextInput.hide":
                        m mVar2 = ((io.flutter.plugin.editing.k) dVar2.f276l).f3109a;
                        if (mVar2.f3116e.f3110a == 4) {
                            mVar2.d();
                        } else {
                            View view2 = mVar2.f3112a;
                            mVar2.d();
                            mVar2.f3113b.hideSoftInputFromWindow(view2.getApplicationWindowToken(), 0);
                        }
                        kVar.d(null);
                        return;
                    case "TextInput.show":
                        m mVar3 = ((io.flutter.plugin.editing.k) dVar2.f276l).f3109a;
                        InputMethodManager inputMethodManager = mVar3.f3113b;
                        View view3 = mVar3.f3112a;
                        p028k1.o oVar = mVar3.f3117f;
                        if (oVar == null || oVar.f3488g.f3494a != 11) {
                            view3.requestFocus();
                            inputMethodManager.showSoftInput(view3, 0);
                        } else {
                            mVar3.d();
                            inputMethodManager.hideSoftInputFromWindow(view3.getApplicationWindowToken(), 0);
                        }
                        kVar.d(null);
                        return;
                    case "TextInput.sendAppPrivateCommand":
                        try {
                            JSONObject jSONObject3 = (JSONObject) obj;
                            String string = jSONObject3.getString("action");
                            String string2 = jSONObject3.getString("data");
                            if (string2 == null || string2.isEmpty()) {
                                bundle = null;
                            } else {
                                bundle = new Bundle();
                                bundle.putString("data", string2);
                            }
                            m mVar4 = ((io.flutter.plugin.editing.k) dVar2.f276l).f3109a;
                            mVar4.f3113b.sendAppPrivateCommand(mVar4.f3112a, string, bundle);
                            kVar.d(null);
                            return;
                        } catch (JSONException e8) {
                            kVar.a("error", e8.getMessage(), null);
                            return;
                        }
                    case "TextInput.setEditableSizeAndTransform":
                        try {
                            JSONObject jSONObject4 = (JSONObject) obj;
                            double d2 = jSONObject4.getDouble("width");
                            double d3 = jSONObject4.getDouble("height");
                            JSONArray jSONArray2 = jSONObject4.getJSONArray("transform");
                            double[] dArr = new double[16];
                            for (int i3 = 0; i3 < 16; i3++) {
                                dArr[i3] = jSONArray2.getDouble(i3);
                            }
                            ((io.flutter.plugin.editing.k) dVar2.f276l).b(d2, d3, dArr);
                            kVar.d(null);
                            return;
                        } catch (JSONException e9) {
                            kVar.a("error", e9.getMessage(), null);
                            return;
                        }
                    case "TextInput.finishAutofillContext":
                        io.flutter.plugin.editing.k kVar2 = (io.flutter.plugin.editing.k) dVar2.f276l;
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        if (Build.VERSION.SDK_INT >= 26) {
                            AutofillManager autofillManager = kVar2.f3109a.f3114c;
                            if (autofillManager != null) {
                                if (zBooleanValue) {
                                    autofillManager.commit();
                                } else {
                                    autofillManager.cancel();
                                }
                            }
                        } else {
                            kVar2.getClass();
                        }
                        kVar.d(null);
                        return;
                    case "TextInput.clearClient":
                        m mVar5 = ((io.flutter.plugin.editing.k) dVar2.f276l).f3109a;
                        View view4 = mVar5.f3112a;
                        if (mVar5.f3116e.f3110a != 3) {
                            mVar5.f3119h.e(mVar5);
                            mVar5.d();
                            mVar5.f3117f = null;
                            mVar5.e(null);
                            mVar5.f3116e = new l(1, 0);
                            mVar5.m = null;
                            int i4 = p029l.d.f3503a;
                            p029l.q qVarA = p029l.c.a(view4);
                            if (qVarA != null && !qVarA.f3526a.m(8)) {
                                mVar5.f3113b.restartInput(view4);
                            }
                        }
                        kVar.d(null);
                        return;
                    case "TextInput.requestAutofill":
                        m mVar6 = ((io.flutter.plugin.editing.k) dVar2.f276l).f3109a;
                        View view5 = mVar6.f3112a;
                        if (Build.VERSION.SDK_INT >= 26 && mVar6.f3114c != null && mVar6.f3118g != null) {
                            String str4 = (String) mVar6.f3117f.f3491j.f1237j;
                            int[] iArr = new int[2];
                            view5.getLocationOnScreen(iArr);
                            Rect rect = new Rect(mVar6.m);
                            rect.offset(iArr[0], iArr[1]);
                            mVar6.f3114c.notifyViewEntered(view5, str4.hashCode(), rect);
                        }
                        kVar.d(null);
                        return;
                    default:
                        kVar.b();
                        return;
                }
            case 7:
                o(nVar, kVar);
                return;
            case 8:
                C.d dVar3 = (C.d) this.f2888k;
                if (((j) dVar3.f276l) == null) {
                    return;
                }
                String str5 = (String) nVar.f3665j;
                Object obj2 = nVar.f3666k;
                str5.getClass();
                switch (str5) {
                    case "create":
                        Map map = (Map) obj2;
                        boolean z2 = map.containsKey("hybrid") && ((Boolean) map.get("hybrid")).booleanValue();
                        ByteBuffer byteBufferWrap = map.containsKey("params") ? ByteBuffer.wrap((byte[]) map.get("params")) : null;
                        try {
                            if (((j) dVar3.f276l).M()) {
                                ((j) dVar3.f276l).F(new g(((Integer) map.get("id")).intValue(), (String) map.get("viewType"), 0.0d, 0.0d, 0.0d, 0.0d, ((Integer) map.get("direction")).intValue(), 0, byteBufferWrap));
                                kVar.d(null);
                                return;
                            }
                            if (z2) {
                                ((j) dVar3.f276l).r(new g(((Integer) map.get("id")).intValue(), (String) map.get("viewType"), 0.0d, 0.0d, 0.0d, 0.0d, ((Integer) map.get("direction")).intValue(), 3, byteBufferWrap));
                                kVar.d(null);
                                return;
                            }
                            boolean z3 = map.containsKey("hybridFallback") && ((Boolean) map.get("hybridFallback")).booleanValue();
                            long jK = ((j) dVar3.f276l).K(new g(((Integer) map.get("id")).intValue(), (String) map.get("viewType"), map.containsKey("top") ? ((Double) map.get("top")).doubleValue() : 0.0d, map.containsKey("left") ? ((Double) map.get("left")).doubleValue() : 0.0d, ((Double) map.get("width")).doubleValue(), ((Double) map.get("height")).doubleValue(), ((Integer) map.get("direction")).intValue(), z3 ? 2 : 1, byteBufferWrap));
                            if (jK != -2) {
                                kVar.d(Long.valueOf(jK));
                                return;
                            } else {
                                if (!z3) {
                                    throw new AssertionError("Platform view attempted to fall back to hybrid mode when not requested.");
                                }
                                kVar.d(null);
                                return;
                            }
                        } catch (IllegalStateException e10) {
                            kVar.a("error", Log.getStackTraceString(e10), null);
                            return;
                        }
                    case "offset":
                        Map map2 = (Map) obj2;
                        try {
                            ((j) dVar3.f276l).l(((Integer) map2.get("id")).intValue(), ((Double) map2.get("top")).doubleValue(), ((Double) map2.get("left")).doubleValue());
                            kVar.d(null);
                            return;
                        } catch (IllegalStateException e11) {
                            kVar.a("error", Log.getStackTraceString(e11), null);
                            return;
                        }
                    case "resize":
                        Map map3 = (Map) obj2;
                        try {
                            ((j) dVar3.f276l).N(new i(((Integer) map3.get("id")).intValue(), ((Double) map3.get("width")).doubleValue(), ((Double) map3.get("height")).doubleValue()), new w(kVar, 7));
                            return;
                        } catch (IllegalStateException e12) {
                            kVar.a("error", Log.getStackTraceString(e12), null);
                            return;
                        }
                    case "clearFocus":
                        try {
                            ((j) dVar3.f276l).y(((Integer) obj2).intValue());
                            kVar.d(null);
                            return;
                        } catch (IllegalStateException e13) {
                            kVar.a("error", Log.getStackTraceString(e13), null);
                            return;
                        }
                    case "synchronizeToNativeViewHierarchy":
                        try {
                            ((j) dVar3.f276l).h(((Boolean) obj2).booleanValue());
                            kVar.d(null);
                            return;
                        } catch (IllegalStateException e14) {
                            kVar.a("error", Log.getStackTraceString(e14), null);
                            return;
                        }
                    case "touch":
                        List list = (List) obj2;
                        try {
                            ((j) dVar3.f276l).v(new p028k1.h(((Integer) list.get(0)).intValue(), (Number) list.get(1), (Number) list.get(2), ((Integer) list.get(3)).intValue(), ((Integer) list.get(4)).intValue(), list.get(5), list.get(6), ((Integer) list.get(7)).intValue(), ((Integer) list.get(8)).intValue(), (float) ((Double) list.get(9)).doubleValue(), (float) ((Double) list.get(10)).doubleValue(), ((Integer) list.get(11)).intValue(), ((Integer) list.get(12)).intValue(), ((Integer) list.get(13)).intValue(), ((Integer) list.get(14)).intValue(), ((Number) list.get(15)).longValue()));
                            kVar.d(null);
                            return;
                        } catch (IllegalStateException e15) {
                            kVar.a("error", Log.getStackTraceString(e15), null);
                            return;
                        }
                    case "setDirection":
                        Map map4 = (Map) obj2;
                        try {
                            ((j) dVar3.f276l).m(((Integer) map4.get("id")).intValue(), ((Integer) map4.get("direction")).intValue());
                            kVar.d(null);
                            return;
                        } catch (IllegalStateException e16) {
                            kVar.a("error", Log.getStackTraceString(e16), null);
                            return;
                        }
                    case "dispose":
                        try {
                            ((j) dVar3.f276l).I(((Integer) ((Map) obj2).get("id")).intValue());
                            kVar.d(null);
                            return;
                        } catch (IllegalStateException e17) {
                            kVar.a("error", Log.getStackTraceString(e17), null);
                            return;
                        }
                    default:
                        kVar.b();
                        return;
                }
            case 9:
                C.d dVar4 = (C.d) this.f2888k;
                if (((io.flutter.plugin.platform.n) dVar4.f276l) == null) {
                    return;
                }
                String str6 = (String) nVar.f3665j;
                Object obj3 = nVar.f3666k;
                str6.getClass();
                switch (str6) {
                    case "create":
                        Map map5 = (Map) obj3;
                        try {
                            ((io.flutter.plugin.platform.n) dVar4.f276l).b(new g(((Integer) map5.get("id")).intValue(), (String) map5.get("viewType"), 0.0d, 0.0d, 0.0d, 0.0d, ((Integer) map5.get("direction")).intValue(), 0, map5.containsKey("params") ? ByteBuffer.wrap((byte[]) map5.get("params")) : null));
                            kVar.d(null);
                            return;
                        } catch (IllegalStateException e18) {
                            kVar.a("error", Log.getStackTraceString(e18), null);
                            return;
                        }
                    case "clearFocus":
                        try {
                            ((io.flutter.plugin.platform.n) dVar4.f276l).y(((Integer) obj3).intValue());
                            kVar.d(null);
                            return;
                        } catch (IllegalStateException e19) {
                            kVar.a("error", Log.getStackTraceString(e19), null);
                            return;
                        }
                    case "touch":
                        List list2 = (List) obj3;
                        try {
                            ((io.flutter.plugin.platform.n) dVar4.f276l).v(new p028k1.h(((Integer) list2.get(0)).intValue(), (Number) list2.get(1), (Number) list2.get(2), ((Integer) list2.get(3)).intValue(), ((Integer) list2.get(4)).intValue(), list2.get(5), list2.get(6), ((Integer) list2.get(7)).intValue(), ((Integer) list2.get(8)).intValue(), (float) ((Double) list2.get(9)).doubleValue(), (float) ((Double) list2.get(10)).doubleValue(), ((Integer) list2.get(11)).intValue(), ((Integer) list2.get(12)).intValue(), ((Integer) list2.get(13)).intValue(), ((Integer) list2.get(14)).intValue(), ((Number) list2.get(15)).longValue()));
                            kVar.d(null);
                            return;
                        } catch (IllegalStateException e20) {
                            kVar.a("error", Log.getStackTraceString(e20), null);
                            return;
                        }
                    case "setDirection":
                        Map map6 = (Map) obj3;
                        try {
                            ((io.flutter.plugin.platform.n) dVar4.f276l).m(((Integer) map6.get("id")).intValue(), ((Integer) map6.get("direction")).intValue());
                            kVar.d(null);
                            return;
                        } catch (IllegalStateException e21) {
                            kVar.a("error", Log.getStackTraceString(e21), null);
                            return;
                        }
                    case "isSurfaceControlEnabled":
                        FlutterJNI flutterJNI = ((io.flutter.plugin.platform.q) ((io.flutter.plugin.platform.n) dVar4.f276l).f3172k).f3181n;
                        kVar.d(Boolean.valueOf(flutterJNI == null ? false : flutterJNI.IsSurfaceControlEnabled()));
                        return;
                    case "dispose":
                        try {
                            ((io.flutter.plugin.platform.n) dVar4.f276l).I(((Integer) ((Map) obj3).get("id")).intValue());
                            kVar.d(null);
                            return;
                        } catch (IllegalStateException e22) {
                            kVar.a("error", Log.getStackTraceString(e22), null);
                            return;
                        }
                    default:
                        kVar.b();
                        return;
                }
            case 10:
                C.d dVar5 = (C.d) this.f2888k;
                if (((p039o1.a) dVar5.f276l) == null) {
                    return;
                }
                String str7 = (String) nVar.f3665j;
                Object obj4 = nVar.f3666k;
                str7.getClass();
                if (str7.equals("ProcessText.processTextAction")) {
                    try {
                        ArrayList arrayList = (ArrayList) obj4;
                        ((p039o1.a) dVar5.f276l).a((String) arrayList.get(0), (String) arrayList.get(1), ((Boolean) arrayList.get(2)).booleanValue(), kVar);
                        return;
                    } catch (IllegalStateException e23) {
                        kVar.a("error", e23.getMessage(), null);
                        return;
                    }
                }
                if (!str7.equals("ProcessText.queryTextActions")) {
                    kVar.b();
                    return;
                }
                try {
                    kVar.d(((p039o1.a) dVar5.f276l).b());
                    return;
                } catch (IllegalStateException e24) {
                    kVar.a("error", e24.getMessage(), null);
                    return;
                }
            case 11:
                p028k1.l lVar = (p028k1.l) this.f2888k;
                String str8 = (String) nVar.f3665j;
                Object obj5 = nVar.f3666k;
                str8.getClass();
                if (!str8.equals("get")) {
                    if (!str8.equals("put")) {
                        kVar.b();
                        return;
                    } else {
                        lVar.f3472b = (byte[]) obj5;
                        kVar.d(null);
                        return;
                    }
                }
                lVar.f3476f = true;
                if (lVar.f3475e || !lVar.f3471a) {
                    kVar.d(p028k1.l.a(lVar.f3472b));
                    return;
                } else {
                    lVar.f3474d = kVar;
                    return;
                }
            case 12:
                p(nVar, kVar);
                return;
            case 14:
                q(nVar, kVar);
                return;
            case 16:
                b bVar2 = (b) this.f2888k;
                if (((io.flutter.plugin.editing.i) bVar2.f2888k) == null) {
                    return;
                }
                String str9 = (String) nVar.f3665j;
                Object obj6 = nVar.f3666k;
                str9.getClass();
                if (!str9.equals("SpellCheck.initiateSpellCheck")) {
                    kVar.b();
                    return;
                }
                try {
                    ArrayList arrayList2 = (ArrayList) obj6;
                    ((io.flutter.plugin.editing.i) bVar2.f2888k).a((String) arrayList2.get(0), (String) arrayList2.get(1), kVar);
                    return;
                } catch (IllegalStateException e25) {
                    kVar.a("error", e25.getMessage(), null);
                    return;
                }
        }
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [e1.a] */
    public Bitmap k(ByteBuffer byteBuffer, T.A a2) {
        try {
            return ImageDecoder.decodeBitmap(ImageDecoder.createSource(byteBuffer), new ImageDecoder.OnHeaderDecodedListener() { // from class: e1.a
                @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                    b bVar = this.f2886a;
                    ColorSpace.Named unused = ColorSpace.Named.SRGB;
                    imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
                    imageDecoder.setAllocator(1);
                    p004b1.j jVar = (p004b1.j) bVar.f2888k;
                    if (jVar != null) {
                        Size size = imageInfo.getSize();
                        FlutterJNI.nativeImageHeaderCallback(jVar.f2817a, size.getWidth(), size.getHeight());
                    }
                }
            });
        } catch (IOException e2) {
            Log.e("FlutterImageDecoderImplDefault", "Failed to decode image", e2);
            return null;
        }
    }

    public String l(String str, String str2) {
        p033m1.a aVar = (p033m1.a) this.f2888k;
        Context contextCreateConfigurationContext = aVar.f3720b;
        if (str2 != null) {
            Locale localeA = p033m1.a.a(str2);
            Configuration configuration = new Configuration(aVar.f3720b.getResources().getConfiguration());
            configuration.setLocale(localeA);
            contextCreateConfigurationContext = aVar.f3720b.createConfigurationContext(configuration);
        }
        int identifier = contextCreateConfigurationContext.getResources().getIdentifier(str, "string", aVar.f3720b.getPackageName());
        if (identifier != 0) {
            return contextCreateConfigurationContext.getResources().getString(identifier);
        }
        return null;
    }

    public void m(long j2, int i2) throws D {
        p030l0.d dVar = (p030l0.d) this.f2888k;
        if (i2 == 20529) {
            if (j2 == 0) {
                return;
            }
            throw D.a(null, "ContentEncodingOrder " + j2 + " not supported");
        }
        if (i2 == 20530) {
            if (j2 == 1) {
                return;
            }
            throw D.a(null, "ContentEncodingScope " + j2 + " not supported");
        }
        switch (i2) {
            case 131:
                dVar.d(i2);
                dVar.f3644w.f3567d = (int) j2;
                return;
            case 136:
                dVar.d(i2);
                dVar.f3644w.W = j2 == 1;
                return;
            case 155:
                dVar.f3605K = dVar.l(j2);
                return;
            case 159:
                dVar.d(i2);
                dVar.f3644w.f3554P = (int) j2;
                return;
            case 176:
                dVar.d(i2);
                dVar.f3644w.m = (int) j2;
                return;
            case 179:
                dVar.b(i2);
                dVar.f3599E.b(dVar.l(j2));
                return;
            case 186:
                dVar.d(i2);
                dVar.f3644w.f3576n = (int) j2;
                return;
            case 215:
                dVar.d(i2);
                dVar.f3644w.f3566c = (int) j2;
                return;
            case 231:
                dVar.f3598D = dVar.l(j2);
                return;
            case 238:
                dVar.f3612R = (int) j2;
                return;
            case 241:
                if (dVar.f3601G) {
                    return;
                }
                dVar.b(i2);
                dVar.f3600F.b(j2);
                dVar.f3601G = true;
                return;
            case 251:
                dVar.f3613S = true;
                return;
            case 16871:
                dVar.d(i2);
                dVar.f3644w.f3570g = (int) j2;
                return;
            case 16980:
                if (j2 == 3) {
                    return;
                }
                throw D.a(null, "ContentCompAlgo " + j2 + " not supported");
            case 17029:
                if (j2 < 1 || j2 > 2) {
                    throw D.a(null, "DocTypeReadVersion " + j2 + " not supported");
                }
                return;
            case 17143:
                if (j2 == 1) {
                    return;
                }
                throw D.a(null, "EBMLReadVersion " + j2 + " not supported");
            case 18401:
                if (j2 == 5) {
                    return;
                }
                throw D.a(null, "ContentEncAlgo " + j2 + " not supported");
            case 18408:
                if (j2 == 1) {
                    return;
                }
                throw D.a(null, "AESSettingsCipherMode " + j2 + " not supported");
            case 21420:
                dVar.f3647z = j2 + dVar.f3640s;
                return;
            case 21432:
                int i3 = (int) j2;
                dVar.d(i2);
                if (i3 == 0) {
                    dVar.f3644w.f3586x = 0;
                    return;
                }
                if (i3 == 1) {
                    dVar.f3644w.f3586x = 2;
                    return;
                } else if (i3 == 3) {
                    dVar.f3644w.f3586x = 1;
                    return;
                } else {
                    if (i3 != 15) {
                        return;
                    }
                    dVar.f3644w.f3586x = 3;
                    return;
                }
            case 21680:
                dVar.d(i2);
                dVar.f3644w.f3578p = (int) j2;
                return;
            case 21682:
                dVar.d(i2);
                dVar.f3644w.f3580r = (int) j2;
                return;
            case 21690:
                dVar.d(i2);
                dVar.f3644w.f3579q = (int) j2;
                return;
            case 21930:
                dVar.d(i2);
                dVar.f3644w.f3560V = j2 == 1;
                return;
            case 21938:
                dVar.d(i2);
                p030l0.c cVar = dVar.f3644w;
                cVar.f3587y = true;
                cVar.f3577o = (int) j2;
                return;
            case 21998:
                dVar.d(i2);
                dVar.f3644w.f3569f = (int) j2;
                return;
            case 22186:
                dVar.d(i2);
                dVar.f3644w.f3557S = j2;
                return;
            case 22203:
                dVar.d(i2);
                dVar.f3644w.f3558T = j2;
                return;
            case 25188:
                dVar.d(i2);
                dVar.f3644w.f3555Q = (int) j2;
                return;
            case 30114:
                dVar.f3614T = j2;
                return;
            case 30321:
                dVar.d(i2);
                int i4 = (int) j2;
                if (i4 == 0) {
                    dVar.f3644w.f3581s = 0;
                    return;
                }
                if (i4 == 1) {
                    dVar.f3644w.f3581s = 1;
                    return;
                } else if (i4 == 2) {
                    dVar.f3644w.f3581s = 2;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    dVar.f3644w.f3581s = 3;
                    return;
                }
            case 2352003:
                dVar.d(i2);
                dVar.f3644w.f3568e = (int) j2;
                return;
            case 2807729:
                dVar.f3641t = j2;
                return;
            default:
                switch (i2) {
                    case 21945:
                        dVar.d(i2);
                        int i5 = (int) j2;
                        if (i5 == 1) {
                            dVar.f3644w.f3540B = 2;
                            return;
                        } else {
                            if (i5 != 2) {
                                return;
                            }
                            dVar.f3644w.f3540B = 1;
                            return;
                        }
                    case 21946:
                        dVar.d(i2);
                        int iG = C0128f.g((int) j2);
                        if (iG != -1) {
                            dVar.f3644w.f3539A = iG;
                            return;
                        }
                        return;
                    case 21947:
                        dVar.d(i2);
                        dVar.f3644w.f3587y = true;
                        int iF = C0128f.f((int) j2);
                        if (iF != -1) {
                            dVar.f3644w.f3588z = iF;
                            return;
                        }
                        return;
                    case 21948:
                        dVar.d(i2);
                        dVar.f3644w.f3541C = (int) j2;
                        return;
                    case 21949:
                        dVar.d(i2);
                        dVar.f3644w.f3542D = (int) j2;
                        return;
                    default:
                        return;
                }
        }
    }

    public b(c1.b bVar, int i2) {
        this.f2887j = i2;
        switch (i2) {
            case 13:
                new p031l1.i(bVar, "flutter/scribe", p031l1.l.f3663a).b(new b(this, 12));
                break;
            case 14:
            case 16:
            default:
                new p031l1.i(bVar, "flutter/mousecursor", s.f3670a).b(new b(this, 5));
                break;
            case 15:
                new p031l1.i(bVar, "flutter/sensitivecontent", s.f3670a).b(new b(this, 14));
                break;
            case 17:
                new p031l1.i(bVar, "flutter/spellcheck", s.f3670a).b(new b(this, 16));
                break;
        }
    }

    public b(C0125c c0125c) {
        this.f2887j = 25;
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(c0125c.f4054a).setFlags(0).setUsage(1);
        int i2 = p044r.w.f4543a;
        if (i2 >= 29) {
            usage.setAllowedCapturePolicy(1);
        }
        if (i2 >= 32) {
            usage.setSpatializationBehavior(0);
        }
        this.f2888k = usage.build();
    }

    public b(p031l1.f fVar) {
        this.f2887j = 3;
        new p031l1.i(fVar, "flutter/keyboard", s.f3670a).b(new C.d(this));
    }

    public b(UUID uuid, int i2, byte[] bArr) {
        this.f2887j = 23;
        this.f2888k = uuid;
    }

    public b() {
        this.f2887j = 26;
        this.f2888k = new M.d();
    }
}
