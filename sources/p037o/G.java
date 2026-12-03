package p037o;

import android.util.SparseBooleanArray;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0134l f3955a;

    static {
        new SparseBooleanArray();
        k.g(!false);
        w.E(0);
    }

    public G(C0134l c0134l) {
        this.f3955a = c0134l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof G) {
            return this.f3955a.equals(((G) obj).f3955a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3955a.hashCode();
    }
}
