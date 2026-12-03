package w;

import L.C;
import java.util.Arrays;
import p037o.O;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O f5309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C f5311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O f5313f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5314g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C f5315h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f5316i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f5317j;

    public a(long j2, O o2, int i2, C c2, long j3, O o3, int i3, C c3, long j4, long j5) {
        this.f5308a = j2;
        this.f5309b = o2;
        this.f5310c = i2;
        this.f5311d = c2;
        this.f5312e = j3;
        this.f5313f = o3;
        this.f5314g = i3;
        this.f5315h = c3;
        this.f5316i = j4;
        this.f5317j = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f5308a == aVar.f5308a && this.f5310c == aVar.f5310c && this.f5312e == aVar.f5312e && this.f5314g == aVar.f5314g && this.f5316i == aVar.f5316i && this.f5317j == aVar.f5317j && p000a.a.w(this.f5309b, aVar.f5309b) && p000a.a.w(this.f5311d, aVar.f5311d) && p000a.a.w(this.f5313f, aVar.f5313f) && p000a.a.w(this.f5315h, aVar.f5315h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f5308a), this.f5309b, Integer.valueOf(this.f5310c), this.f5311d, Long.valueOf(this.f5312e), this.f5313f, Integer.valueOf(this.f5314g), this.f5315h, Long.valueOf(this.f5316i), Long.valueOf(this.f5317j)});
    }
}
