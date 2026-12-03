package O1;

import D1.p;
import M1.r;
import u1.g;
import y1.f;

/* JADX INFO: loaded from: classes.dex */
public final class d extends f implements p {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1790n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f1791o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ N1.b f1792p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(N1.b bVar, w1.d dVar) {
        super(dVar);
        this.f1792p = bVar;
    }

    @Override // y1.b
    public final w1.d a(Object obj, w1.d dVar) {
        d dVar2 = new d(this.f1792p, dVar);
        dVar2.f1791o = obj;
        return dVar2;
    }

    @Override // y1.b
    public final Object d(Object obj) throws Throwable {
        int i2 = this.f1790n;
        if (i2 == 0) {
            p012e1.d.K(obj);
            r rVar = (r) this.f1791o;
            this.f1790n = 1;
            Object objB = this.f1792p.b(rVar, this);
            x1.a aVar = x1.a.f5656j;
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p012e1.d.K(obj);
        }
        return g.f4924a;
    }

    @Override // D1.p
    public final Object g(Object obj, Object obj2) {
        return ((d) a((r) obj, (w1.d) obj2)).d(g.f4924a);
    }
}
