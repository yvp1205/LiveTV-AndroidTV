package p048t;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p037o.AbstractC0145x;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f4804i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f4805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f4807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f4808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f4810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f4811g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4812h;

    static {
        AbstractC0145x.a("media3.datasource");
    }

    public k(Uri uri, int i2, byte[] bArr, Map map, long j2, long j3, String str, int i3) {
        p044r.k.c(j2 >= 0);
        p044r.k.c(j2 >= 0);
        p044r.k.c(j3 > 0 || j3 == -1);
        uri.getClass();
        this.f4805a = uri;
        this.f4806b = i2;
        this.f4807c = (bArr == null || bArr.length == 0) ? null : bArr;
        this.f4808d = Collections.unmodifiableMap(new HashMap(map));
        this.f4809e = j2;
        this.f4810f = j3;
        this.f4811g = str;
        this.f4812h = i3;
    }

    public final k a(long j2) {
        long j3 = this.f4810f;
        long j4 = j3 != -1 ? j3 - j2 : -1L;
        if (j2 == 0 && j3 == j4) {
            return this;
        }
        return new k(this.f4805a, this.f4806b, this.f4807c, this.f4808d, this.f4809e + j2, j4, this.f4811g, this.f4812h);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("DataSpec[");
        int i2 = this.f4806b;
        if (i2 == 1) {
            str = "GET";
        } else if (i2 == 2) {
            str = "POST";
        } else {
            if (i2 != 3) {
                throw new IllegalStateException();
            }
            str = "HEAD";
        }
        sb.append(str);
        sb.append(" ");
        sb.append(this.f4805a);
        sb.append(", ");
        sb.append(this.f4809e);
        sb.append(", ");
        sb.append(this.f4810f);
        sb.append(", ");
        sb.append(this.f4811g);
        sb.append(", ");
        sb.append(this.f4812h);
        sb.append("]");
        return sb.toString();
    }
}
