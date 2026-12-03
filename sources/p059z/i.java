package p059z;

import java.util.Objects;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5883e;

    public i(String str, String str2, String str3, String str4, String str5) {
        this.f5879a = str;
        this.f5880b = str2;
        this.f5881c = str3;
        this.f5882d = str4;
        this.f5883e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        String str = iVar.f5879a;
        int i2 = w.f4543a;
        return Objects.equals(this.f5879a, str) && Objects.equals(this.f5880b, iVar.f5880b) && Objects.equals(this.f5881c, iVar.f5881c) && Objects.equals(this.f5882d, iVar.f5882d) && Objects.equals(this.f5883e, iVar.f5883e);
    }

    public final int hashCode() {
        String str = this.f5879a;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f5880b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f5881c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f5882d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f5883e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }
}
