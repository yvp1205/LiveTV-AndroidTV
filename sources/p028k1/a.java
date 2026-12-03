package p028k1;

import B.k;
import android.window.BackEvent;
import c1.b;
import java.util.Arrays;
import java.util.HashMap;
import p031l1.i;
import p031l1.l;
import p031l1.s;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f3426a;

    public a(b bVar, int i2) {
        switch (i2) {
            case 1:
                c cVar = new c(0);
                i iVar = new i(bVar, "flutter/navigation", l.f3663a);
                this.f3426a = iVar;
                iVar.b(cVar);
                break;
            default:
                k kVar = new k(27);
                i iVar2 = new i(bVar, "flutter/backgesture", s.f3670a);
                this.f3426a = iVar2;
                iVar2.b(kVar);
                break;
        }
    }

    public static HashMap a(BackEvent backEvent) {
        HashMap map = new HashMap(3);
        float touchX = backEvent.getTouchX();
        float touchY = backEvent.getTouchY();
        map.put("touchOffset", (Float.isNaN(touchX) || Float.isNaN(touchY)) ? null : Arrays.asList(Float.valueOf(touchX), Float.valueOf(touchY)));
        map.put("progress", Float.valueOf(backEvent.getProgress()));
        map.put("swipeEdge", Integer.valueOf(backEvent.getSwipeEdge()));
        return map;
    }
}
