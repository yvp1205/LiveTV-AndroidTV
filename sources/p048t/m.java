package p048t;

import R0.e;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4823j;

    @Override // R0.e
    public final boolean apply(Object obj) {
        switch (this.f4823j) {
            case 0:
                return ((Map.Entry) obj).getKey() != null;
            default:
                return ((String) obj) != null;
        }
    }
}
