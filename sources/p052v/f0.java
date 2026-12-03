package p052v;

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import p037o.M;
import p037o.N;
import p037o.O;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends O {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f5190k = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final L.f0 f5192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f5195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f5196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final O[] f5197h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object[] f5198i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f5199j;

    /* JADX WARN: Illegal instructions before constructor call */
    public f0(ArrayList arrayList, L.f0 f0Var) {
        O[] oArr = new O[arrayList.size()];
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            oArr[i3] = ((S) obj).b();
            i3++;
        }
        Object[] objArr = new Object[arrayList.size()];
        int size2 = arrayList.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList.get(i5);
            i5++;
            objArr[i2] = ((S) obj2).a();
            i2++;
        }
        this(oArr, objArr, f0Var);
    }

    @Override // p037o.O
    public final int a(boolean z2) {
        if (this.f5191b != 0) {
            int iQ = 0;
            if (z2) {
                int[] iArr = this.f5192c.f1362b;
                iQ = iArr.length > 0 ? iArr[0] : -1;
            }
            do {
                O[] oArr = this.f5197h;
                if (!oArr[iQ].p()) {
                    return oArr[iQ].a(z2) + this.f5196g[iQ];
                }
                iQ = q(iQ, z2);
            } while (iQ != -1);
        }
        return -1;
    }

    @Override // p037o.O
    public final int b(Object obj) {
        int iB;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            Integer num = (Integer) this.f5199j.get(obj2);
            int iIntValue = num == null ? -1 : num.intValue();
            if (iIntValue != -1 && (iB = this.f5197h[iIntValue].b(obj3)) != -1) {
                return this.f5195f[iIntValue] + iB;
            }
        }
        return -1;
    }

    @Override // p037o.O
    public final int c(boolean z2) {
        int iR;
        int i2 = this.f5191b;
        if (i2 != 0) {
            if (z2) {
                int[] iArr = this.f5192c.f1362b;
                iR = iArr.length > 0 ? iArr[iArr.length - 1] : -1;
            } else {
                iR = i2 - 1;
            }
            do {
                O[] oArr = this.f5197h;
                if (!oArr[iR].p()) {
                    return oArr[iR].c(z2) + this.f5196g[iR];
                }
                iR = r(iR, z2);
            } while (iR != -1);
        }
        return -1;
    }

    @Override // p037o.O
    public final int e(int i2, int i3, boolean z2) {
        int[] iArr = this.f5196g;
        int iD = w.d(iArr, i2 + 1, false, false);
        int i4 = iArr[iD];
        O[] oArr = this.f5197h;
        int iE = oArr[iD].e(i2 - i4, i3 != 2 ? i3 : 0, z2);
        if (iE != -1) {
            return i4 + iE;
        }
        int iQ = q(iD, z2);
        while (iQ != -1 && oArr[iQ].p()) {
            iQ = q(iQ, z2);
        }
        if (iQ != -1) {
            return oArr[iQ].a(z2) + iArr[iQ];
        }
        if (i3 == 2) {
            return a(z2);
        }
        return -1;
    }

    @Override // p037o.O
    public final M f(int i2, M m, boolean z2) {
        int[] iArr = this.f5195f;
        int iD = w.d(iArr, i2 + 1, false, false);
        int i3 = this.f5196g[iD];
        this.f5197h[iD].f(i2 - iArr[iD], m, z2);
        m.f3970c += i3;
        if (z2) {
            Object obj = this.f5198i[iD];
            Object obj2 = m.f3969b;
            obj2.getClass();
            m.f3969b = Pair.create(obj, obj2);
        }
        return m;
    }

    @Override // p037o.O
    public final M g(Object obj, M m) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.f5199j.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        int i2 = this.f5196g[iIntValue];
        this.f5197h[iIntValue].g(obj3, m);
        m.f3970c += i2;
        m.f3969b = obj;
        return m;
    }

    @Override // p037o.O
    public final int h() {
        return this.f5194e;
    }

    @Override // p037o.O
    public final int k(int i2, int i3) {
        int[] iArr = this.f5196g;
        int iD = w.d(iArr, i2 + 1, false, false);
        int i4 = iArr[iD];
        O[] oArr = this.f5197h;
        int iK = oArr[iD].k(i2 - i4, i3 == 2 ? 0 : i3);
        if (iK != -1) {
            return i4 + iK;
        }
        int iR = r(iD, false);
        while (iR != -1 && oArr[iR].p()) {
            iR = r(iR, false);
        }
        if (iR != -1) {
            return oArr[iR].c(false) + iArr[iR];
        }
        if (i3 == 2) {
            return c(false);
        }
        return -1;
    }

    @Override // p037o.O
    public final Object l(int i2) {
        int[] iArr = this.f5195f;
        int iD = w.d(iArr, i2 + 1, false, false);
        return Pair.create(this.f5198i[iD], this.f5197h[iD].l(i2 - iArr[iD]));
    }

    @Override // p037o.O
    public final N m(int i2, N n2, long j2) {
        int[] iArr = this.f5196g;
        int iD = w.d(iArr, i2 + 1, false, false);
        int i3 = iArr[iD];
        int i4 = this.f5195f[iD];
        this.f5197h[iD].m(i2 - i3, n2, j2);
        Object objCreate = this.f5198i[iD];
        if (!N.f3975q.equals(n2.f3977a)) {
            objCreate = Pair.create(objCreate, n2.f3977a);
        }
        n2.f3977a = objCreate;
        n2.f3989n += i4;
        n2.f3990o += i4;
        return n2;
    }

    @Override // p037o.O
    public final int o() {
        return this.f5193d;
    }

    public final int q(int i2, boolean z2) {
        if (!z2) {
            if (i2 < this.f5191b - 1) {
                return i2 + 1;
            }
            return -1;
        }
        L.f0 f0Var = this.f5192c;
        int i3 = f0Var.f1363c[i2] + 1;
        int[] iArr = f0Var.f1362b;
        if (i3 < iArr.length) {
            return iArr[i3];
        }
        return -1;
    }

    public final int r(int i2, boolean z2) {
        if (!z2) {
            if (i2 > 0) {
                return i2 - 1;
            }
            return -1;
        }
        L.f0 f0Var = this.f5192c;
        int i3 = f0Var.f1363c[i2] - 1;
        if (i3 >= 0) {
            return f0Var.f1362b[i3];
        }
        return -1;
    }

    public f0(O[] oArr, Object[] objArr, L.f0 f0Var) {
        this.f5192c = f0Var;
        this.f5191b = f0Var.f1362b.length;
        int length = oArr.length;
        this.f5197h = oArr;
        this.f5195f = new int[length];
        this.f5196g = new int[length];
        this.f5198i = objArr;
        this.f5199j = new HashMap();
        int length2 = oArr.length;
        int i2 = 0;
        int iO = 0;
        int iH = 0;
        int i3 = 0;
        while (i2 < length2) {
            O o2 = oArr[i2];
            this.f5197h[i3] = o2;
            this.f5196g[i3] = iO;
            this.f5195f[i3] = iH;
            iO += o2.o();
            iH += this.f5197h[i3].h();
            this.f5199j.put(objArr[i3], Integer.valueOf(i3));
            i2++;
            i3++;
        }
        this.f5193d = iO;
        this.f5194e = iH;
    }
}
