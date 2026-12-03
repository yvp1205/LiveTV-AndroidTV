package S0;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: S0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0081i extends C0076d implements SortedMap {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public SortedSet f2215n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ W f2216o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0081i(W w2, SortedMap sortedMap) {
        super(w2, sortedMap);
        this.f2216o = w2;
    }

    public SortedSet b() {
        return new C0082j(this.f2216o, d());
    }

    @Override // S0.C0076d, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.f2215n;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetB = b();
        this.f2215n = sortedSetB;
        return sortedSetB;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return d().comparator();
    }

    public SortedMap d() {
        return (SortedMap) this.f2194l;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return d().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new C0081i(this.f2216o, d().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return d().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new C0081i(this.f2216o, d().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new C0081i(this.f2216o, d().tailMap(obj));
    }
}
