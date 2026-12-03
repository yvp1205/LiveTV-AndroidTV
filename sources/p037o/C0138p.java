package p037o;

import T.s;
import p044r.w;

/* JADX INFO: renamed from: o.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0138p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4154a;

    static {
        new C0138p(new s());
        w.E(0);
        w.E(1);
        w.E(2);
        w.E(3);
        w.E(4);
        w.E(5);
        w.E(6);
    }

    public C0138p(s sVar) {
        int i2 = w.f4543a;
        this.f4154a = sVar.f2383a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0138p)) {
            return false;
        }
        C0138p c0138p = (C0138p) obj;
        c0138p.getClass();
        return this.f4154a == c0138p.f4154a;
    }

    public final int hashCode() {
        long j2 = this.f4154a;
        return ((((int) 0) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 29791;
    }
}
