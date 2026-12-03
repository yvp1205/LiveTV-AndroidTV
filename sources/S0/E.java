package S0;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class E extends AbstractC0085m implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f2145j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f2146k;

    public E(Object obj, Object obj2) {
        this.f2145j = obj;
        this.f2146k = obj2;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f2145j;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f2146k;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
