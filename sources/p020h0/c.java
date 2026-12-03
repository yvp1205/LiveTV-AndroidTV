package p020h0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class c extends i {
    public static final Parcelable.Creator<c> CREATOR = new v(11);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2962k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f2963l;
    public final int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f2964n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f2965o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final i[] f2966p;

    public c(String str, int i2, int i3, long j2, long j3, i[] iVarArr) {
        super("CHAP");
        this.f2962k = str;
        this.f2963l = i2;
        this.m = i3;
        this.f2964n = j2;
        this.f2965o = j3;
        this.f2966p = iVarArr;
    }

    @Override // p020h0.i, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f2963l == cVar.f2963l && this.m == cVar.m && this.f2964n == cVar.f2964n && this.f2965o == cVar.f2965o) {
                String str = cVar.f2962k;
                int i2 = w.f4543a;
                if (Objects.equals(this.f2962k, str) && Arrays.equals(this.f2966p, cVar.f2966p)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = (((((((527 + this.f2963l) * 31) + this.m) * 31) + ((int) this.f2964n)) * 31) + ((int) this.f2965o)) * 31;
        String str = this.f2962k;
        return i2 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2962k);
        parcel.writeInt(this.f2963l);
        parcel.writeInt(this.m);
        parcel.writeLong(this.f2964n);
        parcel.writeLong(this.f2965o);
        i[] iVarArr = this.f2966p;
        parcel.writeInt(iVarArr.length);
        for (i iVar : iVarArr) {
            parcel.writeParcelable(iVar, 0);
        }
    }

    public c(Parcel parcel) {
        super("CHAP");
        String string = parcel.readString();
        int i2 = w.f4543a;
        this.f2962k = string;
        this.f2963l = parcel.readInt();
        this.m = parcel.readInt();
        this.f2964n = parcel.readLong();
        this.f2965o = parcel.readLong();
        int i3 = parcel.readInt();
        this.f2966p = new i[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            this.f2966p[i4] = (i) parcel.readParcelable(i.class.getClassLoader());
        }
    }
}
