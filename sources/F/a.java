package F;

import B.z;
import j0.c;
import p020h0.h;
import p037o.C0136n;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f628a = new a();

    public final p000a.a a(C0136n c0136n) {
        String str = c0136n.f4139n;
        if (str != null) {
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new p008d0.b(0);
                case "application/x-icy":
                    return new p017g0.a();
                case "application/id3":
                    return new h(null);
                case "application/x-emsg":
                    return new p008d0.b(1);
                case "application/x-scte35":
                    return new c();
            }
        }
        throw new IllegalArgumentException(z.i("Attempted to create decoder for unsupported MIME type: ", str));
    }

    public final boolean b(C0136n c0136n) {
        String str = c0136n.f4139n;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }
}
