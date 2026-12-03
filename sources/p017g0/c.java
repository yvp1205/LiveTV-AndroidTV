package p017g0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p037o.A;
import p037o.C0146y;

/* JADX INFO: loaded from: classes.dex */
public final class c implements A {
    public static final Parcelable.Creator<c> CREATOR = new v(8);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[] f2940j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2941k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f2942l;

    public c(String str, String str2, byte[] bArr) {
        this.f2940j = bArr;
        this.f2941k = str;
        this.f2942l = str2;
    }

    @Override // p037o.A
    public final void c(C0146y c0146y) {
        String str = this.f2941k;
        if (str != null) {
            c0146y.f4179a = str;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f2940j, ((c) obj).f2940j);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f2940j);
    }

    public final String toString() {
        return "ICY: title=\"" + this.f2941k + "\", url=\"" + this.f2942l + "\", rawMetadata.length=\"" + this.f2940j.length + "\"";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeByteArray(this.f2940j);
        parcel.writeString(this.f2941k);
        parcel.writeString(this.f2942l);
    }

    public c(Parcel parcel) {
        byte[] bArrCreateByteArray = parcel.createByteArray();
        bArrCreateByteArray.getClass();
        this.f2940j = bArrCreateByteArray;
        this.f2941k = parcel.readString();
        this.f2942l = parcel.readString();
    }
}
