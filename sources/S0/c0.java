package S0;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends M {
    public final transient e0 m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final transient d0 f2191n;

    public c0(e0 e0Var, d0 d0Var) {
        this.m = e0Var;
        this.f2191n = d0Var;
    }

    @Override // S0.M, S0.D
    public final I a() {
        return this.f2191n;
    }

    @Override // S0.D
    public final int b(int i2, Object[] objArr) {
        return this.f2191n.b(i2, objArr);
    }

    @Override // S0.D, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.m.get(obj) != null;
    }

    @Override // S0.D
    public final boolean f() {
        return true;
    }

    @Override // S0.D
    /* JADX INFO: renamed from: g */
    public final n0 iterator() {
        return this.f2191n.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.m.f2204o;
    }
}
