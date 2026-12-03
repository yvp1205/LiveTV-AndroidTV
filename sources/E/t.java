package E;

import p037o.C0136n;

/* JADX INFO: loaded from: classes.dex */
public final class t extends Exception {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f538j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f539k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q f540l;
    public final String m;

    public t(C0136n c0136n, z zVar, boolean z2, int i2) {
        this("Decoder init failed: [" + i2 + "], " + c0136n, zVar, c0136n.f4139n, z2, null, "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i2 < 0 ? "neg_" : "") + Math.abs(i2));
    }

    public t(String str, Throwable th, String str2, boolean z2, q qVar, String str3) {
        super(str, th);
        this.f538j = str2;
        this.f539k = z2;
        this.f540l = qVar;
        this.m = str3;
    }
}
