package S0;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends M {
    public final transient Object m;

    public l0(Object obj) {
        obj.getClass();
        this.m = obj;
    }

    @Override // S0.M, S0.D
    public final I a() {
        return I.n(this.m);
    }

    @Override // S0.D
    public final int b(int i2, Object[] objArr) {
        objArr[i2] = this.m;
        return i2 + 1;
    }

    @Override // S0.D, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.m.equals(obj);
    }

    @Override // S0.D
    public final boolean f() {
        return false;
    }

    @Override // S0.D
    /* JADX INFO: renamed from: g */
    public final n0 iterator() {
        return new P(this.m);
    }

    @Override // S0.M, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.m.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.m.toString() + ']';
    }
}
