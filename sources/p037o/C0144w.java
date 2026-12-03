package p037o;

import B.z;
import S0.G;
import S0.I;
import S0.Z;
import T.s;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p044r.w;

/* JADX INFO: renamed from: o.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0144w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0141t f4172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0140s f4173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z f4174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0139q f4175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0142u f4176f;

    static {
        s sVar = new s();
        G g2 = I.f2152k;
        Z z2 = Z.f2178n;
        List list = Collections.EMPTY_LIST;
        Z z3 = Z.f2178n;
        r rVar = new r();
        C0142u c0142u = C0142u.f4170a;
        sVar.a();
        rVar.a();
        z zVar = z.f4204B;
        z.j(0, 1, 2, 3, 4);
        w.E(5);
    }

    public C0144w(String str, C0139q c0139q, C0141t c0141t, C0140s c0140s, z zVar, C0142u c0142u) {
        this.f4171a = str;
        this.f4172b = c0141t;
        this.f4173c = c0140s;
        this.f4174d = zVar;
        this.f4175e = c0139q;
        this.f4176f = c0142u;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0144w)) {
            return false;
        }
        C0144w c0144w = (C0144w) obj;
        String str = c0144w.f4171a;
        int i2 = w.f4543a;
        return Objects.equals(this.f4171a, str) && this.f4175e.equals(c0144w.f4175e) && Objects.equals(this.f4172b, c0144w.f4172b) && this.f4173c.equals(c0144w.f4173c) && Objects.equals(this.f4174d, c0144w.f4174d) && Objects.equals(this.f4176f, c0144w.f4176f);
    }

    public final int hashCode() {
        int iHashCode = this.f4171a.hashCode() * 31;
        C0141t c0141t = this.f4172b;
        int iHashCode2 = (this.f4174d.hashCode() + ((this.f4175e.hashCode() + ((this.f4173c.hashCode() + ((iHashCode + (c0141t != null ? c0141t.hashCode() : 0)) * 31)) * 31)) * 31)) * 31;
        this.f4176f.getClass();
        return iHashCode2;
    }
}
