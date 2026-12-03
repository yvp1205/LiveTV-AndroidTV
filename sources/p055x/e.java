package p055x;

import E.w;
import O.r;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import java.util.Objects;
import p012e1.b;
import p037o.C0125c;
import p044r.m;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f5474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f5475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0176c f5476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f5477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f5478f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0175b f5479g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f5480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0125c f5481i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f5482j;

    public e(Context context, w wVar, C0125c c0125c, b bVar) {
        Context applicationContext = context.getApplicationContext();
        this.f5473a = applicationContext;
        this.f5474b = wVar;
        this.f5481i = c0125c;
        this.f5480h = bVar;
        int i2 = p044r.w.f4543a;
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, null);
        this.f5475c = handler;
        this.f5476d = p044r.w.f4543a >= 23 ? new C0176c(this) : null;
        this.f5477e = new m(this, 1);
        C0175b c0175b = C0175b.f5464c;
        String str = p044r.w.f4545c;
        Uri uriFor = ("Amazon".equals(str) || "Xiaomi".equals(str)) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.f5478f = uriFor != null ? new d(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    public final void a(C0175b c0175b) {
        r rVar;
        if (!this.f5482j || c0175b.equals(this.f5479g)) {
            return;
        }
        this.f5479g = c0175b;
        v vVar = (v) this.f5474b.f606k;
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = vVar.f5606f0;
        if (looper != looperMyLooper) {
            String name = looper == null ? "null" : looper.getThread().getName();
            throw new IllegalStateException("Current looper (" + (looperMyLooper == null ? "null" : looperMyLooper.getThread().getName()) + ") is not the playback looper (" + name + ")");
        }
        if (c0175b.equals(vVar.f5625w)) {
            return;
        }
        vVar.f5625w = c0175b;
        x xVar = vVar.f5620r;
        if (xVar != null) {
            y yVar = (y) xVar.f5631j;
            synchronized (yVar.f5174j) {
                rVar = yVar.f5189z;
            }
            if (rVar != null) {
                synchronized (rVar.f1761c) {
                    rVar.f1764f.getClass();
                }
            }
        }
    }

    public final void b(AudioDeviceInfo audioDeviceInfo) {
        b bVar = this.f5480h;
        AudioDeviceInfo audioDeviceInfo2 = bVar == null ? null : (AudioDeviceInfo) bVar.f2888k;
        int i2 = p044r.w.f4543a;
        if (Objects.equals(audioDeviceInfo, audioDeviceInfo2)) {
            return;
        }
        b bVar2 = audioDeviceInfo != null ? new b(audioDeviceInfo, 28) : null;
        this.f5480h = bVar2;
        a(C0175b.c(this.f5473a, this.f5481i, bVar2));
    }
}
