package S8;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.URLUtil;
import android.widget.Toast;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.imageupload.croptool.PBCropImageView;
import com.paytmbank.imageupload.croptool.d;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class EY5bX extends net.one97.paytm.phoenix.core.AAnYcst implements LNd998w, Response.Listener, Response.ErrorListener {
    public final int bBHqyf;
    public final String cOkM2;
    public ProgressDialog ca3iT;
    public int dNE3s;
    public final int fdmP9GD;
    public Fi.RFQ3AA8 gmzPK;
    public Uri i2VlO;
    public H5Event njNibPNp;
    public final int pz7TsV;
    public Activity vo5p9AUA;
    public final int vskcqLTQ;
    public final int xINpNt2d;
    public final String xnFvJEz;
    public Context zYD7SXW6;
    public String zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AsyncTask {
        public final boolean aXYSYCVY;
        public final Boolean eLbhX59K;
        public final EY5bX eszJ2B0a;

        public MY3jR(EY5bX signatureUploadPlugin, boolean z10, Boolean bool) {
            Intrinsics.checkNotNullParameter(signatureUploadPlugin, "signatureUploadPlugin");
            this.eszJ2B0a = signatureUploadPlugin;
            this.aXYSYCVY = z10;
            this.eLbhX59K = bool;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(String str) throws JSONException {
            super.onPostExecute(str);
            if (StringsKt.equals$default(str, "SUCCESS", false, 2, null)) {
                EY5bX eY5bX = this.eszJ2B0a;
                if (eY5bX != null) {
                    eY5bX.eTQUrp();
                    return;
                }
                return;
            }
            EY5bX eY5bX2 = this.eszJ2B0a;
            if (eY5bX2 != null) {
                EY5bX.jAM6dcNA(eY5bX2, null, 1, null);
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public String doInBackground(String... params) {
            Intrinsics.checkNotNullParameter(params, "params");
            if (TextUtils.isEmpty(params[0])) {
                return "FAILURE";
            }
            AXWzg4r.eszJ2B0a(params[0]);
            return "SUCCESS";
        }
    }

    public EY5bX() {
        super("kycImageUpload");
        this.xINpNt2d = 701;
        this.fdmP9GD = 702;
        this.vskcqLTQ = 703;
        this.pz7TsV = 7150;
        this.bBHqyf = 60000;
        this.xnFvJEz = "Keep-Alive";
        this.cOkM2 = "Connection";
    }

    public static final void eImdmIyv(EY5bX eY5bX) throws Throwable {
        eY5bX.mK94T();
    }

    public static /* synthetic */ void jAM6dcNA(EY5bX eY5bX, String str, int i10, Object obj) throws JSONException {
        if ((i10 & 1) != 0) {
            str = null;
        }
        eY5bX.b(str);
    }

    public final void b(String str) throws JSONException {
        sMxPLer(false);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", SDKConstants.FALSE);
        if (str != null) {
            jSONObject.put("data", str);
        }
        Fi.RFQ3AA8 rfq3aa8 = this.gmzPK;
        H5Event h5Event = null;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBridgeContext");
            rfq3aa8 = null;
        }
        H5Event h5Event2 = this.njNibPNp;
        if (h5Event2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ev");
        } else {
            h5Event = h5Event2;
        }
        rfq3aa8.zDWsfFRp(h5Event, jSONObject);
    }

    public final void bsO5Vo(Integer num, String str) throws JSONException {
        sMxPLer(false);
        if (num == null || num.intValue() != 200) {
            b(str);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", "true");
        JSONObject jSONObject2 = new JSONObject(str);
        String str2 = this.zigsCJW;
        H5Event h5Event = null;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filepath");
            str2 = null;
        }
        jSONObject2.put("imagepreview", yxejkub(str2));
        jSONObject.put(pdEt.xcJDUCYYHj, jSONObject2);
        Fi.RFQ3AA8 rfq3aa8 = this.gmzPK;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBridgeContext");
            rfq3aa8 = null;
        }
        H5Event h5Event2 = this.njNibPNp;
        if (h5Event2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ev");
        } else {
            h5Event = h5Event2;
        }
        rfq3aa8.zDWsfFRp(h5Event, jSONObject);
    }

    public final void c1pvtY() {
        try {
            ProgressDialog progressDialog = this.ca3iT;
            if (progressDialog != null) {
                Intrinsics.checkNotNull(progressDialog);
                if (progressDialog.isShowing()) {
                    if (this.vo5p9AUA == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("activity");
                    }
                    Activity activity = this.vo5p9AUA;
                    if (activity == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("activity");
                        activity = null;
                    }
                    if (activity.isFinishing()) {
                        return;
                    }
                    ProgressDialog progressDialog2 = this.ca3iT;
                    Intrinsics.checkNotNull(progressDialog2);
                    progressDialog2.dismiss();
                    this.ca3iT = null;
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // S8.LNd998w
    public void callBack(int i10, Intent intent) throws JSONException {
        d.b bVarZDWsfFRp = d.zDWsfFRp(intent);
        Context context = null;
        if (i10 != -1) {
            jAM6dcNA(this, null, 1, null);
            return;
        }
        if (intent == null) {
            jAM6dcNA(this, null, 1, null);
            Activity activity = this.vo5p9AUA;
            if (activity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
                activity = null;
            }
            Activity activity2 = this.vo5p9AUA;
            if (activity2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
            } else {
                context = activity2;
            }
            Toast.makeText(activity, context.getString(VI3TfJlk.kyc_something_wrong_try_again), 1).show();
            return;
        }
        if (bVarZDWsfFRp == null) {
            jAM6dcNA(this, null, 1, null);
            Activity activity3 = this.vo5p9AUA;
            if (activity3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
                activity3 = null;
            }
            Activity activity4 = this.vo5p9AUA;
            if (activity4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
            } else {
                context = activity4;
            }
            Toast.makeText(activity3, context.getString(VI3TfJlk.kyc_something_wrong_try_again), 1).show();
            return;
        }
        if (StringsKt.equals(Environment.getExternalStorageState(), "mounted", true)) {
            Context context2 = this.zYD7SXW6;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            } else {
                context = context2;
            }
            String strValueOf = String.valueOf(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES));
            if (new File(strValueOf).exists()) {
                File file = new File(strValueOf);
                Iterator it2 = ArrayIteratorKt.iterator(file.listFiles());
                while (it2.hasNext()) {
                    File file2 = (File) it2.next();
                    if (StringsKt.equals(file2.getName(), "picture.jpg", true)) {
                        file = file2;
                        break;
                    }
                }
                oyaOvpOs(Uri.fromFile(new File(file.getAbsolutePath())));
                this.zigsCJW = file.getAbsolutePath();
                new MY3jR(this, true, Boolean.valueOf(this.dNE3s == this.vskcqLTQ)).execute(file.getAbsolutePath());
            }
        }
    }

    public final void eTQUrp() {
        sMxPLer(true);
        new Thread(new Runnable() { // from class: S8.ZKBAd
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                EY5bX.eImdmIyv(this.njNibPNp);
            }
        }).start();
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidEvent(event, bridgeContext)) {
            return false;
        }
        this.gmzPK = bridgeContext;
        this.njNibPNp = event;
        if (event.getActivity() == null) {
            return false;
        }
        Activity activity = event.getActivity();
        Intrinsics.checkNotNull(activity);
        this.vo5p9AUA = activity;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            activity = null;
        }
        this.zYD7SXW6 = activity.getBaseContext();
        N1vNRFSd.eLbhX59K().aXYSYCVY(this);
        event.getParams();
        mTWLV();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0173 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0167 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void mK94T() throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream fileInputStream;
        try {
            H5Event h5Event = this.njNibPNp;
            if (h5Event == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ev");
                h5Event = null;
            }
            JSONObject params = h5Event.getParams();
            String string = params != null ? params.getString("url") : null;
            H5Event h5Event2 = this.njNibPNp;
            if (h5Event2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ev");
                h5Event2 = null;
            }
            JSONObject params2 = h5Event2.getParams();
            String string2 = params2 != null ? params2.getString(SFAsyncDataSourceManager.DESTINATION_HEADER) : null;
            if (URLUtil.isValidUrl(string) && !URLUtil.isHttpUrl(string)) {
                URL url = new URL(string);
                url.toString();
                URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection());
                Intrinsics.checkNotNull(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setConnectTimeout(this.bBHqyf);
                httpURLConnection.setRequestProperty(this.cOkM2, this.xnFvJEz);
                try {
                    if (!TextUtils.isEmpty(string2)) {
                        JSONObject jSONObject = new JSONObject(string2);
                        Iterator<String> itKeys = jSONObject.keys();
                        while (true) {
                            Intrinsics.checkNotNull(itKeys);
                            if (!itKeys.hasNext()) {
                                break;
                            }
                            String next = itKeys.next();
                            httpURLConnection.setRequestProperty(next, jSONObject.optString(next));
                        }
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
                String str = this.zigsCJW;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filepath");
                    str = null;
                }
                File file = new File(str);
                if (!file.exists()) {
                    throw new FileNotFoundException();
                }
                if (file.length() > 512000) {
                    String str2 = this.zigsCJW;
                    if (str2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filepath");
                        str2 = null;
                    }
                    Qq2TyU2J.eszJ2B0a(str2);
                }
                try {
                    byte[] bArr = new byte[4096];
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        try {
                            fileInputStream = new FileInputStream(file);
                            while (true) {
                                try {
                                    try {
                                        int i10 = fileInputStream.read(bArr);
                                        if (i10 == -1) {
                                            try {
                                                break;
                                            } catch (IOException unused) {
                                                throw new IOException();
                                            }
                                        }
                                        byteArrayOutputStream.write(bArr, 0, i10);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (byteArrayOutputStream != null) {
                                            try {
                                                byteArrayOutputStream.close();
                                            } catch (IOException unused2) {
                                                throw new IOException();
                                            }
                                        }
                                        if (fileInputStream != null) {
                                            try {
                                                fileInputStream.close();
                                            } catch (IOException unused3) {
                                                throw new IOException();
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (IOException unused4) {
                                    throw new IOException();
                                }
                                th = th2;
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                                throw th;
                            }
                            byteArrayOutputStream.close();
                            try {
                                fileInputStream.close();
                                httpURLConnection.getOutputStream().write(byteArrayOutputStream.toByteArray());
                                int responseCode = httpURLConnection.getResponseCode();
                                if (responseCode != 200) {
                                    if (responseCode == 400) {
                                        jAM6dcNA(this, null, 1, null);
                                        return;
                                    } else {
                                        jAM6dcNA(this, null, 1, null);
                                        System.out.getClass();
                                        return;
                                    }
                                }
                                try {
                                    BufferedInputStream bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                    for (int i11 = bufferedInputStream.read(); i11 != -1; i11 = bufferedInputStream.read()) {
                                        byteArrayOutputStream2.write(i11);
                                    }
                                    bsO5Vo(Integer.valueOf(responseCode), byteArrayOutputStream2.toString("UTF-8").toString());
                                    return;
                                } catch (Exception unused5) {
                                    bsO5Vo(Integer.valueOf(responseCode), "{responseCode: \"200\"}");
                                    return;
                                }
                            } catch (IOException unused6) {
                                throw new IOException();
                            }
                        } catch (IOException unused7) {
                            fileInputStream = null;
                        } catch (Throwable th3) {
                            th = th3;
                            fileInputStream = null;
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            throw th;
                        }
                    } catch (FileNotFoundException unused8) {
                        throw new FileNotFoundException();
                    }
                } catch (IOException unused9) {
                    byteArrayOutputStream = null;
                    fileInputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    byteArrayOutputStream = null;
                    fileInputStream = null;
                }
            }
            jAM6dcNA(this, null, 1, null);
        } catch (FileNotFoundException unused10) {
            jAM6dcNA(this, null, 1, null);
        }
    }

    public final void mTWLV() {
        Context context = this.zYD7SXW6;
        Activity activity = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        d.MY3jR mY3jRZDWsfFRp = d.eLbhX59K(null).eLbhX59K(PBCropImageView.RFQ3AA8.ON).zDWsfFRp(String.valueOf(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES)));
        Activity activity2 = this.vo5p9AUA;
        if (activity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
        } else {
            activity = activity2;
        }
        mY3jRZDWsfFRp.ivfTYNl(activity, this.pz7TsV);
    }

    @Override // com.android.volley.Response.ErrorListener
    public void onErrorResponse(VolleyError volleyError) throws JSONException {
        jAM6dcNA(this, null, 1, null);
    }

    public final void oyaOvpOs(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<set-?>");
        this.i2VlO = uri;
    }

    public final void rtsRj(Context context, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (context == null && this.vo5p9AUA == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
        }
        ProgressDialog progressDialog = this.ca3iT;
        if (progressDialog != null) {
            Intrinsics.checkNotNull(progressDialog);
            if (progressDialog.isShowing()) {
                return;
            }
        }
        ProgressDialog progressDialog2 = new ProgressDialog(context);
        this.ca3iT = progressDialog2;
        try {
            Intrinsics.checkNotNull(progressDialog2);
            progressDialog2.setProgressStyle(0);
            ProgressDialog progressDialog3 = this.ca3iT;
            Intrinsics.checkNotNull(progressDialog3);
            progressDialog3.setMessage(message);
            ProgressDialog progressDialog4 = this.ca3iT;
            Intrinsics.checkNotNull(progressDialog4);
            progressDialog4.setCancelable(false);
            ProgressDialog progressDialog5 = this.ca3iT;
            Intrinsics.checkNotNull(progressDialog5);
            progressDialog5.setCanceledOnTouchOutside(false);
            ProgressDialog progressDialog6 = this.ca3iT;
            Intrinsics.checkNotNull(progressDialog6);
            progressDialog6.show();
        } catch (Exception unused) {
        }
    }

    public final void sMxPLer(boolean z10) {
        if (!z10) {
            c1pvtY();
            return;
        }
        Activity activity = this.vo5p9AUA;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            activity = null;
        }
        rtsRj(activity, "Please wait");
    }

    public final String yxejkub(String str) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(new File(str));
        } catch (FileNotFoundException e10) {
            e10.getMessage();
            fileInputStream = null;
        }
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStream);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeStream, "decodeStream(...)");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapDecodeStream.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return Base64.encodeToString(byteArray, 2);
    }

    @Override // com.android.volley.Response.Listener
    /* JADX INFO: renamed from: n84TFkA9, reason: merged with bridge method [inline-methods] */
    public void onResponse(IJRPaytmDataModel iJRPaytmDataModel) {
    }
}
