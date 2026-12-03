package p052v;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5055c;

    public M(L l2) {
        this.f5053a = l2.f5050a;
        this.f5054b = l2.f5051b;
        this.f5055c = l2.f5052c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M)) {
            return false;
        }
        M m = (M) obj;
        return this.f5053a == m.f5053a && this.f5054b == m.f5054b && this.f5055c == m.f5055c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f5053a), Float.valueOf(this.f5054b), Long.valueOf(this.f5055c)});
    }
}
