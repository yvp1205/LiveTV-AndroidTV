package j0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import p044r.o;

/* JADX INFO: loaded from: classes.dex */
public final class j extends b {
    public static final Parcelable.Creator<j> CREATOR = new v(28);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f3424j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f3425k;

    public j(long j2, long j3) {
        this.f3424j = j2;
        this.f3425k = j3;
    }

    public static long d(long j2, o oVar) {
        long jU = oVar.u();
        if ((128 & jU) != 0) {
            return 8589934591L & ((((jU & 1) << 32) | oVar.w()) + j2);
        }
        return -9223372036854775807L;
    }

    @Override // j0.b
    public final String toString() {
        return "SCTE-35 TimeSignalCommand { ptsTime=" + this.f3424j + ", playbackPositionUs= " + this.f3425k + " }";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.f3424j);
        parcel.writeLong(this.f3425k);
    }
}
