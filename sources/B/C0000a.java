package B;

import android.net.Uri;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: B.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0000a implements p048t.h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p048t.h f62j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final byte[] f63k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final byte[] f64l;
    public CipherInputStream m;

    public C0000a(p048t.h hVar, byte[] bArr, byte[] bArr2) {
        this.f62j = hVar;
        this.f63k = bArr;
        this.f64l = bArr2;
    }

    @Override // p048t.h
    public final long c(p048t.k kVar) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.f63k, "AES"), new IvParameterSpec(this.f64l));
                p048t.j jVar = new p048t.j(this.f62j, kVar);
                this.m = new CipherInputStream(jVar, cipher);
                if (jVar.m) {
                    return -1L;
                }
                jVar.f4800j.c(jVar.f4801k);
                jVar.m = true;
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e2) {
                throw new RuntimeException(e2);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // p048t.h
    public final void close() {
        if (this.m != null) {
            this.m = null;
            this.f62j.close();
        }
    }

    @Override // p048t.h
    public final Map l() {
        return this.f62j.l();
    }

    @Override // p048t.h
    public final void p(p048t.z zVar) {
        zVar.getClass();
        this.f62j.p(zVar);
    }

    @Override // p037o.InterfaceC0129g
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        this.m.getClass();
        int i4 = this.m.read(bArr, i2, i3);
        if (i4 < 0) {
            return -1;
        }
        return i4;
    }

    @Override // p048t.h
    public final Uri v() {
        return this.f62j.v();
    }
}
