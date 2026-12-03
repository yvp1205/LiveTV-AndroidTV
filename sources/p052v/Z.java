package p052v;

import L.AbstractC0045a;
import L.C0068y;
import java.util.ArrayList;
import p037o.O;

/* JADX INFO: loaded from: classes.dex */
public final class Z implements S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0068y f5113a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5117e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f5115c = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5114b = new Object();

    public Z(AbstractC0045a abstractC0045a, boolean z2) {
        this.f5113a = new C0068y(abstractC0045a, z2);
    }

    @Override // p052v.S
    public final Object a() {
        return this.f5114b;
    }

    @Override // p052v.S
    public final O b() {
        return this.f5113a.f1453x;
    }
}
