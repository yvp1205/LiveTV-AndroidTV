package p055x;

import p035n0.c;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f5483d = new c().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5486c;

    public f(c cVar) {
        this.f5484a = cVar.f3785a;
        this.f5485b = cVar.f3786b;
        this.f5486c = cVar.f3787c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return this.f5484a == fVar.f5484a && this.f5485b == fVar.f5485b && this.f5486c == fVar.f5486c;
    }

    public final int hashCode() {
        return ((this.f5484a ? 1 : 0) << 2) + ((this.f5485b ? 1 : 0) << 1) + (this.f5486c ? 1 : 0);
    }
}
