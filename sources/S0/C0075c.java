package S0;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: renamed from: S0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0075c implements Iterator {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2188j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Iterator f2189k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f2190l;
    public final /* synthetic */ Object m;

    public C0075c(C0084l c0084l) {
        this.m = c0084l;
        Collection collection = c0084l.f2222k;
        this.f2190l = collection;
        this.f2189k = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public void a() {
        C0084l c0084l = (C0084l) this.m;
        c0084l.b();
        if (c0084l.f2222k != ((Collection) this.f2190l)) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f2188j) {
            case 0:
                break;
            case 1:
                break;
            default:
                a();
                break;
        }
        return this.f2189k.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f2188j) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f2189k.next();
                this.f2190l = (Collection) entry.getValue();
                return ((C0076d) this.m).a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) this.f2189k.next();
                this.f2190l = entry2;
                return entry2.getKey();
            default:
                a();
                return this.f2189k.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f2188j) {
            case 0:
                if (!(((Collection) this.f2190l) != null)) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                this.f2189k.remove();
                ((C0076d) this.m).m.f2173n -= ((Collection) this.f2190l).size();
                ((Collection) this.f2190l).clear();
                this.f2190l = null;
                return;
            case 1:
                Map.Entry entry = (Map.Entry) this.f2190l;
                if (!(entry != null)) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                Collection collection = (Collection) entry.getValue();
                this.f2189k.remove();
                ((C0077e) this.m).f2198k.f2173n -= collection.size();
                collection.clear();
                this.f2190l = null;
                return;
            default:
                this.f2189k.remove();
                C0084l c0084l = (C0084l) this.m;
                c0084l.f2224n.f2173n--;
                c0084l.c();
                return;
        }
    }

    public C0075c(C0084l c0084l, ListIterator listIterator) {
        this.m = c0084l;
        this.f2190l = c0084l.f2222k;
        this.f2189k = listIterator;
    }

    public C0075c(C0077e c0077e, Iterator it) {
        this.f2189k = it;
        this.m = c0077e;
    }

    public C0075c(C0076d c0076d) {
        this.m = c0076d;
        this.f2189k = c0076d.f2194l.entrySet().iterator();
    }
}
