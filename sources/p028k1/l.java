package p028k1;

import c1.b;
import java.util.HashMap;
import p031l1.i;
import p031l1.s;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f3472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f3473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f3474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3476f;

    public l(b bVar, boolean z2) {
        i iVar = new i(bVar, "flutter/restoration", s.f3670a);
        this.f3475e = false;
        this.f3476f = false;
        p012e1.b bVar2 = new p012e1.b(this, 11);
        this.f3473c = iVar;
        this.f3471a = z2;
        iVar.b(bVar2);
    }

    public static HashMap a(byte[] bArr) {
        HashMap map = new HashMap();
        map.put("enabled", Boolean.TRUE);
        map.put("data", bArr);
        return map;
    }
}
