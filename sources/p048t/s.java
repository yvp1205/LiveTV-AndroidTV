package p048t;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public class s extends i {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f4842l;

    public s() {
        super(2008);
        this.f4842l = 1;
    }

    public static s a(IOException iOException, int i2) {
        int i3;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i3 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i3 = 1004;
        } else {
            i3 = (message == null || !a.S(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i3 == 2007 ? new r("Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted", iOException, 2007) : new s(iOException, i3, i2);
    }

    public s(String str, int i2) {
        super(str, i2 == 2000 ? 2001 : i2);
        this.f4842l = 1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public s(IOException iOException, int i2, int i3) {
        if (i2 == 2000 && i3 == 1) {
            i2 = 2001;
        }
        super(iOException, i2);
        this.f4842l = i3;
    }

    public s(String str, IOException iOException, int i2) {
        super(str, iOException, i2 == 2000 ? 2001 : i2);
        this.f4842l = 1;
    }
}
