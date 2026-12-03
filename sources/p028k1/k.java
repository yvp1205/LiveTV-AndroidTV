package p028k1;

import android.util.Log;
import c1.f;
import p031l1.i;
import p031l1.n;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3470c;

    public /* synthetic */ k(int i2, Object obj, Object obj2) {
        this.f3468a = i2;
        this.f3470c = obj;
        this.f3469b = obj2;
    }

    public final void a(String str, String str2, Object obj) {
        switch (this.f3468a) {
            case 0:
                Log.e("RestorationChannel", "Error " + str + " while sending restoration data to framework: " + str2);
                break;
            default:
                ((f) this.f3469b).a(((i) ((n) this.f3470c).f3666k).f3659c.c(str, str2, obj));
                break;
        }
    }

    public final void b() {
        switch (this.f3468a) {
            case 0:
                break;
            default:
                ((f) this.f3469b).a(null);
                break;
        }
    }

    public final void d(Object obj) {
        switch (this.f3468a) {
            case 0:
                ((l) this.f3470c).f3472b = (byte[]) this.f3469b;
                break;
            default:
                ((f) this.f3469b).a(((i) ((n) this.f3470c).f3666k).f3659c.a(obj));
                break;
        }
    }

    private final void c() {
    }
}
