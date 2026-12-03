package S0;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends M {
    public final transient e0 m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final transient Object[] f2186n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final transient int f2187o;

    public b0(e0 e0Var, Object[] objArr, int i2) {
        this.m = e0Var;
        this.f2186n = objArr;
        this.f2187o = i2;
    }

    @Override // S0.D
    public final int b(int i2, Object[] objArr) {
        return a().b(i2, objArr);
    }

    @Override // S0.D, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.m.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // S0.D
    public final boolean f() {
        return true;
    }

    @Override // S0.D
    /* JADX INFO: renamed from: g */
    public final n0 iterator() {
        return a().listIterator(0);
    }

    @Override // S0.M
    public final I k() {
        return new a0(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f2187o;
    }
}
