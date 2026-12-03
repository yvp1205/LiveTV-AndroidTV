package io.flutter.plugin.platform;

import java.util.Arrays;
import p037o.C0125c;
import p052v.C0152d;
import p052v.C0153e;
import p052v.C0167t;
import p052v.J;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3150j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f3151k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f3152l;

    public /* synthetic */ e(int i2, int i3, Object obj) {
        this.f3150j = i3;
        this.f3152l = obj;
        this.f3151k = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0125c c0125c;
        switch (this.f3150j) {
            case 0:
                C.d dVar = (C.d) ((f) this.f3152l).f3154b.m;
                if ((this.f3151k & 4) != 0) {
                    ((p031l1.i) dVar.f275k).a("SystemChrome.systemUIChange", Arrays.asList(Boolean.FALSE), null);
                } else {
                    ((p031l1.i) dVar.f275k).a("SystemChrome.systemUIChange", Arrays.asList(Boolean.TRUE), null);
                }
                break;
            case 1:
                C0153e c0153e = ((C0152d) this.f3152l).f5156b;
                int i2 = this.f3151k;
                if (i2 == -3 || i2 == -2) {
                    if (i2 != -2 && ((c0125c = c0153e.f5160d) == null || c0125c.f4054a != 1)) {
                        c0153e.c(4);
                    } else {
                        p052v.A a2 = c0153e.f5159c;
                        if (a2 != null) {
                            p052v.D d2 = a2.f4925a;
                            d2.A(0, 1, d2.o());
                        }
                        c0153e.c(3);
                    }
                } else if (i2 == -1) {
                    p052v.A a3 = c0153e.f5159c;
                    if (a3 != null) {
                        p052v.D d3 = a3.f4925a;
                        d3.A(-1, 2, d3.o());
                    }
                    c0153e.a();
                    c0153e.c(1);
                } else if (i2 == 1) {
                    c0153e.c(2);
                    p052v.A a4 = c0153e.f5159c;
                    if (a4 != null) {
                        p052v.D d4 = a4.f4925a;
                        d4.A(1, 1, d4.o());
                    }
                } else {
                    B.z.k(i2, "Unknown focus change type: ", "AudioFocusManager");
                }
                break;
            default:
                J j2 = (J) this.f3152l;
                w.c cVar = j2.f5008G;
                int i3 = j2.f5031j[this.f3151k].f5175k;
                cVar.J(cVar.I(), 1033, new C0167t(20));
                break;
        }
    }

    public /* synthetic */ e(J j2, int i2, boolean z2) {
        this.f3150j = 2;
        this.f3152l = j2;
        this.f3151k = i2;
    }
}
