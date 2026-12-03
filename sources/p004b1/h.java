package p004b1;

import C.d;
import android.content.Context;
import c1.a;
import io.flutter.plugin.platform.r;
import java.util.ArrayList;
import java.util.List;
import p001a1.AbstractActivityC0114e;
import p015f1.c;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2813a = new ArrayList();

    public h(AbstractActivityC0114e abstractActivityC0114e, String[] strArr) {
        c cVar = (c) d.X().f275k;
        if (cVar.f2925b) {
            return;
        }
        cVar.d(abstractActivityC0114e.getApplicationContext());
        cVar.a(abstractActivityC0114e.getApplicationContext(), strArr);
    }

    public final c a(g gVar) {
        c cVar;
        Context context = (Context) gVar.f2810l;
        a aVar = (a) gVar.m;
        String str = (String) gVar.f2811n;
        List<String> list = (List) gVar.f2812o;
        r rVar = new r();
        boolean z2 = gVar.f2808j;
        boolean z3 = gVar.f2809k;
        if (aVar == null) {
            c cVar2 = (c) d.X().f275k;
            if (!cVar2.f2925b) {
                throw new AssertionError("DartEntrypoints can only be created once a FlutterEngine is created.");
            }
            aVar = new a((String) cVar2.f2928e.f338j, "main");
        }
        ArrayList arrayList = this.f2813a;
        if (arrayList.size() == 0) {
            cVar = new c(context, null, rVar, z2, z3);
            if (str != null) {
                cVar.f2775i.f3426a.a("setInitialRoute", str, null);
            }
            cVar.f2769c.a(aVar, list);
        } else {
            c cVar3 = (c) arrayList.get(0);
            if (!cVar3.f2767a.isAttached()) {
                throw new IllegalStateException("Spawn can only be called on a fully constructed FlutterEngine");
            }
            cVar = new c(context, cVar3.f2767a.spawn(aVar.f2824c, aVar.f2823b, str, list, c.f2765y), rVar, z2, z3);
        }
        arrayList.add(cVar);
        cVar.f2787v.add(new f(this, cVar));
        return cVar;
    }
}
