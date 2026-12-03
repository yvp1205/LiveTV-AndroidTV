package p055x;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Executor {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Handler f5566j;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f5566j.post(runnable);
    }
}
