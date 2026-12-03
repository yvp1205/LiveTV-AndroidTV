package p055x;

import R.y;
import p037o.C0136n;
import p044r.w;
import p052v.A;
import p052v.C0156h;
import p052v.C0167t;
import w.b;
import w.c;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f5487j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ y f5488k;

    public /* synthetic */ g(y yVar, int i2, long j2, long j3) {
        this.f5487j = 9;
        this.f5488k = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f5487j;
        int i3 = 14;
        y yVar = this.f5488k;
        switch (i2) {
            case 0:
                A a2 = yVar.f2118b;
                int i4 = w.f4543a;
                c cVar = a2.f4925a.f4973r;
                cVar.J(cVar.I(), 1007, new b(15));
                break;
            case 1:
                A a3 = yVar.f2118b;
                int i5 = w.f4543a;
                c cVar2 = a3.f4925a.f4973r;
                cVar2.J(cVar2.I(), 1031, new b(13));
                break;
            case 2:
                A a4 = yVar.f2118b;
                int i6 = w.f4543a;
                c cVar3 = a4.f4925a.f4973r;
                cVar3.J(cVar3.I(), 1032, new b(i3));
                break;
            case 3:
                A a5 = yVar.f2118b;
                int i7 = w.f4543a;
                c cVar4 = a5.f4925a.f4973r;
                cVar4.J(cVar4.I(), 1029, new b(2));
                break;
            case 4:
                A a6 = yVar.f2118b;
                int i8 = w.f4543a;
                c cVar5 = a6.f4925a.f4973r;
                cVar5.J(cVar5.I(), 1014, new b(4));
                break;
            case 5:
                A a7 = yVar.f2118b;
                int i9 = w.f4543a;
                c cVar6 = a7.f4925a.f4973r;
                cVar6.J(cVar6.I(), 1009, new C0167t(28));
                break;
            case 6:
                A a8 = yVar.f2118b;
                int i10 = w.f4543a;
                c cVar7 = a8.f4925a.f4973r;
                cVar7.J(cVar7.I(), 1008, new C0167t(i3));
                break;
            case 7:
                A a9 = yVar.f2118b;
                int i11 = w.f4543a;
                c cVar8 = a9.f4925a.f4973r;
                cVar8.J(cVar8.I(), 1012, new b(17));
                break;
            case 8:
                A a10 = yVar.f2118b;
                int i12 = w.f4543a;
                c cVar9 = a10.f4925a.f4973r;
                cVar9.J(cVar9.I(), 1010, new C0167t(11));
                break;
            default:
                A a11 = yVar.f2118b;
                int i13 = w.f4543a;
                c cVar10 = a11.f4925a.f4973r;
                cVar10.J(cVar10.I(), 1011, new b(7));
                break;
        }
    }

    public /* synthetic */ g(y yVar, long j2) {
        this.f5487j = 8;
        this.f5488k = yVar;
    }

    public /* synthetic */ g(y yVar, Object obj, int i2) {
        this.f5487j = i2;
        this.f5488k = yVar;
    }

    public /* synthetic */ g(y yVar, String str, long j2, long j3) {
        this.f5487j = 6;
        this.f5488k = yVar;
    }

    public /* synthetic */ g(y yVar, C0136n c0136n, C0156h c0156h) {
        this.f5487j = 5;
        this.f5488k = yVar;
    }
}
