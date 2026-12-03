package p020h0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class d extends i {
    public static final Parcelable.Creator<d> CREATOR = new v(12);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2967k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f2968l;
    public final boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String[] f2969n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final i[] f2970o;

    public d(String str, boolean z2, boolean z3, String[] strArr, i[] iVarArr) {
        super("CTOC");
        this.f2967k = str;
        this.f2968l = z2;
        this.m = z3;
        this.f2969n = strArr;
        this.f2970o = iVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.f2968l == dVar.f2968l && this.m == dVar.m) {
                String str = dVar.f2967k;
                int i2 = w.f4543a;
                if (Objects.equals(this.f2967k, str) && Arrays.equals(this.f2969n, dVar.f2969n) && Arrays.equals(this.f2970o, dVar.f2970o)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = (((527 + (this.f2968l ? 1 : 0)) * 31) + (this.m ? 1 : 0)) * 31;
        String str = this.f2967k;
        return i2 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2967k);
        parcel.writeByte(this.f2968l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.m ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f2969n);
        i[] iVarArr = this.f2970o;
        parcel.writeInt(iVarArr.length);
        for (i iVar : iVarArr) {
            parcel.writeParcelable(iVar, 0);
        }
    }

    public d(Parcel parcel) {
        super("CTOC");
        String string = parcel.readString();
        int i2 = w.f4543a;
        this.f2967k = string;
        this.f2968l = parcel.readByte() != 0;
        this.m = parcel.readByte() != 0;
        this.f2969n = parcel.createStringArray();
        int i3 = parcel.readInt();
        this.f2970o = new i[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            this.f2970o[i4] = (i) parcel.readParcelable(i.class.getClassLoader());
        }
    }
}
