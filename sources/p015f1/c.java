package p015f1;

import B.k;
import C.p;
import android.app.ActivityManager;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.util.DisplayMetrics;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.B;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import p001a1.A;
import p004b1.d;
import p004b1.e;
import t1.a;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f2926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p f2928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FlutterJNI f2929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ExecutorService f2930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Future f2931h;

    public static String b(Context context, String str) throws IOException {
        File file = new File(str);
        try {
            String canonicalPath = file.getCanonicalPath();
            boolean zStartsWith = canonicalPath.startsWith(context.getApplicationContext().getFilesDir().getCanonicalPath() + File.separator);
            boolean zEndsWith = canonicalPath.endsWith(".so");
            if (zStartsWith && zEndsWith) {
                return canonicalPath;
            }
            Log.e("FlutterLoader", "External path " + canonicalPath + " rejected; not overriding aot-shared-library-name.");
            return null;
        } catch (IOException unused) {
            Log.e("FlutterLoader", "External path " + file.getPath() + " is not a valid path. Please ensure this shared AOT library exists.");
            return null;
        }
    }

    public static void c(Context context, String str, ArrayList arrayList) {
        String strB;
        try {
            strB = b(context, str);
        } catch (IOException e2) {
            Log.e("FlutterLoader", "Error while validating AOT shared library name flag: " + str, e2);
            strB = null;
        }
        if (strB != null) {
            arrayList.add(0, e.f2793a.f2790a + strB);
            return;
        }
        Log.e("FlutterLoader", "Skipping unsafe AOT shared library name flag: " + str + ". Please ensure that the library is vetted and placed in your application's internal storage.");
    }

    public final void a(Context context, String[] strArr) {
        boolean z2;
        boolean z3;
        Iterator it;
        if (this.f2925b) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("ensureInitializationComplete must be called on the main thread");
        }
        if (this.f2926c == null) {
            throw new IllegalStateException("ensureInitializationComplete must be called after startInitialization");
        }
        try {
            a.b("FlutterLoader#ensureInitializationComplete");
            try {
                b bVar = (b) this.f2931h.get();
                ArrayList arrayList = new ArrayList();
                arrayList.add("--icu-symbol-prefix=_binary_icudtl_dat");
                arrayList.add("--icu-native-lib-path=" + ((String) this.f2928e.f339k) + File.separator + "libflutter.so");
                Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                if (bundle != null) {
                    z2 = false;
                    z3 = false;
                    for (Iterator it2 = e.f2803k.iterator(); it2.hasNext(); it2 = it) {
                        d dVar = (d) it2.next();
                        String str = dVar.f2791b;
                        if (!bundle.containsKey(str)) {
                            it = it2;
                        } else if (dVar == e.f2801i) {
                            Log.w("FlutterLoader", "For testing purposes only: test flag specified in the manifest was loaded by the FlutterLoader.");
                            it = it2;
                        } else {
                            if (e.f2804l.contains(dVar)) {
                                throw new IllegalArgumentException(str + " is disabled and no longer allowed. Please remove this flag from your application manifest.");
                            }
                            A a2 = e.m;
                            if (((d) a2.get(dVar)) != null) {
                                StringBuilder sb = new StringBuilder();
                                it = it2;
                                sb.append("If you are trying to specify ");
                                sb.append(str);
                                sb.append(" in your application manifest, please make sure to use the new metadata key name: ");
                                sb.append(((d) a2.get(dVar)).f2791b);
                                Log.w("FlutterLoader", sb.toString());
                            } else {
                                it = it2;
                                if (!dVar.f2792c) {
                                    Log.e("FlutterLoader", "Flag with metadata key " + str + " is not allowed in release builds and will be ignored if specified in the application manifest or via the command line.");
                                }
                            }
                            if (dVar == e.f2797e) {
                                z2 = true;
                            } else if (dVar == e.f2802j) {
                                z3 = true;
                            } else {
                                d dVar2 = e.f2800h;
                                if (dVar == dVar2) {
                                    this.f2924a = bundle.getBoolean(dVar2.f2791b, false);
                                } else if (dVar == e.f2793a || dVar == e.f2794b) {
                                    String string = bundle.getString(str);
                                    if (string == null) {
                                        Log.e("FlutterLoader", "Flag " + str + " was specified with an empty path. Please specify a path to the desired AOT shared library.");
                                    } else {
                                        c(context, string, arrayList);
                                    }
                                }
                            }
                            String str2 = dVar.f2790a;
                            if (str2.endsWith("=")) {
                                Object obj = bundle.get(str);
                                String string2 = obj != null ? obj.toString() : null;
                                if (string2 == null) {
                                    Log.e("FlutterLoader", "Flag with metadata key " + str + " requires a value, but no value was found. Please specify a value.");
                                } else {
                                    arrayList.add(str2 + string2);
                                }
                            } else if (bundle.getBoolean(str, false)) {
                                arrayList.add(str2);
                            }
                        }
                    }
                } else {
                    z2 = false;
                    z3 = false;
                }
                if (strArr != null) {
                    for (String str3 : strArr) {
                        d dVarA = e.a(str3);
                        if (dVarA == null) {
                            arrayList.add(str3);
                        } else if (dVarA.equals(e.f2801i)) {
                            Log.w("FlutterLoader", "For testing purposes only: test flag specified on the command line was loaded by the FlutterLoader.");
                        } else {
                            d dVar3 = e.f2793a;
                            if (dVarA.equals(dVar3) || dVarA.equals(e.f2794b)) {
                                c(context, str3.substring(dVar3.f2790a.length()), arrayList);
                            } else if (dVarA.f2792c) {
                                arrayList.add(str3);
                            } else {
                                Log.e("FlutterLoader", "Command line argument " + str3 + " is not allowed in release builds and will be ignored if specified in the application manifest or via the command line.");
                            }
                        }
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                d dVar4 = e.f2793a;
                sb2.append(dVar4.f2790a);
                sb2.append((String) this.f2928e.f340l);
                arrayList.add(sb2.toString());
                arrayList.add(dVar4.f2790a + ((String) this.f2928e.f339k) + File.separator + ((String) this.f2928e.f340l));
                StringBuilder sb3 = new StringBuilder();
                sb3.append("--cache-dir-path=");
                sb3.append(bVar.f2923b);
                arrayList.add(sb3.toString());
                Objects.requireNonNull(this.f2928e);
                StringBuilder sb4 = new StringBuilder();
                sb4.append("--domain-network-policy=");
                Objects.requireNonNull(this.f2928e);
                sb4.append("");
                arrayList.add(sb4.toString());
                this.f2926c.getClass();
                if (!z2) {
                    ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    arrayList.add(e.f2797e.f2790a + ((int) ((memoryInfo.totalMem / 1000000.0d) / 2.0d)));
                }
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                arrayList.add("--resource-cache-max-bytes-threshold=" + (displayMetrics.widthPixels * displayMetrics.heightPixels * 48));
                arrayList.add("--prefetched-default-font-manager");
                if (!z3) {
                    arrayList.add(e.f2802j.f2790a + "true");
                }
                this.f2929f.init(context, (String[]) arrayList.toArray(new String[0]), null, bVar.f2922a, bVar.f2923b, SystemClock.uptimeMillis() - this.f2927d, Build.VERSION.SDK_INT);
                this.f2925b = true;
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
        } catch (Exception e2) {
            Log.e("FlutterLoader", "Flutter initialization failed.", e2);
            throw new RuntimeException(e2);
        }
    }

    public final void d(Context context) {
        k kVar = new k(24);
        if (this.f2926c != null) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("startInitialization must be called on the main thread");
        }
        a.b("FlutterLoader#startInitialization");
        try {
            Context applicationContext = context.getApplicationContext();
            this.f2926c = kVar;
            this.f2927d = SystemClock.uptimeMillis();
            this.f2928e = p012e1.d.r(applicationContext);
            B bA = B.a((DisplayManager) applicationContext.getSystemService("display"), this.f2929f);
            bA.f3239b.setAsyncWaitForVsyncDelegate(bA.f3241d);
            this.f2931h = this.f2930g.submit(new a(this, applicationContext));
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
