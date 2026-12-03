package p050u;

import android.media.MediaCodec;
import p031l1.n;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f4863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f4864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f4866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f4867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4868f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4869g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4870h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MediaCodec.CryptoInfo f4871i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final n f4872j;

    public b() {
        n nVar;
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f4871i = cryptoInfo;
        if (w.f4543a >= 24) {
            nVar = new n();
            nVar.f3665j = cryptoInfo;
            nVar.f3666k = new MediaCodec.CryptoInfo.Pattern(0, 0);
        } else {
            nVar = null;
        }
        this.f4872j = nVar;
    }
}
