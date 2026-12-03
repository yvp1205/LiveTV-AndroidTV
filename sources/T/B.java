package T;

/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D f2265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f2266b;

    public B(D d2, D d3) {
        this.f2265a = d2;
        this.f2266b = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && B.class == obj.getClass()) {
            B b2 = (B) obj;
            if (this.f2265a.equals(b2.f2265a) && this.f2266b.equals(b2.f2266b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f2266b.hashCode() + (this.f2265a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        D d2 = this.f2265a;
        sb.append(d2);
        D d3 = this.f2266b;
        if (d2.equals(d3)) {
            str = "";
        } else {
            str = ", " + d3;
        }
        sb.append(str);
        sb.append("]");
        return sb.toString();
    }
}
