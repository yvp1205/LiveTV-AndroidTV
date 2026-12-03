package O1;

import D1.p;
import K1.AbstractC0038t;
import K1.r;
import M1.n;
import M1.q;
import N1.h;
import u1.g;
import w1.i;
import y1.f;

/* JADX INFO: loaded from: classes.dex */
public final class c extends f implements p {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1786n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f1787o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ N1.d f1788p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ N1.b f1789q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(N1.d dVar, N1.b bVar, w1.d dVar2) {
        super(dVar2);
        this.f1788p = dVar;
        this.f1789q = bVar;
    }

    @Override // y1.b
    public final w1.d a(Object obj, w1.d dVar) {
        c cVar = new c(this.f1788p, this.f1789q, dVar);
        cVar.f1787o = obj;
        return cVar;
    }

    @Override // y1.b
    public final Object d(Object obj) throws Throwable {
        M1.c nVar;
        int i2 = this.f1786n;
        g gVar = g.f4924a;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p012e1.d.K(obj);
            return gVar;
        }
        p012e1.d.K(obj);
        r rVar = (r) this.f1787o;
        N1.b bVar = this.f1789q;
        i iVar = bVar.f1639j;
        int i3 = bVar.f1640k;
        if (i3 == -3) {
            i3 = -2;
        }
        int i4 = bVar.f1641l;
        p dVar = new d(bVar, null);
        if (i3 != -2) {
            if (i3 != -1) {
                if (i3 == 0) {
                    nVar = i4 == 1 ? new M1.c(0) : new n(1, i4);
                } else if (i3 != Integer.MAX_VALUE) {
                    nVar = i4 == 1 ? new M1.c(i3) : new n(i3, i4);
                } else {
                    nVar = new M1.c(Integer.MAX_VALUE);
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
                }
                nVar = new n(1, 2);
            }
        } else if (i4 == 1) {
            M1.g.f1582d.getClass();
            nVar = new M1.c(M1.f.f1581b);
        } else {
            nVar = new n(1, i4);
        }
        q qVar = new q(AbstractC0038t.e(rVar, iVar), nVar);
        qVar.K(3, qVar, dVar);
        this.f1786n = 1;
        Object objA = h.a(this.f1788p, qVar, true, this);
        x1.a aVar = x1.a.f5656j;
        if (objA != aVar) {
            objA = gVar;
        }
        return objA == aVar ? aVar : gVar;
    }

    @Override // D1.p
    public final Object g(Object obj, Object obj2) {
        return ((c) a((r) obj, (w1.d) obj2)).d(g.f4924a);
    }
}
