package B;

import S0.I;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f234a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f234a) {
            case 0:
                return new x(parcel);
            case 1:
                return new w(parcel);
            case 2:
                return new ParcelImpl(parcel);
            case 3:
                String string = parcel.readString();
                string.getClass();
                return new p008d0.a(string, parcel.readInt());
            case 4:
                return new p011e0.a(parcel);
            case 5:
                return new p014f0.a(parcel);
            case 6:
                return new p014f0.b(parcel);
            case 7:
                return new p017g0.b(parcel);
            case 8:
                return new p017g0.c(parcel);
            case 9:
                return new p020h0.a(parcel);
            case 10:
                return new p020h0.b(parcel);
            case 11:
                return new p020h0.c(parcel);
            case 12:
                return new p020h0.d(parcel);
            case 13:
                return new p020h0.e(parcel);
            case 14:
                return new p020h0.f(parcel);
            case 15:
                return new p020h0.k(parcel);
            case 16:
                return new p020h0.l(parcel);
            case 17:
                return new p020h0.m(parcel);
            case 18:
                String string2 = parcel.readString();
                string2.getClass();
                String string3 = parcel.readString();
                String[] strArrCreateStringArray = parcel.createStringArray();
                strArrCreateStringArray.getClass();
                return new p020h0.n(string2, string3, I.k(strArrCreateStringArray));
            case 19:
                return new p020h0.o(parcel);
            case 20:
                return new p023i0.a(parcel);
            case 21:
                ArrayList arrayList = new ArrayList();
                parcel.readList(arrayList, p023i0.b.class.getClassLoader());
                return new p023i0.c(arrayList);
            case 22:
                return new p023i0.b(parcel.readInt(), parcel.readLong(), parcel.readLong());
            case 23:
                return new p023i0.d(parcel);
            case 24:
                return new j0.a(parcel);
            case 25:
                return new j0.e(parcel);
            case 26:
                return new j0.f();
            case 27:
                return new j0.i(parcel);
            case 28:
                return new j0.j(parcel.readLong(), parcel.readLong());
            default:
                return new p027k0.a(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.f234a) {
            case 0:
                return new x[i2];
            case 1:
                return new w[i2];
            case 2:
                return new ParcelImpl[i2];
            case 3:
                return new p008d0.a[i2];
            case 4:
                return new p011e0.a[i2];
            case 5:
                return new p014f0.a[i2];
            case 6:
                return new p014f0.b[i2];
            case 7:
                return new p017g0.b[i2];
            case 8:
                return new p017g0.c[i2];
            case 9:
                return new p020h0.a[i2];
            case 10:
                return new p020h0.b[i2];
            case 11:
                return new p020h0.c[i2];
            case 12:
                return new p020h0.d[i2];
            case 13:
                return new p020h0.e[i2];
            case 14:
                return new p020h0.f[i2];
            case 15:
                return new p020h0.k[i2];
            case 16:
                return new p020h0.l[i2];
            case 17:
                return new p020h0.m[i2];
            case 18:
                return new p020h0.n[i2];
            case 19:
                return new p020h0.o[i2];
            case 20:
                return new p023i0.a[i2];
            case 21:
                return new p023i0.c[i2];
            case 22:
                return new p023i0.b[i2];
            case 23:
                return new p023i0.d[i2];
            case 24:
                return new j0.a[i2];
            case 25:
                return new j0.e[i2];
            case 26:
                return new j0.f[i2];
            case 27:
                return new j0.i[i2];
            case 28:
                return new j0.j[i2];
            default:
                return new p027k0.a[i2];
        }
    }
}
