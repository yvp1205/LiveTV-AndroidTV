package C;

import B.z;
import H.C0015k;
import L.U;
import S0.F;
import S0.G;
import S0.Z;
import T.C0109l;
import T.I;
import android.app.Activity;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.net.Uri;
import android.text.Selection;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.BufferedReader;
import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import p001a1.x;
import p001a1.y;
import p037o.C;
import p037o.C0135m;
import p037o.C0136n;
import p044r.t;
import p044r.w;
import p060z0.A;
import p060z0.E;

/* JADX INFO: loaded from: classes.dex */
public final class p implements p031l1.d, T.q, p042q0.d, A {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f338j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f339k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f340l;

    public /* synthetic */ p(Object obj, Object obj2, Object obj3) {
        this.f338j = obj;
        this.f339k = obj2;
        this.f340l = obj3;
    }

    @Override // T.q
    public I E(int i2, int i3) {
        SparseArray sparseArray = (SparseArray) this.f340l;
        T.q qVar = (T.q) this.f338j;
        if (i3 != 3) {
            return qVar.E(i2, i3);
        }
        p042q0.n nVar = (p042q0.n) sparseArray.get(i2);
        if (nVar != null) {
            return nVar;
        }
        p042q0.n nVar2 = new p042q0.n(qVar.E(i2, i3), (p042q0.j) this.f339k);
        sparseArray.put(i2, nVar2);
        return nVar2;
    }

    @Override // p042q0.d
    public int a(long j2) {
        long[] jArr = (long[]) this.f340l;
        int iA = w.a(jArr, j2, false);
        if (iA < jArr.length) {
            return iA;
        }
        return -1;
    }

    @Override // p060z0.A
    public void b(t tVar, T.q qVar, E e2) {
        this.f339k = tVar;
        e2.a();
        e2.b();
        I iE = qVar.E(e2.f5942d, 5);
        this.f340l = iE;
        iE.a((C0136n) this.f338j);
    }

    @Override // p060z0.A
    public void c(p044r.o oVar) {
        long jD;
        long j2;
        p044r.k.h((t) this.f339k);
        int i2 = w.f4543a;
        t tVar = (t) this.f339k;
        synchronized (tVar) {
            try {
                long j3 = tVar.f4540c;
                jD = j3 != -9223372036854775807L ? j3 + tVar.f4539b : tVar.d();
            } catch (Throwable th) {
                throw th;
            }
        }
        t tVar2 = (t) this.f339k;
        synchronized (tVar2) {
            j2 = tVar2.f4539b;
        }
        if (jD == -9223372036854775807L || j2 == -9223372036854775807L) {
            return;
        }
        C0136n c0136n = (C0136n) this.f338j;
        if (j2 != c0136n.f4144s) {
            C0135m c0135mA = c0136n.a();
            c0135mA.f4105r = j2;
            C0136n c0136n2 = new C0136n(c0135mA);
            this.f338j = c0136n2;
            ((I) this.f340l).a(c0136n2);
        }
        int iA = oVar.a();
        ((I) this.f340l).c(oVar, iA, 0);
        ((I) this.f340l).d(jD, 1, iA, 0, null);
    }

    @Override // p042q0.d
    public long d(int i2) {
        long[] jArr = (long[]) this.f340l;
        p044r.k.c(i2 >= 0);
        p044r.k.c(i2 < jArr.length);
        return jArr[i2];
    }

    @Override // p042q0.d
    public List e(long j2) {
        List list = (List) this.f338j;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            long[] jArr = (long[]) this.f339k;
            int i3 = i2 * 2;
            if (jArr[i3] <= j2 && j2 < jArr[i3 + 1]) {
                p058y0.c cVar = (p058y0.c) list.get(i2);
                p041q.b bVar = cVar.f5802a;
                if (bVar.f4378e == -3.4028235E38f) {
                    arrayList2.add(cVar);
                } else {
                    arrayList.add(bVar);
                }
            }
        }
        Collections.sort(arrayList2, new C0015k(14));
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            p041q.b bVar2 = ((p058y0.c) arrayList2.get(i4)).f5802a;
            arrayList.add(new p041q.b(bVar2.f4374a, bVar2.f4375b, bVar2.f4376c, bVar2.f4377d, (-1) - i4, 1, bVar2.f4380g, bVar2.f4381h, bVar2.f4382i, bVar2.f4386n, bVar2.f4387o, bVar2.f4383j, bVar2.f4384k, bVar2.f4385l, bVar2.m, bVar2.f4388p, bVar2.f4389q));
        }
        return arrayList;
    }

    @Override // p042q0.d
    public int f() {
        return ((long[]) this.f340l).length;
    }

    @Override // p031l1.d
    public void g(ByteBuffer byteBuffer, c1.f fVar) {
        AtomicReference atomicReference = (AtomicReference) this.f339k;
        p043q1.p pVar = (p043q1.p) this.f338j;
        p031l1.i iVar = (p031l1.i) this.f340l;
        String str = iVar.f3658b;
        p031l1.p pVar2 = iVar.f3659c;
        String str2 = (String) pVar2.e(byteBuffer).f3665j;
        if (!str2.equals("listen")) {
            if (!str2.equals("cancel")) {
                fVar.a(null);
                return;
            }
            if (((p031l1.g) atomicReference.getAndSet(null)) == null) {
                fVar.a(pVar2.c("error", "No active stream to cancel", null));
                return;
            }
            try {
                p043q1.n nVar = pVar.f4480a;
                nVar.f4473a = null;
                nVar.d();
                fVar.a(pVar2.a(null));
                return;
            } catch (RuntimeException e2) {
                Log.e("EventChannel#" + str, "Failed to close event stream", e2);
                fVar.a(pVar2.c("error", e2.getMessage(), null));
                return;
            }
        }
        p031l1.h hVar = new p031l1.h(this);
        if (((p031l1.g) atomicReference.getAndSet(hVar)) != null) {
            try {
                p043q1.n nVar2 = pVar.f4480a;
                nVar2.f4473a = null;
                nVar2.d();
            } catch (RuntimeException e3) {
                Log.e("EventChannel#" + str, "Failed to close existing event stream", e3);
            }
        }
        try {
            p043q1.n nVar3 = pVar.f4480a;
            nVar3.f4473a = hVar;
            nVar3.d();
            fVar.a(pVar2.a(null));
        } catch (RuntimeException e4) {
            atomicReference.set(null);
            Log.e("EventChannel#" + str, "Failed to open event stream", e4);
            fVar.a(pVar2.c("error", e4.getMessage(), null));
        }
    }

    public String h(String str, long j2, int i2, long j3) {
        ArrayList arrayList = (ArrayList) this.f338j;
        ArrayList arrayList2 = (ArrayList) this.f340l;
        ArrayList arrayList3 = (ArrayList) this.f339k;
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
            sb.append((String) arrayList.get(i3));
            if (((Integer) arrayList3.get(i3)).intValue() == 1) {
                sb.append(str);
            } else if (((Integer) arrayList3.get(i3)).intValue() == 2) {
                sb.append(String.format(Locale.US, (String) arrayList2.get(i3), Long.valueOf(j2)));
            } else if (((Integer) arrayList3.get(i3)).intValue() == 3) {
                sb.append(String.format(Locale.US, (String) arrayList2.get(i3), Integer.valueOf(i2)));
            } else if (((Integer) arrayList3.get(i3)).intValue() == 4) {
                sb.append(String.format(Locale.US, (String) arrayList2.get(i3), Long.valueOf(j3)));
            }
        }
        sb.append((String) arrayList.get(arrayList3.size()));
        return sb.toString();
    }

    public void i(T.q qVar, E e2) {
        I[] iArr = (I[]) this.f339k;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            e2.a();
            e2.b();
            I iE = qVar.E(e2.f5942d, 3);
            C0136n c0136n = (C0136n) ((List) this.f338j).get(i2);
            String str = c0136n.f4139n;
            p044r.k.b("Invalid closed caption MIME type provided: " + str, "application/cea-608".equals(str) || "application/cea-708".equals(str));
            String str2 = c0136n.f4127a;
            if (str2 == null) {
                e2.b();
                str2 = e2.f5943e;
            }
            C0135m c0135m = new C0135m();
            c0135m.f4089a = str2;
            c0135m.m = C.m(str);
            c0135m.f4093e = c0136n.f4131e;
            c0135m.f4092d = c0136n.f4130d;
            c0135m.f4084G = c0136n.f4121H;
            c0135m.f4103p = c0136n.f4142q;
            z.p(c0135m, iE);
            iArr[i2] = iE;
        }
    }

    public void j(int i2, io.flutter.view.g gVar) {
        ((FlutterJNI) this.f339k).dispatchSemanticsAction(i2, gVar);
    }

    @Override // T.q
    public void k() {
        ((T.q) this.f338j).k();
    }

    public void l(int i2, io.flutter.view.g gVar, Serializable serializable) {
        ((FlutterJNI) this.f339k).dispatchSemanticsAction(i2, gVar, serializable);
    }

    public long m() {
        C0109l c0109l = (C0109l) this.f340l;
        if (c0109l != null) {
            return c0109l.m;
        }
        return -1L;
    }

    public boolean n(KeyEvent keyEvent) {
        y[] yVarArr = (y[]) this.f338j;
        if (((HashSet) this.f339k).remove(keyEvent)) {
            return false;
        }
        if (yVarArr.length <= 0) {
            r(keyEvent);
            return true;
        }
        x xVar = new x(this, keyEvent);
        for (y yVar : yVarArr) {
            M.d dVar = new M.d();
            dVar.f1472b = xVar;
            dVar.f1471a = false;
            yVar.O(keyEvent, dVar);
        }
        return true;
    }

    public boolean o() throws IOException {
        String strTrim;
        ArrayDeque arrayDeque = (ArrayDeque) this.f339k;
        if (((String) this.f340l) == null) {
            if (!arrayDeque.isEmpty()) {
                String str = (String) arrayDeque.poll();
                str.getClass();
                this.f340l = str;
                return true;
            }
            do {
                String line = ((BufferedReader) this.f338j).readLine();
                this.f340l = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.f340l = strTrim;
            } while (strTrim.isEmpty());
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    public void p(p048t.h hVar, Uri uri, Map map, long j2, long j3, U u2) throws K.e {
        C0109l c0109l = new C0109l(hVar, j2, j3);
        this.f340l = c0109l;
        if (((T.o) this.f339k) != null) {
            return;
        }
        T.o[] oVarArrD = ((T.r) this.f338j).d(uri, map);
        int length = oVarArrD.length;
        G g2 = S0.I.f2152k;
        S0.r.d("expectedSize", length);
        F f2 = new F(length);
        boolean z2 = true;
        if (oVarArrD.length == 1) {
            this.f339k = oVarArrD[0];
        } else {
            for (T.o oVar : oVarArrD) {
                try {
                    if (oVar.g(c0109l)) {
                        this.f339k = oVar;
                        c0109l.f2373o = 0;
                        break;
                    }
                    f2.c(oVar.e());
                    boolean z3 = ((T.o) this.f339k) != null || c0109l.m == j2;
                    p044r.k.g(z3);
                    c0109l.f2373o = 0;
                } catch (EOFException unused) {
                    if (((T.o) this.f339k) != null || c0109l.m == j2) {
                    }
                } catch (Throwable th) {
                    if (((T.o) this.f339k) == null && c0109l.m != j2) {
                        z2 = false;
                    }
                    p044r.k.g(z2);
                    c0109l.f2373o = 0;
                    throw th;
                }
                p044r.k.g(z3);
                c0109l.f2373o = 0;
            }
            if (((T.o) this.f339k) == null) {
                String str = "None of the available extractors (" + new P1.x(", ").b(S0.r.u(S0.I.k(oVarArrD), new A0.a(5))) + ") could read the stream.";
                uri.getClass();
                Z zF = f2.f();
                K.e eVar = new K.e(str, null, false, 1);
                S0.I.j(zF);
                throw eVar;
            }
        }
        ((T.o) this.f339k).c(u2);
    }

    public String q() {
        if (!o()) {
            throw new NoSuchElementException();
        }
        String str = (String) this.f340l;
        this.f340l = null;
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0095  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b5  */
    public void r(KeyEvent keyEvent) {
        InputConnection inputConnection;
        int selectionStart;
        int selectionEnd;
        int unicodeChar;
        int iMin;
        int iMax;
        HashSet hashSet = (HashSet) this.f339k;
        p001a1.z zVar = (p001a1.z) this.f340l;
        if (zVar != null) {
            io.flutter.plugin.editing.m mVar = ((p001a1.r) zVar).f2639l;
            boolean zSendKeyEvent = false;
            if (mVar.f3113b.isAcceptingText() && (inputConnection = mVar.f3121j) != null) {
                if (inputConnection instanceof io.flutter.plugin.editing.d) {
                    io.flutter.plugin.editing.d dVar = (io.flutter.plugin.editing.d) inputConnection;
                    io.flutter.plugin.editing.g gVar = dVar.f3075d;
                    if (keyEvent.getAction() == 0) {
                        if (keyEvent.getKeyCode() == 21) {
                            zSendKeyEvent = dVar.d(true, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 22) {
                            zSendKeyEvent = dVar.d(false, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 19) {
                            zSendKeyEvent = dVar.e(true, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 20) {
                            zSendKeyEvent = dVar.e(false, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 66 || keyEvent.getKeyCode() == 160) {
                            EditorInfo editorInfo = dVar.f3076e;
                            if ((editorInfo.inputType & 131072) == 0) {
                                dVar.performEditorAction(editorInfo.imeOptions & 255);
                            } else {
                                selectionStart = Selection.getSelectionStart(gVar);
                                selectionEnd = Selection.getSelectionEnd(gVar);
                                unicodeChar = keyEvent.getUnicodeChar();
                                if (selectionStart >= 0 && selectionEnd >= 0 && unicodeChar != 0) {
                                    iMin = Math.min(selectionStart, selectionEnd);
                                    iMax = Math.max(selectionStart, selectionEnd);
                                    dVar.beginBatchEdit();
                                    if (iMin != iMax) {
                                        gVar.delete(iMin, iMax);
                                    }
                                    gVar.insert(iMin, (CharSequence) String.valueOf((char) unicodeChar));
                                    int i2 = iMin + 1;
                                    dVar.setSelection(i2, i2);
                                    dVar.endBatchEdit();
                                }
                            }
                            zSendKeyEvent = true;
                        } else {
                            selectionStart = Selection.getSelectionStart(gVar);
                            selectionEnd = Selection.getSelectionEnd(gVar);
                            unicodeChar = keyEvent.getUnicodeChar();
                            if (selectionStart >= 0) {
                                iMin = Math.min(selectionStart, selectionEnd);
                                iMax = Math.max(selectionStart, selectionEnd);
                                dVar.beginBatchEdit();
                                if (iMin != iMax) {
                                    gVar.delete(iMin, iMax);
                                }
                                gVar.insert(iMin, (CharSequence) String.valueOf((char) unicodeChar));
                                int i3 = iMin + 1;
                                dVar.setSelection(i3, i3);
                                dVar.endBatchEdit();
                                zSendKeyEvent = true;
                            }
                        }
                    }
                } else {
                    zSendKeyEvent = inputConnection.sendKeyEvent(keyEvent);
                }
            }
            if (zSendKeyEvent) {
                return;
            }
            hashSet.add(keyEvent);
            ((p001a1.r) zVar).getRootView().dispatchKeyEvent(keyEvent);
            if (hashSet.remove(keyEvent)) {
                Log.w("KeyboardManager", "A redispatched key event was consumed before reaching KeyboardManager");
            }
        }
    }

    @Override // T.q
    public void s(T.C c2) {
        ((T.q) this.f338j).s(c2);
    }

    public void t(Activity activity, K0.l lVar) {
        WeakHashMap weakHashMap = (WeakHashMap) this.f340l;
        E1.h.e(activity, "activity");
        E1.h.e(lVar, "newLayout");
        ReentrantLock reentrantLock = (ReentrantLock) this.f339k;
        reentrantLock.lock();
        try {
            if (lVar.equals((K0.l) weakHashMap.get(activity))) {
                reentrantLock.unlock();
                return;
            }
            reentrantLock.unlock();
            for (N0.k kVar : ((N0.l) ((A.c) this.f338j).f1k).f1635b) {
                if (kVar.f1629a.equals(activity)) {
                    kVar.f1631c = lVar;
                    kVar.f1630b.accept(lVar);
                }
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public void u(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (!((HashSet) this.f338j).remove(mediaCodec) || (loudnessCodecController = (LoudnessCodecController) this.f340l) == null) {
            return;
        }
        loudnessCodecController.removeMediaCodec(mediaCodec);
    }

    public void v(Serializable serializable, p031l1.c cVar) {
        ((p031l1.f) this.f338j).g((String) this.f340l, ((p031l1.m) this.f339k).a(serializable), cVar == null ? null : new p031l1.a(0, this, cVar));
    }

    public void w(p031l1.b bVar) {
        ((p031l1.f) this.f338j).e((String) this.f340l, bVar == null ? null : new d(this, bVar, 29, false));
    }

    public p(List list) {
        this.f338j = list;
        this.f339k = new I[list.size()];
        this.f340l = new p046s.r(new E.w(this, 25));
    }

    public p(String str) {
        C0135m c0135m = new C0135m();
        c0135m.m = C.m(str);
        this.f338j = new C0136n(c0135m);
    }

    public p(T.q qVar, p042q0.j jVar) {
        this.f338j = qVar;
        this.f339k = jVar;
        this.f340l = new SparseArray();
    }

    public p(int i2) {
        switch (i2) {
            case 7:
                this.f338j = new ConcurrentLinkedQueue();
                break;
            default:
                E.k kVar = E.k.f520j;
                this.f338j = new HashSet();
                this.f339k = kVar;
                break;
        }
    }

    public p(p031l1.f fVar, String str, p031l1.m mVar) {
        this.f338j = fVar;
        this.f340l = str;
        this.f339k = mVar;
    }

    public p(p031l1.i iVar, p043q1.p pVar) {
        this.f340l = iVar;
        this.f339k = new AtomicReference(null);
        this.f338j = pVar;
    }

    public p(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.f339k = arrayDeque;
        this.f338j = bufferedReader;
    }
}
