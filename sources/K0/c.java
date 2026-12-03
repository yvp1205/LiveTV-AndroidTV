package K0;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H0.b f1085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f1086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f1087c;

    public c(H0.b bVar, b bVar2, b bVar3) {
        int i2 = bVar.f871b;
        this.f1085a = bVar;
        this.f1086b = bVar2;
        this.f1087c = bVar3;
        int i3 = bVar.f872c;
        int i4 = bVar.f870a;
        if (i3 - i4 == 0 && bVar.f873d - i2 == 0) {
            throw new IllegalArgumentException("Bounds must be non zero");
        }
        if (i4 != 0 && i2 != 0) {
            throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!c.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        E1.h.c(obj, "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        c cVar = (c) obj;
        return E1.h.a(this.f1085a, cVar.f1085a) && E1.h.a(this.f1086b, cVar.f1086b) && E1.h.a(this.f1087c, cVar.f1087c);
    }

    public final int hashCode() {
        return this.f1087c.hashCode() + ((this.f1086b.hashCode() + (this.f1085a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return c.class.getSimpleName() + " { " + this.f1085a + ", type=" + this.f1086b + ", state=" + this.f1087c + " }";
    }
}
