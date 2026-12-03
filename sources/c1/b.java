package c1;

import B.k;
import android.content.res.AssetManager;
import android.os.Trace;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b implements p031l1.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final FlutterJNI f2825j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AssetManager f2826k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f2827l;
    public final g m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final A.c f2828n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f2829o;

    public b(FlutterJNI flutterJNI, AssetManager assetManager, long j2) {
        this.f2829o = false;
        k kVar = new k(this, 23);
        this.f2825j = flutterJNI;
        this.f2826k = assetManager;
        this.f2827l = j2;
        g gVar = new g(flutterJNI);
        this.m = gVar;
        gVar.b("flutter/isolate", kVar);
        this.f2828n = new A.c(gVar, 28);
        if (flutterJNI.isAttached()) {
            this.f2829o = true;
        }
    }

    public final void a(a aVar, List list) {
        if (this.f2829o) {
            Log.w("DartExecutor", "Attempted to run a DartExecutor that is already running.");
            return;
        }
        t1.a.b("DartExecutor#executeDartEntrypoint");
        try {
            Objects.toString(aVar);
            this.f2825j.runBundleAndSnapshotFromLibrary(aVar.f2822a, aVar.f2824c, aVar.f2823b, this.f2826k, list, this.f2827l);
            this.f2829o = true;
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // p031l1.f
    public final void e(String str, p031l1.d dVar) {
        this.f2828n.e(str, dVar);
    }

    @Override // p031l1.f
    public final void g(String str, ByteBuffer byteBuffer, p031l1.e eVar) {
        this.f2828n.g(str, byteBuffer, eVar);
    }

    @Override // p031l1.f
    public final void j(String str, ByteBuffer byteBuffer) {
        this.f2828n.j(str, byteBuffer);
    }
}
