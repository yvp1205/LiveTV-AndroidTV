package p052v;

import A.e;
import A.f;
import L.A;
import L.AbstractC0045a;
import L.C0065v;
import L.C0068y;
import L.D;
import L.H;
import L.f0;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p037o.O;
import p044r.s;
import p044r.w;
import p048t.z;
import w.c;
import w.j;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f5121a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J f5125e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f5128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s f5129i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5131k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public z f5132l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f0 f5130j = new f0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IdentityHashMap f5123c = new IdentityHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f5124d = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5122b = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f5126f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashSet f5127g = new HashSet();

    public a0(J j2, c cVar, s sVar, j jVar) {
        this.f5121a = jVar;
        this.f5125e = j2;
        this.f5128h = cVar;
        this.f5129i = sVar;
    }

    public final O a(int i2, ArrayList arrayList, f0 f0Var) {
        if (!arrayList.isEmpty()) {
            this.f5130j = f0Var;
            for (int i3 = i2; i3 < arrayList.size() + i2; i3++) {
                Z z2 = (Z) arrayList.get(i3 - i2);
                ArrayList arrayList2 = this.f5122b;
                if (i3 > 0) {
                    Z z3 = (Z) arrayList2.get(i3 - 1);
                    z2.f5116d = z3.f5113a.f1453x.f1431b.o() + z3.f5116d;
                    z2.f5117e = false;
                    z2.f5115c.clear();
                } else {
                    z2.f5116d = 0;
                    z2.f5117e = false;
                    z2.f5115c.clear();
                }
                int iO = z2.f5113a.f1453x.f1431b.o();
                for (int i4 = i3; i4 < arrayList2.size(); i4++) {
                    ((Z) arrayList2.get(i4)).f5116d += iO;
                }
                arrayList2.add(i3, z2);
                this.f5124d.put(z2.f5114b, z2);
                if (this.f5131k) {
                    e(z2);
                    if (this.f5123c.isEmpty()) {
                        this.f5127g.add(z2);
                    } else {
                        Y y2 = (Y) this.f5126f.get(z2);
                        if (y2 != null) {
                            y2.f5110a.d(y2.f5111b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final O b() {
        ArrayList arrayList = this.f5122b;
        if (arrayList.isEmpty()) {
            return O.f3992a;
        }
        int iO = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Z z2 = (Z) arrayList.get(i2);
            z2.f5116d = iO;
            iO += z2.f5113a.f1453x.f1431b.o();
        }
        return new f0(arrayList, this.f5130j);
    }

    public final void c() {
        Iterator it = this.f5127g.iterator();
        while (it.hasNext()) {
            Z z2 = (Z) it.next();
            if (z2.f5115c.isEmpty()) {
                Y y2 = (Y) this.f5126f.get(z2);
                if (y2 != null) {
                    y2.f5110a.d(y2.f5111b);
                }
                it.remove();
            }
        }
    }

    public final void d(Z z2) {
        if (z2.f5117e && z2.f5115c.isEmpty()) {
            Y y2 = (Y) this.f5126f.remove(z2);
            y2.getClass();
            X x2 = y2.f5112c;
            AbstractC0045a abstractC0045a = y2.f5110a;
            abstractC0045a.r(y2.f5111b);
            abstractC0045a.u(x2);
            abstractC0045a.t(x2);
            this.f5127g.remove(z2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [L.D, v.T] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void e(Z z2) {
        C0068y c0068y = z2.f5113a;
        ?? r2 = new D() { // from class: v.T
            @Override // L.D
            public final void a(AbstractC0045a abstractC0045a, O o2) {
                s sVar = this.f5095a.f5125e.f5038r;
                sVar.d(2);
                sVar.e(22);
            }
        };
        X x2 = new X(this, z2);
        this.f5126f.put(z2, new Y(c0068y, r2, x2));
        int i2 = w.f4543a;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        Handler handler = new Handler(looperMyLooper, null);
        c0068y.getClass();
        f fVar = c0068y.f1312l;
        fVar.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = fVar.f6c;
        H h2 = new H();
        h2.f1195a = handler;
        h2.f1196b = x2;
        copyOnWriteArrayList.add(h2);
        Looper looperMyLooper2 = Looper.myLooper();
        if (looperMyLooper2 == null) {
            looperMyLooper2 = Looper.getMainLooper();
        }
        new Handler(looperMyLooper2, null);
        f fVar2 = c0068y.m;
        fVar2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = fVar2.f6c;
        e eVar = new e();
        eVar.f3a = x2;
        copyOnWriteArrayList2.add(eVar);
        c0068y.n(r2, this.f5132l, this.f5121a);
    }

    public final void f(A a2) {
        IdentityHashMap identityHashMap = this.f5123c;
        Z z2 = (Z) identityHashMap.remove(a2);
        z2.getClass();
        z2.f5113a.q(a2);
        z2.f5115c.remove(((C0065v) a2).f1438j);
        if (!identityHashMap.isEmpty()) {
            c();
        }
        d(z2);
    }

    public final void g(int i2, int i3) {
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            ArrayList arrayList = this.f5122b;
            Z z2 = (Z) arrayList.remove(i4);
            this.f5124d.remove(z2.f5114b);
            int i5 = -z2.f5113a.f1453x.f1431b.o();
            for (int i6 = i4; i6 < arrayList.size(); i6++) {
                ((Z) arrayList.get(i6)).f5116d += i5;
            }
            z2.f5117e = true;
            if (this.f5131k) {
                d(z2);
            }
        }
    }
}
