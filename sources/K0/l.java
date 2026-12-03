package K0;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1106a;

    public l(List list) {
        this.f1106a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !l.class.equals(obj.getClass())) {
            return false;
        }
        return this.f1106a.equals(((l) obj).f1106a);
    }

    public final int hashCode() {
        return this.f1106a.hashCode();
    }

    public final String toString() {
        return v1.e.Q((Collection) this.f1106a, "WindowLayoutInfo{ DisplayFeatures[", "] }", null, 56);
    }
}
