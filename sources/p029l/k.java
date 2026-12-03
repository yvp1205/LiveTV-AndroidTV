package p029l;

import android.view.WindowInsets;
import p019h.a;

/* JADX INFO: loaded from: classes.dex */
public class k extends j {
    public a m;

    public k(q qVar, WindowInsets windowInsets) {
        super(qVar, windowInsets);
        this.m = null;
    }

    @Override // p029l.o
    public q b() {
        return q.a(null, this.f3515c.consumeStableInsets());
    }

    @Override // p029l.o
    public q c() {
        return q.a(null, this.f3515c.consumeSystemWindowInsets());
    }

    @Override // p029l.o
    public final a g() {
        if (this.m == null) {
            WindowInsets windowInsets = this.f3515c;
            this.m = a.a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.m;
    }

    @Override // p029l.o
    public boolean k() {
        return this.f3515c.isConsumed();
    }

    @Override // p029l.o
    public void p(a aVar) {
        this.m = aVar;
    }
}
