package p037o;

import p044r.w;

/* JADX INFO: renamed from: o.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0140s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4164e;

    static {
        new r().a();
        w.E(0);
        w.E(1);
        w.E(2);
        w.E(3);
        w.E(4);
    }

    public C0140s(r rVar) {
        long j2 = rVar.f4155a;
        long j3 = rVar.f4156b;
        long j4 = rVar.f4157c;
        float f2 = rVar.f4158d;
        float f3 = rVar.f4159e;
        this.f4160a = j2;
        this.f4161b = j3;
        this.f4162c = j4;
        this.f4163d = f2;
        this.f4164e = f3;
    }

    public final r a() {
        r rVar = new r();
        rVar.f4155a = this.f4160a;
        rVar.f4156b = this.f4161b;
        rVar.f4157c = this.f4162c;
        rVar.f4158d = this.f4163d;
        rVar.f4159e = this.f4164e;
        return rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0140s)) {
            return false;
        }
        C0140s c0140s = (C0140s) obj;
        return this.f4160a == c0140s.f4160a && this.f4161b == c0140s.f4161b && this.f4162c == c0140s.f4162c && this.f4163d == c0140s.f4163d && this.f4164e == c0140s.f4164e;
    }

    public final int hashCode() {
        long j2 = this.f4160a;
        long j3 = this.f4161b;
        int i2 = ((((int) (j2 ^ (j2 >>> 32))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.f4162c;
        int i3 = (i2 + ((int) ((j4 >>> 32) ^ j4))) * 31;
        float f2 = this.f4163d;
        int iFloatToIntBits = (i3 + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
        float f3 = this.f4164e;
        return iFloatToIntBits + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0);
    }
}
