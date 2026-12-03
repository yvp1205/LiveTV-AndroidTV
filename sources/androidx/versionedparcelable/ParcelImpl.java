package androidx.versionedparcelable;

import B.v;
import F0.b;
import F0.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new v(2);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f2739j;

    public ParcelImpl(Parcel parcel) {
        this.f2739j = new b(parcel).g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        new b(parcel).i(this.f2739j);
    }
}
