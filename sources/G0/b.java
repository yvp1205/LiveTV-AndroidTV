package G0;

import E1.e;
import E1.h;
import H0.c;
import H0.d;
import android.app.Activity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClassLoader f654a;

    public /* synthetic */ b(ClassLoader classLoader) {
        this.f654a = classLoader;
    }

    public d a(Object obj, e eVar, Activity activity, M0.b bVar) throws IllegalAccessException, InvocationTargetException {
        c cVar = new c(eVar, bVar);
        Object objNewProxyInstance = Proxy.newProxyInstance(this.f654a, new Class[]{b()}, cVar);
        h.d(objNewProxyInstance, "newProxyInstance(loader,…onsumerClass()), handler)");
        obj.getClass().getMethod("addWindowLayoutInfoListener", Activity.class, b()).invoke(obj, activity, objNewProxyInstance);
        return new d(obj.getClass().getMethod("removeWindowLayoutInfoListener", b()), obj, objNewProxyInstance);
    }

    public Class b() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f654a.loadClass("java.util.function.Consumer");
        h.d(clsLoadClass, "loader.loadClass(\"java.util.function.Consumer\")");
        return clsLoadClass;
    }
}
