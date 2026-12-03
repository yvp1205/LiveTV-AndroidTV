package S0;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: S0.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0086n extends AbstractCollection {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2227j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f2228k;

    public /* synthetic */ C0086n(int i2, Serializable serializable) {
        this.f2227j = i2;
        this.f2228k = serializable;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f2227j) {
            case 0:
                ((W) this.f2228k).c();
                break;
            case 1:
                ((C0093v) this.f2228k).clear();
                break;
            default:
                ((C0076d) this.f2228k).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.f2227j) {
            case 0:
                return ((W) this.f2228k).b(obj);
            case 1:
            default:
                return super.contains(obj);
            case 2:
                return ((C0076d) this.f2228k).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f2227j) {
            case 2:
                return ((C0076d) this.f2228k).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f2227j) {
            case 0:
                return new C0073a((W) this.f2228k);
            case 1:
                C0093v c0093v = (C0093v) this.f2228k;
                Map mapC = c0093v.c();
                return mapC != null ? mapC.values().iterator() : new C0090s(c0093v, 2);
            default:
                return new U(((C0076d) this.f2228k).entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f2227j) {
            case 2:
                C0076d c0076d = (C0076d) this.f2228k;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    for (Map.Entry entry : c0076d.entrySet()) {
                        if (p000a.a.w(obj, entry.getValue())) {
                            c0076d.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f2227j) {
            case 2:
                C0076d c0076d = (C0076d) this.f2228k;
                try {
                    collection.getClass();
                    return super.removeAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : c0076d.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return c0076d.keySet().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f2227j) {
            case 2:
                C0076d c0076d = (C0076d) this.f2228k;
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : c0076d.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return c0076d.keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f2227j) {
            case 0:
                return ((W) this.f2228k).f2173n;
            case 1:
                return ((C0093v) this.f2228k).size();
            default:
                return ((C0076d) this.f2228k).f2194l.size();
        }
    }

    public C0086n(C0076d c0076d) {
        this.f2227j = 2;
        this.f2228k = c0076d;
    }
}
