package p048t;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ContentResolver f4788n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Uri f4789o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AssetFileDescriptor f4790p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public FileInputStream f4791q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f4792r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4793s;

    public e(Context context) {
        super(false);
        this.f4788n = context.getContentResolver();
    }

    @Override // p048t.h
    public final long c(k kVar) throws d {
        int i2;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            try {
                Uri uri = kVar.f4805a;
                long j2 = kVar.f4810f;
                long j3 = kVar.f4809e;
                Uri uriNormalizeScheme = uri.normalizeScheme();
                this.f4789o = uriNormalizeScheme;
                f();
                boolean zEquals = "content".equals(uriNormalizeScheme.getScheme());
                ContentResolver contentResolver = this.f4788n;
                if (zEquals) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
                } else {
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriNormalizeScheme, "r");
                }
                this.f4790p = assetFileDescriptorOpenAssetFileDescriptor;
                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                    i2 = 2000;
                    try {
                        throw new d(new IOException("Could not open file descriptor for: " + uriNormalizeScheme), 2000);
                    } catch (IOException e2) {
                        e = e2;
                        if (e instanceof FileNotFoundException) {
                            i2 = 2005;
                        }
                        throw new d(e, i2);
                    }
                }
                long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                this.f4791q = fileInputStream;
                if (length != -1 && j3 > length) {
                    throw new d(null, 2008);
                }
                long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
                long jSkip = fileInputStream.skip(startOffset + j3) - startOffset;
                if (jSkip != j3) {
                    throw new d(null, 2008);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    long size = channel.size();
                    if (size == 0) {
                        this.f4792r = -1L;
                    } else {
                        long jPosition = size - channel.position();
                        this.f4792r = jPosition;
                        if (jPosition < 0) {
                            throw new d(null, 2008);
                        }
                    }
                } else {
                    long j4 = length - jSkip;
                    this.f4792r = j4;
                    if (j4 < 0) {
                        throw new d(null, 2008);
                    }
                }
                if (j2 != -1) {
                    long j5 = this.f4792r;
                    this.f4792r = j5 == -1 ? j2 : Math.min(j5, j2);
                }
                this.f4793s = true;
                i(kVar);
                return j2 != -1 ? j2 : this.f4792r;
            } catch (IOException e3) {
                e = e3;
                i2 = 2000;
            }
        } catch (d e4) {
            throw e4;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // p048t.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        this.f4789o = null;
        try {
            FileInputStream fileInputStream = this.f4791q;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            this.f4791q = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f4790p;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f4790p = null;
                    if (this.f4793s) {
                        this.f4793s = false;
                        b();
                    }
                } catch (IOException e2) {
                    throw new d(e2, 2000);
                }
            } catch (Throwable th) {
                this.f4790p = null;
                if (this.f4793s) {
                    this.f4793s = false;
                    b();
                }
                throw th;
            }
        } catch (IOException e3) {
            throw new d(e3, 2000);
        }
    }

    @Override // p037o.InterfaceC0129g
    public final int read(byte[] bArr, int i2, int i3) throws d {
        if (i3 == 0) {
            return 0;
        }
        long j2 = this.f4792r;
        if (j2 != 0) {
            if (j2 != -1) {
                try {
                    i3 = (int) Math.min(j2, i3);
                } catch (IOException e2) {
                    throw new d(e2, 2000);
                }
            }
            FileInputStream fileInputStream = this.f4791q;
            int i4 = w.f4543a;
            int i5 = fileInputStream.read(bArr, i2, i3);
            if (i5 != -1) {
                long j3 = this.f4792r;
                if (j3 != -1) {
                    this.f4792r = j3 - ((long) i5);
                }
                a(i5);
                return i5;
            }
        }
        return -1;
    }

    @Override // p048t.h
    public final Uri v() {
        return this.f4789o;
    }
}
