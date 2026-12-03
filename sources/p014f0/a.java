package p014f0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p037o.A;
import p037o.C;
import p037o.C0146y;
import p044r.o;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class a implements A {
    public static final Parcelable.Creator<a> CREATOR = new v(5);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2911j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2912k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f2913l;
    public final int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f2914n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f2915o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f2916p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final byte[] f2917q;

    public a(int i2, String str, String str2, int i3, int i4, int i5, int i6, byte[] bArr) {
        this.f2911j = i2;
        this.f2912k = str;
        this.f2913l = str2;
        this.m = i3;
        this.f2914n = i4;
        this.f2915o = i5;
        this.f2916p = i6;
        this.f2917q = bArr;
    }

    public static a d(o oVar) {
        int iH = oVar.h();
        String strM = C.m(oVar.s(oVar.h(), StandardCharsets.US_ASCII));
        String strS = oVar.s(oVar.h(), StandardCharsets.UTF_8);
        int iH2 = oVar.h();
        int iH3 = oVar.h();
        int iH4 = oVar.h();
        int iH5 = oVar.h();
        int iH6 = oVar.h();
        byte[] bArr = new byte[iH6];
        oVar.f(bArr, 0, iH6);
        return new a(iH, strM, strS, iH2, iH3, iH4, iH5, bArr);
    }

    @Override // p037o.A
    public final void c(C0146y c0146y) {
        c0146y.a(this.f2917q, this.f2911j);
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
            if (this.f2911j == aVar.f2911j && this.f2912k.equals(aVar.f2912k) && this.f2913l.equals(aVar.f2913l) && this.m == aVar.m && this.f2914n == aVar.f2914n && this.f2915o == aVar.f2915o && this.f2916p == aVar.f2916p && Arrays.equals(this.f2917q, aVar.f2917q)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f2917q) + ((((((((((this.f2913l.hashCode() + ((this.f2912k.hashCode() + ((527 + this.f2911j) * 31)) * 31)) * 31) + this.m) * 31) + this.f2914n) * 31) + this.f2915o) * 31) + this.f2916p) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.f2912k + ", description=" + this.f2913l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f2911j);
        parcel.writeString(this.f2912k);
        parcel.writeString(this.f2913l);
        parcel.writeInt(this.m);
        parcel.writeInt(this.f2914n);
        parcel.writeInt(this.f2915o);
        parcel.writeInt(this.f2916p);
        parcel.writeByteArray(this.f2917q);
    }

    public a(Parcel parcel) {
        this.f2911j = parcel.readInt();
        String string = parcel.readString();
        int i2 = w.f4543a;
        this.f2912k = string;
        this.f2913l = parcel.readString();
        this.m = parcel.readInt();
        this.f2914n = parcel.readInt();
        this.f2915o = parcel.readInt();
        this.f2916p = parcel.readInt();
        this.f2917q = parcel.createByteArray();
    }
}
