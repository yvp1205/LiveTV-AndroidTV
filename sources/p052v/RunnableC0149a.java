package p052v;

import B.f;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

/* JADX INFO: renamed from: v.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0149a extends BroadcastReceiver implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final A f5118j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Handler f5119k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ f f5120l;

    public RunnableC0149a(f fVar, Handler handler, A a2) {
        this.f5120l = fVar;
        this.f5119k = handler;
        this.f5118j = a2;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.f5119k.post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f5120l.f77a) {
            this.f5118j.f4925a.A(-1, 3, false);
        }
    }
}
