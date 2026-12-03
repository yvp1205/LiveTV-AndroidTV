package A;

import B.p;
import L.C;
import L.C0064u;
import L.E;
import L.F;
import L.G;
import L.H;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
import p037o.C0136n;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f5b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f6c;

    public /* synthetic */ f(CopyOnWriteArrayList copyOnWriteArrayList, int i2, C c2) {
        this.f6c = copyOnWriteArrayList;
        this.f4a = i2;
        this.f5b = c2;
    }

    public void a(p044r.c cVar) {
        for (H h2 : this.f6c) {
            w.N(h2.f1195a, new p(4, cVar, h2.f1196b));
        }
    }

    public void b(int i2, C0136n c0136n, int i3, Object obj, long j2) {
        a(new F(0, this, new I.g(1, i2, c0136n, i3, obj, w.V(j2), -9223372036854775807L)));
    }

    public void c(C0064u c0064u, int i2, int i3, C0136n c0136n, int i4, Object obj, long j2, long j3) {
        a(new E(this, c0064u, new I.g(i2, i3, c0136n, i4, obj, w.V(j2), w.V(j3)), 2));
    }

    public void d(C0064u c0064u, int i2) {
        e(c0064u, i2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public void e(C0064u c0064u, int i2, int i3, C0136n c0136n, int i4, Object obj, long j2, long j3) {
        a(new E(this, c0064u, new I.g(i2, i3, c0136n, i4, obj, w.V(j2), w.V(j3)), 1));
    }

    public void f(C0064u c0064u, int i2, int i3, C0136n c0136n, int i4, Object obj, long j2, long j3, IOException iOException, boolean z2) {
        a(new G(this, c0064u, new I.g(i2, i3, c0136n, i4, obj, w.V(j2), w.V(j3)), iOException, z2));
    }

    public void g(C0064u c0064u, int i2, IOException iOException, boolean z2) {
        f(c0064u, i2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z2);
    }

    public void h(C0064u c0064u, int i2, int i3, C0136n c0136n, int i4, Object obj, long j2, long j3) {
        a(new E(this, c0064u, new I.g(i2, i3, c0136n, i4, obj, w.V(j2), w.V(j3)), 0));
    }
}
