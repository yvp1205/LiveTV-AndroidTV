package p043q1;

import B.k;
import H.y;
import L.AbstractC0045a;
import L.B;
import L.C0061q;
import S0.Z;
import T.s;
import Z.d;
import android.content.Context;
import android.net.Uri;
import java.util.Collections;
import java.util.List;
import javax.net.SocketFactory;
import p037o.C0139q;
import p037o.C0140s;
import p037o.C0141t;
import p037o.C0142u;
import p037o.C0144w;
import p037o.r;
import p037o.z;

/* JADX INFO: loaded from: classes.dex */
public final class c extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4455b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(String str, int i2) {
        super(str);
        this.f4455b = i2;
    }

    @Override // Z.d
    public final C0144w a() {
        switch (this.f4455b) {
            case 0:
                s sVar = new s();
                new p028k1.c();
                List list = Collections.EMPTY_LIST;
                Z z2 = Z.f2178n;
                r rVar = new r();
                C0142u c0142u = C0142u.f4170a;
                String str = (String) this.f2545a;
                Uri uri = str == null ? null : Uri.parse(str);
                return new C0144w("", new C0139q(sVar), uri != null ? new C0141t(uri, null, null, list, z2, -9223372036854775807L) : null, new C0140s(rVar), z.f4204B, c0142u);
            default:
                s sVar2 = new s();
                new p028k1.c();
                List list2 = Collections.EMPTY_LIST;
                Z z3 = Z.f2178n;
                r rVar2 = new r();
                C0142u c0142u2 = C0142u.f4170a;
                String str2 = (String) this.f2545a;
                Uri uri2 = str2 == null ? null : Uri.parse(str2);
                return new C0144w("", new C0139q(sVar2), uri2 != null ? new C0141t(uri2, null, null, list2, z3, -9223372036854775807L) : null, new C0140s(rVar2), z.f4204B, c0142u2);
        }
    }

    @Override // Z.d
    public final B b(Context context) {
        switch (this.f4455b) {
            case 0:
                return new C0061q(context);
            default:
                return new B() { // from class: androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final SocketFactory f2732a = SocketFactory.getDefault();

                    @Override // L.B
                    public final AbstractC0045a c(C0144w c0144w) {
                        c0144w.f4172b.getClass();
                        return new y(c0144w, new k(9), this.f2732a);
                    }
                };
        }
    }
}
