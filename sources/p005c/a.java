package p005c;

import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class a extends p000a.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile a f2818p;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f2819o;

    public a(int i2) {
        switch (i2) {
            case 1:
                this.f2819o = new Object();
                Executors.newFixedThreadPool(4, new b());
                break;
            default:
                this.f2819o = new a(1);
                break;
        }
    }
}
