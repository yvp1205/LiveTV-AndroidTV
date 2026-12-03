package p029l;

import android.os.Build;
import android.view.View;
import java.util.Objects;
import p019h.a;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f3524b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f3525a;

    static {
        i gVar;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            gVar = new h();
        } else {
            gVar = i2 >= 29 ? new g() : new f();
        }
        gVar.b().f3526a.a().f3526a.b().f3526a.c();
    }

    public o(q qVar) {
        this.f3525a = qVar;
    }

    public q a() {
        return this.f3525a;
    }

    public q b() {
        return this.f3525a;
    }

    public q c() {
        return this.f3525a;
    }

    public b e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return l() == oVar.l() && k() == oVar.k() && Objects.equals(i(), oVar.i()) && Objects.equals(g(), oVar.g()) && Objects.equals(e(), oVar.e());
    }

    public a f() {
        return i();
    }

    public a g() {
        return a.f2953e;
    }

    public a h() {
        return i();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(l()), Boolean.valueOf(k()), i(), g(), e());
    }

    public a i() {
        return a.f2953e;
    }

    public a j() {
        return i();
    }

    public boolean k() {
        return false;
    }

    public boolean l() {
        return false;
    }

    public boolean m(int i2) {
        return true;
    }

    public void d(View view) {
    }

    public void n(a[] aVarArr) {
    }

    public void o(q qVar) {
    }

    public void p(a aVar) {
    }
}
