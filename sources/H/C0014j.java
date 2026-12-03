package H;

import java.util.Locale;

/* JADX INFO: renamed from: H.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0014j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f780g = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f786f;

    public C0014j(C0013i c0013i) {
        this.f781a = c0013i.f774a;
        this.f782b = c0013i.f775b;
        this.f783c = c0013i.f776c;
        this.f784d = c0013i.f777d;
        this.f785e = c0013i.f778e;
        this.f786f = c0013i.f779f;
    }

    public static int a(int i2) {
        return p000a.a.L(i2 + 1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0014j.class == obj.getClass()) {
            C0014j c0014j = (C0014j) obj;
            if (this.f782b == c0014j.f782b && this.f783c == c0014j.f783c && this.f781a == c0014j.f781a && this.f784d == c0014j.f784d && this.f785e == c0014j.f785e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = (((((527 + this.f782b) * 31) + this.f783c) * 31) + (this.f781a ? 1 : 0)) * 31;
        long j2 = this.f784d;
        return ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.f785e;
    }

    public final String toString() {
        Object[] objArr = {Byte.valueOf(this.f782b), Integer.valueOf(this.f783c), Long.valueOf(this.f784d), Integer.valueOf(this.f785e), Boolean.valueOf(this.f781a)};
        int i2 = p044r.w.f4543a;
        return String.format(Locale.US, "RtpPacket(payloadType=%d, seq=%d, timestamp=%d, ssrc=%x, marker=%b)", objArr);
    }
}
