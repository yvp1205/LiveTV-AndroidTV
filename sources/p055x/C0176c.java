package p055x;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import p044r.w;

/* JADX INFO: renamed from: x.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0176c extends AudioDeviceCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f5469a;

    public C0176c(e eVar) {
        this.f5469a = eVar;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        e eVar = this.f5469a;
        eVar.a(C0175b.c(eVar.f5473a, eVar.f5481i, eVar.f5480h));
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        e eVar = this.f5469a;
        if (w.k(audioDeviceInfoArr, eVar.f5480h)) {
            eVar.f5480h = null;
        }
        eVar.a(C0175b.c(eVar.f5473a, eVar.f5481i, eVar.f5480h));
    }
}
