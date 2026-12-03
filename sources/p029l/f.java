package p029l;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class f extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Field f3504b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f3505c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Constructor f3506d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f3507e = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowInsets f3508a = c();

    private static WindowInsets c() {
        if (!f3505c) {
            try {
                f3504b = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e2) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e2);
            }
            f3505c = true;
        }
        Field field = f3504b;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e3) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e3);
            }
        }
        if (!f3507e) {
            try {
                f3506d = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e4) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e4);
            }
            f3507e = true;
        }
        Constructor constructor = f3506d;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e5) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e5);
            }
        }
        return null;
    }

    @Override // p029l.i
    public q b() {
        a();
        q qVarA = q.a(null, this.f3508a);
        o oVar = qVarA.f3526a;
        oVar.n(null);
        oVar.p(null);
        return qVarA;
    }
}
