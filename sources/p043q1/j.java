package p043q1;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Long f4468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f4469b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j.class == obj.getClass()) {
            j jVar = (j) obj;
            if (this.f4468a.equals(jVar.f4468a) && this.f4469b.equals(jVar.f4469b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f4468a, this.f4469b);
    }
}
