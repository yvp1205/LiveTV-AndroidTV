package L;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import p037o.C0124b;
import p037o.C0140s;
import p037o.C0141t;
import p037o.C0142u;
import p037o.C0144w;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends p037o.O {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Object f1372n = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f1373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f1377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f1378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f1380i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f1381j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f1382k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0144w f1383l;
    public final C0140s m;

    static {
        T.s sVar = new T.s();
        S0.G g2 = S0.I.f2152k;
        S0.Z z2 = S0.Z.f2178n;
        List list = Collections.EMPTY_LIST;
        S0.Z z3 = S0.Z.f2178n;
        p037o.r rVar = new p037o.r();
        C0142u c0142u = C0142u.f4170a;
        Uri uri = Uri.EMPTY;
        if (uri != null) {
            new C0141t(uri, null, null, list, z3, -9223372036854775807L);
        }
        sVar.a();
        rVar.a();
        p037o.z zVar = p037o.z.f4204B;
    }

    public g0(long j2, boolean z2, boolean z3, C0144w c0144w) {
        this(j2, j2, 0L, 0L, z2, false, z3, null, c0144w);
    }

    @Override // p037o.O
    public final int b(Object obj) {
        return f1372n.equals(obj) ? 0 : -1;
    }

    @Override // p037o.O
    public final p037o.M f(int i2, p037o.M m, boolean z2) {
        p044r.k.e(i2, 1);
        Object obj = z2 ? f1372n : null;
        long j2 = -this.f1377f;
        m.getClass();
        m.h(null, obj, 0, this.f1375d, j2, C0124b.f4049c, false);
        return m;
    }

    @Override // p037o.O
    public final int h() {
        return 1;
    }

    @Override // p037o.O
    public final Object l(int i2) {
        p044r.k.e(i2, 1);
        return f1372n;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c A[PHI: r1
  0x002c: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v5 long) binds: [B:3:0x000c, B:5:0x0010, B:7:0x0016, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p037o.O
    public final p037o.N m(int i2, p037o.N n2, long j2) {
        long j3;
        p044r.k.e(i2, 1);
        long j4 = this.f1378g;
        boolean z2 = this.f1380i;
        if (!z2 || this.f1381j || j2 == 0) {
            j3 = j4;
        } else {
            long j5 = this.f1376e;
            if (j5 != -9223372036854775807L) {
                j4 += j2;
                if (j4 <= j5) {
                    j3 = j4;
                }
            }
            j3 = -9223372036854775807L;
        }
        Object obj = p037o.N.f3975q;
        n2.b(this.f1383l, this.f1382k, this.f1373b, this.f1374c, -9223372036854775807L, this.f1379h, z2, this.m, j3, this.f1376e, 0, this.f1377f);
        return n2;
    }

    @Override // p037o.O
    public final int o() {
        return 1;
    }

    public g0(long j2, long j3, long j4, long j5, boolean z2, boolean z3, boolean z4, Object obj, C0144w c0144w) {
        this(-9223372036854775807L, -9223372036854775807L, j2, j3, j4, j5, z2, z3, false, obj, c0144w, z4 ? c0144w.f4173c : null);
    }

    public g0(long j2, long j3, long j4, long j5, long j6, long j7, boolean z2, boolean z3, boolean z4, Object obj, C0144w c0144w, C0140s c0140s) {
        this.f1373b = j2;
        this.f1374c = j3;
        this.f1375d = j4;
        this.f1376e = j5;
        this.f1377f = j6;
        this.f1378g = j7;
        this.f1379h = z2;
        this.f1380i = z3;
        this.f1381j = z4;
        this.f1382k = obj;
        c0144w.getClass();
        this.f1383l = c0144w;
        this.m = c0140s;
    }
}
