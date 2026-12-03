package R;

import p052v.C0167t;
import p052v.D;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ y f2114j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f2115k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f2116l;

    public /* synthetic */ x(y yVar, Object obj, long j2) {
        this.f2114j = yVar;
        this.f2115k = obj;
        this.f2116l = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p052v.A a2 = this.f2114j.f2118b;
        int i2 = p044r.w.f4543a;
        D d2 = a2.f4925a;
        w.c cVar = d2.f4973r;
        w.a aVarI = cVar.I();
        Object obj = this.f2115k;
        cVar.J(aVarI, 26, new E.w(aVarI, obj, this.f2116l));
        if (d2.f4942M == obj) {
            d2.f4968l.e(26, new C0167t(2));
        }
    }
}
