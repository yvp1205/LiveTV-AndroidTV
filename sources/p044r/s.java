package p044r;

import android.os.Handler;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f4536b = new ArrayList(50);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f4537a;

    public s(Handler handler) {
        this.f4537a = handler;
    }

    public static r b() {
        r rVar;
        ArrayList arrayList = f4536b;
        synchronized (arrayList) {
            try {
                rVar = arrayList.isEmpty() ? new r() : (r) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return rVar;
    }

    public final r a(int i2, Object obj) {
        r rVarB = b();
        rVarB.f4535a = this.f4537a.obtainMessage(i2, obj);
        return rVarB;
    }

    public final boolean c(Runnable runnable) {
        return this.f4537a.post(runnable);
    }

    public final void d(int i2) {
        k.c(i2 != 0);
        this.f4537a.removeMessages(i2);
    }

    public final boolean e(int i2) {
        return this.f4537a.sendEmptyMessage(i2);
    }
}
