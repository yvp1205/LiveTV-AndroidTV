package E;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f610c;

    public y(String str, boolean z2, boolean z3) {
        this.f608a = str;
        this.f609b = z2;
        this.f610c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == y.class) {
            y yVar = (y) obj;
            if (TextUtils.equals(this.f608a, yVar.f608a) && this.f609b == yVar.f609b && this.f610c == yVar.f610c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f608a.hashCode() + 31) * 31) + (this.f609b ? 1231 : 1237)) * 31) + (this.f610c ? 1231 : 1237);
    }
}
