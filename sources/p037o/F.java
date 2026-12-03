package p037o;

import java.util.Locale;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F f3951d = new F(1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3954c;

    static {
        w.E(0);
        w.E(1);
    }

    public F(float f2) {
        this(f2, 1.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && F.class == obj.getClass()) {
            F f2 = (F) obj;
            if (this.f3952a == f2.f3952a && this.f3953b == f2.f3953b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f3953b) + ((Float.floatToRawIntBits(this.f3952a) + 527) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f3952a), Float.valueOf(this.f3953b)};
        int i2 = w.f4543a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }

    public F(float f2, float f3) {
        k.c(f2 > 0.0f);
        k.c(f3 > 0.0f);
        this.f3952a = f2;
        this.f3953b = f3;
        this.f3954c = Math.round(f2 * 1000.0f);
    }
}
