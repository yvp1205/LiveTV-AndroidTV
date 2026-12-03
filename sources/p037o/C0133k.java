package p037o;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.UUID;
import p044r.w;

/* JADX INFO: renamed from: o.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0133k implements Comparator, Parcelable {
    public static final Parcelable.Creator<C0133k> CREATOR = new C0131i(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0132j[] f4074j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4075k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f4076l;
    public final int m;

    public C0133k(String str, ArrayList arrayList) {
        this(str, false, (C0132j[]) arrayList.toArray(new C0132j[0]));
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C0132j c0132j = (C0132j) obj;
        C0132j c0132j2 = (C0132j) obj2;
        UUID uuid = AbstractC0127e.f4056a;
        if (uuid.equals(c0132j.f4071k)) {
            return uuid.equals(c0132j2.f4071k) ? 0 : 1;
        }
        return c0132j.f4071k.compareTo(c0132j2.f4071k);
    }

    public final C0133k d(String str) {
        int i2 = w.f4543a;
        return Objects.equals(this.f4076l, str) ? this : new C0133k(str, false, this.f4074j);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0133k.class == obj.getClass()) {
            C0133k c0133k = (C0133k) obj;
            String str = c0133k.f4076l;
            int i2 = w.f4543a;
            if (Objects.equals(this.f4076l, str) && Arrays.equals(this.f4074j, c0133k.f4074j)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f4075k == 0) {
            String str = this.f4076l;
            this.f4075k = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f4074j);
        }
        return this.f4075k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f4076l);
        parcel.writeTypedArray(this.f4074j, 0);
    }

    public C0133k(C0132j... c0132jArr) {
        this(null, true, c0132jArr);
    }

    public C0133k(String str, boolean z2, C0132j... c0132jArr) {
        this.f4076l = str;
        c0132jArr = z2 ? (C0132j[]) c0132jArr.clone() : c0132jArr;
        this.f4074j = c0132jArr;
        this.m = c0132jArr.length;
        Arrays.sort(c0132jArr, this);
    }

    public C0133k(Parcel parcel) {
        this.f4076l = parcel.readString();
        C0132j[] c0132jArr = (C0132j[]) parcel.createTypedArray(C0132j.CREATOR);
        int i2 = w.f4543a;
        this.f4074j = c0132jArr;
        this.m = c0132jArr.length;
    }
}
