package P1;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: P1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0071b extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1878a = AtomicReferenceFieldUpdater.newUpdater(AbstractC0071b.class, Object.class, "_consensus");
    private volatile Object _consensus = AbstractC0070a.f1872a;

    @Override // P1.r
    public final Object a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1878a;
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        x xVar = AbstractC0070a.f1872a;
        if (obj2 == xVar) {
            x xVarC = c(obj);
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 == xVar) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, xVar, xVarC)) {
                    if (atomicReferenceFieldUpdater.get(this) != xVar) {
                        obj2 = atomicReferenceFieldUpdater.get(this);
                    }
                }
                obj2 = xVarC;
            }
        }
        b(obj, obj2);
        return obj2;
    }

    public abstract void b(Object obj, Object obj2);

    public abstract x c(Object obj);
}
