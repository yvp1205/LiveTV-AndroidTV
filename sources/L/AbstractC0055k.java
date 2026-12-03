package L;

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: L.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0055k extends AbstractC0045a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final HashMap f1400q = new HashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Handler f1401r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p048t.z f1402s;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [L.D, L.h] */
    public final void A(final Object obj, AbstractC0045a abstractC0045a) {
        HashMap map = this.f1400q;
        p044r.k.c(!map.containsKey(obj));
        ?? r2 = new D() { // from class: L.h
            @Override // L.D
            public final void a(AbstractC0045a abstractC0045a2, p037o.O o2) {
                this.f1384a.z(obj, abstractC0045a2, o2);
            }
        };
        C0053i c0053i = new C0053i(this, obj);
        map.put(obj, new C0054j(abstractC0045a, r2, c0053i));
        Handler handler = this.f1401r;
        handler.getClass();
        abstractC0045a.getClass();
        A.f fVar = abstractC0045a.f1312l;
        fVar.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = fVar.f6c;
        H h2 = new H();
        h2.f1195a = handler;
        h2.f1196b = c0053i;
        copyOnWriteArrayList.add(h2);
        this.f1401r.getClass();
        A.f fVar2 = abstractC0045a.m;
        fVar2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = fVar2.f6c;
        A.e eVar = new A.e();
        eVar.f3a = c0053i;
        copyOnWriteArrayList2.add(eVar);
        p048t.z zVar = this.f1402s;
        w.j jVar = this.f1315p;
        p044r.k.h(jVar);
        abstractC0045a.n(r2, zVar, jVar);
        if (this.f1311k.isEmpty()) {
            abstractC0045a.d(r2);
        }
    }

    @Override // L.AbstractC0045a
    public final void e() {
        for (C0054j c0054j : this.f1400q.values()) {
            c0054j.f1395a.d(c0054j.f1396b);
        }
    }

    @Override // L.AbstractC0045a
    public final void g() {
        for (C0054j c0054j : this.f1400q.values()) {
            c0054j.f1395a.f(c0054j.f1396b);
        }
    }

    @Override // L.AbstractC0045a
    public void k() {
        Iterator it = this.f1400q.values().iterator();
        while (it.hasNext()) {
            ((C0054j) it.next()).f1395a.k();
        }
    }

    @Override // L.AbstractC0045a
    public void s() {
        HashMap map = this.f1400q;
        for (C0054j c0054j : map.values()) {
            AbstractC0045a abstractC0045a = c0054j.f1395a;
            C0053i c0053i = c0054j.f1397c;
            abstractC0045a.r(c0054j.f1396b);
            abstractC0045a.u(c0053i);
            abstractC0045a.t(c0053i);
        }
        map.clear();
    }

    public abstract C w(Object obj, C c2);

    public abstract void z(Object obj, AbstractC0045a abstractC0045a, p037o.O o2);

    public long x(long j2, Object obj) {
        return j2;
    }

    public int y(int i2, Object obj) {
        return i2;
    }
}
