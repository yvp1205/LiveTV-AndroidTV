package s1;

import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.flutter.view.z;
import p043q1.o;
import p052v.InterfaceC0164p;

/* JADX INFO: loaded from: classes.dex */
public final class b extends o implements z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4770e;

    @Override // p043q1.o
    public final p043q1.a a(InterfaceC0164p interfaceC0164p, TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducer) {
        if (textureRegistry$SurfaceProducer == null) {
            throw new IllegalArgumentException("surfaceProducer cannot be null to create an ExoPlayerEventListener for TextureVideoPlayer.");
        }
        boolean zHandlesCropAndRotation = textureRegistry$SurfaceProducer.handlesCropAndRotation();
        a aVar = new a(interfaceC0164p, this.f4476a);
        aVar.f4769e = zHandlesCropAndRotation;
        return aVar;
    }

    @Override // p043q1.o
    public final void b() {
        super.b();
        this.f4477b.release();
    }
}
