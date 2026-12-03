package w;

import L.C;
import p037o.N;
import p037o.O;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f5330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C f5331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e f5334g;

    public d(e eVar, String str, int i2, C c2) {
        this.f5334g = eVar;
        this.f5328a = str;
        this.f5329b = i2;
        this.f5330c = c2 == null ? -1L : c2.f1183d;
        if (c2 == null || !c2.b()) {
            return;
        }
        this.f5331d = c2;
    }

    public final boolean a(a aVar) {
        C c2 = aVar.f5311d;
        O o2 = aVar.f5309b;
        if (c2 == null) {
            return this.f5329b != aVar.f5310c;
        }
        long j2 = this.f5330c;
        if (j2 == -1) {
            return false;
        }
        if (c2.f1183d > j2) {
            return true;
        }
        C c3 = this.f5331d;
        if (c3 == null) {
            return false;
        }
        int i2 = c3.f1181b;
        int iB = o2.b(c2.f1180a);
        int iB2 = o2.b(c3.f1180a);
        if (c2.f1183d < c3.f1183d || iB < iB2) {
            return false;
        }
        if (iB > iB2) {
            return true;
        }
        if (!c2.b()) {
            int i3 = c2.f1184e;
            return i3 == -1 || i3 > i2;
        }
        int i4 = c2.f1181b;
        int i5 = c2.f1182c;
        if (i4 <= i2) {
            return i4 == i2 && i5 > c3.f1182c;
        }
        return true;
    }

    public final boolean b(O o2, O o3) {
        C c2;
        int i2 = this.f5329b;
        if (i2 < o2.o()) {
            e eVar = this.f5334g;
            N n2 = eVar.f5337a;
            o2.n(i2, n2);
            int i3 = n2.f3989n;
            while (true) {
                if (i3 > n2.f3990o) {
                    i2 = -1;
                    break;
                }
                int iB = o3.b(o2.l(i3));
                if (iB != -1) {
                    i2 = o3.f(iB, eVar.f5338b, false).f3970c;
                    break;
                }
                i3++;
            }
        } else if (i2 >= o3.o()) {
            i2 = -1;
            break;
        }
        this.f5329b = i2;
        return i2 != -1 && ((c2 = this.f5331d) == null || o3.b(c2.f1180a) != -1);
    }
}
