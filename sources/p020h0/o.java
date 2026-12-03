package p020h0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class o extends i {
    public static final Parcelable.Creator<o> CREATOR = new v(19);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2993k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f2994l;

    public o(String str, String str2, String str3) {
        super(str);
        this.f2993k = str2;
        this.f2994l = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o.class == obj.getClass()) {
            o oVar = (o) obj;
            if (this.f2981j.equals(oVar.f2981j)) {
                String str = oVar.f2993k;
                int i2 = w.f4543a;
                if (Objects.equals(this.f2993k, str) && Objects.equals(this.f2994l, oVar.f2994l)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f2981j.hashCode() + 527) * 31;
        String str = this.f2993k;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f2994l;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // p020h0.i
    public final String toString() {
        return this.f2981j + ": url=" + this.f2994l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2981j);
        parcel.writeString(this.f2993k);
        parcel.writeString(this.f2994l);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o(Parcel parcel) {
        String string = parcel.readString();
        int i2 = w.f4543a;
        super(string);
        this.f2993k = parcel.readString();
        this.f2994l = parcel.readString();
    }
}
