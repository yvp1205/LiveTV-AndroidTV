package S0;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: renamed from: S0.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0089q extends Y implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final R0.d f2232j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Y f2233k;

    public C0089q(R0.d dVar, Y y2) {
        this.f2232j = dVar;
        this.f2233k = y2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        R0.d dVar = this.f2232j;
        return this.f2233k.compare(dVar.apply(obj), dVar.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0089q) {
            C0089q c0089q = (C0089q) obj;
            if (this.f2232j.equals(c0089q.f2232j) && this.f2233k.equals(c0089q.f2233k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2232j, this.f2233k});
    }

    public final String toString() {
        return this.f2233k + ".onResultOf(" + this.f2232j + ")";
    }
}
