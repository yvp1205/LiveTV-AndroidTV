package R;

import android.os.Handler;
import p037o.Y;
import p052v.C0155g;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f2117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p052v.A f2118b;

    public /* synthetic */ y(Handler handler, p052v.A a2) {
        this.f2117a = handler;
        this.f2118b = a2;
    }

    public void a(C0155g c0155g) {
        synchronized (c0155g) {
        }
        Handler handler = this.f2117a;
        if (handler != null) {
            handler.post(new B.p(11, this, c0155g));
        }
    }

    public void b(Y y2) {
        Handler handler = this.f2117a;
        if (handler != null) {
            handler.post(new B.p(6, this, y2));
        }
    }
}
