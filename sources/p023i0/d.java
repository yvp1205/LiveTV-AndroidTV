package p023i0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import p037o.A;

/* JADX INFO: loaded from: classes.dex */
public final class d implements A {
    public static final Parcelable.Creator<d> CREATOR = new v(23);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f3008j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3009k;

    public d(float f2, int i2) {
        this.f3008j = f2;
        this.f3009k = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.f3008j == dVar.f3008j && this.f3009k == dVar.f3009k) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.f3008j).hashCode() + 527) * 31) + this.f3009k;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.f3008j + ", svcTemporalLayerCount=" + this.f3009k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeFloat(this.f3008j);
        parcel.writeInt(this.f3009k);
    }

    public d(Parcel parcel) {
        this.f3008j = parcel.readFloat();
        this.f3009k = parcel.readInt();
    }
}
