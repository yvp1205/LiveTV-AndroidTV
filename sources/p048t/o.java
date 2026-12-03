package p048t;

import B.z;
import S0.e0;
import T0.b;
import android.net.Uri;
import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import p031l1.n;
import p044r.k;
import p044r.w;

/* JADX INFO: loaded from: classes.dex */
public final class o extends c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f4825n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f4826o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f4827p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f4828q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final n f4829r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final n f4830s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public k f4831t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public HttpURLConnection f4832u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public InputStream f4833v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4834w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4835x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f4836y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f4837z;

    public o(String str, int i2, int i3, boolean z2, n nVar) {
        super(true);
        this.f4828q = str;
        this.f4826o = i2;
        this.f4827p = i3;
        this.f4825n = z2;
        this.f4829r = nVar;
        this.f4830s = new n(5);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0106  */
    @Override // p048t.h
    public final long c(k kVar) throws s {
        boolean z2;
        long j2;
        HttpURLConnection httpURLConnection;
        this.f4831t = kVar;
        this.f4837z = 0L;
        this.f4836y = 0L;
        f();
        try {
            HttpURLConnection httpURLConnectionR = r(kVar);
            long j3 = kVar.f4809e;
            long j4 = kVar.f4810f;
            this.f4832u = httpURLConnectionR;
            this.f4835x = httpURLConnectionR.getResponseCode();
            httpURLConnectionR.getResponseMessage();
            int i2 = this.f4835x;
            long jMax = -1;
            if (i2 < 200 || i2 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionR.getHeaderFields();
                if (this.f4835x == 416) {
                    String headerField = httpURLConnectionR.getHeaderField("Content-Range");
                    Pattern pattern = v.f4843a;
                    if (TextUtils.isEmpty(headerField)) {
                        j2 = -1;
                        z2 = true;
                    } else {
                        Matcher matcher = v.f4844b.matcher(headerField);
                        z2 = true;
                        if (matcher.matches()) {
                            String strGroup = matcher.group(1);
                            strGroup.getClass();
                            j2 = Long.parseLong(strGroup);
                        } else {
                            j2 = -1;
                        }
                    }
                    if (j3 == j2) {
                        this.f4834w = z2;
                        i(kVar);
                        if (j4 != -1) {
                            return j4;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionR.getErrorStream();
                try {
                    if (errorStream != null) {
                        b.b(errorStream);
                    } else {
                        int i3 = w.f4543a;
                    }
                } catch (IOException unused) {
                    int i4 = w.f4543a;
                }
                k();
                throw new u(this.f4835x, this.f4835x == 416 ? new i(2008) : null, headerFields);
            }
            httpURLConnectionR.getContentType();
            if (this.f4835x != 200 || j3 == 0) {
                j3 = 0;
            }
            boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnectionR.getHeaderField("Content-Encoding"));
            if (zEqualsIgnoreCase) {
                httpURLConnection = httpURLConnectionR;
                this.f4836y = j4;
            } else if (j4 != -1) {
                this.f4836y = j4;
                httpURLConnection = httpURLConnectionR;
            } else {
                String headerField2 = httpURLConnectionR.getHeaderField("Content-Length");
                String headerField3 = httpURLConnectionR.getHeaderField("Content-Range");
                Pattern pattern2 = v.f4843a;
                if (!TextUtils.isEmpty(headerField2)) {
                    try {
                        jMax = Long.parseLong(headerField2);
                    } catch (NumberFormatException unused2) {
                        k.k("HttpUtil", "Unexpected Content-Length [" + headerField2 + "]");
                    }
                }
                if (TextUtils.isEmpty(headerField3)) {
                    httpURLConnection = httpURLConnectionR;
                } else {
                    Matcher matcher2 = v.f4843a.matcher(headerField3);
                    if (matcher2.matches()) {
                        try {
                            String strGroup2 = matcher2.group(2);
                            strGroup2.getClass();
                            long j5 = Long.parseLong(strGroup2);
                            String strGroup3 = matcher2.group(1);
                            strGroup3.getClass();
                            httpURLConnection = httpURLConnectionR;
                            long j6 = (j5 - Long.parseLong(strGroup3)) + 1;
                            if (jMax < 0) {
                                jMax = j6;
                            } else if (jMax != j6) {
                                try {
                                    k.w("HttpUtil", "Inconsistent headers [" + headerField2 + "] [" + headerField3 + "]");
                                    jMax = Math.max(jMax, j6);
                                } catch (NumberFormatException unused3) {
                                    k.k("HttpUtil", "Unexpected Content-Range [" + headerField3 + "]");
                                }
                            }
                        } catch (NumberFormatException unused4) {
                            httpURLConnection = httpURLConnectionR;
                        }
                    } else {
                        httpURLConnection = httpURLConnectionR;
                    }
                }
                this.f4836y = jMax != jMax ? jMax - j3 : -1L;
            }
            try {
                this.f4833v = httpURLConnection.getInputStream();
                if (zEqualsIgnoreCase) {
                    this.f4833v = new GZIPInputStream(this.f4833v);
                }
                this.f4834w = true;
                i(kVar);
                try {
                    s(j3);
                    return this.f4836y;
                } catch (IOException e2) {
                    k();
                    if (e2 instanceof s) {
                        throw ((s) e2);
                    }
                    throw new s(e2, 2000, 1);
                }
            } catch (IOException e3) {
                k();
                throw new s(e3, 2000, 1);
            }
        } catch (IOException e4) {
            k();
            throw s.a(e4, 1);
        }
    }

    @Override // p048t.h
    public final void close() {
        try {
            InputStream inputStream = this.f4833v;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e2) {
                    int i2 = w.f4543a;
                    throw new s(e2, 2000, 3);
                }
            }
            this.f4833v = null;
            k();
            if (this.f4834w) {
                this.f4834w = false;
                b();
            }
            this.f4832u = null;
            this.f4831t = null;
        } catch (Throwable th) {
            this.f4833v = null;
            k();
            if (this.f4834w) {
                this.f4834w = false;
                b();
            }
            this.f4832u = null;
            this.f4831t = null;
            throw th;
        }
    }

    public final void k() {
        HttpURLConnection httpURLConnection = this.f4832u;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e2) {
                k.l("DefaultHttpDataSource", "Unexpected error while disconnecting", e2);
            }
        }
    }

    @Override // p048t.h
    public final Map l() {
        HttpURLConnection httpURLConnection = this.f4832u;
        return httpURLConnection == null ? e0.f2199p : new n(httpURLConnection.getHeaderFields());
    }

    public final URL m(URL url, String str) throws s {
        if (str == null) {
            throw new s("Null location redirect", 2001);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new s(z.i("Unsupported protocol redirect: ", protocol), 2001);
            }
            if (this.f4825n || protocol.equals(url.getProtocol())) {
                return url2;
            }
            throw new s("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", 2001);
        } catch (MalformedURLException e2) {
            throw new s(e2, 2001, 1);
        }
    }

    public final HttpURLConnection n(URL url, int i2, byte[] bArr, long j2, long j3, boolean z2, boolean z3, Map map) throws IOException {
        String string;
        String str;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f4826o);
        httpURLConnection.setReadTimeout(this.f4827p);
        HashMap map2 = new HashMap();
        n nVar = this.f4829r;
        if (nVar != null) {
            map2.putAll(nVar.m());
        }
        map2.putAll(this.f4830s.m());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        Pattern pattern = v.f4843a;
        if (j2 == 0 && j3 == -1) {
            string = null;
        } else {
            StringBuilder sb = new StringBuilder("bytes=");
            sb.append(j2);
            sb.append("-");
            if (j3 != -1) {
                sb.append((j2 + j3) - 1);
            }
            string = sb.toString();
        }
        if (string != null) {
            httpURLConnection.setRequestProperty("Range", string);
        }
        String str2 = this.f4828q;
        if (str2 != null) {
            httpURLConnection.setRequestProperty("User-Agent", str2);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z2 ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z3);
        httpURLConnection.setDoOutput(bArr != null);
        int i3 = k.f4804i;
        if (i2 == 1) {
            str = "GET";
        } else if (i2 == 2) {
            str = "POST";
        } else {
            if (i2 != 3) {
                throw new IllegalStateException();
            }
            str = "HEAD";
        }
        httpURLConnection.setRequestMethod(str);
        if (bArr == null) {
            httpURLConnection.connect();
            return httpURLConnection;
        }
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        httpURLConnection.connect();
        OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnection;
    }

    public final HttpURLConnection r(k kVar) throws IOException {
        URL url = new URL(kVar.f4805a.toString());
        int i2 = kVar.f4806b;
        byte[] bArr = kVar.f4807c;
        long j2 = kVar.f4809e;
        long j3 = kVar.f4810f;
        int i3 = 1;
        int i4 = 0;
        boolean z2 = (kVar.f4812h & 1) == 1;
        if (!this.f4825n) {
            return n(url, i2, bArr, j2, j3, z2, true, kVar.f4808d);
        }
        while (true) {
            int i5 = i4 + 1;
            if (i4 > 20) {
                throw new s(new NoRouteToHostException(z.h("Too many redirects: ", i5)), 2001, 1);
            }
            HttpURLConnection httpURLConnectionN = n(url, i2, bArr, j2, j3, z2, false, kVar.f4808d);
            int responseCode = httpURLConnectionN.getResponseCode();
            String headerField = httpURLConnectionN.getHeaderField("Location");
            if ((i2 == i3 || i2 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionN.disconnect();
                url = m(url, headerField);
            } else {
                if (i2 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionN;
                }
                httpURLConnectionN.disconnect();
                url = m(url, headerField);
                bArr = null;
                i2 = 1;
            }
            i4 = i5;
            i3 = 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[Catch: IOException -> 0x0032, TRY_LEAVE, TryCatch #0 {IOException -> 0x0032, blocks: (B:5:0x0004, B:7:0x000d, B:10:0x0017, B:11:0x001d, B:14:0x0028), top: B:19:0x0004 }] */
    @Override // p037o.InterfaceC0129g
    public final int read(byte[] bArr, int i2, int i3) throws s {
        int i4;
        if (i3 == 0) {
            return 0;
        }
        try {
            long j2 = this.f4836y;
            if (j2 != -1) {
                long j3 = j2 - this.f4837z;
                if (j3 != 0) {
                    i3 = (int) Math.min(i3, j3);
                    InputStream inputStream = this.f4833v;
                    int i5 = w.f4543a;
                    i4 = inputStream.read(bArr, i2, i3);
                    if (i4 != -1) {
                        this.f4837z += (long) i4;
                        a(i4);
                        return i4;
                    }
                }
            } else {
                InputStream inputStream2 = this.f4833v;
                int i6 = w.f4543a;
                i4 = inputStream2.read(bArr, i2, i3);
                if (i4 != -1) {
                    this.f4837z += (long) i4;
                    a(i4);
                    return i4;
                }
            }
            return -1;
        } catch (IOException e2) {
            int i7 = w.f4543a;
            throw s.a(e2, 2);
        }
    }

    public final void s(long j2) throws IOException {
        if (j2 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j2 > 0) {
            int iMin = (int) Math.min(j2, 4096);
            InputStream inputStream = this.f4833v;
            int i2 = w.f4543a;
            int i3 = inputStream.read(bArr, 0, iMin);
            if (Thread.currentThread().isInterrupted()) {
                throw new s(new InterruptedIOException(), 2000, 1);
            }
            if (i3 == -1) {
                throw new s();
            }
            j2 -= (long) i3;
            a(i3);
        }
    }

    @Override // p048t.h
    public final Uri v() {
        HttpURLConnection httpURLConnection = this.f4832u;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        k kVar = this.f4831t;
        if (kVar != null) {
            return kVar.f4805a;
        }
        return null;
    }
}
