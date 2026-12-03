package S0;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: S0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0073a implements Iterator {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Iterator f2180j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f2181k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Collection f2182l = null;
    public Iterator m = O.f2162j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ W f2183n;

    public C0073a(W w2) {
        this.f2183n = w2;
        this.f2180j = w2.m.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2180j.hasNext() || this.m.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.m.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f2180j.next();
            this.f2181k = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.f2182l = collection;
            this.m = collection.iterator();
        }
        return this.m.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.m.remove();
        Collection collection = this.f2182l;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f2180j.remove();
        }
        this.f2183n.f2173n--;
    }
}
