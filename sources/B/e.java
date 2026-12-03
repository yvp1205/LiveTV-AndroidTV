package B;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class e extends M.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public byte[] f74s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile boolean f75t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public byte[] f76u;

    @Override // P.l
    public final void d() {
        try {
            this.f1490r.c(this.f1484k);
            int i2 = 0;
            int i3 = 0;
            while (i2 != -1 && !this.f75t) {
                byte[] bArr = this.f74s;
                if (bArr.length < i3 + 16384) {
                    this.f74s = Arrays.copyOf(bArr, bArr.length + 16384);
                }
                i2 = this.f1490r.read(this.f74s, i3, 16384);
                if (i2 != -1) {
                    i3 += i2;
                }
            }
            if (!this.f75t) {
                this.f76u = Arrays.copyOf(this.f74s, i3);
            }
        } finally {
            p012e1.d.i(this.f1490r);
        }
    }

    @Override // P.l
    public final void w() {
        this.f75t = true;
    }
}
