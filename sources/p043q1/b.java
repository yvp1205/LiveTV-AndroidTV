package p043q1;

import L.B;
import L.C0060p;
import L.C0061q;
import S0.Z;
import T.s;
import Z.d;
import android.content.Context;
import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p028k1.c;
import p031l1.n;
import p037o.C0139q;
import p037o.C0140s;
import p037o.C0141t;
import p037o.C0142u;
import p037o.C0144w;
import p037o.r;
import p037o.z;
import p038o0.e;

/* JADX INFO: loaded from: classes.dex */
public final class b extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f4453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4454d;

    public b(String str, int i2, HashMap map, String str2) {
        super(str);
        this.f4452b = i2;
        this.f4453c = map;
        this.f4454d = str2;
    }

    @Override // Z.d
    public final C0144w a() {
        String str;
        s sVar = new s();
        new c();
        List list = Collections.EMPTY_LIST;
        Z z2 = Z.f2178n;
        r rVar = new r();
        C0142u c0142u = C0142u.f4170a;
        String str2 = (String) this.f2545a;
        Uri uri = str2 == null ? null : Uri.parse(str2);
        int iA = C0.c.a(this.f4452b);
        if (iA == 1) {
            str = "application/vnd.ms-sstr+xml";
        } else if (iA != 2) {
            str = iA != 3 ? null : "application/x-mpegURL";
        } else {
            str = "application/dash+xml";
        }
        if (str == null) {
            str = null;
        }
        return new C0144w("", new C0139q(sVar), uri != null ? new C0141t(uri, str, null, list, z2, -9223372036854775807L) : null, new C0140s(rVar), z.f4204B, c0142u);
    }

    @Override // Z.d
    public final B b(Context context) {
        e eVar = new e(1);
        HashMap map = this.f4453c;
        eVar.f4251n = this.f4454d;
        eVar.f4250l = true;
        if (!map.isEmpty()) {
            n nVar = (n) eVar.m;
            synchronized (nVar) {
                nVar.f3666k = null;
                ((HashMap) nVar.f3665j).clear();
                ((HashMap) nVar.f3665j).putAll(map);
            }
        }
        n nVar2 = new n(context, eVar);
        C0061q c0061q = new C0061q(context);
        c0061q.f1424b = nVar2;
        C0060p c0060p = c0061q.f1423a;
        if (nVar2 != c0060p.f1420d) {
            c0060p.f1420d = nVar2;
            c0060p.f1418b.clear();
            c0060p.f1419c.clear();
        }
        return c0061q;
    }
}
