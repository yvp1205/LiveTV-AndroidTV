package p052v;

import L.C;
import java.util.Objects;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f5071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f5076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f5077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f5078h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f5079i;

    public P(C c2, long j2, long j3, long j4, long j5, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6 = true;
        k.c(!z5 || z3);
        k.c(!z4 || z3);
        if (z2 && (z3 || z4 || z5)) {
            z6 = false;
        }
        k.c(z6);
        this.f5071a = c2;
        this.f5072b = j2;
        this.f5073c = j3;
        this.f5074d = j4;
        this.f5075e = j5;
        this.f5076f = z2;
        this.f5077g = z3;
        this.f5078h = z4;
        this.f5079i = z5;
    }

    public final P a(long j2) {
        if (j2 == this.f5073c) {
            return this;
        }
        return new P(this.f5071a, this.f5072b, j2, this.f5074d, this.f5075e, this.f5076f, this.f5077g, this.f5078h, this.f5079i);
    }

    public final P b(long j2) {
        if (j2 == this.f5072b) {
            return this;
        }
        return new P(this.f5071a, j2, this.f5073c, this.f5074d, this.f5075e, this.f5076f, this.f5077g, this.f5078h, this.f5079i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && P.class == obj.getClass()) {
            P p2 = (P) obj;
            if (this.f5072b == p2.f5072b && this.f5073c == p2.f5073c && this.f5074d == p2.f5074d && this.f5075e == p2.f5075e && this.f5076f == p2.f5076f && this.f5077g == p2.f5077g && this.f5078h == p2.f5078h && this.f5079i == p2.f5079i) {
                C c2 = p2.f5071a;
                int i2 = w.f4543a;
                if (Objects.equals(this.f5071a, c2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((this.f5071a.hashCode() + 527) * 31) + ((int) this.f5072b)) * 31) + ((int) this.f5073c)) * 31) + ((int) this.f5074d)) * 31) + ((int) this.f5075e)) * 31) + (this.f5076f ? 1 : 0)) * 31) + (this.f5077g ? 1 : 0)) * 31) + (this.f5078h ? 1 : 0)) * 31) + (this.f5079i ? 1 : 0);
    }
}
