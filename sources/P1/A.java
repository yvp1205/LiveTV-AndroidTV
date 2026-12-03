package P1;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1869a = AtomicIntegerFieldUpdater.newUpdater(A.class, "_size");
    private volatile int _size;
}
