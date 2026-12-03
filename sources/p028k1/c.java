package p028k1;

import A0.a;
import B.z;
import L.T;
import P.r;
import S0.G;
import S0.I;
import S0.Z;
import T.C;
import T.p;
import T.t;
import T.y;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p031l1.n;
import p031l1.o;
import p037o.C0136n;
import p038o0.g;
import p042q0.j;
import p042q0.l;
import p044r.w;
import p047s0.h;
import p051u0.b;
import p054w0.e;

/* JADX INFO: loaded from: classes.dex */
public final class c implements o, g, j, r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3428j;

    public /* synthetic */ c(int i2) {
        this.f3428j = i2;
    }

    public static byte[] g(long j2, I i2) {
        a aVar = new a(26);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(i2.size());
        int size = i2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = i2.get(i3);
            i3++;
            arrayList.add((Bundle) aVar.apply(obj));
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j2);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }

    @Override // p042q0.j
    public boolean a(C0136n c0136n) {
        switch (this.f3428j) {
            case 5:
                String str = c0136n.f4139n;
                return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
            default:
                return false;
        }
    }

    @Override // p038o0.g
    public C b() {
        return new t(-9223372036854775807L);
    }

    @Override // p042q0.j
    public int c(C0136n c0136n) {
        switch (this.f3428j) {
            case 5:
                String str = c0136n.f4139n;
                if (str != null) {
                    switch (str) {
                        case "application/dvbsubs":
                        case "application/pgs":
                        case "application/x-mp4-vtt":
                        case "application/x-quicktime-tx3g":
                            return 2;
                        case "text/vtt":
                        case "text/x-ssa":
                        case "application/x-subrip":
                        case "application/ttml+xml":
                            return 1;
                    }
                }
                throw new IllegalArgumentException(z.i("Unsupported MIME type: ", str));
            default:
                return 1;
        }
    }

    @Override // p042q0.j
    public l d(C0136n c0136n) {
        l hVar;
        switch (this.f3428j) {
            case 5:
                String str = c0136n.f4139n;
                List list = c0136n.f4142q;
                if (str != null) {
                    switch (str) {
                        case "application/dvbsubs":
                            hVar = new h(list);
                            break;
                        case "application/pgs":
                            return new T(5);
                        case "application/x-mp4-vtt":
                            return new y(1);
                        case "text/vtt":
                            return new n(9);
                        case "application/x-quicktime-tx3g":
                            hVar = new p056x0.a(list);
                            break;
                        case "text/x-ssa":
                            hVar = new b(list);
                            break;
                        case "application/x-subrip":
                            return new p053v0.a();
                        case "application/ttml+xml":
                            return new e();
                    }
                    return hVar;
                }
                throw new IllegalArgumentException(z.i("Unsupported MIME type: ", str));
            default:
                throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
        }
    }

    @Override // p038o0.g
    public long e(p pVar) {
        return -1L;
    }

    @Override // p031l1.o
    public void j(n nVar, k kVar) {
        kVar.d(null);
    }

    @Override // P.r
    public Object q(Uri uri, p048t.j jVar) {
        return Long.valueOf(w.M(new BufferedReader(new InputStreamReader(jVar)).readLine()));
    }

    public c(Context context) {
        this.f3428j = 8;
        context.getApplicationContext();
    }

    public c() {
        this.f3428j = 1;
        G g2 = I.f2152k;
        Z z2 = Z.f2178n;
    }

    @Override // p038o0.g
    public void f(long j2) {
    }
}
