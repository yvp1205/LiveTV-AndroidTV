package p046s;

import android.os.Parcel;
import android.os.Parcelable;
import p000a.a;
import p037o.A;
import p037o.C0131i;

/* JADX INFO: loaded from: classes.dex */
public final class f implements A {
    public static final Parcelable.Creator<f> CREATOR = new C0131i(6);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f4660j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f4661k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f4662l;

    public f(long j2, long j3, long j4) {
        this.f4660j = j2;
        this.f4661k = j3;
        this.f4662l = j4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f4660j == fVar.f4660j && this.f4661k == fVar.f4661k && this.f4662l == fVar.f4662l;
    }

    public final int hashCode() {
        return a.G(this.f4662l) + ((a.G(this.f4661k) + ((a.G(this.f4660j) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.f4660j + ", modification time=" + this.f4661k + ", timescale=" + this.f4662l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.f4660j);
        parcel.writeLong(this.f4661k);
        parcel.writeLong(this.f4662l);
    }

    public f(Parcel parcel) {
        this.f4660j = parcel.readLong();
        this.f4661k = parcel.readLong();
        this.f4662l = parcel.readLong();
    }
}
