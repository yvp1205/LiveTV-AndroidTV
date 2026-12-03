package H;

import S0.Z;
import p052v.Q;

/* JADX INFO: renamed from: H.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0010f implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f748j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f749k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f750l;
    public final /* synthetic */ Object m;

    public /* synthetic */ RunnableC0010f(Object obj, Object obj2, Object obj3, int i2) {
        this.f748j = i2;
        this.f749k = obj;
        this.f750l = obj2;
        this.m = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f748j) {
            case 0:
                C0011g c0011g = (C0011g) this.f749k;
                String str = (String) this.f750l;
                InterfaceC0009e interfaceC0009e = (InterfaceC0009e) this.m;
                t tVar = (t) c0011g.f753l.f606k;
                v vVar = tVar.f829d;
                tVar.f828c = str;
                M mA = interfaceC0009e.A();
                if (mA != null) {
                    vVar.m.f814r.f664l.put(Integer.valueOf(interfaceC0009e.h()), mA);
                    vVar.f840E = true;
                }
                vVar.k();
                break;
            default:
                Q q2 = (Q) this.f749k;
                S0.F f2 = (S0.F) this.f750l;
                L.C c2 = (L.C) this.m;
                w.c cVar = q2.f5082c;
                Z zF = f2.f();
                E.l lVar = cVar.f5322d;
                p037o.J j2 = cVar.f5325g;
                j2.getClass();
                lVar.getClass();
                lVar.f523b = S0.I.j(zF);
                if (!zF.isEmpty()) {
                    lVar.f526e = (L.C) zF.get(0);
                    c2.getClass();
                    lVar.f527f = c2;
                }
                if (((L.C) lVar.f525d) == null) {
                    lVar.f525d = E.l.b(j2, (S0.I) lVar.f523b, (L.C) lVar.f526e, (p037o.M) lVar.f522a);
                }
                lVar.e(((p052v.D) j2).l());
                break;
        }
    }
}
