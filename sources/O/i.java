package O;

import S0.I;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Display;
import android.view.WindowManager;
import android.view.accessibility.CaptioningManager;
import java.util.Locale;
import p037o.S;

/* JADX INFO: loaded from: classes.dex */
public final class i extends S {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1709r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1710s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1711t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1712u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1713v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1714w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1715x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final SparseArray f1716y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final SparseBooleanArray f1717z;

    /* JADX WARN: Code duplicated, block: B:47:0x00de  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f6  */
    public i(Context context) {
        CaptioningManager captioningManager;
        Point point;
        Point point2;
        int i2 = p044r.w.f4543a;
        if ((i2 >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
            this.f4012o = 1088;
            Locale locale = captioningManager.getLocale();
            if (locale != null) {
                this.f4011n = I.n(locale.toLanguageTag());
            }
        }
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            windowManager.getClass();
            display = windowManager.getDefaultDisplay();
        }
        if (display.getDisplayId() == 0 && p044r.w.I(context)) {
            String strB = i2 < 28 ? p044r.w.B("sys.display-size") : p044r.w.B("vendor.display-size");
            if (!TextUtils.isEmpty(strB)) {
                try {
                    String[] strArrSplit = strB.trim().split("x", -1);
                    if (strArrSplit.length == 2) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        if (i3 > 0 && i4 > 0) {
                            point2 = new Point(i3, i4);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                p044r.k.k("Util", "Invalid display size: " + strB);
            }
            if ("Sony".equals(p044r.w.f4545c) && p044r.w.f4546d.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                point = new Point(3840, 2160);
            } else {
                point = new Point();
                if (i2 >= 23) {
                    Display.Mode mode = display.getMode();
                    point.x = mode.getPhysicalWidth();
                    point.y = mode.getPhysicalHeight();
                } else {
                    display.getRealSize(point);
                }
            }
            point2 = point;
        } else {
            point = new Point();
            if (i2 >= 23) {
                Display.Mode mode2 = display.getMode();
                point.x = mode2.getPhysicalWidth();
                point.y = mode2.getPhysicalHeight();
            } else {
                display.getRealSize(point);
            }
            point2 = point;
        }
        a(point2.x, point2.y);
        this.f1716y = new SparseArray();
        this.f1717z = new SparseBooleanArray();
        b();
    }

    @Override // p037o.S
    public final S a(int i2, int i3) {
        super.a(i2, i3);
        return this;
    }

    public final void b() {
        this.f1709r = true;
        this.f1710s = true;
        this.f1711t = true;
        this.f1712u = true;
        this.f1713v = true;
        this.f1714w = true;
        this.f1715x = true;
    }

    public i() {
        this.f1716y = new SparseArray();
        this.f1717z = new SparseBooleanArray();
        b();
    }
}
