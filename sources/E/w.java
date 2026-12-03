package E;

import L.C0064u;
import S0.F;
import S0.Z;
import T.AbstractC0099b;
import T.I;
import T.InterfaceC0105h;
import android.util.Log;
import android.view.View;
import java.io.IOException;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p037o.C0125c;
import p037o.C0136n;
import p037o.E;
import p037o.H;
import p037o.P;
import p052v.C0155g;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements C, O.o, InterfaceC0105h, p031l1.c, p044r.c, t1.c, p044r.g, p046s.q {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f605j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f606k;

    public /* synthetic */ w(Object obj, int i2) {
        this.f605j = i2;
        this.f606k = obj;
    }

    @Override // p031l1.c
    public void J(Object obj) {
        w wVar = (w) this.f606k;
        boolean z2 = false;
        if (obj != null) {
            try {
                z2 = ((JSONObject) obj).getBoolean("handled");
            } catch (JSONException e2) {
                Log.e("KeyEventChannel", "Unable to unpack JSON message: " + e2);
            }
        }
        ((M.d) wVar.f606k).c(z2);
    }

    @Override // p046s.q
    public void a(long j2, p044r.o oVar) {
        AbstractC0099b.f(j2, oVar, (I[]) ((C.p) this.f606k).f339k);
    }

    @Override // p044r.c
    public void accept(Object obj) {
        switch (this.f605j) {
            case 8:
                p042q0.h hVar = (p042q0.h) this.f606k;
                p042q0.a aVar = (p042q0.a) obj;
                p042q0.g gVar = new p042q0.g(aVar.f4410b, p028k1.c.g(aVar.f4411c, aVar.f4409a));
                hVar.f4424c.add(gVar);
                long j2 = hVar.f4431j;
                if (j2 == -9223372036854775807L || aVar.f4410b >= j2) {
                    hVar.b(gVar);
                }
                break;
            default:
                ((F) this.f606k).a((p042q0.a) obj);
                break;
        }
    }

    @Override // p044r.g
    public void b(Object obj) {
        switch (this.f605j) {
            case 13:
                ((H) obj).b((p037o.z) this.f606k);
                break;
            case 14:
                ((H) obj).f((C0125c) this.f606k);
                break;
            case 15:
                ((H) obj).x((p041q.c) this.f606k);
                break;
            case 16:
                ((H) obj).b(((p052v.A) this.f606k).f4925a.f4940K);
                break;
            case 17:
                ((H) obj).C((p037o.B) this.f606k);
                break;
            case 18:
                ((H) obj).m((List) this.f606k);
                break;
            case 19:
            default:
                ((w.h) obj).getClass();
                break;
            case 20:
                C0155g c0155g = (C0155g) this.f606k;
                w.h hVar = (w.h) obj;
                hVar.f5367x += c0155g.f5206g;
                hVar.f5368y += c0155g.f5204e;
                break;
            case 21:
                ((w.h) obj).f5357n = (E) this.f606k;
                break;
            case 22:
                I.g gVar = (I.g) this.f606k;
                w.h hVar2 = (w.h) obj;
                hVar2.getClass();
                hVar2.f5365v = gVar.f946a;
                break;
        }
    }

    @Override // t1.c
    public boolean c(View view) {
        for (Class cls : (Class[]) this.f606k) {
            if (cls.isInstance(view)) {
                return true;
            }
        }
        return false;
    }

    @Override // E.C
    public int d(Object obj) {
        C0136n c0136n = (C0136n) this.f606k;
        q qVar = (q) obj;
        String str = qVar.f530b;
        return ((str.equals(c0136n.f4139n) || str.equals(D.b(c0136n))) && qVar.c(c0136n, false)) ? 1 : 0;
    }

    @Override // O.o
    public Z e(int i2, P p2, int[] iArr) {
        O.j jVar = (O.j) this.f606k;
        F fI = S0.I.i();
        for (int i3 = 0; i3 < p2.f3993a; i3++) {
            fI.a(new O.g(i2, p2, i3, jVar, iArr[i3]));
        }
        return fI.f();
    }

    @Override // T.InterfaceC0105h
    public long p(long j2) {
        T.u uVar = (T.u) this.f606k;
        return p044r.w.j((j2 * ((long) uVar.f2391e)) / 1000000, 0L, uVar.f2396j - 1);
    }

    public /* synthetic */ w(w.a aVar, C0064u c0064u, I.g gVar, IOException iOException, boolean z2) {
        this.f605j = 22;
        this.f606k = gVar;
    }

    public /* synthetic */ w(w.a aVar, Object obj, int i2) {
        this.f605j = i2;
        this.f606k = obj;
    }

    public /* synthetic */ w(w.a aVar, Object obj, long j2) {
        this.f605j = 23;
        this.f606k = obj;
    }
}
