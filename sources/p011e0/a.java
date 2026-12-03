package p011e0;

import B.v;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import p037o.A;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class a implements A {
    public static final Parcelable.Creator<a> CREATOR;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C0136n f2879p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C0136n f2880q;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f2881j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2882k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f2883l;
    public final long m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final byte[] f2884n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2885o;

    static {
        C0135m c0135m = new C0135m();
        c0135m.m = C.m("application/id3");
        f2879p = new C0136n(c0135m);
        C0135m c0135m2 = new C0135m();
        c0135m2.m = C.m("application/x-scte35");
        f2880q = new C0136n(c0135m2);
        CREATOR = new v(4);
    }

    public a(String str, String str2, long j2, long j3, byte[] bArr) {
        this.f2881j = str;
        this.f2882k = str2;
        this.f2883l = j2;
        this.m = j3;
        this.f2884n = bArr;
    }

    @Override // p037o.A
    public final C0136n a() {
        String str = this.f2881j;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f2880q;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f2879p;
            default:
                return null;
        }
    }

    @Override // p037o.A
    public final byte[] b() {
        if (a() != null) {
            return this.f2884n;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f2883l == aVar.f2883l && this.m == aVar.m) {
                String str = aVar.f2881j;
                int i2 = w.f4543a;
                if (Objects.equals(this.f2881j, str) && Objects.equals(this.f2882k, aVar.f2882k) && Arrays.equals(this.f2884n, aVar.f2884n)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f2885o == 0) {
            String str = this.f2881j;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f2882k;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j2 = this.f2883l;
            int i2 = (iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.m;
            this.f2885o = Arrays.hashCode(this.f2884n) + ((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31);
        }
        return this.f2885o;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.f2881j + ", id=" + this.m + ", durationMs=" + this.f2883l + ", value=" + this.f2882k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f2881j);
        parcel.writeString(this.f2882k);
        parcel.writeLong(this.f2883l);
        parcel.writeLong(this.m);
        parcel.writeByteArray(this.f2884n);
    }

    public a(Parcel parcel) {
        String string = parcel.readString();
        int i2 = w.f4543a;
        this.f2881j = string;
        this.f2882k = parcel.readString();
        this.f2883l = parcel.readLong();
        this.m = parcel.readLong();
        this.f2884n = parcel.createByteArray();
    }
}
