package S0;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends I {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final transient Object[] f2195l;
    public final transient int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final transient int f2196n;

    public d0(Object[] objArr, int i2, int i3) {
        this.f2195l = objArr;
        this.m = i2;
        this.f2196n = i3;
    }

    @Override // S0.D
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        p000a.a.d(i2, this.f2196n);
        Object obj = this.f2195l[(i2 * 2) + this.m];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2196n;
    }
}
