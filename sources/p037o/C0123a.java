package p037o;

import B.z;
import android.net.Uri;
import java.util.Arrays;
import p044r.k;
import p044r.w;

/* JADX INFO: renamed from: o.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0123a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri[] f4045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0144w[] f4046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f4047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f4048f;

    static {
        z.j(0, 1, 2, 3, 4);
        w.E(5);
        w.E(6);
        w.E(7);
        w.E(8);
    }

    public C0123a(int i2, int i3, int[] iArr, C0144w[] c0144wArr, long[] jArr) {
        Uri uri;
        int i4 = 0;
        k.c(iArr.length == c0144wArr.length);
        this.f4043a = i2;
        this.f4044b = i3;
        this.f4047e = iArr;
        this.f4046d = c0144wArr;
        this.f4048f = jArr;
        this.f4045c = new Uri[c0144wArr.length];
        while (true) {
            Uri[] uriArr = this.f4045c;
            if (i4 >= uriArr.length) {
                return;
            }
            C0144w c0144w = c0144wArr[i4];
            if (c0144w == null) {
                uri = null;
            } else {
                C0141t c0141t = c0144w.f4172b;
                c0141t.getClass();
                uri = c0141t.f4165a;
            }
            uriArr[i4] = uri;
            i4++;
        }
    }

    public final int a(int i2) {
        int i3;
        int i4 = i2 + 1;
        while (true) {
            int[] iArr = this.f4047e;
            if (i4 >= iArr.length || (i3 = iArr[i4]) == 0 || i3 == 1) {
                break;
            }
            i4++;
        }
        return i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0123a.class != obj.getClass()) {
            return false;
        }
        C0123a c0123a = (C0123a) obj;
        return this.f4043a == c0123a.f4043a && this.f4044b == c0123a.f4044b && Arrays.equals(this.f4046d, c0123a.f4046d) && Arrays.equals(this.f4047e, c0123a.f4047e) && Arrays.equals(this.f4048f, c0123a.f4048f);
    }

    public final int hashCode() {
        int i2 = ((this.f4043a * 31) + this.f4044b) * 31;
        int i3 = (int) 0;
        return (((Arrays.hashCode(this.f4048f) + ((Arrays.hashCode(this.f4047e) + ((Arrays.hashCode(this.f4046d) + ((i2 + i3) * 31)) * 31)) * 31)) * 31) + i3) * 31;
    }
}
