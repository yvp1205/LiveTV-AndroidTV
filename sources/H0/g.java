package H0;

import B.z;
import D1.l;

/* JADX INFO: loaded from: classes.dex */
public final class g extends p000a.a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f883o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f884p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final a f885q;

    public g(Object obj, int i2, a aVar) {
        E1.h.e(obj, "value");
        z.n("verificationMode", i2);
        this.f883o = obj;
        this.f884p = i2;
        this.f885q = aVar;
    }

    @Override // p000a.a
    public final p000a.a N(String str, l lVar) {
        Object obj = this.f883o;
        return ((Boolean) lVar.b(obj)).booleanValue() ? this : new f(obj, str, this.f885q, this.f884p);
    }

    @Override // p000a.a
    public final Object l() {
        return this.f883o;
    }
}
