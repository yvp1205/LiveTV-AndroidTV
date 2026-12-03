package p039o1;

import C.d;
import E.l;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import java.util.HashMap;
import java.util.HashSet;
import p021h1.b;
import p028k1.k;

/* JADX INFO: loaded from: classes.dex */
public class a implements b, p024i1.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final PackageManager f4283j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p024i1.b f4284k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public HashMap f4285l;
    public final HashMap m = new HashMap();

    public a(d dVar) {
        this.f4283j = (PackageManager) dVar.f275k;
        dVar.f276l = this;
    }

    public final void a(String str, String str2, boolean z2, k kVar) {
        if (this.f4284k == null) {
            kVar.a("error", "Plugin not bound to an Activity", null);
            return;
        }
        HashMap map = this.f4285l;
        if (map == null) {
            kVar.a("error", "Can not process text actions before calling queryTextActions", null);
            return;
        }
        ResolveInfo resolveInfo = (ResolveInfo) map.get(str);
        if (resolveInfo == null) {
            kVar.a("error", "Text processing activity not found", null);
            return;
        }
        int iHashCode = kVar.hashCode();
        this.m.put(Integer.valueOf(iHashCode), kVar);
        Intent intent = new Intent();
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        intent.setClassName(activityInfo.packageName, activityInfo.name);
        intent.setAction("android.intent.action.PROCESS_TEXT");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.PROCESS_TEXT", str2);
        intent.putExtra("android.intent.extra.PROCESS_TEXT_READONLY", z2);
        ((Activity) ((l) this.f4284k).f522a).startActivityForResult(intent, iHashCode);
    }

    public final HashMap b() {
        HashMap map = this.f4285l;
        PackageManager packageManager = this.f4283j;
        if (map == null) {
            this.f4285l = new HashMap();
            Intent type = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
            for (ResolveInfo resolveInfo : Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentActivities(type, PackageManager.ResolveInfoFlags.of(0L)) : packageManager.queryIntentActivities(type, 0)) {
                this.f4285l.put(resolveInfo.activityInfo.name, resolveInfo);
            }
        }
        HashMap map2 = new HashMap();
        for (String str : this.f4285l.keySet()) {
            map2.put(str, ((ResolveInfo) this.f4285l.get(str)).loadLabel(packageManager).toString());
        }
        return map2;
    }

    @Override // p024i1.a
    public final void onAttachedToActivity(p024i1.b bVar) {
        this.f4284k = bVar;
        ((HashSet) ((l) bVar).f524c).add(this);
    }

    @Override // p024i1.a
    public final void onDetachedFromActivity() {
        ((HashSet) ((l) this.f4284k).f524c).remove(this);
        this.f4284k = null;
    }

    @Override // p024i1.a
    public final void onDetachedFromActivityForConfigChanges() {
        ((HashSet) ((l) this.f4284k).f524c).remove(this);
        this.f4284k = null;
    }

    @Override // p024i1.a
    public final void onReattachedToActivityForConfigChanges(p024i1.b bVar) {
        this.f4284k = bVar;
        ((HashSet) ((l) bVar).f524c).add(this);
    }

    @Override // p021h1.b
    public final void onAttachedToEngine(p021h1.a aVar) {
    }

    @Override // p021h1.b
    public final void onDetachedFromEngine(p021h1.a aVar) {
    }
}
