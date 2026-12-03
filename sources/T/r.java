package T;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface r {
    o[] a();

    default o[] d(Uri uri, Map map) {
        return a();
    }
}
