package H0;

import E1.l;
import E1.n;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E1.e f874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final M0.b f875b;

    public c(E1.e eVar, M0.b bVar) {
        this.f874a = eVar;
        this.f875b = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        boolean zIsInstance;
        String strB;
        E1.h.e(obj, "obj");
        E1.h.e(method, "method");
        boolean zA = E1.h.a(method.getName(), "accept");
        M0.b bVar = this.f875b;
        strB = null;
        strB = null;
        strB = null;
        String strB2 = null;
        boolean z2 = false;
        if (!zA || objArr == null || objArr.length != 1) {
            if ((E1.h.a(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) == true) {
                return Boolean.valueOf(obj == (objArr != null ? objArr[0] : null));
            }
            if ((E1.h.a(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) == true) {
                return Integer.valueOf(bVar.hashCode());
            }
            if (E1.h.a(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
                z2 = true;
            }
            if (z2) {
                return bVar.toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
        Object obj2 = objArr[0];
        Class cls = this.f874a.f620a;
        E1.h.e(cls, "jClass");
        Map map = E1.e.f619b;
        E1.h.c(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            zIsInstance = n.c(num.intValue(), obj2);
        } else {
            zIsInstance = (cls.isPrimitive() ? p000a.a.D(l.a(cls)) : cls).isInstance(obj2);
        }
        if (zIsInstance) {
            E1.h.c(obj2, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
            bVar.b(obj2);
            return u1.g.f4924a;
        }
        StringBuilder sb = new StringBuilder("Value cannot be cast to ");
        if (!cls.isAnonymousClass() && !cls.isLocalClass()) {
            if (cls.isArray()) {
                Class<?> componentType = cls.getComponentType();
                if (componentType.isPrimitive() && (strB = n.b(componentType.getName())) != null) {
                    strB2 = strB.concat("Array");
                }
                if (strB2 == null) {
                    strB2 = "kotlin.Array";
                }
            } else {
                strB2 = n.b(cls.getName());
                if (strB2 == null) {
                    strB2 = cls.getCanonicalName();
                }
            }
        }
        sb.append(strB2);
        throw new ClassCastException(sb.toString());
    }
}
