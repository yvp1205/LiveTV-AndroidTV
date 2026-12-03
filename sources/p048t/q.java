package p048t;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class q extends c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public RandomAccessFile f4838n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Uri f4839o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f4840p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4841q;

    @Override // p048t.h
    public final long c(k kVar) throws p {
        Uri uri = kVar.f4805a;
        long j2 = kVar.f4809e;
        this.f4839o = uri;
        f();
        try {
            String path = uri.getPath();
            path.getClass();
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
            this.f4838n = randomAccessFile;
            try {
                randomAccessFile.seek(j2);
                long length = kVar.f4810f;
                if (length == -1) {
                    length = this.f4838n.length() - j2;
                }
                this.f4840p = length;
                if (length < 0) {
                    throw new p(null, null, 2008);
                }
                this.f4841q = true;
                i(kVar);
                return this.f4840p;
            } catch (IOException e2) {
                throw new p(e2, 2000);
            }
        } catch (FileNotFoundException e3) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new p(e3, ((e3.getCause() instanceof ErrnoException) && ((ErrnoException) e3.getCause()).errno == OsConstants.EACCES) ? 2006 : 2005);
            }
            throw new p("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=" + uri.getPath() + ",query=" + uri.getQuery() + ",fragment=" + uri.getFragment(), e3, 1004);
        } catch (SecurityException e4) {
            throw new p(e4, 2006);
        } catch (RuntimeException e5) {
            throw new p(e5, 2000);
        }
    }

    @Override // p048t.h
    public final void close() {
        this.f4839o = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f4838n;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f4838n = null;
                if (this.f4841q) {
                    this.f4841q = false;
                    b();
                }
            } catch (IOException e2) {
                throw new p(e2, 2000);
            }
        } catch (Throwable th) {
            this.f4838n = null;
            if (this.f4841q) {
                this.f4841q = false;
                b();
            }
            throw th;
        }
    }

    @Override // p037o.InterfaceC0129g
    public final int read(byte[] bArr, int i2, int i3) throws p {
        if (i3 == 0) {
            return 0;
        }
        long j2 = this.f4840p;
        if (j2 == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f4838n;
            int i4 = w.f4543a;
            int i5 = randomAccessFile.read(bArr, i2, (int) Math.min(j2, i3));
            if (i5 > 0) {
                this.f4840p -= (long) i5;
                a(i5);
            }
            return i5;
        } catch (IOException e2) {
            throw new p(e2, 2000);
        }
    }

    @Override // p048t.h
    public final Uri v() {
        return this.f4839o;
    }
}
