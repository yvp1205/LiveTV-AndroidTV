package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class l extends androidx.lifecycle.a {
    final /* synthetic */ m this$0;

    public static final class a extends androidx.lifecycle.a {
        final /* synthetic */ m this$0;

        public a(m mVar) {
            this.this$0 = mVar;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            E1.h.e(activity, "activity");
            this.this$0.b();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            E1.h.e(activity, "activity");
            m mVar = this.this$0;
            int i2 = mVar.f2703a + 1;
            mVar.f2703a = i2;
            if (i2 == 1 && mVar.f2706d) {
                mVar.f2708f.a(d.ON_START);
                mVar.f2706d = false;
            }
        }
    }

    public l(m mVar) {
        this.this$0 = mVar;
    }

    @Override // androidx.lifecycle.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        E1.h.e(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i2 = p.f2711b;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            E1.h.c(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((p) fragmentFindFragmentByTag).f2712a = this.this$0.f2710h;
        }
    }

    @Override // androidx.lifecycle.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        E1.h.e(activity, "activity");
        m mVar = this.this$0;
        int i2 = mVar.f2704b - 1;
        mVar.f2704b = i2;
        if (i2 == 0) {
            Handler handler = mVar.f2707e;
            E1.h.b(handler);
            handler.postDelayed(mVar.f2709g, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        E1.h.e(activity, "activity");
        k.a(activity, new a(this.this$0));
    }

    @Override // androidx.lifecycle.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        E1.h.e(activity, "activity");
        m mVar = this.this$0;
        int i2 = mVar.f2703a - 1;
        mVar.f2703a = i2;
        if (i2 == 0 && mVar.f2705c) {
            mVar.f2708f.a(d.ON_STOP);
            mVar.f2706d = true;
        }
    }
}
