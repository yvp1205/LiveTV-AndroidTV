package L;

/* JADX INFO: loaded from: classes.dex */
public final class k0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k0 f1403d = new k0(new p037o.P[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S0.Z f1405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1406c;

    static {
        p044r.w.E(0);
    }

    public k0(p037o.P... pArr) {
        S0.Z zK = S0.I.k(pArr);
        this.f1405b = zK;
        this.f1404a = pArr.length;
        int i2 = 0;
        while (i2 < zK.m) {
            int i3 = i2 + 1;
            for (int i4 = i3; i4 < zK.m; i4++) {
                if (((p037o.P) zK.get(i2)).equals(zK.get(i4))) {
                    p044r.k.l("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i2 = i3;
        }
    }

    public final p037o.P a(int i2) {
        return (p037o.P) this.f1405b.get(i2);
    }

    public final int b(p037o.P p2) {
        int iIndexOf = this.f1405b.indexOf(p2);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k0.class != obj.getClass()) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.f1404a == k0Var.f1404a && this.f1405b.equals(k0Var.f1405b);
    }

    public final int hashCode() {
        if (this.f1406c == 0) {
            this.f1406c = this.f1405b.hashCode();
        }
        return this.f1406c;
    }
}
