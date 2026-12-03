package p029l;

import android.view.WindowInsets;
import p019h.a;

/* JADX INFO: loaded from: classes.dex */
public class m extends l {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a f3520n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f3521o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public a f3522p;

    public m(q qVar, WindowInsets windowInsets) {
        super(qVar, windowInsets);
        this.f3520n = null;
        this.f3521o = null;
        this.f3522p = null;
    }

    @Override // p029l.o
    public a f() {
        if (this.f3521o == null) {
            this.f3521o = a.b(this.f3515c.getMandatorySystemGestureInsets());
        }
        return this.f3521o;
    }

    @Override // p029l.o
    public a h() {
        if (this.f3520n == null) {
            this.f3520n = a.b(this.f3515c.getSystemGestureInsets());
        }
        return this.f3520n;
    }

    @Override // p029l.o
    public a j() {
        if (this.f3522p == null) {
            this.f3522p = a.b(this.f3515c.getTappableElementInsets());
        }
        return this.f3522p;
    }

    @Override // p029l.k, p029l.o
    public void p(a aVar) {
    }
}
