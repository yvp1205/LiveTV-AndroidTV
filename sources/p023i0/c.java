package p023i0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p037o.A;
import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public final class c implements A {
    public static final Parcelable.Creator<c> CREATOR = new v(21);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f3007j;

    public c(ArrayList arrayList) {
        this.f3007j = arrayList;
        boolean z2 = false;
        if (!arrayList.isEmpty()) {
            long j2 = ((b) arrayList.get(0)).f3005k;
            for (int i2 = 1; i2 < arrayList.size(); i2++) {
                if (((b) arrayList.get(i2)).f3004j < j2) {
                    z2 = true;
                    break;
                }
                j2 = ((b) arrayList.get(i2)).f3005k;
            }
        }
        k.c(!z2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return this.f3007j.equals(((c) obj).f3007j);
    }

    public final int hashCode() {
        return this.f3007j.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.f3007j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeList(this.f3007j);
    }
}
