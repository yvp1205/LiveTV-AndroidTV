package p043q1;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Long f4466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f4467b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (this.f4466a.equals(iVar.f4466a) && this.f4467b.equals(iVar.f4467b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f4466a, this.f4467b);
    }
}
