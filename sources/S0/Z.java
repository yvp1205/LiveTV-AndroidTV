package S0;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends I {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Z f2178n = new Z(0, new Object[0]);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final transient Object[] f2179l;
    public final transient int m;

    public Z(int i2, Object[] objArr) {
        this.f2179l = objArr;
        this.m = i2;
    }

    @Override // S0.I, S0.D
    public final int b(int i2, Object[] objArr) {
        Object[] objArr2 = this.f2179l;
        int i3 = this.m;
        System.arraycopy(objArr2, 0, objArr, i2, i3);
        return i2 + i3;
    }

    @Override // S0.D
    public final Object[] c() {
        return this.f2179l;
    }

    @Override // S0.D
    public final int d() {
        return this.m;
    }

    @Override // S0.D
    public final int e() {
        return 0;
    }

    @Override // S0.D
    public final boolean f() {
        return false;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        p000a.a.d(i2, this.m);
        Object obj = this.f2179l[i2];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.m;
    }
}
