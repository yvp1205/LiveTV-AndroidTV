package L;

import p037o.C0124b;
import p037o.C0144w;

/* JADX INFO: renamed from: L.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0067x extends p037o.O {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0144w f1447b;

    public C0067x(C0144w c0144w) {
        this.f1447b = c0144w;
    }

    @Override // p037o.O
    public final int b(Object obj) {
        return obj == C0066w.f1444e ? 0 : -1;
    }

    @Override // p037o.O
    public final p037o.M f(int i2, p037o.M m, boolean z2) {
        m.h(z2 ? 0 : null, z2 ? C0066w.f1444e : null, 0, -9223372036854775807L, 0L, C0124b.f4049c, true);
        return m;
    }

    @Override // p037o.O
    public final int h() {
        return 1;
    }

    @Override // p037o.O
    public final Object l(int i2) {
        return C0066w.f1444e;
    }

    @Override // p037o.O
    public final p037o.N m(int i2, p037o.N n2, long j2) {
        Object obj = p037o.N.f3975q;
        n2.b(this.f1447b, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0L);
        n2.f3987k = true;
        return n2;
    }

    @Override // p037o.O
    public final int o() {
        return 1;
    }
}
