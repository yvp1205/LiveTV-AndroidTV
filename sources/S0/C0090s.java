package S0;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: S0.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0090s implements Iterator {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2235k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2236l;
    public final /* synthetic */ C0093v m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2237n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0093v f2238o;

    public C0090s(C0093v c0093v, int i2) {
        this.f2237n = i2;
        this.f2238o = c0093v;
        this.m = c0093v;
        this.f2234j = c0093v.f2248n;
        this.f2235k = c0093v.isEmpty() ? -1 : 0;
        this.f2236l = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2235k >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object c0092u;
        C0093v c0093v = this.m;
        if (c0093v.f2248n != this.f2234j) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i2 = this.f2235k;
        this.f2236l = i2;
        switch (this.f2237n) {
            case 0:
                c0092u = this.f2238o.j()[i2];
                break;
            case 1:
                c0092u = new C0092u(this.f2238o, i2);
                break;
            default:
                c0092u = this.f2238o.k()[i2];
                break;
        }
        int i3 = this.f2235k + 1;
        if (i3 >= c0093v.f2249o) {
            i3 = -1;
        }
        this.f2235k = i3;
        return c0092u;
    }

    @Override // java.util.Iterator
    public final void remove() {
        C0093v c0093v = this.m;
        int i2 = c0093v.f2248n;
        int i3 = this.f2234j;
        if (i2 != i3) {
            throw new ConcurrentModificationException();
        }
        int i4 = this.f2236l;
        if (!(i4 >= 0)) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
        this.f2234j = i3 + 32;
        c0093v.remove(c0093v.j()[i4]);
        this.f2235k--;
        this.f2236l = -1;
    }
}
