package com.github.dart_lang.jni_flutter;

import E.l;
import android.app.Activity;
import android.content.Context;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import p021h1.b;
import p024i1.a;

/* JADX INFO: loaded from: classes.dex */
public class JniFlutterPlugin implements b, a {
    private static Context context;
    private static final ConcurrentHashMap<Long, JniFlutterPlugin> pluginMap = new ConcurrentHashMap<>();
    private volatile Activity activity;
    private long engineId;

    public static Activity getActivity(long j2) {
        JniFlutterPlugin jniFlutterPlugin = pluginMap.get(Long.valueOf(j2));
        Objects.requireNonNull(jniFlutterPlugin);
        return jniFlutterPlugin.activity;
    }

    public static Context getApplicationContext() {
        return context;
    }

    private void setActivity(Activity activity) {
        this.activity = activity;
    }

    @Override // p024i1.a
    public void onAttachedToActivity(p024i1.b bVar) {
        setActivity((Activity) ((l) bVar).f522a);
    }

    @Override // p021h1.b
    public void onAttachedToEngine(p021h1.a aVar) {
        long j2 = aVar.f2996b.f2788w;
        this.engineId = j2;
        context = aVar.f2995a;
        pluginMap.put(Long.valueOf(j2), this);
    }

    @Override // p024i1.a
    public void onDetachedFromActivity() {
        setActivity(null);
    }

    @Override // p024i1.a
    public void onDetachedFromActivityForConfigChanges() {
        setActivity(null);
    }

    @Override // p021h1.b
    public void onDetachedFromEngine(p021h1.a aVar) {
        this.activity = null;
        pluginMap.remove(Long.valueOf(this.engineId));
    }

    @Override // p024i1.a
    public void onReattachedToActivityForConfigChanges(p024i1.b bVar) {
        setActivity((Activity) ((l) bVar).f522a);
    }
}
