package p019h;

import android.graphics.Insets;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f2953e = new a(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2957d;

    public a(int i2, int i3, int i4, int i5) {
        this.f2954a = i2;
        this.f2955b = i3;
        this.f2956c = i4;
        this.f2957d = i5;
    }

    public static a a(int i2, int i3, int i4, int i5) {
        return (i2 == 0 && i3 == 0 && i4 == 0 && i5 == 0) ? f2953e : new a(i2, i3, i4, i5);
    }

    public static a b(Insets insets) {
        return a(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f2957d == aVar.f2957d && this.f2954a == aVar.f2954a && this.f2956c == aVar.f2956c && this.f2955b == aVar.f2955b;
    }

    public final int hashCode() {
        return (((((this.f2954a * 31) + this.f2955b) * 31) + this.f2956c) * 31) + this.f2957d;
    }

    public final String toString() {
        return "Insets{left=" + this.f2954a + ", top=" + this.f2955b + ", right=" + this.f2956c + ", bottom=" + this.f2957d + '}';
    }
}
