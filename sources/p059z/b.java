package p059z;

import java.util.Arrays;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5845d;

    public b(int i2, int i3, String str, String str2) {
        this.f5842a = str;
        this.f5843b = str2;
        this.f5844c = i2;
        this.f5845d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f5844c == bVar.f5844c && this.f5845d == bVar.f5845d && a.w(this.f5842a, bVar.f5842a) && a.w(this.f5843b, bVar.f5843b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5842a, this.f5843b, Integer.valueOf(this.f5844c), Integer.valueOf(this.f5845d)});
    }
}
