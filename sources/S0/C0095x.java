package S0;

import java.util.Comparator;

/* JADX INFO: renamed from: S0.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0095x extends AbstractC0097z {
    public static AbstractC0097z f(int i2) {
        if (i2 < 0) {
            return AbstractC0097z.f2256b;
        }
        return i2 > 0 ? AbstractC0097z.f2257c : AbstractC0097z.f2255a;
    }

    @Override // S0.AbstractC0097z
    public final AbstractC0097z a(int i2, int i3) {
        return f(Integer.compare(i2, i3));
    }

    @Override // S0.AbstractC0097z
    public final AbstractC0097z b(Object obj, Object obj2, Comparator comparator) {
        return f(comparator.compare(obj, obj2));
    }

    @Override // S0.AbstractC0097z
    public final AbstractC0097z c(boolean z2, boolean z3) {
        return f(Boolean.compare(z2, z3));
    }

    @Override // S0.AbstractC0097z
    public final AbstractC0097z d(boolean z2, boolean z3) {
        return f(Boolean.compare(z3, z2));
    }

    @Override // S0.AbstractC0097z
    public final int e() {
        return 0;
    }
}
