package L;

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;
import p037o.C0144w;

/* JADX INFO: renamed from: L.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0045a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f1310j = new ArrayList(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashSet f1311k = new HashSet(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final A.f f1312l;
    public final A.f m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Looper f1313n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p037o.O f1314o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public w.j f1315p;

    public AbstractC0045a() {
        int i2 = 0;
        C c2 = null;
        this.f1312l = new A.f(new CopyOnWriteArrayList(), i2, c2);
        this.m = new A.f(new CopyOnWriteArrayList(), i2, c2);
    }

    public final A.f a(C c2) {
        return new A.f(this.f1312l.f6c, 0, c2);
    }

    public abstract A b(C c2, P.e eVar, long j2);

    public final void d(D d2) {
        HashSet hashSet = this.f1311k;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(d2);
        if (zIsEmpty || !hashSet.isEmpty()) {
            return;
        }
        e();
    }

    public final void f(D d2) {
        this.f1313n.getClass();
        HashSet hashSet = this.f1311k;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(d2);
        if (zIsEmpty) {
            g();
        }
    }

    public p037o.O h() {
        return null;
    }

    public abstract C0144w i();

    public boolean j() {
        return true;
    }

    public abstract void k();

    public final void n(D d2, p048t.z zVar, w.j jVar) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f1313n;
        p044r.k.c(looper == null || looper == looperMyLooper);
        this.f1315p = jVar;
        p037o.O o2 = this.f1314o;
        this.f1310j.add(d2);
        if (this.f1313n == null) {
            this.f1313n = looperMyLooper;
            this.f1311k.add(d2);
            o(zVar);
        } else if (o2 != null) {
            f(d2);
            d2.a(this, o2);
        }
    }

    public abstract void o(p048t.z zVar);

    public final void p(p037o.O o2) {
        this.f1314o = o2;
        ArrayList arrayList = this.f1310j;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((D) obj).a(this, o2);
        }
    }

    public abstract void q(A a2);

    public final void r(D d2) {
        ArrayList arrayList = this.f1310j;
        arrayList.remove(d2);
        if (!arrayList.isEmpty()) {
            d(d2);
            return;
        }
        this.f1313n = null;
        this.f1314o = null;
        this.f1315p = null;
        this.f1311k.clear();
        s();
    }

    public abstract void s();

    public final void t(A.g gVar) {
        CopyOnWriteArrayList<A.e> copyOnWriteArrayList = this.m.f6c;
        for (A.e eVar : copyOnWriteArrayList) {
            if (eVar.f3a == gVar) {
                copyOnWriteArrayList.remove(eVar);
            }
        }
    }

    public final void u(I i2) {
        CopyOnWriteArrayList<H> copyOnWriteArrayList = this.f1312l.f6c;
        for (H h2 : copyOnWriteArrayList) {
            if (h2.f1196b == i2) {
                copyOnWriteArrayList.remove(h2);
            }
        }
    }

    public abstract void v(C0144w c0144w);

    public void e() {
    }

    public void g() {
    }
}
