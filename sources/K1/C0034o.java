package K1;

/* JADX INFO: renamed from: K1.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0034o implements w1.h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final E1.i f1160j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final w1.h f1161k;

    /* JADX WARN: Multi-variable type inference failed */
    public C0034o(w1.h hVar, D1.l lVar) {
        E1.h.e(hVar, "baseKey");
        this.f1160j = (E1.i) lVar;
        this.f1161k = hVar instanceof C0034o ? ((C0034o) hVar).f1161k : hVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [D1.l, E1.i] */
    public final w1.g a(AbstractC0035p abstractC0035p) {
        return (w1.g) this.f1160j.b(abstractC0035p);
    }
}
