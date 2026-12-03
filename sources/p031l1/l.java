package p031l1;

import java.nio.ByteBuffer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import p012e1.d;

/* JADX INFO: loaded from: classes.dex */
public final class l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f3663a = new l();

    @Override // p031l1.p
    public final ByteBuffer a(Object obj) {
        JSONArray jSONArrayPut = new JSONArray().put(d.N(obj));
        if (jSONArrayPut == null) {
            return null;
        }
        Object objN = d.N(jSONArrayPut);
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

    @Override // p031l1.p
    public final ByteBuffer b(String str, String str2) {
        JSONArray jSONArrayPut = new JSONArray().put("error").put(d.N(str)).put(JSONObject.NULL).put(d.N(str2));
        if (jSONArrayPut == null) {
            return null;
        }
        Object objN = d.N(jSONArrayPut);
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

    @Override // p031l1.p
    public final ByteBuffer c(String str, String str2, Object obj) {
        JSONArray jSONArrayPut = new JSONArray().put(str).put(d.N(str2)).put(d.N(obj));
        if (jSONArrayPut == null) {
            return null;
        }
        Object objN = d.N(jSONArrayPut);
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

    @Override // p031l1.p
    public final ByteBuffer d(n nVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", (String) nVar.f3665j);
            jSONObject.put("args", d.N(nVar.f3666k));
            Object objN = d.N(jSONObject);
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
        } catch (JSONException e2) {
            throw new IllegalArgumentException("Invalid JSON", e2);
        }
    }

    @Override // p031l1.p
    public final n e(ByteBuffer byteBuffer) {
        Object objNextValue;
        Object obj = null;
        try {
            if (byteBuffer == null) {
                objNextValue = null;
            } else {
                try {
                    t.f3672b.getClass();
                    JSONTokener jSONTokener = new JSONTokener(t.c(byteBuffer));
                    objNextValue = jSONTokener.nextValue();
                    if (jSONTokener.more()) {
                        throw new IllegalArgumentException("Invalid JSON");
                    }
                } catch (JSONException e2) {
                    throw new IllegalArgumentException("Invalid JSON", e2);
                }
            }
            if (objNextValue instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) objNextValue;
                Object obj2 = jSONObject.get("method");
                Object objOpt = jSONObject.opt("args");
                if (objOpt != JSONObject.NULL) {
                    obj = objOpt;
                }
                if (obj2 instanceof String) {
                    return new n(obj, (String) obj2);
                }
            }
            throw new IllegalArgumentException("Invalid method call: " + objNextValue);
        } catch (JSONException e3) {
            throw new IllegalArgumentException("Invalid JSON", e3);
        }
    }

    @Override // p031l1.p
    public final Object f(ByteBuffer byteBuffer) {
        try {
            try {
                t.f3672b.getClass();
                JSONTokener jSONTokener = new JSONTokener(t.c(byteBuffer));
                Object objNextValue = jSONTokener.nextValue();
                if (jSONTokener.more()) {
                    throw new IllegalArgumentException("Invalid JSON");
                }
                if (objNextValue instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objNextValue;
                    Object obj = null;
                    if (jSONArray.length() == 1) {
                        Object objOpt = jSONArray.opt(0);
                        if (objOpt == JSONObject.NULL) {
                            return null;
                        }
                        return objOpt;
                    }
                    if (jSONArray.length() == 3) {
                        Object obj2 = jSONArray.get(0);
                        Object objOpt2 = jSONArray.opt(1);
                        Object obj3 = JSONObject.NULL;
                        if (objOpt2 == obj3) {
                            objOpt2 = null;
                        }
                        Object objOpt3 = jSONArray.opt(2);
                        if (objOpt3 != obj3) {
                            obj = objOpt3;
                        }
                        if ((obj2 instanceof String) && (objOpt2 == null || (objOpt2 instanceof String))) {
                            throw new j((String) obj2, (String) objOpt2, obj);
                        }
                    }
                }
                throw new IllegalArgumentException("Invalid envelope: " + objNextValue);
            } catch (JSONException e2) {
                throw new IllegalArgumentException("Invalid JSON", e2);
            }
        } catch (JSONException e3) {
            throw new IllegalArgumentException("Invalid JSON", e3);
        }
    }
}
