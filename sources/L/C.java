package L;

/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1184e;

    public C(Object obj) {
        this(obj, -1L);
    }

    public final C a(Object obj) {
        if (this.f1180a.equals(obj)) {
            return this;
        }
        return new C(obj, this.f1181b, this.f1182c, this.f1183d, this.f1184e);
    }

    public final boolean b() {
        return this.f1181b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c2 = (C) obj;
        return this.f1180a.equals(c2.f1180a) && this.f1181b == c2.f1181b && this.f1182c == c2.f1182c && this.f1183d == c2.f1183d && this.f1184e == c2.f1184e;
    }

    public final int hashCode() {
        return ((((((((this.f1180a.hashCode() + 527) * 31) + this.f1181b) * 31) + this.f1182c) * 31) + ((int) this.f1183d)) * 31) + this.f1184e;
    }

    public C(Object obj, long j2) {
        this(obj, -1, -1, j2, -1);
    }

    public C(Object obj, long j2, int i2) {
        this(obj, -1, -1, j2, i2);
    }

    public C(Object obj, int i2, int i3, long j2, int i4) {
        this.f1180a = obj;
        this.f1181b = i2;
        this.f1182c = i3;
        this.f1183d = j2;
        this.f1184e = i4;
    }
}
