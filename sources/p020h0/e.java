package p020h0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class e extends i {
    public static final Parcelable.Creator<e> CREATOR = new v(13);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2971k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f2972l;
    public final String m;

    public e(String str, String str2, String str3) {
        super("COMM");
        this.f2971k = str;
        this.f2972l = str2;
        this.m = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            String str = eVar.f2972l;
            int i2 = w.f4543a;
            if (Objects.equals(this.f2972l, str) && Objects.equals(this.f2971k, eVar.f2971k) && Objects.equals(this.m, eVar.m)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f2971k;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f2972l;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.m;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p020h0.i
    public final String toString() {
        return this.f2981j + ": language=" + this.f2971k + ", description=" + this.f2972l + ", text=" + this.m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2981j);
        parcel.writeString(this.f2971k);
        parcel.writeString(this.m);
    }

    public e(Parcel parcel) {
        super("COMM");
        String string = parcel.readString();
        int i2 = w.f4543a;
        this.f2971k = string;
        this.f2972l = parcel.readString();
        this.m = parcel.readString();
    }
}
