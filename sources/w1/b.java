package w1;

import D1.p;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f5435j;

    public /* synthetic */ b(int i2) {
        this.f5435j = i2;
    }

    @Override // D1.p
    public final Object g(Object obj, Object obj2) {
        c cVar;
        switch (this.f5435j) {
            case 0:
                String str = (String) obj;
                g gVar = (g) obj2;
                E1.h.e(str, "acc");
                if (str.length() == 0) {
                    return gVar.toString();
                }
                return str + ", " + gVar;
            default:
                i iVar = (i) obj;
                g gVar2 = (g) obj2;
                E1.h.e(iVar, "acc");
                i iVarE = iVar.e(gVar2.getKey());
                j jVar = j.f5439j;
                if (iVarE == jVar) {
                    return gVar2;
                }
                e eVar = e.f5438j;
                f fVar = (f) iVarE.d(eVar);
                if (fVar == null) {
                    cVar = new c(gVar2, iVarE);
                } else {
                    i iVarE2 = iVarE.e(eVar);
                    if (iVarE2 == jVar) {
                        return new c(fVar, gVar2);
                    }
                    cVar = new c(fVar, new c(gVar2, iVarE2));
                }
                return cVar;
        }
    }
}
