package p046s;

import P1.x;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import p037o.A;
import p037o.C0131i;
import p044r.k;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class a implements A {
    public static final Parcelable.Creator<a> CREATOR = new C0131i(4);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f4650j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final byte[] f4651k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f4652l;
    public final int m;

    public a(String str, byte[] bArr, int i2, int i3) {
        e(str, bArr, i3);
        this.f4650j = str;
        this.f4651k = bArr;
        this.f4652l = i2;
        this.m = i3;
    }

    public static void e(String str, byte[] bArr, int i2) {
        byte b2;
        str.getClass();
        boolean z2 = false;
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z2 = true;
                }
                k.c(z2);
                break;
            case "editable.tracks.samples.location":
                if (i2 == 75 && bArr.length == 1 && ((b2 = bArr[0]) == 0 || b2 == 1)) {
                    z2 = true;
                }
                k.c(z2);
                break;
            case "editable.tracks.length":
            case "editable.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z2 = true;
                }
                k.c(z2);
                break;
            case "editable.tracks.map":
                k.c(i2 == 0);
                break;
        }
    }

    public final ArrayList d() {
        k.f("Metadata is not an editable tracks map", this.f4650j.equals("editable.tracks.map"));
        byte[] bArr = this.f4651k;
        byte b2 = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < b2; i2++) {
            arrayList.add(Integer.valueOf(bArr[i2 + 2]));
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f4650j.equals(aVar.f4650j) && Arrays.equals(this.f4651k, aVar.f4651k) && this.f4652l == aVar.f4652l && this.m == aVar.m) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f4651k) + ((this.f4650j.hashCode() + 527) * 31)) * 31) + this.f4652l) * 31) + this.m;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007c  */
    public final String toString() {
        String string;
        String str = this.f4650j;
        byte[] bArr = this.f4651k;
        int i2 = this.m;
        if (i2 != 0) {
            if (i2 == 1) {
                string = w.n(bArr);
            } else if (i2 == 23) {
                string = String.valueOf(Float.intBitsToFloat(p000a.a.A(bArr)));
            } else if (i2 == 67) {
                string = String.valueOf(p000a.a.A(bArr));
            } else if (i2 == 75) {
                string = String.valueOf(bArr[0] & 255);
            } else if (i2 != 78) {
                string = w.U(bArr);
            } else {
                string = String.valueOf(new o(bArr).z());
            }
        } else if (str.equals("editable.tracks.map")) {
            ArrayList arrayListD = d();
            StringBuilder sb = new StringBuilder();
            sb.append("track types = ");
            new x(String.valueOf(',')).a(sb, arrayListD.iterator());
            string = sb.toString();
        } else {
            string = w.U(bArr);
        }
        return "mdta: key=" + str + ", value=" + string;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f4650j);
        parcel.writeByteArray(this.f4651k);
        parcel.writeInt(this.f4652l);
        parcel.writeInt(this.m);
    }

    public a(Parcel parcel) {
        String string = parcel.readString();
        int i2 = w.f4543a;
        this.f4650j = string;
        byte[] bArrCreateByteArray = parcel.createByteArray();
        this.f4651k = bArrCreateByteArray;
        this.f4652l = parcel.readInt();
        int i3 = parcel.readInt();
        this.m = i3;
        e(string, bArrCreateByteArray, i3);
    }
}
