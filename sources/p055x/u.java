package p055x;

import C.p;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import p052v.E;

/* JADX INFO: loaded from: classes.dex */
public final class u extends AudioTrack$StreamEventCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f5567a;

    public u(p pVar) {
        this.f5567a = pVar;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i2) {
        v vVar;
        x xVar;
        E e2;
        if (audioTrack.equals(((v) this.f5567a.f340l).f5624v) && (xVar = (vVar = (v) this.f5567a.f340l).f5620r) != null && vVar.f5592V && (e2 = ((y) xVar.f5631j).f570O) != null) {
            e2.a();
        }
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        if (audioTrack.equals(((v) this.f5567a.f340l).f5624v)) {
            ((v) this.f5567a.f340l).f5591U = true;
        }
    }

    public final void onTearDown(AudioTrack audioTrack) {
        v vVar;
        x xVar;
        E e2;
        if (audioTrack.equals(((v) this.f5567a.f340l).f5624v) && (xVar = (vVar = (v) this.f5567a.f340l).f5620r) != null && vVar.f5592V && (e2 = ((y) xVar.f5631j).f570O) != null) {
            e2.a();
        }
    }
}
