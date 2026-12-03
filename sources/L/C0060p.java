package L;

import androidx.media3.exoplayer.dash.DashMediaSource$Factory;
import androidx.media3.exoplayer.hls.HlsMediaSource$Factory;
import androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory;
import androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory;
import java.util.HashMap;

/* JADX INFO: renamed from: L.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0060p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T.m f1417a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p031l1.n f1420d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p028k1.c f1422f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f1418b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f1419c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1421e = true;

    public C0060p(T.m mVar, p028k1.c cVar) {
        this.f1417a = mVar;
        this.f1422f = cVar;
    }

    public final R0.h a(int i2) {
        R0.h hVar;
        R0.h c0059o;
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = this.f1418b;
        R0.h hVar2 = (R0.h) map.get(numValueOf);
        if (hVar2 != null) {
            return hVar2;
        }
        final p031l1.n nVar = this.f1420d;
        nVar.getClass();
        if (i2 == 0) {
            final Class clsAsSubclass = DashMediaSource$Factory.class.asSubclass(B.class);
            final int i3 = 0;
            hVar = new R0.h() { // from class: L.n
                @Override // R0.h
                public final Object get() {
                    switch (i3) {
                        case 0:
                            return C0061q.d((Class) clsAsSubclass, nVar);
                        case 1:
                            return C0061q.d((Class) clsAsSubclass, nVar);
                        case 2:
                            return C0061q.d((Class) clsAsSubclass, nVar);
                        default:
                            return new V(nVar, ((C0060p) clsAsSubclass).f1417a);
                    }
                }
            };
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    final Class clsAsSubclass2 = HlsMediaSource$Factory.class.asSubclass(B.class);
                    final int i4 = 2;
                    hVar = new R0.h() { // from class: L.n
                        @Override // R0.h
                        public final Object get() {
                            switch (i4) {
                                case 0:
                                    return C0061q.d((Class) clsAsSubclass2, nVar);
                                case 1:
                                    return C0061q.d((Class) clsAsSubclass2, nVar);
                                case 2:
                                    return C0061q.d((Class) clsAsSubclass2, nVar);
                                default:
                                    return new V(nVar, ((C0060p) clsAsSubclass2).f1417a);
                            }
                        }
                    };
                } else if (i2 == 3) {
                    c0059o = new C0059o(RtspMediaSource$Factory.class.asSubclass(B.class), 0);
                } else {
                    if (i2 != 4) {
                        throw new IllegalArgumentException(B.z.h("Unrecognized contentType: ", i2));
                    }
                    final int i5 = 3;
                    c0059o = new R0.h() { // from class: L.n
                        @Override // R0.h
                        public final Object get() {
                            switch (i5) {
                                case 0:
                                    return C0061q.d((Class) this, nVar);
                                case 1:
                                    return C0061q.d((Class) this, nVar);
                                case 2:
                                    return C0061q.d((Class) this, nVar);
                                default:
                                    return new V(nVar, ((C0060p) this).f1417a);
                            }
                        }
                    };
                }
                map.put(Integer.valueOf(i2), c0059o);
                return c0059o;
            }
            final Class clsAsSubclass3 = SsMediaSource$Factory.class.asSubclass(B.class);
            final int i6 = 1;
            hVar = new R0.h() { // from class: L.n
                @Override // R0.h
                public final Object get() {
                    switch (i6) {
                        case 0:
                            return C0061q.d((Class) clsAsSubclass3, nVar);
                        case 1:
                            return C0061q.d((Class) clsAsSubclass3, nVar);
                        case 2:
                            return C0061q.d((Class) clsAsSubclass3, nVar);
                        default:
                            return new V(nVar, ((C0060p) clsAsSubclass3).f1417a);
                    }
                }
            };
        }
        c0059o = hVar;
        map.put(Integer.valueOf(i2), c0059o);
        return c0059o;
    }
}
