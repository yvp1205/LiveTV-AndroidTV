package p029l;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import p019h.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends o {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f3510h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Method f3511i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Class f3512j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Field f3513k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Field f3514l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets f3515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a[] f3516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f3517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q f3518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f3519g;

    public j(q qVar, WindowInsets windowInsets) {
        super(qVar);
        this.f3517e = null;
        this.f3515c = windowInsets;
    }

    private a r() {
        q qVar = this.f3518f;
        return qVar != null ? qVar.f3526a.g() : a.f2953e;
    }

    private a s(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f3510h) {
            u();
        }
        Method method = f3511i;
        if (method != null && f3512j != null && f3513k != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f3513k.get(f3514l.get(objInvoke));
                if (rect != null) {
                    return a.a(rect.left, rect.top, rect.right, rect.bottom);
                }
            } catch (ReflectiveOperationException e2) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
            }
        }
        return null;
    }

    private static void u() {
        try {
            f3511i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f3512j = cls;
            f3513k = cls.getDeclaredField("mVisibleInsets");
            f3514l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f3513k.setAccessible(true);
            f3514l.setAccessible(true);
        } catch (ReflectiveOperationException e2) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
        }
        f3510h = true;
    }

    @Override // p029l.o
    public void d(View view) {
        a aVarS = s(view);
        if (aVarS == null) {
            aVarS = a.f2953e;
        }
        v(aVarS);
    }

    @Override // p029l.o
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.f3519g, ((j) obj).f3519g);
        }
        return false;
    }

    @Override // p029l.o
    public final a i() {
        if (this.f3517e == null) {
            WindowInsets windowInsets = this.f3515c;
            this.f3517e = a.a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f3517e;
    }

    @Override // p029l.o
    public boolean l() {
        return this.f3515c.isRound();
    }

    @Override // p029l.o
    public boolean m(int i2) {
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0 && !t(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // p029l.o
    public void n(a[] aVarArr) {
        this.f3516d = aVarArr;
    }

    @Override // p029l.o
    public void o(q qVar) {
        this.f3518f = qVar;
    }

    public a q(int i2, boolean z2) {
        a aVarG;
        int i3;
        if (i2 == 1) {
            return z2 ? a.a(0, Math.max(r().f2955b, i().f2955b), 0, 0) : a.a(0, i().f2955b, 0, 0);
        }
        if (i2 == 2) {
            if (z2) {
                a aVarR = r();
                a aVarG2 = g();
                return a.a(Math.max(aVarR.f2954a, aVarG2.f2954a), 0, Math.max(aVarR.f2956c, aVarG2.f2956c), Math.max(aVarR.f2957d, aVarG2.f2957d));
            }
            a aVarI = i();
            q qVar = this.f3518f;
            aVarG = qVar != null ? qVar.f3526a.g() : null;
            int iMin = aVarI.f2957d;
            if (aVarG != null) {
                iMin = Math.min(iMin, aVarG.f2957d);
            }
            return a.a(aVarI.f2954a, 0, aVarI.f2956c, iMin);
        }
        a aVar = a.f2953e;
        if (i2 == 8) {
            a[] aVarArr = this.f3516d;
            aVarG = aVarArr != null ? aVarArr[3] : null;
            if (aVarG != null) {
                return aVarG;
            }
            a aVarI2 = i();
            a aVarR2 = r();
            int i4 = aVarI2.f2957d;
            if (i4 > aVarR2.f2957d) {
                return a.a(0, 0, 0, i4);
            }
            a aVar2 = this.f3519g;
            if (aVar2 != null && !aVar2.equals(aVar) && (i3 = this.f3519g.f2957d) > aVarR2.f2957d) {
                return a.a(0, 0, 0, i3);
            }
        } else {
            if (i2 == 16) {
                return h();
            }
            if (i2 == 32) {
                return f();
            }
            if (i2 == 64) {
                return j();
            }
            if (i2 == 128) {
                q qVar2 = this.f3518f;
                b bVarE = qVar2 != null ? qVar2.f3526a.e() : e();
                if (bVarE != null) {
                    int i5 = Build.VERSION.SDK_INT;
                    return a.a(i5 >= 28 ? a.d(bVarE.f3502a) : 0, i5 >= 28 ? a.f(bVarE.f3502a) : 0, i5 >= 28 ? a.e(bVarE.f3502a) : 0, i5 >= 28 ? a.c(bVarE.f3502a) : 0);
                }
            }
        }
        return aVar;
    }

    public boolean t(int i2) {
        if (i2 != 1 && i2 != 2) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 8 && i2 != 128) {
                return true;
            }
        }
        return !q(i2, false).equals(a.f2953e);
    }

    public void v(a aVar) {
        this.f3519g = aVar;
    }
}
