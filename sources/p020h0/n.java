package p020h0;

import B.v;
import S0.I;
import S0.Z;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Objects;
import p000a.a;
import p037o.C0146y;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class n extends i {
    public static final Parcelable.Creator<n> CREATOR = new v(18);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2991k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final I f2992l;

    public n(String str, String str2, Z z2) {
        super(str);
        k.c(!z2.isEmpty());
        this.f2991k = str2;
        I iJ = I.j(z2);
        this.f2992l = iJ;
    }

    public static ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    @Override // p037o.A
    public final void c(C0146y c0146y) {
        byte b2;
        String str = this.f2981j;
        str.getClass();
        switch (str) {
            case "TAL":
                b2 = 0;
                break;
            case "TCM":
                b2 = 1;
                break;
            case "TDA":
                b2 = 2;
                break;
            case "TP1":
                b2 = 3;
                break;
            case "TP2":
                b2 = 4;
                break;
            case "TP3":
                b2 = 5;
                break;
            case "TRK":
                b2 = 6;
                break;
            case "TT2":
                b2 = 7;
                break;
            case "TXT":
                b2 = 8;
                break;
            case "TYE":
                b2 = 9;
                break;
            case "TALB":
                b2 = 10;
                break;
            case "TCOM":
                b2 = 11;
                break;
            case "TCON":
                b2 = 12;
                break;
            case "TDAT":
                b2 = 13;
                break;
            case "TDRC":
                b2 = 14;
                break;
            case "TDRL":
                b2 = 15;
                break;
            case "TEXT":
                b2 = 16;
                break;
            case "TIT2":
                b2 = 17;
                break;
            case "TPE1":
                b2 = 18;
                break;
            case "TPE2":
                b2 = 19;
                break;
            case "TPE3":
                b2 = 20;
                break;
            case "TRCK":
                b2 = 21;
                break;
            case "TYER":
                b2 = 22;
                break;
            default:
                b2 = -1;
                break;
        }
        I i2 = this.f2992l;
        try {
            switch (b2) {
                case 0:
                case 10:
                    c0146y.f4181c = (CharSequence) i2.get(0);
                    break;
                case 1:
                case 11:
                    c0146y.f4196s = (CharSequence) i2.get(0);
                    break;
                case 2:
                case 13:
                    String str2 = (String) i2.get(0);
                    int i3 = Integer.parseInt(str2.substring(2, 4));
                    int i4 = Integer.parseInt(str2.substring(0, 2));
                    c0146y.m = Integer.valueOf(i3);
                    c0146y.f4191n = Integer.valueOf(i4);
                    break;
                case 3:
                case 18:
                    c0146y.f4180b = (CharSequence) i2.get(0);
                    break;
                case 4:
                case 19:
                    c0146y.f4182d = (CharSequence) i2.get(0);
                    break;
                case 5:
                case 20:
                    c0146y.f4197t = (CharSequence) i2.get(0);
                    break;
                case 6:
                case 21:
                    String str3 = (String) i2.get(0);
                    int i5 = w.f4543a;
                    String[] strArrSplit = str3.split("/", -1);
                    int i6 = Integer.parseInt(strArrSplit[0]);
                    Integer numValueOf = strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null;
                    c0146y.f4186h = Integer.valueOf(i6);
                    c0146y.f4187i = numValueOf;
                    break;
                case 7:
                case 17:
                    c0146y.f4179a = (CharSequence) i2.get(0);
                    break;
                case 8:
                case 16:
                    c0146y.f4195r = (CharSequence) i2.get(0);
                    break;
                case 9:
                case 22:
                    c0146y.f4190l = Integer.valueOf(Integer.parseInt((String) i2.get(0)));
                    break;
                case 12:
                    Integer numW = a.W((String) i2.get(0));
                    if (numW != null) {
                        String strA = j.a(numW.intValue());
                        if (strA != null) {
                            c0146y.f4200w = strA;
                        }
                    } else {
                        c0146y.f4200w = (CharSequence) i2.get(0);
                    }
                    break;
                case 14:
                    ArrayList arrayListD = d((String) i2.get(0));
                    int size = arrayListD.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                c0146y.f4191n = (Integer) arrayListD.get(2);
                            }
                        }
                        c0146y.m = (Integer) arrayListD.get(1);
                    }
                    c0146y.f4190l = (Integer) arrayListD.get(0);
                    break;
                case 15:
                    ArrayList arrayListD2 = d((String) i2.get(0));
                    int size2 = arrayListD2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                c0146y.f4194q = (Integer) arrayListD2.get(2);
                            }
                        }
                        c0146y.f4193p = (Integer) arrayListD2.get(1);
                    }
                    c0146y.f4192o = (Integer) arrayListD2.get(0);
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n.class == obj.getClass()) {
            n nVar = (n) obj;
            String str = nVar.f2981j;
            int i2 = w.f4543a;
            if (Objects.equals(this.f2981j, str) && Objects.equals(this.f2991k, nVar.f2991k) && this.f2992l.equals(nVar.f2992l)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f2981j.hashCode() + 527) * 31;
        String str = this.f2991k;
        return this.f2992l.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // p020h0.i
    public final String toString() {
        return this.f2981j + ": description=" + this.f2991k + ": values=" + this.f2992l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2981j);
        parcel.writeString(this.f2991k);
        parcel.writeStringArray((String[]) this.f2992l.toArray(new String[0]));
    }
}
