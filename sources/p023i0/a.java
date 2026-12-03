package p023i0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import p037o.A;

/* JADX INFO: loaded from: classes.dex */
public final class a implements A {
    public static final Parcelable.Creator<a> CREATOR = new v(20);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f3000j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f3001k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f3002l;
    public final long m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f3003n;

    public a(long j2, long j3, long j4, long j5, long j6) {
        this.f3000j = j2;
        this.f3001k = j3;
        this.f3002l = j4;
        this.m = j5;
        this.f3003n = j6;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f3000j == aVar.f3000j && this.f3001k == aVar.f3001k && this.f3002l == aVar.f3002l && this.m == aVar.m && this.f3003n == aVar.f3003n) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return p000a.a.G(this.f3003n) + ((p000a.a.G(this.m) + ((p000a.a.G(this.f3002l) + ((p000a.a.G(this.f3001k) + ((p000a.a.G(this.f3000j) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f3000j + ", photoSize=" + this.f3001k + ", photoPresentationTimestampUs=" + this.f3002l + ", videoStartPosition=" + this.m + ", videoSize=" + this.f3003n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.f3000j);
        parcel.writeLong(this.f3001k);
        parcel.writeLong(this.f3002l);
        parcel.writeLong(this.m);
        parcel.writeLong(this.f3003n);
    }

    public a(Parcel parcel) {
        this.f3000j = parcel.readLong();
        this.f3001k = parcel.readLong();
        this.f3002l = parcel.readLong();
        this.m = parcel.readLong();
        this.f3003n = parcel.readLong();
    }
}
