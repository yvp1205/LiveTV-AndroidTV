package p029l;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class l extends k {
    public l(q qVar, WindowInsets windowInsets) {
        super(qVar, windowInsets);
    }

    @Override // p029l.o
    public q a() {
        return q.a(null, this.f3515c.consumeDisplayCutout());
    }

    @Override // p029l.o
    public b e() {
        DisplayCutout displayCutout = this.f3515c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new b(displayCutout);
    }

    @Override // p029l.j, p029l.o
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Objects.equals(this.f3515c, lVar.f3515c) && Objects.equals(this.f3519g, lVar.f3519g);
    }

    @Override // p029l.o
    public int hashCode() {
        return this.f3515c.hashCode();
    }
}
