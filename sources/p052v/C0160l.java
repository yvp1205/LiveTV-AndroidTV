package p052v;

import A.c;
import C.p;
import D.h;
import R.g;
import R.j;
import S.a;
import android.content.Context;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import p031l1.n;
import p040p.b;
import p040p.d;
import p044r.k;
import p055x.A;
import p055x.v;
import p055x.y;

/* JADX INFO: renamed from: v.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0160l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f5252b;

    public C0160l(Context context) {
        this.f5251a = context;
        this.f5252b = new c(context, 8);
    }

    public final AbstractC0154f[] a(Handler handler, A a2, A a3, A a4, A a5) {
        ArrayList arrayList = new ArrayList();
        Context context = this.f5251a;
        c cVar = this.f5252b;
        arrayList.add(new g(context, cVar, handler, a2));
        j jVar = new j(context);
        k.g(!jVar.f2029b);
        jVar.f2029b = true;
        if (((p) jVar.f2031d) == null) {
            d[] dVarArr = new d[0];
            A a6 = new A();
            p040p.g gVar = new p040p.g();
            gVar.f4326c = 1.0f;
            gVar.f4327d = 1.0f;
            b bVar = b.f4290e;
            gVar.f4328e = bVar;
            gVar.f4329f = bVar;
            gVar.f4330g = bVar;
            gVar.f4331h = bVar;
            ByteBuffer byteBuffer = d.f4295a;
            gVar.f4334k = byteBuffer;
            gVar.f4335l = byteBuffer.asShortBuffer();
            gVar.m = byteBuffer;
            gVar.f4325b = -1;
            p pVar = new p();
            d[] dVarArr2 = new d[dVarArr.length + 2];
            pVar.f338j = dVarArr2;
            System.arraycopy(dVarArr, 0, dVarArr2, 0, dVarArr.length);
            pVar.f339k = a6;
            pVar.f340l = gVar;
            dVarArr2[dVarArr.length] = a6;
            dVarArr2[dVarArr.length + 1] = gVar;
            jVar.f2031d = pVar;
        }
        if (((n) jVar.f2034g) == null) {
            jVar.f2034g = new n(context, 8);
        }
        arrayList.add(new y(this.f5251a, cVar, handler, a3, new v(jVar)));
        arrayList.add(new N.d(a4, handler.getLooper()));
        arrayList.add(new F.b(a5, handler.getLooper()));
        arrayList.add(new a());
        arrayList.add(new h(D.c.f444a));
        return (AbstractC0154f[]) arrayList.toArray(new AbstractC0154f[0]);
    }
}
