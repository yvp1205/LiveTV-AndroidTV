package p052v;

import p037o.H;
import p037o.I;
import p044r.g;
import w.a;
import w.h;

/* JADX INFO: renamed from: v.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0170w implements g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f5287j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f5288k;

    public /* synthetic */ C0170w(int i2) {
        this.f5288k = i2;
    }

    @Override // p044r.g
    public final void b(Object obj) {
        switch (this.f5287j) {
            case 0:
                ((H) obj).i(this.f5288k);
                break;
            default:
                h hVar = (h) obj;
                hVar.getClass();
                int i2 = this.f5288k;
                if (i2 == 1) {
                    hVar.f5364u = true;
                }
                hVar.f5355k = i2;
                break;
        }
    }

    public /* synthetic */ C0170w(a aVar, int i2, I i3, I i4) {
        this.f5288k = i2;
    }
}
