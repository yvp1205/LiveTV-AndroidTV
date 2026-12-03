package io.flutter.plugin.platform;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f3164c;

    public /* synthetic */ k(j jVar, int i2, int i3) {
        this.f3162a = i3;
        this.f3164c = jVar;
        this.f3163b = i2;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z2) {
        switch (this.f3162a) {
            case 0:
                r rVar = (r) this.f3164c;
                int i2 = this.f3163b;
                if (!z2) {
                    io.flutter.plugin.editing.m mVar = rVar.f3206p;
                    if (mVar != null) {
                        mVar.b(i2);
                    }
                    break;
                } else {
                    p031l1.i iVar = (p031l1.i) rVar.f3207q.f275k;
                    if (iVar != null) {
                        iVar.a("viewFocused", Integer.valueOf(i2), null);
                        break;
                    }
                }
                break;
            default:
                q qVar = (q) this.f3164c;
                int i3 = this.f3163b;
                if (!z2) {
                    io.flutter.plugin.editing.m mVar2 = qVar.f3182o;
                    if (mVar2 != null) {
                        mVar2.b(i3);
                    }
                    break;
                } else {
                    p031l1.i iVar2 = (p031l1.i) qVar.f3183p.f275k;
                    if (iVar2 != null) {
                        iVar2.a("viewFocused", Integer.valueOf(i3), null);
                        break;
                    }
                }
                break;
        }
    }
}
