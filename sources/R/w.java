package R;

import L.C;
import p052v.C0167t;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2112j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ y f2113k;

    public /* synthetic */ w(y yVar, int i2, long j2) {
        this.f2112j = 1;
        this.f2113k = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f2112j;
        y yVar = this.f2113k;
        switch (i2) {
            case 0:
                p052v.A a2 = yVar.f2118b;
                int i3 = p044r.w.f4543a;
                w.c cVar = a2.f4925a.f4973r;
                cVar.J(cVar.I(), 1016, new w.b(3));
                break;
            case 1:
                p052v.A a3 = yVar.f2118b;
                int i4 = p044r.w.f4543a;
                w.c cVar2 = a3.f4925a.f4973r;
                cVar2.J(cVar2.F((C) cVar2.f5322d.f526e), 1018, new C0167t(17));
                break;
            case 2:
                p052v.A a4 = yVar.f2118b;
                int i5 = p044r.w.f4543a;
                w.c cVar3 = a4.f4925a.f4973r;
                cVar3.J(cVar3.F((C) cVar3.f5322d.f526e), 1021, new C0167t(23));
                break;
            case 3:
                p052v.A a5 = yVar.f2118b;
                int i6 = p044r.w.f4543a;
                w.c cVar4 = a5.f4925a.f4973r;
                cVar4.J(cVar4.I(), 1030, new C0167t(7));
                break;
            case 4:
                p052v.A a6 = yVar.f2118b;
                int i7 = p044r.w.f4543a;
                w.c cVar5 = a6.f4925a.f4973r;
                cVar5.J(cVar5.I(), 1015, new C0167t(29));
                break;
            default:
                p052v.A a7 = yVar.f2118b;
                int i8 = p044r.w.f4543a;
                w.c cVar6 = a7.f4925a.f4973r;
                cVar6.J(cVar6.I(), 1019, new C0167t(16));
                break;
        }
    }

    public /* synthetic */ w(y yVar, long j2, int i2) {
        this.f2112j = 2;
        this.f2113k = yVar;
    }

    public /* synthetic */ w(y yVar, Object obj, int i2) {
        this.f2112j = i2;
        this.f2113k = yVar;
    }

    public /* synthetic */ w(y yVar, String str, long j2, long j3) {
        this.f2112j = 0;
        this.f2113k = yVar;
    }
}
