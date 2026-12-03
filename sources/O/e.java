package O;

import p037o.C0136n;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements R0.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ r f1684j;

    /* JADX WARN: Code duplicated, block: B:43:0x0065 A[Catch: all -> 0x008e, FALL_THROUGH, TryCatch #0 {all -> 0x008e, blocks: (B:4:0x0007, B:6:0x000e, B:8:0x0012, B:12:0x001a, B:37:0x0059, B:39:0x005d, B:41:0x0061, B:43:0x0065, B:45:0x0069, B:47:0x006d, B:49:0x0071, B:51:0x0079, B:53:0x0083, B:59:0x0091), top: B:63:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0090  */
    @Override // R0.e
    public final boolean apply(Object obj) {
        boolean z2;
        m mVar;
        m mVar2;
        r rVar = this.f1684j;
        C0136n c0136n = (C0136n) obj;
        synchronized (rVar.f1761c) {
            try {
                z2 = true;
                if (rVar.f1764f.f1723v && !rVar.f1763e) {
                    int i2 = c0136n.f4116C;
                    if (i2 != -1 && i2 > 2) {
                        String str = c0136n.f4139n;
                        if (str != null) {
                            switch (str) {
                                case "audio/eac3-joc":
                                case "audio/ac3":
                                case "audio/ac4":
                                case "audio/eac3":
                                    if (p044r.w.f4543a >= 32 && (mVar2 = rVar.f1765g) != null && mVar2.f1730b) {
                                    }
                                default:
                                    if (p044r.w.f4543a < 32) {
                                        z2 = false;
                                        break;
                                    } else {
                                        z2 = false;
                                        break;
                                    }
                                    break;
                            }
                        } else if (p044r.w.f4543a < 32 || (mVar = rVar.f1765g) == null || !mVar.f1730b || !mVar.f1729a.isAvailable() || !rVar.f1765g.f1729a.isEnabled() || !rVar.f1765g.a(rVar.f1766h, c0136n)) {
                            z2 = false;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }
}
