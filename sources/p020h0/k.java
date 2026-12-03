package p020h0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class k extends i {
    public static final Parcelable.Creator<k> CREATOR = new v(15);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2983k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f2984l;
    public final String m;

    public k(String str, String str2, String str3) {
        super("----");
        this.f2983k = str;
        this.f2984l = str2;
        this.m = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            String str = kVar.f2984l;
            int i2 = w.f4543a;
            if (Objects.equals(this.f2984l, str) && Objects.equals(this.f2983k, kVar.f2983k) && Objects.equals(this.m, kVar.m)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f2983k;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f2984l;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.m;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p020h0.i
    public final String toString() {
        return this.f2981j + ": domain=" + this.f2983k + ", description=" + this.f2984l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2981j);
        parcel.writeString(this.f2983k);
        parcel.writeString(this.m);
    }

    public k(Parcel parcel) {
        super("----");
        String string = parcel.readString();
        int i2 = w.f4543a;
        this.f2983k = string;
        this.f2984l = parcel.readString();
        this.m = parcel.readString();
    }
}
