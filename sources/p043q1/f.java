package p043q1;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;
import p031l1.q;
import p031l1.r;

/* JADX INFO: loaded from: classes.dex */
public final class f extends r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f4462d = new f();

    @Override // p031l1.r
    public final Object f(byte b2, ByteBuffer byteBuffer) {
        switch (b2) {
            case -127:
                Object objE = e(byteBuffer);
                if (objE == null) {
                    return null;
                }
                return g.values()[((Long) objE).intValue()];
            case -126:
                ArrayList arrayList = (ArrayList) e(byteBuffer);
                h hVar = new h();
                Long l2 = (Long) arrayList.get(0);
                if (l2 == null) {
                    throw new IllegalStateException("Nonnull field \"playerId\" is null.");
                }
                hVar.f4465a = l2;
                return hVar;
            case -125:
                ArrayList arrayList2 = (ArrayList) e(byteBuffer);
                e eVar = new e();
                String str = (String) arrayList2.get(0);
                if (str == null) {
                    throw new IllegalStateException("Nonnull field \"uri\" is null.");
                }
                eVar.f4458a = str;
                eVar.f4459b = (g) arrayList2.get(1);
                Map map = (Map) arrayList2.get(2);
                if (map == null) {
                    throw new IllegalStateException("Nonnull field \"httpHeaders\" is null.");
                }
                eVar.f4460c = map;
                eVar.f4461d = (String) arrayList2.get(3);
                return eVar;
            case -124:
                ArrayList arrayList3 = (ArrayList) e(byteBuffer);
                j jVar = new j();
                Long l3 = (Long) arrayList3.get(0);
                if (l3 == null) {
                    throw new IllegalStateException("Nonnull field \"playerId\" is null.");
                }
                jVar.f4468a = l3;
                Long l4 = (Long) arrayList3.get(1);
                if (l4 == null) {
                    throw new IllegalStateException("Nonnull field \"textureId\" is null.");
                }
                jVar.f4469b = l4;
                return jVar;
            case -123:
                ArrayList arrayList4 = (ArrayList) e(byteBuffer);
                i iVar = new i();
                Long l5 = (Long) arrayList4.get(0);
                if (l5 == null) {
                    throw new IllegalStateException("Nonnull field \"playPosition\" is null.");
                }
                iVar.f4466a = l5;
                Long l6 = (Long) arrayList4.get(1);
                if (l6 == null) {
                    throw new IllegalStateException("Nonnull field \"bufferPosition\" is null.");
                }
                iVar.f4467b = l6;
                return iVar;
            default:
                return super.f(b2, byteBuffer);
        }
    }

    @Override // p031l1.r
    public final void k(q qVar, Object obj) {
        if (obj instanceof g) {
            qVar.write(129);
            k(qVar, obj == null ? null : Integer.valueOf(((g) obj).f4464j));
            return;
        }
        if (obj instanceof h) {
            qVar.write(130);
            h hVar = (h) obj;
            hVar.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(hVar.f4465a);
            k(qVar, arrayList);
            return;
        }
        if (obj instanceof e) {
            qVar.write(131);
            e eVar = (e) obj;
            eVar.getClass();
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(eVar.f4458a);
            arrayList2.add(eVar.f4459b);
            arrayList2.add(eVar.f4460c);
            arrayList2.add(eVar.f4461d);
            k(qVar, arrayList2);
            return;
        }
        if (obj instanceof j) {
            qVar.write(132);
            j jVar = (j) obj;
            jVar.getClass();
            ArrayList arrayList3 = new ArrayList(2);
            arrayList3.add(jVar.f4468a);
            arrayList3.add(jVar.f4469b);
            k(qVar, arrayList3);
            return;
        }
        if (!(obj instanceof i)) {
            super.k(qVar, obj);
            return;
        }
        qVar.write(133);
        i iVar = (i) obj;
        iVar.getClass();
        ArrayList arrayList4 = new ArrayList(2);
        arrayList4.add(iVar.f4466a);
        arrayList4.add(iVar.f4467b);
        k(qVar, arrayList4);
    }
}
