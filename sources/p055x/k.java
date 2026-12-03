package p055x;

import B.z;
import p037o.C0136n;

/* JADX INFO: loaded from: classes.dex */
public final class k extends Exception {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5494j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f5495k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0136n f5496l;

    public k(int i2, C0136n c0136n, boolean z2) {
        super(z.h("AudioTrack write failed: ", i2));
        this.f5495k = z2;
        this.f5494j = i2;
        this.f5496l = c0136n;
    }
}
