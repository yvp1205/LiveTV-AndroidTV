package B;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class x implements p037o.A {
    public static final Parcelable.Creator<x> CREATOR = new v(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f240j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f241k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f242l;

    public x(String str, String str2, List list) {
        this.f240j = str;
        this.f241k = str2;
        this.f242l = Collections.unmodifiableList(new ArrayList(list));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && x.class == obj.getClass()) {
            x xVar = (x) obj;
            if (TextUtils.equals(this.f240j, xVar.f240j) && TextUtils.equals(this.f241k, xVar.f241k) && this.f242l.equals(xVar.f242l)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f240j;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f241k;
        return this.f242l.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("HlsTrackMetadataEntry");
        String str2 = this.f240j;
        if (str2 != null) {
            str = " [" + str2 + ", " + this.f241k + "]";
        } else {
            str = "";
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f240j);
        parcel.writeString(this.f241k);
        List list = this.f242l;
        int size = list.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            parcel.writeParcelable((Parcelable) list.get(i3), 0);
        }
    }

    public x(Parcel parcel) {
        this.f240j = parcel.readString();
        this.f241k = parcel.readString();
        int i2 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add((w) parcel.readParcelable(w.class.getClassLoader()));
        }
        this.f242l = Collections.unmodifiableList(arrayList);
    }
}
