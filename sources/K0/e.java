package K0;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClassLoader f1090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G0.b f1091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G0.b f1092c;

    public e(ClassLoader classLoader, G0.b bVar) {
        this.f1090a = classLoader;
        this.f1091b = bVar;
        this.f1092c = new G0.b(classLoader);
    }

    public final WindowLayoutComponent a() {
        G0.b bVar = this.f1092c;
        bVar.getClass();
        boolean zB = false;
        try {
            E1.h.d(bVar.f654a.loadClass("androidx.window.extensions.WindowExtensionsProvider"), "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
            if (p000a.a.X("WindowExtensionsProvider#getWindowExtensions is not valid", new G0.a(bVar, 0)) && p000a.a.X("WindowExtensions#getWindowLayoutComponent is not valid", new d(this, 3)) && p000a.a.X("FoldingFeature class is not valid", new d(this, 0))) {
                int iA = H0.e.a();
                if (iA == 1) {
                    zB = b();
                } else if (2 <= iA && iA <= Integer.MAX_VALUE && b()) {
                    if (p000a.a.X("WindowLayoutComponent#addWindowLayoutInfoListener(" + Context.class.getName() + ", androidx.window.extensions.core.util.function.Consumer) is not valid", new d(this, 2))) {
                        zB = true;
                    }
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        if (!zB) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused2) {
            return null;
        }
    }

    public final boolean b() {
        return p000a.a.X("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new d(this, 1));
    }
}
