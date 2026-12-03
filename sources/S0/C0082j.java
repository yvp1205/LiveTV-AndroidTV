package S0;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: S0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0082j extends C0077e implements SortedSet {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ W f2219l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0082j(W w2, SortedMap sortedMap) {
        super(w2, sortedMap);
        this.f2219l = w2;
    }

    public SortedMap a() {
        return (SortedMap) this.f2197j;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return a().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return a().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new C0082j(this.f2219l, a().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return a().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new C0082j(this.f2219l, a().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new C0082j(this.f2219l, a().tailMap(obj));
    }
}
