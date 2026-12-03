package C;

import B.z;
import E.C0002b;
import E.C0003c;
import E.C0004d;
import E.w;
import H.C0007c;
import H.H;
import H.K;
import H.u;
import H.v;
import L.b0;
import S0.C;
import S0.Z;
import T.I;
import android.content.pm.PackageManager;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p001a1.y;
import p037o.C0135m;
import p037o.C0136n;
import p037o.D;

/* JADX INFO: loaded from: classes.dex */
public final class d implements r, E.m, E.n, P.r, T.q, K0.h, y, io.flutter.plugin.platform.j, p028k1.j, p031l1.o, p031l1.c, p031l1.d {
    public static d m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static d f273n;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f274j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f275k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f276l;

    public /* synthetic */ d(int i2, char c2) {
        this.f274j = i2;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0080 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0081 A[RETURN] */
    public static int P(d dVar, JSONArray jSONArray) throws JSONException, NoSuchFieldException {
        int i2;
        String str;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
            String string = jSONArray.getString(i5);
            int[] iArrB = C0.c.b(4);
            int length = iArrB.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    throw new NoSuchFieldException(z.i("No such DeviceOrientation: ", string));
                }
                i2 = iArrB[i6];
                if (i2 == 1) {
                    str = "DeviceOrientation.portraitUp";
                } else if (i2 == 2) {
                    str = "DeviceOrientation.portraitDown";
                } else if (i2 == 3) {
                    str = "DeviceOrientation.landscapeLeft";
                } else {
                    if (i2 != 4) {
                        throw null;
                    }
                    str = "DeviceOrientation.landscapeRight";
                }
                if (str.equals(string)) {
                    break;
                }
                i6++;
            }
            int iA = C0.c.a(i2);
            if (iA == 0) {
                i3 |= 1;
            } else if (iA == 1) {
                i3 |= 4;
            } else if (iA == 2) {
                i3 |= 2;
            } else if (iA == 3) {
                i3 |= 8;
            }
            if (i4 == 0) {
                i4 = i3;
            }
        }
        if (i3 == 0) {
            return -1;
        }
        switch (i3) {
            case 2:
                return 0;
            case 3:
            case 6:
            case 7:
            case 9:
            case 12:
            case 13:
            case 14:
                if (i4 == 2) {
                    return 0;
                }
                if (i4 != 4) {
                    if (i4 != 8) {
                        return 1;
                    }
                    return 8;
                }
                return 9;
            case 4:
                return 9;
            case 5:
                return 12;
            case 8:
                return 8;
            case 10:
                return 11;
            case 11:
                return 2;
            case 15:
                return 13;
            default:
                return 1;
        }
    }

    public static ArrayList Q(d dVar, JSONArray jSONArray) throws JSONException, NoSuchFieldException {
        p028k1.f fVar;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            String string = jSONArray.getString(i2);
            p028k1.f[] fVarArrValues = p028k1.f.values();
            int length = fVarArrValues.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    throw new NoSuchFieldException(z.i("No such SystemUiOverlay: ", string));
                }
                fVar = fVarArrValues[i3];
                if (fVar.f3440j.equals(string)) {
                    break;
                }
                i3++;
            }
            int iOrdinal = fVar.ordinal();
            if (iOrdinal == 0) {
                arrayList.add(p028k1.f.f3438k);
            } else if (iOrdinal == 1) {
                arrayList.add(p028k1.f.f3439l);
            }
        }
        return arrayList;
    }

    public static int R(d dVar, String str) throws NoSuchFieldException {
        String str2;
        for (int i2 : C0.c.b(4)) {
            if (i2 == 1) {
                str2 = "SystemUiMode.leanBack";
            } else if (i2 == 2) {
                str2 = "SystemUiMode.immersive";
            } else if (i2 == 3) {
                str2 = "SystemUiMode.immersiveSticky";
            } else {
                if (i2 != 4) {
                    throw null;
                }
                str2 = "SystemUiMode.edgeToEdge";
            }
            if (str2.equals(str)) {
                int iA = C0.c.a(i2);
                if (iA == 0) {
                    return 1;
                }
                if (iA != 1) {
                    return iA != 2 ? 4 : 3;
                }
                return 2;
            }
        }
        throw new NoSuchFieldException(z.i("No such SystemUiMode: ", str));
    }

    public static p028k1.e S(d dVar, JSONObject jSONObject) {
        return new p028k1.e(!jSONObject.isNull("statusBarColor") ? Integer.valueOf(jSONObject.getInt("statusBarColor")) : null, !jSONObject.isNull("statusBarIconBrightness") ? z.b(jSONObject.getString("statusBarIconBrightness")) : 0, !jSONObject.isNull("systemStatusBarContrastEnforced") ? Boolean.valueOf(jSONObject.getBoolean("systemStatusBarContrastEnforced")) : null, !jSONObject.isNull("systemNavigationBarColor") ? Integer.valueOf(jSONObject.getInt("systemNavigationBarColor")) : null, jSONObject.isNull("systemNavigationBarIconBrightness") ? 0 : z.b(jSONObject.getString("systemNavigationBarIconBrightness")), !jSONObject.isNull("systemNavigationBarDividerColor") ? Integer.valueOf(jSONObject.getInt("systemNavigationBarDividerColor")) : null, jSONObject.isNull("systemNavigationBarContrastEnforced") ? null : Boolean.valueOf(jSONObject.getBoolean("systemNavigationBarContrastEnforced")));
    }

    public static HashMap U(String str, int i2, int i3, int i4, int i5) {
        HashMap map = new HashMap();
        map.put("text", str);
        z.l(i2, map, "selectionBase", i3, "selectionExtent");
        z.l(i4, map, "composingBase", i5, "composingExtent");
        return map;
    }

    public static d X() {
        if (m == null) {
            B.k kVar = new B.k(22);
            Z0.a aVar = new Z0.a();
            aVar.f2552a = 0;
            ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool(aVar);
            FlutterJNI flutterJNI = new FlutterJNI();
            p015f1.c cVar = new p015f1.c();
            cVar.f2924a = false;
            cVar.f2925b = false;
            cVar.f2929f = flutterJNI;
            cVar.f2930g = executorServiceNewCachedThreadPool;
            d dVar = new d(14, (char) 0);
            dVar.f275k = cVar;
            dVar.f276l = kVar;
            m = dVar;
        }
        return m;
    }

    @Override // E.n
    public ByteBuffer A(int i2) {
        return ((MediaCodec) this.f275k).getInputBuffer(i2);
    }

    @Override // E.n
    public void B(Surface surface) {
        ((MediaCodec) this.f275k).setOutputSurface(surface);
    }

    @Override // io.flutter.plugin.platform.j
    public void C() {
        ((io.flutter.plugin.platform.r) this.f275k).C();
        ((io.flutter.plugin.platform.q) this.f276l).C();
    }

    @Override // E.n
    public ByteBuffer D(int i2) {
        return ((MediaCodec) this.f275k).getOutputBuffer(i2);
    }

    @Override // T.q
    public I E(int i2, int i3) {
        return (b0) this.f275k;
    }

    @Override // p028k1.j
    public void F(p028k1.g gVar) {
        ((io.flutter.plugin.platform.q) this.f276l).f3193z.b(gVar);
    }

    @Override // C.r
    public P.r G() {
        return new d(3, ((r) this.f275k).G(), (List) this.f276l);
    }

    @Override // E.n
    public int H() {
        return ((MediaCodec) this.f275k).dequeueInputBuffer(0L);
    }

    @Override // p028k1.j
    public void I(int i2) {
        io.flutter.plugin.platform.q qVar = (io.flutter.plugin.platform.q) this.f276l;
        if (qVar.t(i2) != null) {
            qVar.f3193z.I(i2);
        } else {
            ((io.flutter.plugin.platform.r) this.f275k).f3200F.I(i2);
        }
    }

    @Override // p031l1.c
    public void J(Object obj) {
        switch (this.f274j) {
            case 26:
                p pVar = (p) this.f276l;
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) pVar.f338j;
                p028k1.m mVar = (p028k1.m) this.f275k;
                concurrentLinkedQueue.remove(mVar);
                if (!((ConcurrentLinkedQueue) pVar.f338j).isEmpty()) {
                    Log.e("SettingsChannel", "The queue becomes empty after removing config generation " + mVar.f3478a);
                }
                break;
            default:
                ((c1.f) this.f275k).a(((p031l1.m) ((p) ((d) this.f276l).f276l).f339k).a(obj));
                break;
        }
    }

    @Override // p028k1.j
    public long K(p028k1.g gVar) {
        return ((io.flutter.plugin.platform.r) this.f275k).f3200F.K(gVar);
    }

    @Override // p028k1.j
    public boolean M() {
        FlutterJNI flutterJNI = ((io.flutter.plugin.platform.q) this.f276l).f3181n;
        if (flutterJNI == null) {
            return false;
        }
        return flutterJNI.IsSurfaceControlEnabled();
    }

    @Override // p028k1.j
    public void N(p028k1.i iVar, w wVar) {
        if (((io.flutter.plugin.platform.q) this.f276l).t(iVar.f3465a) != null) {
            return;
        }
        ((io.flutter.plugin.platform.r) this.f275k).f3200F.N(iVar, wVar);
    }

    @Override // p001a1.y
    public void O(KeyEvent keyEvent, M.d dVar) {
        int action = keyEvent.getAction();
        if (action != 0 && action != 1) {
            dVar.c(false);
            return;
        }
        Character chA = ((Q1.i) this.f276l).a(keyEvent.getUnicodeChar());
        boolean z2 = action != 0;
        p028k1.b bVar = (p028k1.b) this.f275k;
        w wVar = new w(dVar, 5);
        p pVar = bVar.f3427a;
        HashMap map = new HashMap();
        map.put("type", z2 ? "keyup" : "keydown");
        map.put("keymap", "android");
        map.put("flags", Integer.valueOf(keyEvent.getFlags()));
        map.put("plainCodePoint", Integer.valueOf(keyEvent.getUnicodeChar(0)));
        map.put("codePoint", Integer.valueOf(keyEvent.getUnicodeChar()));
        map.put("keyCode", Integer.valueOf(keyEvent.getKeyCode()));
        map.put("scanCode", Integer.valueOf(keyEvent.getScanCode()));
        map.put("metaState", Integer.valueOf(keyEvent.getMetaState()));
        map.put("character", chA.toString());
        map.put("source", Integer.valueOf(keyEvent.getSource()));
        map.put("deviceId", Integer.valueOf(keyEvent.getDeviceId()));
        map.put("repeatCount", Integer.valueOf(keyEvent.getRepeatCount()));
        pVar.v(map, new w(wVar, 6));
    }

    @Override // E.m
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public C0004d L(E.l lVar) throws Exception {
        MediaCodec mediaCodecCreateByCodecName;
        String str = ((E.q) lVar.f522a).f529a;
        C0004d c0004d = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                C0004d c0004d2 = new C0004d(mediaCodecCreateByCodecName, (HandlerThread) ((C0003c) this.f275k).get(), new E.g(mediaCodecCreateByCodecName, (HandlerThread) ((C0003c) this.f276l).get()), (p) lVar.f527f);
                try {
                    Trace.endSection();
                    Surface surface = (Surface) lVar.f525d;
                    C0004d.g(c0004d2, (MediaFormat) lVar.f523b, surface, (MediaCrypto) lVar.f526e, (surface == null && ((E.q) lVar.f522a).f536h && p044r.w.f4543a >= 35) ? 8 : 0);
                    return c0004d2;
                } catch (Exception e2) {
                    e = e2;
                    c0004d = c0004d2;
                    if (c0004d != null) {
                        c0004d.release();
                    } else if (mediaCodecCreateByCodecName != null) {
                        mediaCodecCreateByCodecName.release();
                    }
                    throw e;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Exception e4) {
            e = e4;
            mediaCodecCreateByCodecName = null;
        }
    }

    public byte[] V(p011e0.a aVar) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.f276l;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.f275k;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(aVar.f2881j);
            dataOutputStream.writeByte(0);
            String str = aVar.f2882k;
            if (str == null) {
                str = "";
            }
            dataOutputStream.writeBytes(str);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(aVar.f2883l);
            dataOutputStream.writeLong(aVar.m);
            dataOutputStream.write(aVar.f2884n);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    public T.o W(Object... objArr) {
        Constructor constructorE;
        synchronized (((AtomicBoolean) this.f276l)) {
            try {
                if (!((AtomicBoolean) this.f276l).get()) {
                    try {
                        constructorE = ((A0.a) this.f275k).e();
                    } catch (ClassNotFoundException unused) {
                        ((AtomicBoolean) this.f276l).set(true);
                        constructorE = null;
                    } catch (Exception e2) {
                        throw new RuntimeException("Error instantiating extension", e2);
                    }
                }
                constructorE = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (constructorE == null) {
            return null;
        }
        try {
            return (T.o) constructorE.newInstance(objArr);
        } catch (Exception e3) {
            throw new IllegalStateException("Unexpected error creating extractor", e3);
        }
    }

    public void Y(d dVar) {
        H.q qVar = (H.q) this.f276l;
        H hA = H.f684c;
        String str = (String) ((K) dVar.f276l).f703a.get("range");
        if (str != null) {
            try {
                hA = H.a(str);
            } catch (D e2) {
                qVar.f807j.I("SDP format error.", e2);
                return;
            }
        }
        Uri uri = qVar.f813q;
        A.c cVar = qVar.f807j;
        S0.r.d("initialCapacity", 4);
        Object[] objArrCopyOf = new Object[4];
        int i2 = 0;
        int i3 = 0;
        while (true) {
            Z z2 = ((K) dVar.f276l).f704b;
            if (i2 >= z2.m) {
                Z zH = S0.I.h(i3, objArrCopyOf);
                if (zH.isEmpty()) {
                    cVar.I("No playable track.", null);
                    return;
                }
                cVar.getClass();
                long j2 = hA.f687b;
                v vVar = (v) cVar.f1k;
                for (int i4 = 0; i4 < zH.m; i4++) {
                    u uVar = new u(vVar, (H.z) zH.get(i4), i4, vVar.f847q);
                    vVar.f844n.add(uVar);
                    uVar.f831b.f(uVar.f830a.f827b, vVar.f843l, 0);
                }
                H.y yVar = (H.y) vVar.f846p.f1k;
                yVar.f862u = p044r.w.J(j2 - hA.f686a);
                yVar.f863v = !(j2 == -9223372036854775807L);
                yVar.f864w = j2 == -9223372036854775807L;
                yVar.f865x = false;
                yVar.w();
                qVar.f821y = true;
                return;
            }
            C0007c c0007c = (C0007c) z2.get(i2);
            String strU = p000a.a.U(c0007c.f747j.f735b);
            strU.getClass();
            switch (strU) {
                case "MPEG4-GENERIC":
                case "L8":
                case "AC3":
                case "AMR":
                case "L16":
                case "VP8":
                case "VP9":
                case "H264":
                case "H265":
                case "OPUS":
                case "PCMA":
                case "PCMU":
                case "MP4A-LATM":
                case "AMR-WB":
                case "MP4V-ES":
                case "H263-1998":
                case "H263-2000":
                    H.z zVar = new H.z((H.r) dVar.f275k, c0007c, uri);
                    int i5 = i3 + 1;
                    int iE = C.e(objArrCopyOf.length, i5);
                    if (iE > objArrCopyOf.length) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iE);
                    }
                    objArrCopyOf[i3] = zVar;
                    i3 = i5;
                    break;
            }
            i2++;
        }
    }

    public void Z() {
        H.q qVar = (H.q) this.f276l;
        p044r.k.g(qVar.f820x == 2);
        qVar.f820x = 1;
        qVar.f805A = false;
        long j2 = qVar.f806B;
        if (j2 != -9223372036854775807L) {
            qVar.e(p044r.w.V(j2));
        }
    }

    @Override // E.n
    public void a(Bundle bundle) {
        ((MediaCodec) this.f275k).setParameters(bundle);
    }

    public MotionEvent a0(p001a1.D d2) {
        long j2 = d2.f2562a;
        LongSparseArray longSparseArray = (LongSparseArray) this.f275k;
        PriorityQueue priorityQueue = (PriorityQueue) this.f276l;
        while (!priorityQueue.isEmpty() && ((Long) priorityQueue.peek()).longValue() < j2) {
            longSparseArray.remove(((Long) priorityQueue.poll()).longValue());
        }
        if (!priorityQueue.isEmpty() && ((Long) priorityQueue.peek()).longValue() == j2) {
            priorityQueue.poll();
        }
        MotionEvent motionEvent = (MotionEvent) longSparseArray.get(j2);
        longSparseArray.remove(j2);
        return motionEvent;
    }

    @Override // E.n
    public void b(int i2, p050u.b bVar, long j2, int i3) {
        ((MediaCodec) this.f275k).queueSecureInputBuffer(i2, 0, bVar.f4871i, j2, i3);
    }

    public I b0(int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = (int[]) this.f275k;
            if (i3 >= iArr.length) {
                p044r.k.k("BaseMediaChunkOutput", "Unmatched track of type: " + i2);
                return new T.n();
            }
            if (i2 == iArr[i3]) {
                return ((b0[]) this.f276l)[i3];
            }
            i3++;
        }
    }

    @Override // E.n
    public void c(int i2, int i3, long j2, int i4) {
        ((MediaCodec) this.f275k).queueInputBuffer(i2, 0, i3, j2, i4);
    }

    @Override // E.n
    public int d(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = ((MediaCodec) this.f275k).dequeueOutputBuffer(bufferInfo, 0L);
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // E.n
    public void e(long j2, int i2) {
        ((MediaCodec) this.f275k).releaseOutputBuffer(i2, j2);
    }

    @Override // E.n
    public void f(int i2) {
        ((MediaCodec) this.f275k).releaseOutputBuffer(i2, false);
    }

    @Override // E.n
    public void flush() {
        ((MediaCodec) this.f275k).flush();
    }

    @Override // p031l1.d
    public void g(ByteBuffer byteBuffer, c1.f fVar) {
        p pVar = (p) this.f276l;
        try {
            ((p031l1.b) this.f275k).b(((p031l1.m) pVar.f339k).b(byteBuffer), new d(this, fVar, 28, false));
        } catch (RuntimeException e2) {
            Log.e("BasicMessageChannel#" + ((String) pVar.f340l), "Failed to handle message", e2);
            fVar.a(null);
        }
    }

    @Override // p028k1.j
    public void h(boolean z2) {
        ((io.flutter.plugin.platform.r) ((io.flutter.plugin.platform.r) this.f275k).f3200F.f3172k).f3195A = z2;
    }

    @Override // io.flutter.plugin.platform.j
    public void i(io.flutter.view.n nVar) {
        ((io.flutter.plugin.platform.r) this.f275k).f3208r.f3142a = nVar;
        ((io.flutter.plugin.platform.q) this.f276l).f3184q.f3142a = nVar;
    }

    @Override // p031l1.o
    public void j(p031l1.n nVar, p028k1.k kVar) {
        p012e1.b bVar = (p012e1.b) this.f276l;
        if (((p) bVar.f2888k) == null) {
            kVar.d((Map) this.f275k);
            return;
        }
        String str = (String) nVar.f3665j;
        str.getClass();
        if (!str.equals("getKeyboardState")) {
            kVar.b();
            return;
        }
        try {
            this.f275k = Collections.unmodifiableMap(((p001a1.w) ((y[]) ((p) bVar.f2888k).f338j)[0]).f2666k);
        } catch (IllegalStateException e2) {
            kVar.a("error", e2.getMessage(), null);
        }
        kVar.d((Map) this.f275k);
    }

    @Override // T.q
    public void k() {
        v vVar = (v) this.f276l;
        vVar.f842k.post(new H.s(vVar, 0));
    }

    @Override // p028k1.j
    public void l(int i2, double d2, double d3) {
        if (((io.flutter.plugin.platform.q) this.f276l).t(i2) != null) {
            return;
        }
        ((io.flutter.plugin.platform.r) this.f275k).f3200F.l(i2, d2, d3);
    }

    @Override // p028k1.j
    public void m(int i2, int i3) {
        io.flutter.plugin.platform.q qVar = (io.flutter.plugin.platform.q) this.f276l;
        if (qVar.t(i2) != null) {
            qVar.f3193z.m(i2, i3);
        } else {
            ((io.flutter.plugin.platform.r) this.f275k).f3200F.m(i2, i3);
        }
    }

    @Override // io.flutter.plugin.platform.j
    public boolean n(int i2) {
        if (((io.flutter.plugin.platform.q) this.f276l).t(i2) != null) {
            return false;
        }
        return ((io.flutter.plugin.platform.r) this.f275k).n(i2);
    }

    @Override // C.r
    public P.r o(m mVar, j jVar) {
        return new d(3, ((r) this.f275k).o(mVar, jVar), (List) this.f276l);
    }

    @Override // E.n
    public void p(int i2) {
        ((MediaCodec) this.f275k).setVideoScalingMode(i2);
    }

    @Override // P.r
    public Object q(Uri uri, p048t.j jVar) {
        G.a aVar = (G.a) ((P.r) this.f275k).q(uri, jVar);
        List list = (List) this.f276l;
        return (list == null || list.isEmpty()) ? aVar : (G.a) aVar.a(list);
    }

    @Override // p028k1.j
    public void r(p028k1.g gVar) {
        ((io.flutter.plugin.platform.r) this.f275k).f3200F.r(gVar);
    }

    @Override // E.n
    public void release() {
        p pVar = (p) this.f276l;
        MediaCodec mediaCodec = (MediaCodec) this.f275k;
        try {
            int i2 = p044r.w.f4543a;
            if (i2 >= 30 && i2 < 33) {
                mediaCodec.stop();
            }
        } finally {
            if (p044r.w.f4543a >= 35 && pVar != null) {
                pVar.u(mediaCodec);
            }
            mediaCodec.release();
        }
    }

    @Override // io.flutter.plugin.platform.j
    public SurfaceView t(int i2) {
        io.flutter.plugin.platform.q qVar = (io.flutter.plugin.platform.q) this.f276l;
        return qVar.t(i2) != null ? qVar.t(i2) : ((io.flutter.plugin.platform.r) this.f275k).t(i2);
    }

    @Override // p028k1.j
    public void v(p028k1.h hVar) {
        io.flutter.plugin.platform.q qVar = (io.flutter.plugin.platform.q) this.f276l;
        if (qVar.t(hVar.f3450a) != null) {
            qVar.f3193z.v(hVar);
        } else {
            ((io.flutter.plugin.platform.r) this.f275k).f3200F.v(hVar);
        }
    }

    @Override // E.n
    public void w(R.f fVar, Handler handler) {
        ((MediaCodec) this.f275k).setOnFrameRenderedListener(new C0002b(this, fVar, 1), handler);
    }

    @Override // E.n
    public MediaFormat x() {
        return ((MediaCodec) this.f275k).getOutputFormat();
    }

    @Override // p028k1.j
    public void y(int i2) {
        io.flutter.plugin.platform.q qVar = (io.flutter.plugin.platform.q) this.f276l;
        if (qVar.t(i2) != null) {
            qVar.f3193z.y(i2);
        } else {
            ((io.flutter.plugin.platform.r) this.f275k).f3200F.y(i2);
        }
    }

    @Override // E.n
    public void z() {
        ((MediaCodec) this.f275k).detachOutputSurface();
    }

    public /* synthetic */ d(int i2, Object obj, Object obj2) {
        this.f274j = i2;
        this.f275k = obj;
        this.f276l = obj2;
    }

    public /* synthetic */ d(Object obj, Object obj2, int i2, boolean z2) {
        this.f274j = i2;
        this.f276l = obj;
        this.f275k = obj2;
    }

    public d(p028k1.b bVar) {
        this.f274j = 15;
        this.f276l = new Q1.i();
        this.f275k = bVar;
    }

    public d(p012e1.b bVar) {
        this.f274j = 20;
        this.f276l = bVar;
        this.f275k = new HashMap();
    }

    public d(int i2, byte b2) {
        this.f274j = i2;
        switch (i2) {
            case 16:
                this.f275k = new LongSparseArray();
                this.f276l = new PriorityQueue();
                break;
            case 17:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.f275k = byteArrayOutputStream;
                this.f276l = new DataOutputStream(byteArrayOutputStream);
                break;
            default:
                this.f275k = new ReentrantLock();
                this.f276l = new LinkedHashMap();
                break;
        }
    }

    public d(View view, InputMethodManager inputMethodManager, p012e1.b bVar) {
        this.f274j = 18;
        if (Build.VERSION.SDK_INT >= 33) {
            view.setAutoHandwritingEnabled(false);
        }
        this.f276l = view;
        this.f275k = inputMethodManager;
        bVar.f2888k = this;
    }

    public d(K0.b bVar) {
        this.f274j = 8;
        d dVar = new d(7, (byte) 0);
        this.f275k = bVar;
        this.f276l = dVar;
    }

    public d(R.r rVar, R.v vVar) {
        this.f274j = 11;
        this.f275k = rVar;
        this.f276l = vVar;
        new C0136n(new C0135m());
    }

    public d(c1.b bVar, int i2) {
        this.f274j = i2;
        switch (i2) {
            case 22:
                p012e1.b bVar2 = new p012e1.b(this, 7);
                p031l1.i iVar = new p031l1.i(bVar, "flutter/platform", p031l1.l.f3663a);
                this.f275k = iVar;
                iVar.b(bVar2);
                break;
            case 23:
                p012e1.b bVar3 = new p012e1.b(this, 9);
                p031l1.i iVar2 = new p031l1.i(bVar, "flutter/platform_views_2", p031l1.s.f3670a);
                this.f275k = iVar2;
                iVar2.b(bVar3);
                break;
            case 24:
                p012e1.b bVar4 = new p012e1.b(this, 8);
                p031l1.i iVar3 = new p031l1.i(bVar, "flutter/platform_views", p031l1.s.f3670a);
                this.f275k = iVar3;
                iVar3.b(bVar4);
                break;
            case 25:
            case 26:
            default:
                p012e1.b bVar5 = new p012e1.b(this, 4);
                p031l1.i iVar4 = new p031l1.i(bVar, "flutter/localization", p031l1.l.f3663a);
                this.f275k = iVar4;
                iVar4.b(bVar5);
                break;
            case 27:
                p012e1.b bVar6 = new p012e1.b(this, 18);
                p031l1.i iVar5 = new p031l1.i(bVar, "flutter/textinput", p031l1.l.f3663a);
                this.f275k = iVar5;
                iVar5.b(bVar6);
                break;
        }
    }

    public d(int i2) {
        this.f274j = 1;
        C0003c c0003c = new C0003c(i2, 0);
        C0003c c0003c2 = new C0003c(i2, 1);
        this.f275k = c0003c;
        this.f276l = c0003c2;
    }

    public d(c1.b bVar, PackageManager packageManager) {
        this.f274j = 25;
        p012e1.b bVar2 = new p012e1.b(this, 10);
        this.f275k = packageManager;
        new p031l1.i(bVar, "flutter/processtext", p031l1.s.f3670a).b(bVar2);
    }

    public d(MediaCodec mediaCodec, p pVar) {
        this.f274j = 2;
        this.f275k = mediaCodec;
        this.f276l = pVar;
        if (p044r.w.f4543a < 35 || pVar == null) {
            return;
        }
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) pVar.f340l;
        if (loudnessCodecController == null || loudnessCodecController.addMediaCodec(mediaCodec)) {
            p044r.k.g(((HashSet) pVar.f338j).add(mediaCodec));
        }
    }

    public d(H.q qVar) {
        this.f274j = 4;
        this.f276l = qVar;
        this.f275k = p044r.w.m(null);
    }

    public d(A0.a aVar) {
        this.f274j = 12;
        this.f275k = aVar;
        this.f276l = new AtomicBoolean(false);
    }

    @Override // T.q
    public void s(T.C c2) {
    }
}
