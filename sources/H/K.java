package H;

import S0.Z;
import S0.e0;
import android.net.Uri;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z f704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Uri f709g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f710h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f711i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f712j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f713k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f714l;

    public K(J j2) {
        this.f703a = e0.a(j2.f691a);
        this.f704b = j2.f692b.f();
        String str = j2.f694d;
        int i2 = p044r.w.f4543a;
        this.f705c = str;
        this.f706d = j2.f695e;
        this.f707e = j2.f696f;
        this.f709g = j2.f697g;
        this.f710h = j2.f698h;
        this.f708f = j2.f693c;
        this.f711i = j2.f699i;
        this.f712j = j2.f701k;
        this.f713k = j2.f702l;
        this.f714l = j2.f700j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || K.class != obj.getClass()) {
            return false;
        }
        K k2 = (K) obj;
        if (this.f708f != k2.f708f) {
            return false;
        }
        e0 e0Var = k2.f703a;
        e0 e0Var2 = this.f703a;
        e0Var2.getClass();
        if (!S0.r.f(e0Var2, e0Var) || !this.f704b.equals(k2.f704b)) {
            return false;
        }
        String str = k2.f706d;
        int i2 = p044r.w.f4543a;
        return Objects.equals(this.f706d, str) && Objects.equals(this.f705c, k2.f705c) && Objects.equals(this.f707e, k2.f707e) && Objects.equals(this.f714l, k2.f714l) && Objects.equals(this.f709g, k2.f709g) && Objects.equals(this.f712j, k2.f712j) && Objects.equals(this.f713k, k2.f713k) && Objects.equals(this.f710h, k2.f710h) && Objects.equals(this.f711i, k2.f711i);
    }

    public final int hashCode() {
        int iHashCode = (this.f704b.hashCode() + ((this.f703a.hashCode() + 217) * 31)) * 31;
        String str = this.f706d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f705c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f707e;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f708f) * 31;
        String str4 = this.f714l;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Uri uri = this.f709g;
        int iHashCode6 = (iHashCode5 + (uri == null ? 0 : uri.hashCode())) * 31;
        String str5 = this.f712j;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f713k;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f710h;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f711i;
        return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
    }
}
