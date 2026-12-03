package p057y;

import P.e;
import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
import p008d0.b;
import p044r.w;
import p059z.c;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Handler.Callback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f5774j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d f5775k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public c f5778o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5779p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5780q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5781r;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final TreeMap f5777n = new TreeMap();
    public final Handler m = w.m(this);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f5776l = new b(1);

    public n(c cVar, d dVar, e eVar) {
        this.f5778o = cVar;
        this.f5775k = dVar;
        this.f5774j = eVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (!this.f5781r) {
            if (message.what != 1) {
                return false;
            }
            l lVar = (l) message.obj;
            long j2 = lVar.f5767a;
            long j3 = lVar.f5768b;
            Long lValueOf = Long.valueOf(j3);
            TreeMap treeMap = this.f5777n;
            Long l2 = (Long) treeMap.get(lValueOf);
            if (l2 == null) {
                treeMap.put(Long.valueOf(j3), Long.valueOf(j2));
                return true;
            }
            if (l2.longValue() > j2) {
                treeMap.put(Long.valueOf(j3), Long.valueOf(j2));
            }
        }
        return true;
    }
}
