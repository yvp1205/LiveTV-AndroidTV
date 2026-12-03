package p042q0;

import L.C;
import java.util.HashMap;
import p044r.c;
import p044r.g;
import p044r.k;
import p044r.o;
import w.a;
import w.h;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements c, g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4437j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f4438k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f4439l;

    public /* synthetic */ m(n nVar, long j2, int i2) {
        this.f4439l = nVar;
        this.f4438k = j2;
        this.f4437j = i2;
    }

    @Override // p044r.c
    public void accept(Object obj) {
        n nVar = (n) this.f4439l;
        a aVar = (a) obj;
        k.h(nVar.f4447h);
        byte[] bArrG = p028k1.c.g(aVar.f4411c, aVar.f4409a);
        o oVar = nVar.f4442c;
        oVar.getClass();
        oVar.E(bArrG, bArrG.length);
        nVar.f4440a.c(oVar, bArrG.length, 0);
        long j2 = aVar.f4410b;
        long j3 = this.f4438k;
        if (j2 == -9223372036854775807L) {
            k.g(nVar.f4447h.f4144s == Long.MAX_VALUE);
        } else {
            long j4 = nVar.f4447h.f4144s;
            j3 = j4 == Long.MAX_VALUE ? j3 + j2 : j2 + j4;
        }
        nVar.f4440a.d(j3, this.f4437j, bArrG.length, 0, null);
    }

    @Override // p044r.g
    public void b(Object obj) {
        a aVar = (a) this.f4439l;
        h hVar = (h) obj;
        HashMap map = hVar.f5351g;
        HashMap map2 = hVar.f5352h;
        C c2 = aVar.f5311d;
        if (c2 != null) {
            String strC = hVar.f5346b.c(aVar.f5309b, c2);
            Long l2 = (Long) map2.get(strC);
            Long l3 = (Long) map.get(strC);
            map2.put(strC, Long.valueOf((l2 == null ? 0L : l2.longValue()) + this.f4438k));
            map.put(strC, Long.valueOf((l3 != null ? l3.longValue() : 0L) + ((long) this.f4437j)));
        }
    }

    public /* synthetic */ m(a aVar, int i2, long j2, long j3) {
        this.f4439l = aVar;
        this.f4437j = i2;
        this.f4438k = j2;
    }
}
