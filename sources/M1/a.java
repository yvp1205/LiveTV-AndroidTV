package M1;

import K1.AbstractC0038t;
import K1.C0024e;
import K1.d0;
import P1.w;
import P1.x;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class a implements d0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f1549j = e.f1576p;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C0024e f1550k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ c f1551l;

    public a(c cVar) {
        this.f1551l = cVar;
    }

    @Override // K1.d0
    public final void a(k kVar, int i2) {
        C0024e c0024e = this.f1550k;
        if (c0024e != null) {
            c0024e.a(kVar, i2);
        }
    }

    public final Object b(N1.e eVar) throws Throwable {
        k kVarJ;
        Boolean bool;
        int i2;
        k kVarJ2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f1556p;
        c cVar = this.f1551l;
        k kVar = (k) atomicReferenceFieldUpdater.get(cVar);
        while (!cVar.o(c.f1552k.get(cVar), true)) {
            long andIncrement = c.f1553l.getAndIncrement(cVar);
            long j2 = e.f1563b;
            long j3 = andIncrement / j2;
            int i3 = (int) (andIncrement % j2);
            if (kVar.f1911c != j3) {
                kVarJ = cVar.j(j3, kVar);
                if (kVarJ == null) {
                    continue;
                }
            } else {
                kVarJ = kVar;
            }
            Object objW = cVar.w(kVarJ, i3, andIncrement, null);
            x xVar = e.m;
            if (objW == xVar) {
                throw new IllegalStateException("unreachable");
            }
            x xVar2 = e.f1575o;
            if (objW == xVar2) {
                if (andIncrement < cVar.m()) {
                    kVarJ.a();
                }
                kVar = kVarJ;
            } else {
                if (objW != e.f1574n) {
                    kVarJ.a();
                    this.f1549j = objW;
                    return Boolean.TRUE;
                }
                C0024e c0024eB = AbstractC0038t.b(p012e1.d.p(eVar));
                try {
                    this.f1550k = c0024eB;
                    try {
                        Object objW2 = cVar.w(kVarJ, i3, andIncrement, this);
                        if (objW2 != xVar) {
                            if (objW2 == xVar2) {
                                if (andIncrement < cVar.m()) {
                                    kVarJ.a();
                                }
                                k kVar2 = (k) c.f1556p.get(cVar);
                                while (true) {
                                    if (cVar.o(c.f1552k.get(cVar), true)) {
                                        C0024e c0024e = this.f1550k;
                                        E1.h.b(c0024e);
                                        this.f1550k = null;
                                        this.f1549j = e.f1573l;
                                        Throwable thK = cVar.k();
                                        if (thK != null) {
                                            c0024e.resumeWith(p012e1.d.k(thK));
                                            break;
                                        }
                                        c0024e.resumeWith(Boolean.FALSE);
                                        break;
                                    }
                                    long andIncrement2 = c.f1553l.getAndIncrement(cVar);
                                    long j4 = e.f1563b;
                                    long j5 = andIncrement2 / j4;
                                    int i4 = (int) (andIncrement2 % j4);
                                    if (kVar2.f1911c != j5) {
                                        kVarJ2 = cVar.j(j5, kVar2);
                                        if (kVarJ2 == null) {
                                        }
                                    } else {
                                        kVarJ2 = kVar2;
                                    }
                                    Object objW3 = cVar.w(kVarJ2, i4, andIncrement2, this);
                                    if (objW3 == e.m) {
                                        a(kVarJ2, i4);
                                        break;
                                    }
                                    if (objW3 == e.f1575o) {
                                        if (andIncrement2 < cVar.m()) {
                                            kVarJ2.a();
                                        }
                                        kVar2 = kVarJ2;
                                    } else {
                                        if (objW3 == e.f1574n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        kVarJ2.a();
                                        this.f1549j = objW3;
                                        this.f1550k = null;
                                        bool = Boolean.TRUE;
                                        i2 = c0024eB.f1177l;
                                    }
                                }
                            } else {
                                kVarJ.a();
                                this.f1549j = objW2;
                                this.f1550k = null;
                                bool = Boolean.TRUE;
                                i2 = c0024eB.f1177l;
                            }
                            c0024eB.t(bool, i2, null);
                            break;
                        }
                        a(kVarJ, i3);
                        return c0024eB.n();
                    } catch (Throwable th) {
                        th = th;
                        c0024eB.s();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        this.f1549j = e.f1573l;
        Throwable thK2 = cVar.k();
        if (thK2 == null) {
            return Boolean.FALSE;
        }
        int i5 = w.f1912a;
        throw thK2;
    }
}
