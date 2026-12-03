package p001a1;

import C.d;
import android.R;
import android.content.Context;
import android.graphics.Matrix;
import android.os.Build;
import android.util.LongSparseArray;
import android.util.TypedValue;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import io.flutter.embedding.engine.renderer.j;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.PriorityQueue;

/* JADX INFO: renamed from: a1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0110a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Matrix f2572f = new Matrix();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f2573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f2574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f2576d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2577e;

    public C0110a(j jVar, boolean z2) {
        this.f2573a = jVar;
        if (d.f273n == null) {
            d.f273n = new d(16, (byte) 0);
        }
        this.f2574b = d.f273n;
        this.f2575c = z2;
    }

    public static int b(int i2) {
        if (i2 == 0) {
            return 4;
        }
        if (i2 != 1) {
            if (i2 == 5) {
                return 4;
            }
            if (i2 != 6) {
                if (i2 == 2) {
                    return 5;
                }
                if (i2 != 7) {
                    if (i2 == 3) {
                        return 0;
                    }
                    if (i2 != 8) {
                        return -1;
                    }
                }
                return 3;
            }
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a6, code lost:
    
        if (r11 == (-1)) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(MotionEvent motionEvent, int i2, int i3, int i4, Matrix matrix, ByteBuffer byteBuffer, Context context) {
        int i5;
        int i6;
        long j2;
        long buttonState;
        int i7;
        long jIncrementAndGet;
        double min;
        double max;
        MotionEvent motionEvent2;
        double d2;
        double d3;
        double scaledVerticalScrollFactor;
        C0110a c0110a;
        float fC;
        InputDevice.MotionRange motionRange;
        if (i3 != -1) {
            int i8 = 3;
            int pointerId = (motionEvent.getPointerId(i2) << 3) | (motionEvent.getToolType(i2) & 7);
            int toolType = motionEvent.getToolType(i2);
            if (toolType == 1) {
                i8 = 0;
            } else if (toolType == 2) {
                i8 = 2;
            } else if (toolType == 3) {
                i8 = 1;
            } else if (toolType != 4) {
                i8 = 5;
            }
            float[] fArr = {motionEvent.getX(i2), motionEvent.getY(i2)};
            matrix.mapPoints(fArr);
            HashMap map = this.f2576d;
            if (i8 == 1) {
                i5 = 0;
                j2 = 0;
                buttonState = motionEvent.getButtonState() & 31;
                if (buttonState == 0) {
                    i6 = 1;
                    if (motionEvent.getSource() == 8194 && i3 == 4) {
                        map.put(Integer.valueOf(pointerId), fArr);
                    }
                } else {
                    i6 = 1;
                }
            } else {
                i5 = 0;
                i6 = 1;
                j2 = 0;
                buttonState = i8 == 2 ? (motionEvent.getButtonState() >> 4) & 15 : 0L;
            }
            boolean zContainsKey = map.containsKey(Integer.valueOf(pointerId));
            if (!zContainsKey) {
                i7 = -1;
            } else if (i3 == 4) {
                i7 = 7;
            } else if (i3 == 5) {
                i7 = 8;
            } else {
                i7 = (i3 == 6 || i3 == 0) ? 9 : -1;
            }
            if (this.f2575c) {
                d dVar = this.f2574b;
                dVar.getClass();
                jIncrementAndGet = D.f2561b.incrementAndGet();
                ((LongSparseArray) dVar.f275k).put(jIncrementAndGet, MotionEvent.obtain(motionEvent));
                ((PriorityQueue) dVar.f276l).add(Long.valueOf(jIncrementAndGet));
            } else {
                jIncrementAndGet = j2;
            }
            int i9 = motionEvent.getActionMasked() == 8 ? i6 : i5;
            long eventTime = motionEvent.getEventTime() * 1000;
            byteBuffer.putLong(jIncrementAndGet);
            byteBuffer.putLong(eventTime);
            if (zContainsKey != 0) {
                byteBuffer.putLong(i7);
                byteBuffer.putLong(4L);
            } else {
                byteBuffer.putLong(i3);
                byteBuffer.putLong(i8);
            }
            byteBuffer.putLong(i9);
            byteBuffer.putLong(pointerId);
            byteBuffer.putLong(j2);
            if (zContainsKey != 0) {
                float[] fArr2 = (float[]) map.get(Integer.valueOf(pointerId));
                byteBuffer.putDouble(fArr2[i5]);
                byteBuffer.putDouble(fArr2[i6]);
            } else {
                byteBuffer.putDouble(fArr[i5]);
                byteBuffer.putDouble(fArr[i6]);
            }
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
            byteBuffer.putLong(buttonState);
            byteBuffer.putLong(0L);
            byteBuffer.putLong(0L);
            byteBuffer.putDouble(motionEvent.getPressure(i2));
            if (motionEvent.getDevice() == null || (motionRange = motionEvent.getDevice().getMotionRange(2)) == null) {
                min = 0.0d;
                max = 1.0d;
            } else {
                min = motionRange.getMin();
                max = motionRange.getMax();
            }
            byteBuffer.putDouble(min);
            byteBuffer.putDouble(max);
            if (i8 == 2) {
                motionEvent2 = motionEvent;
                byteBuffer.putDouble(motionEvent2.getAxisValue(24, i2));
                byteBuffer.putDouble(0.0d);
            } else {
                motionEvent2 = motionEvent;
                byteBuffer.putDouble(0.0d);
                byteBuffer.putDouble(0.0d);
            }
            byteBuffer.putDouble(motionEvent.getSize(i2));
            byteBuffer.putDouble(motionEvent.getToolMajor(i2));
            byteBuffer.putDouble(motionEvent.getToolMinor(i2));
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(motionEvent2.getAxisValue(8, i2));
            if (i8 == 2) {
                byteBuffer.putDouble(motionEvent2.getAxisValue(25, i2));
            } else {
                byteBuffer.putDouble(0.0d);
            }
            byteBuffer.putLong(i4);
            if (i9 == i6) {
                if (context != null) {
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 26) {
                        fC = ViewConfiguration.get(context).getScaledHorizontalScrollFactor();
                        c0110a = this;
                    } else {
                        c0110a = this;
                        fC = c0110a.c(context);
                    }
                    d3 = fC;
                    scaledVerticalScrollFactor = i10 >= 26 ? ViewConfiguration.get(context).getScaledVerticalScrollFactor() : c0110a.c(context);
                } else {
                    d3 = 48.0d;
                    scaledVerticalScrollFactor = 48.0d;
                }
                double d4 = d3 * ((double) (-motionEvent2.getAxisValue(10, i2)));
                double d5 = scaledVerticalScrollFactor * ((double) (-motionEvent2.getAxisValue(9, i2)));
                byteBuffer.putDouble(d4);
                byteBuffer.putDouble(d5);
            } else {
                byteBuffer.putDouble(0.0d);
                byteBuffer.putDouble(0.0d);
            }
            if (zContainsKey != 0) {
                float[] fArr3 = (float[]) map.get(Integer.valueOf(pointerId));
                byteBuffer.putDouble(fArr[i5] - fArr3[i5]);
                byteBuffer.putDouble(fArr[1] - fArr3[1]);
                d2 = 0.0d;
            } else {
                d2 = 0.0d;
                byteBuffer.putDouble(0.0d);
                byteBuffer.putDouble(0.0d);
            }
            byteBuffer.putDouble(d2);
            byteBuffer.putDouble(d2);
            byteBuffer.putDouble(1.0d);
            byteBuffer.putDouble(d2);
            byteBuffer.putLong(0L);
            if (zContainsKey && i7 == 9) {
                map.remove(Integer.valueOf(pointerId));
            }
        }
    }

    public final int c(Context context) {
        if (this.f2577e == 0) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                return 48;
            }
            this.f2577e = (int) typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f2577e;
    }

    public final void d(MotionEvent motionEvent, Matrix matrix) {
        int actionMasked = motionEvent.getActionMasked();
        int iB = b(motionEvent.getActionMasked());
        char c2 = 5;
        boolean z2 = actionMasked == 0 || actionMasked == 5;
        boolean z3 = !z2 && (actionMasked == 1 || actionMasked == 6);
        int toolType = motionEvent.getToolType(motionEvent.getActionIndex());
        if (toolType == 1) {
            c2 = 0;
        } else if (toolType == 2) {
            c2 = 2;
        } else if (toolType == 3) {
            c2 = 1;
        } else if (toolType == 4) {
            c2 = 3;
        }
        int i2 = (z3 && c2 == 0) ? 1 : 0;
        int pointerCount = motionEvent.getPointerCount();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect((pointerCount + i2) * 288);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        if (z2) {
            a(motionEvent, motionEvent.getActionIndex(), iB, 0, matrix, byteBufferAllocateDirect, null);
        } else if (z3) {
            for (int i3 = 0; i3 < pointerCount; i3++) {
                if (i3 != motionEvent.getActionIndex() && motionEvent.getToolType(i3) == 1) {
                    a(motionEvent, i3, 5, 1, matrix, byteBufferAllocateDirect, null);
                }
            }
            a(motionEvent, motionEvent.getActionIndex(), iB, 0, matrix, byteBufferAllocateDirect, null);
            if (i2 != 0) {
                a(motionEvent, motionEvent.getActionIndex(), 2, 0, matrix, byteBufferAllocateDirect, null);
            }
        } else {
            for (int i4 = 0; i4 < pointerCount; i4++) {
                a(motionEvent, i4, iB, (pointerCount << 8) | 2, matrix, byteBufferAllocateDirect, null);
            }
        }
        if (byteBufferAllocateDirect.position() % 288 != 0) {
            throw new AssertionError("Packet position is not on field boundary");
        }
        this.f2573a.f3055a.dispatchPointerDataPacket(byteBufferAllocateDirect, byteBufferAllocateDirect.position());
    }
}
