package O;

import p037o.C0136n;
import p037o.P;
import p052v.AbstractC0154f;

/* JADX INFO: loaded from: classes.dex */
public final class g extends p implements Comparable {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f1705n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f1706o;

    public g(int i2, P p2, int i3, j jVar, int i4) {
        int i5;
        super(i2, p2, i3);
        this.f1705n = AbstractC0154f.m(i4, jVar.f1724w) ? 1 : 0;
        C0136n c0136n = this.m;
        int i6 = c0136n.f4146u;
        int i7 = -1;
        if (i6 != -1 && (i5 = c0136n.f4147v) != -1) {
            i7 = i6 * i5;
        }
        this.f1706o = i7;
    }

    @Override // O.p
    public final int a() {
        return this.f1705n;
    }

    @Override // O.p
    public final /* bridge */ /* synthetic */ boolean b(p pVar) {
        return false;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f1706o, ((g) obj).f1706o);
    }
}
