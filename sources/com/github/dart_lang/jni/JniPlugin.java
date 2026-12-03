package com.github.dart_lang.jni;

import p021h1.b;

/* JADX INFO: loaded from: classes.dex */
public class JniPlugin implements b {
    static {
        System.loadLibrary("dartjni");
        setClassLoader(JniPlugin.class.getClassLoader());
    }

    public static native void setClassLoader(ClassLoader classLoader);

    @Override // p021h1.b
    public void onAttachedToEngine(p021h1.a aVar) {
    }

    @Override // p021h1.b
    public void onDetachedFromEngine(p021h1.a aVar) {
    }
}
