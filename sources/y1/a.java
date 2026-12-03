package y1;

import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class a implements w1.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f5830j = new a();

    @Override // w1.d
    public final i getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // w1.d
    public final void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public final String toString() {
        return "This continuation is already complete";
    }
}
