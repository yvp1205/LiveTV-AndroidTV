package j0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {
    public static final Parcelable.Creator<a> CREATOR = new v(24);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f3389j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f3390k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final byte[] f3391l;

    public a(long j2, byte[] bArr, long j3) {
        this.f3389j = j3;
        this.f3390k = j2;
        this.f3391l = bArr;
    }

    @Override // j0.b
    public final String toString() {
        return "SCTE-35 PrivateCommand { ptsAdjustment=" + this.f3389j + ", identifier= " + this.f3390k + " }";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.f3389j);
        parcel.writeLong(this.f3390k);
        parcel.writeByteArray(this.f3391l);
    }

    public a(Parcel parcel) {
        this.f3389j = parcel.readLong();
        this.f3390k = parcel.readLong();
        byte[] bArrCreateByteArray = parcel.createByteArray();
        int i2 = w.f4543a;
        this.f3391l = bArrCreateByteArray;
    }
}
