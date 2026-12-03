package H0;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f873d;

    public b(Rect rect) {
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom;
        this.f870a = i2;
        this.f871b = i3;
        this.f872c = i4;
        this.f873d = i5;
        if (i2 > i4) {
            throw new IllegalArgumentException(("Left must be less than or equal to right, left: " + i2 + ", right: " + i4).toString());
        }
        if (i3 <= i5) {
            return;
        }
        throw new IllegalArgumentException(("top must be less than or equal to bottom, top: " + i3 + ", bottom: " + i5).toString());
    }

    public final Rect a() {
        return new Rect(this.f870a, this.f871b, this.f872c, this.f873d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!b.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        E1.h.c(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
        b bVar = (b) obj;
        return this.f870a == bVar.f870a && this.f871b == bVar.f871b && this.f872c == bVar.f872c && this.f873d == bVar.f873d;
    }

    public final int hashCode() {
        return (((((this.f870a * 31) + this.f871b) * 31) + this.f872c) * 31) + this.f873d;
    }

    public final String toString() {
        return b.class.getSimpleName() + " { [" + this.f870a + ',' + this.f871b + ',' + this.f872c + ',' + this.f873d + "] }";
    }
}
