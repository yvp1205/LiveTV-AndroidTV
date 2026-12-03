package K0;

import androidx.window.extensions.layout.WindowLayoutComponent;

/* JADX INFO: loaded from: classes.dex */
public final class f extends E1.i implements D1.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final f f1093k = new f(0);

    @Override // D1.a
    public final Object c() {
        WindowLayoutComponent windowLayoutComponentA;
        try {
            ClassLoader classLoader = h.class.getClassLoader();
            e eVar = classLoader != null ? new e(classLoader, new G0.b(classLoader)) : null;
            if (eVar == null || (windowLayoutComponentA = eVar.a()) == null) {
                return null;
            }
            E1.h.d(classLoader, "loader");
            G0.b bVar = new G0.b(classLoader);
            int iA = H0.e.a();
            if (iA >= 2) {
                return new M0.d(windowLayoutComponentA);
            }
            return iA == 1 ? new M0.c(windowLayoutComponentA, bVar) : new M0.a();
        } catch (Throwable unused) {
            g gVar = g.f1094a;
            return null;
        }
    }
}
