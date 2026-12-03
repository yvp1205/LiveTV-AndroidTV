package S0;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class G extends n0 implements ListIterator {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2147j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2148k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final I f2149l;

    public G(I i2, int i3) {
        int size = i2.size();
        p000a.a.g(i3, size);
        this.f2147j = size;
        this.f2148k = i3;
        this.f2149l = i2;
    }

    public final Object a(int i2) {
        return this.f2149l.get(i2);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f2148k < this.f2147j;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f2148k > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i2 = this.f2148k;
        this.f2148k = i2 + 1;
        return a(i2);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f2148k;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i2 = this.f2148k - 1;
        this.f2148k = i2;
        return a(i2);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f2148k - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
