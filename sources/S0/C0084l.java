package S0;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: S0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0084l extends AbstractCollection implements List {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f2221j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Collection f2222k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0084l f2223l;
    public final Collection m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ W f2224n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ W f2225o;

    public C0084l(W w2, Object obj, List list, C0084l c0084l) {
        this.f2225o = w2;
        this.f2224n = w2;
        this.f2221j = obj;
        this.f2222k = list;
        this.f2223l = c0084l;
        this.m = c0084l == null ? null : c0084l.f2222k;
    }

    public final void a() {
        C0084l c0084l = this.f2223l;
        if (c0084l != null) {
            c0084l.a();
        } else {
            this.f2224n.m.put(this.f2221j, this.f2222k);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b();
        boolean zIsEmpty = this.f2222k.isEmpty();
        boolean zAdd = this.f2222k.add(obj);
        if (zAdd) {
            this.f2224n.f2173n++;
            if (zIsEmpty) {
                a();
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.f2222k.addAll(collection);
        if (zAddAll) {
            this.f2224n.f2173n += this.f2222k.size() - size;
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }

    public final void b() {
        Collection collection;
        C0084l c0084l = this.f2223l;
        if (c0084l != null) {
            c0084l.b();
            if (c0084l.f2222k != this.m) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.f2222k.isEmpty() || (collection = (Collection) this.f2224n.m.get(this.f2221j)) == null) {
                return;
            }
            this.f2222k = collection;
        }
    }

    public final void c() {
        C0084l c0084l = this.f2223l;
        if (c0084l != null) {
            c0084l.c();
        } else if (this.f2222k.isEmpty()) {
            this.f2224n.m.remove(this.f2221j);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f2222k.clear();
        this.f2224n.f2173n -= size;
        c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        b();
        return this.f2222k.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        b();
        return this.f2222k.containsAll(collection);
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        b();
        return this.f2222k.equals(obj);
    }

    @Override // java.util.List
    public final Object get(int i2) {
        b();
        return ((List) this.f2222k).get(i2);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        b();
        return this.f2222k.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        b();
        return ((List) this.f2222k).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        b();
        return new C0075c(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        b();
        return ((List) this.f2222k).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        b();
        return new C0083k(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        b();
        boolean zRemove = this.f2222k.remove(obj);
        if (zRemove) {
            this.f2224n.f2173n--;
            c();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.f2222k.removeAll(collection);
        if (zRemoveAll) {
            this.f2224n.f2173n += this.f2222k.size() - size;
            c();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.f2222k.retainAll(collection);
        if (zRetainAll) {
            this.f2224n.f2173n += this.f2222k.size() - size;
            c();
        }
        return zRetainAll;
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        b();
        return ((List) this.f2222k).set(i2, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        b();
        return this.f2222k.size();
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        b();
        List listSubList = ((List) this.f2222k).subList(i2, i3);
        C0084l c0084l = this.f2223l;
        if (c0084l == null) {
            c0084l = this;
        }
        boolean z2 = listSubList instanceof RandomAccess;
        W w2 = this.f2225o;
        Object obj = this.f2221j;
        return z2 ? new C0080h(w2, obj, listSubList, c0084l) : new C0084l(w2, obj, listSubList, c0084l);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        b();
        return this.f2222k.toString();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        b();
        return new C0083k(this, i2);
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        b();
        Object objRemove = ((List) this.f2222k).remove(i2);
        this.f2225o.f2173n--;
        c();
        return objRemove;
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        b();
        boolean zIsEmpty = this.f2222k.isEmpty();
        ((List) this.f2222k).add(i2, obj);
        this.f2225o.f2173n++;
        if (zIsEmpty) {
            a();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.f2222k).addAll(i2, collection);
        if (zAddAll) {
            this.f2225o.f2173n += this.f2222k.size() - size;
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }
}
