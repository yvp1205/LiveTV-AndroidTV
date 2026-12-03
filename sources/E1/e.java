package E1;

import D1.o;
import D1.p;
import D1.q;
import D1.r;
import D1.s;
import D1.t;
import D1.u;
import D1.v;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e implements H1.b, d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f619b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f620a;

    static {
        Map mapSingletonMap;
        List listP = v1.f.P(D1.a.class, D1.l.class, p.class, M1.b.class, q.class, r.class, s.class, t.class, u.class, v.class, D1.b.class, D1.c.class, D1.d.class, D1.e.class, D1.f.class, D1.g.class, D1.h.class, D1.i.class, D1.j.class, D1.k.class, D1.m.class, D1.n.class, o.class);
        ArrayList arrayList = new ArrayList(listP.size());
        int i2 = 0;
        int i3 = 0;
        for (Object obj : listP) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new u1.b((Class) obj, Integer.valueOf(i3)));
            i3 = i4;
        }
        int size = arrayList.size();
        if (size == 0) {
            mapSingletonMap = v1.n.f5306j;
        } else if (size != 1) {
            int size2 = arrayList.size();
            if (size2 >= 0) {
                size2 = size2 < 3 ? size2 + 1 : size2 < 1073741824 ? (int) ((size2 / 0.75f) + 1.0f) : Integer.MAX_VALUE;
            }
            mapSingletonMap = new LinkedHashMap(size2);
            int size3 = arrayList.size();
            while (i2 < size3) {
                Object obj2 = arrayList.get(i2);
                i2++;
                u1.b bVar = (u1.b) obj2;
                mapSingletonMap.put(bVar.f4917j, bVar.f4918k);
            }
        } else {
            u1.b bVar2 = (u1.b) arrayList.get(0);
            h.e(bVar2, "pair");
            mapSingletonMap = Collections.singletonMap(bVar2.f4917j, bVar2.f4918k);
            h.d(mapSingletonMap, "singletonMap(...)");
        }
        f619b = mapSingletonMap;
    }

    public e(Class cls) {
        h.e(cls, "jClass");
        this.f620a = cls;
    }

    @Override // E1.d
    public final Class a() {
        return this.f620a;
    }

    public final String b() {
        String strD;
        Class cls = this.f620a;
        h.e(cls, "jClass");
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String strD2 = n.d(cls.getName());
                return strD2 == null ? cls.getSimpleName() : strD2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (strD = n.d(componentType.getName())) != null) {
                strConcat = strD.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return J1.g.Y(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor != null) {
            return J1.g.Y(simpleName, enclosingConstructor.getName() + '$');
        }
        int iIndexOf = simpleName.indexOf(36, 0);
        if (iIndexOf == -1) {
            return simpleName;
        }
        String strSubstring = simpleName.substring(iIndexOf + 1, simpleName.length());
        h.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof e) && p000a.a.D(this).equals(p000a.a.D((H1.b) obj));
    }

    public final int hashCode() {
        return p000a.a.D(this).hashCode();
    }

    public final String toString() {
        return this.f620a.toString() + " (Kotlin reflection is not available)";
    }
}
