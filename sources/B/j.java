package B;

import L.C0046b;
import S0.G;
import S0.I;
import S0.Z;
import android.net.Uri;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p037o.C0136n;
import p037o.P;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f86a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p048t.h f87b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p048t.h f88c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A.c f89d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri[] f90e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0136n[] f91f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C.c f92g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final P f93h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f94i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final w.j f96k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f97l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C0046b f98n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Uri f99o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f100p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public O.t f101q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f103s;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final A.c f95j = new A.c(3);
    public byte[] m = p044r.w.f4548f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f102r = -9223372036854775807L;

    public j(c cVar, C.c cVar2, Uri[] uriArr, C0136n[] c0136nArr, A.c cVar3, p048t.z zVar, A.c cVar4, List list, w.j jVar) {
        this.f86a = cVar;
        this.f92g = cVar2;
        this.f90e = uriArr;
        this.f91f = c0136nArr;
        this.f89d = cVar4;
        this.f94i = list;
        this.f96k = jVar;
        p048t.h hVarE = ((p048t.g) cVar3.f1k).e();
        this.f87b = hVarE;
        if (zVar != null) {
            hVarE.p(zVar);
        }
        this.f88c = ((p048t.g) cVar3.f1k).e();
        this.f93h = new P("", c0136nArr);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < uriArr.length; i2++) {
            if ((c0136nArr[i2].f4132f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        P p2 = this.f93h;
        int[] iArrR = p000a.a.R(arrayList);
        h hVar = new h(p2, iArrR);
        hVar.f81g = hVar.a(p2.f3996d[iArrR[0]]);
        this.f101q = hVar;
    }

    public final M.o[] a(l lVar, long j2) {
        List listUnmodifiableList;
        j jVar = this;
        l lVar2 = lVar;
        int iA = lVar2 == null ? -1 : jVar.f93h.a(lVar2.m);
        int length = jVar.f101q.length();
        M.o[] oVarArr = new M.o[length];
        boolean z2 = false;
        int i2 = 0;
        while (i2 < length) {
            int iE = jVar.f101q.e(i2);
            Uri uri = jVar.f90e[iE];
            C.c cVar = jVar.f92g;
            if (cVar.d(uri)) {
                C.j jVarA = cVar.a(z2, uri);
                jVarA.getClass();
                long j3 = jVarA.f303h - cVar.f272w;
                Pair pairC = jVar.c(lVar2, iE != iA ? true : z2, jVarA, j3, j2);
                long jLongValue = ((Long) pairC.first).longValue();
                int iIntValue = ((Integer) pairC.second).intValue();
                long j4 = jVarA.f306k;
                I i3 = jVarA.f313s;
                I i4 = jVarA.f312r;
                int i5 = (int) (jLongValue - j4);
                if (i5 < 0 || i4.size() < i5) {
                    G g2 = I.f2152k;
                    listUnmodifiableList = Z.f2178n;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i5 < i4.size()) {
                        if (iIntValue != -1) {
                            C.g gVar = (C.g) i4.get(i5);
                            if (iIntValue == 0) {
                                arrayList.add(gVar);
                            } else if (iIntValue < gVar.f283v.size()) {
                                I i6 = gVar.f283v;
                                arrayList.addAll(i6.subList(iIntValue, i6.size()));
                            }
                            i5++;
                        }
                        arrayList.addAll(i4.subList(i5, i4.size()));
                        iIntValue = 0;
                    }
                    if (jVarA.f308n != -9223372036854775807L) {
                        if (iIntValue == -1) {
                            iIntValue = 0;
                        }
                        if (iIntValue < i3.size()) {
                            arrayList.addAll(i3.subList(iIntValue, i3.size()));
                        }
                    }
                    listUnmodifiableList = Collections.unmodifiableList(arrayList);
                }
                oVarArr[i2] = new g(j3, listUnmodifiableList);
            } else {
                oVarArr[i2] = M.o.f1530c;
            }
            i2++;
            jVar = this;
            lVar2 = lVar;
            z2 = false;
        }
        return oVarArr;
    }

    public final int b(l lVar) {
        int i2 = lVar.f130x;
        if (i2 == -1) {
            return 1;
        }
        C.j jVarA = this.f92g.a(false, this.f90e[this.f93h.a(lVar.m)]);
        jVarA.getClass();
        I i3 = jVarA.f312r;
        int i4 = (int) (lVar.f1529s - jVarA.f306k);
        if (i4 < 0) {
            return 1;
        }
        I i5 = i4 < i3.size() ? ((C.g) i3.get(i4)).f283v : jVarA.f313s;
        if (i2 >= i5.size()) {
            return 2;
        }
        C.e eVar = (C.e) i5.get(i2);
        if (eVar.f278v) {
            return 0;
        }
        return Objects.equals(Uri.parse(p044r.k.t(jVarA.f335a, eVar.f284j)), lVar.f1484k.f4805a) ? 1 : 2;
    }

    public final Pair c(l lVar, boolean z2, C.j jVar, long j2, long j3) {
        boolean z3 = true;
        int i2 = -1;
        if (lVar != null) {
            long jA = lVar.f1529s;
            int i3 = lVar.f130x;
            if (!z2) {
                if (!lVar.f122Q) {
                    return new Pair(Long.valueOf(jA), Integer.valueOf(i3));
                }
                if (i3 == -1) {
                    jA = lVar.a();
                }
                return new Pair(Long.valueOf(jA), Integer.valueOf(i3 != -1 ? i3 + 1 : -1));
            }
        }
        long j4 = jVar.f315u;
        I i4 = jVar.f313s;
        long j5 = jVar.f306k;
        I i5 = jVar.f312r;
        long j6 = j4 + j2;
        if (lVar != null && !this.f100p) {
            j3 = lVar.f1488p;
        }
        if (!jVar.f309o && j3 >= j6) {
            return new Pair(Long.valueOf(j5 + ((long) i5.size())), -1);
        }
        long j7 = j3 - j2;
        Long lValueOf = Long.valueOf(j7);
        if (this.f92g.f271v && lVar != null) {
            z3 = false;
        }
        int iC = p044r.w.c(i5, lValueOf, z3);
        long j8 = ((long) iC) + j5;
        if (iC >= 0) {
            C.g gVar = (C.g) i5.get(iC);
            I i6 = j7 < gVar.f287n + gVar.f286l ? gVar.f283v : i4;
            for (int i7 = 0; i7 < i6.size(); i7++) {
                C.e eVar = (C.e) i6.get(i7);
                if (j7 < eVar.f287n + eVar.f286l) {
                    if (!eVar.f277u) {
                        break;
                    }
                    j8 += i6 == i4 ? 1L : 0L;
                    i2 = i7;
                    break;
                }
            }
        }
        return new Pair(Long.valueOf(j8), Integer.valueOf(i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final e d(Uri uri, int i2, boolean z2) {
        if (uri == null) {
            return null;
        }
        A.c cVar = this.f95j;
        byte[] bArr = (byte[]) ((d) cVar.f1k).remove(uri);
        if (bArr != null) {
            return null;
        }
        p048t.k kVar = new p048t.k(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        C0136n c0136n = this.f91f[i2];
        int iN = this.f101q.n();
        Object objQ = this.f101q.q();
        byte[] bArr2 = this.m;
        e eVar = new e(this.f88c, kVar, 3, c0136n, iN, objQ, -9223372036854775807L, -9223372036854775807L);
        if (bArr2 == null) {
            bArr2 = p044r.w.f4548f;
        }
        eVar.f74s = bArr2;
        return eVar;
    }
}
