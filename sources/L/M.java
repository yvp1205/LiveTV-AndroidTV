package L;

import S0.C0093v;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p037o.C0139q;
import p037o.C0140s;
import p037o.C0142u;
import p037o.C0144w;

/* JADX INFO: loaded from: classes.dex */
public final class M extends AbstractC0055k {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final C0144w f1209B;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public B.y f1210A;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AbstractC0045a[] f1211t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList f1212u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final p037o.O[] f1213v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ArrayList f1214w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final B.k f1215x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1216y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long[][] f1217z;

    static {
        T.s sVar = new T.s();
        S0.G g2 = S0.I.f2152k;
        S0.Z z2 = S0.Z.f2178n;
        List list = Collections.EMPTY_LIST;
        S0.Z z3 = S0.Z.f2178n;
        p037o.r rVar = new p037o.r();
        f1209B = new C0144w("MergingMediaSource", new C0139q(sVar), null, new C0140s(rVar), p037o.z.f4204B, C0142u.f4170a);
    }

    public M(AbstractC0045a... abstractC0045aArr) {
        B.k kVar = new B.k(10);
        this.f1211t = abstractC0045aArr;
        this.f1215x = kVar;
        this.f1214w = new ArrayList(Arrays.asList(abstractC0045aArr));
        this.f1216y = -1;
        this.f1212u = new ArrayList(abstractC0045aArr.length);
        for (int i2 = 0; i2 < abstractC0045aArr.length; i2++) {
            this.f1212u.add(new ArrayList());
        }
        this.f1213v = new p037o.O[abstractC0045aArr.length];
        this.f1217z = new long[0][];
        new HashMap();
        S0.r.d("expectedKeys", 8);
        S0.r.d("expectedValuesPerKey", 2);
        new S0.W(C0093v.b(8)).f2174o = new S0.V();
    }

    @Override // L.AbstractC0045a
    public final A b(C c2, P.e eVar, long j2) {
        AbstractC0045a[] abstractC0045aArr = this.f1211t;
        int length = abstractC0045aArr.length;
        A[] aArr = new A[length];
        p037o.O[] oArr = this.f1213v;
        int iB = oArr[0].b(c2.f1180a);
        for (int i2 = 0; i2 < length; i2++) {
            C cA = c2.a(oArr[i2].l(iB));
            aArr[i2] = abstractC0045aArr[i2].b(cA, eVar, j2 - this.f1217z[iB][i2]);
            ((List) this.f1212u.get(i2)).add(new L(cA, aArr[i2]));
        }
        return new K(this.f1215x, this.f1217z[iB], aArr);
    }

    @Override // L.AbstractC0045a
    public final C0144w i() {
        AbstractC0045a[] abstractC0045aArr = this.f1211t;
        return abstractC0045aArr.length > 0 ? abstractC0045aArr[0].i() : f1209B;
    }

    @Override // L.AbstractC0055k, L.AbstractC0045a
    public final void k() throws B.y {
        B.y yVar = this.f1210A;
        if (yVar != null) {
            throw yVar;
        }
        super.k();
    }

    @Override // L.AbstractC0045a
    public final void o(p048t.z zVar) {
        this.f1402s = zVar;
        this.f1401r = p044r.w.m(null);
        int i2 = 0;
        while (true) {
            AbstractC0045a[] abstractC0045aArr = this.f1211t;
            if (i2 >= abstractC0045aArr.length) {
                return;
            }
            A(Integer.valueOf(i2), abstractC0045aArr[i2]);
            i2++;
        }
    }

    @Override // L.AbstractC0045a
    public final void q(A a2) {
        K k2 = (K) a2;
        int i2 = 0;
        while (true) {
            AbstractC0045a[] abstractC0045aArr = this.f1211t;
            if (i2 >= abstractC0045aArr.length) {
                return;
            }
            List list = (List) this.f1212u.get(i2);
            for (int i3 = 0; i3 < list.size(); i3++) {
                if (((L) list.get(i3)).f1208b.equals(a2)) {
                    list.remove(i3);
                    break;
                }
            }
            AbstractC0045a abstractC0045a = abstractC0045aArr[i2];
            A a3 = k2.f1199j[i2];
            if (a3 instanceof i0) {
                a3 = ((i0) a3).f1392j;
            }
            abstractC0045a.q(a3);
            i2++;
        }
    }

    @Override // L.AbstractC0055k, L.AbstractC0045a
    public final void s() {
        super.s();
        Arrays.fill(this.f1213v, (Object) null);
        this.f1216y = -1;
        this.f1210A = null;
        ArrayList arrayList = this.f1214w;
        arrayList.clear();
        Collections.addAll(arrayList, this.f1211t);
    }

    @Override // L.AbstractC0045a
    public final void v(C0144w c0144w) {
        this.f1211t[0].v(c0144w);
    }

    @Override // L.AbstractC0055k
    public final C w(Object obj, C c2) {
        int iIntValue = ((Integer) obj).intValue();
        ArrayList arrayList = this.f1212u;
        List list = (List) arrayList.get(iIntValue);
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (((L) list.get(i2)).f1207a.equals(c2)) {
                return ((L) ((List) arrayList.get(0)).get(i2)).f1207a;
            }
        }
        return null;
    }

    @Override // L.AbstractC0055k
    public final void z(Object obj, AbstractC0045a abstractC0045a, p037o.O o2) {
        Integer num = (Integer) obj;
        if (this.f1210A != null) {
            return;
        }
        if (this.f1216y == -1) {
            this.f1216y = o2.h();
        } else if (o2.h() != this.f1216y) {
            this.f1210A = new B.y();
            return;
        }
        int length = this.f1217z.length;
        p037o.O[] oArr = this.f1213v;
        if (length == 0) {
            this.f1217z = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f1216y, oArr.length);
        }
        ArrayList arrayList = this.f1214w;
        arrayList.remove(abstractC0045a);
        oArr[num.intValue()] = o2;
        if (arrayList.isEmpty()) {
            p(oArr[0]);
        }
    }
}
