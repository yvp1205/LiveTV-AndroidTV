package p037o;

import S0.I;
import java.util.Objects;
import p044r.w;

/* JADX INFO: renamed from: o.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0146y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f4179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f4180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f4181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f4182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f4183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f4184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f4185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f4186h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer f4187i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f4188j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Boolean f4189k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Integer f4190l;
    public Integer m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Integer f4191n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Integer f4192o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Integer f4193p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Integer f4194q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f4195r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CharSequence f4196s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public CharSequence f4197t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Integer f4198u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Integer f4199v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public CharSequence f4200w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f4201x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Integer f4202y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public I f4203z;

    public final void a(byte[] bArr, int i2) {
        if (this.f4184f != null) {
            Integer numValueOf = Integer.valueOf(i2);
            int i3 = w.f4543a;
            if (!numValueOf.equals(3) && Objects.equals(this.f4185g, 3)) {
                return;
            }
        }
        this.f4184f = (byte[]) bArr.clone();
        this.f4185g = Integer.valueOf(i2);
    }
}
