package p058y0;

import B.z;
import android.text.Layout;
import p041q.a;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f5816c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f5814a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f5815b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5817d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f5818e = -3.4028235E38f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5819f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5820g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f5821h = -3.4028235E38f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5822i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f5823j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5824k = Integer.MIN_VALUE;

    /* JADX WARN: Code duplicated, block: B:20:0x0032  */
    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    public final a a() {
        Layout.Alignment alignment;
        float f2 = this.f5821h;
        float f3 = -3.4028235E38f;
        if (f2 == -3.4028235E38f) {
            int i2 = this.f5817d;
            if (i2 != 4) {
                f2 = i2 != 5 ? 0.5f : 1.0f;
            } else {
                f2 = 0.0f;
            }
        }
        int i3 = this.f5822i;
        if (i3 == Integer.MIN_VALUE) {
            int i4 = this.f5817d;
            if (i4 == 1) {
                i3 = 0;
            } else if (i4 == 3) {
                i3 = 2;
            } else if (i4 == 4) {
                i3 = 0;
            } else if (i4 != 5) {
                i3 = 1;
            } else {
                i3 = 2;
            }
        }
        a aVar = new a();
        int i5 = this.f5817d;
        if (i5 == 1) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i5 == 2) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else if (i5 == 3) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (i5 == 4) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i5 != 5) {
            z.k(i5, "Unknown textAlignment: ", "WebvttCueParser");
            alignment = null;
        } else {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        }
        aVar.f4341c = alignment;
        float f4 = this.f5818e;
        int i6 = this.f5819f;
        if (f4 != -3.4028235E38f && i6 == 0 && (f4 < 0.0f || f4 > 1.0f)) {
            f3 = 1.0f;
        } else if (f4 != -3.4028235E38f) {
            f3 = f4;
        } else if (i6 == 0) {
            f3 = 1.0f;
        }
        aVar.f4343e = f3;
        aVar.f4344f = i6;
        aVar.f4345g = this.f5820g;
        aVar.f4346h = f2;
        aVar.f4347i = i3;
        float f5 = this.f5823j;
        if (i3 == 0) {
            f2 = 1.0f - f2;
        } else if (i3 == 1) {
            f2 = f2 <= 0.5f ? f2 * 2.0f : (1.0f - f2) * 2.0f;
        } else if (i3 != 2) {
            throw new IllegalStateException(String.valueOf(i3));
        }
        aVar.f4350l = Math.min(f5, f2);
        aVar.f4353p = this.f5824k;
        CharSequence charSequence = this.f5816c;
        if (charSequence != null) {
            aVar.f4339a = charSequence;
        }
        return aVar;
    }
}
