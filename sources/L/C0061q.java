package L;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import p037o.C0135m;
import p037o.C0136n;
import p037o.C0139q;
import p037o.C0140s;
import p037o.C0141t;
import p037o.C0142u;
import p037o.C0143v;
import p037o.C0144w;

/* JADX INFO: renamed from: L.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0061q implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0060p f1423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p031l1.n f1424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f1428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f1429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1430h;

    public C0061q(Context context) {
        this(new p031l1.n(context, 4), new T.m());
    }

    public static B d(Class cls, p048t.g gVar) {
        try {
            return (B) cls.getConstructor(p048t.g.class).newInstance(gVar);
        } catch (Exception e2) {
            throw new IllegalStateException(e2);
        }
    }

    @Override // L.B
    public final void a(p028k1.c cVar) {
        C0060p c0060p = this.f1423a;
        c0060p.f1422f = cVar;
        T.m mVar = c0060p.f1417a;
        synchronized (mVar) {
            mVar.f2380l = cVar;
        }
        Iterator it = c0060p.f1419c.values().iterator();
        while (it.hasNext()) {
            ((B) it.next()).a(cVar);
        }
    }

    @Override // L.B
    public final void b(boolean z2) {
        this.f1430h = z2;
        C0060p c0060p = this.f1423a;
        c0060p.f1421e = z2;
        T.m mVar = c0060p.f1417a;
        synchronized (mVar) {
            mVar.f2379k = z2;
        }
        Iterator it = c0060p.f1419c.values().iterator();
        while (it.hasNext()) {
            ((B) it.next()).b(z2);
        }
    }

    @Override // L.B
    public final AbstractC0045a c(C0144w c0144w) {
        C0144w c0144w2;
        List list;
        Uri uri;
        String str;
        long j2;
        c0144w.f4172b.getClass();
        String scheme = c0144w.f4172b.f4165a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        if (Objects.equals(c0144w.f4172b.f4166b, "application/x-image-uri")) {
            long j3 = c0144w.f4172b.f4169e;
            int i2 = p044r.w.f4543a;
            throw null;
        }
        C0141t c0141t = c0144w.f4172b;
        int iD = p044r.w.D(c0141t.f4165a, c0141t.f4166b);
        if (c0144w.f4172b.f4169e != -9223372036854775807L) {
            T.m mVar = this.f1423a.f1417a;
            synchronized (mVar) {
                mVar.m = 1;
            }
        }
        try {
            C0060p c0060p = this.f1423a;
            HashMap map = c0060p.f1419c;
            B b2 = (B) map.get(Integer.valueOf(iD));
            if (b2 == null) {
                b2 = (B) c0060p.a(iD).get();
                b2.a(c0060p.f1422f);
                b2.b(c0060p.f1421e);
                map.put(Integer.valueOf(iD), b2);
            }
            p037o.r rVarA = c0144w.f4173c.a();
            C0140s c0140s = c0144w.f4173c;
            if (c0140s.f4160a == -9223372036854775807L) {
                rVarA.f4155a = this.f1425c;
            }
            if (c0140s.f4163d == -3.4028235E38f) {
                rVarA.f4158d = this.f1428f;
            }
            if (c0140s.f4164e == -3.4028235E38f) {
                rVarA.f4159e = this.f1429g;
            }
            if (c0140s.f4161b == -9223372036854775807L) {
                rVarA.f4156b = this.f1426d;
            }
            if (c0140s.f4162c == -9223372036854775807L) {
                rVarA.f4157c = this.f1427e;
            }
            C0140s c0140s2 = new C0140s(rVarA);
            if (c0140s2.equals(c0144w.f4173c)) {
                c0144w2 = c0144w;
            } else {
                new p028k1.c();
                List list2 = Collections.EMPTY_LIST;
                S0.I i3 = S0.Z.f2178n;
                C0142u c0142u = C0142u.f4170a;
                C0139q c0139q = c0144w.f4175e;
                T.s sVar = new T.s();
                sVar.f2383a = c0139q.f4154a;
                String str2 = c0144w.f4171a;
                p037o.z zVar = c0144w.f4174d;
                c0144w.f4173c.a();
                C0142u c0142u2 = c0144w.f4176f;
                C0141t c0141t2 = c0144w.f4172b;
                if (c0141t2 != null) {
                    String str3 = c0141t2.f4166b;
                    Uri uri2 = c0141t2.f4165a;
                    List list3 = c0141t2.f4167c;
                    i3 = c0141t2.f4168d;
                    new p028k1.c();
                    str = str3;
                    uri = uri2;
                    list = list3;
                    j2 = c0141t2.f4169e;
                } else {
                    list = list2;
                    uri = null;
                    str = null;
                    j2 = -9223372036854775807L;
                }
                S0.I i4 = i3;
                p037o.r rVarA2 = c0140s2.a();
                C0141t c0141t3 = uri != null ? new C0141t(uri, str, null, list, i4, j2) : null;
                if (str2 == null) {
                    str2 = "";
                }
                String str4 = str2;
                C0139q c0139q2 = new C0139q(sVar);
                C0140s c0140s3 = new C0140s(rVarA2);
                if (zVar == null) {
                    zVar = p037o.z.f4204B;
                }
                c0144w2 = new C0144w(str4, c0139q2, c0141t3, c0140s3, zVar, c0142u2);
            }
            AbstractC0045a abstractC0045aC = b2.c(c0144w2);
            S0.I i5 = c0144w2.f4172b.f4168d;
            if (!i5.isEmpty()) {
                AbstractC0045a[] abstractC0045aArr = new AbstractC0045a[i5.size() + 1];
                abstractC0045aArr[0] = abstractC0045aC;
                if (i5.size() > 0) {
                    if (!this.f1430h) {
                        this.f1424b.getClass();
                        C0143v c0143v = (C0143v) i5.get(0);
                        new ArrayList(1);
                        new HashSet(1);
                        new CopyOnWriteArrayList();
                        new CopyOnWriteArrayList();
                        S0.G g2 = S0.I.f2152k;
                        S0.Z z2 = S0.Z.f2178n;
                        List list4 = Collections.EMPTY_LIST;
                        S0.Z z3 = S0.Z.f2178n;
                        C0142u c0142u3 = C0142u.f4170a;
                        Uri uri3 = Uri.EMPTY;
                        c0143v.getClass();
                        throw null;
                    }
                    C0135m c0135m = new C0135m();
                    ((C0143v) i5.get(0)).getClass();
                    ArrayList arrayList = p037o.C.f3945a;
                    c0135m.m = null;
                    ((C0143v) i5.get(0)).getClass();
                    c0135m.f4092d = null;
                    ((C0143v) i5.get(0)).getClass();
                    c0135m.f4093e = 0;
                    ((C0143v) i5.get(0)).getClass();
                    c0135m.f4094f = 0;
                    ((C0143v) i5.get(0)).getClass();
                    c0135m.f4090b = null;
                    ((C0143v) i5.get(0)).getClass();
                    c0135m.f4089a = null;
                    new C0136n(c0135m);
                    ((C0143v) i5.get(0)).getClass();
                    throw null;
                }
                abstractC0045aC = new M(abstractC0045aArr);
            }
            long j4 = c0144w2.f4175e.f4154a;
            if (j4 != Long.MIN_VALUE) {
                abstractC0045aC = new C0051g(abstractC0045aC, j4, true);
            }
            c0144w2.f4172b.getClass();
            c0144w2.f4172b.getClass();
            return abstractC0045aC;
        } catch (ClassNotFoundException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public C0061q(p031l1.n nVar, T.m mVar) {
        this.f1424b = nVar;
        C0060p c0060p = new C0060p(mVar, new p028k1.c(5));
        this.f1423a = c0060p;
        if (nVar != c0060p.f1420d) {
            c0060p.f1420d = nVar;
            c0060p.f1418b.clear();
            c0060p.f1419c.clear();
        }
        this.f1425c = -9223372036854775807L;
        this.f1426d = -9223372036854775807L;
        this.f1427e = -9223372036854775807L;
        this.f1428f = -3.4028235E38f;
        this.f1429g = -3.4028235E38f;
        this.f1430h = true;
    }
}
