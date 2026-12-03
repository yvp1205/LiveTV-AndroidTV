package E1;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Iterator {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object[] f611j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f612k;

    public a(Object[] objArr) {
        this.f611j = objArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f612k < this.f611j.length;
    }

    @Override // java.util.Iterator
    public final Object next() {
        try {
            Object[] objArr = this.f611j;
            int i2 = this.f612k;
            this.f612k = i2 + 1;
            return objArr[i2];
        } catch (ArrayIndexOutOfBoundsException e2) {
            this.f612k--;
            throw new NoSuchElementException(e2.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
