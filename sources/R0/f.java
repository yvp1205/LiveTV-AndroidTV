package R0;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f implements e, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f2122j;

    public f(List list) {
        this.f2122j = list;
    }

    @Override // R0.e
    public final boolean apply(Object obj) {
        int i2 = 0;
        while (true) {
            List list = this.f2122j;
            if (i2 >= list.size()) {
                return true;
            }
            if (!((e) list.get(i2)).apply(obj)) {
                return false;
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f2122j.equals(((f) obj).f2122j);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2122j.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Predicates.and(");
        boolean z2 = true;
        for (Object obj : this.f2122j) {
            if (!z2) {
                sb.append(',');
            }
            sb.append(obj);
            z2 = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
