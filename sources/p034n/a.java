package p034n;

import android.media.MediaDataSource;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class a extends MediaDataSource {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f3721j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ f f3722k;

    public a(f fVar) {
        this.f3722k = fVar;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j2, byte[] bArr, int i2, int i3) {
        if (i3 == 0) {
            return 0;
        }
        if (j2 < 0) {
            return -1;
        }
        try {
            long j3 = this.f3721j;
            f fVar = this.f3722k;
            if (j3 != j2) {
                if (j3 >= 0 && j2 >= j3 + ((long) fVar.f3723j.available())) {
                    return -1;
                }
                fVar.b(j2);
                this.f3721j = j2;
            }
            if (i3 > fVar.f3723j.available()) {
                i3 = fVar.f3723j.available();
            }
            int i4 = fVar.read(bArr, i2, i3);
            if (i4 >= 0) {
                this.f3721j += (long) i4;
                return i4;
            }
        } catch (IOException unused) {
        }
        this.f3721j = -1L;
        return -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
