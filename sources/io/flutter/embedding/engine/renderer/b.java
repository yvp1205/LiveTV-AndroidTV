package io.flutter.embedding.engine.renderer;

import io.flutter.view.y;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3013j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ y f3014k;

    public /* synthetic */ b(y yVar, int i2) {
        this.f3013j = i2;
        this.f3014k = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3013j) {
            case 0:
                ((FlutterRenderer$ImageReaderSurfaceProducer) this.f3014k).lambda$dequeueImage$0();
                break;
            default:
                ((g) this.f3014k).getClass();
                break;
        }
    }
}
