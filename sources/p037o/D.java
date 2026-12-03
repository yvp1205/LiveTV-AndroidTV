package p037o;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class D extends IOException {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f3947j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3948k;

    public D(String str, Throwable th, boolean z2, int i2) {
        super(str, th);
        this.f3947j = z2;
        this.f3948k = i2;
    }

    public static D a(RuntimeException runtimeException, String str) {
        return new D(str, runtimeException, true, 1);
    }

    public static D b(String str, Exception exc) {
        return new D(str, exc, true, 4);
    }

    public static D c(String str) {
        return new D(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return super.getMessage() + " {contentIsMalformed=" + this.f3947j + ", dataType=" + this.f3948k + "}";
    }
}
