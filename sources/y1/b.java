package y1;

import C.p;
import E1.h;
import K1.C0024e;
import P1.AbstractC0070a;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import w1.g;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements w1.d, c, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final w1.d f5831j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f5832k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public transient w1.d f5833l;

    public b(w1.d dVar) {
        i context = dVar != null ? dVar.getContext() : null;
        this.f5831j = dVar;
        this.f5832k = context;
    }

    public w1.d a(Object obj, w1.d dVar) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public abstract Object d(Object obj);

    @Override // y1.c
    public final c f() {
        w1.d dVar = this.f5831j;
        if (dVar instanceof c) {
            return (c) dVar;
        }
        return null;
    }

    @Override // w1.d
    public final i getContext() {
        i iVar = this.f5832k;
        h.b(iVar);
        return iVar;
    }

    @Override // w1.d
    public final void resumeWith(Object obj) {
        w1.d dVar = this;
        while (true) {
            b bVar = (b) dVar;
            w1.d dVar2 = bVar.f5831j;
            h.b(dVar2);
            try {
                obj = bVar.d(obj);
                if (obj == x1.a.f5656j) {
                    return;
                }
            } catch (Throwable th) {
                obj = p012e1.d.k(th);
            }
            w1.d dVar3 = bVar.f5833l;
            if (dVar3 != null && dVar3 != bVar) {
                i iVar = bVar.f5832k;
                h.b(iVar);
                g gVarD = iVar.d(w1.e.f5438j);
                h.b(gVarD);
                P1.h hVar = (P1.h) dVar3;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P1.h.f1885q;
                while (atomicReferenceFieldUpdater.get(hVar) == AbstractC0070a.f1875d) {
                }
                Object obj2 = atomicReferenceFieldUpdater.get(hVar);
                C0024e c0024e = obj2 instanceof C0024e ? (C0024e) obj2 : null;
                if (c0024e != null) {
                    c0024e.l();
                }
            }
            bVar.f5833l = a.f5830j;
            if (!(dVar2 instanceof b)) {
                dVar2.resumeWith(obj);
                return;
            }
            dVar = dVar2;
        }
    }

    public String toString() {
        int iIntValue;
        String strC;
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        StringBuilder sb = new StringBuilder("Continuation at ");
        d dVar = (d) getClass().getAnnotation(d.class);
        Object name = null;
        str = null;
        str = null;
        str = null;
        str = null;
        str = null;
        String str = null;
        name = null;
        if (dVar != null && dVar.v() >= 1) {
            try {
                Field declaredField = getClass().getDeclaredField("label");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(this);
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                iIntValue = (num != null ? num.intValue() : 0) - 1;
            } catch (Exception unused) {
                iIntValue = -1;
            }
            int i2 = iIntValue >= 0 ? dVar.l()[iIntValue] : -1;
            p pVar = e.f5835b;
            p pVar2 = e.f5834a;
            if (pVar == null) {
                try {
                    p pVar3 = new p(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                    e.f5835b = pVar3;
                    pVar = pVar3;
                } catch (Exception unused2) {
                    e.f5835b = pVar2;
                    pVar = pVar2;
                }
            }
            if (pVar != pVar2 && (method = (Method) pVar.f338j) != null && (objInvoke = method.invoke(getClass(), null)) != null && (method2 = (Method) pVar.f339k) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
                Method method3 = (Method) pVar.f340l;
                Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
                if (objInvoke3 instanceof String) {
                    str = (String) objInvoke3;
                }
            }
            if (str == null) {
                strC = dVar.c();
            } else {
                strC = str + '/' + dVar.c();
            }
            name = new StackTraceElement(strC, dVar.m(), dVar.f(), i2);
        }
        if (name == null) {
            name = getClass().getName();
        }
        sb.append(name);
        return sb.toString();
    }
}
