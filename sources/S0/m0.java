package S0;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class m0 implements Iterator {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Iterator f2226j;

    public m0(Iterator it) {
        it.getClass();
        this.f2226j = it;
    }

    public abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2226j.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f2226j.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f2226j.remove();
    }
}
