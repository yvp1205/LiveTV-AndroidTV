package p031l1;

import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import p012e1.d;

/* JADX INFO: loaded from: classes.dex */
public final class k implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f3662a = new k();

    @Override // p031l1.m
    public final ByteBuffer a(Object obj) {
        if (obj == null) {
            return null;
        }
        Object objN = d.N(obj);
        if (objN instanceof String) {
            t tVar = t.f3672b;
            String strQuote = JSONObject.quote((String) objN);
            tVar.getClass();
            return t.d(strQuote);
        }
        t tVar2 = t.f3672b;
        String string = objN.toString();
        tVar2.getClass();
        return t.d(string);
    }

    @Override // p031l1.m
    public final Object b(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        try {
            t.f3672b.getClass();
            JSONTokener jSONTokener = new JSONTokener(t.c(byteBuffer));
            Object objNextValue = jSONTokener.nextValue();
            if (jSONTokener.more()) {
                throw new IllegalArgumentException("Invalid JSON");
            }
            return objNextValue;
        } catch (JSONException e2) {
            throw new IllegalArgumentException("Invalid JSON", e2);
        }
    }
}
