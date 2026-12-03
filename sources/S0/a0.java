package S0;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends I {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ b0 f2184l;

    public a0(b0 b0Var) {
        this.f2184l = b0Var;
    }

    @Override // S0.D
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        b0 b0Var = this.f2184l;
        p000a.a.d(i2, b0Var.f2187o);
        Object[] objArr = b0Var.f2186n;
        int i3 = i2 * 2;
        Object obj = objArr[i3];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i3 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2184l.f2187o;
    }
}
