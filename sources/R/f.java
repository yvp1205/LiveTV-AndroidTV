package R;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
import p037o.Y;
import p052v.C0161m;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Handler.Callback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f1982j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ g f1983k;

    public f(g gVar, E.n nVar) {
        this.f1983k = gVar;
        Handler handlerM = p044r.w.m(this);
        this.f1982j = handlerM;
        nVar.w(this, handlerM);
    }

    public final void a(long j2) {
        Surface surface;
        g gVar = this.f1983k;
        if (this != gVar.f2015q1 || gVar.f575T == null) {
            return;
        }
        if (j2 == Long.MAX_VALUE) {
            gVar.f556E0 = true;
            return;
        }
        try {
            y yVar = gVar.f1989N0;
            gVar.w0(j2);
            Y y2 = gVar.f2011l1;
            if (!y2.equals(Y.f4039d) && !y2.equals(gVar.f2012m1)) {
                gVar.f2012m1 = y2;
                yVar.b(y2);
            }
            gVar.f560G0.f5204e++;
            r rVar = gVar.f1991Q0;
            boolean z2 = rVar.f2071d != 3;
            rVar.f2071d = 3;
            rVar.f2078k.getClass();
            rVar.f2073f = p044r.w.J(SystemClock.elapsedRealtime());
            if (z2 && (surface = gVar.f1999Y0) != null) {
                Handler handler = yVar.f2117a;
                if (handler != null) {
                    handler.post(new x(yVar, surface, SystemClock.elapsedRealtime()));
                }
                gVar.f2002b1 = true;
            }
            gVar.d0(j2);
        } catch (C0161m e2) {
            gVar.f558F0 = e2;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i2 = message.arg1;
        int i3 = message.arg2;
        int i4 = p044r.w.f4543a;
        a(((((long) i2) & 4294967295L) << 32) | (4294967295L & ((long) i3)));
        return true;
    }
}
