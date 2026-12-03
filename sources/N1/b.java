package N1;

import E1.n;
import K0.k;
import K1.AbstractC0038t;
import K1.C0030k;
import K1.H;
import K1.I;
import M1.q;
import M1.r;
import P1.u;
import java.util.ArrayList;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final w1.i f1639j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1640k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f1641l;
    public final k m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final k f1642n;

    public b(k kVar, w1.i iVar, int i2, int i3) {
        this.f1639j = iVar;
        this.f1640k = i2;
        this.f1641l = i3;
        this.m = kVar;
        this.f1642n = kVar;
    }

    @Override // N1.c
    public Object a(d dVar, w1.d dVar2) throws Throwable {
        Object c0030k;
        Object objA;
        H h2;
        O1.c cVar = new O1.c(dVar, this, null);
        w1.i iVar = ((y1.b) dVar2).f5832k;
        E1.h.b(iVar);
        u uVar = new u(iVar, (y1.f) dVar2);
        try {
            n.a(2, cVar);
            c0030k = cVar.g(uVar, uVar);
        } catch (Throwable th) {
            c0030k = new C0030k(th, false);
        }
        x1.a aVar = x1.a.f5656j;
        if (c0030k == aVar || (objA = uVar.A(c0030k)) == AbstractC0038t.f1168d) {
            objA = aVar;
        } else {
            if (objA instanceof C0030k) {
                throw ((C0030k) objA).f1156a;
            }
            I i2 = objA instanceof I ? (I) objA : null;
            if (i2 != null && (h2 = i2.f1119a) != null) {
                objA = h2;
            }
        }
        return objA == aVar ? objA : u1.g.f4924a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(r rVar, w1.d dVar) throws Throwable {
        a aVar;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i2 = aVar.f1638p;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.f1638p = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, (y1.b) dVar);
            }
        } else {
            aVar = new a(this, (y1.b) dVar);
        }
        Object obj = aVar.f1636n;
        int i3 = aVar.f1638p;
        u1.g gVar = u1.g.f4924a;
        if (i3 == 0) {
            p012e1.d.K(obj);
            aVar.m = rVar;
            aVar.f1638p = 1;
            Object objG = this.m.g(rVar, aVar);
            x1.a aVar2 = x1.a.f5656j;
            if (objG != aVar2) {
                objG = gVar;
            }
            if (objG == aVar2) {
                return aVar2;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rVar = aVar.m;
            p012e1.d.K(obj);
        }
        if (((q) rVar).m.p()) {
            return gVar;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    public final String c() {
        String str;
        ArrayList arrayList = new ArrayList(4);
        j jVar = j.f5439j;
        w1.i iVar = this.f1639j;
        if (iVar != jVar) {
            arrayList.add("context=" + iVar);
        }
        int i2 = this.f1640k;
        if (i2 != -3) {
            arrayList.add("capacity=" + i2);
        }
        int i3 = this.f1641l;
        if (i3 != 1) {
            if (i3 == 1) {
                str = "SUSPEND";
            } else if (i3 != 2) {
                str = i3 != 3 ? "null" : "DROP_LATEST";
            } else {
                str = "DROP_OLDEST";
            }
            arrayList.add("onBufferOverflow=".concat(str));
        }
        return getClass().getSimpleName() + '[' + v1.e.Q(arrayList, null, null, null, 62) + ']';
    }

    public final String toString() {
        return "block[" + this.m + "] -> " + c();
    }
}
