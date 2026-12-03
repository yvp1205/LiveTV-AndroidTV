package p010e;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Iterator {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2855j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2856k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2857l;
    public final /* synthetic */ int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ e f2858n;

    public a(int i2) {
        this.f2855j = i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2856k < this.f2855j;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objH;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i2 = this.f2856k;
        switch (this.m) {
            case 0:
                objH = this.f2858n.h(i2);
                break;
            default:
                objH = this.f2858n.k(i2);
                break;
        }
        this.f2856k++;
        this.f2857l = true;
        return objH;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f2857l) {
            throw new IllegalStateException();
        }
        int i2 = this.f2856k - 1;
        this.f2856k = i2;
        switch (this.m) {
            case 0:
                this.f2858n.i(i2);
                break;
            default:
                this.f2858n.i(i2);
                break;
        }
        this.f2855j--;
        this.f2857l = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(e eVar, int i2) {
        this(eVar.f2870l);
        this.m = i2;
        switch (i2) {
            case 1:
                this.f2858n = eVar;
                this(eVar.f2870l);
                break;
            default:
                this.f2858n = eVar;
                break;
        }
    }
}
