package H;

import S0.C0091t;
import S0.C0093v;
import S0.Z;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S0.J f823a;

    static {
        new r(new A.c(10));
    }

    public r(A.c cVar) {
        S0.J j2;
        C0093v c0093v = (C0093v) ((A.c) cVar.f1k).f1k;
        if (c0093v == null) {
            j2 = S0.B.f2140n;
        } else {
            Collection collectionEntrySet = c0093v.entrySet();
            if (((AbstractCollection) collectionEntrySet).isEmpty()) {
                j2 = S0.B.f2140n;
            } else {
                C0091t<Map.Entry> c0091t = (C0091t) collectionEntrySet;
                p pVar = new p(((C0093v) c0091t.f2240k).size());
                int i2 = 0;
                for (Map.Entry entry : c0091t) {
                    Object key = entry.getKey();
                    Z zF = ((S0.F) entry.getValue()).f();
                    pVar.f(key, zF);
                    i2 += zF.m;
                }
                j2 = new S0.J(pVar.b(), i2);
            }
        }
        this.f823a = j2;
    }

    public static String a(String str) {
        if (p000a.a.x(str, "Accept")) {
            return "Accept";
        }
        if (p000a.a.x(str, "Allow")) {
            return "Allow";
        }
        if (p000a.a.x(str, "Authorization")) {
            return "Authorization";
        }
        if (p000a.a.x(str, "Bandwidth")) {
            return "Bandwidth";
        }
        if (p000a.a.x(str, "Blocksize")) {
            return "Blocksize";
        }
        if (p000a.a.x(str, "Cache-Control")) {
            return "Cache-Control";
        }
        if (p000a.a.x(str, "Connection")) {
            return "Connection";
        }
        if (p000a.a.x(str, "Content-Base")) {
            return "Content-Base";
        }
        if (p000a.a.x(str, "Content-Encoding")) {
            return "Content-Encoding";
        }
        if (p000a.a.x(str, "Content-Language")) {
            return "Content-Language";
        }
        if (p000a.a.x(str, "Content-Length")) {
            return "Content-Length";
        }
        if (p000a.a.x(str, "Content-Location")) {
            return "Content-Location";
        }
        if (p000a.a.x(str, "Content-Type")) {
            return "Content-Type";
        }
        if (p000a.a.x(str, "CSeq")) {
            return "CSeq";
        }
        if (p000a.a.x(str, "Date")) {
            return "Date";
        }
        if (p000a.a.x(str, "Expires")) {
            return "Expires";
        }
        if (p000a.a.x(str, "Location")) {
            return "Location";
        }
        if (p000a.a.x(str, "Proxy-Authenticate")) {
            return "Proxy-Authenticate";
        }
        if (p000a.a.x(str, "Proxy-Require")) {
            return "Proxy-Require";
        }
        if (p000a.a.x(str, "Public")) {
            return "Public";
        }
        if (p000a.a.x(str, "Range")) {
            return "Range";
        }
        if (p000a.a.x(str, "RTP-Info")) {
            return "RTP-Info";
        }
        if (p000a.a.x(str, "RTCP-Interval")) {
            return "RTCP-Interval";
        }
        if (p000a.a.x(str, "Scale")) {
            return "Scale";
        }
        if (p000a.a.x(str, "Session")) {
            return "Session";
        }
        if (p000a.a.x(str, "Speed")) {
            return "Speed";
        }
        if (p000a.a.x(str, "Supported")) {
            return "Supported";
        }
        if (p000a.a.x(str, "Timestamp")) {
            return "Timestamp";
        }
        if (p000a.a.x(str, "Transport")) {
            return "Transport";
        }
        if (p000a.a.x(str, "User-Agent")) {
            return "User-Agent";
        }
        if (p000a.a.x(str, "Via")) {
            return "Via";
        }
        return p000a.a.x(str, "WWW-Authenticate") ? "WWW-Authenticate" : str;
    }

    public final String b(String str) {
        S0.I iD = this.f823a.d(a(str));
        if (iD.isEmpty()) {
            return null;
        }
        return (String) S0.r.j(iD);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            return this.f823a.equals(((r) obj).f823a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f823a.hashCode();
    }
}
