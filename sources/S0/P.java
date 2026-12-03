package S0;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class P extends n0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f2164j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2165k;

    public P(Object obj) {
        this.f2164j = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f2165k;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f2165k) {
            throw new NoSuchElementException();
        }
        this.f2165k = true;
        return this.f2164j;
    }
}
