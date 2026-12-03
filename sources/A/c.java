package A;

import B.y;
import E.m;
import H.C0011g;
import H.C0012h;
import H.s;
import H.t;
import H.u;
import H.v;
import H.x;
import L.a0;
import L.d0;
import L.e0;
import L.k0;
import P.p;
import P.r;
import R.z;
import S0.C0093v;
import S0.F;
import S0.G;
import S0.I;
import S0.Z;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import android.view.Surface;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.IOException;
import java.net.BindException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p031l1.n;
import p037o.AbstractC0127e;
import p037o.C;
import p037o.C0136n;
import p037o.C0144w;
import p037o.D;
import p037o.P;
import p044r.w;
import p052v.AbstractC0154f;

/* JADX INFO: loaded from: classes.dex */
public final class c implements d0, C0.e, D.c, m, P.j, a0, N1.d, r, N.a, N.c, z, p031l1.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f0j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f1k;

    public /* synthetic */ c(Object obj, int i2) {
        this.f0j = i2;
        this.f1k = obj;
    }

    public static b x(p012e1.d dVar) {
        new n(5);
        dVar.getClass();
        new HashMap();
        throw null;
    }

    public d A() {
        return (d) this.f1k;
    }

    public int B(long j2) {
        ArrayList arrayList = (ArrayList) this.f1k;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (j2 < ((p042q0.a) arrayList.get(i2)).f4410b) {
                return i2;
            }
        }
        return arrayList.size();
    }

    public UUID C() {
        return AbstractC0127e.f4056a;
    }

    public int D() {
        return 1;
    }

    public void F(y yVar) {
        v vVar = (v) this.f1k;
        if (!(yVar instanceof x) || vVar.f840E) {
            vVar.f851u = yVar;
        } else {
            v.e(vVar);
        }
    }

    public void G(long j2, I i2) {
        C0011g c0011g;
        ArrayList arrayList = new ArrayList(i2.size());
        for (int i3 = 0; i3 < i2.size(); i3++) {
            String path = ((H.I) i2.get(i3)).f690c.getPath();
            path.getClass();
            arrayList.add(path);
        }
        for (int i4 = 0; i4 < ((v) this.f1k).f845o.size(); i4++) {
            if (!arrayList.contains(((t) ((v) this.f1k).f845o.get(i4)).f827b.f752k.f868b.getPath())) {
                H.y yVar = (H.y) ((v) this.f1k).f846p.f1k;
                yVar.f863v = false;
                yVar.w();
                if (((v) this.f1k).j()) {
                    v vVar = (v) this.f1k;
                    vVar.f856z = true;
                    vVar.f853w = -9223372036854775807L;
                    vVar.f852v = -9223372036854775807L;
                    vVar.f854x = -9223372036854775807L;
                }
            }
        }
        for (int i5 = 0; i5 < i2.size(); i5++) {
            H.I i6 = (H.I) i2.get(i5);
            v vVar2 = (v) this.f1k;
            Uri uri = i6.f690c;
            ArrayList arrayList2 = vVar2.f844n;
            int i7 = 0;
            while (true) {
                if (i7 >= arrayList2.size()) {
                    c0011g = null;
                    break;
                }
                if (!((u) arrayList2.get(i7)).f833d) {
                    t tVar = ((u) arrayList2.get(i7)).f830a;
                    if (tVar.f827b.f752k.f868b.equals(uri)) {
                        c0011g = tVar.f827b;
                        break;
                    }
                }
                i7++;
            }
            if (c0011g != null) {
                long j3 = i6.f688a;
                if (j3 != -9223372036854775807L) {
                    C0012h c0012h = c0011g.f757q;
                    c0012h.getClass();
                    if (!c0012h.f769h) {
                        c0011g.f757q.f770i = j3;
                    }
                }
                int i8 = i6.f689b;
                C0012h c0012h2 = c0011g.f757q;
                c0012h2.getClass();
                if (!c0012h2.f769h) {
                    c0011g.f757q.f771j = i8;
                }
                if (((v) this.f1k).j()) {
                    v vVar3 = (v) this.f1k;
                    if (vVar3.f853w == vVar3.f852v) {
                        long j4 = i6.f688a;
                        c0011g.f760t = j2;
                        c0011g.f761u = j4;
                    }
                }
            }
        }
        if (!((v) this.f1k).j()) {
            v vVar4 = (v) this.f1k;
            long j5 = vVar4.f854x;
            if (j5 == -9223372036854775807L || !vVar4.f840E) {
                return;
            }
            vVar4.t(j5);
            ((v) this.f1k).f854x = -9223372036854775807L;
            return;
        }
        v vVar5 = (v) this.f1k;
        long j6 = vVar5.f853w;
        long j7 = vVar5.f852v;
        if (j6 == j7) {
            vVar5.f853w = -9223372036854775807L;
            vVar5.f852v = -9223372036854775807L;
        } else {
            vVar5.f853w = -9223372036854775807L;
            vVar5.t(j7);
        }
    }

    public void H() {
        B.m mVar = (B.m) this.f1k;
        int i2 = mVar.f133A - 1;
        mVar.f133A = i2;
        if (i2 > 0) {
            return;
        }
        int i3 = 0;
        for (B.u uVar : mVar.f135C) {
            uVar.a();
            i3 += uVar.f204R.f1404a;
        }
        P[] pArr = new P[i3];
        int i4 = 0;
        for (B.u uVar2 : mVar.f135C) {
            uVar2.a();
            int i5 = uVar2.f204R.f1404a;
            int i6 = 0;
            while (i6 < i5) {
                uVar2.a();
                pArr[i4] = uVar2.f204R.a(i6);
                i6++;
                i4++;
            }
        }
        mVar.f134B = new k0(pArr);
        mVar.f154z.a(mVar);
    }

    public void I(String str, IOException iOException) {
        ((v) this.f1k).f850t = iOException == null ? new IOException(str) : new IOException(str, iOException);
    }

    public boolean K(String str) {
        return false;
    }

    @Override // E.m
    public E.n L(E.l lVar) {
        Context context;
        int i2 = w.f4543a;
        if (i2 < 23 || (i2 < 31 && ((context = (Context) this.f1k) == null || i2 < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen")))) {
            return new B.k(7).L(lVar);
        }
        int iH = C.h(((C0136n) lVar.f524c).f4139n);
        p044r.k.o("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + w.C(iH));
        return new C.d(iH).L(lVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0071, code lost:
    
        if (r0 >= 26) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0076, code lost:
    
        if (r0 >= 34) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int M(C0136n c0136n) {
        String str = c0136n.f4139n;
        if (str == null || !C.j(str)) {
            return AbstractC0154f.f(0, 0, 0, 0);
        }
        String str2 = c0136n.f4139n;
        int i2 = w.f4543a;
        str2.getClass();
        switch (str2) {
            case "image/avif":
                break;
            case "image/heic":
            case "image/heif":
                break;
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return AbstractC0154f.f(4, 0, 0, 0);
        }
        return AbstractC0154f.f(1, 0, 0, 0);
    }

    @Override // N.a
    public I b(long j2) {
        int iB = B(j2);
        if (iB == 0) {
            G g2 = I.f2152k;
            return Z.f2178n;
        }
        p042q0.a aVar = (p042q0.a) ((ArrayList) this.f1k).get(iB - 1);
        long j3 = aVar.f4412d;
        if (j3 == -9223372036854775807L || j2 < j3) {
            return aVar.f4409a;
        }
        G g3 = I.f2152k;
        return Z.f2178n;
    }

    @Override // P.j
    public A0.g c(P.l lVar, long j2, long j3, IOException iOException, int i2) {
        switch (this.f0j) {
            case 11:
                C0011g c0011g = (C0011g) lVar;
                v vVar = (v) this.f1k;
                if (!vVar.f837B) {
                    vVar.f850t = iOException;
                } else if (iOException.getCause() instanceof BindException) {
                    int i3 = vVar.f839D;
                    vVar.f839D = i3 + 1;
                    if (i3 < 3) {
                        return p.m;
                    }
                } else {
                    vVar.f851u = new y(c0011g.f752k.f868b.toString(), iOException);
                }
                return p.f1847n;
            default:
                ((p057y.d) this.f1k).f5695k.z(iOException);
                return p.f1847n;
        }
    }

    @Override // N.a
    public void clear() {
        ((ArrayList) this.f1k).clear();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    @Override // N.a
    public boolean d(p042q0.a aVar, long j2) {
        boolean z2;
        ArrayList arrayList = (ArrayList) this.f1k;
        long j3 = aVar.f4410b;
        p044r.k.c(j3 != -9223372036854775807L);
        if (j3 <= j2) {
            long j4 = aVar.f4412d;
            if (j4 == -9223372036854775807L || j2 < j4) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j3 >= ((p042q0.a) arrayList.get(size)).f4410b) {
                arrayList.add(size + 1, aVar);
                return z2;
            }
            if (((p042q0.a) arrayList.get(size)).f4410b <= j2) {
                z2 = false;
            }
        }
        arrayList.add(0, aVar);
        return z2;
    }

    @Override // p031l1.f
    public void e(String str, p031l1.d dVar) {
        ((c1.g) this.f1k).b(str, dVar);
    }

    @Override // R.z
    public void f() {
        R.g gVar = (R.g) this.f1k;
        Surface surface = gVar.f1999Y0;
        if (surface != null) {
            R.y yVar = gVar.f1989N0;
            Handler handler = yVar.f2117a;
            if (handler != null) {
                handler.post(new R.x(yVar, surface, SystemClock.elapsedRealtime()));
            }
            gVar.f2002b1 = true;
        }
    }

    @Override // p031l1.f
    public void g(String str, ByteBuffer byteBuffer, p031l1.e eVar) {
        ((c1.g) this.f1k).g(str, byteBuffer, eVar);
    }

    @Override // R.z
    public void h() {
        R.g gVar = (R.g) this.f1k;
        if (gVar.f1999Y0 != null) {
            gVar.H0(0, 1);
        }
    }

    @Override // N.a
    public long i(long j2) {
        ArrayList arrayList = (ArrayList) this.f1k;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j2 < ((p042q0.a) arrayList.get(0)).f4410b) {
            return ((p042q0.a) arrayList.get(0)).f4410b;
        }
        for (int i2 = 1; i2 < arrayList.size(); i2++) {
            p042q0.a aVar = (p042q0.a) arrayList.get(i2);
            long j3 = aVar.f4410b;
            long j4 = aVar.f4410b;
            if (j2 < j3) {
                long j5 = ((p042q0.a) arrayList.get(i2 - 1)).f4412d;
                return (j5 == -9223372036854775807L || j5 <= j2 || j5 >= j4) ? j4 : j5;
            }
        }
        long j6 = ((p042q0.a) S0.r.j(arrayList)).f4412d;
        if (j6 == -9223372036854775807L || j2 >= j6) {
            return Long.MIN_VALUE;
        }
        return j6;
    }

    @Override // p031l1.f
    public void j(String str, ByteBuffer byteBuffer) {
        ((c1.g) this.f1k).g(str, byteBuffer, null);
    }

    @Override // N.a
    public long k(long j2) {
        ArrayList arrayList = (ArrayList) this.f1k;
        if (arrayList.isEmpty() || j2 < ((p042q0.a) arrayList.get(0)).f4410b) {
            return -9223372036854775807L;
        }
        for (int i2 = 1; i2 < arrayList.size(); i2++) {
            long j3 = ((p042q0.a) arrayList.get(i2)).f4410b;
            if (j2 == j3) {
                return j3;
            }
            if (j2 < j3) {
                p042q0.a aVar = (p042q0.a) arrayList.get(i2 - 1);
                long j4 = aVar.f4412d;
                return (j4 == -9223372036854775807L || j4 > j2) ? aVar.f4410b : j4;
            }
        }
        p042q0.a aVar2 = (p042q0.a) S0.r.j(arrayList);
        long j5 = aVar2.f4412d;
        return (j5 == -9223372036854775807L || j2 < j5) ? aVar2.f4410b : j5;
    }

    @Override // P.j
    public void l(P.l lVar, long j2, long j3) {
        boolean z2;
        switch (this.f0j) {
            case 11:
                C0011g c0011g = (C0011g) lVar;
                v vVar = (v) this.f1k;
                long jP = vVar.p();
                ArrayList arrayList = vVar.f844n;
                if (jP == 0) {
                    if (vVar.f840E) {
                        return;
                    }
                    v.e(vVar);
                    return;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    u uVar = (u) arrayList.get(i2);
                    if (uVar.f830a.f827b == c0011g) {
                        uVar.a();
                        vVar.m.f820x = 1;
                        return;
                    }
                }
                vVar.m.f820x = 1;
                return;
            default:
                p057y.d dVar = (p057y.d) this.f1k;
                synchronized (Q.b.f1922b) {
                    z2 = Q.b.f1923c;
                    break;
                }
                if (z2) {
                    dVar.b();
                    return;
                } else {
                    dVar.f5695k.z(new IOException(new ConcurrentModificationException()));
                    return;
                }
        }
    }

    @Override // P.j
    public void m(P.l lVar, long j2, long j3, boolean z2) {
        switch (this.f0j) {
            case 11:
                break;
        }
    }

    @Override // N1.d
    public Object n(Object obj, y1.b bVar) {
        ((p026k.a) this.f1k).accept(obj);
        return u1.g.f4924a;
    }

    @Override // N.a
    public void o(long j2) {
        ArrayList arrayList = (ArrayList) this.f1k;
        int iB = B(j2);
        if (iB == 0) {
            return;
        }
        long j3 = ((p042q0.a) arrayList.get(iB - 1)).f4412d;
        if (j3 == -9223372036854775807L || j3 >= j2) {
            iB--;
        }
        arrayList.subList(0, iB).clear();
    }

    @Override // P.r
    public Object q(Uri uri, p048t.j jVar) throws D {
        try {
            XmlPullParser xmlPullParserNewPullParser = ((XmlPullParserFactory) this.f1k).newPullParser();
            xmlPullParserNewPullParser.setInput(jVar, null);
            return (K.c) new K.h(uri.toString()).e(xmlPullParserNewPullParser);
        } catch (XmlPullParserException e2) {
            throw D.b(null, e2);
        }
    }

    @Override // L.a0
    public void r() {
        v vVar = (v) this.f1k;
        vVar.f842k.post(new s(vVar, 1));
    }

    @Override // L.d0
    public void s(e0 e0Var) {
        B.m mVar = (B.m) this.f1k;
        mVar.f154z.s(mVar);
    }

    @Override // C0.e
    public void t() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    public void u(String str, String str2) {
        c cVar = (c) this.f1k;
        String strA = H.r.a(str.trim());
        String strTrim = str2.trim();
        cVar.getClass();
        S0.r.c(strA, strTrim);
        C0093v c0093vA = (C0093v) cVar.f1k;
        if (c0093vA == null) {
            c0093vA = C0093v.a();
            cVar.f1k = c0093vA;
        }
        S0.C f2 = (S0.C) c0093vA.get(strA);
        if (f2 == null) {
            G g2 = I.f2152k;
            S0.r.d("expectedSize", 4);
            f2 = new F(4);
            C0093v c0093vA2 = (C0093v) cVar.f1k;
            if (c0093vA2 == null) {
                c0093vA2 = C0093v.a();
                cVar.f1k = c0093vA2;
            }
            c0093vA2.put(strA, f2);
        }
        f2.b(strTrim);
    }

    @Override // C0.e
    public void v(int i2, Object obj) {
        String str;
        switch (i2) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i2 == 6 || i2 == 7 || i2 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f1k).setResultCode(i2);
    }

    public void w(List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str = (String) list.get(i2);
            int i3 = w.f4543a;
            String[] strArrSplit = str.split(":\\s?", 2);
            if (strArrSplit.length == 2) {
                u(strArrSplit[0], strArrSplit[1]);
            }
        }
    }

    public j y(C0144w c0144w) {
        c0144w.f4172b.getClass();
        c0144w.f4172b.getClass();
        return j.f8a;
    }

    public p050u.a z() {
        return null;
    }

    public c(int i2) {
        this.f0j = i2;
        switch (i2) {
            case 3:
                this.f1k = new B.d(5, 1.0f, false);
                return;
            case 5:
                this.f1k = new SparseArray();
                return;
            case 7:
                this.f1k = new A0.a(3);
                return;
            case 10:
                this.f1k = new c(23);
                return;
            case 14:
                try {
                    this.f1k = XmlPullParserFactory.newInstance();
                    return;
                } catch (XmlPullParserException e2) {
                    throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e2);
                }
            case 15:
                this.f1k = new ArrayList();
                return;
            case 16:
                this.f1k = new p028k1.c(5);
                return;
            case 18:
                this.f1k = new CopyOnWriteArrayList();
                return;
            case 23:
                return;
            case 29:
                Looper mainLooper = Looper.getMainLooper();
                this.f1k = Build.VERSION.SDK_INT >= 28 ? Handler.createAsync(mainLooper) : new Handler(mainLooper);
                return;
            default:
                this.f1k = new Object();
                return;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(int i2, String str, String str2) {
        this(10);
        this.f0j = 10;
        u("User-Agent", str);
        u("CSeq", String.valueOf(i2));
        if (str2 != null) {
            u("Session", str2);
        }
    }

    public void J(f fVar) {
    }

    public void p(f fVar) {
    }

    private final void E(P.l lVar, long j2, long j3, boolean z2) {
    }
}
