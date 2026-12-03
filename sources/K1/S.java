package K1;

import P1.AbstractC0070a;
import P1.AbstractC0071b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class S extends AbstractC0071b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O f1131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public U f1132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ T f1133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1134e;

    public S(O o2, T t2, Object obj) {
        this.f1133d = t2;
        this.f1134e = obj;
        this.f1131b = o2;
    }

    @Override // P1.AbstractC0071b
    public final void b(Object obj, Object obj2) {
        P1.l lVar = (P1.l) obj;
        boolean z2 = obj2 == null;
        O o2 = this.f1131b;
        H h2 = z2 ? o2 : this.f1132c;
        if (h2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P1.l.f1896j;
            while (!atomicReferenceFieldUpdater.compareAndSet(lVar, this, h2)) {
                if (atomicReferenceFieldUpdater.get(lVar) != this) {
                    return;
                }
            }
            if (z2) {
                U u2 = this.f1132c;
                E1.h.b(u2);
                o2.j(u2);
            }
        }
    }

    @Override // P1.AbstractC0071b
    public final P1.x c(Object obj) {
        if (this.f1133d.w() == this.f1134e) {
            return null;
        }
        return AbstractC0070a.f1876e;
    }
}
