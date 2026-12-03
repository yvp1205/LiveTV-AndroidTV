package androidx.lifecycle;

import B.r;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class m implements i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final m f2702i = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2704b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f2707e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2705c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2706d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f2708f = new j(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f2709g = new r(this, 5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final A.c f2710h = new A.c(this, 27);

    @Override // androidx.lifecycle.i
    public final j a() {
        return this.f2708f;
    }

    public final void b() {
        int i2 = this.f2704b + 1;
        this.f2704b = i2;
        if (i2 == 1) {
            if (this.f2705c) {
                this.f2708f.a(d.ON_RESUME);
                this.f2705c = false;
            } else {
                Handler handler = this.f2707e;
                E1.h.b(handler);
                handler.removeCallbacks(this.f2709g);
            }
        }
    }
}
