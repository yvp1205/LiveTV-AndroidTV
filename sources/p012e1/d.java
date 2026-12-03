package p012e1;

import K0.n;
import K0.p;
import K1.AbstractC0035p;
import S0.e0;
import T.A;
import T.K;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import io.flutter.plugins.GeneratedPluginRegistrant;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p004b1.c;
import p029l.e;
import p029l.f;
import p029l.i;
import p029l.q;
import p037o.C;
import p042q0.a;
import p044r.k;
import p044r.o;
import p052v.D;
import p059z.b;
import p059z.m;
import w.g;
import w.h;
import w.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static long A(o oVar, int i2, int i3) {
        oVar.G(i2);
        if (oVar.a() < 5) {
            return -9223372036854775807L;
        }
        int iH = oVar.h();
        if ((8388608 & iH) != 0 || ((2096896 & iH) >> 8) != i3 || (iH & 32) == 0 || oVar.u() < 7 || oVar.a() < 7 || (oVar.u() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        oVar.f(bArr, 0, 6);
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((((long) bArr[4]) & 255) >> 7);
    }

    public static void B(c cVar) {
        try {
            GeneratedPluginRegistrant.class.getDeclaredMethod("registerWith", c.class).invoke(null, cVar);
        } catch (Exception e2) {
            Log.e("GeneratedPluginsRegister", "Tried to automatically register plugins with FlutterEngine (" + cVar + ") but could not find or invoke the GeneratedPluginRegistrant.");
            Log.e("GeneratedPluginsRegister", "Received exception while registering", e2);
        }
    }

    public static j C(Context context, D d2, boolean z2, String str) {
        MediaMetricsManager mediaMetricsManagerE = g.e(context.getSystemService("media_metrics"));
        h hVar = mediaMetricsManagerE == null ? null : new h(context, mediaMetricsManagerE.createPlaybackSession());
        if (hVar == null) {
            k.w("ExoPlayerImpl", "MediaMetricsService unavailable.");
            return new j(LogSessionId.LOG_SESSION_ID_NONE, str);
        }
        if (z2) {
            w.c cVar = d2.f4973r;
            cVar.getClass();
            cVar.f5324f.a(hVar);
        }
        return new j(hVar.f5347c.getSessionId(), str);
    }

    public static p054w0.g D(p054w0.g gVar, String[] strArr, Map map) {
        int i2 = 0;
        if (gVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (p054w0.g) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                p054w0.g gVar2 = new p054w0.g();
                int length = strArr.length;
                while (i2 < length) {
                    gVar2.a((p054w0.g) map.get(strArr[i2]));
                    i2++;
                }
                return gVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                gVar.a((p054w0.g) map.get(strArr[0]));
                return gVar;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i2 < length2) {
                    gVar.a((p054w0.g) map.get(strArr[i2]));
                    i2++;
                }
            }
        }
        return gVar;
    }

    public static void G(Window window, boolean z2) {
        if (Build.VERSION.SDK_INT >= 30) {
            e.a(window, z2);
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z2 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
    }

    public static void H(K k2) {
        k2.t(3);
        k2.t(8);
        boolean zH = k2.h();
        boolean zH2 = k2.h();
        if (zH) {
            k2.t(5);
        }
        if (zH2) {
            k2.t(6);
        }
    }

    public static void I(K k2) {
        int i2;
        int i3 = k2.i(2);
        if (i3 == 0) {
            k2.t(6);
            return;
        }
        int iZ = z(k2, 5, 8, 16) + 1;
        if (i3 == 1) {
            k2.t(iZ * 7);
            return;
        }
        if (i3 == 2) {
            boolean zH = k2.h();
            int i4 = zH ? 1 : 5;
            int i5 = zH ? 7 : 5;
            int i6 = zH ? 8 : 6;
            int i7 = 0;
            while (i7 < iZ) {
                if (k2.h()) {
                    k2.t(7);
                    i2 = 0;
                } else {
                    if (k2.i(2) == 3 && k2.i(i5) * i4 != 0) {
                        k2.s();
                    }
                    i2 = k2.i(i6) * i4;
                    if (i2 != 0 && i2 != 180) {
                        k2.s();
                    }
                    k2.s();
                }
                if (i2 != 0 && i2 != 180 && k2.h()) {
                    i7++;
                }
                i7++;
            }
        }
    }

    public static boolean J(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr.length >= bArr2.length) {
            for (int i2 = 0; i2 < bArr2.length; i2++) {
                if (bArr[i2] == bArr2[i2]) {
                }
            }
            return true;
        }
        return false;
    }

    public static final void K(Object obj) throws Throwable {
        if (obj instanceof u1.c) {
            throw ((u1.c) obj).f4919j;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    public static void L(p042q0.d dVar, p042q0.k kVar, p044r.c cVar) {
        int iA;
        boolean z2;
        long j2 = kVar.f4435a;
        if (j2 == -9223372036854775807L) {
            iA = 0;
        } else {
            iA = dVar.a(j2);
            if (iA == -1) {
                iA = dVar.f();
            }
            if (iA > 0 && dVar.d(iA - 1) == j2) {
                iA--;
            }
        }
        if (j2 == -9223372036854775807L || iA >= dVar.f()) {
            z2 = false;
        } else {
            List listE = dVar.e(j2);
            long jD = dVar.d(iA);
            if (listE.isEmpty()) {
                z2 = false;
            } else {
                long j3 = kVar.f4435a;
                if (j3 < jD) {
                    cVar.accept(new a(listE, j3, jD - j3));
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
        }
        for (int i2 = iA; i2 < dVar.f(); i2++) {
            t(dVar, i2, cVar);
        }
        if (kVar.f4436b) {
            if (z2) {
                iA--;
            }
            for (int i3 = 0; i3 < iA; i3++) {
                t(dVar, i3, cVar);
            }
            if (z2) {
                cVar.accept(new a(dVar.e(j2), dVar.d(iA), j2 - dVar.d(iA)));
            }
        }
    }

    public static boolean M(View view, t1.c cVar) {
        if (view != null) {
            if (cVar.c(view)) {
                return true;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    if (M(viewGroup.getChildAt(i2), cVar)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static Object N(Object obj) {
        if (obj == null) {
            return JSONObject.NULL;
        }
        if ((obj instanceof JSONArray) || (obj instanceof JSONObject) || obj.equals(JSONObject.NULL)) {
            return obj;
        }
        try {
            if (obj instanceof Collection) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    jSONArray.put(N(it.next()));
                }
                return jSONArray;
            }
            if (obj.getClass().isArray()) {
                JSONArray jSONArray2 = new JSONArray();
                int length = Array.getLength(obj);
                for (int i2 = 0; i2 < length; i2++) {
                    jSONArray2.put(N(Array.get(obj, i2)));
                }
                return jSONArray2;
            }
            if (obj instanceof Map) {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    jSONObject.put((String) entry.getKey(), N(entry.getValue()));
                }
                return jSONObject;
            }
            if ((obj instanceof Boolean) || (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short) || (obj instanceof String)) {
                return obj;
            }
            if (obj.getClass().getPackage().getName().startsWith("java.")) {
                return obj.toString();
            }
            return null;
        } catch (Exception unused) {
        }
    }

    public static ArrayList O(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(th.toString());
        arrayList.add(th.getClass().getSimpleName());
        arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return arrayList;
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, Object obj, int i2, int i3) {
        for (Object obj2 : spannableStringBuilder.getSpans(i2, i3, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i2 && spannableStringBuilder.getSpanEnd(obj2) == i3 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i2, i3, 33);
    }

    public static void b(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        E1.h.e(th, "<this>");
        E1.h.e(th2, "exception");
        if (th != th2) {
            Integer num = A1.a.f51a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = z1.a.f6230a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static Bitmap c(Bitmap bitmap, int i2) {
        if (bitmap != null) {
            switch (i2) {
                case 1:
                case 3:
                case 6:
                case 8:
                    break;
                case 2:
                case 4:
                case 5:
                case 7:
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Matrix matrix = new Matrix();
                    if (i2 == 2 || i2 == 7) {
                        matrix.setScale(-1.0f, 1.0f, width / 2.0f, height / 2.0f);
                    } else {
                        if (i2 != 4 && i2 != 5) {
                            return bitmap;
                        }
                        matrix.setScale(1.0f, -1.0f, width / 2.0f, height / 2.0f);
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
                    if (bitmapCreateBitmap != bitmap) {
                        bitmap.recycle();
                    }
                    return bitmapCreateBitmap;
                default:
                    Log.e("ImageUtils", "Unknown EXIF orientation: " + i2);
                    return bitmap;
            }
        }
        return bitmap;
    }

    public static p048t.k d(m mVar, String str, p059z.j jVar, int i2) {
        Map map = Collections.EMPTY_MAP;
        Uri uriU = k.u(str, jVar.f5886c);
        long j2 = jVar.f5884a;
        long j3 = jVar.f5885b;
        String strC = mVar.c();
        if (strC == null) {
            strC = k.u(((b) mVar.f5892k.get(0)).f5842a, jVar.f5886c).toString();
        }
        String str2 = strC;
        k.i(uriU, "The uri must be set.");
        return new p048t.k(uriU, 1, null, e0.f2199p, j2, j3, str2, i2);
    }

    public static void e(Context context, t1.b bVar) throws Exception {
        Rect rect;
        i gVar;
        q qVarB;
        Activity activityM = m(context);
        if (activityM != null) {
            n.f1109a.getClass();
            int i2 = p.f1110b;
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                rect = ((WindowManager) activityM.getSystemService(WindowManager.class)).getMaximumWindowMetrics().getBounds();
                E1.h.d(rect, "wm.maximumWindowMetrics.bounds");
            } else {
                Object systemService = activityM.getSystemService("window");
                E1.h.c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                E1.h.d(defaultDisplay, "display");
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                rect = new Rect(0, 0, point.x, point.y);
            }
            if (i3 < 30) {
                if (i3 >= 30) {
                    gVar = new p029l.h();
                } else {
                    gVar = i3 >= 29 ? new p029l.g() : new f();
                }
                qVarB = gVar.b();
                E1.h.d(qVarB, "{\n            WindowInse…ilder().build()\n        }");
            } else {
                if (i3 < 30) {
                    throw new Exception("Incompatible SDK version");
                }
                qVarB = O0.b.f1782a.a(activityM);
            }
            int i4 = rect.left;
            int i5 = rect.top;
            int i6 = rect.right;
            int i7 = rect.bottom;
            if (i4 > i6) {
                throw new IllegalArgumentException(("Left must be less than or equal to right, left: " + i4 + ", right: " + i6).toString());
            }
            if (i5 <= i7) {
                E1.h.e(qVarB, "_windowInsetsCompat");
                ((c) bVar).f2767a.updateDisplayMetrics(0, new Rect(i4, i5, i6, i7).width(), new Rect(i4, i5, i6, i7).height(), context.getResources().getDisplayMetrics().density);
            } else {
                throw new IllegalArgumentException(("top must be less than or equal to bottom, top: " + i5 + ", bottom: " + i7).toString());
            }
        }
    }

    public static void i(p048t.h hVar) {
        if (hVar != null) {
            try {
                hVar.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] j(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            jArr[i2] = iArr[i2];
        }
        return jArr;
    }

    public static final u1.c k(Throwable th) {
        E1.h.e(th, "exception");
        return new u1.c(th);
    }

    public static Bitmap l(byte[] bArr, int i2) throws IOException {
        int iE;
        int i3 = 0;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, i2, null);
        if (bitmapDecodeByteArray == null) {
            throw p037o.D.a(new IllegalStateException(), "Could not decode image data");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            p034n.g gVar = new p034n.g(byteArrayInputStream);
            byteArrayInputStream.close();
            p034n.c cVarC = gVar.c("Orientation");
            if (cVarC == null) {
                iE = 1;
            } else {
                try {
                    iE = cVarC.e(gVar.f3769e);
                } catch (NumberFormatException unused) {
                    iE = 1;
                }
            }
            switch (iE) {
                case 3:
                case 4:
                    i3 = 180;
                    break;
                case 5:
                case 8:
                    i3 = 270;
                    break;
                case 6:
                case 7:
                    i3 = 90;
                    break;
            }
            if (i3 == 0) {
                return bitmapDecodeByteArray;
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(i3);
            return Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static Activity m(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static int n(String str) {
        if (str == null) {
            return -1;
        }
        String strM = C.m(str);
        strM.getClass();
        switch (strM) {
            case "audio/eac3-joc":
            case "audio/ac3":
            case "audio/eac3":
                return 0;
            case "video/mp2p":
                return 10;
            case "video/mp2t":
                return 11;
            case "video/webm":
            case "audio/x-matroska":
            case "application/webm":
            case "audio/webm":
            case "video/x-matroska":
                return 6;
            case "audio/amr-wb":
            case "audio/amr":
            case "audio/3gpp":
                return 3;
            case "image/avif":
                return 21;
            case "image/heic":
            case "image/heif":
                return 20;
            case "image/jpeg":
                return 14;
            case "image/webp":
                return 18;
            case "application/mp4":
            case "audio/mp4":
            case "video/mp4":
                return 8;
            case "video/x-msvideo":
                return 16;
            case "text/vtt":
                return 13;
            case "image/bmp":
                return 19;
            case "image/png":
                return 17;
            case "video/x-flv":
                return 5;
            case "audio/ac4":
                return 1;
            case "audio/ogg":
                return 9;
            case "audio/wav":
                return 12;
            case "audio/flac":
                return 4;
            case "audio/midi":
                return 15;
            case "audio/mpeg":
                return 7;
            default:
                return -1;
        }
    }

    public static int o(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
            return 15;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
            return 14;
        }
        if (lastPathSegment.endsWith(".avi")) {
            return 16;
        }
        if (lastPathSegment.endsWith(".png")) {
            return 17;
        }
        if (lastPathSegment.endsWith(".webp")) {
            return 18;
        }
        if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
            return 19;
        }
        if (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) {
            return 20;
        }
        return lastPathSegment.endsWith(".avif") ? 21 : -1;
    }

    public static w1.d p(w1.d dVar) {
        E1.h.e(dVar, "<this>");
        y1.b bVar = dVar instanceof y1.b ? (y1.b) dVar : null;
        if (bVar == null || (dVar = bVar.f5833l) != null) {
            return dVar;
        }
        w1.i iVar = bVar.f5832k;
        E1.h.b(iVar);
        w1.f fVar = (w1.f) iVar.d(w1.e.f5438j);
        w1.d hVar = fVar != null ? new P1.h((AbstractC0035p) fVar, bVar) : bVar;
        bVar.f5833l = hVar;
        return hVar;
    }

    public static List q(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        E1.h.d(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static C.p r(Context context) {
        String string;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Bundle bundle = applicationInfo.metaData;
            String str = p004b1.e.f2793a.f2791b;
            String str2 = p004b1.e.f2794b.f2791b;
            String string2 = null;
            if (bundle == null) {
                string = null;
            } else {
                string = bundle.getString(str, null);
                if (string == null) {
                    string = bundle.getString(str2);
                }
            }
            Bundle bundle2 = applicationInfo.metaData;
            String str3 = p004b1.e.f2798f.f2791b;
            if (bundle2 != null) {
                bundle2.getString(str3, null);
            }
            Bundle bundle3 = applicationInfo.metaData;
            String str4 = p004b1.e.f2799g.f2791b;
            if (bundle3 != null) {
                bundle3.getString(str4, null);
            }
            Bundle bundle4 = applicationInfo.metaData;
            String str5 = p004b1.e.f2795c.f2791b;
            String str6 = p004b1.e.f2796d.f2791b;
            if (bundle4 != null && (string2 = bundle4.getString(str5, null)) == null) {
                string2 = bundle4.getString(str6);
            }
            String str7 = applicationInfo.nativeLibraryDir;
            C.p pVar = new C.p();
            if (string == null) {
                string = "libapp.so";
            }
            pVar.f340l = string;
            if (string2 == null) {
                string2 = "flutter_assets";
            }
            pVar.f338j = string2;
            pVar.f339k = str7;
            return pVar;
        } catch (PackageManager.NameNotFoundException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static w1.i s(w1.g gVar, w1.h hVar) {
        E1.h.e(hVar, "key");
        return E1.h.a(gVar.getKey(), hVar) ? w1.j.f5439j : gVar;
    }

    public static void t(p042q0.d dVar, int i2, p044r.c cVar) {
        long jD = dVar.d(i2);
        List listE = dVar.e(jD);
        if (listE.isEmpty()) {
            return;
        }
        if (i2 == dVar.f() - 1) {
            throw new IllegalStateException();
        }
        long jD2 = dVar.d(i2 + 1) - dVar.d(i2);
        if (jD2 > 0) {
            cVar.accept(new a(listE, jD, jD2));
        }
    }

    public static w1.i u(w1.g gVar, w1.i iVar) {
        E1.h.e(iVar, "context");
        return v(gVar, iVar);
    }

    public static w1.i v(w1.i iVar, w1.i iVar2) {
        E1.h.e(iVar2, "context");
        return iVar2 == w1.j.f5439j ? iVar : (w1.i) iVar2.c(iVar, new w1.b(1));
    }

    public static void y(A a2, MediaExtractor mediaExtractor) {
        try {
            int trackCount = mediaExtractor.getTrackCount();
            for (int i2 = 0; i2 < trackCount; i2++) {
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i2);
                String string = trackFormat.getString("mime");
                if (string != null && string.startsWith("image/")) {
                    int integer = trackFormat.containsKey("rotation-degrees") ? trackFormat.getInteger("rotation-degrees") : 0;
                    int i3 = a2.f2264g;
                    int i4 = a2.f2263f;
                    if (integer != 90 && integer != 270) {
                        i4 = i3;
                        i3 = i4;
                    }
                    a2.f2259b = i3;
                    a2.f2258a = i4;
                    a2.f2260c = integer;
                    return;
                }
            }
        } catch (Exception e2) {
            Log.e("MediaMetadataReader", "Failed to decode HEIF image using MediaExtractor", e2);
        }
    }

    public static int z(K k2, int i2, int i3, int i4) {
        k.c(Math.max(Math.max(i2, i3), i4) <= 31);
        int i5 = (1 << i2) - 1;
        int i6 = (1 << i3) - 1;
        p000a.a.i(p000a.a.i(i5, i6), 1 << i4);
        if (k2.b() < i2) {
            return -1;
        }
        int i7 = k2.i(i2);
        if (i7 == i5) {
            if (k2.b() < i3) {
                return -1;
            }
            int i8 = k2.i(i3);
            i7 += i8;
            if (i8 == i6) {
                if (k2.b() < i4) {
                    return -1;
                }
                return k2.i(i4) + i7;
            }
        }
        return i7;
    }

    public abstract void F(boolean z2);

    public abstract boolean f(p013f.g gVar, p013f.c cVar, p013f.c cVar2);

    public abstract boolean g(p013f.g gVar, Object obj, Object obj2);

    public abstract boolean h(p013f.g gVar, p013f.f fVar, p013f.f fVar2);

    public abstract void w(p013f.f fVar, p013f.f fVar2);

    public abstract void x(p013f.f fVar, Thread thread);

    public void E(boolean z2) {
    }
}
