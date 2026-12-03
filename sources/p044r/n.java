package p044r;

import B.z;
import H.C;
import H.D;
import H.F;
import P.f;
import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Base64;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static n f4520e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f4522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f4524d;

    public n() {
        this.f4524d = new Object();
        this.f4522b = null;
        this.f4523c = null;
        this.f4521a = 0;
    }

    public static void a(int i2, n nVar) {
        synchronized (nVar.f4524d) {
            try {
                if (nVar.f4521a == i2) {
                    return;
                }
                nVar.f4521a = i2;
                for (WeakReference weakReference : (CopyOnWriteArrayList) nVar.f4523c) {
                    f fVar = (f) weakReference.get();
                    if (fVar != null) {
                        fVar.a(i2);
                    } else {
                        ((CopyOnWriteArrayList) nVar.f4523c).remove(weakReference);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized n c(Context context) {
        try {
            if (f4520e == null) {
                f4520e = new n(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f4520e;
    }

    public String b(D d2, Uri uri, int i2) throws p037o.D {
        String str = (String) this.f4524d;
        String str2 = (String) this.f4522b;
        String str3 = (String) this.f4523c;
        int i3 = this.f4521a;
        if (i3 == 1) {
            String strEncodeToString = Base64.encodeToString((d2.f668b + ":" + d2.f669c).getBytes(C.f661p), 0);
            int i4 = w.f4543a;
            Locale locale = Locale.US;
            return z.i("Basic ", strEncodeToString);
        }
        if (i3 != 2) {
            throw new p037o.D(null, new UnsupportedOperationException(), false, 4);
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            String strH = F.h(i2);
            String str4 = d2.f668b + ":" + str2 + ":" + d2.f669c;
            Charset charset = C.f661p;
            String strU = w.U(messageDigest.digest((w.U(messageDigest.digest(str4.getBytes(charset))) + ":" + str3 + ":" + w.U(messageDigest.digest((strH + ":" + uri).getBytes(charset)))).getBytes(charset)));
            if (str.isEmpty()) {
                return String.format(Locale.US, "Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\"", d2.f668b, str2, str3, uri, strU);
            }
            return String.format(Locale.US, "Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\", opaque=\"%s\"", d2.f668b, str2, str3, uri, strU, str);
        } catch (NoSuchAlgorithmException e2) {
            throw new p037o.D(null, e2, false, 4);
        }
    }

    public int d() {
        int i2;
        synchronized (this.f4524d) {
            i2 = this.f4521a;
        }
        return i2;
    }

    public int e() {
        int i2 = this.f4521a;
        if (i2 != 2) {
            return i2 != 3 ? 0 : 512;
        }
        return 2048;
    }

    public void f() {
        HandlerThread handlerThread;
        synchronized (this.f4524d) {
            try {
                k.g(this.f4521a > 0);
                int i2 = this.f4521a - 1;
                this.f4521a = i2;
                if (i2 == 0 && (handlerThread = (HandlerThread) this.f4523c) != null) {
                    handlerThread.quit();
                    this.f4523c = null;
                    this.f4522b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public n(int i2, String str, String str2, String str3) {
        this.f4521a = i2;
        this.f4522b = str;
        this.f4523c = str2;
        this.f4524d = str3;
    }

    public n(Context context) {
        this.f4522b = new Handler(Looper.getMainLooper());
        this.f4523c = new CopyOnWriteArrayList();
        this.f4524d = new Object();
        this.f4521a = 0;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new m(this, 0), intentFilter);
    }

    public n(int i2, String str, int i3, ArrayList arrayList, byte[] bArr) {
        List listUnmodifiableList;
        this.f4522b = str;
        this.f4521a = i3;
        if (arrayList == null) {
            listUnmodifiableList = Collections.EMPTY_LIST;
        } else {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        this.f4523c = listUnmodifiableList;
        this.f4524d = bArr;
    }
}
