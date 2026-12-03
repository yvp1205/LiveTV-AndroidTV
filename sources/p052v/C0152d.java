package p052v;

import android.media.AudioManager;
import android.os.Handler;
import io.flutter.plugin.platform.e;

/* JADX INFO: renamed from: v.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0152d implements AudioManager.OnAudioFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f5155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0153e f5156b;

    public C0152d(C0153e c0153e, Handler handler) {
        this.f5156b = c0153e;
        this.f5155a = handler;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i2) {
        this.f5155a.post(new e(i2, 1, this));
    }
}
