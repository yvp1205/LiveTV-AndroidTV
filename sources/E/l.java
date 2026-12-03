package E;

import S0.G;
import S0.I;
import S0.Z;
import S0.e0;
import android.app.Activity;
import android.content.Intent;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p037o.C0136n;
import p037o.J;
import p037o.M;
import p037o.O;
import p052v.b0;

/* JADX INFO: loaded from: classes.dex */
public final class l implements p024i1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f527f;

    public l(q qVar, MediaFormat mediaFormat, C0136n c0136n, Surface surface, MediaCrypto mediaCrypto, C.p pVar) {
        this.f522a = qVar;
        this.f523b = mediaFormat;
        this.f524c = c0136n;
        this.f525d = surface;
        this.f526e = mediaCrypto;
        this.f527f = pVar;
    }

    public static L.C b(J j2, I i2, L.C c2, M m) {
        int iB;
        p052v.D d2 = (p052v.D) j2;
        O oL = d2.l();
        d2.D();
        if (d2.f4956b0.f5134a.p()) {
            iB = 0;
        } else {
            b0 b0Var = d2.f4956b0;
            iB = b0Var.f5134a.b(b0Var.f5135b.f1180a);
        }
        Object objL = oL.p() ? null : oL.l(iB);
        int iB2 = (d2.q() || oL.p()) ? -1 : oL.f(iB, m, false).b(p044r.w.J(d2.j()) - m.f3972e);
        for (int i3 = 0; i3 < i2.size(); i3++) {
            L.C c3 = (L.C) i2.get(i3);
            if (c(c3, objL, d2.q(), d2.g(), d2.h(), iB2)) {
                return c3;
            }
        }
        if (i2.isEmpty() && c2 != null && c(c2, objL, d2.q(), d2.g(), d2.h(), iB2)) {
            return c2;
        }
        return null;
    }

    public static boolean c(L.C c2, Object obj, boolean z2, int i2, int i3, int i4) {
        Object obj2 = c2.f1180a;
        int i5 = c2.f1181b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z2 && i5 == i2 && c2.f1182c == i3) {
            return true;
        }
        return !z2 && i5 == -1 && c2.f1184e == i4;
    }

    public void a(H.p pVar, L.C c2, O o2) {
        if (c2 == null) {
            return;
        }
        if (o2.b(c2.f1180a) != -1) {
            pVar.f(c2, o2);
            return;
        }
        O o3 = (O) ((e0) this.f524c).get(c2);
        if (o3 != null) {
            pVar.f(c2, o3);
        }
    }

    public boolean d(int i2, int i3, Intent intent) {
        Iterator it = new HashSet((HashSet) this.f524c).iterator();
        while (true) {
            boolean z2 = false;
            while (it.hasNext()) {
                HashMap map = ((p039o1.a) it.next()).m;
                if (map.containsKey(Integer.valueOf(i2))) {
                    ((p028k1.k) map.remove(Integer.valueOf(i2))).d(i3 == -1 ? intent.getStringExtra("android.intent.extra.PROCESS_TEXT") : null);
                } else if (z2) {
                }
                z2 = true;
            }
            return z2;
        }
    }

    public void e(O o2) {
        H.p pVar = new H.p(4);
        if (((I) this.f523b).isEmpty()) {
            a(pVar, (L.C) this.f526e, o2);
            if (!p000a.a.w((L.C) this.f527f, (L.C) this.f526e)) {
                a(pVar, (L.C) this.f527f, o2);
            }
            if (!p000a.a.w((L.C) this.f525d, (L.C) this.f526e) && !p000a.a.w((L.C) this.f525d, (L.C) this.f527f)) {
                a(pVar, (L.C) this.f525d, o2);
            }
        } else {
            for (int i2 = 0; i2 < ((I) this.f523b).size(); i2++) {
                a(pVar, (L.C) ((I) this.f523b).get(i2), o2);
            }
            if (!((I) this.f523b).contains((L.C) this.f525d)) {
                a(pVar, (L.C) this.f525d, o2);
            }
        }
        this.f524c = pVar.b();
    }

    public l(Activity activity, androidx.lifecycle.f fVar) {
        this.f523b = new HashSet();
        this.f524c = new HashSet();
        this.f525d = new HashSet();
        this.f526e = new HashSet();
        new HashSet();
        this.f527f = new HashSet();
        this.f522a = activity;
        new HiddenLifecycleReference(fVar);
    }

    public l(M m) {
        this.f522a = m;
        G g2 = I.f2152k;
        this.f523b = Z.f2178n;
        this.f524c = e0.f2199p;
    }
}
