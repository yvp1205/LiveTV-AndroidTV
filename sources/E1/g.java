package E1;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends c implements f, H1.a, u1.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f621p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f622q;

    public g(int i2, Object obj, Class cls, String str, String str2, int i3) {
        super(obj, cls, str, str2, (i3 & 1) == 1);
        this.f621p = i2;
        this.f622q = 0;
    }

    public final H1.a d() {
        l.f627a.getClass();
        return this;
    }

    @Override // E1.f
    public final int e() {
        return this.f621p;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            return this.m.equals(gVar.m) && this.f617n.equals(gVar.f617n) && this.f622q == gVar.f622q && this.f621p == gVar.f621p && this.f615k.equals(gVar.f615k) && a().equals(gVar.a());
        }
        if (!(obj instanceof g)) {
            return false;
        }
        H1.a aVar = this.f614j;
        if (aVar == null) {
            d();
            this.f614j = this;
            aVar = this;
        }
        return obj.equals(aVar);
    }

    public final int hashCode() {
        a();
        return this.f617n.hashCode() + ((this.m.hashCode() + (a().hashCode() * 31)) * 31);
    }

    public final String toString() {
        H1.a aVar = this.f614j;
        if (aVar == null) {
            d();
            this.f614j = this;
            aVar = this;
        }
        if (aVar != this) {
            return aVar.toString();
        }
        String str = this.m;
        if ("<init>".equals(str)) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + str + " (Kotlin reflection is not available)";
    }
}
