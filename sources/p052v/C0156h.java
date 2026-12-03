package p052v;

import android.text.TextUtils;
import p037o.C0136n;
import p044r.k;

/* JADX INFO: renamed from: v.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0156h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0136n f5216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0136n f5217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5219e;

    public C0156h(String str, C0136n c0136n, C0136n c0136n2, int i2, int i3) {
        k.c(i2 == 0 || i3 == 0);
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        this.f5215a = str;
        c0136n.getClass();
        this.f5216b = c0136n;
        c0136n2.getClass();
        this.f5217c = c0136n2;
        this.f5218d = i2;
        this.f5219e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0156h.class == obj.getClass()) {
            C0156h c0156h = (C0156h) obj;
            if (this.f5218d == c0156h.f5218d && this.f5219e == c0156h.f5219e && this.f5215a.equals(c0156h.f5215a) && this.f5216b.equals(c0156h.f5216b) && this.f5217c.equals(c0156h.f5217c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f5217c.hashCode() + ((this.f5216b.hashCode() + ((this.f5215a.hashCode() + ((((527 + this.f5218d) * 31) + this.f5219e) * 31)) * 31)) * 31);
    }
}
