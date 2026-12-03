package io.flutter.embedding.engine;

import C.p;
import L.T;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.MediaExtractor;
import android.os.Build;
import android.os.LocaleList;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import c1.h;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import io.flutter.embedding.engine.renderer.SurfaceTextureWrapper;
import io.flutter.plugin.platform.C0117a;
import io.flutter.plugin.platform.C0120d;
import io.flutter.plugin.platform.o;
import io.flutter.plugin.platform.q;
import io.flutter.plugin.platform.r;
import io.flutter.view.A;
import io.flutter.view.B;
import io.flutter.view.FlutterCallbackInformation;
import io.flutter.view.TextureRegistry$ImageConsumer;
import io.flutter.view.c;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import p001a1.AbstractActivityC0114e;
import p004b1.b;
import p004b1.j;
import p004b1.k;
import p004b1.l;
import p009d1.a;
import p012e1.d;
import p012e1.e;
import p028k1.m;
import p028k1.n;
import p034n.g;

/* JADX INFO: loaded from: classes.dex */
public class FlutterJNI {
    private static final String TAG = "FlutterJNI";
    private static l asyncWaitForVsyncDelegate = null;
    private static float displayDensity = -1.0f;
    private static float displayHeight = -1.0f;
    private static float displayWidth = -1.0f;
    private static boolean initCalled = false;
    private static boolean loadLibraryCalled = false;
    private static boolean prefetchDefaultFontManagerCalled = false;
    private static float refreshRateFPS = 60.0f;
    private static String vmServiceUri;
    private k accessibilityDelegate;
    private a deferredComponentManager;
    private p033m1.a localizationPlugin;
    private Long nativeShellHolderId;
    private h platformMessageHandler;
    private r platformViewsController;
    private q platformViewsController2;
    private n settingsChannel;
    private ReentrantReadWriteLock shellHolderLock = new ReentrantReadWriteLock();
    private final Set<b> engineLifecycleListeners = new CopyOnWriteArraySet();
    private final Set<io.flutter.embedding.engine.renderer.k> flutterUiDisplayListeners = new CopyOnWriteArraySet();
    private final Set<io.flutter.embedding.engine.renderer.l> flutterUiResizeListeners = new CopyOnWriteArraySet();
    private final Looper mainLooper = Looper.getMainLooper();

    private static void asyncWaitForVsync(long j2) {
        l lVar = asyncWaitForVsyncDelegate;
        if (lVar == null) {
            throw new IllegalStateException("An AsyncWaitForVsyncDelegate must be registered with FlutterJNI before asyncWaitForVsync() is invoked.");
        }
        c cVar = (c) lVar;
        cVar.getClass();
        Choreographer choreographer = Choreographer.getInstance();
        B b2 = (B) cVar.f3243a;
        A a2 = b2.f3240c;
        if (a2 != null) {
            a2.f3234j = j2;
            b2.f3240c = null;
        } else {
            a2 = new A(b2, j2);
        }
        choreographer.postFrameCallback(a2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public static Bitmap decodeImage(ByteBuffer byteBuffer, long j2) {
        p012e1.c cVar;
        p012e1.b bVar = 0;
        bVar = 0;
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        j jVar = new j(j2);
        T.A a2 = new T.A();
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.get(bArr);
        byteBuffer.rewind();
        int iE = 1;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, iRemaining, options);
            a2.f2261d = options.outMimeType;
            a2.f2263f = options.outHeight;
            a2.f2264g = options.outWidth;
        } catch (Exception e2) {
            Log.e("BitmapMetadataReader", "Failed to decode image for mime type", e2);
        }
        if ("image/heif".equals((String) a2.f2261d)) {
            try {
                e eVar = new e(bArr);
                MediaExtractor mediaExtractor = new MediaExtractor();
                mediaExtractor.setDataSource(eVar);
                d.y(a2, mediaExtractor);
            } catch (Exception e3) {
                Log.e("MediaMetadataReader", "Failed to decode HEIF image using MediaExtractor", e3);
            }
            nativeImageHeaderCallback(jVar.f2817a, a2.f2258a, a2.f2259b);
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    g gVar = new g(byteArrayInputStream);
                    p034n.c cVarC = gVar.c("Orientation");
                    if (cVarC != null) {
                        try {
                            iE = cVarC.e(gVar.f3769e);
                        } catch (NumberFormatException unused) {
                        }
                    }
                    a2.f2262e = iE;
                    byteArrayInputStream.close();
                } catch (Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e4) {
                Log.e("ExifMetadataReader", "Failed to read EXIF metadata", e4);
            }
        }
        if ("image/heif".equals((String) a2.f2261d)) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 == 36) {
                cVar = new p012e1.c(bVar, 0);
            } else if (i2 < 36) {
                cVar = new p012e1.c(bVar, 1);
            }
            bVar = cVar;
        }
        if (bVar == 0) {
            bVar = new p012e1.b(jVar, 0);
        }
        return bVar.k(byteBuffer, a2);
    }

    private void ensureAttachedToNative() {
        if (this.nativeShellHolderId == null) {
            throw new RuntimeException("Cannot execute operation because FlutterJNI is not attached to native.");
        }
    }

    private void ensureNotAttachedToNative() {
        if (this.nativeShellHolderId != null) {
            throw new RuntimeException("Cannot execute operation because FlutterJNI is attached to native.");
        }
    }

    private void ensureRunningOnMainThread() {
        if (Looper.myLooper() == this.mainLooper) {
            return;
        }
        throw new RuntimeException("Methods marked with @UiThread must be executed on the main thread. Current thread: " + Thread.currentThread().getName());
    }

    public static String getVMServiceUri() {
        return vmServiceUri;
    }

    private void handlePlatformMessageResponse(int i2, ByteBuffer byteBuffer) {
        p031l1.e eVar;
        h hVar = this.platformMessageHandler;
        if (hVar == null || (eVar = (p031l1.e) ((c1.g) hVar).f2847o.remove(Integer.valueOf(i2))) == null) {
            return;
        }
        try {
            eVar.a(byteBuffer);
            if (byteBuffer == null || !byteBuffer.isDirect()) {
                return;
            }
            byteBuffer.limit(0);
        } catch (Error e2) {
            Thread threadCurrentThread = Thread.currentThread();
            if (threadCurrentThread.getUncaughtExceptionHandler() == null) {
                throw e2;
            }
            threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, e2);
        } catch (Exception e3) {
            Log.e("DartMessenger", "Uncaught exception in binary message reply handler", e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$loadLibrary$0(String str) {
    }

    private native long nativeAttach(FlutterJNI flutterJNI);

    private native void nativeCleanupMessageData(long j2);

    private native void nativeDeferredComponentInstallFailure(int i2, String str, boolean z2);

    private native void nativeDestroy(long j2);

    private native void nativeDispatchEmptyPlatformMessage(long j2, String str, int i2);

    private native void nativeDispatchPlatformMessage(long j2, String str, ByteBuffer byteBuffer, int i2, int i3);

    private native void nativeDispatchPointerDataPacket(long j2, ByteBuffer byteBuffer, int i2);

    private native void nativeDispatchSemanticsAction(long j2, int i2, int i3, ByteBuffer byteBuffer, int i4);

    private native boolean nativeFlutterTextUtilsIsEmoji(int i2);

    private native boolean nativeFlutterTextUtilsIsEmojiModifier(int i2);

    private native boolean nativeFlutterTextUtilsIsEmojiModifierBase(int i2);

    private native boolean nativeFlutterTextUtilsIsRegionalIndicator(int i2);

    private native boolean nativeFlutterTextUtilsIsVariationSelector(int i2);

    private native Bitmap nativeGetBitmap(long j2);

    private native boolean nativeGetIsSoftwareRenderingEnabled();

    public static native void nativeImageHeaderCallback(long j2, int i2, int i3);

    private static native void nativeInit(Context context, String[] strArr, String str, String str2, String str3, long j2, int i2);

    private native void nativeInvokePlatformMessageEmptyResponseCallback(long j2, int i2);

    private native void nativeInvokePlatformMessageResponseCallback(long j2, int i2, ByteBuffer byteBuffer, int i3);

    private native boolean nativeIsSurfaceControlEnabled(long j2);

    private native void nativeLoadDartDeferredLibrary(long j2, int i2, String[] strArr);

    @Deprecated
    public static native FlutterCallbackInformation nativeLookupCallbackInformation(long j2);

    private native void nativeMarkTextureFrameAvailable(long j2, long j3);

    private native void nativeNotifyLowMemoryWarning(long j2);

    private native void nativeOnVsync(long j2, long j3, long j4);

    private static native void nativePrefetchDefaultFontManager();

    private native void nativeRegisterImageTexture(long j2, long j3, WeakReference<TextureRegistry$ImageConsumer> weakReference, boolean z2);

    private native void nativeRegisterTexture(long j2, long j3, WeakReference<SurfaceTextureWrapper> weakReference);

    private native void nativeRunBundleAndSnapshotFromLibrary(long j2, String str, String str2, String str3, AssetManager assetManager, List<String> list, long j3);

    private native void nativeScheduleFrame(long j2);

    private native void nativeSetAccessibilityFeatures(long j2, int i2);

    private native void nativeSetSemanticsEnabled(long j2, boolean z2);

    private native void nativeSetViewportMetrics(long j2, float f2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int[] iArr, int[] iArr2, int[] iArr3, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24);

    private native FlutterJNI nativeSpawn(long j2, String str, String str2, String str3, List<String> list, long j3);

    private native void nativeSurfaceChanged(long j2, int i2, int i3);

    private native void nativeSurfaceCreated(long j2, Surface surface);

    private native void nativeSurfaceDestroyed(long j2);

    private native void nativeSurfaceWindowChanged(long j2, Surface surface);

    private native void nativeUnregisterTexture(long j2, long j3);

    private native void nativeUpdateDisplayMetrics(long j2);

    private native void nativeUpdateJavaAssetManager(long j2, AssetManager assetManager, String str);

    private native void nativeUpdateRefreshRate(float f2);

    private void onPreEngineRestart() {
        Iterator<b> it = this.engineLifecycleListeners.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    private void setApplicationLocale(String str) {
        ensureRunningOnMainThread();
        k kVar = this.accessibilityDelegate;
        if (kVar != null) {
            ((io.flutter.view.n) ((c) kVar).f3243a).m = str;
        }
    }

    private void updateCustomAccessibilityActions(ByteBuffer byteBuffer, String[] strArr) {
        ensureRunningOnMainThread();
        k kVar = this.accessibilityDelegate;
        if (kVar != null) {
            c cVar = (c) kVar;
            cVar.getClass();
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            io.flutter.view.n nVar = (io.flutter.view.n) cVar.f3243a;
            nVar.getClass();
            while (byteBuffer.hasRemaining()) {
                io.flutter.view.j jVarB = nVar.b(byteBuffer.getInt());
                jVarB.f3276c = byteBuffer.getInt();
                jVarB.f3277d = io.flutter.view.n.d(byteBuffer, strArr);
                jVarB.f3278e = io.flutter.view.n.d(byteBuffer, strArr);
            }
        }
    }

    private void updateSemantics(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
        ensureRunningOnMainThread();
        k kVar = this.accessibilityDelegate;
        if (kVar != null) {
            ((c) kVar).a(byteBuffer, strArr, byteBufferArr);
        }
    }

    public boolean IsSurfaceControlEnabled() {
        return nativeIsSurfaceControlEnabled(this.nativeShellHolderId.longValue());
    }

    public void addEngineLifecycleListener(b bVar) {
        ensureRunningOnMainThread();
        this.engineLifecycleListeners.add(bVar);
    }

    public void addIsDisplayingFlutterUiListener(io.flutter.embedding.engine.renderer.k kVar) {
        ensureRunningOnMainThread();
        this.flutterUiDisplayListeners.add(kVar);
    }

    public void addResizingFlutterUiListener(io.flutter.embedding.engine.renderer.l lVar) {
        ensureRunningOnMainThread();
        this.flutterUiResizeListeners.add(lVar);
    }

    public void applyTransactions() {
        q qVar = this.platformViewsController2;
        if (qVar == null) {
            throw new RuntimeException("");
        }
        ArrayList arrayList = qVar.f3188u;
        SurfaceControl.Transaction transactionD = o.d();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            transactionD = transactionD.merge(E.r.i(arrayList.get(i2)));
        }
        transactionD.apply();
        arrayList.clear();
    }

    public void attachToNative() {
        ensureRunningOnMainThread();
        ensureNotAttachedToNative();
        this.shellHolderLock.writeLock().lock();
        try {
            this.nativeShellHolderId = Long.valueOf(performNativeAttach(this));
        } finally {
            this.shellHolderLock.writeLock().unlock();
        }
    }

    public void cleanupMessageData(long j2) {
        nativeCleanupMessageData(j2);
    }

    public String[] computePlatformResolvedLocale(String[] strArr) {
        Locale locale;
        Locale localeLookup;
        if (this.localizationPlugin == null) {
            return new String[0];
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < strArr.length; i2 += 3) {
            String str = strArr[i2];
            String str2 = strArr[i2 + 1];
            String str3 = strArr[i2 + 2];
            Locale.Builder builder = new Locale.Builder();
            if (!str.isEmpty()) {
                builder.setLanguage(str);
            }
            if (!str2.isEmpty()) {
                builder.setRegion(str2);
            }
            if (!str3.isEmpty()) {
                builder.setScript(str3);
            }
            arrayList.add(builder.build());
        }
        Context context = this.localizationPlugin.f3720b;
        if (arrayList.isEmpty()) {
            localeLookup = null;
        } else if (Build.VERSION.SDK_INT >= 26) {
            ArrayList arrayList2 = new ArrayList();
            LocaleList locales = context.getResources().getConfiguration().getLocales();
            int size = locales.size();
            for (int i3 = 0; i3 < size; i3++) {
                Locale locale2 = locales.get(i3);
                String language = locale2.getLanguage();
                if (!locale2.getScript().isEmpty()) {
                    language = language + "-" + locale2.getScript();
                }
                if (!locale2.getCountry().isEmpty()) {
                    language = language + "-" + locale2.getCountry();
                }
                arrayList2.add(R.d.n(language));
                R.d.p();
                arrayList2.add(R.d.n(locale2.getLanguage()));
                R.d.p();
                arrayList2.add(R.d.n(locale2.getLanguage() + "-*"));
            }
            localeLookup = Locale.lookup(arrayList2, arrayList);
            if (localeLookup == null) {
                localeLookup = (Locale) arrayList.get(0);
            }
        } else {
            LocaleList locales2 = context.getResources().getConfiguration().getLocales();
            int i4 = 0;
            while (true) {
                if (i4 < locales2.size()) {
                    Locale locale3 = locales2.get(i4);
                    int size2 = arrayList.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size2) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            locale = (Locale) obj;
                            if (locale3.equals(locale)) {
                            }
                        } else {
                            int size3 = arrayList.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size3) {
                                    Object obj2 = arrayList.get(i6);
                                    i6++;
                                    locale = (Locale) obj2;
                                    if (locale3.getLanguage().equals(locale.toLanguageTag())) {
                                    }
                                } else {
                                    int size4 = arrayList.size();
                                    int i7 = 0;
                                    while (true) {
                                        if (i7 < size4) {
                                            Object obj3 = arrayList.get(i7);
                                            i7++;
                                            locale = (Locale) obj3;
                                            if (locale3.getLanguage().equals(locale.getLanguage())) {
                                            }
                                        } else {
                                            i4++;
                                        }
                                    }
                                }
                            }
                        }
                        localeLookup = locale;
                    }
                } else {
                    localeLookup = (Locale) arrayList.get(0);
                }
            }
        }
        return localeLookup == null ? new String[0] : new String[]{localeLookup.getLanguage(), localeLookup.getCountry(), localeLookup.getScript()};
    }

    public FlutterOverlaySurface createOverlaySurface() {
        ensureRunningOnMainThread();
        r rVar = this.platformViewsController;
        if (rVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        Context context = rVar.m.getContext();
        int width = rVar.m.getWidth();
        int height = rVar.m.getHeight();
        C0117a c0117a = rVar.f3208r;
        C0120d c0120d = new C0120d(context, width, height, 2);
        c0120d.f3149h = c0117a;
        int i2 = rVar.f3215y;
        rVar.f3215y = i2 + 1;
        rVar.f3213w.put(i2, c0120d);
        return new FlutterOverlaySurface(i2, c0120d.getSurface());
    }

    public FlutterOverlaySurface createOverlaySurface2() {
        q qVar = this.platformViewsController2;
        if (qVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        if (qVar.f3190w == null) {
            SurfaceControl.Builder builderC = o.c();
            builderC.setBufferSize(qVar.m.getWidth(), qVar.m.getHeight());
            builderC.setFormat(1);
            builderC.setName("Flutter Overlay Surface");
            builderC.setOpaque(false);
            builderC.setHidden(false);
            SurfaceControl surfaceControlBuild = builderC.build();
            SurfaceControl.Transaction transactionBuildReparentTransaction = qVar.m.getRootSurfaceControl().buildReparentTransaction(surfaceControlBuild);
            transactionBuildReparentTransaction.setLayer(surfaceControlBuild, 1000);
            transactionBuildReparentTransaction.apply();
            qVar.f3190w = o.b(surfaceControlBuild);
            qVar.f3191x = surfaceControlBuild;
        }
        return new FlutterOverlaySurface(0, qVar.f3190w);
    }

    public SurfaceControl.Transaction createTransaction() {
        q qVar = this.platformViewsController2;
        if (qVar == null) {
            throw new RuntimeException("");
        }
        SurfaceControl.Transaction transactionD = o.d();
        qVar.f3188u.add(transactionD);
        return transactionD;
    }

    public void deferredComponentInstallFailure(int i2, String str, boolean z2) {
        ensureRunningOnMainThread();
        nativeDeferredComponentInstallFailure(i2, str, z2);
    }

    public void destroyOverlaySurface2() {
        ensureRunningOnMainThread();
        q qVar = this.platformViewsController2;
        if (qVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        Surface surface = qVar.f3190w;
        if (surface != null) {
            surface.release();
            qVar.f3190w = null;
            qVar.f3191x = null;
        }
    }

    public void destroyOverlaySurfaces() {
        ensureRunningOnMainThread();
        r rVar = this.platformViewsController;
        if (rVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        rVar.c();
    }

    public void detachFromNativeAndReleaseResources() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        this.shellHolderLock.writeLock().lock();
        try {
            nativeDestroy(this.nativeShellHolderId.longValue());
            this.nativeShellHolderId = null;
        } finally {
            this.shellHolderLock.writeLock().unlock();
        }
    }

    public void dispatchEmptyPlatformMessage(String str, int i2) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeDispatchEmptyPlatformMessage(this.nativeShellHolderId.longValue(), str, i2);
            return;
        }
        Log.w(TAG, "Tried to send a platform message to Flutter, but FlutterJNI was detached from native C++. Could not send. Channel: " + str + ". Response ID: " + i2);
    }

    public void dispatchPlatformMessage(String str, ByteBuffer byteBuffer, int i2, int i3) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeDispatchPlatformMessage(this.nativeShellHolderId.longValue(), str, byteBuffer, i2, i3);
            return;
        }
        Log.w(TAG, "Tried to send a platform message to Flutter, but FlutterJNI was detached from native C++. Could not send. Channel: " + str + ". Response ID: " + i3);
    }

    public void dispatchPointerDataPacket(ByteBuffer byteBuffer, int i2) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDispatchPointerDataPacket(this.nativeShellHolderId.longValue(), byteBuffer, i2);
    }

    public void dispatchSemanticsAction(int i2, io.flutter.view.g gVar) {
        dispatchSemanticsAction(i2, gVar, null);
    }

    public void endFrame2() {
        q qVar = this.platformViewsController2;
        if (qVar == null) {
            throw new RuntimeException("");
        }
        ArrayList arrayList = qVar.f3189v;
        SurfaceControl.Transaction transactionD = o.d();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            transactionD = transactionD.merge(E.r.i(arrayList.get(i2)));
        }
        arrayList.clear();
        qVar.m.invalidate();
        qVar.m.getRootSurfaceControl().applyTransactionOnDraw(transactionD);
    }

    public Bitmap getBitmap() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        return nativeGetBitmap(this.nativeShellHolderId.longValue());
    }

    public boolean getIsSoftwareRenderingEnabled() {
        return nativeGetIsSoftwareRenderingEnabled();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    public float getScaledFontSize(float f2, int i2) {
        m mVar;
        n nVar = this.settingsChannel;
        DisplayMetrics displayMetrics = null;
        if (nVar != null) {
            p pVar = nVar.f3480a;
            ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) pVar.f338j;
            if (((m) pVar.f339k) == null) {
                pVar.f339k = (m) concurrentLinkedQueue.poll();
            }
            while (true) {
                mVar = (m) pVar.f339k;
                if (mVar == null || mVar.f3478a >= i2) {
                    break;
                }
                pVar.f339k = (m) concurrentLinkedQueue.poll();
            }
            if (mVar == null) {
                Log.e("SettingsChannel", "Cannot find config with generation: " + i2 + ", after exhausting the queue.");
            } else if (mVar.f3478a != i2) {
                Log.e("SettingsChannel", "Cannot find config with generation: " + i2 + ", the oldest config is now: " + ((m) pVar.f339k).f3478a);
            } else if (mVar != null) {
                displayMetrics = mVar.f3479b;
            }
            mVar = null;
            if (mVar != null) {
                displayMetrics = mVar.f3479b;
            }
        }
        if (displayMetrics != null) {
            return TypedValue.applyDimension(2, f2, displayMetrics) / displayMetrics.density;
        }
        Log.e(TAG, "getScaledFontSize called with configurationId " + i2 + ", which can't be found.");
        return -1.0f;
    }

    public void handlePlatformMessage(String str, ByteBuffer byteBuffer, int i2, long j2) {
        c1.e eVar;
        boolean z2;
        h hVar = this.platformMessageHandler;
        if (hVar == null) {
            nativeCleanupMessageData(j2);
            return;
        }
        c1.g gVar = (c1.g) hVar;
        synchronized (gVar.m) {
            try {
                eVar = (c1.e) gVar.f2844k.get(str);
                z2 = gVar.f2846n.get() && eVar == null;
                if (z2) {
                    if (!gVar.f2845l.containsKey(str)) {
                        gVar.f2845l.put(str, new LinkedList());
                    }
                    ((List) gVar.f2845l.get(str)).add(new c1.d(j2, byteBuffer, i2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            return;
        }
        gVar.a(str, eVar, byteBuffer, i2, j2);
    }

    public void hideOverlaySurface2() {
        q qVar = this.platformViewsController2;
        if (qVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        if (qVar.f3191x == null) {
            return;
        }
        SurfaceControl.Transaction transactionD = o.d();
        qVar.f3188u.add(transactionD);
        transactionD.setVisibility(qVar.f3191x, false);
    }

    public void hidePlatformView2(int i2) {
        ensureRunningOnMainThread();
        q qVar = this.platformViewsController2;
        if (qVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to hide a platform view");
        }
        if (qVar.a(i2)) {
            ((p018g1.b) qVar.f3186s.get(i2)).setVisibility(8);
        }
    }

    public void init(Context context, String[] strArr, String str, String str2, String str3, long j2, int i2) {
        if (initCalled) {
            Log.w(TAG, "FlutterJNI.init called more than once");
        }
        nativeInit(context, strArr, str, str2, str3, j2, i2);
        initCalled = true;
    }

    public void invokePlatformMessageEmptyResponseCallback(int i2) {
        this.shellHolderLock.readLock().lock();
        try {
            if (isAttached()) {
                nativeInvokePlatformMessageEmptyResponseCallback(this.nativeShellHolderId.longValue(), i2);
            } else {
                Log.w(TAG, "Tried to send a platform message response, but FlutterJNI was detached from native C++. Could not send. Response ID: " + i2);
            }
        } finally {
            this.shellHolderLock.readLock().unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v9, types: [io.flutter.embedding.engine.FlutterJNI] */
    public void invokePlatformMessageResponseCallback(int i2, ByteBuffer byteBuffer, int i3) throws Throwable {
        FlutterJNI flutterJNIIsAttached;
        if (!byteBuffer.isDirect()) {
            throw new IllegalArgumentException("Expected a direct ByteBuffer.");
        }
        this.shellHolderLock.readLock().lock();
        try {
            flutterJNIIsAttached = isAttached();
            try {
                if (flutterJNIIsAttached != 0) {
                    FlutterJNI flutterJNI = this;
                    flutterJNI.nativeInvokePlatformMessageResponseCallback(this.nativeShellHolderId.longValue(), i2, byteBuffer, i3);
                    flutterJNIIsAttached = flutterJNI;
                } else {
                    flutterJNIIsAttached = this;
                    Log.w(TAG, "Tried to send a platform message response, but FlutterJNI was detached from native C++. Could not send. Response ID: " + i2);
                }
                flutterJNIIsAttached.shellHolderLock.readLock().unlock();
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                flutterJNIIsAttached.shellHolderLock.readLock().unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            flutterJNIIsAttached = this;
        }
    }

    public boolean isAttached() {
        return this.nativeShellHolderId != null;
    }

    public boolean isCodePointEmoji(int i2) {
        return nativeFlutterTextUtilsIsEmoji(i2);
    }

    public boolean isCodePointEmojiModifier(int i2) {
        return nativeFlutterTextUtilsIsEmojiModifier(i2);
    }

    public boolean isCodePointEmojiModifierBase(int i2) {
        return nativeFlutterTextUtilsIsEmojiModifierBase(i2);
    }

    public boolean isCodePointRegionalIndicator(int i2) {
        return nativeFlutterTextUtilsIsRegionalIndicator(i2);
    }

    public boolean isCodePointVariantSelector(int i2) {
        return nativeFlutterTextUtilsIsVariationSelector(i2);
    }

    public void loadDartDeferredLibrary(int i2, String[] strArr) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeLoadDartDeferredLibrary(this.nativeShellHolderId.longValue(), i2, strArr);
    }

    public void loadLibrary(Context context) throws Throwable {
        String[] strArrJ;
        InputStream inputStream;
        InputStream inputStream2;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (loadLibraryCalled) {
            Log.w(TAG, "FlutterJNI.loadLibrary called more than once");
        }
        A0.a aVar = new A0.a(17);
        T t2 = new T(1);
        t2.m = aVar;
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        t2.e("Beginning load of %s...", "flutter");
        B.k kVar = (B.k) t2.f1238k;
        HashSet hashSet = (HashSet) t2.f1237j;
        if (hashSet.contains("flutter")) {
            t2.e("%s already loaded previously!", "flutter");
        } else {
            C.d dVar = null;
            try {
                kVar.getClass();
                System.loadLibrary("flutter");
                hashSet.add("flutter");
                t2.e("%s (%s) was loaded normally!", "flutter", null);
            } catch (UnsatisfiedLinkError e2) {
                t2.e("Loading the library normally failed: %s", Log.getStackTraceString(e2));
                t2.e("%s (%s) was not loaded normally, re-linking...", "flutter", null);
                File fileC = t2.c(context);
                if (!fileC.exists()) {
                    File dir = context.getDir("lib", 0);
                    File fileC2 = t2.c(context);
                    kVar.getClass();
                    File[] fileArrListFiles = dir.listFiles(new Q0.a(System.mapLibraryName("flutter")));
                    if (fileArrListFiles != null) {
                        for (File file : fileArrListFiles) {
                            if (!file.getAbsolutePath().equals(fileC2.getAbsolutePath())) {
                                file.delete();
                            }
                        }
                    }
                    B.k kVar2 = (B.k) t2.f1239l;
                    String[] strArr = Build.SUPPORTED_ABIS;
                    if (strArr.length <= 0) {
                        String str = Build.CPU_ABI2;
                        strArr = (str == null || str.length() == 0) ? new String[]{Build.CPU_ABI} : new String[]{Build.CPU_ABI, str};
                    }
                    String strMapLibraryName = System.mapLibraryName("flutter");
                    kVar2.getClass();
                    try {
                        C.d dVarD = B.k.D(context, strArr, strMapLibraryName, t2);
                        try {
                            if (dVarD == null) {
                                try {
                                    strArrJ = B.k.J(context, strMapLibraryName);
                                } catch (Exception e3) {
                                    strArrJ = new String[]{e3.toString()};
                                }
                                throw new D0.c(strMapLibraryName, strArr, strArrJ);
                            }
                            ZipFile zipFile = (ZipFile) dVarD.f275k;
                            int i2 = 0;
                            while (true) {
                                int i3 = i2 + 1;
                                if (i2 >= 5) {
                                    if (((A0.a) t2.m) == null) {
                                        break;
                                    }
                                    lambda$loadLibrary$0("FATAL! Couldn't extract the library from the APK!");
                                    break;
                                }
                                t2.e("Found %s! Extracting...", strMapLibraryName);
                                try {
                                    if (fileC.exists() || fileC.createNewFile()) {
                                        try {
                                            inputStream2 = zipFile.getInputStream((ZipEntry) dVarD.f276l);
                                            try {
                                                fileOutputStream2 = new FileOutputStream(fileC);
                                                try {
                                                    byte[] bArr = new byte[4096];
                                                    long j2 = 0;
                                                    while (true) {
                                                        int i4 = inputStream2.read(bArr);
                                                        if (i4 == -1) {
                                                            break;
                                                        }
                                                        fileOutputStream2.write(bArr, 0, i4);
                                                        j2 += (long) i4;
                                                    }
                                                    fileOutputStream2.flush();
                                                    fileOutputStream2.getFD().sync();
                                                    if (j2 == fileC.length()) {
                                                        B.k.z(inputStream2);
                                                        B.k.z(fileOutputStream2);
                                                        fileC.setReadable(true, false);
                                                        fileC.setExecutable(true, false);
                                                        fileC.setWritable(true);
                                                        break;
                                                    }
                                                    B.k.z(inputStream2);
                                                    B.k.z(fileOutputStream2);
                                                } catch (FileNotFoundException unused) {
                                                    B.k.z(inputStream2);
                                                    B.k.z(fileOutputStream2);
                                                    i2 = i3;
                                                } catch (IOException unused2) {
                                                    B.k.z(inputStream2);
                                                    B.k.z(fileOutputStream2);
                                                    i2 = i3;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    inputStream = inputStream2;
                                                    fileOutputStream = fileOutputStream2;
                                                    B.k.z(inputStream);
                                                    B.k.z(fileOutputStream);
                                                    throw th;
                                                }
                                            } catch (FileNotFoundException unused3) {
                                                fileOutputStream2 = null;
                                                B.k.z(inputStream2);
                                                B.k.z(fileOutputStream2);
                                                i2 = i3;
                                            } catch (IOException unused4) {
                                                fileOutputStream2 = null;
                                                B.k.z(inputStream2);
                                                B.k.z(fileOutputStream2);
                                                i2 = i3;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                inputStream = inputStream2;
                                                fileOutputStream = null;
                                                B.k.z(inputStream);
                                                B.k.z(fileOutputStream);
                                                throw th;
                                            }
                                        } catch (FileNotFoundException unused5) {
                                            inputStream2 = null;
                                        } catch (IOException unused6) {
                                            inputStream2 = null;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            inputStream = null;
                                        }
                                    }
                                } catch (IOException unused7) {
                                }
                                i2 = i3;
                            }
                            try {
                                zipFile.close();
                            } catch (IOException unused8) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            dVar = dVarD;
                            if (dVar != null) {
                                try {
                                    ((ZipFile) dVar.f275k).close();
                                } catch (IOException unused9) {
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
                String absolutePath = fileC.getAbsolutePath();
                kVar.getClass();
                System.load(absolutePath);
                hashSet.add("flutter");
                t2.e("%s (%s) was re-linked!", "flutter", null);
            }
        }
        loadLibraryCalled = true;
    }

    public void markTextureFrameAvailable(long j2) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeMarkTextureFrameAvailable(this.nativeShellHolderId.longValue(), j2);
    }

    public void maybeResizeSurfaceView(int i2, int i3) {
        boolean z2;
        Iterator<io.flutter.embedding.engine.renderer.l> it = this.flutterUiResizeListeners.iterator();
        while (it.hasNext()) {
            View view = ((p001a1.p) it.next()).f2622a.f2632e;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                boolean z3 = true;
                if (view.getHeight() != i3) {
                    layoutParams.height = i3;
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (view.getWidth() != i2) {
                    layoutParams.width = i2;
                } else {
                    z3 = z2;
                }
                if (z3) {
                    view.setLayoutParams(layoutParams);
                }
            } else {
                Log.e("FlutterView", "Flutter engine view not set.");
            }
        }
    }

    public void notifyLowMemoryWarning() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeNotifyLowMemoryWarning(this.nativeShellHolderId.longValue());
    }

    public void onBeginFrame() {
        ensureRunningOnMainThread();
        r rVar = this.platformViewsController;
        if (rVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to begin the frame");
        }
        rVar.f3196B.clear();
        rVar.f3197C.clear();
    }

    public void onDisplayOverlaySurface(int i2, int i3, int i4, int i5, int i6) {
        ensureRunningOnMainThread();
        r rVar = this.platformViewsController;
        if (rVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        SparseArray sparseArray = rVar.f3213w;
        if (sparseArray.get(i2) == null) {
            throw new IllegalStateException("The overlay surface (id:" + i2 + ") doesn't exist");
        }
        rVar.f();
        View view = (C0120d) sparseArray.get(i2);
        if (view.getParent() == null) {
            rVar.m.addView(view);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i5, i6);
        layoutParams.leftMargin = i3;
        layoutParams.topMargin = i4;
        view.setLayoutParams(layoutParams);
        view.setVisibility(0);
        view.bringToFront();
        rVar.f3196B.add(Integer.valueOf(i2));
    }

    public void onDisplayPlatformView(int i2, int i3, int i4, int i5, int i6, int i7, int i8, FlutterMutatorsStack flutterMutatorsStack) {
        ensureRunningOnMainThread();
        r rVar = this.platformViewsController;
        if (rVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position a platform view");
        }
        rVar.f();
        SparseArray sparseArray = rVar.f3212v;
        SparseArray sparseArray2 = rVar.f3211u;
        io.flutter.plugin.platform.g gVar = (io.flutter.plugin.platform.g) sparseArray2.get(i2);
        if (gVar == null) {
            return;
        }
        if (sparseArray.get(i2) == null) {
            SurfaceView surfaceView = ((r1.a) gVar).f4644a;
            if (surfaceView == null) {
                throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
            }
            if (surfaceView.getParent() != null) {
                throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
            }
            AbstractActivityC0114e abstractActivityC0114e = rVar.f3203l;
            p018g1.b bVar = new p018g1.b(abstractActivityC0114e, abstractActivityC0114e.getResources().getDisplayMetrics().density, rVar.f3202k);
            bVar.setOnDescendantFocusChangeListener(new io.flutter.plugin.platform.k(rVar, i2, 0));
            sparseArray.put(i2, bVar);
            surfaceView.setImportantForAccessibility(4);
            bVar.addView(surfaceView);
            rVar.m.addView(bVar);
        }
        p018g1.b bVar2 = (p018g1.b) sparseArray.get(i2);
        bVar2.f2946a = flutterMutatorsStack;
        bVar2.f2948c = i3;
        bVar2.f2949d = i4;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i5, i6, 51);
        layoutParams.leftMargin = i3;
        layoutParams.topMargin = i4;
        bVar2.setLayoutParams(layoutParams);
        bVar2.setWillNotDraw(false);
        bVar2.setVisibility(0);
        bVar2.bringToFront();
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i7, i8);
        SurfaceView surfaceView2 = ((r1.a) ((io.flutter.plugin.platform.g) sparseArray2.get(i2))).f4644a;
        if (surfaceView2 != null) {
            surfaceView2.setLayoutParams(layoutParams2);
            surfaceView2.bringToFront();
        }
        rVar.f3197C.add(Integer.valueOf(i2));
    }

    public void onDisplayPlatformView2(int i2, int i3, int i4, int i5, int i6, int i7, int i8, FlutterMutatorsStack flutterMutatorsStack) {
        ensureRunningOnMainThread();
        q qVar = this.platformViewsController2;
        if (qVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position a platform view");
        }
        if (qVar.a(i2)) {
            p018g1.b bVar = (p018g1.b) qVar.f3186s.get(i2);
            bVar.f2946a = flutterMutatorsStack;
            bVar.f2948c = i3;
            bVar.f2949d = i4;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i5, i6, 51);
            layoutParams.leftMargin = i3;
            layoutParams.topMargin = i4;
            bVar.setLayoutParams(layoutParams);
            bVar.setWillNotDraw(false);
            bVar.setVisibility(0);
            bVar.bringToFront();
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i7, i8, 51);
            SurfaceView surfaceView = ((r1.a) ((io.flutter.plugin.platform.g) qVar.f3185r.get(i2))).f4644a;
            if (surfaceView != null) {
                surfaceView.setLayoutParams(layoutParams2);
                surfaceView.bringToFront();
                HashSet hashSet = qVar.f3192y;
                RectF rectF = new RectF(i3, i4, i5 + i3, i6 + i4);
                Rect rect = new Rect();
                rectF.roundOut(rect);
                List<Path> finalClippingPaths = flutterMutatorsStack.getFinalClippingPaths();
                if (finalClippingPaths != null && !finalClippingPaths.isEmpty()) {
                    RectF rectF2 = new RectF();
                    Iterator<Path> it = finalClippingPaths.iterator();
                    while (it.hasNext()) {
                        it.next().computeBounds(rectF2, true);
                        Rect rect2 = new Rect();
                        rectF2.roundOut(rect2);
                        if (!rect.intersect(rect2)) {
                            rect.setEmpty();
                            break;
                        }
                    }
                }
                rect.offset(-i3, -i4);
                if (rect.width() < 0 || rect.height() < 0) {
                    rect.setEmpty();
                }
                float finalOpacity = flutterMutatorsStack.getFinalOpacity();
                SurfaceControl surfaceControl = surfaceView.getSurfaceControl();
                if (surfaceControl == null) {
                    if (hashSet.contains(Integer.valueOf(i2))) {
                        return;
                    }
                    hashSet.add(Integer.valueOf(i2));
                    surfaceView.getHolder().addCallback(new io.flutter.plugin.platform.p(qVar, surfaceView, finalOpacity, rect, i2));
                    return;
                }
                if (!surfaceControl.isValid()) {
                    surfaceView.getId();
                    return;
                }
                SurfaceControl.Transaction transactionD = o.d();
                qVar.f3188u.add(transactionD);
                transactionD.setAlpha(surfaceControl, finalOpacity).setCrop(surfaceControl, rect);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View, io.flutter.embedding.engine.renderer.m] */
    public void onEndFrame() {
        ?? r3;
        ensureRunningOnMainThread();
        r rVar = this.platformViewsController;
        if (rVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to end the frame");
        }
        boolean z2 = false;
        if (!rVar.f3216z || !rVar.f3197C.isEmpty()) {
            if (rVar.f3216z) {
                p001a1.j jVar = rVar.m.f2631d;
                if (jVar != null ? jVar.e() : false) {
                    z2 = true;
                }
            }
            rVar.d(z2);
            return;
        }
        rVar.f3216z = false;
        p001a1.r rVar2 = rVar.m;
        B.r rVar3 = new B.r(rVar, 7);
        p001a1.j jVar2 = rVar2.f2631d;
        if (jVar2 == null || (r3 = rVar2.f2633f) == 0) {
            return;
        }
        rVar2.f2632e = r3;
        rVar2.f2633f = null;
        io.flutter.embedding.engine.renderer.j jVar3 = rVar2.f2636i.f2768b;
        if (jVar3 != null) {
            r3.b();
            jVar3.a(new p001a1.q(rVar2, jVar3, rVar3));
            return;
        }
        jVar2.a();
        p001a1.j jVar4 = rVar2.f2631d;
        if (jVar4 != null) {
            jVar4.f2601a.close();
            rVar2.removeView(rVar2.f2631d);
            rVar2.f2631d = null;
        }
        rVar3.run();
    }

    public void onFirstFrame() {
        ensureRunningOnMainThread();
        Iterator<io.flutter.embedding.engine.renderer.k> it = this.flutterUiDisplayListeners.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public void onRenderingStopped() {
        ensureRunningOnMainThread();
        Iterator<io.flutter.embedding.engine.renderer.k> it = this.flutterUiDisplayListeners.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public void onSurfaceChanged(int i2, int i3) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceChanged(this.nativeShellHolderId.longValue(), i2, i3);
    }

    public void onSurfaceCreated(Surface surface) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceCreated(this.nativeShellHolderId.longValue(), surface);
    }

    public void onSurfaceDestroyed() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        onRenderingStopped();
        nativeSurfaceDestroyed(this.nativeShellHolderId.longValue());
    }

    public void onSurfaceWindowChanged(Surface surface) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceWindowChanged(this.nativeShellHolderId.longValue(), surface);
    }

    public void onVsync(long j2, long j3, long j4) {
        nativeOnVsync(j2, j3, j4);
    }

    public long performNativeAttach(FlutterJNI flutterJNI) {
        return nativeAttach(flutterJNI);
    }

    public void prefetchDefaultFontManager() {
        if (prefetchDefaultFontManagerCalled) {
            Log.w(TAG, "FlutterJNI.prefetchDefaultFontManager called more than once");
        }
        nativePrefetchDefaultFontManager();
        prefetchDefaultFontManagerCalled = true;
    }

    public void registerImageTexture(long j2, TextureRegistry$ImageConsumer textureRegistry$ImageConsumer, boolean z2) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRegisterImageTexture(this.nativeShellHolderId.longValue(), j2, new WeakReference<>(textureRegistry$ImageConsumer), z2);
    }

    public void registerTexture(long j2, SurfaceTextureWrapper surfaceTextureWrapper) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRegisterTexture(this.nativeShellHolderId.longValue(), j2, new WeakReference<>(surfaceTextureWrapper));
    }

    public void removeEngineLifecycleListener(b bVar) {
        ensureRunningOnMainThread();
        this.engineLifecycleListeners.remove(bVar);
    }

    public void removeIsDisplayingFlutterUiListener(io.flutter.embedding.engine.renderer.k kVar) {
        ensureRunningOnMainThread();
        this.flutterUiDisplayListeners.remove(kVar);
    }

    public void removeResizingFlutterUiListener(io.flutter.embedding.engine.renderer.l lVar) {
        ensureRunningOnMainThread();
        this.flutterUiResizeListeners.remove(lVar);
    }

    public void requestDartDeferredLibrary(int i2) {
        Log.e(TAG, "No DeferredComponentManager found. Android setup must be completed before using split AOT deferred components.");
    }

    public void runBundleAndSnapshotFromLibrary(String str, String str2, String str3, AssetManager assetManager, List<String> list, long j2) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRunBundleAndSnapshotFromLibrary(this.nativeShellHolderId.longValue(), str, str2, str3, assetManager, list, j2);
    }

    public void scheduleFrame() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeScheduleFrame(this.nativeShellHolderId.longValue());
    }

    public void setAccessibilityDelegate(k kVar) {
        ensureRunningOnMainThread();
        this.accessibilityDelegate = kVar;
    }

    public void setAccessibilityFeatures(int i2) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            setAccessibilityFeaturesInNative(i2);
        }
    }

    public void setAccessibilityFeaturesInNative(int i2) {
        nativeSetAccessibilityFeatures(this.nativeShellHolderId.longValue(), i2);
    }

    public void setAsyncWaitForVsyncDelegate(l lVar) {
        asyncWaitForVsyncDelegate = lVar;
    }

    public void setDeferredComponentManager(a aVar) {
        ensureRunningOnMainThread();
        if (aVar != null) {
            aVar.a();
        }
    }

    public void setLocalizationPlugin(p033m1.a aVar) {
        ensureRunningOnMainThread();
        this.localizationPlugin = aVar;
    }

    public void setPlatformMessageHandler(h hVar) {
        ensureRunningOnMainThread();
        this.platformMessageHandler = hVar;
    }

    public void setPlatformViewsController(r rVar) {
        ensureRunningOnMainThread();
        this.platformViewsController = rVar;
    }

    public void setPlatformViewsController2(q qVar) {
        ensureRunningOnMainThread();
        this.platformViewsController2 = qVar;
    }

    public void setRefreshRateFPS(float f2) {
        refreshRateFPS = f2;
        updateRefreshRate();
    }

    public void setSemanticsEnabled(boolean z2) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            setSemanticsEnabledInNative(z2);
        }
    }

    public void setSemanticsEnabledInNative(boolean z2) {
        nativeSetSemanticsEnabled(this.nativeShellHolderId.longValue(), z2);
    }

    public void setSemanticsTreeEnabled(boolean z2) {
        ensureRunningOnMainThread();
        k kVar = this.accessibilityDelegate;
        if (kVar == null || z2) {
            return;
        }
        io.flutter.view.n nVar = (io.flutter.view.n) ((c) kVar).f3243a;
        nVar.f3348g.clear();
        io.flutter.view.m mVar = nVar.f3350i;
        if (mVar != null) {
            nVar.h(mVar.f3310b, 65536);
        }
        nVar.f3350i = null;
        nVar.f3356p = null;
        nVar.j(0, 1);
    }

    public void setSettingsChannel(n nVar) {
        ensureRunningOnMainThread();
        this.settingsChannel = nVar;
    }

    public void setViewportMetrics(float f2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int[] iArr, int[] iArr2, int[] iArr3, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSetViewportMetrics(this.nativeShellHolderId.longValue(), f2, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, iArr, iArr2, iArr3, i17, i18, i19, i20, i21, i22, i23, i24);
    }

    public void showOverlaySurface2() {
        q qVar = this.platformViewsController2;
        if (qVar == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        if (qVar.f3191x == null) {
            return;
        }
        SurfaceControl.Transaction transactionD = o.d();
        qVar.f3188u.add(transactionD);
        transactionD.setVisibility(qVar.f3191x, true);
    }

    public FlutterJNI spawn(String str, String str2, String str3, List<String> list, long j2) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        FlutterJNI flutterJNINativeSpawn = nativeSpawn(this.nativeShellHolderId.longValue(), str, str2, str3, list, j2);
        Long l2 = flutterJNINativeSpawn.nativeShellHolderId;
        if ((l2 == null || l2.longValue() == 0) ? false : true) {
            return flutterJNINativeSpawn;
        }
        throw new IllegalStateException("Failed to spawn new JNI connected shell from existing shell.");
    }

    public void swapTransactions() {
        q qVar = this.platformViewsController2;
        if (qVar == null) {
            throw new RuntimeException("");
        }
        synchronized (qVar) {
            qVar.f3189v.clear();
            qVar.f3189v.addAll(qVar.f3188u);
            qVar.f3188u.clear();
        }
    }

    public void unregisterTexture(long j2) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeUnregisterTexture(this.nativeShellHolderId.longValue(), j2);
    }

    public void updateDisplayMetrics(int i2, float f2, float f3, float f4) {
        displayWidth = f2;
        displayHeight = f3;
        displayDensity = f4;
        if (loadLibraryCalled) {
            nativeUpdateDisplayMetrics(this.nativeShellHolderId.longValue());
        }
    }

    public void updateJavaAssetManager(AssetManager assetManager, String str) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeUpdateJavaAssetManager(this.nativeShellHolderId.longValue(), assetManager, str);
    }

    public void updateRefreshRate() {
        if (loadLibraryCalled) {
            nativeUpdateRefreshRate(refreshRateFPS);
        }
    }

    public void dispatchSemanticsAction(int i2, io.flutter.view.g gVar, Object obj) {
        ByteBuffer byteBufferA;
        int iPosition;
        ensureAttachedToNative();
        if (obj != null) {
            byteBufferA = p031l1.r.f3667a.a(obj);
            iPosition = byteBufferA.position();
        } else {
            byteBufferA = null;
            iPosition = 0;
        }
        dispatchSemanticsAction(i2, gVar.f3273j, byteBufferA, iPosition);
    }

    public void dispatchSemanticsAction(int i2, int i3, ByteBuffer byteBuffer, int i4) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDispatchSemanticsAction(this.nativeShellHolderId.longValue(), i2, i3, byteBuffer, i4);
    }
}
