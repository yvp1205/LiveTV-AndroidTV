package p048t;

import B.z;
import android.net.Uri;
import android.util.Base64;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import p037o.D;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class f extends c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public k f4794n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public byte[] f4795o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4796p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4797q;

    @Override // p048t.h
    public final long c(k kVar) throws D, i {
        f();
        this.f4794n = kVar;
        Uri uri = kVar.f4805a;
        long j2 = kVar.f4810f;
        Uri uriNormalizeScheme = uri.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        k.b("Unsupported scheme: " + scheme, "data".equals(scheme));
        String schemeSpecificPart = uriNormalizeScheme.getSchemeSpecificPart();
        int i2 = w.f4543a;
        String[] strArrSplit = schemeSpecificPart.split(",", -1);
        if (strArrSplit.length != 2) {
            throw new D("Unexpected URI format: " + uriNormalizeScheme, null, true, 0);
        }
        String str = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                this.f4795o = Base64.decode(str, 0);
            } catch (IllegalArgumentException e2) {
                throw new D(z.i("Error while parsing Base64 encoded string: ", str), e2, true, 0);
            }
        } else {
            this.f4795o = URLDecoder.decode(str, StandardCharsets.US_ASCII.name()).getBytes(StandardCharsets.UTF_8);
        }
        long j3 = kVar.f4809e;
        byte[] bArr = this.f4795o;
        if (j3 > bArr.length) {
            this.f4795o = null;
            throw new i(2008);
        }
        int i3 = (int) j3;
        this.f4796p = i3;
        int length = bArr.length - i3;
        this.f4797q = length;
        if (j2 != -1) {
            this.f4797q = (int) Math.min(length, j2);
        }
        i(kVar);
        return j2 != -1 ? j2 : this.f4797q;
    }

    @Override // p048t.h
    public final void close() {
        if (this.f4795o != null) {
            this.f4795o = null;
            b();
        }
        this.f4794n = null;
    }

    @Override // p037o.InterfaceC0129g
    public final int read(byte[] bArr, int i2, int i3) {
        if (i3 == 0) {
            return 0;
        }
        int i4 = this.f4797q;
        if (i4 == 0) {
            return -1;
        }
        int iMin = Math.min(i3, i4);
        byte[] bArr2 = this.f4795o;
        int i5 = w.f4543a;
        System.arraycopy(bArr2, this.f4796p, bArr, i2, iMin);
        this.f4796p += iMin;
        this.f4797q -= iMin;
        a(iMin);
        return iMin;
    }

    @Override // p048t.h
    public final Uri v() {
        k kVar = this.f4794n;
        if (kVar != null) {
            return kVar.f4805a;
        }
        return null;
    }
}
