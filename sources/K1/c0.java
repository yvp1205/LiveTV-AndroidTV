package K1;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements w1.g, w1.h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c0 f1143j = new c0();

    @Override // w1.i
    public final Object c(Object obj, D1.p pVar) {
        return pVar.g(obj, this);
    }

    @Override // w1.i
    public final w1.g d(w1.h hVar) {
        E1.h.e(hVar, "key");
        if (E1.h.a(this, hVar)) {
            return this;
        }
        return null;
    }

    @Override // w1.i
    public final w1.i e(w1.h hVar) {
        return p012e1.d.s(this, hVar);
    }

    @Override // w1.i
    public final w1.i i(w1.i iVar) {
        return p012e1.d.u(this, iVar);
    }

    @Override // w1.g
    public final w1.h getKey() {
        return this;
    }
}
