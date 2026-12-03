package M;

import android.util.SparseBooleanArray;
import p001a1.x;
import p037o.C0134l;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1472b = new SparseBooleanArray();

    public void a(int i2) {
        p044r.k.g(!this.f1471a);
        ((SparseBooleanArray) this.f1472b).append(i2, true);
    }

    public C0134l b() {
        p044r.k.g(!this.f1471a);
        this.f1471a = true;
        return new C0134l((SparseBooleanArray) this.f1472b);
    }

    public void c(boolean z2) {
        if (this.f1471a) {
            throw new IllegalStateException("The onKeyEventHandledCallback should be called exactly once.");
        }
        this.f1471a = true;
        x xVar = (x) this.f1472b;
        int i2 = xVar.f2669b - 1;
        xVar.f2669b = i2;
        boolean z3 = z2 | xVar.f2670c;
        xVar.f2670c = z3;
        if (i2 != 0 || z3) {
            return;
        }
        xVar.f2671d.r(xVar.f2668a);
    }
}
