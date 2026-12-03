package p018g1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import java.util.Iterator;
import p001a1.AbstractActivityC0114e;
import p001a1.C0110a;

/* JADX INFO: loaded from: classes.dex */
public final class b extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FlutterMutatorsStack f2946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0110a f2950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f2951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f2952g;

    public b(AbstractActivityC0114e abstractActivityC0114e, float f2, C0110a c0110a) {
        super(abstractActivityC0114e, null);
        this.f2947b = f2;
        this.f2950e = c0110a;
        this.f2951f = new Paint();
    }

    private Matrix getPlatformViewMatrix() {
        Matrix matrix = new Matrix(this.f2946a.getFinalMatrix());
        float f2 = this.f2947b;
        matrix.preScale(1.0f / f2, 1.0f / f2);
        matrix.postTranslate(-this.f2948c, -this.f2949d);
        return matrix;
    }

    public final void a() {
        a aVar;
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive() || (aVar = this.f2952g) == null) {
            return;
        }
        this.f2952g = null;
        viewTreeObserver.removeOnGlobalFocusChangeListener(aVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.concat(getPlatformViewMatrix());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.save();
        Iterator<Path> it = this.f2946a.getFinalClippingPaths().iterator();
        while (it.hasNext()) {
            Path path = new Path(it.next());
            path.offset(-this.f2948c, -this.f2949d);
            canvas.clipPath(path);
        }
        int finalOpacity = (int) (this.f2946a.getFinalOpacity() * 255.0f);
        Paint paint = this.f2951f;
        if (paint.getAlpha() != finalOpacity) {
            paint.setAlpha((int) (this.f2946a.getFinalOpacity() * 255.0f));
            setLayerType(2, paint);
        }
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C0110a c0110a = this.f2950e;
        if (c0110a == null) {
            return super.onTouchEvent(motionEvent);
        }
        Matrix matrix = new Matrix();
        matrix.postTranslate(getLeft(), getTop());
        c0110a.d(motionEvent, matrix);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getImportantForAccessibility() != 4) {
            return super.requestSendAccessibilityEvent(view, accessibilityEvent);
        }
        return false;
    }

    public void setOnDescendantFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        a();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive() && this.f2952g == null) {
            a aVar = new a(onFocusChangeListener, this);
            this.f2952g = aVar;
            viewTreeObserver.addOnGlobalFocusChangeListener(aVar);
        }
    }
}
