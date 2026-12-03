package p029l;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public final class n extends m {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f3523q = 0;

    static {
        q.a(null, WindowInsets.CONSUMED);
    }

    public n(q qVar, WindowInsets windowInsets) {
        super(qVar, windowInsets);
    }

    @Override // p029l.j, p029l.o
    public boolean m(int i2) {
        return this.f3515c.isVisible(p.a(i2));
    }

    @Override // p029l.j, p029l.o
    public final void d(View view) {
    }
}
