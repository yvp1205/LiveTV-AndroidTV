package p050u;

import D.b;

/* JADX INFO: loaded from: classes.dex */
public final class h extends Thread {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ b f4880j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(b bVar) {
        super("ExoPlayer:SimpleDecoder");
        this.f4880j = bVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        do {
            try {
            } catch (InterruptedException e2) {
                throw new IllegalStateException(e2);
            }
        } while (this.f4880j.h());
    }
}
