package p037o;

import android.os.Parcel;
import android.os.Parcelable;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class K implements Comparable, Parcelable {
    public static final Parcelable.Creator<K> CREATOR = new C0131i(3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3965j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3966k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3967l;

    static {
        w.E(0);
        w.E(1);
        w.E(2);
    }

    public K() {
        this.f3965j = -1;
        this.f3966k = -1;
        this.f3967l = -1;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        K k2 = (K) obj;
        int i2 = this.f3965j - k2.f3965j;
        if (i2 != 0) {
            return i2;
        }
        int i3 = this.f3966k - k2.f3966k;
        return i3 == 0 ? this.f3967l - k2.f3967l : i3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && K.class == obj.getClass()) {
            K k2 = (K) obj;
            if (this.f3965j == k2.f3965j && this.f3966k == k2.f3966k && this.f3967l == k2.f3967l) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f3965j * 31) + this.f3966k) * 31) + this.f3967l;
    }

    public final String toString() {
        return this.f3965j + "." + this.f3966k + "." + this.f3967l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f3965j);
        parcel.writeInt(this.f3966k);
        parcel.writeInt(this.f3967l);
    }

    public K(Parcel parcel) {
        this.f3965j = parcel.readInt();
        this.f3966k = parcel.readInt();
        this.f3967l = parcel.readInt();
    }
}
