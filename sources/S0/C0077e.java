package S0;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: S0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0077e extends k0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map f2197j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ W f2198k;

    public C0077e(W w2, Map map) {
        this.f2198k = w2;
        map.getClass();
        this.f2197j = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        Iterator it = iterator();
        while (true) {
            C0075c c0075c = (C0075c) it;
            if (!c0075c.hasNext()) {
                return;
            }
            c0075c.next();
            c0075c.remove();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f2197j.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        return this.f2197j.keySet().containsAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return this == obj || this.f2197j.keySet().equals(obj);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f2197j.keySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f2197j.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C0075c(this, this.f2197j.entrySet().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int size;
        Collection collection = (Collection) this.f2197j.remove(obj);
        if (collection != null) {
            size = collection.size();
            collection.clear();
            this.f2198k.f2173n -= size;
        } else {
            size = 0;
        }
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f2197j.size();
    }
}
