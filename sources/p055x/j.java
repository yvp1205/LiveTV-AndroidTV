package p055x;

import p037o.C0136n;

/* JADX INFO: loaded from: classes.dex */
public final class j extends Exception {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5492j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f5493k;

    public j(int i2, int i3, int i4, int i5, C0136n c0136n, boolean z2, RuntimeException runtimeException) {
        StringBuilder sb = new StringBuilder("AudioTrack init failed ");
        sb.append(i2);
        sb.append(" Config(");
        sb.append(i3);
        sb.append(", ");
        sb.append(i4);
        sb.append(", ");
        sb.append(i5);
        sb.append(") ");
        sb.append(c0136n);
        sb.append(z2 ? " (recoverable)" : "");
        super(sb.toString(), runtimeException);
        this.f5492j = i2;
        this.f5493k = z2;
    }
}
