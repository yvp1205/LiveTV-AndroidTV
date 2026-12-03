package p023i0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new v(22);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f3004j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f3005k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3006l;

    public b(int i2, long j2, long j3) {
        k.c(j2 < j3);
        this.f3004j = j2;
        this.f3005k = j3;
        this.f3006l = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f3004j == bVar.f3004j && this.f3005k == bVar.f3005k && this.f3006l == bVar.f3006l) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f3004j), Long.valueOf(this.f3005k), Integer.valueOf(this.f3006l)});
    }

    public final String toString() {
        int i2 = w.f4543a;
        Locale locale = Locale.US;
        return "Segment: startTimeMs=" + this.f3004j + ", endTimeMs=" + this.f3005k + ", speedDivisor=" + this.f3006l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.f3004j);
        parcel.writeLong(this.f3005k);
        parcel.writeInt(this.f3006l);
    }
}
