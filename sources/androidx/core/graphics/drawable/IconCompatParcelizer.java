package androidx.core.graphics.drawable;

import F0.a;
import F0.b;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        int i2 = iconCompat.f2679a;
        if (aVar.e(1)) {
            i2 = ((b) aVar).f643e.readInt();
        }
        iconCompat.f2679a = i2;
        byte[] bArr = iconCompat.f2681c;
        if (aVar.e(2)) {
            Parcel parcel = ((b) aVar).f643e;
            int i3 = parcel.readInt();
            if (i3 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i3];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f2681c = bArr;
        iconCompat.f2682d = aVar.f(iconCompat.f2682d, 3);
        int i4 = iconCompat.f2683e;
        if (aVar.e(4)) {
            i4 = ((b) aVar).f643e.readInt();
        }
        iconCompat.f2683e = i4;
        int i5 = iconCompat.f2684f;
        if (aVar.e(5)) {
            i5 = ((b) aVar).f643e.readInt();
        }
        iconCompat.f2684f = i5;
        iconCompat.f2685g = (ColorStateList) aVar.f(iconCompat.f2685g, 6);
        String string = iconCompat.f2687i;
        if (aVar.e(7)) {
            string = ((b) aVar).f643e.readString();
        }
        iconCompat.f2687i = string;
        String string2 = iconCompat.f2688j;
        if (aVar.e(8)) {
            string2 = ((b) aVar).f643e.readString();
        }
        iconCompat.f2688j = string2;
        iconCompat.f2686h = PorterDuff.Mode.valueOf(iconCompat.f2687i);
        switch (iconCompat.f2679a) {
            case -1:
                Parcelable parcelable = iconCompat.f2682d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f2680b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f2682d;
                if (parcelable2 != null) {
                    iconCompat.f2680b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.f2681c;
                iconCompat.f2680b = bArr3;
                iconCompat.f2679a = 3;
                iconCompat.f2683e = 0;
                iconCompat.f2684f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f2681c, Charset.forName("UTF-16"));
                iconCompat.f2680b = str;
                if (iconCompat.f2679a == 2 && iconCompat.f2688j == null) {
                    iconCompat.f2688j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f2680b = iconCompat.f2681c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f2687i = iconCompat.f2686h.name();
        switch (iconCompat.f2679a) {
            case -1:
                iconCompat.f2682d = (Parcelable) iconCompat.f2680b;
                break;
            case 1:
            case 5:
                iconCompat.f2682d = (Parcelable) iconCompat.f2680b;
                break;
            case 2:
                iconCompat.f2681c = ((String) iconCompat.f2680b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f2681c = (byte[]) iconCompat.f2680b;
                break;
            case 4:
            case 6:
                iconCompat.f2681c = iconCompat.f2680b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i2 = iconCompat.f2679a;
        if (-1 != i2) {
            aVar.h(1);
            ((b) aVar).f643e.writeInt(i2);
        }
        byte[] bArr = iconCompat.f2681c;
        if (bArr != null) {
            aVar.h(2);
            Parcel parcel = ((b) aVar).f643e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f2682d;
        if (parcelable != null) {
            aVar.h(3);
            ((b) aVar).f643e.writeParcelable(parcelable, 0);
        }
        int i3 = iconCompat.f2683e;
        if (i3 != 0) {
            aVar.h(4);
            ((b) aVar).f643e.writeInt(i3);
        }
        int i4 = iconCompat.f2684f;
        if (i4 != 0) {
            aVar.h(5);
            ((b) aVar).f643e.writeInt(i4);
        }
        ColorStateList colorStateList = iconCompat.f2685g;
        if (colorStateList != null) {
            aVar.h(6);
            ((b) aVar).f643e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f2687i;
        if (str != null) {
            aVar.h(7);
            ((b) aVar).f643e.writeString(str);
        }
        String str2 = iconCompat.f2688j;
        if (str2 != null) {
            aVar.h(8);
            ((b) aVar).f643e.writeString(str2);
        }
    }
}
