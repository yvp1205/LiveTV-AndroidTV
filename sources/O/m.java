package O;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.Spatializer;
import android.os.Handler;
import java.util.Objects;
import p037o.C0125c;
import p037o.C0136n;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Spatializer f1729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f1731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l f1732d;

    public m(Spatializer spatializer) {
        this.f1729a = spatializer;
        this.f1730b = spatializer.getImmersiveAudioLevel() != 0;
    }

    public final boolean a(C0125c c0125c, C0136n c0136n) {
        String str = c0136n.f4139n;
        int i2 = c0136n.f4116C;
        if (Objects.equals(str, "audio/eac3-joc")) {
            if (i2 == 16) {
                i2 = 12;
            }
        } else if (Objects.equals(str, "audio/iamf")) {
            if (i2 == -1) {
                i2 = 6;
            }
        } else if (Objects.equals(str, "audio/ac4") && (i2 == 18 || i2 == 21)) {
            i2 = 24;
        }
        int iQ = p044r.w.q(i2);
        if (iQ == 0) {
            return false;
        }
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iQ);
        int i3 = c0136n.f4117D;
        if (i3 != -1) {
            channelMask.setSampleRate(i3);
        }
        return this.f1729a.canBeSpatialized((AudioAttributes) c0125c.a().f2888k, channelMask.build());
    }
}
