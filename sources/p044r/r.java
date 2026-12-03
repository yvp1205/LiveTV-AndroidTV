package p044r;

import android.os.Message;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Message f4535a;

    public final void a() {
        this.f4535a = null;
        ArrayList arrayList = s.f4536b;
        synchronized (arrayList) {
            try {
                if (arrayList.size() < 50) {
                    arrayList.add(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        Message message = this.f4535a;
        message.getClass();
        message.sendToTarget();
        a();
    }
}
