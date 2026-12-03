package p020h0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class l extends i {
    public static final Parcelable.Creator<l> CREATOR = new v(16);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2985k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f2986l;
    public final int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int[] f2987n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int[] f2988o;

    public l(int i2, int i3, int i4, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f2985k = i2;
        this.f2986l = i3;
        this.m = i4;
        this.f2987n = iArr;
        this.f2988o = iArr2;
    }

    @Override // p020h0.i, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l.class == obj.getClass()) {
            l lVar = (l) obj;
            if (this.f2985k == lVar.f2985k && this.f2986l == lVar.f2986l && this.m == lVar.m && Arrays.equals(this.f2987n, lVar.f2987n) && Arrays.equals(this.f2988o, lVar.f2988o)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f2988o) + ((Arrays.hashCode(this.f2987n) + ((((((527 + this.f2985k) * 31) + this.f2986l) * 31) + this.m) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f2985k);
        parcel.writeInt(this.f2986l);
        parcel.writeInt(this.m);
        parcel.writeIntArray(this.f2987n);
        parcel.writeIntArray(this.f2988o);
    }

    public l(Parcel parcel) {
        super("MLLT");
        this.f2985k = parcel.readInt();
        this.f2986l = parcel.readInt();
        this.m = parcel.readInt();
        int[] iArrCreateIntArray = parcel.createIntArray();
        int i2 = w.f4543a;
        this.f2987n = iArrCreateIntArray;
        this.f2988o = parcel.createIntArray();
    }
}
