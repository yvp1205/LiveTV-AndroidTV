package com.github.dart_lang.jni;

import K1.AbstractC0043y;
import w1.d;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public class PortContinuation<T> implements d {
    private final long port;

    static {
        System.loadLibrary("dartjni");
    }

    public PortContinuation(long j2) {
        this.port = j2;
    }

    private native void _resumeWith(long j2, Object obj);

    @Override // w1.d
    public i getContext() {
        return AbstractC0043y.f1179b;
    }

    @Override // w1.d
    public void resumeWith(Object obj) {
        _resumeWith(this.port, obj);
    }
}
