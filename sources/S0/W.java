package S0;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes.dex */
public final class W extends AbstractC0087o implements Serializable {
    public final transient Map m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public transient int f2173n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public transient V f2174o;

    public W(Map map) {
        if (!map.isEmpty()) {
            throw new IllegalArgumentException();
        }
        this.m = map;
    }

    @Override // S0.AbstractC0087o
    public final Map a() {
        Map c0081i;
        Map map = this.f2231l;
        if (map != null) {
            return map;
        }
        Map map2 = this.m;
        if (map2 instanceof NavigableMap) {
            c0081i = new C0078f(this, (NavigableMap) map2);
        } else {
            c0081i = map2 instanceof SortedMap ? new C0081i(this, (SortedMap) map2) : new C0076d(this, map2);
        }
        this.f2231l = c0081i;
        return c0081i;
    }

    public final void c() {
        Map map = this.m;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.f2173n = 0;
    }

    public final Collection d() {
        return (List) this.f2174o.get();
    }
}
