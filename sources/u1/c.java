package u1;

import E1.h;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Throwable f4919j;

    public c(Throwable th) {
        h.e(th, "exception");
        this.f4919j = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return h.a(this.f4919j, ((c) obj).f4919j);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4919j.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f4919j + ')';
    }
}
