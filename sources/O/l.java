package O;

import S0.Y;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Spatializer$OnSpatializerStateChangedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f1728a;

    public l(r rVar) {
        this.f1728a = rVar;
    }

    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z2) {
        Y y2 = r.f1760i;
        this.f1728a.c();
    }

    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z2) {
        Y y2 = r.f1760i;
        this.f1728a.c();
    }
}
