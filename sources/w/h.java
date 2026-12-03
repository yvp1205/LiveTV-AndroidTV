package w;

import E.s;
import H.p;
import L.C;
import android.content.Context;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.util.Pair;
import java.util.HashMap;
import p037o.C0136n;
import p037o.C0141t;
import p037o.E;
import p037o.M;
import p037o.N;
import p037o.O;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f5344A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f5346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PlaybackSession f5347c;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f5353i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public PlaybackMetrics.Builder f5354j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5355k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public E f5357n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p f5358o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public p f5359p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public p f5360q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0136n f5361r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C0136n f5362s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C0136n f5363t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f5364u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5365v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f5366w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f5367x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f5368y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f5369z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final N f5349e = new N();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final M f5350f = new M();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f5352h = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f5351g = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5348d = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5356l = 0;
    public int m = 0;

    public h(Context context, PlaybackSession playbackSession) {
        this.f5345a = context.getApplicationContext();
        this.f5347c = playbackSession;
        e eVar = new e();
        this.f5346b = eVar;
        eVar.f5340d = this;
    }

    public final boolean a(p pVar) {
        String str;
        if (pVar == null) {
            return false;
        }
        String str2 = (String) pVar.f804l;
        e eVar = this.f5346b;
        synchronized (eVar) {
            str = eVar.f5342f;
        }
        return str2.equals(str);
    }

    public final void b() {
        PlaybackMetrics.Builder builder = this.f5354j;
        if (builder != null && this.f5344A) {
            builder.setAudioUnderrunCount(this.f5369z);
            this.f5354j.setVideoFramesDropped(this.f5367x);
            this.f5354j.setVideoFramesPlayed(this.f5368y);
            Long l2 = (Long) this.f5351g.get(this.f5353i);
            this.f5354j.setNetworkTransferDurationMillis(l2 == null ? 0L : l2.longValue());
            Long l3 = (Long) this.f5352h.get(this.f5353i);
            this.f5354j.setNetworkBytesRead(l3 == null ? 0L : l3.longValue());
            this.f5354j.setStreamSource((l3 == null || l3.longValue() <= 0) ? 0 : 1);
            this.f5347c.reportPlaybackMetrics(this.f5354j.build());
        }
        this.f5354j = null;
        this.f5353i = null;
        this.f5369z = 0;
        this.f5367x = 0;
        this.f5368y = 0;
        this.f5361r = null;
        this.f5362s = null;
        this.f5363t = null;
        this.f5344A = false;
    }

    public final void c(O o2, C c2) {
        int iB;
        PlaybackMetrics.Builder builder = this.f5354j;
        if (c2 == null || (iB = o2.b(c2.f1180a)) == -1) {
            return;
        }
        M m = this.f5350f;
        int i2 = 0;
        o2.f(iB, m, false);
        int i3 = m.f3970c;
        N n2 = this.f5349e;
        o2.n(i3, n2);
        C0141t c0141t = n2.f3979c.f4172b;
        if (c0141t != null) {
            int iD = w.D(c0141t.f4165a, c0141t.f4166b);
            if (iD == 0) {
                i2 = 3;
            } else if (iD != 1) {
                i2 = iD != 2 ? 1 : 4;
            } else {
                i2 = 5;
            }
        }
        builder.setStreamType(i2);
        if (n2.m != -9223372036854775807L && !n2.f3987k && !n2.f3985i && !n2.a()) {
            builder.setMediaDurationMillis(w.V(n2.m));
        }
        builder.setPlaybackType(n2.a() ? 2 : 1);
        this.f5344A = true;
    }

    public final void d(a aVar, String str) {
        C c2 = aVar.f5311d;
        if ((c2 == null || !c2.b()) && str.equals(this.f5353i)) {
            b();
        }
        this.f5351g.remove(str);
        this.f5352h.remove(str);
    }

    public final void e(int i2, long j2, C0136n c0136n, int i3) {
        int i4;
        TrackChangeEvent.Builder timeSinceCreatedMillis = s.e(i2).setTimeSinceCreatedMillis(j2 - this.f5348d);
        if (c0136n != null) {
            timeSinceCreatedMillis.setTrackState(1);
            if (i3 != 1) {
                i4 = 3;
                if (i3 != 2) {
                    i4 = i3 != 3 ? 1 : 4;
                }
            } else {
                i4 = 2;
            }
            timeSinceCreatedMillis.setTrackChangeReason(i4);
            String str = c0136n.m;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = c0136n.f4139n;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = c0136n.f4137k;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i5 = c0136n.f4136j;
            if (i5 != -1) {
                timeSinceCreatedMillis.setBitrate(i5);
            }
            int i6 = c0136n.f4146u;
            if (i6 != -1) {
                timeSinceCreatedMillis.setWidth(i6);
            }
            int i7 = c0136n.f4147v;
            if (i7 != -1) {
                timeSinceCreatedMillis.setHeight(i7);
            }
            int i8 = c0136n.f4116C;
            if (i8 != -1) {
                timeSinceCreatedMillis.setChannelCount(i8);
            }
            int i9 = c0136n.f4117D;
            if (i9 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i9);
            }
            String str4 = c0136n.f4130d;
            if (str4 != null) {
                int i10 = w.f4543a;
                String[] strArrSplit = str4.split("-", -1);
                Pair pairCreate = Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f2 = c0136n.f4148w;
            if (f2 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f2);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.f5344A = true;
        this.f5347c.reportTrackChangeEvent(timeSinceCreatedMillis.build());
    }
}
