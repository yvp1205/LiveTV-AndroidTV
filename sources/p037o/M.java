package p037o;

import B.z;
import java.util.Objects;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f3968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f3971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f3972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0124b f3974g = C0124b.f4049c;

    static {
        z.j(0, 1, 2, 3, 4);
    }

    public final long a(int i2, int i3) {
        C0123a c0123aA = this.f3974g.a(i2);
        if (c0123aA.f4043a != -1) {
            return c0123aA.f4048f[i3];
        }
        return -9223372036854775807L;
    }

    public final int b(long j2) {
        C0123a c0123aA;
        int i2;
        C0124b c0124b = this.f3974g;
        long j3 = this.f3971d;
        int i3 = c0124b.f4051a;
        if (j2 != Long.MIN_VALUE && (j3 == -9223372036854775807L || j2 < j3)) {
            int i4 = 0;
            while (i4 < i3) {
                c0124b.a(i4).getClass();
                c0124b.a(i4).getClass();
                if (0 > j2 && ((i2 = (c0123aA = c0124b.a(i4)).f4043a) == -1 || c0123aA.a(-1) < i2)) {
                    break;
                }
                i4++;
            }
            if (i4 < i3) {
                return i4;
            }
        }
        return -1;
    }

    public final int c(long j2) {
        C0124b c0124b = this.f3974g;
        int i2 = c0124b.f4051a - 1;
        c0124b.b(i2);
        while (i2 >= 0 && j2 != Long.MIN_VALUE) {
            c0124b.a(i2).getClass();
            if (j2 >= 0) {
                break;
            }
            i2--;
        }
        if (i2 >= 0) {
            C0123a c0123aA = c0124b.a(i2);
            int i3 = c0123aA.f4043a;
            if (i3 != -1) {
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = c0123aA.f4047e[i4];
                    if (i5 != 0 && i5 != 1) {
                    }
                }
            }
            return i2;
        }
        return -1;
    }

    public final long d(int i2) {
        this.f3974g.a(i2).getClass();
        return 0L;
    }

    public final int e(int i2) {
        return this.f3974g.a(i2).a(-1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !M.class.equals(obj.getClass())) {
            return false;
        }
        M m = (M) obj;
        Object obj2 = this.f3968a;
        Object obj3 = m.f3968a;
        int i2 = w.f4543a;
        return Objects.equals(obj2, obj3) && Objects.equals(this.f3969b, m.f3969b) && this.f3970c == m.f3970c && this.f3971d == m.f3971d && this.f3972e == m.f3972e && this.f3973f == m.f3973f && Objects.equals(this.f3974g, m.f3974g);
    }

    public final boolean f(int i2) {
        C0124b c0124b = this.f3974g;
        if (i2 != c0124b.f4051a - 1) {
            return false;
        }
        c0124b.b(i2);
        return false;
    }

    public final boolean g(int i2) {
        this.f3974g.a(i2).getClass();
        return false;
    }

    public final void h(Object obj, Object obj2, int i2, long j2, long j3, C0124b c0124b, boolean z2) {
        this.f3968a = obj;
        this.f3969b = obj2;
        this.f3970c = i2;
        this.f3971d = j2;
        this.f3972e = j3;
        this.f3974g = c0124b;
        this.f3973f = z2;
    }

    public final int hashCode() {
        Object obj = this.f3968a;
        int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.f3969b;
        int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f3970c) * 31;
        long j2 = this.f3971d;
        int i2 = (iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f3972e;
        return this.f3974g.hashCode() + ((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f3973f ? 1 : 0)) * 31);
    }
}
