package p012e1;

import T.A;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import java.nio.ByteBuffer;
import p004b1.j;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f2889l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(j jVar, int i2) {
        super(jVar, 0);
        this.f2889l = i2;
    }

    @Override // p012e1.b
    public final Bitmap k(ByteBuffer byteBuffer, A a2) {
        switch (this.f2889l) {
            case 0:
                Bitmap bitmapK = super.k(byteBuffer, a2);
                if (bitmapK != null) {
                    return bitmapK;
                }
                int iRemaining = byteBuffer.remaining();
                byte[] bArr = new byte[iRemaining];
                byteBuffer.get(bArr);
                byteBuffer.rewind();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, iRemaining, options);
                if (a2.f2260c == 0) {
                    return d.c(bitmapDecodeByteArray, a2.f2262e);
                }
                Matrix matrix = new Matrix();
                matrix.postRotate(a2.f2260c);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, true);
                bitmapDecodeByteArray.recycle();
                return d.c(bitmapCreateBitmap, a2.f2262e);
            default:
                return d.c(super.k(byteBuffer, a2), a2.f2262e);
        }
    }
}
