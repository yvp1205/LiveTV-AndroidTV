package p040p;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f4296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f4297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f4298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f4299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ByteBuffer f4300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f4301g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4302h;

    public e() {
        ByteBuffer byteBuffer = d.f4295a;
        this.f4300f = byteBuffer;
        this.f4301g = byteBuffer;
        b bVar = b.f4290e;
        this.f4298d = bVar;
        this.f4299e = bVar;
        this.f4296b = bVar;
        this.f4297c = bVar;
    }

    @Override // p040p.d
    public boolean a() {
        return this.f4299e != b.f4290e;
    }

    @Override // p040p.d
    public final b b(b bVar) {
        this.f4298d = bVar;
        this.f4299e = g(bVar);
        return a() ? this.f4299e : b.f4290e;
    }

    @Override // p040p.d
    public ByteBuffer c() {
        ByteBuffer byteBuffer = this.f4301g;
        this.f4301g = d.f4295a;
        return byteBuffer;
    }

    @Override // p040p.d
    public final void d() {
        this.f4302h = true;
        i();
    }

    @Override // p040p.d
    public boolean e() {
        return this.f4302h && this.f4301g == d.f4295a;
    }

    @Override // p040p.d
    public final void flush() {
        this.f4301g = d.f4295a;
        this.f4302h = false;
        this.f4296b = this.f4298d;
        this.f4297c = this.f4299e;
        h();
    }

    public abstract b g(b bVar);

    public final ByteBuffer k(int i2) {
        if (this.f4300f.capacity() < i2) {
            this.f4300f = ByteBuffer.allocateDirect(i2).order(ByteOrder.nativeOrder());
        } else {
            this.f4300f.clear();
        }
        ByteBuffer byteBuffer = this.f4300f;
        this.f4301g = byteBuffer;
        return byteBuffer;
    }

    @Override // p040p.d
    public final void reset() {
        flush();
        this.f4300f = d.f4295a;
        b bVar = b.f4290e;
        this.f4298d = bVar;
        this.f4299e = bVar;
        this.f4296b = bVar;
        this.f4297c = bVar;
        j();
    }

    public void h() {
    }

    public void i() {
    }

    public void j() {
    }
}
