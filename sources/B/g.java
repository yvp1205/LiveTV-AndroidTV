package B;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g extends M.b {
    public final List m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f80n;

    public g(long j2, List list) {
        super(0L, list.size() - 1);
        this.f80n = j2;
        this.m = list;
    }

    @Override // M.o
    public final long b() {
        a();
        C.h hVar = (C.h) this.m.get((int) this.f1464l);
        return this.f80n + hVar.f287n + hVar.f286l;
    }

    @Override // M.o
    public final long u() {
        a();
        return this.f80n + ((C.h) this.m.get((int) this.f1464l)).f287n;
    }
}
