package p043q1;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f4459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f4460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f4461d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (this.f4458a.equals(eVar.f4458a) && Objects.equals(this.f4459b, eVar.f4459b) && this.f4460c.equals(eVar.f4460c) && Objects.equals(this.f4461d, eVar.f4461d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f4458a, this.f4459b, this.f4460c, this.f4461d);
    }
}
