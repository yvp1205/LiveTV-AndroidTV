package B;

import L.c0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import p037o.C0136n;

/* JADX INFO: loaded from: classes.dex */
public final class o implements c0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f167j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final u f168k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f169l = -1;

    public o(u uVar, int i2) {
        this.f168k = uVar;
        this.f167j = i2;
    }

    @Override // L.c0
    public final void a() throws IOException {
        int i2 = this.f169l;
        u uVar = this.f168k;
        if (i2 == -2) {
            uVar.a();
            throw new y("Unable to bind a sample queue to TrackGroup with MIME type " + uVar.f204R.a(this.f167j).f3996d[0].f4139n + ".");
        }
        if (i2 == -1) {
            uVar.D();
        } else if (i2 != -3) {
            uVar.D();
            uVar.f191E[i2].t();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    public final void b() {
        p044r.k.c(this.f169l == -1);
        u uVar = this.f168k;
        uVar.a();
        uVar.f206T.getClass();
        int[] iArr = uVar.f206T;
        int i2 = this.f167j;
        int i3 = iArr[i2];
        if (i3 != -1) {
            boolean[] zArr = uVar.W;
            if (zArr[i3]) {
                i3 = -2;
            } else {
                zArr[i3] = true;
            }
        } else if (uVar.f205S.contains(uVar.f204R.a(i2))) {
            i3 = -3;
        } else {
            i3 = -2;
        }
        this.f169l = i3;
    }

    public final boolean c() {
        int i2 = this.f169l;
        return (i2 == -1 || i2 == -3 || i2 == -2) ? false : true;
    }

    @Override // L.c0
    public final boolean j() {
        if (this.f169l == -3) {
            return true;
        }
        if (!c()) {
            return false;
        }
        int i2 = this.f169l;
        u uVar = this.f168k;
        return !uVar.B() && uVar.f191E[i2].r(uVar.f213c0);
    }

    @Override // L.c0
    public final int k(p031l1.n nVar, p050u.f fVar, int i2) {
        C0136n c0136n;
        if (this.f169l == -3) {
            fVar.b(4);
            return -4;
        }
        if (c()) {
            int i3 = this.f169l;
            u uVar = this.f168k;
            ArrayList arrayList = uVar.f230w;
            if (!uVar.B()) {
                int i4 = 0;
                if (!arrayList.isEmpty()) {
                    int i5 = 0;
                    loop0: while (i5 < arrayList.size() - 1) {
                        int i6 = ((l) arrayList.get(i5)).f126t;
                        int length = uVar.f191E.length;
                        for (int i7 = 0; i7 < length; i7++) {
                            if (uVar.W[i7] && uVar.f191E[i7].v() == i6) {
                                break loop0;
                            }
                        }
                        i5++;
                    }
                    p044r.w.O(arrayList, 0, i5);
                    l lVar = (l) arrayList.get(0);
                    C0136n c0136n2 = lVar.m;
                    if (!c0136n2.equals(uVar.f202P)) {
                        uVar.f227t.b(uVar.f219k, c0136n2, lVar.f1486n, lVar.f1487o, lVar.f1488p);
                    }
                    uVar.f202P = c0136n2;
                }
                if (arrayList.isEmpty() || ((l) arrayList.get(0)).f125T) {
                    int iW = uVar.f191E[i3].w(nVar, fVar, i2, uVar.f213c0);
                    if (iW == -5) {
                        C0136n c0136nD = (C0136n) nVar.f3666k;
                        c0136nD.getClass();
                        if (i3 == uVar.f197K) {
                            int iK = p000a.a.k(uVar.f191E[i3].v());
                            while (i4 < arrayList.size() && ((l) arrayList.get(i4)).f126t != iK) {
                                i4++;
                            }
                            if (i4 < arrayList.size()) {
                                c0136n = ((l) arrayList.get(i4)).m;
                            } else {
                                c0136n = uVar.f201O;
                                c0136n.getClass();
                            }
                            c0136nD = c0136nD.d(c0136n);
                        }
                        nVar.f3666k = c0136nD;
                    }
                    return iW;
                }
            }
        }
        return -3;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    @Override // L.c0
    public final int s(long j2) {
        Object next;
        Object obj;
        if (!c()) {
            return 0;
        }
        int i2 = this.f169l;
        u uVar = this.f168k;
        if (uVar.B()) {
            return 0;
        }
        t tVar = uVar.f191E[i2];
        int iP = tVar.p(j2, uVar.f213c0);
        ArrayList arrayList = uVar.f230w;
        if (arrayList == null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                do {
                    next = it.next();
                } while (it.hasNext());
                obj = next;
            } else {
                obj = null;
            }
        } else if (arrayList.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList.get(arrayList.size() - 1);
        }
        l lVar = (l) obj;
        if (lVar != null && !lVar.f125T) {
            iP = Math.min(iP, lVar.f(i2) - tVar.n());
        }
        tVar.B(iP);
        return iP;
    }
}
