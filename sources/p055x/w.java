package p055x;

import T.C0101d;
import android.media.AudioAttributes;
import android.media.AudioTrack;
import p037o.C0125c;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f5629a = new w();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w f5630b = new w();

    public static AudioAttributes b(C0125c c0125c, boolean z2) {
        return z2 ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : (AudioAttributes) c0125c.a().f2888k;
    }

    public static int c(int i2) {
        if (i2 == 20) {
            return 63750;
        }
        if (i2 == 30) {
            return 2250000;
        }
        switch (i2) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            default:
                switch (i2) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        throw new IllegalArgumentException();
                }
        }
    }

    public AudioTrack a(C0101d c0101d, C0125c c0125c, int i2) {
        boolean z2 = c0101d.f2330d;
        int i3 = c0101d.f2327a;
        int i4 = c0101d.f2329c;
        int i5 = c0101d.f2328b;
        int i6 = p044r.w.f4543a;
        if (i6 < 23) {
            return new AudioTrack(b(c0125c, z2), p044r.w.p(i5, i4, i3), c0101d.f2332f, 1, i2);
        }
        AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(b(c0125c, z2)).setAudioFormat(p044r.w.p(i5, i4, i3)).setTransferMode(1).setBufferSizeInBytes(c0101d.f2332f).setSessionId(i2);
        if (i6 >= 29) {
            sessionId.setOffloadedPlayback(c0101d.f2331e);
        }
        return sessionId.build();
    }
}
