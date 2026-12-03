package S0;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: S0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0083k extends C0075c implements ListIterator {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0084l f2220n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0083k(C0084l c0084l) {
        super(c0084l);
        this.f2220n = c0084l;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        C0084l c0084l = this.f2220n;
        boolean zIsEmpty = c0084l.isEmpty();
        b().add(obj);
        c0084l.f2225o.f2173n++;
        if (zIsEmpty) {
            c0084l.a();
        }
    }

    public final ListIterator b() {
        a();
        return (ListIterator) this.f2189k;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return b().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return b().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        b().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0083k(C0084l c0084l, int i2) {
        super(c0084l, ((List) c0084l.f2222k).listIterator(i2));
        this.f2220n = c0084l;
    }
}
