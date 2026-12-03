package C0;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f421d;

    public m(int i2, int i3, long j2, long j3) {
        this.f418a = i2;
        this.f419b = i3;
        this.f420c = j2;
        this.f421d = j3;
    }

    public static m a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            m mVar = new m(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return mVar;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public final void b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f418a);
            dataOutputStream.writeInt(this.f419b);
            dataOutputStream.writeLong(this.f420c);
            dataOutputStream.writeLong(this.f421d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof m)) {
            m mVar = (m) obj;
            if (this.f419b == mVar.f419b && this.f420c == mVar.f420c && this.f418a == mVar.f418a && this.f421d == mVar.f421d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f419b), Long.valueOf(this.f420c), Integer.valueOf(this.f418a), Long.valueOf(this.f421d));
    }
}
