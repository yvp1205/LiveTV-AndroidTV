package I0;

import D1.p;
import K1.r;
import N1.c;
import u1.g;
import w1.d;
import y1.f;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f implements p {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f975n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ c f976o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ p026k.a f977p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, p026k.a aVar, d dVar) {
        super(dVar);
        this.f976o = cVar;
        this.f977p = aVar;
    }

    @Override // y1.b
    public final d a(Object obj, d dVar) {
        return new a(this.f976o, this.f977p, dVar);
    }

    @Override // y1.b
    public final Object d(Object obj) throws Throwable {
        int i2 = this.f975n;
        if (i2 == 0) {
            p012e1.d.K(obj);
            A.c cVar = new A.c(this.f977p, 13);
            this.f975n = 1;
            Object objA = this.f976o.a(cVar, this);
            x1.a aVar = x1.a.f5656j;
            if (objA == aVar) {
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
        return ((a) a((r) obj, (d) obj2)).d(g.f4924a);
    }
}
