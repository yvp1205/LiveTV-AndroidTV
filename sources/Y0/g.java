package Y0;

import java.nio.ByteBuffer;
import java.util.List;
import p031l1.q;
import p031l1.r;

/* JADX INFO: loaded from: classes.dex */
public final class g extends r {
    @Override // p031l1.r
    public final Object f(byte b2, ByteBuffer byteBuffer) {
        E1.h.e(byteBuffer, "buffer");
        if (b2 == -127) {
            Object objE = e(byteBuffer);
            List list = objE instanceof List ? (List) objE : null;
            if (list != null) {
                return new b((Boolean) list.get(0));
            }
        } else {
            if (b2 != -126) {
                return super.f(b2, byteBuffer);
            }
            Object objE2 = e(byteBuffer);
            List list2 = objE2 instanceof List ? (List) objE2 : null;
            if (list2 != null) {
                return new a((Boolean) list2.get(0));
            }
        }
        return null;
    }

    @Override // p031l1.r
    public final void k(q qVar, Object obj) {
        if (obj instanceof b) {
            qVar.write(129);
            k(qVar, p012e1.d.q(((b) obj).f2516a));
        } else if (!(obj instanceof a)) {
            super.k(qVar, obj);
        } else {
            qVar.write(130);
            k(qVar, p012e1.d.q(((a) obj).f2515a));
        }
    }
}
