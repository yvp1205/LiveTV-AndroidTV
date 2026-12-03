package j0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i extends b {
    public static final Parcelable.Creator<i> CREATOR = new v(27);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f3423j;

    public i(Parcel parcel) {
        int i2 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(new h(parcel));
        }
        this.f3423j = Collections.unmodifiableList(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        List list = this.f3423j;
        int size = list.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            h hVar = (h) list.get(i3);
            parcel.writeLong(hVar.f3412a);
            parcel.writeByte(hVar.f3413b ? (byte) 1 : (byte) 0);
            parcel.writeByte(hVar.f3414c ? (byte) 1 : (byte) 0);
            parcel.writeByte(hVar.f3415d ? (byte) 1 : (byte) 0);
            List list2 = hVar.f3417f;
            int size2 = list2.size();
            parcel.writeInt(size2);
            for (int i4 = 0; i4 < size2; i4++) {
                g gVar = (g) list2.get(i4);
                parcel.writeInt(gVar.f3410a);
                parcel.writeLong(gVar.f3411b);
            }
            parcel.writeLong(hVar.f3416e);
            parcel.writeByte(hVar.f3418g ? (byte) 1 : (byte) 0);
            parcel.writeLong(hVar.f3419h);
            parcel.writeInt(hVar.f3420i);
            parcel.writeInt(hVar.f3421j);
            parcel.writeInt(hVar.f3422k);
        }
    }

    public i(ArrayList arrayList) {
        this.f3423j = Collections.unmodifiableList(arrayList);
    }
}
