package p037o;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;
import p044r.w;

/* JADX INFO: renamed from: o.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0132j implements Parcelable {
    public static final Parcelable.Creator<C0132j> CREATOR = new C0131i(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4070j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final UUID f4071k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f4072l;
    public final String m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final byte[] f4073n;

    public C0132j(UUID uuid, String str, String str2, byte[] bArr) {
        uuid.getClass();
        this.f4071k = uuid;
        this.f4072l = str;
        str2.getClass();
        this.m = C.m(str2);
        this.f4073n = bArr;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0132j)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C0132j c0132j = (C0132j) obj;
        String str = c0132j.f4072l;
        int i2 = w.f4543a;
        return Objects.equals(this.f4072l, str) && Objects.equals(this.m, c0132j.m) && Objects.equals(this.f4071k, c0132j.f4071k) && Arrays.equals(this.f4073n, c0132j.f4073n);
    }

    public final int hashCode() {
        if (this.f4070j == 0) {
            int iHashCode = this.f4071k.hashCode() * 31;
            String str = this.f4072l;
            this.f4070j = Arrays.hashCode(this.f4073n) + ((this.m.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31);
        }
        return this.f4070j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        UUID uuid = this.f4071k;
        parcel.writeLong(uuid.getMostSignificantBits());
        parcel.writeLong(uuid.getLeastSignificantBits());
        parcel.writeString(this.f4072l);
        parcel.writeString(this.m);
        parcel.writeByteArray(this.f4073n);
    }

    public C0132j(Parcel parcel) {
        this.f4071k = new UUID(parcel.readLong(), parcel.readLong());
        this.f4072l = parcel.readString();
        String string = parcel.readString();
        int i2 = w.f4543a;
        this.m = string;
        this.f4073n = parcel.createByteArray();
    }
}
