package w;

import L.C;
import R.m;
import java.util.HashMap;
import java.util.Random;
import p037o.M;
import p037o.N;
import p037o.O;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final m f5335h = new m(3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Random f5336i = new Random();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f5340d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f5342f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f5337a = new N();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final M f5338b = new M();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f5339c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public O f5341e = O.f3992a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f5343g = -1;

    public final void a(d dVar) {
        long j2 = dVar.f5330c;
        if (j2 != -1) {
            this.f5343g = j2;
        }
        this.f5342f = null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final d b(int i2, C c2) {
        long j2;
        long j3;
        long j4;
        HashMap map = this.f5339c;
        d dVar = null;
        long j5 = Long.MAX_VALUE;
        for (d dVar2 : map.values()) {
            long j6 = dVar2.f5330c;
            C c3 = dVar2.f5331d;
            if (j6 == -1 && i2 == dVar2.f5329b && c2 != null) {
                long j7 = c2.f1183d;
                e eVar = dVar2.f5334g;
                j2 = -1;
                d dVar3 = (d) eVar.f5339c.get(eVar.f5342f);
                if (dVar3 != null) {
                    j4 = dVar3.f5330c;
                    if (j4 == -1) {
                        j4 = eVar.f5343g + 1;
                    }
                } else {
                    j4 = eVar.f5343g + 1;
                }
                if (j7 >= j4) {
                    dVar2.f5330c = j7;
                }
            } else {
                j2 = -1;
            }
            if (c2 != null) {
                long j8 = c2.f1183d;
                if (c3 == null) {
                    if (!c2.b() && j8 == dVar2.f5330c) {
                        j3 = dVar2.f5330c;
                        if (j3 != j2) {
                        }
                        dVar = dVar2;
                        j5 = j3;
                    }
                } else if (j8 == c3.f1183d && c2.f1181b == c3.f1181b && c2.f1182c == c3.f1182c) {
                    j3 = dVar2.f5330c;
                    if (j3 != j2) {
                    }
                    dVar = dVar2;
                    j5 = j3;
                }
            } else if (i2 == dVar2.f5329b) {
                j3 = dVar2.f5330c;
                if (j3 != j2 || j3 < j5) {
                    dVar = dVar2;
                    j5 = j3;
                } else if (j3 == j5) {
                    int i3 = w.f4543a;
                    if (dVar.f5331d != null && c3 != null) {
                        dVar = dVar2;
                    }
                }
            }
        }
        if (dVar != null) {
            return dVar;
        }
        String str = (String) f5335h.get();
        d dVar4 = new d(this, str, i2, c2);
        map.put(str, dVar4);
        return dVar4;
    }

    public final synchronized String c(O o2, C c2) {
        return b(o2.g(c2.f1180a, this.f5338b).f3970c, c2).f5328a;
    }

    public final void d(a aVar) {
        C c2;
        O o2 = aVar.f5309b;
        int i2 = aVar.f5310c;
        C c3 = aVar.f5311d;
        boolean zP = o2.p();
        HashMap map = this.f5339c;
        if (zP) {
            String str = this.f5342f;
            if (str != null) {
                d dVar = (d) map.get(str);
                dVar.getClass();
                a(dVar);
                return;
            }
            return;
        }
        d dVar2 = (d) map.get(this.f5342f);
        this.f5342f = b(i2, c3).f5328a;
        e(aVar);
        if (c3 != null) {
            long j2 = c3.f1183d;
            if (c3.b()) {
                if (dVar2 != null && dVar2.f5330c == j2 && (c2 = dVar2.f5331d) != null && c2.f1181b == c3.f1181b && c2.f1182c == c3.f1182c) {
                    return;
                }
                b(i2, new C(c3.f1180a, j2));
                this.f5340d.getClass();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002b A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0010, B:9:0x0014, B:11:0x0024, B:20:0x0036, B:22:0x0042, B:24:0x0048, B:14:0x002b, B:30:0x0053, B:32:0x005f, B:33:0x0063, B:35:0x0068, B:37:0x006e, B:39:0x0085, B:40:0x00b2, B:42:0x00b6, B:43:0x00bd, B:45:0x00c7, B:47:0x00cb, B:49:0x00d8, B:52:0x00df), top: B:57:0x0001 }] */
    public final synchronized void e(a aVar) {
        long j2;
        this.f5340d.getClass();
        if (aVar.f5309b.p()) {
            return;
        }
        C c2 = aVar.f5311d;
        if (c2 != null) {
            long j3 = c2.f1183d;
            d dVar = (d) this.f5339c.get(this.f5342f);
            if (dVar != null) {
                j2 = dVar.f5330c;
                if (j2 == -1) {
                    j2 = this.f5343g + 1;
                }
            } else {
                j2 = this.f5343g + 1;
            }
            if (j3 < j2) {
                return;
            }
            d dVar2 = (d) this.f5339c.get(this.f5342f);
            if (dVar2 != null && dVar2.f5330c == -1 && dVar2.f5329b != aVar.f5310c) {
                return;
            }
        }
        d dVarB = b(aVar.f5310c, aVar.f5311d);
        if (this.f5342f == null) {
            this.f5342f = dVarB.f5328a;
        }
        C c3 = aVar.f5311d;
        if (c3 != null && c3.b()) {
            C c4 = aVar.f5311d;
            d dVarB2 = b(aVar.f5310c, new C(c4.f1180a, c4.f1183d, c4.f1181b));
            if (!dVarB2.f5332e) {
                dVarB2.f5332e = true;
                aVar.f5309b.g(aVar.f5311d.f1180a, this.f5338b);
                this.f5338b.d(aVar.f5311d.f1181b);
                Math.max(0L, w.V(0L) + w.V(this.f5338b.f3972e));
                this.f5340d.getClass();
            }
        }
        if (!dVarB.f5332e) {
            dVarB.f5332e = true;
            this.f5340d.getClass();
        }
        if (dVarB.f5328a.equals(this.f5342f) && !dVarB.f5333f) {
            dVarB.f5333f = true;
            h hVar = this.f5340d;
            String str = dVarB.f5328a;
            hVar.getClass();
            C c5 = aVar.f5311d;
            if (c5 == null || !c5.b()) {
                hVar.b();
                hVar.f5353i = str;
                hVar.f5354j = g.f().setPlayerName("AndroidXMedia3").setPlayerVersion("1.5.1");
                hVar.c(aVar.f5309b, aVar.f5311d);
            }
        }
    }
}
