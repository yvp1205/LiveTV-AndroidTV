package p048t;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class i extends IOException {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f4798k = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4799j;

    public i(int i2) {
        this.f4799j = i2;
    }

    public i(Exception exc, int i2) {
        super(exc);
        this.f4799j = i2;
    }

    public i(String str, int i2) {
        super(str);
        this.f4799j = i2;
    }

    public i(String str, Exception exc, int i2) {
        super(str, exc);
        this.f4799j = i2;
    }
}
