package H0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Comparable {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final h f886o;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f887j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f888k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f889l;
    public final String m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final u1.e f890n = new u1.e(new G0.a(this, 1));

    static {
        new h(0, 0, 0, "");
        f886o = new h(0, 1, 0, "");
        new h(1, 0, 0, "");
    }

    public h(int i2, int i3, int i4, String str) {
        this.f887j = i2;
        this.f888k = i3;
        this.f889l = i4;
        this.m = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        h hVar = (h) obj;
        E1.h.e(hVar, "other");
        Object objA = this.f890n.a();
        E1.h.d(objA, "<get-bigInteger>(...)");
        Object objA2 = hVar.f890n.a();
        E1.h.d(objA2, "<get-bigInteger>(...)");
        return ((BigInteger) objA).compareTo((BigInteger) objA2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f887j == hVar.f887j && this.f888k == hVar.f888k && this.f889l == hVar.f889l;
    }

    public final int hashCode() {
        return ((((527 + this.f887j) * 31) + this.f888k) * 31) + this.f889l;
    }

    public final String toString() {
        String strConcat;
        int i2 = 0;
        while (true) {
            String str = this.m;
            if (i2 >= str.length()) {
                strConcat = "";
                break;
            }
            char cCharAt = str.charAt(i2);
            if (!Character.isWhitespace(cCharAt) && !Character.isSpaceChar(cCharAt)) {
                strConcat = "-".concat(str);
                break;
            }
            i2++;
        }
        return this.f887j + '.' + this.f888k + '.' + this.f889l + strConcat;
    }
}
