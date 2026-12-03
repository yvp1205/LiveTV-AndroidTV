package L;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E implements p044r.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1185j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ A.f f1186k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f1187l;
    public final /* synthetic */ I.g m;

    public /* synthetic */ E(A.f fVar, Object obj, I.g gVar, int i2) {
        this.f1185j = i2;
        this.f1186k = fVar;
        this.f1187l = obj;
        this.m = gVar;
    }

    @Override // p044r.c
    public final void accept(Object obj) {
        switch (this.f1185j) {
            case 0:
                C0064u c0064u = (C0064u) this.f1187l;
                A.f fVar = this.f1186k;
                ((I) obj).r(fVar.f4a, fVar.f5b, c0064u, this.m);
                break;
            case 1:
                C0064u c0064u2 = (C0064u) this.f1187l;
                A.f fVar2 = this.f1186k;
                ((I) obj).s(fVar2.f4a, fVar2.f5b, c0064u2, this.m);
                break;
            case 2:
                C0064u c0064u3 = (C0064u) this.f1187l;
                A.f fVar3 = this.f1186k;
                ((I) obj).u(fVar3.f4a, fVar3.f5b, c0064u3, this.m);
                break;
            default:
                ((I) obj).A(this.f1186k.f4a, (C) this.f1187l, this.m);
                break;
        }
    }
}
