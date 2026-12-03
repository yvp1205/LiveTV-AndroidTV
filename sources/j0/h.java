package j0;

import android.os.Parcel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f3416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f3417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3418g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f3419h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3420i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3421j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3422k;

    public h(long j2, boolean z2, boolean z3, boolean z4, ArrayList arrayList, long j3, boolean z5, long j4, int i2, int i3, int i4) {
        this.f3412a = j2;
        this.f3413b = z2;
        this.f3414c = z3;
        this.f3415d = z4;
        this.f3417f = Collections.unmodifiableList(arrayList);
        this.f3416e = j3;
        this.f3418g = z5;
        this.f3419h = j4;
        this.f3420i = i2;
        this.f3421j = i3;
        this.f3422k = i4;
    }

    public h(Parcel parcel) {
        this.f3412a = parcel.readLong();
        this.f3413b = parcel.readByte() == 1;
        this.f3414c = parcel.readByte() == 1;
        this.f3415d = parcel.readByte() == 1;
        int i2 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(new g(parcel.readLong(), parcel.readInt()));
        }
        this.f3417f = Collections.unmodifiableList(arrayList);
        this.f3416e = parcel.readLong();
        this.f3418g = parcel.readByte() == 1;
        this.f3419h = parcel.readLong();
        this.f3420i = parcel.readInt();
        this.f3421j = parcel.readInt();
        this.f3422k = parcel.readInt();
    }
}
