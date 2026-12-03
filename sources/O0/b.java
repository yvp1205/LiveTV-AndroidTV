package O0;

import E1.h;
import android.content.Context;
import android.view.WindowInsets;
import android.view.WindowManager;
import p029l.q;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f1782a = new b();

    public final q a(Context context) {
        h.e(context, "context");
        WindowInsets windowInsets = ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getWindowInsets();
        h.d(windowInsets, "context.getSystemService…indowMetrics.windowInsets");
        return q.a(null, windowInsets);
    }
}
