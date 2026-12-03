package S0;

import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class T extends AbstractSequentialList implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f2170j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final R0.d f2171k;

    public T(List list, R0.d dVar) {
        list.getClass();
        this.f2170j = list;
        this.f2171k = dVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f2170j.isEmpty();
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i2) {
        return new Q(this, this.f2170j.listIterator(i2), 1);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        this.f2170j.subList(i2, i3).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2170j.size();
    }
}
