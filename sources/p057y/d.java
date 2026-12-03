package p057y;

import A.f;
import A0.g;
import B.y;
import L.C0064u;
import P.j;
import P.l;
import P.o;
import P.p;
import P.q;
import P.s;
import Q.b;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Objects;
import p037o.D;
import p044r.k;
import p044r.w;
import p048t.i;
import p048t.r;
import p059z.c;

/* JADX INFO: loaded from: classes.dex */
public final class d implements j, q {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f5694j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ g f5695k;

    public /* synthetic */ d(g gVar, int i2) {
        this.f5694j = i2;
        this.f5695k = gVar;
    }

    @Override // P.q
    public void a() throws IOException {
        g gVar = this.f5695k;
        gVar.f5716J.a();
        y yVar = gVar.f5718L;
        if (yVar != null) {
            throw yVar;
        }
    }

    public void b() {
        long j2;
        g gVar = this.f5695k;
        synchronized (b.f1922b) {
            try {
                j2 = b.f1923c ? b.f1924d : -9223372036854775807L;
            } catch (Throwable th) {
                throw th;
            }
        }
        gVar.f5727U = j2;
        gVar.A(true);
    }

    @Override // P.j
    public g c(l lVar, long j2, long j3, IOException iOException, int i2) {
        long jMin;
        int i3 = this.f5694j;
        g gVar = this.f5695k;
        switch (i3) {
            case 2:
                s sVar = (s) lVar;
                long j4 = sVar.f1852j;
                Uri uri = sVar.m.f4853l;
                C0064u c0064u = new C0064u(j3);
                int i4 = sVar.f1854l;
                gVar.f5736v.getClass();
                if ((iOException instanceof D) || (iOException instanceof FileNotFoundException) || (iOException instanceof r) || (iOException instanceof o)) {
                    jMin = -9223372036854775807L;
                } else {
                    int i5 = i.f4798k;
                    Throwable cause = iOException;
                    while (true) {
                        if (cause == null) {
                            jMin = Math.min((i2 - 1) * 1000, 5000);
                        } else if ((cause instanceof i) && ((i) cause).f4799j == 2008) {
                            jMin = -9223372036854775807L;
                        } else {
                            cause = cause.getCause();
                        }
                    }
                }
                g gVar2 = jMin == -9223372036854775807L ? p.f1848o : new g(0, jMin, false);
                gVar.f5740z.g(c0064u, i4, iOException, true ^ gVar2.a());
                return gVar2;
            default:
                s sVar2 = (s) lVar;
                f fVar = gVar.f5740z;
                long j5 = sVar2.f1852j;
                Uri uri2 = sVar2.m.f4853l;
                fVar.g(new C0064u(j3), sVar2.f1854l, iOException, true);
                gVar.f5736v.getClass();
                gVar.z(iOException);
                return p.f1847n;
        }
    }

    @Override // P.j
    public void l(l lVar, long j2, long j3) {
        switch (this.f5694j) {
            case 2:
                s sVar = (s) lVar;
                g gVar = this.f5695k;
                long j4 = sVar.f1852j;
                Uri uri = sVar.m.f4853l;
                C0064u c0064u = new C0064u(j3);
                gVar.f5736v.getClass();
                gVar.f5740z.d(c0064u, sVar.f1854l);
                c cVar = (c) sVar.f1856o;
                c cVar2 = gVar.f5723Q;
                int size = cVar2 == null ? 0 : cVar2.m.size();
                long j5 = cVar.b(0).f5876b;
                int i2 = 0;
                while (i2 < size && gVar.f5723Q.b(i2).f5876b < j5) {
                    i2++;
                }
                if (cVar.f5849d) {
                    if (size - i2 > cVar.m.size()) {
                        k.w("DashMediaSource", "Loaded out of sync manifest");
                    } else {
                        long j6 = gVar.W;
                        if (j6 == -9223372036854775807L || cVar.f5853h * 1000 > j6) {
                            gVar.f5728V = 0;
                        } else {
                            k.w("DashMediaSource", "Loaded stale dynamic manifest: " + cVar.f5853h + ", " + gVar.W);
                        }
                    }
                    int i3 = gVar.f5728V;
                    gVar.f5728V = i3 + 1;
                    if (i3 < gVar.f5736v.H(sVar.f1854l)) {
                        gVar.f5719M.postDelayed(gVar.f5711E, Math.min((gVar.f5728V - 1) * 1000, 5000));
                        return;
                    } else {
                        gVar.f5718L = new y();
                        return;
                    }
                }
                gVar.f5723Q = cVar;
                gVar.f5724R = cVar.f5849d & gVar.f5724R;
                gVar.f5725S = j2 - j3;
                gVar.f5726T = j2;
                gVar.f5729X += i2;
                synchronized (gVar.f5709C) {
                    try {
                        if (sVar.f1853k.f4805a == gVar.f5721O) {
                            Uri uri2 = gVar.f5723Q.f5856k;
                            if (uri2 == null) {
                                uri2 = sVar.m.f4853l;
                            }
                            gVar.f5721O = uri2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                c cVar3 = gVar.f5723Q;
                if (!cVar3.f5849d || gVar.f5727U != -9223372036854775807) {
                    gVar.A(true);
                    return;
                }
                H.D d2 = cVar3.f5854i;
                if (d2 == null) {
                    gVar.x();
                    return;
                }
                String str = d2.f668b;
                int i4 = w.f4543a;
                if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
                    try {
                        gVar.f5727U = w.M(d2.f669c) - gVar.f5726T;
                        gVar.A(true);
                        return;
                    } catch (D e2) {
                        gVar.z(e2);
                        return;
                    }
                }
                int i5 = 4;
                if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
                    s sVar2 = new s(gVar.f5715I, Uri.parse(d2.f669c), 5, new f());
                    gVar.f5716J.f(sVar2, new d(gVar, i5), 1);
                    gVar.f5740z.h(new C0064u(sVar2.f1853k), sVar2.f1854l, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    return;
                } else if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                    s sVar3 = new s(gVar.f5715I, Uri.parse(d2.f669c), 5, new p028k1.c(9));
                    gVar.f5716J.f(sVar3, new d(gVar, i5), 1);
                    gVar.f5740z.h(new C0064u(sVar3.f1853k), sVar3.f1854l, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    return;
                } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
                    gVar.x();
                    return;
                } else {
                    gVar.z(new IOException("Unsupported UTC timing scheme"));
                    return;
                }
            default:
                s sVar4 = (s) lVar;
                g gVar2 = this.f5695k;
                long j7 = sVar4.f1852j;
                Uri uri3 = sVar4.m.f4853l;
                C0064u c0064u2 = new C0064u(j3);
                gVar2.f5736v.getClass();
                gVar2.f5740z.d(c0064u2, sVar4.f1854l);
                gVar2.f5727U = ((Long) sVar4.f1856o).longValue() - j2;
                gVar2.A(true);
                return;
        }
    }

    @Override // P.j
    public void m(l lVar, long j2, long j3, boolean z2) {
        switch (this.f5694j) {
            case 2:
                this.f5695k.y((s) lVar, j3);
                break;
            default:
                this.f5695k.y((s) lVar, j3);
                break;
        }
    }
}
