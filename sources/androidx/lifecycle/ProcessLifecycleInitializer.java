package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements D0.b {
    @Override // D0.b
    public final List a() {
        return v1.m.f5305j;
    }

    @Override // D0.b
    public final Object b(Context context) {
        E1.h.e(context, "context");
        D0.a aVarC = D0.a.c(context);
        E1.h.d(aVarC, "getInstance(context)");
        if (!aVarC.f474b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!h.f2695a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            E1.h.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new g());
        }
        m mVar = m.f2702i;
        mVar.getClass();
        mVar.f2707e = new Handler();
        mVar.f2708f.a(d.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        E1.h.c(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new l(mVar));
        return mVar;
    }
}
