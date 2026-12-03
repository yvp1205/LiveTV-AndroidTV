package S0;

import H.C0015k;
import java.io.Serializable;

/* JADX INFO: renamed from: S0.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0094w extends Y implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0015k f2253j;

    public C0094w(C0015k c0015k) {
        this.f2253j = c0015k;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f2253j.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0094w) {
            return this.f2253j.equals(((C0094w) obj).f2253j);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2253j.hashCode();
    }

    public final String toString() {
        return this.f2253j.toString();
    }
}
