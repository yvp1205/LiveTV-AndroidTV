package p052v;

import H.p;
import p037o.C0135m;
import p037o.C0136n;
import p037o.H;
import p037o.Y;
import p044r.g;
import w.a;
import w.h;

/* JADX INFO: renamed from: v.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0172y implements g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f5292j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Y f5293k;

    public /* synthetic */ C0172y(Y y2) {
        this.f5293k = y2;
    }

    @Override // p044r.g
    public final void b(Object obj) {
        switch (this.f5292j) {
            case 0:
                ((H) obj).c(this.f5293k);
                break;
            default:
                h hVar = (h) obj;
                p pVar = hVar.f5358o;
                Y y2 = this.f5293k;
                if (pVar != null) {
                    C0136n c0136n = (C0136n) pVar.f803k;
                    if (c0136n.f4147v == -1) {
                        C0135m c0135mA = c0136n.a();
                        c0135mA.f4107t = y2.f4040a;
                        c0135mA.f4108u = y2.f4041b;
                        hVar.f5358o = new p(new C0136n(c0135mA), pVar.f802j, (String) pVar.f804l);
                    }
                }
                int i2 = y2.f4040a;
                break;
        }
    }

    public /* synthetic */ C0172y(a aVar, Y y2) {
        this.f5293k = y2;
    }
}
