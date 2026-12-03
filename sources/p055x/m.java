package p055x;

import android.media.AudioTrack;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f5504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f5506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f5507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f5508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f5509f;

    public m(AudioTrack audioTrack) {
        this.f5504a = new l(audioTrack);
        a();
    }

    public final void a() {
        if (this.f5504a != null) {
            b(0);
        }
    }

    public final void b(int i2) {
        this.f5505b = i2;
        if (i2 == 0) {
            this.f5508e = 0L;
            this.f5509f = -1L;
            this.f5506c = System.nanoTime() / 1000;
            this.f5507d = 10000L;
            return;
        }
        if (i2 == 1) {
            this.f5507d = 10000L;
            return;
        }
        if (i2 == 2 || i2 == 3) {
            this.f5507d = 10000000L;
        } else {
            if (i2 != 4) {
                throw new IllegalStateException();
            }
            this.f5507d = 500000L;
        }
    }
}
