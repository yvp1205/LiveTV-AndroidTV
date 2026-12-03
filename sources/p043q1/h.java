package p043q1;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Long f4465a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        return this.f4465a.equals(((h) obj).f4465a);
    }

    public final int hashCode() {
        return Objects.hash(this.f4465a);
    }
}
