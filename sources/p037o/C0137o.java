package p037o;

import java.util.Objects;
import p044r.w;

/* JADX INFO: renamed from: o.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0137o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4153b;

    static {
        w.E(0);
        w.E(1);
    }

    public C0137o(String str, String str2) {
        this.f4152a = w.K(str);
        this.f4153b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0137o.class == obj.getClass()) {
            C0137o c0137o = (C0137o) obj;
            if (Objects.equals(this.f4152a, c0137o.f4152a) && Objects.equals(this.f4153b, c0137o.f4153b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f4153b.hashCode() * 31;
        String str = this.f4152a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
