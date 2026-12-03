package p046s;

import android.os.Parcel;
import android.os.Parcelable;
import p037o.A;
import p037o.C0131i;
import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public final class e implements A {
    public static final Parcelable.Creator<e> CREATOR = new C0131i(5);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f4658j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f4659k;

    public e(float f2, float f3) {
        k.b("Invalid latitude or longitude", f2 >= -90.0f && f2 <= 90.0f && f3 >= -180.0f && f3 <= 180.0f);
        this.f4658j = f2;
        this.f4659k = f3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (this.f4658j == eVar.f4658j && this.f4659k == eVar.f4659k) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.valueOf(this.f4659k).hashCode() + ((Float.valueOf(this.f4658j).hashCode() + 527) * 31);
    }

    public final String toString() {
        return "xyz: latitude=" + this.f4658j + ", longitude=" + this.f4659k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeFloat(this.f4658j);
        parcel.writeFloat(this.f4659k);
    }

    public e(Parcel parcel) {
        this.f4658j = parcel.readFloat();
        this.f4659k = parcel.readFloat();
    }
}
