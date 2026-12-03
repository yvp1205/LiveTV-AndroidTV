package p031l1;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class r implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f3667a = new r();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f3668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f3669c;

    static {
        f3668b = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN;
        f3669c = Charset.forName("UTF8");
    }

    public static void c(int i2, ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position() % i2;
        if (iPosition != 0) {
            byteBuffer.position((byteBuffer.position() + i2) - iPosition);
        }
    }

    public static int d(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Message corrupted");
        }
        int i2 = byteBuffer.get() & 255;
        if (i2 < 254) {
            return i2;
        }
        return i2 == 254 ? byteBuffer.getChar() : byteBuffer.getInt();
    }

    public static void g(q qVar, int i2) {
        int size = qVar.size() % i2;
        if (size != 0) {
            for (int i3 = 0; i3 < i2 - size; i3++) {
                qVar.write(0);
            }
        }
    }

    public static void h(q qVar, int i2) {
        if (f3668b) {
            qVar.write(i2);
            qVar.write(i2 >>> 8);
            qVar.write(i2 >>> 16);
            qVar.write(i2 >>> 24);
            return;
        }
        qVar.write(i2 >>> 24);
        qVar.write(i2 >>> 16);
        qVar.write(i2 >>> 8);
        qVar.write(i2);
    }

    public static void i(q qVar, long j2) {
        if (f3668b) {
            qVar.write((byte) j2);
            qVar.write((byte) (j2 >>> 8));
            qVar.write((byte) (j2 >>> 16));
            qVar.write((byte) (j2 >>> 24));
            qVar.write((byte) (j2 >>> 32));
            qVar.write((byte) (j2 >>> 40));
            qVar.write((byte) (j2 >>> 48));
            qVar.write((byte) (j2 >>> 56));
            return;
        }
        qVar.write((byte) (j2 >>> 56));
        qVar.write((byte) (j2 >>> 48));
        qVar.write((byte) (j2 >>> 40));
        qVar.write((byte) (j2 >>> 32));
        qVar.write((byte) (j2 >>> 24));
        qVar.write((byte) (j2 >>> 16));
        qVar.write((byte) (j2 >>> 8));
        qVar.write((byte) j2);
    }

    public static void j(q qVar, int i2) {
        if (i2 < 254) {
            qVar.write(i2);
            return;
        }
        if (i2 > 65535) {
            qVar.write(255);
            h(qVar, i2);
            return;
        }
        qVar.write(254);
        if (f3668b) {
            qVar.write(i2);
            qVar.write(i2 >>> 8);
        } else {
            qVar.write(i2 >>> 8);
            qVar.write(i2);
        }
    }

    @Override // p031l1.m
    public final ByteBuffer a(Object obj) {
        if (obj == null) {
            return null;
        }
        q qVar = new q();
        k(qVar, obj);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(qVar.size());
        byteBufferAllocateDirect.put(qVar.a(), 0, qVar.size());
        return byteBufferAllocateDirect;
    }

    @Override // p031l1.m
    public final Object b(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        byteBuffer.order(ByteOrder.nativeOrder());
        Object objE = e(byteBuffer);
        if (byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Message corrupted");
        }
        return objE;
    }

    public final Object e(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            return f(byteBuffer.get(), byteBuffer);
        }
        throw new IllegalArgumentException("Message corrupted");
    }

    public Object f(byte b2, ByteBuffer byteBuffer) {
        Charset charset = f3669c;
        int i2 = 0;
        switch (b2) {
            case 0:
                return null;
            case 1:
                return Boolean.TRUE;
            case 2:
                return Boolean.FALSE;
            case 3:
                return Integer.valueOf(byteBuffer.getInt());
            case 4:
                return Long.valueOf(byteBuffer.getLong());
            case 5:
                byte[] bArr = new byte[d(byteBuffer)];
                byteBuffer.get(bArr);
                return new BigInteger(new String(bArr, charset), 16);
            case 6:
                c(8, byteBuffer);
                return Double.valueOf(byteBuffer.getDouble());
            case 7:
                byte[] bArr2 = new byte[d(byteBuffer)];
                byteBuffer.get(bArr2);
                return new String(bArr2, charset);
            case 8:
                byte[] bArr3 = new byte[d(byteBuffer)];
                byteBuffer.get(bArr3);
                return bArr3;
            case 9:
                int iD = d(byteBuffer);
                int[] iArr = new int[iD];
                c(4, byteBuffer);
                byteBuffer.asIntBuffer().get(iArr);
                byteBuffer.position((iD * 4) + byteBuffer.position());
                return iArr;
            case 10:
                int iD2 = d(byteBuffer);
                long[] jArr = new long[iD2];
                c(8, byteBuffer);
                byteBuffer.asLongBuffer().get(jArr);
                byteBuffer.position((iD2 * 8) + byteBuffer.position());
                return jArr;
            case 11:
                int iD3 = d(byteBuffer);
                double[] dArr = new double[iD3];
                c(8, byteBuffer);
                byteBuffer.asDoubleBuffer().get(dArr);
                byteBuffer.position((iD3 * 8) + byteBuffer.position());
                return dArr;
            case 12:
                int iD4 = d(byteBuffer);
                ArrayList arrayList = new ArrayList(iD4);
                while (i2 < iD4) {
                    arrayList.add(e(byteBuffer));
                    i2++;
                }
                return arrayList;
            case 13:
                int iD5 = d(byteBuffer);
                HashMap map = new HashMap();
                while (i2 < iD5) {
                    map.put(e(byteBuffer), e(byteBuffer));
                    i2++;
                }
                return map;
            case 14:
                int iD6 = d(byteBuffer);
                float[] fArr = new float[iD6];
                c(4, byteBuffer);
                byteBuffer.asFloatBuffer().get(fArr);
                byteBuffer.position((iD6 * 4) + byteBuffer.position());
                return fArr;
            default:
                throw new IllegalArgumentException("Message corrupted");
        }
    }

    public void k(q qVar, Object obj) {
        int i2 = 0;
        if (obj == null || obj.equals(null)) {
            qVar.write(0);
            return;
        }
        if (obj instanceof Boolean) {
            qVar.write(((Boolean) obj).booleanValue() ? 1 : 2);
            return;
        }
        boolean z2 = obj instanceof Number;
        Charset charset = f3669c;
        if (z2) {
            if ((obj instanceof Integer) || (obj instanceof Short) || (obj instanceof Byte)) {
                qVar.write(3);
                h(qVar, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof Long) {
                qVar.write(4);
                i(qVar, ((Long) obj).longValue());
                return;
            }
            if ((obj instanceof Float) || (obj instanceof Double)) {
                qVar.write(6);
                g(qVar, 8);
                i(qVar, Double.doubleToLongBits(((Number) obj).doubleValue()));
                return;
            } else {
                if (!(obj instanceof BigInteger)) {
                    throw new IllegalArgumentException("Unsupported Number type: " + obj.getClass());
                }
                qVar.write(5);
                byte[] bytes = ((BigInteger) obj).toString(16).getBytes(charset);
                j(qVar, bytes.length);
                qVar.write(bytes, 0, bytes.length);
                return;
            }
        }
        if (obj instanceof CharSequence) {
            qVar.write(7);
            byte[] bytes2 = obj.toString().getBytes(charset);
            j(qVar, bytes2.length);
            qVar.write(bytes2, 0, bytes2.length);
            return;
        }
        if (obj instanceof byte[]) {
            qVar.write(8);
            byte[] bArr = (byte[]) obj;
            j(qVar, bArr.length);
            qVar.write(bArr, 0, bArr.length);
            return;
        }
        if (obj instanceof int[]) {
            qVar.write(9);
            int[] iArr = (int[]) obj;
            j(qVar, iArr.length);
            g(qVar, 4);
            int length = iArr.length;
            while (i2 < length) {
                h(qVar, iArr[i2]);
                i2++;
            }
            return;
        }
        if (obj instanceof long[]) {
            qVar.write(10);
            long[] jArr = (long[]) obj;
            j(qVar, jArr.length);
            g(qVar, 8);
            int length2 = jArr.length;
            while (i2 < length2) {
                i(qVar, jArr[i2]);
                i2++;
            }
            return;
        }
        if (obj instanceof double[]) {
            qVar.write(11);
            double[] dArr = (double[]) obj;
            j(qVar, dArr.length);
            g(qVar, 8);
            int length3 = dArr.length;
            while (i2 < length3) {
                i(qVar, Double.doubleToLongBits(dArr[i2]));
                i2++;
            }
            return;
        }
        if (obj instanceof List) {
            qVar.write(12);
            List list = (List) obj;
            j(qVar, list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                k(qVar, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            qVar.write(13);
            Map map = (Map) obj;
            j(qVar, map.size());
            for (Map.Entry entry : map.entrySet()) {
                k(qVar, entry.getKey());
                k(qVar, entry.getValue());
            }
            return;
        }
        if (!(obj instanceof float[])) {
            throw new IllegalArgumentException("Unsupported value: '" + obj + "' of type '" + obj.getClass() + "'");
        }
        qVar.write(14);
        float[] fArr = (float[]) obj;
        j(qVar, fArr.length);
        g(qVar, 4);
        int length4 = fArr.length;
        while (i2 < length4) {
            h(qVar, Float.floatToIntBits(fArr[i2]));
            i2++;
        }
    }
}
