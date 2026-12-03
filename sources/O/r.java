package O;

import H.C0015k;
import L.k0;
import S0.C0094w;
import S0.I;
import S0.Y;
import S0.Z;
import android.content.Context;
import android.media.AudioManager;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import p037o.C0125c;
import p037o.C0136n;
import p037o.P;
import p052v.J;

/* JADX INFO: loaded from: classes.dex */
public final class r extends w {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Y f1760i = new C0094w(new C0015k(2));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final B.k f1762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f1764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f1765g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0125c f1766h;

    public r(Context context) {
        B.k kVar = new B.k(12);
        int i2 = j.f1718A;
        j jVar = new j(new i(context));
        this.f1761c = new Object();
        context.getApplicationContext();
        this.f1762d = kVar;
        this.f1764f = jVar;
        this.f1766h = C0125c.f4053c;
        boolean zI = p044r.w.I(context);
        this.f1763e = zI;
        if (zI || p044r.w.f4543a < 32) {
            return;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        this.f1765g = audioManager == null ? null : new m(audioManager.getSpatializer());
    }

    public static int b(C0136n c0136n, String str, boolean z2) {
        if (!TextUtils.isEmpty(str) && str.equals(c0136n.f4130d)) {
            return 4;
        }
        String strD = d(str);
        String strD2 = d(c0136n.f4130d);
        if (strD2 == null || strD == null) {
            return (z2 && strD2 == null) ? 1 : 0;
        }
        if (strD2.startsWith(strD) || strD.startsWith(strD2)) {
            return 3;
        }
        int i2 = p044r.w.f4543a;
        return strD2.split("-", 2)[0].equals(strD.split("-", 2)[0]) ? 2 : 0;
    }

    public static String d(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static Pair e(int i2, v vVar, int[][][] iArr, o oVar, Comparator comparator) {
        int i3;
        RandomAccess randomAccessN;
        v vVar2 = vVar;
        ArrayList arrayList = new ArrayList();
        int i4 = vVar2.f1769a;
        int i5 = 0;
        while (i5 < i4) {
            if (i2 == vVar2.f1770b[i5]) {
                k0 k0Var = vVar2.f1771c[i5];
                for (int i6 = 0; i6 < k0Var.f1404a; i6++) {
                    P pA = k0Var.a(i6);
                    Z zE = oVar.e(i5, pA, iArr[i5][i6]);
                    int i7 = pA.f3993a;
                    boolean[] zArr = new boolean[i7];
                    int i8 = 0;
                    while (i8 < i7) {
                        p pVar = (p) zE.get(i8);
                        int iA = pVar.a();
                        if (zArr[i8] || iA == 0) {
                            i3 = i4;
                        } else {
                            if (iA == 1) {
                                randomAccessN = I.n(pVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(pVar);
                                int i9 = i8 + 1;
                                while (i9 < i7) {
                                    p pVar2 = (p) zE.get(i9);
                                    int i10 = i4;
                                    if (pVar2.a() == 2 && pVar.b(pVar2)) {
                                        arrayList2.add(pVar2);
                                        zArr[i9] = true;
                                    }
                                    i9++;
                                    i4 = i10;
                                }
                                randomAccessN = arrayList2;
                            }
                            i3 = i4;
                            arrayList.add(randomAccessN);
                        }
                        i8++;
                        i4 = i3;
                    }
                }
            }
            i5++;
            vVar2 = vVar;
            i4 = i4;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            iArr2[i11] = ((p) list.get(i11)).f1744l;
        }
        p pVar3 = (p) list.get(0);
        return Pair.create(new s(0, pVar3.f1743k, iArr2), Integer.valueOf(pVar3.f1742j));
    }

    @Override // O.w
    public final void a(C0125c c0125c) {
        boolean zEquals;
        synchronized (this.f1761c) {
            zEquals = this.f1766h.equals(c0125c);
            this.f1766h = c0125c;
        }
        if (zEquals) {
            return;
        }
        c();
    }

    public final void c() {
        boolean z2;
        J j2;
        m mVar;
        synchronized (this.f1761c) {
            try {
                z2 = this.f1764f.f1723v && !this.f1763e && p044r.w.f4543a >= 32 && (mVar = this.f1765g) != null && mVar.f1730b;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z2 || (j2 = this.f1775a) == null) {
            return;
        }
        j2.f5038r.e(10);
    }
}
