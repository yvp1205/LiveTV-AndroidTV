package w1;

import D1.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h f5434j;

    public a(h hVar) {
        this.f5434j = hVar;
    }

    @Override // w1.i
    public final Object c(Object obj, p pVar) {
        return pVar.g(obj, this);
    }

    @Override // w1.i
    public g d(h hVar) {
        E1.h.e(hVar, "key");
        if (E1.h.a(getKey(), hVar)) {
            return this;
        }
        return null;
    }

    @Override // w1.i
    public /* bridge */ i e(h hVar) {
        return p012e1.d.s(this, hVar);
    }

    @Override // w1.g
    public final h getKey() {
        return this.f5434j;
    }

    @Override // w1.i
    public final /* bridge */ i i(i iVar) {
        return p012e1.d.u(this, iVar);
    }
}
