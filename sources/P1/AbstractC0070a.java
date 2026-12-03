package P1;

import K1.AbstractC0035p;
import K1.AbstractC0038t;
import K1.C0030k;
import K1.C0036q;
import K1.D;
import K1.K;
import K1.T;
import K1.Z;
import K1.a0;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: P1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0070a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f1872a = new x("NO_DECISION", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x f1873b = new x("CLOSED", 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x f1874c = new x("UNDEFINED", 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x f1875d = new x("REUSABLE_CLAIMED", 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final x f1876e = new x("CONDITION_FALSE", 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final x f1877f = new x("NO_THREAD_ELEMENTS", 0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [M1.d] */
    /* JADX WARN: Type inference failed for: r8v0, types: [M1.k] */
    /* JADX WARN: Type inference failed for: r8v1, types: [P1.d, P1.v, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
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
    public static final Object a(long j2, M1.k kVar) {
        ?? r2 = M1.d.f1561r;
        while (true) {
            long j3 = kVar.f1911c;
            if (j3 >= j2 && !kVar.c()) {
                return kVar;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.f1880a;
            Object obj = atomicReferenceFieldUpdater.get(kVar);
            x xVar = f1873b;
            if (obj == xVar) {
                return xVar;
            }
            v vVar = (v) ((d) obj);
            if (vVar != null) {
                kVar = vVar;
            } else {
                v vVar2 = (v) r2.g(Long.valueOf(j3 + 1), kVar);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(kVar, null, vVar2)) {
                        if (kVar.c()) {
                            kVar.d();
                        }
                        kVar = vVar2;
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(kVar) == null);
            }
        }
    }

    public static final v b(Object obj) {
        if (obj == f1873b) {
            throw new IllegalStateException("Does not contain segment");
        }
        E1.h.c(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (v) obj;
    }

    public static final void c(w1.i iVar, Throwable th) throws IllegalAccessException, InvocationTargetException {
        Throwable runtimeException;
        Iterator it = f.f1883a.iterator();
        while (it.hasNext()) {
            try {
                ((L1.b) it.next()).f(th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    p012e1.d.b(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            p012e1.d.b(th, new g(iVar));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static final boolean d(Object obj) {
        return obj == f1873b;
    }

    public static final Object e(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void f(w1.i iVar, Object obj) {
        if (obj == f1877f) {
            return;
        }
        if (!(obj instanceof B)) {
            E1.h.c(iVar.c(null, z.m), "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            throw new ClassCastException();
        }
        B b2 = (B) obj;
        Z[] zArr = b2.f1871b;
        int length = zArr.length - 1;
        if (length < 0) {
            return;
        }
        Z z2 = zArr[length];
        E1.h.b(null);
        Object obj2 = b2.f1870a[length];
        throw null;
    }

    public static final void g(Object obj, w1.d dVar) {
        if (!(dVar instanceof h)) {
            dVar.resumeWith(obj);
            return;
        }
        h hVar = (h) dVar;
        Throwable thA = u1.d.a(obj);
        Object c0030k = thA == null ? obj : new C0030k(thA, false);
        AbstractC0035p abstractC0035p = hVar.m;
        y1.b bVar = hVar.f1886n;
        bVar.getContext();
        w1.i iVar = bVar.f5832k;
        if (abstractC0035p.g()) {
            hVar.f1887o = c0030k;
            hVar.f1177l = 1;
            AbstractC0035p abstractC0035p2 = hVar.m;
            E1.h.b(iVar);
            abstractC0035p2.f(iVar, hVar);
            return;
        }
        D dA = a0.a();
        if (dA.f1115l >= 4294967296L) {
            hVar.f1887o = c0030k;
            hVar.f1177l = 1;
            v1.c cVar = dA.f1116n;
            if (cVar == null) {
                cVar = new v1.c();
                dA.f1116n = cVar;
            }
            cVar.addLast(hVar);
            return;
        }
        dA.k(true);
        try {
            E1.h.b(iVar);
            K k2 = (K) iVar.d(C0036q.f1164k);
            if (k2 == null || k2.a()) {
                Object obj2 = hVar.f1888p;
                E1.h.b(iVar);
                Object objK = k(iVar, obj2);
                if (objK != f1877f) {
                    AbstractC0038t.h(bVar, iVar);
                }
                try {
                    bVar.resumeWith(obj);
                    f(iVar, objK);
                } catch (Throwable th) {
                    f(iVar, objK);
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionT = ((T) k2).t();
                hVar.b(c0030k, cancellationExceptionT);
                hVar.resumeWith(p012e1.d.k(cancellationExceptionT));
            }
            while (dA.l()) {
            }
        } catch (Throwable th2) {
            try {
                hVar.g(th2, null);
            } finally {
                dA.h();
            }
        }
    }

    public static final long h(String str, long j2, long j3, long j4) {
        String property;
        Long lValueOf;
        boolean z2;
        int i2 = y.f1915a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j2;
        }
        int length = property.length();
        if (length != 0) {
            int i3 = 0;
            char cCharAt = property.charAt(0);
            long j5 = -9223372036854775807L;
            if (cCharAt < '0') {
                z2 = true;
                if (length != 1) {
                    if (cCharAt == '+') {
                        z2 = false;
                        i3 = 1;
                    } else if (cCharAt == '-') {
                        j5 = Long.MIN_VALUE;
                        i3 = 1;
                    }
                }
                lValueOf = null;
                break;
            }
            z2 = false;
            long j6 = 0;
            long j7 = -256204778801521550L;
            while (true) {
                if (i3 >= length) {
                    if (!z2) {
                        lValueOf = Long.valueOf(-j6);
                        break;
                    }
                    lValueOf = Long.valueOf(j6);
                    break;
                }
                int iDigit = Character.digit((int) property.charAt(i3), 10);
                if (iDigit >= 0) {
                    if (j6 < j7) {
                        if (j7 == -256204778801521550L) {
                            j7 = j5 / ((long) 10);
                            if (j6 < j7) {
                            }
                        }
                    }
                    long j8 = j6 * ((long) 10);
                    long j9 = iDigit;
                    if (j8 >= j5 + j9) {
                        j6 = j8 - j9;
                        i3++;
                        length = length;
                    }
                }
                lValueOf = null;
                break;
            }
        }
        lValueOf = null;
        break;
        if (lValueOf == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lValueOf.longValue();
        if (j3 <= jLongValue && jLongValue <= j4) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j3 + ".." + j4 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int i(int i2, int i3, String str) {
        return (int) h(str, i2, 1, (i3 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }

    public static final Object j(w1.i iVar) {
        Object objC = iVar.c(0, z.f1916l);
        E1.h.b(objC);
        return objC;
    }

    public static final Object k(w1.i iVar, Object obj) {
        if (obj == null) {
            obj = j(iVar);
        }
        if (obj == 0) {
            return f1877f;
        }
        if (obj instanceof Integer) {
            return iVar.c(new B(((Number) obj).intValue(), iVar), z.f1917n);
        }
        B.z.m(obj);
        throw null;
    }
}
