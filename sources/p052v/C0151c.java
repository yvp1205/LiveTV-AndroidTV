package p052v;

import L.C0061q;
import O.r;
import P.g;
import R0.h;
import S0.Z;
import T.m;
import android.content.Context;
import android.media.AudioManager;
import p031l1.n;

/* JADX INFO: renamed from: v.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0151c implements h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f5153j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Context f5154k;

    public /* synthetic */ C0151c(Context context, int i2) {
        this.f5153j = i2;
        this.f5154k = context;
    }

    @Override // R0.h
    public final Object get() {
        P.h hVar;
        switch (this.f5153j) {
            case 0:
                AudioManager audioManager = (AudioManager) this.f5154k.getApplicationContext().getSystemService("audio");
                audioManager.getClass();
                return audioManager;
            case 1:
                return new C0160l(this.f5154k);
            case 2:
                Context context = this.f5154k;
                return new C0061q(new n(context, 4), new m());
            case 3:
                return new r(this.f5154k);
            default:
                Context context2 = this.f5154k;
                Z z2 = P.h.f1814n;
                synchronized (P.h.class) {
                    try {
                        if (P.h.f1820t == null) {
                            g gVar = new g(context2);
                            P.h.f1820t = new P.h(gVar.f1809a, gVar.f1810b, gVar.f1811c, gVar.f1812d, gVar.f1813e);
                        }
                        hVar = P.h.f1820t;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return hVar;
        }
    }
}
