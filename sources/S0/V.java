package S0;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class V implements R0.h, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2172j;

    public V() {
        r.d("expectedValuesPerKey", 2);
        this.f2172j = 2;
    }

    @Override // R0.h
    public final Object get() {
        return new ArrayList(this.f2172j);
    }
}
