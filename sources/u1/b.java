package u1;

import E1.h;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f4917j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Serializable f4918k;

    public b(Serializable serializable, Serializable serializable2) {
        this.f4917j = serializable;
        this.f4918k = serializable2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return h.a(this.f4917j, bVar.f4917j) && this.f4918k.equals(bVar.f4918k);
    }

    public final int hashCode() {
        Object obj = this.f4917j;
        return this.f4918k.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "(" + this.f4917j + ", " + this.f4918k + ')';
    }
}
