package p043q1;

import Z.d;
import java.util.HashMap;
import p037o.E;
import p037o.H;
import p052v.D;
import p052v.InterfaceC0164p;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4448a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4449b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0164p f4450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f4451d;

    public a(InterfaceC0164p interfaceC0164p, p pVar) {
        this.f4450c = interfaceC0164p;
        this.f4451d = pVar;
    }

    @Override // p037o.H
    public final void D(boolean z2) {
        HashMap map = new HashMap();
        map.put("event", "isPlayingStateUpdate");
        map.put("isPlaying", Boolean.valueOf(z2));
        this.f4451d.f4480a.c(map);
    }

    public abstract void g();

    public final void r(boolean z2) {
        n nVar = this.f4451d.f4480a;
        if (this.f4448a == z2) {
            return;
        }
        this.f4448a = z2;
        if (z2) {
            HashMap map = new HashMap();
            map.put("event", "bufferingStart");
            nVar.c(map);
        } else {
            HashMap map2 = new HashMap();
            map2.put("event", "bufferingEnd");
            nVar.c(map2);
        }
    }

    @Override // p037o.H
    public final void t(int i2) {
        n nVar = this.f4451d.f4480a;
        if (i2 == 2) {
            r(true);
            long jE = ((D) this.f4450c).e();
            HashMap map = new HashMap();
            map.put("event", "bufferingUpdate");
            map.put("position", Long.valueOf(jE));
            nVar.c(map);
        } else if (i2 != 3) {
            if (i2 == 4) {
                HashMap map2 = new HashMap();
                map2.put("event", "completed");
                nVar.c(map2);
            }
        } else if (!this.f4449b) {
            this.f4449b = true;
            g();
        }
        if (i2 != 2) {
            r(false);
        }
    }

    @Override // p037o.H
    public final void y(E e2) {
        r(false);
        if (e2.f3949j != 1002) {
            this.f4451d.f4480a.a("Video player had error " + e2);
            return;
        }
        Object obj = this.f4450c;
        d dVar = (d) obj;
        dVar.getClass();
        dVar.c(-9223372036854775807L, ((D) dVar).i());
        ((D) obj).u();
    }
}
