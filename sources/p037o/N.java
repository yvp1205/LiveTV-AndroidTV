package p037o;

import B.z;
import S0.G;
import S0.I;
import S0.Z;
import T.s;
import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Object f3975q = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C0144w f3976r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3978b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f3981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f3982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f3983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3984h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3985i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C0140s f3986j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3987k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f3988l;
    public long m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3989n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3990o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f3991p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f3977a = f3975q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0144w f3979c = f3976r;

    static {
        s sVar = new s();
        G g2 = I.f2152k;
        Z z2 = Z.f2178n;
        List list = Collections.EMPTY_LIST;
        Z z3 = Z.f2178n;
        r rVar = new r();
        C0142u c0142u = C0142u.f4170a;
        Uri uri = Uri.EMPTY;
        f3976r = new C0144w("androidx.media3.common.Timeline", new C0139q(sVar), uri != null ? new C0141t(uri, null, null, list, z3, -9223372036854775807L) : null, new C0140s(rVar), z.f4204B, c0142u);
        z.j(1, 2, 3, 4, 5);
        z.j(6, 7, 8, 9, 10);
        w.E(11);
        w.E(12);
        w.E(13);
    }

    public final boolean a() {
        return this.f3986j != null;
    }

    public final void b(C0144w c0144w, Object obj, long j2, long j3, long j4, boolean z2, boolean z3, C0140s c0140s, long j5, long j6, int i2, long j7) {
        this.f3977a = f3975q;
        this.f3979c = c0144w != null ? c0144w : f3976r;
        if (c0144w != null) {
            C0141t c0141t = c0144w.f4172b;
        }
        this.f3978b = null;
        this.f3980d = obj;
        this.f3981e = j2;
        this.f3982f = j3;
        this.f3983g = j4;
        this.f3984h = z2;
        this.f3985i = z3;
        this.f3986j = c0140s;
        this.f3988l = j5;
        this.m = j6;
        this.f3989n = 0;
        this.f3990o = i2;
        this.f3991p = j7;
        this.f3987k = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !N.class.equals(obj.getClass())) {
            return false;
        }
        N n2 = (N) obj;
        return Objects.equals(this.f3977a, n2.f3977a) && Objects.equals(this.f3979c, n2.f3979c) && Objects.equals(this.f3980d, n2.f3980d) && Objects.equals(this.f3986j, n2.f3986j) && this.f3981e == n2.f3981e && this.f3982f == n2.f3982f && this.f3983g == n2.f3983g && this.f3984h == n2.f3984h && this.f3985i == n2.f3985i && this.f3987k == n2.f3987k && this.f3988l == n2.f3988l && this.m == n2.m && this.f3989n == n2.f3989n && this.f3990o == n2.f3990o && this.f3991p == n2.f3991p;
    }

    public final int hashCode() {
        int iHashCode = (this.f3979c.hashCode() + ((this.f3977a.hashCode() + 217) * 31)) * 31;
        Object obj = this.f3980d;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        C0140s c0140s = this.f3986j;
        int iHashCode3 = (iHashCode2 + (c0140s != null ? c0140s.hashCode() : 0)) * 31;
        long j2 = this.f3981e;
        int i2 = (iHashCode3 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f3982f;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.f3983g;
        int i4 = (((((((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.f3984h ? 1 : 0)) * 31) + (this.f3985i ? 1 : 0)) * 31) + (this.f3987k ? 1 : 0)) * 31;
        long j5 = this.f3988l;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.m;
        int i6 = (((((i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31) + this.f3989n) * 31) + this.f3990o) * 31;
        long j7 = this.f3991p;
        return i6 + ((int) (j7 ^ (j7 >>> 32)));
    }
}
