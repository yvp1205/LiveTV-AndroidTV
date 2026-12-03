package F1;

import E1.h;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f650k = new b();

    @Override // F1.a
    public final Random a() {
        Object obj = this.f650k.get();
        h.d(obj, "get(...)");
        return (Random) obj;
    }
}
