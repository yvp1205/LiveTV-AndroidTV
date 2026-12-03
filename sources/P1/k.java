package P1;

import K1.AbstractC0038t;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k extends E1.c implements D1.a, H1.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f1895p;

    public k(l lVar) {
        super(lVar, AbstractC0038t.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", true);
        this.f1895p = false;
    }

    @Override // D1.a
    public final Object c() {
        return this.f615k.getClass().getSimpleName();
    }

    public final H1.a d() {
        if (this.f1895p) {
            return this;
        }
        H1.a aVar = this.f614j;
        if (aVar != null) {
            return aVar;
        }
        E1.l.f627a.getClass();
        this.f614j = this;
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            return a().equals(kVar.a()) && this.m.equals(kVar.m) && this.f617n.equals(kVar.f617n) && this.f615k.equals(kVar.f615k);
        }
        if (obj instanceof k) {
            return obj.equals(d());
        }
        return false;
    }

    public final int hashCode() {
        return this.f617n.hashCode() + ((this.m.hashCode() + (a().hashCode() * 31)) * 31);
    }

    public final String toString() {
        H1.a aVarD = d();
        if (aVarD != this) {
            return aVarD.toString();
        }
        return "property " + this.m + " (Kotlin reflection is not available)";
    }
}
