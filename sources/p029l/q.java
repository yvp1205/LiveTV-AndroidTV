package p029l;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f3526a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            int i2 = n.f3523q;
        } else {
            int i3 = o.f3524b;
        }
    }

    public q(WindowInsets windowInsets) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            this.f3526a = new n(this, windowInsets);
            return;
        }
        if (i2 >= 29) {
            this.f3526a = new m(this, windowInsets);
        } else if (i2 >= 28) {
            this.f3526a = new l(this, windowInsets);
        } else {
            this.f3526a = new k(this, windowInsets);
        }
    }

    public static q a(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        q qVar = new q(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            int i2 = d.f3503a;
            q qVarA = c.a(view);
            o oVar = qVar.f3526a;
            oVar.o(qVarA);
            oVar.d(view.getRootView());
        }
        return qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            return Objects.equals(this.f3526a, ((q) obj).f3526a);
        }
        return false;
    }

    public final int hashCode() {
        o oVar = this.f3526a;
        if (oVar == null) {
            return 0;
        }
        return oVar.hashCode();
    }

    public q() {
        this.f3526a = new o(this);
    }
}
