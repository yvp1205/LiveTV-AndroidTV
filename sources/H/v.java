package H;

import L.InterfaceC0069z;
import L.b0;
import L.c0;
import L.k0;
import S0.Z;
import S0.e0;
import android.net.Uri;
import android.os.Handler;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import javax.net.SocketFactory;
import p037o.C0136n;
import p037o.P;
import p052v.h0;

/* JADX INFO: loaded from: classes.dex */
public final class v implements L.A {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f836A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f837B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f838C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f839D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f840E;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final P.e f841j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Handler f842k = p044r.w.m(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final A.c f843l;
    public final q m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f844n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f845o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final A.c f846p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final InterfaceC0008d f847q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public InterfaceC0069z f848r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Z f849s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public IOException f850t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public B.y f851u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f852v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f853w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f854x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f855y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f856z;

    public v(P.e eVar, B.k kVar, Uri uri, A.c cVar, String str, SocketFactory socketFactory) {
        this.f841j = eVar;
        this.f847q = kVar;
        this.f846p = cVar;
        A.c cVar2 = new A.c(this, 11);
        this.f843l = cVar2;
        this.m = new q(cVar2, cVar2, str, uri, socketFactory);
        this.f844n = new ArrayList();
        this.f845o = new ArrayList();
        this.f853w = -9223372036854775807L;
        this.f852v = -9223372036854775807L;
        this.f854x = -9223372036854775807L;
    }

    public static void a(v vVar) {
        ArrayList arrayList = vVar.f844n;
        vVar.f855y = true;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            vVar.f855y &= ((u) arrayList.get(i2)).f833d;
        }
    }

    public static void c(v vVar) {
        ArrayList arrayList = vVar.f844n;
        if (vVar.f836A || vVar.f837B) {
            return;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (((u) arrayList.get(i3)).f832c.q() == null) {
                return;
            }
        }
        vVar.f837B = true;
        S0.I iJ = S0.I.j(arrayList);
        S0.r.d("initialCapacity", 4);
        Object[] objArrCopyOf = new Object[4];
        int i4 = 0;
        while (i2 < iJ.size()) {
            b0 b0Var = ((u) iJ.get(i2)).f832c;
            String string = Integer.toString(i2);
            C0136n c0136nQ = b0Var.q();
            c0136nQ.getClass();
            P p2 = new P(string, c0136nQ);
            int i5 = i4 + 1;
            int iE = S0.C.e(objArrCopyOf.length, i5);
            if (iE > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iE);
            }
            objArrCopyOf[i4] = p2;
            i2++;
            i4 = i5;
        }
        vVar.f849s = S0.I.h(i4, objArrCopyOf);
        InterfaceC0069z interfaceC0069z = vVar.f848r;
        interfaceC0069z.getClass();
        interfaceC0069z.a(vVar);
    }

    public static void e(v vVar) {
        ArrayList arrayList = vVar.f845o;
        ArrayList arrayList2 = vVar.f844n;
        vVar.f840E = true;
        q qVar = vVar.m;
        qVar.getClass();
        try {
            qVar.close();
            C c2 = new C(new C.d(qVar));
            qVar.f814r = c2;
            c2.a(qVar.c(qVar.f813q));
            qVar.f816t = null;
            qVar.f822z = false;
            qVar.f819w = null;
        } catch (IOException e2) {
            qVar.f808k.F(new B.y(e2));
        }
        InterfaceC0008d interfaceC0008dN = vVar.f847q.n();
        if (interfaceC0008dN == null) {
            vVar.f851u = new B.y("No fallback data channel factory for TCP retry");
            return;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        ArrayList arrayList4 = new ArrayList(arrayList.size());
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            u uVar = (u) arrayList2.get(i2);
            boolean z2 = uVar.f833d;
            t tVar = uVar.f830a;
            if (z2) {
                arrayList3.add(uVar);
            } else {
                u uVar2 = new u(vVar, tVar.f826a, i2, interfaceC0008dN);
                arrayList3.add(uVar2);
                t tVar2 = uVar2.f830a;
                uVar2.f831b.f(tVar2.f827b, vVar.f843l, 0);
                if (arrayList.contains(tVar)) {
                    arrayList4.add(tVar2);
                }
            }
        }
        S0.I iJ = S0.I.j(arrayList2);
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
        arrayList.clear();
        arrayList.addAll(arrayList4);
        for (int i3 = 0; i3 < iJ.size(); i3++) {
            ((u) iJ.get(i3)).a();
        }
    }

    @Override // L.e0
    public final boolean d() {
        if (this.f855y) {
            return false;
        }
        int i2 = this.m.f820x;
        return i2 == 2 || i2 == 1;
    }

    @Override // L.A
    public final void f(InterfaceC0069z interfaceC0069z, long j2) {
        q qVar = this.m;
        this.f848r = interfaceC0069z;
        try {
            qVar.getClass();
            try {
                qVar.f814r.a(qVar.c(qVar.f813q));
                p pVar = qVar.f812p;
                pVar.h(pVar.e(4, qVar.f816t, e0.f2199p, qVar.f813q));
            } catch (IOException e2) {
                p044r.w.g(qVar.f814r);
                throw e2;
            }
        } catch (IOException e3) {
            this.f850t = e3;
            p044r.w.g(qVar);
        }
    }

    @Override // L.e0
    public final long g() {
        return p();
    }

    @Override // L.A
    public final long h() {
        if (!this.f856z) {
            return -9223372036854775807L;
        }
        this.f856z = false;
        return 0L;
    }

    @Override // L.A
    public final long i(O.t[] tVarArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j2) {
        ArrayList arrayList;
        for (int i2 = 0; i2 < tVarArr.length; i2++) {
            if (c0VarArr[i2] != null && (tVarArr[i2] == null || !zArr[i2])) {
                c0VarArr[i2] = null;
            }
        }
        ArrayList arrayList2 = this.f845o;
        arrayList2.clear();
        int i3 = 0;
        while (true) {
            int length = tVarArr.length;
            arrayList = this.f844n;
            if (i3 >= length) {
                break;
            }
            O.t tVar = tVarArr[i3];
            if (tVar != null) {
                P pL = tVar.l();
                Z z2 = this.f849s;
                z2.getClass();
                int iIndexOf = z2.indexOf(pL);
                u uVar = (u) arrayList.get(iIndexOf);
                uVar.getClass();
                arrayList2.add(uVar.f830a);
                if (this.f849s.contains(pL) && c0VarArr[i3] == null) {
                    c0VarArr[i3] = new E.B(this, iIndexOf);
                    zArr2[i3] = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            u uVar2 = (u) arrayList.get(i4);
            if (!arrayList2.contains(uVar2.f830a)) {
                uVar2.a();
            }
        }
        this.f838C = true;
        if (j2 != 0) {
            this.f852v = j2;
            this.f853w = j2;
            this.f854x = j2;
        }
        k();
        return j2;
    }

    public final boolean j() {
        return this.f853w != -9223372036854775807L;
    }

    public final void k() {
        ArrayList arrayList;
        boolean z2 = true;
        int i2 = 0;
        while (true) {
            arrayList = this.f845o;
            if (i2 >= arrayList.size()) {
                break;
            }
            z2 &= ((t) arrayList.get(i2)).f828c != null;
            i2++;
        }
        if (z2 && this.f838C) {
            q qVar = this.m;
            qVar.f810n.addAll(arrayList);
            qVar.b();
        }
    }

    @Override // L.A
    public final k0 n() {
        p044r.k.g(this.f837B);
        Z z2 = this.f849s;
        z2.getClass();
        return new k0((P[]) z2.toArray(new P[0]));
    }

    @Override // L.e0
    public final boolean o(p052v.M m) {
        return d();
    }

    @Override // L.e0
    public final long p() {
        if (!this.f855y) {
            ArrayList arrayList = this.f844n;
            if (!arrayList.isEmpty()) {
                long j2 = this.f852v;
                if (j2 != -9223372036854775807L) {
                    return j2;
                }
                boolean z2 = true;
                long jMin = Long.MAX_VALUE;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    u uVar = (u) arrayList.get(i2);
                    if (!uVar.f833d) {
                        jMin = Math.min(jMin, uVar.f832c.l());
                        z2 = false;
                    }
                }
                if (z2 || jMin == Long.MIN_VALUE) {
                    return 0L;
                }
                return jMin;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // L.A
    public final void q() throws IOException {
        IOException iOException = this.f850t;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // L.A
    public final long t(long j2) {
        if (p() == 0 && !this.f840E) {
            this.f854x = j2;
            return j2;
        }
        u(j2);
        this.f852v = j2;
        if (j()) {
            q qVar = this.m;
            int i2 = qVar.f820x;
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException();
                }
                this.f853w = j2;
                qVar.d(j2);
                return j2;
            }
        } else {
            ArrayList arrayList = this.f844n;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (!((u) arrayList.get(i3)).f832c.A(j2, false)) {
                    this.f853w = j2;
                    if (this.f855y) {
                        for (int i4 = 0; i4 < this.f844n.size(); i4++) {
                            u uVar = (u) this.f844n.get(i4);
                            p044r.k.g(uVar.f833d);
                            uVar.f833d = false;
                            a(uVar.f835f);
                            uVar.f831b.f(uVar.f830a.f827b, uVar.f835f.f843l, 0);
                        }
                        if (this.f840E) {
                            this.m.e(p044r.w.V(j2));
                        } else {
                            this.m.d(j2);
                        }
                    } else {
                        this.m.d(j2);
                    }
                    for (int i5 = 0; i5 < this.f844n.size(); i5++) {
                        u uVar2 = (u) this.f844n.get(i5);
                        if (!uVar2.f833d) {
                            C0012h c0012h = uVar2.f830a.f827b.f757q;
                            c0012h.getClass();
                            synchronized (c0012h.f766e) {
                                c0012h.f772k = true;
                            }
                            uVar2.f832c.y(false);
                            uVar2.f832c.f1341t = j2;
                        }
                    }
                    break;
                }
            }
        }
        return j2;
    }

    @Override // L.A
    public final void u(long j2) throws Throwable {
        if (j()) {
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f844n;
            if (i2 >= arrayList.size()) {
                return;
            }
            u uVar = (u) arrayList.get(i2);
            if (!uVar.f833d) {
                uVar.f832c.f(j2, true);
            }
            i2++;
        }
    }

    @Override // L.e0
    public final void v(long j2) {
    }

    @Override // L.A
    public final long b(long j2, h0 h0Var) {
        return j2;
    }
}
