package p037o;

import B.z;
import S0.F;
import S0.I;
import android.net.Uri;
import java.util.List;
import java.util.Objects;
import p012e1.d;
import p044r.w;

/* JADX INFO: renamed from: o.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0141t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f4165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f4167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I f4168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4169e;

    static {
        z.j(0, 1, 2, 3, 4);
        w.E(5);
        w.E(6);
        w.E(7);
    }

    public C0141t(Uri uri, String str, d dVar, List list, I i2, long j2) {
        this.f4165a = uri;
        this.f4166b = C.m(str);
        this.f4167c = list;
        this.f4168d = i2;
        F fI = I.i();
        for (int i3 = 0; i3 < i2.size(); i3++) {
            ((C0143v) i2.get(i3)).getClass();
            fI.a(new C0143v());
        }
        fI.f();
        this.f4169e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0141t)) {
            return false;
        }
        C0141t c0141t = (C0141t) obj;
        return this.f4165a.equals(c0141t.f4165a) && Objects.equals(this.f4166b, c0141t.f4166b) && Objects.equals(null, null) && this.f4167c.equals(c0141t.f4167c) && this.f4168d.equals(c0141t.f4168d) && Long.valueOf(this.f4169e).equals(Long.valueOf(c0141t.f4169e));
    }

    public final int hashCode() {
        int iHashCode = this.f4165a.hashCode() * 31;
        String str = this.f4166b;
        return (int) ((((long) ((this.f4168d.hashCode() + ((this.f4167c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 29791)) * 961)) * 31)) * 31) + this.f4169e);
    }
}
