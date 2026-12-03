package R;

import p037o.Y;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2035j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ z f2036k;

    public /* synthetic */ k(l lVar, z zVar, int i2) {
        this.f2035j = i2;
        this.f2036k = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2035j) {
            case 0:
                this.f2036k.getClass();
                break;
            case 1:
                this.f2036k.f();
                break;
            default:
                this.f2036k.h();
                break;
        }
    }

    public /* synthetic */ k(l lVar, z zVar, Y y2) {
        this.f2035j = 0;
        this.f2036k = zVar;
    }
}
