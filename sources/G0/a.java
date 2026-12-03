package G0;

import E1.h;
import E1.i;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public final class a extends i implements D1.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f652k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f653l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Object obj, int i2) {
        super(0);
        this.f652k = i2;
        this.f653l = obj;
    }

    @Override // D1.a
    public final Object c() throws NoSuchMethodException, ClassNotFoundException {
        switch (this.f652k) {
            case 0:
                b bVar = (b) this.f653l;
                Class<?> clsLoadClass = bVar.f654a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                h.d(clsLoadClass, "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
                Method declaredMethod = clsLoadClass.getDeclaredMethod("getWindowExtensions", null);
                Class<?> clsLoadClass2 = bVar.f654a.loadClass("androidx.window.extensions.WindowExtensions");
                h.d(clsLoadClass2, "loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)");
                h.d(declaredMethod, "getWindowExtensionsMethod");
                return Boolean.valueOf(declaredMethod.getReturnType().equals(clsLoadClass2) && Modifier.isPublic(declaredMethod.getModifiers()));
            default:
                H0.h hVar = (H0.h) this.f653l;
                return BigInteger.valueOf(hVar.f887j).shiftLeft(32).or(BigInteger.valueOf(hVar.f888k)).shiftLeft(32).or(BigInteger.valueOf(hVar.f889l));
        }
    }
}
