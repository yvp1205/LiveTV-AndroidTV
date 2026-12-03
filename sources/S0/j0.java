package S0;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends i0 implements SortedSet {
    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.f2217j).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.f2217j.iterator();
        it.getClass();
        R0.e eVar = this.f2218k;
        eVar.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (eVar.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new j0(((SortedSet) this.f2217j).headSet(obj), this.f2218k);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSetHeadSet = (SortedSet) this.f2217j;
        while (true) {
            Object objLast = sortedSetHeadSet.last();
            if (this.f2218k.apply(objLast)) {
                return objLast;
            }
            sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new j0(((SortedSet) this.f2217j).subSet(obj, obj2), this.f2218k);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new j0(((SortedSet) this.f2217j).tailSet(obj), this.f2218k);
    }
}
