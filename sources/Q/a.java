package Q;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Executor {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Executor f1919j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ A0.a f1920k;

    public a(ExecutorService executorService, A0.a aVar) {
        this.f1919j = executorService;
        this.f1920k = aVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f1919j.execute(runnable);
    }
}
