package p048t;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class y implements h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h f4851j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f4852k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Uri f4853l;

    public y(h hVar) {
        hVar.getClass();
        this.f4851j = hVar;
        this.f4853l = Uri.EMPTY;
        Map map = Collections.EMPTY_MAP;
    }

    @Override // p048t.h
    public final long c(k kVar) {
        h hVar = this.f4851j;
        this.f4853l = kVar.f4805a;
        Map map = Collections.EMPTY_MAP;
        try {
            return hVar.c(kVar);
        } finally {
            Uri uriV = hVar.v();
            if (uriV != null) {
                this.f4853l = uriV;
            }
            hVar.l();
        }
    }

    @Override // p048t.h
    public final void close() {
        this.f4851j.close();
    }

    @Override // p048t.h
    public final Map l() {
        return this.f4851j.l();
    }

    @Override // p048t.h
    public final void p(z zVar) {
        zVar.getClass();
        this.f4851j.p(zVar);
    }

    @Override // p037o.InterfaceC0129g
    public final int read(byte[] bArr, int i2, int i3) {
        int i4 = this.f4851j.read(bArr, i2, i3);
        if (i4 != -1) {
            this.f4852k += (long) i4;
        }
        return i4;
    }

    @Override // p048t.h
    public final Uri v() {
        return this.f4851j.v();
    }
}
