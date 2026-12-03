package S0;

import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class H extends I {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final transient int f2150l;
    public final transient int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ I f2151n;

    public H(I i2, int i3, int i4) {
        this.f2151n = i2;
        this.f2150l = i3;
        this.m = i4;
    }

    @Override // S0.D
    public final Object[] c() {
        return this.f2151n.c();
    }

    @Override // S0.D
    public final int d() {
        return this.f2151n.e() + this.f2150l + this.m;
    }

    @Override // S0.D
    public final int e() {
        return this.f2151n.e() + this.f2150l;
    }

    @Override // S0.D
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        p000a.a.d(i2, this.m);
        return this.f2151n.get(i2 + this.f2150l);
    }

    @Override // S0.I, S0.D, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // S0.I, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // S0.I, java.util.List
    /* JADX INFO: renamed from: q */
    public final I subList(int i2, int i3) {
        p000a.a.h(i2, i3, this.m);
        int i4 = this.f2150l;
        return this.f2151n.subList(i2 + i4, i3 + i4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.m;
    }

    @Override // S0.I, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i2) {
        return listIterator(i2);
    }
}
