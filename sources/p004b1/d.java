package p004b1;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2792c;

    public d(int i2, String str, String str2) {
        this(str, str2, "io.flutter.embedding.android.", false);
    }

    public d(String str, String str2) {
        this(str, str2, "io.flutter.embedding.android.", true);
    }

    public d(String str, String str2, String str3, boolean z2) {
        this.f2790a = str;
        this.f2791b = str3.concat(str2);
        this.f2792c = z2;
    }
}
