package p055x;

import S0.L;
import S0.M;
import S0.n0;
import java.util.Objects;
import java.util.Set;
import p044r.w;

/* JADX INFO: renamed from: x.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0174a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0174a f5460d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final M f5463c;

    static {
        C0174a c0174a;
        if (w.f4543a >= 33) {
            L l2 = new L(4);
            for (int i2 = 1; i2 <= 10; i2++) {
                l2.a(Integer.valueOf(w.q(i2)));
            }
            c0174a = new C0174a(2, l2.f());
        } else {
            c0174a = new C0174a(2, 10);
        }
        f5460d = c0174a;
    }

    public C0174a(int i2, Set set) {
        this.f5461a = i2;
        M mJ = M.j(set);
        this.f5463c = mJ;
        n0 it = mJ.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.f5462b = iMax;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0174a)) {
            return false;
        }
        C0174a c0174a = (C0174a) obj;
        if (this.f5461a == c0174a.f5461a && this.f5462b == c0174a.f5462b) {
            M m = c0174a.f5463c;
            int i2 = w.f4543a;
            if (Objects.equals(this.f5463c, m)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = ((this.f5461a * 31) + this.f5462b) * 31;
        M m = this.f5463c;
        return i2 + (m == null ? 0 : m.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.f5461a + ", maxChannelCount=" + this.f5462b + ", channelMasks=" + this.f5463c + "]";
    }

    public C0174a(int i2, int i3) {
        this.f5461a = i2;
        this.f5462b = i3;
        this.f5463c = null;
    }
}
