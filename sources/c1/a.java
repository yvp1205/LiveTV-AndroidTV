package c1;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2824c;

    public a(String str, String str2) {
        this.f2822a = str;
        this.f2823b = null;
        this.f2824c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f2822a.equals(aVar.f2822a)) {
            return this.f2824c.equals(aVar.f2824c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2824c.hashCode() + (this.f2822a.hashCode() * 31);
    }

    public final String toString() {
        return "DartEntrypoint( bundle path: " + this.f2822a + ", function: " + this.f2824c + " )";
    }

    public a(String str, String str2, String str3) {
        this.f2822a = str;
        this.f2823b = str2;
        this.f2824c = str3;
    }
}
