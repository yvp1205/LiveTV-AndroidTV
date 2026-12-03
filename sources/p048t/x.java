package p048t;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.List;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class x extends c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Context f4845n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public k f4846o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AssetFileDescriptor f4847p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public FileInputStream f4848q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f4849r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4850s;

    public x(Context context) {
        super(false);
        this.f4845n = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i2) {
        return Uri.parse("rawresource:///" + i2);
    }

    @Override // p048t.h
    public final long c(k kVar) throws w {
        Resources resourcesForApplication;
        int identifier;
        int i2;
        Resources resources;
        this.f4846o = kVar;
        f();
        Uri uri = kVar.f4805a;
        long j2 = kVar.f4810f;
        long j3 = kVar.f4809e;
        Uri uriNormalizeScheme = uri.normalizeScheme();
        boolean zEquals = TextUtils.equals("rawresource", uriNormalizeScheme.getScheme());
        Context context = this.f4845n;
        if (zEquals) {
            resources = context.getResources();
            List<String> pathSegments = uriNormalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                throw new w("rawresource:// URI must have exactly one path element, found " + pathSegments.size(), null, 2000);
            }
            try {
                i2 = Integer.parseInt(pathSegments.get(0));
            } catch (NumberFormatException unused) {
                throw new w("Resource identifier must be an integer.", null, 1004);
            }
        } else {
            if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                throw new w("Unsupported URI scheme (" + uriNormalizeScheme.getScheme() + "). Only android.resource is supported.", null, 1004);
            }
            String path = uriNormalizeScheme.getPath();
            path.getClass();
            if (path.startsWith("/")) {
                path = path.substring(1);
            }
            String packageName = TextUtils.isEmpty(uriNormalizeScheme.getHost()) ? context.getPackageName() : uriNormalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e2) {
                    throw new w("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e2, 2005);
                }
            }
            if (path.matches("\\d+")) {
                try {
                    identifier = Integer.parseInt(path);
                } catch (NumberFormatException unused2) {
                    throw new w("Resource identifier must be an integer.", null, 1004);
                }
            } else {
                identifier = resourcesForApplication.getIdentifier(packageName + ":" + path, "raw", null);
                if (identifier == 0) {
                    throw new w("Resource not found.", null, 2005);
                }
            }
            i2 = identifier;
            resources = resourcesForApplication;
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resources.openRawResourceFd(i2);
            if (assetFileDescriptorOpenRawResourceFd == null) {
                throw new w("Resource is compressed: " + uriNormalizeScheme, null, 2000);
            }
            this.f4847p = assetFileDescriptorOpenRawResourceFd;
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(this.f4847p.getFileDescriptor());
            this.f4848q = fileInputStream;
            try {
                if (length != -1 && j3 > length) {
                    throw new w(null, null, 2008);
                }
                long startOffset = this.f4847p.getStartOffset();
                long jSkip = fileInputStream.skip(startOffset + j3) - startOffset;
                if (jSkip != j3) {
                    throw new w(null, null, 2008);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    if (channel.size() == 0) {
                        this.f4849r = -1L;
                    } else {
                        long size = channel.size() - channel.position();
                        this.f4849r = size;
                        if (size < 0) {
                            throw new w(null, null, 2008);
                        }
                    }
                } else {
                    long j4 = length - jSkip;
                    this.f4849r = j4;
                    if (j4 < 0) {
                        throw new i(2008);
                    }
                }
                if (j2 != -1) {
                    long j5 = this.f4849r;
                    this.f4849r = j5 == -1 ? j2 : Math.min(j5, j2);
                }
                this.f4850s = true;
                i(kVar);
                return j2 != -1 ? j2 : this.f4849r;
            } catch (w e3) {
                throw e3;
            } catch (IOException e4) {
                throw new w(null, e4, 2000);
            }
        } catch (Resources.NotFoundException e5) {
            throw new w(null, e5, 2005);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // p048t.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        this.f4846o = null;
        try {
            FileInputStream fileInputStream = this.f4848q;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            this.f4848q = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f4847p;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f4847p = null;
                    if (this.f4850s) {
                        this.f4850s = false;
                        b();
                    }
                } catch (IOException e2) {
                    throw new w(null, e2, 2000);
                }
            } catch (Throwable th) {
                this.f4847p = null;
                if (this.f4850s) {
                    this.f4850s = false;
                    b();
                }
                throw th;
            }
        } catch (IOException e3) {
            throw new w(null, e3, 2000);
        }
    }

    @Override // p037o.InterfaceC0129g
    public final int read(byte[] bArr, int i2, int i3) throws w {
        if (i3 == 0) {
            return 0;
        }
        long j2 = this.f4849r;
        if (j2 != 0) {
            if (j2 != -1) {
                try {
                    i3 = (int) Math.min(j2, i3);
                } catch (IOException e2) {
                    throw new w(null, e2, 2000);
                }
            }
            FileInputStream fileInputStream = this.f4848q;
            int i4 = w.f4543a;
            int i5 = fileInputStream.read(bArr, i2, i3);
            if (i5 != -1) {
                long j3 = this.f4849r;
                if (j3 != -1) {
                    this.f4849r = j3 - ((long) i5);
                }
                a(i5);
                return i5;
            }
            if (this.f4849r != -1) {
                throw new w("End of stream reached having not read sufficient data.", new EOFException(), 2000);
            }
        }
        return -1;
    }

    @Override // p048t.h
    public final Uri v() {
        k kVar = this.f4846o;
        if (kVar != null) {
            return kVar.f4805a;
        }
        return null;
    }
}
