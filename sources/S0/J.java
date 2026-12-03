package S0;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class J extends AbstractC0088p implements Serializable {
    public final transient e0 m;

    public J(e0 e0Var, int i2) {
        this.m = e0Var;
    }

    @Override // S0.AbstractC0087o
    public final boolean b(Object obj) {
        return obj != null && super.b(obj);
    }

    @Override // S0.AbstractC0087o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public e0 a() {
        return this.m;
    }

    public final I d(String str) {
        I i2 = (I) this.m.get(str);
        if (i2 != null) {
            return i2;
        }
        G g2 = I.f2152k;
        return Z.f2178n;
    }
}
