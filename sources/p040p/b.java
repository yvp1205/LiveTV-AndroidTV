package p040p;

import java.util.Arrays;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f4290e = new b(-1, -1, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4294d;

    public b(int i2, int i3, int i4) {
        this.f4291a = i2;
        this.f4292b = i3;
        this.f4293c = i4;
        this.f4294d = w.F(i4) ? w.z(i4, i3) : -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f4291a == bVar.f4291a && this.f4292b == bVar.f4292b && this.f4293c == bVar.f4293c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4291a), Integer.valueOf(this.f4292b), Integer.valueOf(this.f4293c)});
    }

    public final String toString() {
        return "AudioFormat[sampleRate=" + this.f4291a + ", channelCount=" + this.f4292b + ", encoding=" + this.f4293c + ']';
    }
}
