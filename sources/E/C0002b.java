package E;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.Message;

/* JADX INFO: renamed from: E.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0002b implements MediaCodec.OnFrameRenderedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R.f f480b;

    public /* synthetic */ C0002b(n nVar, R.f fVar, int i2) {
        this.f479a = i2;
        this.f480b = fVar;
    }

    @Override // android.media.MediaCodec.OnFrameRenderedListener
    public final void onFrameRendered(MediaCodec mediaCodec, long j2, long j3) {
        switch (this.f479a) {
            case 0:
                R.f fVar = this.f480b;
                Handler handler = fVar.f1982j;
                if (p044r.w.f4543a >= 30) {
                    fVar.a(j2);
                } else {
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j2 >> 32), (int) j2));
                }
                break;
            default:
                R.f fVar2 = this.f480b;
                Handler handler2 = fVar2.f1982j;
                if (p044r.w.f4543a >= 30) {
                    fVar2.a(j2);
                } else {
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j2 >> 32), (int) j2));
                }
                break;
        }
    }
}
