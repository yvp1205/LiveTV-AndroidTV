package R;

import android.hardware.display.DisplayManager;
import io.flutter.view.B;

/* JADX INFO: loaded from: classes.dex */
public final class s implements DisplayManager.DisplayListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DisplayManager f2080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2081c;

    public /* synthetic */ s(Object obj, DisplayManager displayManager, int i2) {
        this.f2079a = i2;
        this.f2081c = obj;
        this.f2080b = displayManager;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i2) {
        int i3 = this.f2079a;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i2) {
        switch (this.f2079a) {
            case 0:
                if (i2 == 0) {
                    u.a((u) this.f2081c, this.f2080b.getDisplay(0));
                }
                break;
            default:
                if (i2 == 0) {
                    float refreshRate = this.f2080b.getDisplay(0).getRefreshRate();
                    B b2 = (B) this.f2081c;
                    b2.f3238a = (long) (1.0E9d / ((double) refreshRate));
                    b2.f3239b.setRefreshRateFPS(refreshRate);
                }
                break;
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i2) {
        int i3 = this.f2079a;
    }

    private final void a(int i2) {
    }

    private final void b(int i2) {
    }

    private final void c(int i2) {
    }

    private final void d(int i2) {
    }
}
