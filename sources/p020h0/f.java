package p020h0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class f extends i {
    public static final Parcelable.Creator<f> CREATOR = new v(14);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2973k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f2974l;
    public final String m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final byte[] f2975n;

    public f(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f2973k = str;
        this.f2974l = str2;
        this.m = str3;
        this.f2975n = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            String str = fVar.f2973k;
            int i2 = w.f4543a;
            if (Objects.equals(this.f2973k, str) && Objects.equals(this.f2974l, fVar.f2974l) && Objects.equals(this.m, fVar.m) && Arrays.equals(this.f2975n, fVar.f2975n)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f2973k;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f2974l;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.m;
        return Arrays.hashCode(this.f2975n) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // p020h0.i
    public final String toString() {
        return this.f2981j + ": mimeType=" + this.f2973k + ", filename=" + this.f2974l + ", description=" + this.m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2973k);
        parcel.writeString(this.f2974l);
        parcel.writeString(this.m);
        parcel.writeByteArray(this.f2975n);
    }

    public f(Parcel parcel) {
        super("GEOB");
        String string = parcel.readString();
        int i2 = w.f4543a;
        this.f2973k = string;
        this.f2974l = parcel.readString();
        this.m = parcel.readString();
        this.f2975n = parcel.createByteArray();
    }
}
