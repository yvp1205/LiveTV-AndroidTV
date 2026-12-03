package p037o;

import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class Y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Y f4039d = new Y(1.0f, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4042c;

    static {
        w.E(0);
        w.E(1);
        w.E(3);
    }

    public Y(float f2, int i2, int i3) {
        this.f4040a = i2;
        this.f4041b = i3;
        this.f4042c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Y) {
            Y y2 = (Y) obj;
            if (this.f4040a == y2.f4040a && this.f4041b == y2.f4041b && this.f4042c == y2.f4042c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f4042c) + ((((217 + this.f4040a) * 31) + this.f4041b) * 31);
    }
}
