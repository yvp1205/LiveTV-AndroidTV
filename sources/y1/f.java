package y1;

import E1.h;
import E1.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends b implements E1.f {
    public final int m;

    public f(w1.d dVar) {
        super(dVar);
        this.m = 2;
    }

    @Override // E1.f
    public final int e() {
        return this.m;
    }

    @Override // y1.b
    public final String toString() {
        if (this.f5831j != null) {
            return super.toString();
        }
        l.f627a.getClass();
        String string = getClass().getGenericInterfaces()[0].toString();
        if (string.startsWith("kotlin.jvm.functions.")) {
            string = string.substring(21);
        }
        h.d(string, "renderLambdaToString(...)");
        return string;
    }
}
