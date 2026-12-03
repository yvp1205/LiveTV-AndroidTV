package p059z;

import p044r.k;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5887d;

    public j(long j2, long j3, String str) {
        this.f5886c = str == null ? "" : str;
        this.f5884a = j2;
        this.f5885b = j3;
    }

    public final j a(j jVar, String str) {
        j jVar2;
        long j2;
        String strT = k.t(str, this.f5886c);
        if (jVar != null) {
            long j3 = jVar.f5885b;
            if (strT.equals(k.t(str, jVar.f5886c))) {
                long j4 = this.f5885b;
                if (j4 != -1) {
                    j2 = j3;
                    long j5 = this.f5884a;
                    jVar2 = null;
                    if (j5 + j4 == jVar.f5884a) {
                        return new j(j5, j2 != -1 ? j4 + j2 : -1L, strT);
                    }
                } else {
                    jVar2 = null;
                    j2 = j3;
                }
                if (j2 == -1) {
                    return jVar2;
                }
                long j6 = jVar.f5884a;
                if (j6 + j2 == this.f5884a) {
                    return new j(j6, j4 != -1 ? j2 + j4 : -1L, strT);
                }
                return jVar2;
            }
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j.class == obj.getClass()) {
            j jVar = (j) obj;
            if (this.f5884a == jVar.f5884a && this.f5885b == jVar.f5885b && this.f5886c.equals(jVar.f5886c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f5887d == 0) {
            this.f5887d = this.f5886c.hashCode() + ((((527 + ((int) this.f5884a)) * 31) + ((int) this.f5885b)) * 31);
        }
        return this.f5887d;
    }

    public final String toString() {
        return "RangedUri(referenceUri=" + this.f5886c + ", start=" + this.f5884a + ", length=" + this.f5885b + ")";
    }
}
