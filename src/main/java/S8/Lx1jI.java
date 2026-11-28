package S8;

import android.content.Context;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.google.gson.Gson;
import com.paytm.network.model.NetworkCustomVolleyError;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI extends Request {
    public final String bBHqyf;
    public DataOutputStream cOkM2;
    public final String ca3iT;
    public final int dNE3s;
    public Map fdmP9GD;
    public Response.ErrorListener gmzPK;
    public Map i2VlO;
    public final String njNibPNp;
    public Gson pz7TsV;
    public Response.Listener vo5p9AUA;
    public Context vskcqLTQ;
    public final String xINpNt2d;
    public final String xnFvJEz;
    public final String zYD7SXW6;
    public Map zigsCJW;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Lx1jI(Context context, String url, Response.ErrorListener errorListener, Response.Listener listener, Map map, Map map2, Map map3, int i10) {
        super(i10, url, errorListener);
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(errorListener, "errorListener");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = Lx1jI.class.getSimpleName();
        this.zYD7SXW6 = "WebKitFormBoundarynrHfHHBqL64QHPve";
        this.xINpNt2d = "multipart/form-data; boundary=WebKitFormBoundarynrHfHHBqL64QHPve";
        this.dNE3s = 50000;
        this.ca3iT = "--";
        this.bBHqyf = "\r\n";
        this.xnFvJEz = "WebKitFormBoundarynrHfHHBqL64QHPve";
        this.vo5p9AUA = listener;
        this.gmzPK = errorListener;
        this.vskcqLTQ = context;
        this.i2VlO = map;
        this.zigsCJW = map2;
        this.fdmP9GD = map3;
        this.pz7TsV = new Gson();
        setRetryPolicy(new DefaultRetryPolicy(50000, 1, 1.0f));
    }

    @Override // com.android.volley.Request
    public void deliverError(VolleyError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Response.ErrorListener errorListener = this.gmzPK;
        if (errorListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mErrorListener");
            errorListener = null;
        }
        errorListener.onErrorResponse(error);
    }

    public final void eszJ2B0a(String str, File file) throws IOException {
        DataOutputStream dataOutputStream = this.cOkM2;
        DataOutputStream dataOutputStream2 = null;
        if (dataOutputStream == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataOutputStream");
            dataOutputStream = null;
        }
        PrintWriter printWriter = new PrintWriter((OutputStream) dataOutputStream, true);
        String name = file != null ? file.getName() : "";
        printWriter.append((CharSequence) ("--" + this.zYD7SXW6)).append((CharSequence) this.bBHqyf);
        printWriter.append((CharSequence) ("Content-Disposition: form-data; name=\"" + str + "\"; filename=\"" + name + "\"")).append((CharSequence) this.bBHqyf);
        String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(name);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Content-Type: ");
        sb2.append(strGuessContentTypeFromName);
        printWriter.append((CharSequence) sb2.toString()).append((CharSequence) this.bBHqyf);
        printWriter.append((CharSequence) "Content-Transfer-Encoding: binary").append((CharSequence) this.bBHqyf);
        printWriter.append((CharSequence) this.bBHqyf);
        printWriter.flush();
        if (file != null) {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[4096];
            while (true) {
                int i10 = fileInputStream.read(bArr);
                if (i10 == -1) {
                    break;
                }
                DataOutputStream dataOutputStream3 = this.cOkM2;
                if (dataOutputStream3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataOutputStream");
                    dataOutputStream3 = null;
                }
                dataOutputStream3.write(bArr, 0, i10);
            }
            DataOutputStream dataOutputStream4 = this.cOkM2;
            if (dataOutputStream4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataOutputStream");
            } else {
                dataOutputStream2 = dataOutputStream4;
            }
            dataOutputStream2.flush();
            fileInputStream.close();
        }
        printWriter.append((CharSequence) this.bBHqyf);
        printWriter.flush();
    }

    @Override // com.android.volley.Request
    public byte[] getBody() {
        Set setEntrySet;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.cOkM2 = new DataOutputStream(byteArrayOutputStream);
        try {
            Map map = this.i2VlO;
            DataOutputStream dataOutputStream = null;
            Iterator it2 = (map == null || (setEntrySet = map.entrySet()) == null) ? null : setEntrySet.iterator();
            Intrinsics.checkNotNull(it2);
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                eszJ2B0a((String) entry.getKey(), (File) entry.getValue());
            }
            DataOutputStream dataOutputStream2 = this.cOkM2;
            if (dataOutputStream2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataOutputStream");
            } else {
                dataOutputStream = dataOutputStream2;
            }
            String str = this.ca3iT;
            dataOutputStream.writeBytes(str + this.xnFvJEz + str + this.bBHqyf);
        } catch (Exception e10) {
            e10.getMessage();
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    @Override // com.android.volley.Request
    public String getBodyContentType() {
        return this.xINpNt2d;
    }

    @Override // com.android.volley.Request
    public Map getHeaders() {
        Map map = this.fdmP9GD;
        if (map == null || Intrinsics.areEqual(map, MapsKt.emptyMap())) {
            map = new HashMap();
        }
        map.put("Connection", "keep-alive");
        map.put("Content-Type", "multipart/form-data; boundary=" + this.zYD7SXW6);
        return map;
    }

    @Override // com.android.volley.Request
    public Response parseNetworkResponse(NetworkResponse networkResponse) {
        String str;
        if (networkResponse != null) {
            try {
                if (networkResponse.statusCode == 410) {
                    int i10 = networkResponse.statusCode;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i10);
                    return Response.error(new NetworkCustomVolleyError(networkResponse, sb2.toString()));
                }
            } catch (UnsupportedEncodingException e10) {
                return Response.error(new ParseError(e10));
            } catch (Exception e11) {
                e11.getMessage();
                return Response.error(new NetworkCustomVolleyError(networkResponse));
            }
        }
        if (networkResponse != null) {
            byte[] data = networkResponse.data;
            Intrinsics.checkNotNullExpressionValue(data, "data");
            Charset charsetForName = Charset.forName(HttpHeaderParser.parseCharset(networkResponse.headers));
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            str = new String(data, charsetForName);
        } else {
            str = null;
        }
        return Response.success(str, getCacheEntry());
    }

    @Override // com.android.volley.Request
    public void deliverResponse(String response) {
        Intrinsics.checkNotNullParameter(response, "response");
        Response.Listener listener = this.vo5p9AUA;
        if (listener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mListener");
            listener = null;
        }
        listener.onResponse(response);
    }
}
