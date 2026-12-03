package androidx.profileinstaller;

import B.k;
import C0.g;
import C0.i;
import D0.b;
import android.content.Context;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements b {
    @Override // D0.b
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // D0.b
    public final Object b(Context context) {
        i.a(new g(this, context.getApplicationContext()));
        return new k(4);
    }
}
