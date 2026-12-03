package p037o;

import S0.G;
import S0.I;
import S0.Z;
import java.util.Arrays;
import java.util.Objects;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final z f4204B;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final I f4205A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f4206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f4207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f4208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CharSequence f4209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CharSequence f4210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f4211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f4212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f4213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f4214i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Integer f4215j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f4216k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Integer f4217l;
    public final Integer m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Integer f4218n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Integer f4219o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Integer f4220p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Integer f4221q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Integer f4222r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final CharSequence f4223s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final CharSequence f4224t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CharSequence f4225u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Integer f4226v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Integer f4227w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final CharSequence f4228x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final CharSequence f4229y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Integer f4230z;

    static {
        C0146y c0146y = new C0146y();
        G g2 = I.f2152k;
        c0146y.f4203z = Z.f2178n;
        f4204B = new z(c0146y);
        B.z.j(0, 1, 2, 3, 4);
        B.z.j(5, 6, 8, 9, 10);
        B.z.j(11, 12, 13, 14, 15);
        B.z.j(16, 17, 18, 19, 20);
        B.z.j(21, 22, 23, 24, 25);
        B.z.j(26, 27, 28, 29, 30);
        B.z.j(31, 32, 33, 34, 1000);
    }

    public z(C0146y c0146y) {
        Boolean boolValueOf = c0146y.f4189k;
        Integer numValueOf = c0146y.f4188j;
        Integer numValueOf2 = c0146y.f4202y;
        int i2 = 1;
        int i3 = 0;
        int i4 = 0;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                if (numValueOf2 != null) {
                    switch (numValueOf2.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                            break;
                        case 20:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        default:
                            i2 = 0;
                            break;
                        case 21:
                            i2 = 2;
                            break;
                        case 22:
                            i2 = 3;
                            break;
                        case 23:
                            i2 = 4;
                            break;
                        case 24:
                            i2 = 5;
                            break;
                        case 25:
                            i2 = 6;
                            break;
                    }
                    i4 = i2;
                }
                numValueOf = Integer.valueOf(i4);
            }
        } else if (numValueOf != null) {
            boolean z2 = numValueOf.intValue() != -1;
            boolValueOf = Boolean.valueOf(z2);
            if (z2 && numValueOf2 == null) {
                switch (numValueOf.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i3 = 21;
                        break;
                    case 3:
                        i3 = 22;
                        break;
                    case 4:
                        i3 = 23;
                        break;
                    case 5:
                        i3 = 24;
                        break;
                    case 6:
                        i3 = 25;
                        break;
                    default:
                        i3 = 20;
                        break;
                }
                numValueOf2 = Integer.valueOf(i3);
            }
        }
        this.f4206a = c0146y.f4179a;
        this.f4207b = c0146y.f4180b;
        this.f4208c = c0146y.f4181c;
        this.f4209d = c0146y.f4182d;
        this.f4210e = c0146y.f4183e;
        this.f4211f = c0146y.f4184f;
        this.f4212g = c0146y.f4185g;
        this.f4213h = c0146y.f4186h;
        this.f4214i = c0146y.f4187i;
        this.f4215j = numValueOf;
        this.f4216k = boolValueOf;
        Integer num = c0146y.f4190l;
        this.f4217l = num;
        this.m = num;
        this.f4218n = c0146y.m;
        this.f4219o = c0146y.f4191n;
        this.f4220p = c0146y.f4192o;
        this.f4221q = c0146y.f4193p;
        this.f4222r = c0146y.f4194q;
        this.f4223s = c0146y.f4195r;
        this.f4224t = c0146y.f4196s;
        this.f4225u = c0146y.f4197t;
        this.f4226v = c0146y.f4198u;
        this.f4227w = c0146y.f4199v;
        this.f4228x = c0146y.f4200w;
        this.f4229y = c0146y.f4201x;
        this.f4230z = numValueOf2;
        this.f4205A = c0146y.f4203z;
    }

    public final C0146y a() {
        C0146y c0146y = new C0146y();
        c0146y.f4179a = this.f4206a;
        c0146y.f4180b = this.f4207b;
        c0146y.f4181c = this.f4208c;
        c0146y.f4182d = this.f4209d;
        c0146y.f4183e = this.f4210e;
        c0146y.f4184f = this.f4211f;
        c0146y.f4185g = this.f4212g;
        c0146y.f4186h = this.f4213h;
        c0146y.f4187i = this.f4214i;
        c0146y.f4188j = this.f4215j;
        c0146y.f4189k = this.f4216k;
        c0146y.f4190l = this.m;
        c0146y.m = this.f4218n;
        c0146y.f4191n = this.f4219o;
        c0146y.f4192o = this.f4220p;
        c0146y.f4193p = this.f4221q;
        c0146y.f4194q = this.f4222r;
        c0146y.f4195r = this.f4223s;
        c0146y.f4196s = this.f4224t;
        c0146y.f4197t = this.f4225u;
        c0146y.f4198u = this.f4226v;
        c0146y.f4199v = this.f4227w;
        c0146y.f4200w = this.f4228x;
        c0146y.f4201x = this.f4229y;
        c0146y.f4202y = this.f4230z;
        c0146y.f4203z = this.f4205A;
        return c0146y;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z.class != obj.getClass()) {
            return false;
        }
        z zVar = (z) obj;
        CharSequence charSequence = zVar.f4206a;
        int i2 = w.f4543a;
        return Objects.equals(this.f4206a, charSequence) && Objects.equals(this.f4207b, zVar.f4207b) && Objects.equals(this.f4208c, zVar.f4208c) && Objects.equals(this.f4209d, zVar.f4209d) && Objects.equals(this.f4210e, zVar.f4210e) && Arrays.equals(this.f4211f, zVar.f4211f) && Objects.equals(this.f4212g, zVar.f4212g) && Objects.equals(this.f4213h, zVar.f4213h) && Objects.equals(this.f4214i, zVar.f4214i) && Objects.equals(this.f4215j, zVar.f4215j) && Objects.equals(this.f4216k, zVar.f4216k) && Objects.equals(this.m, zVar.m) && Objects.equals(this.f4218n, zVar.f4218n) && Objects.equals(this.f4219o, zVar.f4219o) && Objects.equals(this.f4220p, zVar.f4220p) && Objects.equals(this.f4221q, zVar.f4221q) && Objects.equals(this.f4222r, zVar.f4222r) && Objects.equals(this.f4223s, zVar.f4223s) && Objects.equals(this.f4224t, zVar.f4224t) && Objects.equals(this.f4225u, zVar.f4225u) && Objects.equals(this.f4226v, zVar.f4226v) && Objects.equals(this.f4227w, zVar.f4227w) && Objects.equals(this.f4228x, zVar.f4228x) && Objects.equals(this.f4229y, zVar.f4229y) && Objects.equals(this.f4230z, zVar.f4230z) && Objects.equals(this.f4205A, zVar.f4205A);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4206a, this.f4207b, this.f4208c, this.f4209d, null, null, this.f4210e, null, null, null, Integer.valueOf(Arrays.hashCode(this.f4211f)), this.f4212g, null, this.f4213h, this.f4214i, this.f4215j, this.f4216k, null, this.m, this.f4218n, this.f4219o, this.f4220p, this.f4221q, this.f4222r, this.f4223s, this.f4224t, this.f4225u, this.f4226v, this.f4227w, this.f4228x, null, this.f4229y, this.f4230z, true, this.f4205A});
    }
}
