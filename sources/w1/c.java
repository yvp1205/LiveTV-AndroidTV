package w1;

import D1.p;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements i, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f5436j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g f5437k;

    public c(g gVar, i iVar) {
        E1.h.e(iVar, "left");
        this.f5436j = iVar;
        this.f5437k = gVar;
    }

    @Override // w1.i
    public final Object c(Object obj, p pVar) {
        return pVar.g(this.f5436j.c(obj, pVar), this.f5437k);
    }

    @Override // w1.i
    public final g d(h hVar) {
        E1.h.e(hVar, "key");
        c cVar = this;
        while (true) {
            g gVarD = cVar.f5437k.d(hVar);
            if (gVarD != null) {
                return gVarD;
            }
            i iVar = cVar.f5436j;
            if (!(iVar instanceof c)) {
                return iVar.d(hVar);
            }
            cVar = (c) iVar;
        }
    }

    @Override // w1.i
    public final i e(h hVar) {
        E1.h.e(hVar, "key");
        g gVar = this.f5437k;
        g gVarD = gVar.d(hVar);
        i iVar = this.f5436j;
        if (gVarD != null) {
            return iVar;
        }
        i iVarE = iVar.e(hVar);
        if (iVarE == iVar) {
            return this;
        }
        return iVarE == j.f5439j ? gVar : new c(gVar, iVarE);
    }

    public final boolean equals(Object obj) {
        boolean zA;
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            cVar.getClass();
            int i2 = 2;
            c cVar2 = cVar;
            int i3 = 2;
            while (true) {
                i iVar = cVar2.f5436j;
                cVar2 = iVar instanceof c ? (c) iVar : null;
                if (cVar2 == null) {
                    break;
                }
                i3++;
            }
            c cVar3 = this;
            while (true) {
                i iVar2 = cVar3.f5436j;
                cVar3 = iVar2 instanceof c ? (c) iVar2 : null;
                if (cVar3 == null) {
                    break;
                }
                i2++;
            }
            if (i3 == i2) {
                c cVar4 = this;
                while (true) {
                    g gVar = cVar4.f5437k;
                    if (!E1.h.a(cVar.d(gVar.getKey()), gVar)) {
                        zA = false;
                        break;
                    }
                    i iVar3 = cVar4.f5436j;
                    if (!(iVar3 instanceof c)) {
                        E1.h.c(iVar3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                        g gVar2 = (g) iVar3;
                        zA = E1.h.a(cVar.d(gVar2.getKey()), gVar2);
                        break;
                    }
                    cVar4 = (c) iVar3;
                }
                if (zA) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f5437k.hashCode() + this.f5436j.hashCode();
    }

    @Override // w1.i
    public final /* bridge */ i i(i iVar) {
        return p012e1.d.v(this, iVar);
    }

    public final String toString() {
        return "[" + ((String) c("", new b(0))) + ']';
    }
}
