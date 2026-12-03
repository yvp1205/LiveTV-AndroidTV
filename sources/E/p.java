package E;

import android.media.MediaCodec;

/* JADX INFO: loaded from: classes.dex */
public class p extends p050u.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f528j;

    public p(IllegalStateException illegalStateException, q qVar) {
        StringBuilder sb = new StringBuilder("Decoder failed: ");
        sb.append(qVar == null ? null : qVar.f529a);
        super(sb.toString(), illegalStateException);
        boolean z2 = illegalStateException instanceof MediaCodec.CodecException;
        this.f528j = p044r.w.f4543a >= 23 ? z2 ? ((MediaCodec.CodecException) illegalStateException).getErrorCode() : 0 : p044r.w.v(z2 ? ((MediaCodec.CodecException) illegalStateException).getDiagnosticInfo() : null);
    }
}
