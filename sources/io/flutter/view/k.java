package io.flutter.view;

import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public final class k extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f3281e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(n nVar) {
        super(nVar, 3);
        this.f3281e = nVar;
        this.f3279c = "transition_animation_scale";
        this.f3280d = 1.0f;
    }

    @Override // io.flutter.view.f
    public final boolean a() {
        return Settings.Global.getFloat(this.f3281e.f3347f, this.f3279c, this.f3280d) == 0.0f;
    }
}
