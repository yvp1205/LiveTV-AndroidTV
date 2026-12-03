package p010e;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Iterator, Map.Entry {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2860j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2861k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2862l;
    public final /* synthetic */ e m;

    public c(e eVar) {
        this.m = eVar;
        this.f2860j = eVar.f2870l - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f2862l) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i2 = this.f2861k;
        e eVar = this.m;
        Object objH = eVar.h(i2);
        if (key != objH && (key == null || !key.equals(objH))) {
            return false;
        }
        Object value = entry.getValue();
        Object objK = eVar.k(this.f2861k);
        if (value != objK) {
            return value != null && value.equals(objK);
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f2862l) {
            return this.m.h(this.f2861k);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f2862l) {
            return this.m.k(this.f2861k);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2861k < this.f2860j;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f2862l) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i2 = this.f2861k;
        e eVar = this.m;
        Object objH = eVar.h(i2);
        Object objK = eVar.k(this.f2861k);
        return (objH == null ? 0 : objH.hashCode()) ^ (objK != null ? objK.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f2861k++;
        this.f2862l = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f2862l) {
            throw new IllegalStateException();
        }
        this.m.i(this.f2861k);
        this.f2861k--;
        this.f2860j--;
        this.f2862l = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!this.f2862l) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i2 = (this.f2861k << 1) + 1;
        Object[] objArr = this.m.f2869k;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
