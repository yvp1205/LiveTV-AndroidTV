package N1;

import M1.r;

/* JADX INFO: loaded from: classes.dex */
public final class a extends y1.b {
    public r m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f1636n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ b f1637o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1638p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, y1.b bVar2) {
        super(bVar2);
        this.f1637o = bVar;
    }

    @Override // y1.b
    public final Object d(Object obj) {
        this.f1636n = obj;
        this.f1638p |= Integer.MIN_VALUE;
        return this.f1637o.b(null, this);
    }
}
