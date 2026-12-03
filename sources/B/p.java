package B;

import H.B;
import H.E;
import H.F;
import H.G;
import H.H;
import H.L;
import H.RunnableC0019o;
import L.U;
import S0.I;
import S0.J;
import S0.Z;
import S0.e0;
import S0.n0;
import T.C;
import T.C0101d;
import android.net.Uri;
import android.os.Handler;
import android.util.SparseArray;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p037o.C0136n;
import p037o.D;
import p037o.M;
import p037o.O;
import p037o.Y;
import p052v.C0155g;
import p052v.C0167t;
import p052v.C0172y;
import p052v.b0;
import p052v.f0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f170j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f171k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f172l;

    public /* synthetic */ p(int i2, Object obj, Object obj2) {
        this.f170j = i2;
        this.f171k = obj;
        this.f172l = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        Z zA;
        boolean z2;
        long j2;
        long j3;
        int i2 = 2;
        boolean z3 = true;
        switch (this.f170j) {
            case 0:
                ((C.b) ((m) ((u) this.f171k).f220l.f1k).f140k.m.get(((l) this.f172l).f128v)).d(true);
                return;
            case 1:
                C.b bVar = (C.b) this.f171k;
                Uri uri = (Uri) this.f172l;
                bVar.f255r = false;
                bVar.e(uri);
                return;
            case 2:
                C.d dVar = (C.d) this.f171k;
                I i3 = (I) this.f172l;
                H.q qVar = (H.q) dVar.f276l;
                qVar.getClass();
                H.p pVar = qVar.f812p;
                SparseArray sparseArray = qVar.f811o;
                Pattern pattern = F.f673b;
                if (!pattern.matcher((CharSequence) i3.get(0)).matches()) {
                    Matcher matcher = F.f672a.matcher((CharSequence) i3.get(0));
                    p044r.k.c(matcher.matches());
                    String strGroup = matcher.group(1);
                    strGroup.getClass();
                    F.a(strGroup);
                    String strGroup2 = matcher.group(2);
                    strGroup2.getClass();
                    Uri.parse(strGroup2);
                    int iIndexOf = i3.indexOf("");
                    p044r.k.c(iIndexOf > 0);
                    List listSubList = i3.subList(1, iIndexOf);
                    A.c cVar = new A.c(10);
                    cVar.w(listSubList);
                    H.r rVar = new H.r(cVar);
                    new P1.x(F.f679h).b(i3.subList(iIndexOf + 1, i3.size()));
                    String strB = rVar.b("CSeq");
                    strB.getClass();
                    int i4 = Integer.parseInt(strB);
                    H.q qVar2 = (H.q) pVar.f804l;
                    H.r rVar2 = new H.r(new A.c(i4, qVar2.f809l, qVar2.f816t));
                    H.p pVar2 = new H.p();
                    pVar2.f802j = 405;
                    pVar2.f803k = rVar2;
                    pVar2.f804l = "";
                    H.r rVar3 = (H.r) pVar2.f803k;
                    int i5 = pVar2.f802j;
                    p044r.k.c(rVar3.b("CSeq") != null);
                    S0.F f2 = new S0.F(4);
                    if (i5 == 200) {
                        str = "OK";
                    } else if (i5 == 461) {
                        str = "Unsupported Transport";
                    } else if (i5 == 500) {
                        str = "Internal Server Error";
                    } else if (i5 == 505) {
                        str = "RTSP Version Not Supported";
                    } else if (i5 == 301) {
                        str = "Move Permanently";
                    } else if (i5 == 302) {
                        str = "Move Temporarily";
                    } else if (i5 == 400) {
                        str = "Bad Request";
                    } else if (i5 == 401) {
                        str = "Unauthorized";
                    } else if (i5 == 404) {
                        str = "Not Found";
                    } else if (i5 != 405) {
                        switch (i5) {
                            case 454:
                                str = "Session Not Found";
                                break;
                            case 455:
                                str = "Method Not Valid In This State";
                                break;
                            case 456:
                                str = "Header Field Not Valid";
                                break;
                            case 457:
                                str = "Invalid Range";
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                    } else {
                        str = "Method Not Allowed";
                    }
                    int i6 = p044r.w.f4543a;
                    Locale locale = Locale.US;
                    f2.a("RTSP/1.0 " + i5 + " " + str);
                    J j4 = rVar3.f823a;
                    n0 it = j4.m.keySet().iterator();
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        I iD = j4.d(str2);
                        for (int i7 = 0; i7 < iD.size(); i7++) {
                            f2.a(String.format(Locale.US, "%s: %s", str2, iD.get(i7)));
                        }
                    }
                    f2.a("");
                    f2.a((String) pVar2.f804l);
                    qVar2.f814r.b(f2.f());
                    pVar.f802j = Math.max(pVar.f802j, i4 + 1);
                    return;
                }
                Matcher matcher2 = pattern.matcher((CharSequence) i3.get(0));
                p044r.k.c(matcher2.matches());
                String strGroup3 = matcher2.group(1);
                strGroup3.getClass();
                int i8 = Integer.parseInt(strGroup3);
                int iIndexOf2 = i3.indexOf("");
                p044r.k.c(iIndexOf2 > 0);
                List listSubList2 = i3.subList(1, iIndexOf2);
                A.c cVar2 = new A.c(10);
                cVar2.w(listSubList2);
                H.r rVar4 = new H.r(cVar2);
                String strB2 = new P1.x(F.f679h).b(i3.subList(iIndexOf2 + 1, i3.size()));
                String strB3 = rVar4.b("CSeq");
                strB3.getClass();
                int i9 = Integer.parseInt(strB3);
                A.c cVar3 = qVar.f807j;
                G g2 = (G) sparseArray.get(i9);
                if (g2 == null) {
                    return;
                }
                sparseArray.remove(i9);
                int i10 = g2.f681b;
                try {
                    try {
                        if (i8 == 200) {
                            switch (i10) {
                                case 1:
                                case 3:
                                case 7:
                                case 8:
                                case 9:
                                case 11:
                                case 12:
                                    return;
                                case 2:
                                    dVar.Y(new C.d(5, rVar4, L.a(strB2)));
                                    return;
                                case 4:
                                    I iJ = I.j(F.b(rVar4.b("Public")));
                                    if (qVar.f818v != null) {
                                        return;
                                    }
                                    if (!iJ.isEmpty() && !iJ.contains(2)) {
                                        cVar3.I("DESCRIBE not supported.", null);
                                        return;
                                    }
                                    Uri uri2 = qVar.f813q;
                                    String str3 = qVar.f816t;
                                    pVar.getClass();
                                    pVar.h(pVar.e(2, str3, e0.b(1, new Object[]{"Accept", "application/sdp"}, null), uri2));
                                    return;
                                case 5:
                                    dVar.Z();
                                    return;
                                case 6:
                                    String strB4 = rVar4.b("Range");
                                    H hA = strB4 == null ? H.f684c : H.a(strB4);
                                    try {
                                        String strB5 = rVar4.b("RTP-Info");
                                        if (strB5 == null) {
                                            S0.G g3 = I.f2152k;
                                            zA = Z.f2178n;
                                        } else {
                                            zA = H.I.a(qVar.f813q, strB5);
                                        }
                                    } catch (D unused) {
                                        S0.G g4 = I.f2152k;
                                        zA = Z.f2178n;
                                    }
                                    I iJ2 = I.j(zA);
                                    int i11 = qVar.f820x;
                                    p044r.k.g(i11 == 1 || i11 == 2);
                                    qVar.f820x = 2;
                                    if (qVar.f818v == null) {
                                        long j5 = qVar.f817u / 2;
                                        RunnableC0019o runnableC0019o = new RunnableC0019o(qVar, j5);
                                        qVar.f818v = runnableC0019o;
                                        if (!runnableC0019o.f801l) {
                                            runnableC0019o.f801l = true;
                                            runnableC0019o.f799j.postDelayed(runnableC0019o, j5);
                                        }
                                    }
                                    qVar.f806B = -9223372036854775807L;
                                    qVar.f808k.G(p044r.w.J(hA.f686a), iJ2);
                                    return;
                                case 10:
                                    String strB6 = rVar4.b("Session");
                                    String strB7 = rVar4.b("Transport");
                                    if (strB6 == null || strB7 == null) {
                                        throw D.b("Missing mandatory session or transport header", null);
                                    }
                                    E eC = F.c(strB6);
                                    p044r.k.g(qVar.f820x != -1);
                                    qVar.f820x = 1;
                                    qVar.f816t = (String) eC.f671k;
                                    qVar.f817u = eC.f670j;
                                    qVar.b();
                                    return;
                                default:
                                    throw new IllegalStateException();
                            }
                        }
                        if (i8 == 401) {
                            if (qVar.f815s == null || qVar.f822z) {
                                H.q.a(qVar, new y(F.h(i10) + " " + i8));
                                return;
                            }
                            I iD2 = rVar4.f823a.d(H.r.a("WWW-Authenticate"));
                            if (iD2.isEmpty()) {
                                throw D.b("Missing WWW-Authenticate header in a 401 response.", null);
                            }
                            for (int i12 = 0; i12 < iD2.size(); i12++) {
                                p044r.n nVarE = F.e((String) iD2.get(i12));
                                qVar.f819w = nVarE;
                                if (nVarE.f4521a == 2) {
                                    pVar.g();
                                    qVar.f822z = true;
                                    return;
                                }
                            }
                            pVar.g();
                            qVar.f822z = true;
                            return;
                        }
                        if (i8 == 461) {
                            String str4 = F.h(i10) + " " + i8;
                            String strB8 = g2.f682c.b("Transport");
                            strB8.getClass();
                            H.q.a(qVar, (i10 != 10 || strB8.contains("TCP")) ? new y(str4) : new H.x(str4));
                            return;
                        }
                        if (i8 != 301 && i8 != 302) {
                            H.q.a(qVar, new y(F.h(i10) + " " + i8));
                            return;
                        }
                        if (qVar.f820x != -1) {
                            qVar.f820x = 0;
                        }
                        String strB9 = rVar4.b("Location");
                        if (strB9 == null) {
                            cVar3.I("Redirection without new location.", null);
                            return;
                        }
                        Uri uri3 = Uri.parse(strB9);
                        qVar.f813q = F.f(uri3);
                        qVar.f815s = F.d(uri3);
                        Uri uri4 = qVar.f813q;
                        String str5 = qVar.f816t;
                        pVar.getClass();
                        pVar.h(pVar.e(2, str5, e0.b(1, new Object[]{"Accept", "application/sdp"}, null), uri4));
                        return;
                    } catch (IllegalArgumentException e2) {
                        e = e2;
                        H.q.a(qVar, new y(e));
                        return;
                    }
                } catch (D e3) {
                    e = e3;
                    H.q.a(qVar, new y(e));
                    return;
                }
            case 3:
                B b2 = (B) this.f171k;
                byte[] bArr = (byte[]) this.f172l;
                b2.getClass();
                try {
                    b2.f658j.write(bArr);
                    return;
                } catch (Exception unused2) {
                    return;
                }
            case 4:
                ((p044r.c) this.f171k).accept(this.f172l);
                return;
            case 5:
                ((U) this.f171k).C((C) this.f172l);
                return;
            case 6:
                R.y yVar = (R.y) this.f171k;
                Y y2 = (Y) this.f172l;
                p052v.A a2 = yVar.f2118b;
                int i13 = p044r.w.f4543a;
                p052v.D d2 = a2.f4925a;
                d2.f4954Z = y2;
                d2.f4968l.e(25, new C0172y(y2));
                return;
            case 7:
                R.y yVar2 = (R.y) this.f171k;
                C0136n c0136n = (C0136n) this.f172l;
                p052v.A a3 = yVar2.f2118b;
                int i14 = p044r.w.f4543a;
                p052v.D d3 = a3.f4925a;
                d3.f4941L = c0136n;
                w.c cVar4 = d3.f4973r;
                cVar4.J(cVar4.I(), 1017, new C0167t(26));
                return;
            case 8:
                R.y yVar3 = (R.y) this.f171k;
                C0155g c0155g = (C0155g) this.f172l;
                synchronized (c0155g) {
                }
                p052v.A a4 = yVar3.f2118b;
                int i15 = p044r.w.f4543a;
                p052v.D d4 = a4.f4925a;
                w.c cVar5 = d4.f4973r;
                w.a aVarF = cVar5.F((L.C) cVar5.f5322d.f526e);
                cVar5.J(aVarF, 1020, new E.w(aVarF, (Object) c0155g, 20));
                d4.f4941L = null;
                return;
            case 9:
                ((P.f) this.f172l).a(((p044r.n) this.f171k).d());
                return;
            case 10:
                p052v.D d5 = (p052v.D) this.f171k;
                p052v.G g5 = (p052v.G) this.f172l;
                int i16 = d5.f4933D - g5.f4987a;
                d5.f4933D = i16;
                if (g5.f4989c) {
                    d5.f4934E = g5.f4990d;
                    d5.f4935F = true;
                }
                if (i16 == 0) {
                    O o2 = ((b0) g5.f4991e).f5134a;
                    if (!d5.f4956b0.f5134a.p() && o2.p()) {
                        d5.f4958c0 = -1;
                        d5.f4960d0 = 0L;
                    }
                    if (!o2.p()) {
                        List listAsList = Arrays.asList(((f0) o2).f5197h);
                        p044r.k.g(listAsList.size() == d5.f4970o.size());
                        for (int i17 = 0; i17 < listAsList.size(); i17++) {
                            ((p052v.C) d5.f4970o.get(i17)).f4929b = (O) listAsList.get(i17);
                        }
                    }
                    if (d5.f4935F) {
                        if (((b0) g5.f4991e).f5135b.equals(d5.f4956b0.f5135b) && ((b0) g5.f4991e).f5137d == d5.f4956b0.f5151s) {
                            z3 = false;
                        }
                        if (z3) {
                            if (o2.p() || ((b0) g5.f4991e).f5135b.b()) {
                                j3 = ((b0) g5.f4991e).f5137d;
                            } else {
                                b0 b0Var = (b0) g5.f4991e;
                                L.C c2 = b0Var.f5135b;
                                long j6 = b0Var.f5137d;
                                Object obj = c2.f1180a;
                                M m = d5.f4969n;
                                o2.g(obj, m);
                                j3 = j6 + m.f3972e;
                            }
                            j2 = j3;
                            z2 = z3;
                        } else {
                            z2 = z3;
                        }
                        d5.f4935F = false;
                        d5.B((b0) g5.f4991e, 1, z2, d5.f4934E, j2, -1);
                        return;
                    }
                    z2 = false;
                    j2 = -9223372036854775807L;
                    d5.f4935F = false;
                    d5.B((b0) g5.f4991e, 1, z2, d5.f4934E, j2, -1);
                    return;
                }
                return;
            case 11:
                R.y yVar4 = (R.y) this.f171k;
                synchronized (((C0155g) this.f172l)) {
                }
                p052v.A a5 = yVar4.f2118b;
                int i18 = p044r.w.f4543a;
                w.c cVar6 = a5.f4925a.f4973r;
                cVar6.J(cVar6.F((L.C) cVar6.f5322d.f526e), 1013, new C0167t(24));
                return;
            default:
                p055x.x xVar = (p055x.x) this.f171k;
                C0101d c0101d = (C0101d) this.f172l;
                R.y yVar5 = ((p055x.y) xVar.f5631j).f5633M0;
                Handler handler = yVar5.f2117a;
                if (handler != null) {
                    handler.post(new p055x.g(yVar5, c0101d, i2));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ p(Object obj, Object obj2, Object obj3, int i2) {
        this.f170j = i2;
        this.f171k = obj;
        this.f172l = obj2;
    }
}
