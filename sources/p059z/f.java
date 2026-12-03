package p059z;

import java.util.Objects;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5870c;

    public f(String str, String str2, String str3) {
        this.f5868a = str;
        this.f5869b = str2;
        this.f5870c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            String str = fVar.f5868a;
            int i2 = w.f4543a;
            if (Objects.equals(this.f5868a, str) && Objects.equals(this.f5869b, fVar.f5869b) && Objects.equals(this.f5870c, fVar.f5870c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f5868a.hashCode() * 31;
        String str = this.f5869b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f5870c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
