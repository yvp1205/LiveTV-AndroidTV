package p052v;

import B.p;
import I.g;
import L.C;
import L.C0064u;
import T.C0101d;
import android.media.AudioTrack;
import android.os.Handler;
import android.util.Pair;
import p055x.v;
import p055x.x;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f5099j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f5100k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f5101l;
    public final /* synthetic */ Object m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f5102n;

    public /* synthetic */ V(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f5099j = i2;
        this.f5100k = obj;
        this.f5101l = obj2;
        this.m = obj3;
        this.f5102n = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5099j) {
            case 0:
                X x2 = (X) this.f5100k;
                Pair pair = (Pair) this.f5101l;
                x2.f5109b.f5128h.u(((Integer) pair.first).intValue(), (C) pair.second, (C0064u) this.m, (g) this.f5102n);
                return;
            case 1:
                X x3 = (X) this.f5100k;
                Pair pair2 = (Pair) this.f5101l;
                x3.f5109b.f5128h.r(((Integer) pair2.first).intValue(), (C) pair2.second, (C0064u) this.m, (g) this.f5102n);
                return;
            case 2:
                X x4 = (X) this.f5100k;
                Pair pair3 = (Pair) this.f5101l;
                x4.f5109b.f5128h.s(((Integer) pair3.first).intValue(), (C) pair3.second, (C0064u) this.m, (g) this.f5102n);
                return;
            default:
                AudioTrack audioTrack = (AudioTrack) this.f5100k;
                x xVar = (x) this.f5101l;
                Handler handler = (Handler) this.m;
                C0101d c0101d = (C0101d) this.f5102n;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (xVar != null && handler.getLooper().getThread().isAlive()) {
                        handler.post(new p(12, xVar, c0101d));
                    }
                    synchronized (v.f5568j0) {
                        try {
                            int i2 = v.f5570l0 - 1;
                            v.f5570l0 = i2;
                            if (i2 == 0) {
                                v.f5569k0.shutdown();
                                v.f5569k0 = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return;
                } catch (Throwable th2) {
                    if (xVar != null && handler.getLooper().getThread().isAlive()) {
                        handler.post(new p(12, xVar, c0101d));
                    }
                    synchronized (v.f5568j0) {
                        try {
                            int i3 = v.f5570l0 - 1;
                            v.f5570l0 = i3;
                            if (i3 == 0) {
                                v.f5569k0.shutdown();
                                v.f5569k0 = null;
                            }
                            throw th2;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
        }
    }
}
