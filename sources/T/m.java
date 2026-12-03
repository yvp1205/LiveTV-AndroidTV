package T;

import S0.Z;
import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p060z0.C0177a;
import p060z0.C0179c;
import p060z0.C0180d;

/* JADX INFO: loaded from: classes.dex */
public final class m implements r {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f2375n = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C.d f2376o = new C.d(new A0.a(12));

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C.d f2377p = new C.d(new A0.a(13));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Z f2378j;
    public int m;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p028k1.c f2380l = new p028k1.c(5);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2379k = true;

    @Override // T.r
    public final synchronized o[] a() {
        return d(Uri.EMPTY, new HashMap());
    }

    public final void b(int i2, ArrayList arrayList) {
        int i3 = 0;
        switch (i2) {
            case 0:
                arrayList.add(new C0177a());
                break;
            case 1:
                arrayList.add(new C0179c());
                break;
            case 2:
                arrayList.add(new C0180d(0));
                break;
            case 3:
                arrayList.add(new U.a());
                break;
            case 4:
                o oVarW = f2376o.W(0);
                if (oVarW == null) {
                    arrayList.add(new Y.c());
                } else {
                    arrayList.add(oVarW);
                }
                break;
            case 5:
                arrayList.add(new Z.b());
                break;
            case 6:
                arrayList.add(new p030l0.d(this.f2380l, this.f2379k ? 0 : 2));
                break;
            case 7:
                arrayList.add(new p032m0.d(0));
                break;
            case 8:
                p028k1.c cVar = this.f2380l;
                int i4 = this.f2379k ? 0 : 32;
                S0.G g2 = S0.I.f2152k;
                arrayList.add(new p035n0.k(cVar, i4, null, null, Z.f2178n, null));
                arrayList.add(new p035n0.n(this.f2380l, this.f2379k ? 0 : 16));
                break;
            case 9:
                arrayList.add(new p038o0.d());
                break;
            case 10:
                arrayList.add(new p060z0.z());
                break;
            case 11:
                if (this.f2378j == null) {
                    S0.G g3 = S0.I.f2152k;
                    this.f2378j = Z.f2178n;
                }
                arrayList.add(new p060z0.C(1, !this.f2379k ? 1 : 0, this.f2380l, new p044r.t(0L), new E.B(i3, this.f2378j)));
                break;
            case 12:
                arrayList.add(new A0.e());
                break;
            case 14:
                arrayList.add(new X.a(this.m));
                break;
            case 15:
                o oVarW2 = f2377p.W(new Object[0]);
                if (oVarW2 != null) {
                    arrayList.add(oVarW2);
                }
                break;
            case 16:
                arrayList.add(new V.b(!this.f2379k ? 1 : 0, this.f2380l));
                break;
            case 17:
                arrayList.add(new X.a(1, (byte) 0));
                break;
            case 18:
                arrayList.add(new B0.a(0));
                break;
            case 19:
                arrayList.add(new X.a(0, (byte) 0));
                break;
            case 20:
                arrayList.add(new B0.a(2));
                break;
            case 21:
                arrayList.add(new B0.a(1));
                break;
        }
    }

    @Override // T.r
    public final synchronized o[] d(Uri uri, Map map) {
        ArrayList arrayList;
        try {
            int[] iArr = f2375n;
            arrayList = new ArrayList(21);
            List list = (List) map.get("Content-Type");
            int iN = p012e1.d.n((list == null || list.isEmpty()) ? null : (String) list.get(0));
            if (iN != -1) {
                b(iN, arrayList);
            }
            int iO = p012e1.d.o(uri);
            if (iO != -1 && iO != iN) {
                b(iO, arrayList);
            }
            for (int i2 = 0; i2 < 21; i2++) {
                int i3 = iArr[i2];
                if (i3 != iN && i3 != iO) {
                    b(i3, arrayList);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (o[]) arrayList.toArray(new o[arrayList.size()]);
    }
}
