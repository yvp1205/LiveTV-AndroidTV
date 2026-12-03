package j0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e extends b {
    public static final Parcelable.Creator<e> CREATOR = new v(25);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f3398j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f3399k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f3400l;
    public final boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f3401n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f3402o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f3403p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final List f3404q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f3405r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f3406s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f3407t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f3408u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f3409v;

    public e(long j2, boolean z2, boolean z3, boolean z4, boolean z5, long j3, long j4, List list, boolean z6, long j5, int i2, int i3, int i4) {
        this.f3398j = j2;
        this.f3399k = z2;
        this.f3400l = z3;
        this.m = z4;
        this.f3401n = z5;
        this.f3402o = j3;
        this.f3403p = j4;
        this.f3404q = Collections.unmodifiableList(list);
        this.f3405r = z6;
        this.f3406s = j5;
        this.f3407t = i2;
        this.f3408u = i3;
        this.f3409v = i4;
    }

    @Override // j0.b
    public final String toString() {
        return "SCTE-35 SpliceInsertCommand { programSplicePts=" + this.f3402o + ", programSplicePlaybackPositionUs= " + this.f3403p + " }";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.f3398j);
        parcel.writeByte(this.f3399k ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3400l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.m ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3401n ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f3402o);
        parcel.writeLong(this.f3403p);
        List list = this.f3404q;
        int size = list.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            d dVar = (d) list.get(i3);
            parcel.writeInt(dVar.f3395a);
            parcel.writeLong(dVar.f3396b);
            parcel.writeLong(dVar.f3397c);
        }
        parcel.writeByte(this.f3405r ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f3406s);
        parcel.writeInt(this.f3407t);
        parcel.writeInt(this.f3408u);
        parcel.writeInt(this.f3409v);
    }

    public e(Parcel parcel) {
        this.f3398j = parcel.readLong();
        this.f3399k = parcel.readByte() == 1;
        this.f3400l = parcel.readByte() == 1;
        this.m = parcel.readByte() == 1;
        this.f3401n = parcel.readByte() == 1;
        this.f3402o = parcel.readLong();
        this.f3403p = parcel.readLong();
        int i2 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(new d(parcel.readInt(), parcel.readLong(), parcel.readLong()));
        }
        this.f3404q = Collections.unmodifiableList(arrayList);
        this.f3405r = parcel.readByte() == 1;
        this.f3406s = parcel.readLong();
        this.f3407t = parcel.readInt();
        this.f3408u = parcel.readInt();
        this.f3409v = parcel.readInt();
    }
}
