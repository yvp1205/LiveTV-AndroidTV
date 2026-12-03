package p020h0;

import p037o.A;

/* JADX INFO: loaded from: classes.dex */
public abstract class i implements A {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f2981j;

    public i(String str) {
        this.f2981j = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.f2981j;
    }
}
