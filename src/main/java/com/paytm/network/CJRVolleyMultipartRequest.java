package com.paytm.network;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkCustomVolleyError;
import com.paytm.network.utils.BrotliUtils;
import com.paytm.network.utils.GzipUtils;
import com.paytm.network.utils.NetworkModule;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.Reader;
import java.net.URLConnection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class CJRVolleyMultipartRequest extends Request<IJRPaytmDataModel> {
    public static final String TAG = "CJRVolleyMultipartRequest";
    private final String BOUNDARY;
    private final int MY_SOCKET_TIMEOUT_MS;
    private final String boundary;
    private Context context;
    DataOutputStream dataOutputStream;
    Response.ErrorListener errorListener;
    private Map<String, File> file;
    private boolean forceReceiveUiThread;
    private Map<String, String> headerPart;
    private final String lineEnd;
    private IJRPaytmDataModel mDataModel;
    private final Gson mGson;
    private Response.Listener<IJRPaytmDataModel> mListener;
    private final String mMimeType;
    private Map<String, String> mStringPart;
    private final String mUrl;
    private int noOfRetry;
    private final String twoHyphens;
    private String verticalId;

    public CJRVolleyMultipartRequest(Context context, int i10, String str, Response.Listener<IJRPaytmDataModel> listener, Response.ErrorListener errorListener, Map<String, File> map, Map<String, String> map2, Map<String, String> map3, IJRPaytmDataModel iJRPaytmDataModel, String str2, boolean z10) {
        super(i10, str, errorListener);
        this.BOUNDARY = "WebKitFormBoundarynrHfHHBqL64QHPve";
        this.mMimeType = "multipart/form-data; boundary=WebKitFormBoundarynrHfHHBqL64QHPve";
        this.MY_SOCKET_TIMEOUT_MS = 50000;
        this.twoHyphens = "--";
        this.lineEnd = "\r\n";
        this.boundary = "WebKitFormBoundarynrHfHHBqL64QHPve";
        this.noOfRetry = 0;
        this.mListener = listener;
        this.context = context;
        this.file = map;
        this.mStringPart = map2;
        this.headerPart = map3;
        this.errorListener = errorListener;
        this.mDataModel = iJRPaytmDataModel;
        this.verticalId = str2;
        this.forceReceiveUiThread = z10;
        this.mGson = new Gson();
        this.mUrl = str;
        setRetryPolicy(new DefaultRetryPolicy(50000, 1, 1.0f));
    }

    private void addFilePart(String str, File file) throws IOException {
        PrintWriter printWriter = new PrintWriter((OutputStream) this.dataOutputStream, true);
        String name = file != null ? file.getName() : "";
        printWriter.append((CharSequence) "--WebKitFormBoundarynrHfHHBqL64QHPve").append((CharSequence) "\r\n");
        printWriter.append((CharSequence) ("Content-Disposition: form-data; name=\"" + str + "\"; filename=\"" + name + "\"")).append((CharSequence) "\r\n");
        StringBuilder sb2 = new StringBuilder("Content-Type: ");
        sb2.append(URLConnection.guessContentTypeFromName(name));
        printWriter.append((CharSequence) sb2.toString()).append((CharSequence) "\r\n");
        printWriter.append((CharSequence) "Content-Transfer-Encoding: binary").append((CharSequence) "\r\n");
        printWriter.append((CharSequence) "\r\n");
        printWriter.flush();
        if (file != null) {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[4096];
            while (true) {
                int i10 = fileInputStream.read(bArr);
                if (i10 == -1) {
                    break;
                } else {
                    this.dataOutputStream.write(bArr, 0, i10);
                }
            }
            this.dataOutputStream.flush();
            fileInputStream.close();
        }
        printWriter.append((CharSequence) "\r\n");
        printWriter.flush();
    }

    private void buildPart(String str, String str2) throws IOException {
        this.dataOutputStream.writeBytes("--WebKitFormBoundarynrHfHHBqL64QHPve\r\n");
        this.dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"" + str + "\"\r\n");
        this.dataOutputStream.writeBytes("Content-Type: text/plain; charset=UTF-8\r\n");
        this.dataOutputStream.writeBytes("\r\n");
        this.dataOutputStream.writeBytes(str2 + "\r\n");
    }

    @Override // com.android.volley.Request
    public void addMarker(String str) {
        super.addMarker(str);
        if (str.contains("-retry [timeout=")) {
            this.noOfRetry++;
        }
    }

    @Override // com.android.volley.Request
    public void deliverError(VolleyError volleyError) {
        this.errorListener.onErrorResponse(volleyError);
    }

    @Override // com.android.volley.Request
    public byte[] getBody() throws AuthFailureError {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            for (Map.Entry<String, String> entry : this.mStringPart.entrySet()) {
                buildPart(entry.getKey(), entry.getValue());
            }
            for (Map.Entry<String, File> entry2 : this.file.entrySet()) {
                addFilePart(entry2.getKey(), entry2.getValue());
            }
            this.dataOutputStream.writeBytes("--WebKitFormBoundarynrHfHHBqL64QHPve--\r\n");
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.android.volley.Request
    public String getBodyContentType() {
        return "multipart/form-data; boundary=WebKitFormBoundarynrHfHHBqL64QHPve";
    }

    @Override // com.android.volley.Request
    public Map<String, String> getHeaders() throws AuthFailureError {
        Map<String, String> map = this.headerPart;
        if (map == null || map.equals(Collections.EMPTY_MAP)) {
            map = new HashMap<>();
        }
        map.put("Connection", "keep-alive");
        map.put("Content-Type", "multipart/form-data; boundary=WebKitFormBoundarynrHfHHBqL64QHPve");
        return map;
    }

    public int getNoOfRetry() {
        return this.noOfRetry;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0171  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.volley.Request
    public Response<IJRPaytmDataModel> parseNetworkResponse(NetworkResponse networkResponse) {
        String str;
        String str2;
        networkResponse.headers.get("Content-Encoding");
        byte[] bArr = networkResponse.data;
        if (bArr != null) {
            new String(bArr);
        }
        int i10 = networkResponse.statusCode;
        getUrl();
        NetworkCustomVolleyError networkCustomVolleyError = new NetworkCustomVolleyError("parsing_error", networkResponse);
        String string = this.context.getResources().getString(W5.N1vNRFSd.message_error_data_display);
        try {
            if (!TextUtils.isEmpty(this.mUrl)) {
                string = string + "(" + Uri.parse(this.mUrl).buildUpon().clearQuery().toString() + ")";
            }
        } catch (Exception unused) {
        }
        String string2 = this.context.getResources().getString(W5.N1vNRFSd.parse_error_title);
        String string3 = this.context.getResources().getString(W5.N1vNRFSd.parse_error_body);
        networkCustomVolleyError.setmAlertTitle(this.context.getResources().getString(W5.N1vNRFSd.error_data_display));
        networkCustomVolleyError.setAlertMessage(string);
        networkCustomVolleyError.setUrl(this.mUrl);
        try {
            string2 = networkResponse.headers.get("Content-Encoding");
            byte[] bArr2 = networkResponse.data;
            try {
                if (bArr2 == null) {
                    throw new IllegalArgumentException("");
                }
                try {
                    if (TextUtils.isEmpty(string2)) {
                        str2 = new String(networkResponse.data);
                    } else if (string2.equals("gzip")) {
                        str2 = GzipUtils.convertString(GzipUtils.convertReader(networkResponse.data));
                    } else if (string2.equals("br")) {
                        Reader readerConvertReader = BrotliUtils.convertReader(networkResponse.data);
                        Objects.requireNonNull(readerConvertReader);
                        str2 = BrotliUtils.convertString(readerConvertReader);
                    } else {
                        str2 = new String(networkResponse.data);
                    }
                    if (HttpStatusCodes.isSuccess(i10) || i10 == 304) {
                        com.paytm.network.model.NetworkResponse response = NetworkModule.getResponse(networkResponse);
                        this.mDataModel.setNetworkResponse(response);
                        IJRPaytmDataModel response2 = this.mDataModel.parseResponse(str2, this.mGson);
                        this.mDataModel = response2;
                        response2.setNetworkResponse(response);
                        if (!this.forceReceiveUiThread) {
                            this.mListener.onResponse(this.mDataModel);
                        }
                        return Response.success(this.mDataModel, HttpHeaderParser.parseCacheHeaders(networkResponse));
                    }
                } catch (OutOfMemoryError e10) {
                    HashMap<String, String> map = new HashMap<>();
                    map.put("exception_name", "out_of_memory_exception");
                    map.put("retryCount", String.valueOf(this.noOfRetry));
                    if (NetworkModule.getErrorListner() != null) {
                        try {
                            NetworkModule.getErrorListner().onApiError(this.context, i10, this.mUrl, "", networkCustomVolleyError.getMessage(), networkCustomVolleyError.getNetworkTimeMs(), CJRCommonNetworkCall.UserFacing.SILENT, map, this.verticalId, null, getHeaders());
                        } catch (Exception e11) {
                            e = e11;
                            str = string3;
                            if ((e instanceof JsonParseException) || (e instanceof JSONException)) {
                                networkCustomVolleyError.setmAlertTitle(string2);
                                networkCustomVolleyError.setAlertMessage(str);
                                networkCustomVolleyError.setErrorType(NetworkCustomError.ErrorType.ParsingError);
                            }
                            return Response.error(networkCustomVolleyError);
                        }
                    }
                    throw e10;
                }
            } catch (Exception e12) {
                e = e12;
                str = bArr2;
                if (e instanceof JsonParseException) {
                    networkCustomVolleyError.setmAlertTitle(string2);
                    networkCustomVolleyError.setAlertMessage(str);
                    networkCustomVolleyError.setErrorType(NetworkCustomError.ErrorType.ParsingError);
                } else {
                    networkCustomVolleyError.setmAlertTitle(string2);
                    networkCustomVolleyError.setAlertMessage(str);
                    networkCustomVolleyError.setErrorType(NetworkCustomError.ErrorType.ParsingError);
                }
            }
        } catch (Exception e13) {
            e = e13;
        }
        return Response.error(networkCustomVolleyError);
    }

    @Override // com.android.volley.Request
    public void deliverResponse(IJRPaytmDataModel iJRPaytmDataModel) {
        this.mListener.onResponse(iJRPaytmDataModel);
    }
}
