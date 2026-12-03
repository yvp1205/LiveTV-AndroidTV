package io.flutter.plugin.platform;

import android.app.AlertDialog;
import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class v extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D f3222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public D f3223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f3224c;

    public v(Context context, D d2, Context context2) {
        super(context);
        this.f3222a = d2;
        this.f3224c = context2;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"window".equals(str)) {
            return super.getSystemService(str);
        }
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        for (int i2 = 0; i2 < stackTrace.length && i2 < 11; i2++) {
            if (stackTrace[i2].getClassName().equals(AlertDialog.class.getCanonicalName()) && stackTrace[i2].getMethodName().equals("<init>")) {
                return this.f3224c.getSystemService(str);
            }
        }
        if (this.f3223b == null) {
            this.f3223b = this.f3222a;
        }
        return this.f3223b;
    }
}
