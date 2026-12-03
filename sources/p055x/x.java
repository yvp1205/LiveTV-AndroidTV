package p055x;

import R.y;
import android.os.Handler;
import p044r.k;
import p057y.h;
import p059z.j;

/* JADX INFO: loaded from: classes.dex */
public final class x implements h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f5631j;

    public /* synthetic */ x(Object obj) {
        this.f5631j = obj;
    }

    @Override // p057y.h
    public long a(long j2, long j3) {
        return 0L;
    }

    @Override // p057y.h
    public long b(long j2) {
        return 0L;
    }

    public void c(Exception exc) {
        k.l("MediaCodecAudioRenderer", "Audio sink error", exc);
        y yVar = ((y) this.f5631j).f5633M0;
        Handler handler = yVar.f2117a;
        if (handler != null) {
            handler.post(new g(yVar, exc, 4));
        }
    }

    @Override // p057y.h
    public long i(long j2, long j3) {
        return 0L;
    }

    @Override // p057y.h
    public long m(long j2, long j3) {
        return -9223372036854775807L;
    }

    @Override // p057y.h
    public j n(long j2) {
        return (j) this.f5631j;
    }

    @Override // p057y.h
    public boolean r() {
        return true;
    }

    @Override // p057y.h
    public long u() {
        return 0L;
    }

    @Override // p057y.h
    public long w(long j2) {
        return 1L;
    }

    @Override // p057y.h
    public long y(long j2, long j3) {
        return 1L;
    }

    @Override // p057y.h
    public long f(long j2, long j3) {
        return j3;
    }
}
