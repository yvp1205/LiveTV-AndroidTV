package M1;

import K1.C0024e;
import K1.C0036q;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f1584a = new i();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(r rVar, K0.j jVar, y1.b bVar) throws Throwable {
        o oVar;
        if (bVar instanceof o) {
            oVar = (o) bVar;
            int i2 = oVar.f1589o;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oVar.f1589o = i2 - Integer.MIN_VALUE;
            } else {
                oVar = new o(bVar);
            }
        } else {
            oVar = new o(bVar);
        }
        Object obj = oVar.f1588n;
        int i3 = oVar.f1589o;
        try {
            if (i3 == 0) {
                p012e1.d.K(obj);
                w1.i iVar = oVar.f5832k;
                E1.h.b(iVar);
                if (iVar.d(C0036q.f1164k) != rVar) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                }
                oVar.m = jVar;
                oVar.f1589o = 1;
                C0024e c0024e = new C0024e(p012e1.d.p(oVar), 1);
                c0024e.o();
                ((q) rVar).L(new p(c0024e));
                Object objN = c0024e.n();
                x1.a aVar = x1.a.f5656j;
                if (objN == aVar) {
                    return aVar;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jVar = oVar.m;
                p012e1.d.K(obj);
            }
            jVar.c();
            return u1.g.f4924a;
        } catch (Throwable th) {
            jVar.c();
            throw th;
        }
    }
}
