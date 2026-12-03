package K0;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import androidx.window.extensions.core.util.function.Consumer;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes.dex */
public final class d extends E1.i implements D1.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1088k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ e f1089l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(e eVar, int i2) {
        super(0);
        this.f1088k = i2;
        this.f1089l = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0092  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:47:0x0163  */
    @Override // D1.a
    public final Object c() throws NoSuchMethodException, ClassNotFoundException {
        boolean z2;
        Class clsB;
        boolean z3;
        boolean z4;
        switch (this.f1088k) {
            case 0:
                Class<?> clsLoadClass = this.f1089l.f1090a.loadClass("androidx.window.extensions.layout.FoldingFeature");
                E1.h.d(clsLoadClass, "loader.loadClass(FOLDING_FEATURE_CLASS)");
                Method method = clsLoadClass.getMethod("getBounds", null);
                Method method2 = clsLoadClass.getMethod("getType", null);
                Method method3 = clsLoadClass.getMethod("getState", null);
                E1.h.d(method, "getBoundsMethod");
                if (p000a.a.u(method, E1.l.a(Rect.class)) && Modifier.isPublic(method.getModifiers())) {
                    E1.h.d(method2, "getTypeMethod");
                    Class cls = Integer.TYPE;
                    if (p000a.a.u(method2, E1.l.a(cls)) && Modifier.isPublic(method2.getModifiers())) {
                        E1.h.d(method3, "getStateMethod");
                        if (p000a.a.u(method3, E1.l.a(cls)) && Modifier.isPublic(method3.getModifiers())) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            case 1:
                e eVar = this.f1089l;
                try {
                    clsB = eVar.f1091b.b();
                    break;
                } catch (ClassNotFoundException unused) {
                    clsB = null;
                }
                if (clsB == null) {
                    return Boolean.FALSE;
                }
                Class<?> clsLoadClass2 = eVar.f1090a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                E1.h.d(clsLoadClass2, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                Method method4 = clsLoadClass2.getMethod("addWindowLayoutInfoListener", Activity.class, clsB);
                Method method5 = clsLoadClass2.getMethod("removeWindowLayoutInfoListener", clsB);
                E1.h.d(method4, "addListenerMethod");
                if (Modifier.isPublic(method4.getModifiers())) {
                    E1.h.d(method5, "removeListenerMethod");
                    if (Modifier.isPublic(method5.getModifiers())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case 2:
                Class<?> clsLoadClass3 = this.f1089l.f1090a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                E1.h.d(clsLoadClass3, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                Method method6 = clsLoadClass3.getMethod("addWindowLayoutInfoListener", Context.class, Consumer.class);
                Method method7 = clsLoadClass3.getMethod("removeWindowLayoutInfoListener", Consumer.class);
                E1.h.d(method6, "addListenerMethod");
                if (Modifier.isPublic(method6.getModifiers())) {
                    E1.h.d(method7, "removeListenerMethod");
                    if (Modifier.isPublic(method7.getModifiers())) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                } else {
                    z4 = false;
                }
                return Boolean.valueOf(z4);
            default:
                e eVar2 = this.f1089l;
                Class<?> clsLoadClass4 = eVar2.f1092c.f654a.loadClass("androidx.window.extensions.WindowExtensions");
                E1.h.d(clsLoadClass4, "loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)");
                Method method8 = clsLoadClass4.getMethod("getWindowLayoutComponent", null);
                Class<?> clsLoadClass5 = eVar2.f1090a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                E1.h.d(clsLoadClass5, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                E1.h.d(method8, "getWindowLayoutComponentMethod");
                return Boolean.valueOf(Modifier.isPublic(method8.getModifiers()) && method8.getReturnType().equals(clsLoadClass5));
        }
    }
}
