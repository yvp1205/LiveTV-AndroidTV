package p031l1;

import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class s implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f3670a;

    static {
        r rVar = r.f3667a;
        f3670a = new s();
    }

    @Override // p031l1.p
    public final ByteBuffer a(Object obj) throws IOException {
        q qVar = new q();
        qVar.write(0);
        r.f3667a.k(qVar, obj);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(qVar.size());
        byteBufferAllocateDirect.put(qVar.a(), 0, qVar.size());
        return byteBufferAllocateDirect;
    }

    @Override // p031l1.p
    public final ByteBuffer b(String str, String str2) throws IOException {
        q qVar = new q();
        qVar.write(1);
        r rVar = r.f3667a;
        rVar.k(qVar, "error");
        rVar.k(qVar, str);
        rVar.k(qVar, null);
        rVar.k(qVar, str2);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(qVar.size());
        byteBufferAllocateDirect.put(qVar.a(), 0, qVar.size());
        return byteBufferAllocateDirect;
    }

    @Override // p031l1.p
    public final ByteBuffer c(String str, String str2, Object obj) throws IOException {
        q qVar = new q();
        qVar.write(1);
        r rVar = r.f3667a;
        rVar.k(qVar, str);
        rVar.k(qVar, str2);
        if (obj instanceof Throwable) {
            rVar.k(qVar, Log.getStackTraceString((Throwable) obj));
        } else {
            rVar.k(qVar, obj);
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(qVar.size());
        byteBufferAllocateDirect.put(qVar.a(), 0, qVar.size());
        return byteBufferAllocateDirect;
    }

    @Override // p031l1.p
    public final ByteBuffer d(n nVar) {
        q qVar = new q();
        r rVar = r.f3667a;
        rVar.k(qVar, (String) nVar.f3665j);
        rVar.k(qVar, nVar.f3666k);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(qVar.size());
        byteBufferAllocateDirect.put(qVar.a(), 0, qVar.size());
        return byteBufferAllocateDirect;
    }

    @Override // p031l1.p
    public final n e(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.nativeOrder());
        r rVar = r.f3667a;
        Object objE = rVar.e(byteBuffer);
        Object objE2 = rVar.e(byteBuffer);
        if (!(objE instanceof String) || byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Method call corrupted");
        }
        return new n(objE2, (String) objE);
    }

    @Override // p031l1.p
    public final Object f(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.nativeOrder());
        byte b2 = byteBuffer.get();
        if (b2 != 0) {
            if (b2 == 1) {
            }
            throw new IllegalArgumentException("Envelope corrupted");
        }
        Object objE = r.f3667a.e(byteBuffer);
        if (!byteBuffer.hasRemaining()) {
            return objE;
        }
        r rVar = r.f3667a;
        Object objE2 = rVar.e(byteBuffer);
        Object objE3 = rVar.e(byteBuffer);
        Object objE4 = rVar.e(byteBuffer);
        if ((objE2 instanceof String) && ((objE3 == null || (objE3 instanceof String)) && !byteBuffer.hasRemaining())) {
            throw new j((String) objE2, (String) objE3, objE4);
        }
        throw new IllegalArgumentException("Envelope corrupted");
    }
}
