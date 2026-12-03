package p045r0;

import p042q0.i;

/* JADX INFO: loaded from: classes.dex */
public final class g extends i implements Comparable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f4636t;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        g gVar = (g) obj;
        if (g(4) != gVar.g(4)) {
            return g(4) ? 1 : -1;
        }
        long j2 = this.f4876p - gVar.f4876p;
        if (j2 == 0) {
            j2 = this.f4636t - gVar.f4636t;
            if (j2 == 0) {
                return 0;
            }
        }
        return j2 > 0 ? 1 : -1;
    }
}
