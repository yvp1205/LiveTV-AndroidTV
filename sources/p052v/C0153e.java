package p052v;

import R0.h;
import R0.i;
import R0.j;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import java.io.Serializable;
import java.util.Objects;
import p037o.C0125c;
import p044r.k;
import p044r.w;

/* JADX INFO: renamed from: v.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0153e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f5157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0152d f5158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public A f5159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0125c f5160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f5163g = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AudioFocusRequest f5164h;

    public C0153e(Context context, Handler handler, A a2) {
        C0151c c0151c = new C0151c(context, 0);
        this.f5157a = c0151c instanceof Serializable ? new i(c0151c) : new j(c0151c);
        this.f5159c = a2;
        this.f5158b = new C0152d(this, handler);
        this.f5161e = 0;
    }

    public final void a() {
        int i2 = this.f5161e;
        if (i2 == 1 || i2 == 0) {
            return;
        }
        int i3 = w.f4543a;
        h hVar = this.f5157a;
        if (i3 < 26) {
            ((AudioManager) hVar.get()).abandonAudioFocus(this.f5158b);
        } else if (this.f5164h != null) {
            ((AudioManager) hVar.get()).abandonAudioFocusRequest(this.f5164h);
        }
    }

    public final void b(C0125c c0125c) {
        C0125c c0125c2 = this.f5160d;
        int i2 = w.f4543a;
        if (Objects.equals(c0125c2, c0125c)) {
            return;
        }
        this.f5160d = c0125c;
        int i3 = c0125c == null ? 0 : 1;
        this.f5162f = i3;
        k.b("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", i3 == 1 || i3 == 0);
    }

    public final void c(int i2) {
        if (this.f5161e == i2) {
            return;
        }
        this.f5161e = i2;
        float f2 = i2 == 4 ? 0.2f : 1.0f;
        if (this.f5163g == f2) {
            return;
        }
        this.f5163g = f2;
        A a2 = this.f5159c;
        if (a2 != null) {
            D d2 = a2.f4925a;
            d2.w(1, 2, Float.valueOf(d2.f4949T * d2.f4980y.f5163g));
        }
    }

    public final int d(int i2, boolean z2) {
        int iRequestAudioFocus;
        AudioFocusRequest.Builder builderD;
        boolean z3 = false;
        if (i2 == 1 || this.f5162f != 1) {
            a();
            c(0);
            return 1;
        }
        if (!z2) {
            int i3 = this.f5161e;
            if (i3 == 1) {
                return -1;
            }
            if (i3 == 3) {
                return 0;
            }
        } else if (this.f5161e != 2) {
            int i4 = w.f4543a;
            h hVar = this.f5157a;
            C0152d c0152d = this.f5158b;
            if (i4 >= 26) {
                AudioFocusRequest audioFocusRequest = this.f5164h;
                if (audioFocusRequest == null) {
                    if (audioFocusRequest == null) {
                        AbstractC0150b.f();
                        builderD = AbstractC0150b.b(this.f5162f);
                    } else {
                        AbstractC0150b.f();
                        builderD = AbstractC0150b.d(this.f5164h);
                    }
                    C0125c c0125c = this.f5160d;
                    if (c0125c != null && c0125c.f4054a == 1) {
                        z3 = true;
                    }
                    c0125c.getClass();
                    this.f5164h = builderD.setAudioAttributes((AudioAttributes) c0125c.a().f2888k).setWillPauseWhenDucked(z3).setOnAudioFocusChangeListener(c0152d).build();
                }
                iRequestAudioFocus = ((AudioManager) hVar.get()).requestAudioFocus(this.f5164h);
            } else {
                AudioManager audioManager = (AudioManager) hVar.get();
                this.f5160d.getClass();
                iRequestAudioFocus = audioManager.requestAudioFocus(c0152d, 3, this.f5162f);
            }
            if (iRequestAudioFocus == 1) {
                c(2);
                return 1;
            }
            c(1);
            return -1;
        }
        return 1;
    }
}
