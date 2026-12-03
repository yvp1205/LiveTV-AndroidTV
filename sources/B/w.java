package B;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class w implements Parcelable {
    public static final Parcelable.Creator<w> CREATOR = new v(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f235j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f236k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f237l;
    public final String m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f238n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f239o;

    public w(int i2, int i3, String str, String str2, String str3, String str4) {
        this.f235j = i2;
        this.f236k = i3;
        this.f237l = str;
        this.m = str2;
        this.f238n = str3;
        this.f239o = str4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w.class == obj.getClass()) {
            w wVar = (w) obj;
            if (this.f235j == wVar.f235j && this.f236k == wVar.f236k && TextUtils.equals(this.f237l, wVar.f237l) && TextUtils.equals(this.m, wVar.m) && TextUtils.equals(this.f238n, wVar.f238n) && TextUtils.equals(this.f239o, wVar.f239o)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = ((this.f235j * 31) + this.f236k) * 31;
        String str = this.f237l;
        int iHashCode = (i2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.m;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f238n;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f239o;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f235j);
        parcel.writeInt(this.f236k);
        parcel.writeString(this.f237l);
        parcel.writeString(this.m);
        parcel.writeString(this.f238n);
        parcel.writeString(this.f239o);
    }

    public w(Parcel parcel) {
        this.f235j = parcel.readInt();
        this.f236k = parcel.readInt();
        this.f237l = parcel.readString();
        this.m = parcel.readString();
        this.f238n = parcel.readString();
        this.f239o = parcel.readString();
    }
}
