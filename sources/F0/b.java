package F0;

import android.os.Parcel;
import android.util.SparseIntArray;
import p010e.e;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f646h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f647i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f648j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f649k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new e(), new e(), new e());
    }

    @Override // F0.a
    public final b a() {
        Parcel parcel = this.f643e;
        int iDataPosition = parcel.dataPosition();
        int i2 = this.f648j;
        if (i2 == this.f644f) {
            i2 = this.f645g;
        }
        return new b(parcel, iDataPosition, i2, this.f646h + "  ", this.f639a, this.f640b, this.f641c);
    }

    @Override // F0.a
    public final boolean e(int i2) {
        while (this.f648j < this.f645g) {
            int i3 = this.f649k;
            if (i3 == i2) {
                return true;
            }
            if (String.valueOf(i3).compareTo(String.valueOf(i2)) > 0) {
                return false;
            }
            int i4 = this.f648j;
            Parcel parcel = this.f643e;
            parcel.setDataPosition(i4);
            int i5 = parcel.readInt();
            this.f649k = parcel.readInt();
            this.f648j += i5;
        }
        return this.f649k == i2;
    }

    @Override // F0.a
    public final void h(int i2) {
        int i3 = this.f647i;
        SparseIntArray sparseIntArray = this.f642d;
        Parcel parcel = this.f643e;
        if (i3 >= 0) {
            int i4 = sparseIntArray.get(i3);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i4);
            parcel.writeInt(iDataPosition - i4);
            parcel.setDataPosition(iDataPosition);
        }
        this.f647i = i2;
        sparseIntArray.put(i2, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i2);
    }

    public b(Parcel parcel, int i2, int i3, String str, e eVar, e eVar2, e eVar3) {
        super(eVar, eVar2, eVar3);
        this.f642d = new SparseIntArray();
        this.f647i = -1;
        this.f649k = -1;
        this.f643e = parcel;
        this.f644f = i2;
        this.f645g = i3;
        this.f648j = i2;
        this.f646h = str;
    }
}
