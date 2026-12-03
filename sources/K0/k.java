package K0;

import M1.r;
import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public final class k extends y1.f implements D1.p {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1102n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f1103o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ b f1104p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Activity f1105q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(b bVar, Activity activity, w1.d dVar) {
        super(dVar);
        this.f1104p = bVar;
        this.f1105q = activity;
    }

    @Override // y1.b
    public final w1.d a(Object obj, w1.d dVar) {
        k kVar = new k(this.f1104p, this.f1105q, dVar);
        kVar.f1103o = obj;
        return kVar;
    }

    @Override // y1.b
    public final Object d(Object obj) throws Throwable {
        int i2 = this.f1102n;
        if (i2 == 0) {
            p012e1.d.K(obj);
            r rVar = (r) this.f1103o;
            i iVar = new i(rVar, 0);
            b bVar = this.f1104p;
            ((L0.a) bVar.f1084k).a(this.f1105q, new C0.d(0), iVar);
            j jVar = new j(bVar, iVar);
            this.f1102n = 1;
            Object objA = M1.j.a(rVar, jVar, this);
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
        return u1.g.f4924a;
    }

    @Override // D1.p
    public final Object g(Object obj, Object obj2) {
        return ((k) a((r) obj, (w1.d) obj2)).d(u1.g.f4924a);
    }
}
