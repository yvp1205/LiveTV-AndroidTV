package H;

import android.os.Handler;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class A implements P.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DataInputStream f655j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final D.g f656k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile boolean f657l;
    public final /* synthetic */ C m;

    public A(C c2, InputStream inputStream) {
        this.m = c2;
        this.f655j = new DataInputStream(inputStream);
        D.g gVar = new D.g();
        gVar.f451c = new ArrayList();
        gVar.f449a = 1;
        this.f656k = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a3  */
    @Override // P.l
    public final void d() throws IOException {
        String str;
        while (!this.f657l) {
            byte b2 = this.f655j.readByte();
            if (b2 == 36) {
                int unsignedByte = this.f655j.readUnsignedByte();
                int unsignedShort = this.f655j.readUnsignedShort();
                byte[] bArr = new byte[unsignedShort];
                this.f655j.readFully(bArr, 0, unsignedShort);
                M m = (M) this.m.f664l.get(Integer.valueOf(unsignedByte));
                if (m != null && !this.m.f666o) {
                    m.f719n.add(bArr);
                }
            } else if (this.m.f666o) {
                continue;
            } else {
                C.d dVar = this.m.f662j;
                D.g gVar = this.f656k;
                DataInputStream dataInputStream = this.f655j;
                gVar.getClass();
                S0.I iA = gVar.a(D.g.b(b2, dataInputStream));
                while (iA == null) {
                    if (gVar.f449a == 3) {
                        long j2 = gVar.f450b;
                        if (j2 <= 0) {
                            throw new IllegalStateException("Expects a greater than zero Content-Length.");
                        }
                        int iK = p000a.a.k(j2);
                        p044r.k.g(iK != -1);
                        byte[] bArr2 = new byte[iK];
                        dataInputStream.readFully(bArr2, 0, iK);
                        ArrayList arrayList = (ArrayList) gVar.f451c;
                        p044r.k.g(gVar.f449a == 3);
                        if (iK > 0) {
                            int i2 = iK - 1;
                            if (bArr2[i2] == 10) {
                                if (iK > 1) {
                                    int i3 = iK - 2;
                                    if (bArr2[i3] == 13) {
                                        str = new String(bArr2, 0, i3, C.f661p);
                                    } else {
                                        str = new String(bArr2, 0, i2, C.f661p);
                                    }
                                } else {
                                    str = new String(bArr2, 0, i2, C.f661p);
                                }
                                arrayList.add(str);
                                iA = S0.I.j(arrayList);
                                ((ArrayList) gVar.f451c).clear();
                                gVar.f449a = 1;
                                gVar.f450b = 0L;
                            }
                        }
                        throw new IllegalArgumentException("Message body is empty or does not end with a LF.");
                    }
                    iA = gVar.a(D.g.b(dataInputStream.readByte(), dataInputStream));
                }
                ((Handler) dVar.f275k).post(new B.p(2, dVar, iA));
            }
        }
    }

    @Override // P.l
    public final void w() {
        this.f657l = true;
    }
}
