package H;

import S0.e0;
import java.util.Objects;

/* JADX INFO: renamed from: H.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0007c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f744g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f745h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e0 f746i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0006b f747j;

    public C0007c(C0005a c0005a, e0 e0Var, C0006b c0006b) {
        this.f738a = c0005a.f725a;
        this.f739b = c0005a.f726b;
        this.f740c = c0005a.f727c;
        this.f741d = c0005a.f728d;
        this.f743f = c0005a.f731g;
        this.f744g = c0005a.f732h;
        this.f742e = c0005a.f730f;
        this.f745h = c0005a.f733i;
        this.f746i = e0Var;
        this.f747j = c0006b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0007c.class == obj.getClass()) {
            C0007c c0007c = (C0007c) obj;
            if (this.f738a.equals(c0007c.f738a) && this.f739b == c0007c.f739b && this.f740c.equals(c0007c.f740c) && this.f741d == c0007c.f741d && this.f742e == c0007c.f742e) {
                e0 e0Var = c0007c.f746i;
                e0 e0Var2 = this.f746i;
                e0Var2.getClass();
                if (S0.r.f(e0Var2, e0Var) && this.f747j.equals(c0007c.f747j)) {
                    String str = c0007c.f743f;
                    int i2 = p044r.w.f4543a;
                    if (Objects.equals(this.f743f, str) && Objects.equals(this.f744g, c0007c.f744g) && Objects.equals(this.f745h, c0007c.f745h)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f747j.hashCode() + ((this.f746i.hashCode() + ((((((this.f740c.hashCode() + ((((this.f738a.hashCode() + 217) * 31) + this.f739b) * 31)) * 31) + this.f741d) * 31) + this.f742e) * 31)) * 31)) * 31;
        String str = this.f743f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f744g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f745h;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }
}
