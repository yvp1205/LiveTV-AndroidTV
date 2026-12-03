package p020h0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class b extends i {
    public static final Parcelable.Creator<b> CREATOR = new v(10);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final byte[] f2961k;

    public b(String str, byte[] bArr) {
        super(str);
        this.f2961k = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f2981j.equals(bVar.f2981j) && Arrays.equals(this.f2961k, bVar.f2961k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f2961k) + ((this.f2981j.hashCode() + 527) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2981j);
        parcel.writeByteArray(this.f2961k);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Parcel parcel) {
        String string = parcel.readString();
        int i2 = w.f4543a;
        super(string);
        this.f2961k = parcel.createByteArray();
    }
}
