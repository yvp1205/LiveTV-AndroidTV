package C0;

import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f392j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f393k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f394l;
    public final /* synthetic */ Object m;

    public /* synthetic */ a(Object obj, int i2, Object obj2, int i3) {
        this.f392j = i3;
        this.f394l = obj;
        this.f393k = i2;
        this.m = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f392j) {
            case 0:
                ((e) ((b) this.f394l).f397c).v(this.f393k, this.m);
                break;
            default:
                CopyOnWriteArraySet<p044r.i> copyOnWriteArraySet = (CopyOnWriteArraySet) this.f394l;
                p044r.g gVar = (p044r.g) this.m;
                for (p044r.i iVar : copyOnWriteArraySet) {
                    if (!iVar.f4506d) {
                        int i2 = this.f393k;
                        if (i2 != -1) {
                            iVar.f4504b.a(i2);
                        }
                        iVar.f4505c = true;
                        gVar.b(iVar.f4503a);
                    }
                }
                break;
        }
    }
}
