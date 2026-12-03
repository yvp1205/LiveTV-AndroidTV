package p017g0;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p037o.B;

/* JADX INFO: loaded from: classes.dex */
public final class a extends p000a.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Pattern f2932q = Pattern.compile("(.+?)='(.*?)';", 32);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final CharsetDecoder f2933o = StandardCharsets.UTF_8.newDecoder();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final CharsetDecoder f2934p = StandardCharsets.ISO_8859_1.newDecoder();

    @Override // p000a.a
    public final B p(p006c0.a aVar, ByteBuffer byteBuffer) {
        String string;
        CharsetDecoder charsetDecoder = this.f2934p;
        CharsetDecoder charsetDecoder2 = this.f2933o;
        String str = null;
        try {
            string = charsetDecoder2.decode(byteBuffer).toString();
            charsetDecoder2.reset();
            byteBuffer.rewind();
        } catch (CharacterCodingException unused) {
            charsetDecoder2.reset();
            byteBuffer.rewind();
            try {
                String string2 = charsetDecoder.decode(byteBuffer).toString();
                charsetDecoder.reset();
                byteBuffer.rewind();
                string = string2;
            } catch (CharacterCodingException unused2) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                string = null;
            } catch (Throwable th) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                throw th;
            }
        } catch (Throwable th2) {
            charsetDecoder2.reset();
            byteBuffer.rewind();
            throw th2;
        }
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        if (string == null) {
            return new B(new c(null, null, bArr));
        }
        Matcher matcher = f2932q.matcher(string);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strS = p000a.a.S(strGroup);
                strS.getClass();
                if (strS.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strS.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new B(new c(str, str2, bArr));
    }
}
