package p048t;

import java.io.InputStream;
import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public final class j extends InputStream {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h f4800j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final k f4801k;
    public boolean m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4803n = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final byte[] f4802l = new byte[1];

    public j(h hVar, k kVar) {
        this.f4800j = hVar;
        this.f4801k = kVar;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4803n) {
            return;
        }
        this.f4800j.close();
        this.f4803n = true;
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.f4802l;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) {
        k.g(!this.f4803n);
        boolean z2 = this.m;
        h hVar = this.f4800j;
        if (!z2) {
            hVar.c(this.f4801k);
            this.m = true;
        }
        int i4 = hVar.read(bArr, i2, i3);
        if (i4 == -1) {
            return -1;
        }
        return i4;
    }
}
