package p044r;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f4531c = new p(-1, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4533b;

    static {
        new p(0, 0);
    }

    public p(int i2, int i3) {
        k.c((i2 == -1 || i2 >= 0) && (i3 == -1 || i3 >= 0));
        this.f4532a = i2;
        this.f4533b = i3;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f4532a == pVar.f4532a && this.f4533b == pVar.f4533b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.f4532a;
        return ((i2 >>> 16) | (i2 << 16)) ^ this.f4533b;
    }

    public final String toString() {
        return this.f4532a + "x" + this.f4533b;
    }
}
