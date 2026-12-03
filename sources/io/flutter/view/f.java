package io.flutter.view;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f3248b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(n nVar, int i2) {
        super(new Handler());
        this.f3248b = nVar;
        this.f3247a = i2;
    }

    public abstract boolean a();

    @Override // android.database.ContentObserver
    public final void onChange(boolean z2, Uri uri) {
        n nVar = this.f3248b;
        if (nVar.f3361u) {
            return;
        }
        nVar.n(this.f3247a, a());
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z2) {
        onChange(z2, null);
    }
}
