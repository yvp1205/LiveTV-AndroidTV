package p048t;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p044r.w;

/* JADX INFO: renamed from: t.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0148b extends c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final AssetManager f4780n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Uri f4781o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public InputStream f4782p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f4783q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4784r;

    public C0148b(Context context) {
        super(false);
        this.f4780n = context.getAssets();
    }

    @Override // p048t.h
    public final long c(k kVar) throws C0147a {
        try {
            Uri uri = kVar.f4805a;
            long j2 = kVar.f4809e;
            this.f4781o = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            f();
            InputStream inputStreamOpen = this.f4780n.open(path, 1);
            this.f4782p = inputStreamOpen;
            if (inputStreamOpen.skip(j2) < j2) {
                throw new C0147a(null, 2008);
            }
            long j3 = kVar.f4810f;
            if (j3 != -1) {
                this.f4783q = j3;
            } else {
                long jAvailable = this.f4782p.available();
                this.f4783q = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f4783q = -1L;
                }
            }
            this.f4784r = true;
            i(kVar);
            return this.f4783q;
        } catch (C0147a e2) {
            throw e2;
        } catch (IOException e3) {
            throw new C0147a(e3, e3 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // p048t.h
    public final void close() {
        this.f4781o = null;
        try {
            try {
                InputStream inputStream = this.f4782p;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f4782p = null;
                if (this.f4784r) {
                    this.f4784r = false;
                    b();
                }
            } catch (IOException e2) {
                throw new C0147a(e2, 2000);
            }
        } catch (Throwable th) {
            this.f4782p = null;
            if (this.f4784r) {
                this.f4784r = false;
                b();
            }
            throw th;
        }
    }

    @Override // p037o.InterfaceC0129g
    public final int read(byte[] bArr, int i2, int i3) throws C0147a {
        if (i3 == 0) {
            return 0;
        }
        long j2 = this.f4783q;
        if (j2 != 0) {
            if (j2 != -1) {
                try {
                    i3 = (int) Math.min(j2, i3);
                } catch (IOException e2) {
                    throw new C0147a(e2, 2000);
                }
            }
            InputStream inputStream = this.f4782p;
            int i4 = w.f4543a;
            int i5 = inputStream.read(bArr, i2, i3);
            if (i5 != -1) {
                long j3 = this.f4783q;
                if (j3 != -1) {
                    this.f4783q = j3 - ((long) i5);
                }
                a(i5);
                return i5;
            }
        }
        return -1;
    }

    @Override // p048t.h
    public final Uri v() {
        return this.f4781o;
    }
}
