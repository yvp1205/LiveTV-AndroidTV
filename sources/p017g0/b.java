package p017g0;

import B.v;
import B.z;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p037o.A;
import p037o.C0146y;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class b implements A {
    public static final Parcelable.Creator<b> CREATOR = new v(7);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2935j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2936k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f2937l;
    public final String m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f2938n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f2939o;

    public b(int i2, String str, String str2, String str3, boolean z2, int i3) {
        k.c(i3 == -1 || i3 > 0);
        this.f2935j = i2;
        this.f2936k = str;
        this.f2937l = str2;
        this.m = str3;
        this.f2938n = z2;
        this.f2939o = i3;
    }

    public static b d(Map map) {
        boolean z2;
        int i2;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i3;
        List list = (List) map.get("icy-br");
        boolean z3 = true;
        int i4 = -1;
        if (list != null) {
            String str4 = (String) list.get(0);
            try {
                i3 = Integer.parseInt(str4) * 1000;
                if (i3 > 0) {
                    z2 = true;
                } else {
                    try {
                        k.w("IcyHeaders", "Invalid bitrate: " + str4);
                        z2 = false;
                        i3 = -1;
                    } catch (NumberFormatException unused) {
                        z.o("Invalid bitrate header: ", str4, "IcyHeaders");
                        z2 = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i3 = -1;
            }
            i2 = i3;
        } else {
            z2 = false;
            i2 = -1;
        }
        List list2 = (List) map.get("icy-genre");
        if (list2 != null) {
            str = (String) list2.get(0);
            z2 = true;
        } else {
            str = null;
        }
        List list3 = (List) map.get("icy-name");
        if (list3 != null) {
            str2 = (String) list3.get(0);
            z2 = true;
        } else {
            str2 = null;
        }
        List list4 = (List) map.get("icy-url");
        if (list4 != null) {
            str3 = (String) list4.get(0);
            z2 = true;
        } else {
            str3 = null;
        }
        List list5 = (List) map.get("icy-pub");
        if (list5 != null) {
            zEquals = ((String) list5.get(0)).equals("1");
            z2 = true;
        } else {
            zEquals = false;
        }
        List list6 = (List) map.get("icy-metaint");
        if (list6 != null) {
            String str5 = (String) list6.get(0);
            try {
                int i5 = Integer.parseInt(str5);
                if (i5 > 0) {
                    i4 = i5;
                } else {
                    try {
                        k.w("IcyHeaders", "Invalid metadata interval: " + str5);
                        z3 = z2;
                    } catch (NumberFormatException unused3) {
                        i4 = i5;
                        z.o("Invalid metadata interval: ", str5, "IcyHeaders");
                    }
                }
                z2 = z3;
            } catch (NumberFormatException unused4) {
            }
        }
        int i6 = i4;
        if (z2) {
            return new b(i2, str, str2, str3, zEquals, i6);
        }
        return null;
    }

    @Override // p037o.A
    public final void c(C0146y c0146y) {
        String str = this.f2937l;
        if (str != null) {
            c0146y.f4201x = str;
        }
        String str2 = this.f2936k;
        if (str2 != null) {
            c0146y.f4200w = str2;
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
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f2935j == bVar.f2935j) {
                String str = bVar.f2936k;
                int i2 = w.f4543a;
                if (Objects.equals(this.f2936k, str) && Objects.equals(this.f2937l, bVar.f2937l) && Objects.equals(this.m, bVar.m) && this.f2938n == bVar.f2938n && this.f2939o == bVar.f2939o) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = (527 + this.f2935j) * 31;
        String str = this.f2936k;
        int iHashCode = (i2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f2937l;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.m;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f2938n ? 1 : 0)) * 31) + this.f2939o;
    }

    public final String toString() {
        return "IcyHeaders: name=\"" + this.f2937l + "\", genre=\"" + this.f2936k + "\", bitrate=" + this.f2935j + ", metadataInterval=" + this.f2939o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f2935j);
        parcel.writeString(this.f2936k);
        parcel.writeString(this.f2937l);
        parcel.writeString(this.m);
        int i3 = w.f4543a;
        parcel.writeInt(this.f2938n ? 1 : 0);
        parcel.writeInt(this.f2939o);
    }

    public b(Parcel parcel) {
        this.f2935j = parcel.readInt();
        this.f2936k = parcel.readString();
        this.f2937l = parcel.readString();
        this.m = parcel.readString();
        int i2 = w.f4543a;
        this.f2938n = parcel.readInt() != 0;
        this.f2939o = parcel.readInt();
    }
}
