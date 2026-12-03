package p048t;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import p037o.InterfaceC0129g;

/* JADX INFO: loaded from: classes.dex */
public interface h extends InterfaceC0129g {
    long c(k kVar);

    void close();

    default Map l() {
        return Collections.EMPTY_MAP;
    }

    void p(z zVar);

    Uri v();
}
