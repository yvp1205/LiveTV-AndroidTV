package p052v;

import I.g;
import L.C;
import android.util.Pair;
import w.c;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f5096j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ X f5097k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Pair f5098l;
    public final /* synthetic */ g m;

    public /* synthetic */ U(X x2, Pair pair, g gVar, int i2) {
        this.f5096j = i2;
        this.f5097k = x2;
        this.f5098l = pair;
        this.m = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5096j) {
            case 0:
                c cVar = this.f5097k.f5109b.f5128h;
                Pair pair = this.f5098l;
                int iIntValue = ((Integer) pair.first).intValue();
                C c2 = (C) pair.second;
                c2.getClass();
                cVar.A(iIntValue, c2, this.m);
                break;
            default:
                c cVar2 = this.f5097k.f5109b.f5128h;
                Pair pair2 = this.f5098l;
                cVar2.B(((Integer) pair2.first).intValue(), (C) pair2.second, this.m);
                break;
        }
    }
}
