package p020h0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import p037o.C0146y;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class a extends i {
    public static final Parcelable.Creator<a> CREATOR = new v(9);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2958k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f2959l;
    public final int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final byte[] f2960n;

    public a(String str, String str2, int i2, byte[] bArr) {
        super("APIC");
        this.f2958k = str;
        this.f2959l = str2;
        this.m = i2;
        this.f2960n = bArr;
    }

    @Override // p037o.A
    public final void c(C0146y c0146y) {
        c0146y.a(this.f2960n, this.m);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.m == aVar.m) {
                String str = aVar.f2958k;
                int i2 = w.f4543a;
                if (Objects.equals(this.f2958k, str) && Objects.equals(this.f2959l, aVar.f2959l) && Arrays.equals(this.f2960n, aVar.f2960n)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = (527 + this.m) * 31;
        String str = this.f2958k;
        int iHashCode = (i2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f2959l;
        return Arrays.hashCode(this.f2960n) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // p020h0.i
    public final String toString() {
        return this.f2981j + ": mimeType=" + this.f2958k + ", description=" + this.f2959l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2958k);
        parcel.writeString(this.f2959l);
        parcel.writeInt(this.m);
        parcel.writeByteArray(this.f2960n);
    }

    public a(Parcel parcel) {
        super("APIC");
        String string = parcel.readString();
        int i2 = w.f4543a;
        this.f2958k = string;
        this.f2959l = parcel.readString();
        this.m = parcel.readInt();
        this.f2960n = parcel.createByteArray();
    }
}
