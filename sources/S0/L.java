package S0;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class L extends C {
    @Override // S0.C
    public final C b(Object obj) {
        obj.getClass();
        a(obj);
        return this;
    }

    public final M f() {
        int i2 = this.f2142b;
        if (i2 == 0) {
            int i3 = M.f2156l;
            return f0.f2207s;
        }
        if (i2 != 1) {
            M mI = M.i(i2, this.f2141a);
            this.f2142b = mI.size();
            this.f2143c = true;
            return mI;
        }
        Object obj = this.f2141a[0];
        Objects.requireNonNull(obj);
        int i4 = M.f2156l;
        return new l0(obj);
    }
}
