package O;

import java.util.Objects;
import p037o.V;
import p052v.g0;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g0[] f1778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t[] f1779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V f1780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1781e;

    public x(g0[] g0VarArr, t[] tVarArr, V v2, Object obj) {
        p044r.k.c(g0VarArr.length == tVarArr.length);
        this.f1778b = g0VarArr;
        this.f1779c = (t[]) tVarArr.clone();
        this.f1780d = v2;
        this.f1781e = obj;
        this.f1777a = g0VarArr.length;
    }

    public final boolean a(x xVar, int i2) {
        if (xVar == null) {
            return false;
        }
        g0 g0Var = this.f1778b[i2];
        g0 g0Var2 = xVar.f1778b[i2];
        int i3 = p044r.w.f4543a;
        return Objects.equals(g0Var, g0Var2) && Objects.equals(this.f1779c[i2], xVar.f1779c[i2]);
    }

    public final boolean b(int i2) {
        return this.f1778b[i2] != null;
    }
}
