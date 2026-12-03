package S0;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: S0.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0091t extends AbstractSet {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2239j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Map f2240k;

    public /* synthetic */ C0091t(Map map, int i2) {
        this.f2239j = i2;
        this.f2240k = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.f2239j) {
            case 0:
                ((C0093v) this.f2240k).clear();
                break;
            case 1:
                ((C0093v) this.f2240k).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f2239j) {
            case 0:
                C0093v c0093v = (C0093v) this.f2240k;
                Map mapC = c0093v.c();
                if (mapC != null) {
                    return mapC.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iE = c0093v.e(entry.getKey());
                    if (iE != -1 && p000a.a.w(c0093v.k()[iE], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            case 1:
                return ((C0093v) this.f2240k).containsKey(obj);
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f2239j) {
            case 0:
                C0093v c0093v = (C0093v) this.f2240k;
                Map mapC = c0093v.c();
                return mapC != null ? mapC.entrySet().iterator() : new C0090s(c0093v, 1);
            case 1:
                C0093v c0093v2 = (C0093v) this.f2240k;
                Map mapC2 = c0093v2.c();
                return mapC2 != null ? mapC2.keySet().iterator() : new C0090s(c0093v2, 0);
            default:
                return new p010e.c((p010e.e) this.f2240k);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.f2239j) {
            case 0:
                C0093v c0093v = (C0093v) this.f2240k;
                Map mapC = c0093v.c();
                if (mapC != null) {
                    return mapC.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!c0093v.g()) {
                        int iD = c0093v.d();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = c0093v.f2245j;
                        Objects.requireNonNull(obj2);
                        int iO = r.o(key, value, iD, obj2, c0093v.i(), c0093v.j(), c0093v.k());
                        if (iO != -1) {
                            c0093v.f(iO, iD);
                            c0093v.f2249o--;
                            c0093v.f2248n += 32;
                            return true;
                        }
                    }
                }
                return false;
            case 1:
                C0093v c0093v2 = (C0093v) this.f2240k;
                Map mapC2 = c0093v2.c();
                if (mapC2 != null) {
                    return mapC2.keySet().remove(obj);
                }
                return c0093v2.h(obj) != C0093v.f2244s;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f2239j) {
            case 0:
                return ((C0093v) this.f2240k).size();
            case 1:
                return ((C0093v) this.f2240k).size();
            default:
                return ((p010e.e) this.f2240k).f2870l;
        }
    }
}
