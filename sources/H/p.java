package H;

import S0.c0;
import S0.e0;
import S0.n0;
import T.C0106i;
import T.InterfaceC0107j;
import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p037o.C0136n;

/* JADX INFO: loaded from: classes.dex */
public final class p implements InterfaceC0107j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f802j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f803k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f804l;

    public p(A.c cVar) {
        this.f804l = cVar;
        this.f803k = R0.c.f2121j;
        this.f802j = Integer.MAX_VALUE;
    }

    @Override // T.InterfaceC0107j
    public C0106i a(T.p pVar, long j2) {
        long j3;
        long position = pVar.getPosition();
        int iMin = (int) Math.min(112800, pVar.getLength() - position);
        p044r.o oVar = (p044r.o) this.f804l;
        oVar.D(iMin);
        pVar.B(oVar.f4528a, 0, iMin);
        int i2 = oVar.f4530c;
        long j4 = -1;
        long j5 = -1;
        long j6 = -9223372036854775807L;
        while (true) {
            if (oVar.a() < 188) {
                j3 = -9223372036854775807L;
                break;
            }
            byte[] bArr = oVar.f4528a;
            int i3 = oVar.f4529b;
            while (true) {
                if (i3 >= i2) {
                    j3 = -9223372036854775807L;
                    break;
                }
                j3 = -9223372036854775807L;
                if (bArr[i3] == 71) {
                    break;
                }
                i3++;
            }
            int i4 = i3 + 188;
            if (i4 > i2) {
                break;
            }
            long jA = p012e1.d.A(oVar, i3, this.f802j);
            if (jA != j3) {
                long jB = ((p044r.t) this.f803k).b(jA);
                if (jB > j2) {
                    return j6 == j3 ? new C0106i(-1, jB, position) : new C0106i(0, -9223372036854775807L, position + j5);
                }
                if (100000 + jB > j2) {
                    return new C0106i(0, -9223372036854775807L, position + ((long) i3));
                }
                j6 = jB;
                j5 = i3;
            }
            oVar.G(i4);
            j4 = i4;
        }
        return j6 != j3 ? new C0106i(-2, j6, position + j4) : C0106i.f2359d;
    }

    public e0 b() {
        S0.K k2 = (S0.K) this.f804l;
        if (k2 != null) {
            throw k2.a();
        }
        e0 e0VarB = e0.b(this.f802j, (Object[]) this.f803k, this);
        S0.K k3 = (S0.K) this.f804l;
        if (k3 == null) {
            return e0VarB;
        }
        throw k3.a();
    }

    public Object c(int i2) {
        SparseArray sparseArray = (SparseArray) this.f803k;
        if (this.f802j == -1) {
            this.f802j = 0;
        }
        while (true) {
            int i3 = this.f802j;
            if (i3 <= 0 || i2 >= sparseArray.keyAt(i3)) {
                break;
            }
            this.f802j--;
        }
        while (this.f802j < sparseArray.size() - 1 && i2 >= sparseArray.keyAt(this.f802j + 1)) {
            this.f802j++;
        }
        return sparseArray.valueAt(this.f802j);
    }

    public int d() {
        int i2 = this.f802j;
        if (Build.VERSION.SDK_INT < 35) {
            return 2;
        }
        View viewFindViewById = ((Activity) this.f803k).findViewById(i2);
        if (viewFindViewById != null) {
            return viewFindViewById.getContentSensitivity();
        }
        throw new IllegalArgumentException("FlutterView with ID " + i2 + "not found");
    }

    public G e(int i2, String str, Map map, Uri uri) {
        q qVar = (q) this.f804l;
        String str2 = qVar.f809l;
        int i3 = this.f802j;
        this.f802j = i3 + 1;
        A.c cVar = new A.c(i3, str2, str);
        if (qVar.f819w != null) {
            p044r.k.h(qVar.f815s);
            try {
                cVar.u("Authorization", qVar.f819w.b(qVar.f815s, uri, i2));
            } catch (p037o.D e2) {
                q.a(qVar, new B.y(e2));
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            cVar.u((String) entry.getKey(), (String) entry.getValue());
        }
        return new G(uri, i2, new r(cVar), "");
    }

    public void f(Object obj, Object obj2) {
        int i2 = (this.f802j + 1) * 2;
        Object[] objArr = (Object[]) this.f803k;
        if (i2 > objArr.length) {
            this.f803k = Arrays.copyOf(objArr, S0.C.e(objArr.length, i2));
        }
        S0.r.c(obj, obj2);
        Object[] objArr2 = (Object[]) this.f803k;
        int i3 = this.f802j;
        int i4 = i3 * 2;
        objArr2[i4] = obj;
        objArr2[i4 + 1] = obj2;
        this.f802j = i3 + 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void g() {
        p044r.k.h((G) this.f803k);
        S0.J j2 = ((G) this.f803k).f682c.f823a;
        HashMap map = new HashMap();
        n0 it = ((c0) j2.m.keySet()).iterator();
        while (true) {
            S0.G g2 = (S0.G) it;
            if (!g2.hasNext()) {
                G g3 = (G) this.f803k;
                h(e(g3.f681b, ((q) this.f804l).f816t, map, g3.f680a));
                return;
            }
            String str = (String) g2.next();
            if (!str.equals("CSeq") && !str.equals("User-Agent") && !str.equals("Session") && !str.equals("Authorization")) {
                map.put(str, (String) S0.r.j(j2.d(str)));
            }
        }
    }

    public void h(G g2) {
        String strB = g2.f682c.b("CSeq");
        strB.getClass();
        int i2 = Integer.parseInt(strB);
        q qVar = (q) this.f804l;
        SparseArray sparseArray = qVar.f811o;
        p044r.k.g(sparseArray.get(i2) == null);
        sparseArray.append(i2, g2);
        qVar.f814r.b(F.g(g2));
        this.f803k = g2;
    }

    @Override // T.InterfaceC0107j
    public void i() {
        p044r.o oVar = (p044r.o) this.f804l;
        byte[] bArr = p044r.w.f4548f;
        oVar.getClass();
        oVar.E(bArr, bArr.length);
    }

    public void j(int i2) {
        int i3 = this.f802j;
        if (Build.VERSION.SDK_INT < 35) {
            throw new IllegalStateException("isSupported() should be called before attempting to set content sensitivity as it is not supported on this device.");
        }
        View viewFindViewById = ((Activity) this.f803k).findViewById(i3);
        if (viewFindViewById == null) {
            throw new IllegalArgumentException("FlutterView with ID " + i3 + "not found");
        }
        if (viewFindViewById.getContentSensitivity() == i2) {
            return;
        }
        viewFindViewById.setContentSensitivity(i2);
        viewFindViewById.invalidate();
    }

    public List k(CharSequence charSequence) {
        charSequence.getClass();
        A.c cVar = (A.c) this.f804l;
        cVar.getClass();
        R0.g gVar = new R0.g(cVar, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (gVar.hasNext()) {
            arrayList.add((String) gVar.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public p(int i2) {
        this.f803k = new Object[i2 * 2];
        this.f802j = 0;
    }

    public p(C0136n c0136n, int i2, String str) {
        this.f803k = c0136n;
        this.f802j = i2;
        this.f804l = str;
    }
}
