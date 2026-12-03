package p037o;

import B.z;
import java.util.Arrays;
import p000a.a;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0144w f3958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f3959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f3961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f3962g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3963h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3964i;

    static {
        z.j(0, 1, 2, 3, 4);
        w.E(5);
        w.E(6);
    }

    public I(Object obj, int i2, C0144w c0144w, Object obj2, int i3, long j2, long j3, int i4, int i5) {
        this.f3956a = obj;
        this.f3957b = i2;
        this.f3958c = c0144w;
        this.f3959d = obj2;
        this.f3960e = i3;
        this.f3961f = j2;
        this.f3962g = j3;
        this.f3963h = i4;
        this.f3964i = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && I.class == obj.getClass()) {
            I i2 = (I) obj;
            if (this.f3957b == i2.f3957b && this.f3960e == i2.f3960e && this.f3961f == i2.f3961f && this.f3962g == i2.f3962g && this.f3963h == i2.f3963h && this.f3964i == i2.f3964i && a.w(this.f3958c, i2.f3958c) && a.w(this.f3956a, i2.f3956a) && a.w(this.f3959d, i2.f3959d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3956a, Integer.valueOf(this.f3957b), this.f3958c, this.f3959d, Integer.valueOf(this.f3960e), Long.valueOf(this.f3961f), Long.valueOf(this.f3962g), Integer.valueOf(this.f3963h), Integer.valueOf(this.f3964i)});
    }
}
