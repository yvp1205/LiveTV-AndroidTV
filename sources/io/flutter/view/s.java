package io.flutter.view;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f3377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3378b;

    public s(View view, int i2) {
        this.f3377a = view;
        this.f3378b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f3378b == sVar.f3378b && this.f3377a.equals(sVar.f3377a);
    }

    public final int hashCode() {
        return ((this.f3377a.hashCode() + 31) * 31) + this.f3378b;
    }
}
