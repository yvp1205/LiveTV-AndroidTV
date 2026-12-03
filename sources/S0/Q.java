package S0;

import java.util.AbstractList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends m0 implements ListIterator {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2166k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ AbstractList f2167l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Q(AbstractList abstractList, ListIterator listIterator, int i2) {
        super(listIterator);
        this.f2166k = i2;
        this.f2167l = abstractList;
    }

    @Override // S0.m0
    public final Object a(Object obj) {
        switch (this.f2166k) {
            case 0:
                return ((S) this.f2167l).f2169k.apply(obj);
            default:
                return ((T) this.f2167l).f2171k.apply(obj);
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.f2226j).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.f2226j).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return a(((ListIterator) this.f2226j).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.f2226j).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
