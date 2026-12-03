package p012e1;

import android.media.MediaDataSource;

/* JADX INFO: loaded from: classes.dex */
public final class e extends MediaDataSource {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ byte[] f2890j;

    public e(byte[] bArr) {
        this.f2890j = bArr;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return this.f2890j.length;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j2, byte[] bArr, int i2, int i3) {
        byte[] bArr2 = this.f2890j;
        if (j2 >= bArr2.length) {
            return -1;
        }
        if (((long) i3) + j2 > bArr2.length) {
            i3 = (int) (((long) bArr2.length) - j2);
        }
        System.arraycopy(bArr2, (int) j2, bArr, i2, i3);
        return i3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
