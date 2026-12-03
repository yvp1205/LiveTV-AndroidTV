package H;

import java.util.Locale;
import java.util.TreeSet;

/* JADX INFO: renamed from: H.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0017m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f793d;

    public C0017m(c1.b bVar) {
        C.p pVar = new C.p((p031l1.f) bVar, "flutter/lifecycle", (p031l1.m) p031l1.t.f3672b);
        this.f790a = 0;
        this.f791b = 0;
        this.f792c = true;
        this.f793d = pVar;
    }

    public static int b(int i2, int i3) {
        int iMin;
        int i4 = i2 - i3;
        if (Math.abs(i4) <= 1000 || (iMin = (Math.min(i2, i3) - Math.max(i2, i3)) + 65535) >= 1000) {
            return i4;
        }
        return i2 < i3 ? iMin : -iMin;
    }

    public synchronized void a(C0016l c0016l) {
        this.f790a = c0016l.f788a.f783c;
        ((TreeSet) this.f793d).add(c0016l);
    }

    public synchronized C0014j c(long j2) {
        if (((TreeSet) this.f793d).isEmpty()) {
            return null;
        }
        C0016l c0016l = (C0016l) ((TreeSet) this.f793d).first();
        int i2 = c0016l.f788a.f783c;
        if (i2 != C0014j.a(this.f791b) && j2 < c0016l.f789b) {
            return null;
        }
        ((TreeSet) this.f793d).pollFirst();
        this.f791b = i2;
        return c0016l.f788a;
    }

    public synchronized void d() {
        ((TreeSet) this.f793d).clear();
        this.f792c = false;
        this.f791b = -1;
        this.f790a = -1;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0029  */
    public void e(int i2, boolean z2) {
        int i3;
        String str;
        int i4 = this.f790a;
        if (i4 == i2 && z2 == this.f792c) {
            return;
        }
        if (i2 == 0 && i4 == 0) {
            this.f792c = z2;
            return;
        }
        int iA = C0.c.a(i2);
        if (iA != 0) {
            if (iA == 1) {
                i3 = z2 ? 2 : 3;
            } else if (iA == 2 || iA == 3 || iA == 4) {
                i3 = i2;
            } else {
                i3 = 0;
            }
        } else {
            i3 = i2;
        }
        this.f790a = i2;
        this.f792c = z2;
        if (i3 == this.f791b) {
            return;
        }
        StringBuilder sb = new StringBuilder("AppLifecycleState.");
        if (i3 == 1) {
            str = "DETACHED";
        } else if (i3 == 2) {
            str = "RESUMED";
        } else if (i3 == 3) {
            str = "INACTIVE";
        } else if (i3 == 4) {
            str = "HIDDEN";
        } else {
            if (i3 != 5) {
                throw null;
            }
            str = "PAUSED";
        }
        sb.append(str.toLowerCase(Locale.ROOT));
        ((C.p) this.f793d).v(sb.toString(), null);
        this.f791b = i3;
    }

    public C0017m() {
        this.f793d = new TreeSet(new C0015k(0));
        d();
    }
}
