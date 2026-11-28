package com.paytmbank.kych5.bridge;

import S8.AXWzg4r;
import S8.BgOcqi;
import S8.I1KGSb0S;
import S8.LNd998w;
import S8.Lx1jI;
import S8.N1vNRFSd;
import S8.VI3TfJlk;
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
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.Volley;
import com.paytmbank.imageupload.camera.CustomCKycCameraUI;
import com.paytmbank.imageupload.croptool.PBCropImageView;
import com.paytmbank.imageupload.croptool.d;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 o2\u00060\u0001j\u0002`\u00022\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u00042\u00020\u0006:\u0002pqB\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u0019\u001a\u00020\u000b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\bJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\bJ'\u0010#\u001a\u00020\u00152\n\u0010\u001f\u001a\u00060\u001dj\u0002`\u001e2\n\u0010\"\u001a\u00060 j\u0002`!H\u0016¢\u0006\u0004\b#\u0010$J!\u0010(\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u00122\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u000b¢\u0006\u0004\b*\u0010\bJ\u0015\u0010,\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u0015¢\u0006\u0004\b,\u0010-J\u001f\u00101\u001a\u00020\u000b2\b\u0010/\u001a\u0004\u0018\u00010.2\u0006\u00100\u001a\u00020\u0005¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u000b¢\u0006\u0004\b3\u0010\bJ\u0017\u00104\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b4\u0010\u001aJ\u0019\u00107\u001a\u00020\u000b2\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b7\u00108R\u001a\u00109\u001a\u00060\u001dj\u0002`\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010>\u001a\u00060 j\u0002`!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010@\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u0010BR\u0016\u0010C\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010AR\u0016\u0010D\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010F\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010ER\u0016\u0010G\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010I\u001a\u00020\u00128\u0006X\u0086D¢\u0006\f\n\u0004\bI\u0010H\u001a\u0004\bJ\u0010KR\u001a\u0010L\u001a\u00020\u00128\u0006X\u0086D¢\u0006\f\n\u0004\bL\u0010H\u001a\u0004\bM\u0010KR\u001a\u0010N\u001a\u00020\u00128\u0006X\u0086D¢\u0006\f\n\u0004\bN\u0010H\u001a\u0004\bO\u0010KR\u001a\u0010P\u001a\u00020\u00128\u0006X\u0086D¢\u0006\f\n\u0004\bP\u0010H\u001a\u0004\bQ\u0010KR\"\u0010R\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010H\u001a\u0004\bS\u0010K\"\u0004\bT\u0010UR\"\u0010W\u001a\u00020V8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u0016\u0010]\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010ER\u0018\u0010^\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010ER\u0018\u0010_\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010ER\u0018\u0010`\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010ER\u0018\u0010a\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010ER\u0018\u0010c\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010e\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010g\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010ER\u0018\u0010h\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010ER\u0018\u0010i\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010ER\u0018\u0010j\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010fR\u0016\u0010k\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010HR\u0016\u0010l\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010HR\u0018\u0010m\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010ER\u0016\u0010n\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010E¨\u0006r"}, d2 = {"Lcom/paytmbank/kych5/bridge/ImageUploadLibraryPlugin;", "Lnet/one97/paytm/phoenix/core/AAnYcst;", "Lcom/paytmbank/upgradeKyc/kyclibalias/KYCPhoenixBasePlugin;", "LS8/LNd998w;", "Lcom/android/volley/Response$Listener;", "", "Lcom/android/volley/Response$ErrorListener;", "<init>", "()V", "Lorg/json/JSONObject;", "params", "", "openCamera", "(Lorg/json/JSONObject;)V", "chooseImage", "path", "encodeImage", "(Ljava/lang/String;)Ljava/lang/String;", "", "responseCode", "response", "", "footerTextClicked", "sendSuccResult", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)V", "sendFailResult", "(Ljava/lang/String;)V", "senCancelResult", "uploadSignImage", "Lnet/one97/paytm/phoenix/api/H5Event;", "Lcom/paytmbank/upgradeKyc/kyclibalias/KYCH5Event;", GAUtil.EVENT, "LFi/RFQ3AA8;", "Lcom/paytmbank/upgradeKyc/kyclibalias/KYCH5BridgeContext;", "bridgeContext", "handleEvent", "(Lnet/one97/paytm/phoenix/api/H5Event;LFi/RFQ3AA8;)Z", SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "callBack", "(ILandroid/content/Intent;)V", "uploadImage", "doShow", "doShowProgress", "(Z)V", "Landroid/content/Context;", "context", "message", "showProgressDialog", "(Landroid/content/Context;Ljava/lang/String;)V", "removeProgressDialog", "onResponse", "Lcom/android/volley/VolleyError;", AddMoneyConstants.THIRD_PARTY_ERROR, "onErrorResponse", "(Lcom/android/volley/VolleyError;)V", "ev", "Lnet/one97/paytm/phoenix/api/H5Event;", "Landroid/app/Activity;", "activity", "Landroid/app/Activity;", "mBridgeContext", "LFi/RFQ3AA8;", "shouldShowDepositView", "Z", "Landroid/content/Context;", "isCbListFlow", "mAccountNumber", "Ljava/lang/String;", "signatureStatus", "pendingSize", "I", "SIGN_IMAGE_CROP_REQUEST_CODE", "getSIGN_IMAGE_CROP_REQUEST_CODE", "()I", "DOCUMENT_IMAGE_CROP_REQUEST_CODE", "getDOCUMENT_IMAGE_CROP_REQUEST_CODE", "SIGN_IMAGE_CHANGE_CROP_REQUEST_CODE", "getSIGN_IMAGE_CHANGE_CROP_REQUEST_CODE", "BANK_UPLOAD_IMAGE", "getBANK_UPLOAD_IMAGE", CJRWalletConstants.REQUEST_CODE, "getRequestCode", "setRequestCode", "(I)V", "Landroid/net/Uri;", "selectedImage", "Landroid/net/Uri;", "getSelectedImage", "()Landroid/net/Uri;", "setSelectedImage", "(Landroid/net/Uri;)V", "filepath", "uploadType", "requestType", "selectedDocumentName", "signatureId", "Landroid/app/ProgressDialog;", "mProgressDialog", "Landroid/app/ProgressDialog;", "openSelectorValue", "Ljava/lang/Boolean;", "title", "subTitle", "footerText", "apiRequired", "blockSide", "defaultCameraSide", "selfieImage", "OPEN_SELECTOR_KEY", "Companion", "MY3jR", "AAnYcst", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ImageUploadLibraryPlugin extends net.one97.paytm.phoenix.core.AAnYcst implements LNd998w, Response.Listener<String>, Response.ErrorListener {
    private static int BLOCK_SIDE_NO;
    private static int DEFAULT_CAMERA_SLIDE_FRONT;
    private final int BANK_UPLOAD_IMAGE;
    private final int DOCUMENT_IMAGE_CROP_REQUEST_CODE;
    private String OPEN_SELECTOR_KEY;
    private final int SIGN_IMAGE_CHANGE_CROP_REQUEST_CODE;
    private final int SIGN_IMAGE_CROP_REQUEST_CODE;
    private Activity activity;
    private Boolean apiRequired;
    private int blockSide;
    private Context context;
    private int defaultCameraSide;
    private H5Event ev;
    private String filepath;
    private String footerText;
    private boolean isCbListFlow;
    private String mAccountNumber;
    private Fi.RFQ3AA8 mBridgeContext;
    private ProgressDialog mProgressDialog;
    private Boolean openSelectorValue;
    private int pendingSize;
    private int requestCode;
    private String requestType;
    private String selectedDocumentName;
    public Uri selectedImage;
    private String selfieImage;
    private boolean shouldShowDepositView;
    private String signatureId;
    private String signatureStatus;
    private String subTitle;
    private String title;
    private String uploadType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TITLE_KEY = "title";
    private static String SUB_TITLE_KEY = "subTitle";
    private static String FOOTER_TITLE_KEY = "footerActionText";
    private static String API_REQUIRED_KEY = "apiRequired";
    private static String BLOCK_SIDE_KEY = "blockSide";
    private static String DEFAULT_CAMERA_SLIDE_KEY = "defaultCameraSide";
    private static String CAMERA_FACING_KEY = "cameraFacing";
    private static int FRONT_CAMERA_VALUE = 1;
    private static int BACK_CAMERA_VALUE = 2;
    private static String FLIP_CAMERA_KEY = "isFlipCamera";
    private static String API_DETAIL_KEY = "apiDetails";
    private static final int UPLOAD_IMAGE_REQUEST_CODE = 8153;
    private static int BLOCK_SIDE_FRONT = 1;
    private static int BLOCK_SIDE_BACK = 2;
    private static int DEFAULT_CAMERA_SLIDE_BACK = 1;
    private static String SELFIE_MODULE = "selfieModule";

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class AAnYcst extends AsyncTask {
        public final boolean aXYSYCVY;
        public final Boolean eLbhX59K;
        public final ImageUploadLibraryPlugin eszJ2B0a;

        public AAnYcst(ImageUploadLibraryPlugin signatureUploadPlugin, boolean z10, Boolean bool) {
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
                ImageUploadLibraryPlugin imageUploadLibraryPlugin = this.eszJ2B0a;
                if (imageUploadLibraryPlugin != null) {
                    imageUploadLibraryPlugin.uploadSignImage();
                    return;
                }
                return;
            }
            ImageUploadLibraryPlugin imageUploadLibraryPlugin2 = this.eszJ2B0a;
            if (imageUploadLibraryPlugin2 != null) {
                ImageUploadLibraryPlugin.sendFailResult$default(imageUploadLibraryPlugin2, null, 1, null);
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

    /* JADX INFO: renamed from: com.paytmbank.kych5.bridge.ImageUploadLibraryPlugin$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY() {
            return ImageUploadLibraryPlugin.API_REQUIRED_KEY;
        }

        public final String dUI84() {
            return ImageUploadLibraryPlugin.CAMERA_FACING_KEY;
        }

        public final int eLbhX59K() {
            return ImageUploadLibraryPlugin.BLOCK_SIDE_BACK;
        }

        public final String eszJ2B0a() {
            return ImageUploadLibraryPlugin.API_DETAIL_KEY;
        }

        public final String ivfTYNl() {
            return ImageUploadLibraryPlugin.BLOCK_SIDE_KEY;
        }

        public final String mTWLV() {
            return ImageUploadLibraryPlugin.TITLE_KEY;
        }

        public final int oZ7qYn() {
            return ImageUploadLibraryPlugin.DEFAULT_CAMERA_SLIDE_BACK;
        }

        public final int osx7Pl0E() {
            return ImageUploadLibraryPlugin.BLOCK_SIDE_NO;
        }

        public final String q1ORKN() {
            return ImageUploadLibraryPlugin.FOOTER_TITLE_KEY;
        }

        public final String qLLw0g() {
            return ImageUploadLibraryPlugin.FLIP_CAMERA_KEY;
        }

        public final int rjljd6i() {
            return ImageUploadLibraryPlugin.DEFAULT_CAMERA_SLIDE_FRONT;
        }

        public final int uTIfLNK0() {
            return ImageUploadLibraryPlugin.FRONT_CAMERA_VALUE;
        }

        public final String uYRSwDm() {
            return ImageUploadLibraryPlugin.SELFIE_MODULE;
        }

        public final String yxejkub() {
            return ImageUploadLibraryPlugin.SUB_TITLE_KEY;
        }

        public final int zDWsfFRp() {
            return ImageUploadLibraryPlugin.BLOCK_SIDE_FRONT;
        }

        public final String zPJpxWz() {
            return ImageUploadLibraryPlugin.DEFAULT_CAMERA_SLIDE_KEY;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class RFQ3AA8 implements I1KGSb0S {
        public final /* synthetic */ ImageUploadLibraryPlugin aXYSYCVY;
        public final /* synthetic */ JSONObject eLbhX59K;
        public final /* synthetic */ BgOcqi eszJ2B0a;

        public RFQ3AA8(BgOcqi bgOcqi, ImageUploadLibraryPlugin imageUploadLibraryPlugin, JSONObject jSONObject) {
            this.eszJ2B0a = bgOcqi;
            this.aXYSYCVY = imageUploadLibraryPlugin;
            this.eLbhX59K = jSONObject;
        }

        @Override // S8.I1KGSb0S
        public void a() {
            this.eszJ2B0a.dismiss();
            Context context = this.aXYSYCVY.context;
            Activity activity = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            d.MY3jR mY3jRZDWsfFRp = d.eLbhX59K(null).eLbhX59K(PBCropImageView.RFQ3AA8.ON).zDWsfFRp(String.valueOf(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES)));
            Activity activity2 = this.aXYSYCVY.activity;
            if (activity2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
            } else {
                activity = activity2;
            }
            mY3jRZDWsfFRp.ivfTYNl(activity, this.aXYSYCVY.getBANK_UPLOAD_IMAGE());
        }

        @Override // S8.I1KGSb0S
        public void b() {
            this.eszJ2B0a.dismiss();
            this.aXYSYCVY.openCamera(this.eLbhX59K);
        }

        @Override // S8.I1KGSb0S
        public void c() throws JSONException {
            this.eszJ2B0a.dismiss();
            ImageUploadLibraryPlugin.sendFailResult$default(this.aXYSYCVY, null, 1, null);
        }
    }

    public ImageUploadLibraryPlugin() {
        super("openCamera");
        this.SIGN_IMAGE_CROP_REQUEST_CODE = 701;
        this.DOCUMENT_IMAGE_CROP_REQUEST_CODE = 702;
        this.SIGN_IMAGE_CHANGE_CROP_REQUEST_CODE = 703;
        this.BANK_UPLOAD_IMAGE = 7150;
        Boolean bool = Boolean.FALSE;
        this.openSelectorValue = bool;
        this.title = "";
        this.subTitle = "";
        this.footerText = "";
        this.apiRequired = bool;
        this.blockSide = BLOCK_SIDE_NO;
        this.defaultCameraSide = DEFAULT_CAMERA_SLIDE_BACK;
        this.OPEN_SELECTOR_KEY = "openSelector";
    }

    private final void chooseImage(JSONObject params) {
        BgOcqi bgOcqi = new BgOcqi();
        bgOcqi.lF33E(new RFQ3AA8(bgOcqi, this, params));
        Activity activity = this.activity;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            activity = null;
        }
        bgOcqi.show(((AppCompatActivity) activity).getSupportFragmentManager(), bgOcqi.getTag());
    }

    private final String encodeImage(String path) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(new File(path));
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void openCamera(JSONObject params) {
        Activity activity = null;
        this.title = params != null ? params.optString(TITLE_KEY, "") : null;
        this.subTitle = params != null ? params.optString(SUB_TITLE_KEY, "") : null;
        this.footerText = params != null ? params.optString(FOOTER_TITLE_KEY, "") : null;
        Integer numValueOf = params != null ? Integer.valueOf(params.optInt(BLOCK_SIDE_KEY, BLOCK_SIDE_NO)) : null;
        Intrinsics.checkNotNull(numValueOf);
        this.blockSide = numValueOf.intValue();
        Integer numValueOf2 = params != null ? Integer.valueOf(params.optInt(DEFAULT_CAMERA_SLIDE_KEY, DEFAULT_CAMERA_SLIDE_BACK)) : null;
        Intrinsics.checkNotNull(numValueOf2);
        this.defaultCameraSide = numValueOf2.intValue();
        String strOptString = params != null ? params.optString(API_DETAIL_KEY, "") : null;
        Activity activity2 = this.activity;
        if (activity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            activity2 = null;
        }
        Intent intent = new Intent(activity2, (Class<?>) CustomCKycCameraUI.class);
        intent.putExtra(TITLE_KEY, this.title);
        intent.putExtra(SUB_TITLE_KEY, this.subTitle);
        intent.putExtra(FOOTER_TITLE_KEY, this.footerText);
        intent.putExtra(BLOCK_SIDE_KEY, this.blockSide);
        intent.putExtra(DEFAULT_CAMERA_SLIDE_KEY, this.defaultCameraSide);
        intent.putExtra(API_DETAIL_KEY, strOptString);
        intent.putExtra(API_REQUIRED_KEY, this.apiRequired);
        Activity activity3 = this.activity;
        if (activity3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
        } else {
            activity = activity3;
        }
        activity.startActivityForResult(intent, UPLOAD_IMAGE_REQUEST_CODE);
    }

    private final void senCancelResult() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", SDKConstants.FALSE);
        jSONObject.put("isClosed", true);
        Fi.RFQ3AA8 rfq3aa8 = this.mBridgeContext;
        H5Event h5Event = null;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBridgeContext");
            rfq3aa8 = null;
        }
        H5Event h5Event2 = this.ev;
        if (h5Event2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ev");
        } else {
            h5Event = h5Event2;
        }
        rfq3aa8.zDWsfFRp(h5Event, jSONObject);
    }

    private final void sendFailResult(String response) throws JSONException {
        doShowProgress(false);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", SDKConstants.FALSE);
        if (response != null) {
            jSONObject.put(SFMiYa.ORDER_SUMMARY_IS_FROM_API, response);
        }
        Fi.RFQ3AA8 rfq3aa8 = this.mBridgeContext;
        H5Event h5Event = null;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBridgeContext");
            rfq3aa8 = null;
        }
        H5Event h5Event2 = this.ev;
        if (h5Event2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ev");
        } else {
            h5Event = h5Event2;
        }
        rfq3aa8.zDWsfFRp(h5Event, jSONObject);
    }

    public static /* synthetic */ void sendFailResult$default(ImageUploadLibraryPlugin imageUploadLibraryPlugin, String str, int i10, Object obj) throws JSONException {
        if ((i10 & 1) != 0) {
            str = null;
        }
        imageUploadLibraryPlugin.sendFailResult(str);
    }

    private final void sendSuccResult(Integer responseCode, String response, Boolean footerTextClicked) throws JSONException {
        doShowProgress(false);
        if (responseCode == null || responseCode.intValue() != 200) {
            sendFailResult(response);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", "true");
        if (!TextUtils.isEmpty(response)) {
            jSONObject.put(SFMiYa.ORDER_SUMMARY_IS_FROM_API, new JSONObject(response));
        }
        H5Event h5Event = null;
        if (footerTextClicked != null && Intrinsics.areEqual(footerTextClicked, Boolean.TRUE)) {
            jSONObject.put("textclicked", true);
        } else if (TextUtils.isEmpty(this.selfieImage)) {
            String str = this.filepath;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filepath");
                str = null;
            }
            jSONObject.put("base64Image", encodeImage(str));
        } else {
            jSONObject.put("base64Image", this.selfieImage);
        }
        Fi.RFQ3AA8 rfq3aa8 = this.mBridgeContext;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBridgeContext");
            rfq3aa8 = null;
        }
        H5Event h5Event2 = this.ev;
        if (h5Event2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ev");
        } else {
            h5Event = h5Event2;
        }
        rfq3aa8.zDWsfFRp(h5Event, jSONObject);
    }

    public static /* synthetic */ void sendSuccResult$default(ImageUploadLibraryPlugin imageUploadLibraryPlugin, Integer num, String str, Boolean bool, int i10, Object obj) throws JSONException {
        if ((i10 & 4) != 0) {
            bool = null;
        }
        imageUploadLibraryPlugin.sendSuccResult(num, str, bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uploadSignImage() {
        doShowProgress(true);
        new Thread(new Runnable() { // from class: o8.MY3jR
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.njNibPNp.uploadImage();
            }
        }).start();
    }

    @Override // S8.LNd998w
    public void callBack(int resultCode, Intent data) throws JSONException {
        if ((data == null || !data.hasExtra(SELFIE_MODULE)) ? false : data.getBooleanExtra(SELFIE_MODULE, false)) {
            if (resultCode == -1) {
                if (data != null && data.hasExtra("textclicked")) {
                    sendSuccResult(200, "", Boolean.TRUE);
                    return;
                }
                if (data != null && data.hasExtra("base64Image")) {
                    this.selfieImage = data.getStringExtra("base64Image");
                    sendSuccResult$default(this, 200, "", null, 4, null);
                    return;
                } else {
                    if (data == null || !data.hasExtra("isClosed")) {
                        return;
                    }
                    senCancelResult();
                    return;
                }
            }
            return;
        }
        d.b bVarZDWsfFRp = d.zDWsfFRp(data);
        Context context = null;
        if (resultCode != -1) {
            sendFailResult$default(this, null, 1, null);
            return;
        }
        if (data == null) {
            sendFailResult$default(this, null, 1, null);
            Activity activity = this.activity;
            if (activity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
                activity = null;
            }
            Activity activity2 = this.activity;
            if (activity2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
            } else {
                context = activity2;
            }
            Toast.makeText(activity, context.getString(VI3TfJlk.kyc_something_wrong_try_again), 1).show();
            return;
        }
        if (bVarZDWsfFRp == null) {
            sendFailResult$default(this, null, 1, null);
            Activity activity3 = this.activity;
            if (activity3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
                activity3 = null;
            }
            Activity activity4 = this.activity;
            if (activity4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
            } else {
                context = activity4;
            }
            Toast.makeText(activity3, context.getString(VI3TfJlk.kyc_something_wrong_try_again), 1).show();
            return;
        }
        if (StringsKt.equals(Environment.getExternalStorageState(), "mounted", true)) {
            Context context2 = this.context;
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
                setSelectedImage(Uri.fromFile(new File(file.getAbsolutePath())));
                this.filepath = file.getAbsolutePath();
                new AAnYcst(this, true, Boolean.valueOf(this.requestCode == this.SIGN_IMAGE_CHANGE_CROP_REQUEST_CODE)).execute(file.getAbsolutePath());
            }
        }
    }

    public final void doShowProgress(boolean doShow) {
        if (!doShow) {
            removeProgressDialog();
            return;
        }
        Activity activity = this.activity;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            activity = null;
        }
        showProgressDialog(activity, "Please wait");
    }

    public final int getBANK_UPLOAD_IMAGE() {
        return this.BANK_UPLOAD_IMAGE;
    }

    public final int getDOCUMENT_IMAGE_CROP_REQUEST_CODE() {
        return this.DOCUMENT_IMAGE_CROP_REQUEST_CODE;
    }

    public final int getRequestCode() {
        return this.requestCode;
    }

    public final int getSIGN_IMAGE_CHANGE_CROP_REQUEST_CODE() {
        return this.SIGN_IMAGE_CHANGE_CROP_REQUEST_CODE;
    }

    public final int getSIGN_IMAGE_CROP_REQUEST_CODE() {
        return this.SIGN_IMAGE_CROP_REQUEST_CODE;
    }

    public final Uri getSelectedImage() {
        Uri uri = this.selectedImage;
        if (uri != null) {
            return uri;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectedImage");
        return null;
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidEvent(event, bridgeContext)) {
            this.mBridgeContext = bridgeContext;
            this.ev = event;
            if (event.getActivity() != null) {
                Activity activity = event.getActivity();
                Intrinsics.checkNotNull(activity);
                this.activity = activity;
                if (activity == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activity");
                    activity = null;
                }
                this.context = activity.getBaseContext();
                JSONObject params = event.getParams();
                this.openSelectorValue = params != null ? Boolean.valueOf(params.optBoolean(this.OPEN_SELECTOR_KEY, false)) : null;
                N1vNRFSd.eLbhX59K().aXYSYCVY(this);
                this.apiRequired = params != null ? Boolean.valueOf(params.optBoolean(API_REQUIRED_KEY, false)) : null;
                this.selfieImage = null;
                Boolean bool = this.openSelectorValue;
                Intrinsics.checkNotNull(bool);
                if (bool.booleanValue()) {
                    chooseImage(params);
                    return true;
                }
                openCamera(params);
                return true;
            }
        }
        return false;
    }

    @Override // com.android.volley.Response.ErrorListener
    public void onErrorResponse(VolleyError error) throws JSONException {
        sendFailResult$default(this, null, 1, null);
    }

    public final void removeProgressDialog() {
        try {
            ProgressDialog progressDialog = this.mProgressDialog;
            if (progressDialog != null) {
                Intrinsics.checkNotNull(progressDialog);
                if (progressDialog.isShowing()) {
                    if (this.activity == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("activity");
                    }
                    Activity activity = this.activity;
                    if (activity == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("activity");
                        activity = null;
                    }
                    if (activity.isFinishing()) {
                        return;
                    }
                    ProgressDialog progressDialog2 = this.mProgressDialog;
                    Intrinsics.checkNotNull(progressDialog2);
                    progressDialog2.dismiss();
                    this.mProgressDialog = null;
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void setRequestCode(int i10) {
        this.requestCode = i10;
    }

    public final void setSelectedImage(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<set-?>");
        this.selectedImage = uri;
    }

    public final void showProgressDialog(Context context, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (context == null && this.activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
        }
        ProgressDialog progressDialog = this.mProgressDialog;
        if (progressDialog != null) {
            Intrinsics.checkNotNull(progressDialog);
            if (progressDialog.isShowing()) {
                return;
            }
        }
        ProgressDialog progressDialog2 = new ProgressDialog(context);
        this.mProgressDialog = progressDialog2;
        try {
            Intrinsics.checkNotNull(progressDialog2);
            progressDialog2.setProgressStyle(0);
            ProgressDialog progressDialog3 = this.mProgressDialog;
            Intrinsics.checkNotNull(progressDialog3);
            progressDialog3.setMessage(message);
            ProgressDialog progressDialog4 = this.mProgressDialog;
            Intrinsics.checkNotNull(progressDialog4);
            progressDialog4.setCancelable(false);
            ProgressDialog progressDialog5 = this.mProgressDialog;
            Intrinsics.checkNotNull(progressDialog5);
            progressDialog5.setCanceledOnTouchOutside(false);
            ProgressDialog progressDialog6 = this.mProgressDialog;
            Intrinsics.checkNotNull(progressDialog6);
            progressDialog6.show();
        } catch (Exception unused) {
        }
    }

    public final void uploadImage() throws JSONException {
        String str;
        String str2;
        Boolean bool = this.apiRequired;
        Intrinsics.checkNotNull(bool);
        if (!bool.booleanValue()) {
            sendSuccResult$default(this, 200, "", null, 4, null);
            return;
        }
        try {
            H5Event h5Event = this.ev;
            if (h5Event == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ev");
                h5Event = null;
            }
            JSONObject params = h5Event.getParams();
            String string = params != null ? params.getString("apiDetails") : null;
            if (TextUtils.isEmpty(string)) {
                str = "";
                str2 = "";
            } else {
                JSONObject jSONObject = new JSONObject(string);
                String strOptString = jSONObject.optString("url");
                String strOptString2 = jSONObject.optString(SFAsyncDataSourceManager.DESTINATION_HEADER);
                str2 = strOptString;
                str = strOptString2;
            }
            HashMap map = new HashMap();
            try {
                if (!TextUtils.isEmpty(str)) {
                    JSONObject jSONObject2 = new JSONObject(str);
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (true) {
                        Intrinsics.checkNotNull(itKeys);
                        if (!itKeys.hasNext()) {
                            break;
                        }
                        String next = itKeys.next();
                        map.put(next, jSONObject2.optString(next));
                    }
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
            new URL(str2).toString();
            String str3 = this.filepath;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filepath");
                str3 = null;
            }
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            HashMap map2 = new HashMap();
            String str4 = this.filepath;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filepath");
                str4 = null;
            }
            map2.put("file", new File(str4));
            Activity activity = this.activity;
            if (activity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
                activity = null;
            }
            Lx1jI lx1jI = new Lx1jI(activity, str2, this, this, map2, null, map, 1);
            Activity activity2 = this.activity;
            if (activity2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
                activity2 = null;
            }
            RequestQueue requestQueueNewRequestQueue = Volley.newRequestQueue(activity2);
            Intrinsics.checkNotNullExpressionValue(requestQueueNewRequestQueue, "newRequestQueue(...)");
            requestQueueNewRequestQueue.add(lx1jI);
        } catch (FileNotFoundException unused) {
            sendFailResult$default(this, null, 1, null);
        }
    }

    @Override // com.android.volley.Response.Listener
    public void onResponse(String response) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        if (TextUtils.isEmpty(response)) {
            sendFailResult$default(this, null, 1, null);
        } else {
            sendSuccResult$default(this, 200, response, null, 4, null);
        }
    }
}
