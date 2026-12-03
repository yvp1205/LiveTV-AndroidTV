package p008d0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import p037o.A;

/* JADX INFO: loaded from: classes.dex */
public final class a implements A {
    public static final Parcelable.Creator<a> CREATOR = new v(3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2852j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2853k;

    public a(String str, int i2) {
        this.f2852j = i2;
        this.f2853k = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "Ait(controlCode=" + this.f2852j + ",url=" + this.f2853k + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2853k);
        parcel.writeInt(this.f2852j);
    }
}
