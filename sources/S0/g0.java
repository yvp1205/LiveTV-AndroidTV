package S0;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends Y implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Y f2212j;

    public g0(Y y2) {
        this.f2212j = y2;
    }

    @Override // S0.Y
    public final Y a() {
        return this.f2212j;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f2212j.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g0) {
            return this.f2212j.equals(((g0) obj).f2212j);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f2212j.hashCode();
    }

    public final String toString() {
        return this.f2212j + ".reverse()";
    }
}
