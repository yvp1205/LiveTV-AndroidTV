package p037o;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;
import p000a.a;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class B implements Parcelable {
    public static final Parcelable.Creator<B> CREATOR = new C0131i(2);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final A[] f3943j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f3944k;

    public B(A... aArr) {
        this(-9223372036854775807L, aArr);
    }

    public final B d(A... aArr) {
        if (aArr.length == 0) {
            return this;
        }
        int i2 = w.f4543a;
        A[] aArr2 = this.f3943j;
        Object[] objArrCopyOf = Arrays.copyOf(aArr2, aArr2.length + aArr.length);
        System.arraycopy(aArr, 0, objArrCopyOf, aArr2.length, aArr.length);
        return new B(this.f3944k, (A[]) objArrCopyOf);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final B e(B b2) {
        return b2 == null ? this : d(b2.f3943j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && B.class == obj.getClass()) {
            B b2 = (B) obj;
            if (Arrays.equals(this.f3943j, b2.f3943j) && this.f3944k == b2.f3944k) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return a.G(this.f3944k) + (Arrays.hashCode(this.f3943j) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.f3943j));
        long j2 = this.f3944k;
        if (j2 == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + j2;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        A[] aArr = this.f3943j;
        parcel.writeInt(aArr.length);
        for (A a2 : aArr) {
            parcel.writeParcelable(a2, 0);
        }
        parcel.writeLong(this.f3944k);
    }

    public B(long j2, A... aArr) {
        this.f3944k = j2;
        this.f3943j = aArr;
    }

    public B(List list) {
        this((A[]) list.toArray(new A[0]));
    }

    public B(Parcel parcel) {
        this.f3943j = new A[parcel.readInt()];
        int i2 = 0;
        while (true) {
            A[] aArr = this.f3943j;
            if (i2 < aArr.length) {
                aArr[i2] = (A) parcel.readParcelable(A.class.getClassLoader());
                i2++;
            } else {
                this.f3944k = parcel.readLong();
                return;
            }
        }
    }
}
