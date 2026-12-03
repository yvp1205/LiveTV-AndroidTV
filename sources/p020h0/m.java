package p020h0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class m extends i {
    public static final Parcelable.Creator<m> CREATOR = new v(17);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2989k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final byte[] f2990l;

    public m(String str, byte[] bArr) {
        super("PRIV");
        this.f2989k = str;
        this.f2990l = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m.class == obj.getClass()) {
            m mVar = (m) obj;
            String str = mVar.f2989k;
            int i2 = w.f4543a;
            if (Objects.equals(this.f2989k, str) && Arrays.equals(this.f2990l, mVar.f2990l)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f2989k;
        return Arrays.hashCode(this.f2990l) + ((527 + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // p020h0.i
    public final String toString() {
        return this.f2981j + ": owner=" + this.f2989k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2989k);
        parcel.writeByteArray(this.f2990l);
    }

    public m(Parcel parcel) {
        super("PRIV");
        String string = parcel.readString();
        int i2 = w.f4543a;
        this.f2989k = string;
        this.f2990l = parcel.createByteArray();
    }
}
