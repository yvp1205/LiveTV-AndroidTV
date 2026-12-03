package P1;

import K1.AbstractC0031l;
import K1.AbstractC0035p;
import K1.AbstractC0038t;
import K1.AbstractC0042x;
import K1.C0030k;
import K1.D;
import K1.a0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AbstractC0042x implements y1.c, w1.d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1885q = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;
    public final AbstractC0035p m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final y1.b f1886n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Object f1887o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Object f1888p;

    public h(AbstractC0035p abstractC0035p, y1.b bVar) {
        super(-1);
        this.m = abstractC0035p;
        this.f1886n = bVar;
        this.f1887o = AbstractC0070a.f1874c;
        w1.i iVar = bVar.f5832k;
        E1.h.b(iVar);
        this.f1888p = AbstractC0070a.j(iVar);
    }

    @Override // K1.AbstractC0042x
    public final void b(Object obj, CancellationException cancellationException) {
        if (obj instanceof AbstractC0031l) {
            ((AbstractC0031l) obj).getClass();
            throw null;
        }
    }

    @Override // y1.c
    public final y1.c f() {
        y1.b bVar = this.f1886n;
        if (bVar != null) {
            return bVar;
        }
        return null;
    }

    @Override // w1.d
    public final w1.i getContext() {
        w1.i iVar = this.f1886n.f5832k;
        E1.h.b(iVar);
        return iVar;
    }

    @Override // K1.AbstractC0042x
    public final Object h() {
        Object obj = this.f1887o;
        this.f1887o = AbstractC0070a.f1874c;
        return obj;
    }

    @Override // w1.d
    public final void resumeWith(Object obj) {
        y1.b bVar = this.f1886n;
        w1.i iVar = bVar.f5832k;
        E1.h.b(iVar);
        Throwable thA = u1.d.a(obj);
        Object c0030k = thA == null ? obj : new C0030k(thA, false);
        AbstractC0035p abstractC0035p = this.m;
        if (abstractC0035p.g()) {
            this.f1887o = c0030k;
            this.f1177l = 0;
            abstractC0035p.f(iVar, this);
            return;
        }
        D dA = a0.a();
        if (dA.f1115l >= 4294967296L) {
            this.f1887o = c0030k;
            this.f1177l = 0;
            v1.c cVar = dA.f1116n;
            if (cVar == null) {
                cVar = new v1.c();
                dA.f1116n = cVar;
            }
            cVar.addLast(this);
            return;
        }
        dA.k(true);
        try {
            w1.i iVar2 = bVar.f5832k;
            E1.h.b(iVar2);
            Object objK = AbstractC0070a.k(iVar2, this.f1888p);
            try {
                bVar.resumeWith(obj);
                AbstractC0070a.f(iVar2, objK);
                while (dA.l()) {
                }
            } catch (Throwable th) {
                AbstractC0070a.f(iVar2, objK);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                g(th2, null);
            } finally {
                dA.h();
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.m + ", " + AbstractC0038t.g(this.f1886n) + ']';
    }

    @Override // K1.AbstractC0042x
    public final w1.d c() {
        return this;
    }
}
