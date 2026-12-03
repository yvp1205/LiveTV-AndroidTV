package H;

import java.util.regex.Pattern;

/* JADX INFO: renamed from: H.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0006b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f737d;

    public C0006b(int i2, int i3, int i4, String str) {
        this.f734a = i2;
        this.f735b = str;
        this.f736c = i3;
        this.f737d = i4;
    }

    public static C0006b a(String str) throws p037o.D {
        int i2 = p044r.w.f4543a;
        String[] strArrSplit = str.split(" ", 2);
        p044r.k.c(strArrSplit.length == 2);
        String str2 = strArrSplit[0];
        Pattern pattern = F.f672a;
        try {
            int i3 = Integer.parseInt(str2);
            int i4 = -1;
            String[] strArrSplit2 = strArrSplit[1].trim().split("/", -1);
            p044r.k.c(strArrSplit2.length >= 2);
            String str3 = strArrSplit2[1];
            try {
                int i5 = Integer.parseInt(str3);
                if (strArrSplit2.length == 3) {
                    String str4 = strArrSplit2[2];
                    try {
                        i4 = Integer.parseInt(str4);
                    } catch (NumberFormatException e2) {
                        throw p037o.D.b(str4, e2);
                    }
                }
                return new C0006b(i3, i5, i4, strArrSplit2[0]);
            } catch (NumberFormatException e3) {
                throw p037o.D.b(str3, e3);
            }
        } catch (NumberFormatException e4) {
            throw p037o.D.b(str2, e4);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0006b.class == obj.getClass()) {
            C0006b c0006b = (C0006b) obj;
            if (this.f734a == c0006b.f734a && this.f735b.equals(c0006b.f735b) && this.f736c == c0006b.f736c && this.f737d == c0006b.f737d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f735b.hashCode() + ((217 + this.f734a) * 31)) * 31) + this.f736c) * 31) + this.f737d;
    }
}
