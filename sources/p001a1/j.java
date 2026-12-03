package p001a1;

import C0.c;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import io.flutter.embedding.engine.renderer.m;
import java.nio.ByteBuffer;
import java.util.Locale;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public class j extends View implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ImageReader f2601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Image f2602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bitmap f2603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.j f2604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2607g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, int i2, int i3, int i4) {
        super(context, null);
        ImageReader imageReaderF = f(i2, i3);
        this.f2605e = false;
        this.f2607g = false;
        this.f2601a = imageReaderF;
        this.f2606f = i4;
        setAlpha(0.0f);
        this.f2605e = a.I(getContext());
    }

    public static ImageReader f(int i2, int i3) {
        if (i2 <= 0) {
            Locale locale = Locale.US;
            Log.w("FlutterImageView", "ImageReader width must be greater than 0, but given width=" + i2 + ", set width=1");
            i2 = 1;
        }
        if (i3 <= 0) {
            Locale locale2 = Locale.US;
            Log.w("FlutterImageView", "ImageReader height must be greater than 0, but given height=" + i3 + ", set height=1");
            i3 = 1;
        }
        return Build.VERSION.SDK_INT >= 29 ? ImageReader.newInstance(i2, i3, 1, 3, 768L) : ImageReader.newInstance(i2, i3, 1, 3);
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void a() {
        if (this.f2607g) {
            setAlpha(0.0f);
            e();
            this.f2603c = null;
            Image image = this.f2602b;
            if (image != null) {
                image.close();
                this.f2602b = null;
            }
            invalidate();
            this.f2607g = false;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void c(io.flutter.embedding.engine.renderer.j jVar) {
        if (c.a(this.f2606f) == 0) {
            Surface surface = this.f2601a.getSurface();
            jVar.f3057c = surface;
            jVar.f3055a.onSurfaceWindowChanged(surface);
        }
        setAlpha(1.0f);
        this.f2604d = jVar;
        this.f2607g = true;
    }

    public final boolean e() {
        if (!this.f2607g) {
            return false;
        }
        Image imageAcquireLatestImage = this.f2601a.acquireLatestImage();
        if (imageAcquireLatestImage != null) {
            Image image = this.f2602b;
            if (image != null) {
                image.close();
                this.f2602b = null;
            }
            this.f2602b = imageAcquireLatestImage;
            invalidate();
        }
        return imageAcquireLatestImage != null;
    }

    public final void g(int i2, int i3) {
        if (this.f2604d == null) {
            return;
        }
        if (i2 == this.f2601a.getWidth() && i3 == this.f2601a.getHeight()) {
            return;
        }
        Image image = this.f2602b;
        if (image != null) {
            image.close();
            this.f2602b = null;
        }
        this.f2601a.close();
        this.f2601a = f(i2, i3);
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public io.flutter.embedding.engine.renderer.j getAttachedRenderer() {
        return this.f2604d;
    }

    public ImageReader getImageReader() {
        return this.f2601a;
    }

    public Surface getSurface() {
        return this.f2601a.getSurface();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Image image = this.f2602b;
        if (image != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                HardwareBuffer hardwareBuffer = image.getHardwareBuffer();
                ColorSpace.Named unused = ColorSpace.Named.SRGB;
                this.f2603c = Bitmap.wrapHardwareBuffer(hardwareBuffer, ColorSpace.get(ColorSpace.Named.SRGB));
                hardwareBuffer.close();
            } else {
                Image.Plane[] planes = image.getPlanes();
                if (planes.length == 1) {
                    Image.Plane plane = planes[0];
                    int rowStride = plane.getRowStride() / plane.getPixelStride();
                    int height = this.f2602b.getHeight();
                    Bitmap bitmap = this.f2603c;
                    if (bitmap == null || bitmap.getWidth() != rowStride || this.f2603c.getHeight() != height) {
                        this.f2603c = Bitmap.createBitmap(rowStride, height, Bitmap.Config.ARGB_8888);
                    }
                    ByteBuffer buffer = plane.getBuffer();
                    buffer.rewind();
                    this.f2603c.copyPixelsFromBuffer(buffer);
                }
            }
        }
        Bitmap bitmap2 = this.f2603c;
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        if (!this.f2605e) {
            super.onMeasure(i2, i3);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        setMeasuredDimension(Math.max(View.MeasureSpec.getSize(i2), mode == 0 ? 1 : 0), Math.max(View.MeasureSpec.getSize(i3), View.MeasureSpec.getMode(i3) == 0 ? 1 : 0));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        if (!(i2 == this.f2601a.getWidth() && i3 == this.f2601a.getHeight()) && this.f2606f == 1 && this.f2607g) {
            g(i2, i3);
            io.flutter.embedding.engine.renderer.j jVar = this.f2604d;
            Surface surface = this.f2601a.getSurface();
            jVar.f3057c = surface;
            jVar.f3055a.onSurfaceWindowChanged(surface);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void b() {
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void d() {
    }
}
