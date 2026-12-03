package p044r;

import M.d;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f4504b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4506d;

    public i(Object obj) {
        this.f4503a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        return this.f4503a.equals(((i) obj).f4503a);
    }

    public final int hashCode() {
        return this.f4503a.hashCode();
    }
}
