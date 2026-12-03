package p014f0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import p000a.a;
import p037o.A;
import p037o.C0146y;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public class b implements A {
    public static final Parcelable.Creator<b> CREATOR = new v(6);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f2918j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2919k;

    public b(String str, String str2) {
        this.f2918j = a.U(str);
        this.f2919k = str2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p037o.A
    public final void c(C0146y c0146y) {
        String str = this.f2918j;
        str.getClass();
        byte b2 = -1;
        switch (str.hashCode()) {
            case -1935137620:
                if (str.equals("TOTALTRACKS")) {
                    b2 = 0;
                }
                break;
            case -215998278:
                if (str.equals("TOTALDISCS")) {
                    b2 = 1;
                }
                break;
            case -113312716:
                if (str.equals("TRACKNUMBER")) {
                    b2 = 2;
                }
                break;
            case 62359119:
                if (str.equals("ALBUM")) {
                    b2 = 3;
                }
                break;
            case 67703139:
                if (str.equals("GENRE")) {
                    b2 = 4;
                }
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    b2 = 5;
                }
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    b2 = 6;
                }
                break;
            case 993300766:
                if (str.equals("DISCNUMBER")) {
                    b2 = 7;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    b2 = 8;
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    b2 = 9;
                }
                break;
        }
        String str2 = this.f2919k;
        switch (b2) {
            case 0:
                Integer numW = a.W(str2);
                if (numW != null) {
                    c0146y.f4187i = numW;
                }
                break;
            case 1:
                Integer numW2 = a.W(str2);
                if (numW2 != null) {
                    c0146y.f4199v = numW2;
                }
                break;
            case 2:
                Integer numW3 = a.W(str2);
                if (numW3 != null) {
                    c0146y.f4186h = numW3;
                }
                break;
            case 3:
                c0146y.f4181c = str2;
                break;
            case 4:
                c0146y.f4200w = str2;
                break;
            case 5:
                c0146y.f4179a = str2;
                break;
            case 6:
                c0146y.f4183e = str2;
                break;
            case 7:
                Integer numW4 = a.W(str2);
                if (numW4 != null) {
                    c0146y.f4198u = numW4;
                }
                break;
            case 8:
                c0146y.f4182d = str2;
                break;
            case 9:
                c0146y.f4180b = str2;
                break;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f2918j.equals(bVar.f2918j) && this.f2919k.equals(bVar.f2919k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f2919k.hashCode() + ((this.f2918j.hashCode() + 527) * 31);
    }

    public final String toString() {
        return "VC: " + this.f2918j + "=" + this.f2919k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2918j);
        parcel.writeString(this.f2919k);
    }

    public b(Parcel parcel) {
        String string = parcel.readString();
        int i2 = w.f4543a;
        this.f2918j = string;
        this.f2919k = parcel.readString();
    }
}
