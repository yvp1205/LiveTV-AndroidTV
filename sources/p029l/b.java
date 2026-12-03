package p029l;

import android.view.DisplayCutout;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayCutout f3502a;

    public b(DisplayCutout displayCutout) {
        this.f3502a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f3502a, ((b) obj).f3502a);
    }

    public final int hashCode() {
        return this.f3502a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f3502a + "}";
    }
}
