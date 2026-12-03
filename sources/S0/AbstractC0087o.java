package S0;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: S0.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0087o {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient Set f2229j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient Collection f2230k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public transient Map f2231l;

    public abstract Map a();

    public boolean b(Object obj) {
        Iterator it = a().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0087o) {
            return a().equals(((AbstractC0087o) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return a().toString();
    }
}
