package p048t;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class l implements h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Context f4813j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f4814k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h f4815l;
    public q m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C0148b f4816n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public e f4817o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public h f4818p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public B f4819q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public f f4820r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public x f4821s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public h f4822t;

    public l(Context context, h hVar) {
        this.f4813j = context.getApplicationContext();
        hVar.getClass();
        this.f4815l = hVar;
        this.f4814k = new ArrayList();
    }

    public static void b(h hVar, z zVar) {
        if (hVar != null) {
            hVar.p(zVar);
        }
    }

    public final void a(h hVar) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f4814k;
            if (i2 >= arrayList.size()) {
                return;
            }
            hVar.p((z) arrayList.get(i2));
            i2++;
        }
    }

    @Override // p048t.h
    public final long c(k kVar) {
        k.g(this.f4822t == null);
        Uri uri = kVar.f4805a;
        String scheme = uri.getScheme();
        int i2 = w.f4543a;
        String scheme2 = uri.getScheme();
        boolean zIsEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.f4813j;
        if (zIsEmpty || "file".equals(scheme2)) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.m == null) {
                    q qVar = new q(false);
                    this.m = qVar;
                    a(qVar);
                }
                this.f4822t = this.m;
            } else {
                if (this.f4816n == null) {
                    C0148b c0148b = new C0148b(context);
                    this.f4816n = c0148b;
                    a(c0148b);
                }
                this.f4822t = this.f4816n;
            }
        } else if ("asset".equals(scheme)) {
            if (this.f4816n == null) {
                C0148b c0148b2 = new C0148b(context);
                this.f4816n = c0148b2;
                a(c0148b2);
            }
            this.f4822t = this.f4816n;
        } else if ("content".equals(scheme)) {
            if (this.f4817o == null) {
                e eVar = new e(context);
                this.f4817o = eVar;
                a(eVar);
            }
            this.f4822t = this.f4817o;
        } else {
            boolean zEquals = "rtmp".equals(scheme);
            h hVar = this.f4815l;
            if (zEquals) {
                if (this.f4818p == null) {
                    try {
                        h hVar2 = (h) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.f4818p = hVar2;
                        a(hVar2);
                    } catch (ClassNotFoundException unused) {
                        k.w("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e2) {
                        throw new RuntimeException("Error instantiating RTMP extension", e2);
                    }
                    if (this.f4818p == null) {
                        this.f4818p = hVar;
                    }
                }
                this.f4822t = this.f4818p;
            } else if ("udp".equals(scheme)) {
                if (this.f4819q == null) {
                    B b2 = new B(8000);
                    this.f4819q = b2;
                    a(b2);
                }
                this.f4822t = this.f4819q;
            } else if ("data".equals(scheme)) {
                if (this.f4820r == null) {
                    f fVar = new f(false);
                    this.f4820r = fVar;
                    a(fVar);
                }
                this.f4822t = this.f4820r;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.f4821s == null) {
                    x xVar = new x(context);
                    this.f4821s = xVar;
                    a(xVar);
                }
                this.f4822t = this.f4821s;
            } else {
                this.f4822t = hVar;
            }
        }
        return this.f4822t.c(kVar);
    }

    @Override // p048t.h
    public final void close() {
        h hVar = this.f4822t;
        if (hVar != null) {
            try {
                hVar.close();
            } finally {
                this.f4822t = null;
            }
        }
    }

    @Override // p048t.h
    public final Map l() {
        h hVar = this.f4822t;
        return hVar == null ? Collections.EMPTY_MAP : hVar.l();
    }

    @Override // p048t.h
    public final void p(z zVar) {
        zVar.getClass();
        this.f4815l.p(zVar);
        this.f4814k.add(zVar);
        b(this.m, zVar);
        b(this.f4816n, zVar);
        b(this.f4817o, zVar);
        b(this.f4818p, zVar);
        b(this.f4819q, zVar);
        b(this.f4820r, zVar);
        b(this.f4821s, zVar);
    }

    @Override // p037o.InterfaceC0129g
    public final int read(byte[] bArr, int i2, int i3) {
        h hVar = this.f4822t;
        hVar.getClass();
        return hVar.read(bArr, i2, i3);
    }

    @Override // p048t.h
    public final Uri v() {
        h hVar = this.f4822t;
        if (hVar == null) {
            return null;
        }
        return hVar.v();
    }
}
