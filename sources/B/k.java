package B;

import E.B;
import H.InterfaceC0008d;
import H.InterfaceC0009e;
import H.N;
import H.O;
import L.T;
import T.C;
import T.I;
import T.InterfaceC0105h;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import android.view.accessibility.AccessibilityNodeInfo;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import p037o.D;

/* JADX INFO: loaded from: classes.dex */
public class k implements C.r, C0.e, E.A, E.m, P.j, InterfaceC0008d, M.o, P.q, P.l, R.z, InterfaceC0105h, T.q, p031l1.d, p031l1.o {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f104j;

    public /* synthetic */ k(int i2) {
        this.f104j = i2;
    }

    public static MediaCodec B(E.l lVar) throws IOException {
        String str = ((E.q) lVar.f522a).f529a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return mediaCodecCreateByCodecName;
    }

    public static C.d D(Context context, String[] strArr, String str, T t2) {
        String[] strArrP = P(context);
        int length = strArrP.length;
        int i2 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i2 >= length) {
                return null;
            }
            String str2 = strArrP[i2];
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                if (i3 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i3 = i4;
                }
            }
            if (zipFile != null) {
                int i5 = 0;
                while (true) {
                    int i6 = i5 + 1;
                    if (i5 < 5) {
                        for (String str3 : strArr) {
                            StringBuilder sb = new StringBuilder("lib");
                            char c2 = File.separatorChar;
                            sb.append(c2);
                            sb.append(str3);
                            sb.append(c2);
                            sb.append(str);
                            String string = sb.toString();
                            t2.e("Looking for %s in APK %s...", string, str2);
                            ZipEntry entry = zipFile.getEntry(string);
                            if (entry != null) {
                                C.d dVar = new C.d(10, (char) 0);
                                dVar.f275k = zipFile;
                                dVar.f276l = entry;
                                return dVar;
                            }
                        }
                        i5 = i6;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i2++;
        }
    }

    public static A0.g F(P.i iVar, B b2) {
        IOException iOException = (IOException) b2.f477k;
        if (!(iOException instanceof p048t.u)) {
            return null;
        }
        int i2 = ((p048t.u) iOException).m;
        if (i2 != 403 && i2 != 404 && i2 != 410 && i2 != 416 && i2 != 500 && i2 != 503) {
            return null;
        }
        if (iVar.a(1)) {
            return new A0.g(300000L, 1);
        }
        if (iVar.a(2)) {
            return new A0.g(60000L, 2);
        }
        return null;
    }

    public static long I(B b2) {
        Throwable cause = (IOException) b2.f477k;
        if ((cause instanceof D) || (cause instanceof FileNotFoundException) || (cause instanceof p048t.r) || (cause instanceof P.o)) {
            return -9223372036854775807L;
        }
        int i2 = p048t.i.f4798k;
        while (cause != null) {
            if ((cause instanceof p048t.i) && ((p048t.i) cause).f4799j == 2008) {
                return -9223372036854775807L;
            }
            cause = cause.getCause();
        }
        return Math.min((b2.f476j - 1) * 1000, 5000);
    }

    public static String[] J(Context context, String str) {
        StringBuilder sb = new StringBuilder("lib");
        char c2 = File.separatorChar;
        sb.append(c2);
        sb.append("([^\\");
        sb.append(c2);
        sb.append("]*)");
        sb.append(c2);
        sb.append(str);
        Pattern patternCompile = Pattern.compile(sb.toString());
        HashSet hashSet = new HashSet();
        for (String str2 : P(context)) {
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = new ZipFile(new File(str2), 1).entries();
                while (enumerationEntries.hasMoreElements()) {
                    Matcher matcher = patternCompile.matcher(enumerationEntries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public static String[] P(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    public static void z(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // T.q
    public I E(int i2, int i3) {
        switch (this.f104j) {
            case 20:
                throw new UnsupportedOperationException();
            default:
                return new T.n();
        }
    }

    @Override // C.r
    public P.r G() {
        return new C.q(C.m.f326l, null);
    }

    public int H(int i2) {
        return i2 == 7 ? 6 : 3;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004b  */
    @Override // E.m
    public E.n L(E.l lVar) throws Throwable {
        MediaCodec mediaCodecB = null;
        try {
            mediaCodecB = B(lVar);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) lVar.f525d;
            mediaCodecB.configure((MediaFormat) lVar.f523b, surface, (MediaCrypto) lVar.f526e, (surface == null && ((E.q) lVar.f522a).f536h && p044r.w.f4543a >= 35) ? 8 : 0);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodecB.start();
            Trace.endSection();
            return new C.d(mediaCodecB, (C.p) lVar.f527f);
        } catch (IOException e2) {
            e = e2;
            if (mediaCodecB != null) {
                mediaCodecB.release();
            }
            throw e;
        } catch (RuntimeException e3) {
            e = e3;
            if (mediaCodecB != null) {
                mediaCodecB.release();
            }
            throw e;
        }
    }

    @Override // M.o
    public long b() {
        throw new NoSuchElementException();
    }

    @Override // P.j
    public A0.g c(P.l lVar, long j2, long j3, IOException iOException, int i2) {
        return P.p.f1847n;
    }

    @Override // P.l
    public void d() {
        synchronized (Q.b.f1921a) {
            Object obj = Q.b.f1922b;
            synchronized (obj) {
                if (Q.b.f1923c) {
                    return;
                }
                long jA = Q.b.a();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    Q.b.f1924d = jA;
                    Q.b.f1923c = true;
                }
            }
        }
    }

    @Override // E.A
    public MediaCodecInfo e(int i2) {
        return MediaCodecList.getCodecInfoAt(i2);
    }

    @Override // p031l1.d
    public void g(ByteBuffer byteBuffer, c1.f fVar) {
        p031l1.t.f3672b.getClass();
        p031l1.t.c(byteBuffer);
    }

    @Override // H.InterfaceC0008d
    public InterfaceC0009e i(int i2) throws IOException {
        O o2 = new O();
        O o3 = new O();
        try {
            o2.f723j.c(p000a.a.C(0));
            int iH = o2.h();
            boolean z2 = iH % 2 == 0;
            o3.f723j.c(p000a.a.C(z2 ? iH + 1 : iH - 1));
            if (z2) {
                o2.f724k = o3;
                return o2;
            }
            o3.f724k = o2;
            return o3;
        } catch (IOException e2) {
            p012e1.d.i(o2);
            p012e1.d.i(o3);
            throw e2;
        }
    }

    @Override // p031l1.o
    public void j(p031l1.n nVar, p028k1.k kVar) {
        switch (this.f104j) {
            case 27:
                kVar.d(null);
                break;
        }
    }

    @Override // T.q
    public void k() {
        switch (this.f104j) {
            case 20:
                throw new UnsupportedOperationException();
            default:
                return;
        }
    }

    @Override // P.j
    public /* bridge */ /* synthetic */ void l(P.l lVar, long j2, long j3) {
    }

    @Override // P.j
    public /* bridge */ /* synthetic */ void m(P.l lVar, long j2, long j3, boolean z2) {
    }

    @Override // H.InterfaceC0008d
    public InterfaceC0008d n() {
        return new N();
    }

    @Override // M.o
    public boolean next() {
        return false;
    }

    @Override // C.r
    public P.r o(C.m mVar, C.j jVar) {
        return new C.q(mVar, jVar);
    }

    @Override // E.A
    public boolean q(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // E.A
    public int r() {
        return MediaCodecList.getCodecCount();
    }

    @Override // T.q
    public void s(C c2) {
        switch (this.f104j) {
            case 20:
                throw new UnsupportedOperationException();
            default:
                return;
        }
    }

    @Override // C0.e
    public void t() {
        switch (this.f104j) {
            case 2:
                break;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                break;
        }
    }

    @Override // M.o
    public long u() {
        throw new NoSuchElementException();
    }

    @Override // C0.e
    public void v(int i2, Object obj) {
        String str;
        switch (this.f104j) {
            case 2:
                break;
            default:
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
                break;
        }
    }

    @Override // E.A
    public boolean x(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // E.A
    public boolean y() {
        return false;
    }

    public /* synthetic */ k(Object obj, int i2) {
        this.f104j = i2;
    }

    public k(c1.b bVar) {
        this.f104j = 29;
        new p031l1.i(bVar, "flutter/deferredcomponent", p031l1.s.f3670a).b(new k(this, 28));
        C.d.X().getClass();
        new HashMap();
    }

    private final void C() {
    }

    private final void K() {
    }

    @Override // P.q
    public void a() {
    }

    @Override // R.z
    public void f() {
    }

    @Override // R.z
    public void h() {
    }

    @Override // P.l
    public void w() {
    }

    private final void O(C c2) {
    }

    @Override // T.InterfaceC0105h
    public long p(long j2) {
        return j2;
    }

    private final void M(p031l1.n nVar, p028k1.k kVar) {
    }

    private final void N(int i2, Object obj) {
    }

    public void A(AccessibilityNodeInfo accessibilityNodeInfo, io.flutter.view.m mVar) {
    }
}
