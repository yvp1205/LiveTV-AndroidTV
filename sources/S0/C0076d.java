package S0;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: renamed from: S0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0076d extends AbstractMap {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient C0074b f2192j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient C0086n f2193k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final transient Map f2194l;
    public final /* synthetic */ W m;

    public C0076d(W w2, Map map) {
        this.m = w2;
        this.f2194l = map;
    }

    public final E a(Map.Entry entry) {
        Object key = entry.getKey();
        List list = (List) ((Collection) entry.getValue());
        boolean z2 = list instanceof RandomAccess;
        W w2 = this.m;
        return new E(key, z2 ? new C0080h(w2, key, list, null) : new C0084l(w2, key, list, null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        W w2 = this.m;
        if (this.f2194l == w2.m) {
            w2.c();
            return;
        }
        C0075c c0075c = new C0075c(this);
        while (c0075c.hasNext()) {
            c0075c.next();
            c0075c.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.f2194l;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C0074b c0074b = this.f2192j;
        if (c0074b != null) {
            return c0074b;
        }
        C0074b c0074b2 = new C0074b(this);
        this.f2192j = c0074b2;
        return c0074b2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f2194l.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.f2194l;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        List list = (List) collection;
        boolean z2 = list instanceof RandomAccess;
        W w2 = this.m;
        return z2 ? new C0080h(w2, obj, list, null) : new C0084l(w2, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f2194l.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set c0082j;
        W w2 = this.m;
        Set set = w2.f2229j;
        if (set != null) {
            return set;
        }
        Map map = w2.m;
        if (map instanceof NavigableMap) {
            c0082j = new C0079g(w2, (NavigableMap) map);
        } else {
            c0082j = map instanceof SortedMap ? new C0082j(w2, (SortedMap) map) : new C0077e(w2, map);
        }
        w2.f2229j = c0082j;
        return c0082j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Collection collection = (Collection) this.f2194l.remove(obj);
        if (collection == null) {
            return null;
        }
        W w2 = this.m;
        Collection collectionD = w2.d();
        collectionD.addAll(collection);
        w2.f2173n -= collection.size();
        collection.clear();
        return collectionD;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f2194l.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f2194l.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C0086n c0086n = this.f2193k;
        if (c0086n != null) {
            return c0086n;
        }
        C0086n c0086n2 = new C0086n(this);
        this.f2193k = c0086n2;
        return c0086n2;
    }
}
