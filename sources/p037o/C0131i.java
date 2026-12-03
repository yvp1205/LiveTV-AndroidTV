package p037o;

import android.os.Parcel;
import android.os.Parcelable;
import p046s.a;
import p046s.e;
import p046s.f;

/* JADX INFO: renamed from: o.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0131i implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4069a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f4069a) {
            case 0:
                return new C0133k(parcel);
            case 1:
                return new C0132j(parcel);
            case 2:
                return new B(parcel);
            case 3:
                return new K(parcel);
            case 4:
                return new a(parcel);
            case 5:
                return new e(parcel);
            default:
                return new f(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.f4069a) {
            case 0:
                return new C0133k[i2];
            case 1:
                return new C0132j[i2];
            case 2:
                return new B[i2];
            case 3:
                return new K[i2];
            case 4:
                return new a[i2];
            case 5:
                return new e[i2];
            default:
                return new f[i2];
        }
    }
}
