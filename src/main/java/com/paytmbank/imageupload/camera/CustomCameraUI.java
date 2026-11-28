package com.paytmbank.imageupload.camera;

import S8.AfGFIA;
import S8.Bv3FS;
import S8.HicDZW;
import S8.LksRT6;
import S8.RFQ3AA8;
import S8.RNKsLmd;
import S8.U080F;
import S8.VI3TfJlk;
import S8.XR9Xco;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.utility.permission.JQAVH;
import com.paytm.utility.permission.VVpVRy;
import com.paytmbank.imageupload.camera.CustomCameraUI;
import com.paytmbank.upgradeKyc.helper.GTMConstants;
import com.paytmbank.upgradeKyc.helper.UpgradeKycGTMHelper;
import com.paytmbank.upgradeKyc.helper.UpgradeKycHelper;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.storefront.client.menusheet.adapter.SFMenuAdapter;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0005J\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u0005J\r\u0010 \u001a\u00020\u0006¢\u0006\u0004\b \u0010\u0005J\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010!\u001a\u00020\u0013H\u0016¢\u0006\u0004\b!\u0010\"J\u001b\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130#H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010\f\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\f\u0010'J\u001d\u0010*\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u0013¢\u0006\u0004\b*\u0010+J\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u000f\u0010'J\r\u0010-\u001a\u00020\u0006¢\u0006\u0004\b-\u0010\u0005J\u000f\u0010.\u001a\u00020\u0006H\u0014¢\u0006\u0004\b.\u0010\u0005J\r\u0010/\u001a\u00020\u0006¢\u0006\u0004\b/\u0010\u0005J\u000f\u00100\u001a\u00020\u0006H\u0014¢\u0006\u0004\b0\u0010\u0005J\u000f\u00101\u001a\u00020\u0006H\u0014¢\u0006\u0004\b1\u0010\u0005J\r\u00102\u001a\u00020\u0006¢\u0006\u0004\b2\u0010\u0005J\u001f\u0010\f\u001a\u00020\u00062\b\u00104\u001a\u0004\u0018\u0001032\u0006\u00105\u001a\u00020\u0013¢\u0006\u0004\b\f\u00106J\r\u00107\u001a\u00020\u0006¢\u0006\u0004\b7\u0010\u0005J\u001d\u0010\f\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u00132\u0006\u00109\u001a\u00020\u0013¢\u0006\u0004\b\f\u0010+JI\u0010\f\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u00132\u0016\b\u0002\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020;\u0018\u00010:2\b\b\u0002\u0010=\u001a\u00020\u00132\b\b\u0002\u0010>\u001a\u00020\n¢\u0006\u0004\b\f\u0010?J\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u0005R\"\u0010G\u001a\u00020@8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\"\u0010R\u001a\u00020K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0018\u0010,\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010V\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010TR\u0016\u0010X\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010TR\"\u0010`\u001a\u00020Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010e\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010I\u001a\u0004\bb\u0010c\"\u0004\bd\u0010\rR\u0016\u0010i\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010k\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010hR\u0016\u0010m\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bl\u0010hR\u0016\u0010o\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bn\u0010hR\u0016\u0010q\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010hR\u0016\u0010s\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\br\u0010hR\"\u0010y\u001a\u00020f8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bt\u0010h\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR#\u0010\u0080\u0001\u001a\u00020z8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0004\b\f\u0010\u007fR(\u0010\u0086\u0001\u001a\u00030\u0081\u00018\u0000@\u0000X\u0080.¢\u0006\u0016\n\u0005\b\u0016\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0005\bW\u0010\u0085\u0001R)\u0010\u0089\u0001\u001a\u00030\u0081\u00018\u0000@\u0000X\u0080.¢\u0006\u0017\n\u0006\b\u0087\u0001\u0010\u0082\u0001\u001a\u0006\b\u0088\u0001\u0010\u0084\u0001\"\u0005\bA\u0010\u0085\u0001R\u001a\u0010\u008d\u0001\u001a\u00030\u008a\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001a\u0010\u008f\u0001\u001a\u00030\u008a\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008c\u0001R\u001a\u0010\u0091\u0001\u001a\u00030\u008a\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u008c\u0001R\u001c\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001¨\u0006\u0096\u0001"}, d2 = {"Lcom/paytmbank/imageupload/camera/CustomCameraUI;", "Lnet/one97/paytm/activity/PaytmActivity;", "Lcom/paytmbank/upgradeKyc/kyclibalias/KYCBaseActivity;", "Lcom/paytmbank/imageupload/camera/MY3jR$MY3jR;", "<init>", "()V", "", "rVVCuD", "dUMDR3", "u", "", "isOnCrete", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Z)V", "f", "b", "iKLSkMU1", "Landroid/graphics/Bitmap;", "bitmap", "", "z4RQA", "(Landroid/graphics/Bitmap;)Ljava/lang/String;", "ytgMq", "()Ljava/lang/Boolean;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "utI2b6", "egsKh", "c", "o", "pLwVUFgf", "n", "()Ljava/lang/String;", "", "rNBr2J6", "()Ljava/util/Map;", "imageValue", "(Ljava/lang/String;)V", "errorTitle", "errorMessage", "c1pvtY", "(Ljava/lang/String;Ljava/lang/String;)V", "dmsId", "g", "onPause", "e", "onResume", "onDestroy", "rIHX3", "Landroid/content/Context;", "context", "message", "(Landroid/content/Context;Ljava/lang/String;)V", "s", "action", "screenName", "Ljava/util/HashMap;", "", "eventMap", "analytics", "isPulse", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;Z)V", "LS8/XR9Xco;", "njNibPNp", "LS8/XR9Xco;", "jac3rpKK", "()LS8/XR9Xco;", "nimiGA", "(LS8/XR9Xco;)V", "camera2", "vo5p9AUA", "Z", SFMenuAdapter.ITEM_TYPE_TOGGLE_STRING, "LS8/LksRT6;", "gmzPK", "LS8/LksRT6;", "getFlashValue", "()LS8/LksRT6;", "setFlashValue", "(LS8/LksRT6;)V", "flashValue", "zYD7SXW6", "Ljava/lang/String;", "xINpNt2d", "SELFIE_CLICK_ACTION", "fdmP9GD", "SELFIE_UPLOAD_ACTION", "", "vskcqLTQ", "I", "getCount", "()I", "setCount", "(I)V", "count", "pz7TsV", "getShowBackCamera", "()Z", "setShowBackCamera", "showBackCamera", "Landroidx/appcompat/widget/AppCompatImageView;", "dNE3s", "Landroidx/appcompat/widget/AppCompatImageView;", "ivCaptureImage", "i2VlO", "ivSelfieDecline", "zigsCJW", "ivSelfieUpload", "ca3iT", "backImg", "bBHqyf", "crossImg", "xnFvJEz", "ivFlashCamera", "cOkM2", "jjhZYMmG", "()Landroidx/appcompat/widget/AppCompatImageView;", "ldrPnFf5", "(Landroidx/appcompat/widget/AppCompatImageView;)V", "ivRotateCamera", "Landroid/widget/ImageView;", "sRtu3PUY", "Landroid/widget/ImageView;", "qfNLGfG", "()Landroid/widget/ImageView;", "(Landroid/widget/ImageView;)V", "selfieImg", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "xDFeab8G", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "pictureLayout", "lw3QOa", "vzUOf", "cameraLayout", "Landroid/widget/TextView;", "qLTwSRg", "Landroid/widget/TextView;", "tvAuto", "kEFka3", "tvOff", "nhkrxQ", "tvOn", "Landroid/app/ProgressDialog;", "gzG2nSGx", "Landroid/app/ProgressDialog;", "mProgressDialog", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class CustomCameraUI extends PaytmActivity implements com.paytmbank.imageupload.camera.MY3jR.InterfaceC1269MY3jR {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public AppCompatImageView crossImg;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public AppCompatImageView ivRotateCamera;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public AppCompatImageView backImg;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public AppCompatImageView ivCaptureImage;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public ProgressDialog mProgressDialog;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public AppCompatImageView ivSelfieDecline;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public TextView tvOff;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public ConstraintLayout cameraLayout;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public TextView tvOn;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public XR9Xco camera2;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean showBackCamera;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public TextView tvAuto;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public ImageView selfieImg;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean toggle;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public int count;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public AppCompatImageView ivFlashCamera;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public ConstraintLayout pictureLayout;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public AppCompatImageView ivSelfieUpload;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public LksRT6 flashValue = LksRT6.AUTO;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String dmsId = "";

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String SELFIE_CLICK_ACTION = "selfie_submit";

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String SELFIE_UPLOAD_ACTION = "selfie_proceed_clicked";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends JQAVH {
        public AAnYcst() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onCancelled() {
            super.onCancelled();
            CustomCameraUI.this.utI2b6();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            super.onDenied(context, arrayList);
            CustomCameraUI.this.b();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            CustomCameraUI.this.a(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements AfGFIA {
        public MY3jR() {
        }

        @Override // S8.AfGFIA
        public void aXYSYCVY(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            String alertTitle;
            String alertMessage;
            CustomCameraUI.this.s();
            CustomCameraUI customCameraUI = CustomCameraUI.this;
            String str = "";
            if (networkCustomError == null || (alertTitle = networkCustomError.getAlertTitle()) == null) {
                alertTitle = "";
            }
            if (networkCustomError != null && (alertMessage = networkCustomError.getAlertMessage()) != null) {
                str = alertMessage;
            }
            customCameraUI.c1pvtY(alertTitle, str);
        }

        @Override // S8.AfGFIA
        public void eszJ2B0a(IJRPaytmDataModel iJRPaytmDataModel) {
            CustomCameraUI.this.s();
            if (iJRPaytmDataModel instanceof RFQ3AA8) {
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) iJRPaytmDataModel;
                String str = rfq3aa8.getCom.paytmbank.walletnew.utilitycommon.AddMoneyConstants.THIRD_PARTY_ERROR java.lang.String();
                String errorDescription = rfq3aa8.getErrorDescription();
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(errorDescription)) {
                    CustomCameraUI customCameraUI = CustomCameraUI.this;
                    String string = customCameraUI.getString(VI3TfJlk.error);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    Intrinsics.checkNotNull(errorDescription);
                    customCameraUI.c1pvtY(string, errorDescription);
                    return;
                }
                CustomCameraUI customCameraUI2 = CustomCameraUI.this;
                List keys = rfq3aa8.getKeys();
                customCameraUI2.dmsId = keys != null ? (String) keys.get(0) : null;
                CustomCameraUI customCameraUI3 = CustomCameraUI.this;
                List keys2 = rfq3aa8.getKeys();
                customCameraUI3.b(keys2 != null ? (String) keys2.get(0) : null);
            }
        }
    }

    public static final void c7YX1WU9(CustomCameraUI customCameraUI, View view) {
        if (customCameraUI.ytgMq() != null) {
            customCameraUI.jac3rpKK().rrOpSI();
        }
    }

    public static final void gWHlGdCk(CustomCameraUI customCameraUI, View view) {
        customCameraUI.flashValue = LksRT6.OFF;
        customCameraUI.g();
        customCameraUI.u();
    }

    public static final void i2VlO(CustomCameraUI customCameraUI, Bitmap bitmap) {
        customCameraUI.e();
        customCameraUI.count++;
        bitmap.toString();
        ConstraintLayout constraintLayoutVzUOf = customCameraUI.vzUOf();
        if (constraintLayoutVzUOf != null) {
            constraintLayoutVzUOf.setVisibility(8);
        }
        ConstraintLayout constraintLayoutXDFeab8G = customCameraUI.xDFeab8G();
        if (constraintLayoutXDFeab8G != null) {
            constraintLayoutXDFeab8G.setVisibility(0);
        }
        ImageView imageViewQfNLGfG = customCameraUI.qfNLGfG();
        if (imageViewQfNLGfG != null) {
            imageViewQfNLGfG.setImageBitmap(bitmap);
        }
        customCameraUI.o();
    }

    public static final Unit kbvYIwF(final CustomCameraUI customCameraUI, final Bitmap it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        customCameraUI.runOnUiThread(new Runnable() { // from class: m8.XbU7b
            @Override // java.lang.Runnable
            public final void run() {
                CustomCameraUI.i2VlO(this.njNibPNp, it2);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void nhkrxQ(CustomCameraUI customCameraUI, View view) {
        customCameraUI.c();
    }

    public static final void qLTwSRg(CustomCameraUI customCameraUI, View view) throws JSONException {
        customCameraUI.a(customCameraUI.SELFIE_UPLOAD_ACTION, "");
        customCameraUI.egsKh();
    }

    public static final void sRtu3PUY(CustomCameraUI customCameraUI, View view) {
        ConstraintLayout constraintLayoutXDFeab8G = customCameraUI.xDFeab8G();
        if (constraintLayoutXDFeab8G != null) {
            constraintLayoutXDFeab8G.setVisibility(8);
        }
        ConstraintLayout constraintLayoutVzUOf = customCameraUI.vzUOf();
        if (constraintLayoutVzUOf != null) {
            constraintLayoutVzUOf.setVisibility(0);
        }
    }

    public static final void tEbMphw(CustomCameraUI customCameraUI, View view) {
        customCameraUI.g();
    }

    public static final void tsE7SX(CustomCameraUI customCameraUI, View view) {
        customCameraUI.flashValue = LksRT6.ON;
        customCameraUI.g();
        customCameraUI.u();
    }

    public static final void unpHX(CustomCameraUI customCameraUI, View view) {
        customCameraUI.utI2b6();
    }

    public static final void vo5p9AUA(final CustomCameraUI customCameraUI, View view) {
        customCameraUI.a(customCameraUI.SELFIE_CLICK_ACTION, "");
        if (customCameraUI.ytgMq() != null) {
            customCameraUI.jac3rpKK().mTWLV(new Function1() { // from class: m8.W7Cnq5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CustomCameraUI.kbvYIwF(this.njNibPNp, (Bitmap) obj);
                }
            });
        }
    }

    public static final void xnFvJEz(CustomCameraUI customCameraUI, View view) {
        customCameraUI.flashValue = LksRT6.AUTO;
        customCameraUI.g();
        customCameraUI.u();
    }

    public final void a(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.selfieImg = imageView;
    }

    public final void b() {
        new com.paytmbank.imageupload.camera.MY3jR().show(getSupportFragmentManager(), "dialog");
    }

    public final void c() {
        rIHX3();
        ConstraintLayout constraintLayoutXDFeab8G = xDFeab8G();
        if (constraintLayoutXDFeab8G != null) {
            constraintLayoutXDFeab8G.setVisibility(8);
        }
        ConstraintLayout constraintLayoutVzUOf = vzUOf();
        if (constraintLayoutVzUOf != null) {
            constraintLayoutVzUOf.setVisibility(0);
        }
    }

    public final void c1pvtY(String errorTitle, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorTitle, "errorTitle");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Lx1jI.iu8f9oI(this, errorTitle, errorMessage);
    }

    public final void dUMDR3() {
        this.ivCaptureImage = (AppCompatImageView) findViewById(S8.SFMiYa.iv_capture_image);
        this.ivSelfieDecline = (AppCompatImageView) findViewById(S8.SFMiYa.iv_selfie_decline);
        this.ivSelfieUpload = (AppCompatImageView) findViewById(S8.SFMiYa.iv_selfie_upload);
        this.backImg = (AppCompatImageView) findViewById(S8.SFMiYa.backImg);
        this.crossImg = (AppCompatImageView) findViewById(S8.SFMiYa.crossImg);
        ldrPnFf5((AppCompatImageView) findViewById(S8.SFMiYa.iv_rotate_camera));
        this.ivFlashCamera = (AppCompatImageView) findViewById(S8.SFMiYa.iv_flash_camera);
        a((ImageView) findViewById(S8.SFMiYa.selfie_img));
        fdmP9GD((ConstraintLayout) findViewById(S8.SFMiYa.pictureLayout));
        njNibPNp((ConstraintLayout) findViewById(S8.SFMiYa.cameraLayout));
        this.tvAuto = (TextView) findViewById(S8.SFMiYa.tv_auto);
        this.tvOff = (TextView) findViewById(S8.SFMiYa.tv_off);
        this.tvOn = (TextView) findViewById(S8.SFMiYa.tv_on);
    }

    public final void e() {
        if (this.camera2 != null) {
            jac3rpKK().nyeBEo();
        }
    }

    public void egsKh() throws JSONException {
        if (!Lx1jI.eGN7m5(this)) {
            String string = getString(VI3TfJlk.err_enable_network_heading);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(VI3TfJlk.err_nonetwork_msg);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c1pvtY(string, string2);
            return;
        }
        a(this, "Uploading Image");
        ImageView imageViewQfNLGfG = qfNLGfG();
        Drawable drawable = imageViewQfNLGfG != null ? imageViewQfNLGfG.getDrawable() : null;
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        String strZ4RQA = z4RQA(bitmapDrawable != null ? bitmapDrawable.getBitmap() : null);
        if (strZ4RQA != null) {
            a(strZ4RQA);
            return;
        }
        String string3 = getString(VI3TfJlk.error);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = getString(VI3TfJlk.kyc_generic_error);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        c1pvtY(string3, string4);
    }

    public final void f() {
        VVpVRy.rjljd6i(this, new String[]{"android.permission.CAMERA"}, VVpVRy.MY3jR.CAMERA, "kyc", getClass().getSimpleName(), "permission_on_custom_cam", new AAnYcst());
    }

    public final void fdmP9GD(ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
        this.pictureLayout = constraintLayout;
    }

    public final void g() {
        AppCompatImageView appCompatImageView = null;
        if (this.toggle) {
            this.toggle = false;
            TextView textView = this.tvAuto;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAuto");
                textView = null;
            }
            textView.setVisibility(8);
            TextView textView2 = this.tvOff;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvOff");
                textView2 = null;
            }
            textView2.setVisibility(8);
            TextView textView3 = this.tvOn;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvOn");
                textView3 = null;
            }
            textView3.setVisibility(8);
            pLwVUFgf();
            AppCompatImageView appCompatImageView2 = this.ivCaptureImage;
            if (appCompatImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivCaptureImage");
            } else {
                appCompatImageView = appCompatImageView2;
            }
            appCompatImageView.setVisibility(0);
            return;
        }
        this.toggle = true;
        TextView textView4 = this.tvAuto;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAuto");
            textView4 = null;
        }
        textView4.setVisibility(0);
        TextView textView5 = this.tvOff;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOff");
            textView5 = null;
        }
        textView5.setVisibility(0);
        TextView textView6 = this.tvOn;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOn");
            textView6 = null;
        }
        textView6.setVisibility(0);
        AppCompatImageView appCompatImageViewJjhZYMmG = jjhZYMmG();
        if (appCompatImageViewJjhZYMmG != null) {
            appCompatImageViewJjhZYMmG.setVisibility(4);
        }
        AppCompatImageView appCompatImageView3 = this.ivCaptureImage;
        if (appCompatImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCaptureImage");
        } else {
            appCompatImageView = appCompatImageView3;
        }
        appCompatImageView.setVisibility(4);
    }

    public final void iKLSkMU1() {
        ((ImageView) findViewById(S8.SFMiYa.rounrect)).setVisibility(0);
        AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(S8.SFMiYa.top_left_img);
        if (appCompatImageView != null) {
            appCompatImageView.setVisibility(0);
        }
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) findViewById(S8.SFMiYa.top_right_img);
        if (appCompatImageView2 != null) {
            appCompatImageView2.setVisibility(0);
        }
        ((AppCompatImageView) findViewById(S8.SFMiYa.bottom_left_img)).setVisibility(0);
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) findViewById(S8.SFMiYa.bottom_right_img);
        if (appCompatImageView3 != null) {
            appCompatImageView3.setVisibility(0);
        }
    }

    public final XR9Xco jac3rpKK() {
        XR9Xco xR9Xco = this.camera2;
        if (xR9Xco != null) {
            return xR9Xco;
        }
        Intrinsics.throwUninitializedPropertyAccessException("camera2");
        return null;
    }

    public final AppCompatImageView jjhZYMmG() {
        AppCompatImageView appCompatImageView = this.ivRotateCamera;
        if (appCompatImageView != null) {
            return appCompatImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ivRotateCamera");
        return null;
    }

    public final void ldrPnFf5(AppCompatImageView appCompatImageView) {
        Intrinsics.checkNotNullParameter(appCompatImageView, "<set-?>");
        this.ivRotateCamera = appCompatImageView;
    }

    public String n() {
        UpgradeKycGTMHelper companion = UpgradeKycGTMHelper.INSTANCE.getInstance();
        String string = companion != null ? companion.getString(GTMConstants.KYC_SELFIE_UPLOAD_URL) : null;
        if (!URLUtil.isValidUrl(string)) {
            string = "https://dms.paytmbank.com/dm/document/v1/uploadDocument";
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    public final void nimiGA(XR9Xco xR9Xco) {
        Intrinsics.checkNotNullParameter(xR9Xco, "<set-?>");
        this.camera2 = xR9Xco;
    }

    public final void njNibPNp(ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
        this.cameraLayout = constraintLayout;
    }

    public void o() {
        ((RelativeLayout) findViewById(S8.SFMiYa.rv_upload_grp)).setVisibility(0);
        ((ConstraintLayout) findViewById(S8.SFMiYa.bottomselfieView)).setVisibility(8);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(U080F.activity_custom_camera_ui);
        HicDZW.eszJ2B0a.aXYSYCVY(this, fc6oya3h.RFQ3AA8.eLbhX59K(this, Bv3FS.app_theme_color), true);
        try {
            if (getIntent() != null && getIntent().hasExtra("isBackCameraActive")) {
                this.showBackCamera = getIntent().getBooleanExtra("isBackCameraActive", false);
            }
        } catch (Exception unused) {
        }
        dUMDR3();
        a(true);
        AppCompatImageView appCompatImageView = this.ivCaptureImage;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCaptureImage");
            appCompatImageView = null;
        }
        appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: m8.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomCameraUI.vo5p9AUA(this.njNibPNp, view);
            }
        });
        pLwVUFgf();
        rVVCuD();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        e();
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        rIHX3();
        super.onResume();
    }

    public final void pLwVUFgf() {
        if (this.showBackCamera) {
            AppCompatImageView appCompatImageViewJjhZYMmG = jjhZYMmG();
            if (appCompatImageViewJjhZYMmG != null) {
                appCompatImageViewJjhZYMmG.setVisibility(0);
                return;
            }
            return;
        }
        AppCompatImageView appCompatImageViewJjhZYMmG2 = jjhZYMmG();
        if (appCompatImageViewJjhZYMmG2 != null) {
            appCompatImageViewJjhZYMmG2.setVisibility(4);
        }
    }

    public final ImageView qfNLGfG() {
        ImageView imageView = this.selfieImg;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selfieImg");
        return null;
    }

    public final void rIHX3() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Fragment fragmentIQPti = supportFragmentManager != null ? supportFragmentManager.iQPti("dialog") : null;
        if (fragmentIQPti != null && (fragmentIQPti instanceof com.paytmbank.imageupload.camera.MY3jR)) {
            com.paytmbank.imageupload.camera.MY3jR mY3jR = (com.paytmbank.imageupload.camera.MY3jR) fragmentIQPti;
            Dialog dialog = mY3jR.getDialog();
            Boolean boolValueOf = dialog != null ? Boolean.valueOf(dialog.isShowing()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                if (VVpVRy.eLbhX59K(this, "android.permission.CAMERA")) {
                    mY3jR.dismiss();
                    b(false);
                    return;
                }
                return;
            }
        }
        if (this.camera2 != null) {
            jac3rpKK().sVizei();
            iKLSkMU1();
        }
    }

    public Map rNBr2J6() {
        HashMap map = new HashMap();
        map.put("session_token", p497q7.VVpVRy.zDWsfFRp(getApplicationContext()));
        return map;
    }

    public final void rVVCuD() {
        jjhZYMmG().setOnClickListener(new View.OnClickListener() { // from class: m8.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomCameraUI.c7YX1WU9(this.njNibPNp, view);
            }
        });
        AppCompatImageView appCompatImageView = this.crossImg;
        AppCompatImageView appCompatImageView2 = null;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("crossImg");
            appCompatImageView = null;
        }
        appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: m8.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomCameraUI.unpHX(this.njNibPNp, view);
            }
        });
        AppCompatImageView appCompatImageView3 = this.ivFlashCamera;
        if (appCompatImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivFlashCamera");
            appCompatImageView3 = null;
        }
        appCompatImageView3.setOnClickListener(new View.OnClickListener() { // from class: m8.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomCameraUI.tEbMphw(this.njNibPNp, view);
            }
        });
        TextView textView = this.tvOn;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOn");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: m8.Lx1jI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomCameraUI.tsE7SX(this.njNibPNp, view);
            }
        });
        TextView textView2 = this.tvOff;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOff");
            textView2 = null;
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: m8.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomCameraUI.gWHlGdCk(this.njNibPNp, view);
            }
        });
        TextView textView3 = this.tvAuto;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAuto");
            textView3 = null;
        }
        textView3.setOnClickListener(new View.OnClickListener() { // from class: m8.VVpVRy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomCameraUI.xnFvJEz(this.njNibPNp, view);
            }
        });
        AppCompatImageView appCompatImageView4 = this.backImg;
        if (appCompatImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backImg");
            appCompatImageView4 = null;
        }
        appCompatImageView4.setOnClickListener(new View.OnClickListener() { // from class: m8.SFMiYa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomCameraUI.sRtu3PUY(this.njNibPNp, view);
            }
        });
        AppCompatImageView appCompatImageView5 = this.ivSelfieUpload;
        if (appCompatImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSelfieUpload");
            appCompatImageView5 = null;
        }
        appCompatImageView5.setOnClickListener(new View.OnClickListener() { // from class: m8.U080F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                CustomCameraUI.qLTwSRg(this.njNibPNp, view);
            }
        });
        AppCompatImageView appCompatImageView6 = this.ivSelfieDecline;
        if (appCompatImageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSelfieDecline");
        } else {
            appCompatImageView2 = appCompatImageView6;
        }
        appCompatImageView2.setOnClickListener(new View.OnClickListener() { // from class: m8.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomCameraUI.nhkrxQ(this.njNibPNp, view);
            }
        });
    }

    public final void s() {
        try {
            ProgressDialog progressDialog = this.mProgressDialog;
            if (progressDialog != null) {
                Intrinsics.checkNotNull(progressDialog);
                if (!progressDialog.isShowing() || isFinishing()) {
                    return;
                }
                ProgressDialog progressDialog2 = this.mProgressDialog;
                Intrinsics.checkNotNull(progressDialog2);
                progressDialog2.dismiss();
                this.mProgressDialog = null;
            }
        } catch (Exception unused) {
        }
    }

    public final void u() {
        LksRT6 lksRT6 = this.flashValue;
        TextView textView = null;
        if (lksRT6 == LksRT6.AUTO) {
            AppCompatImageView appCompatImageView = this.ivFlashCamera;
            if (appCompatImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivFlashCamera");
                appCompatImageView = null;
            }
            appCompatImageView.setImageResource(S8.VVpVRy.flash_auto);
            TextView textView2 = this.tvAuto;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAuto");
                textView2 = null;
            }
            textView2.setTextColor(Color.parseColor("#00B9FF"));
            TextView textView3 = this.tvOn;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvOn");
                textView3 = null;
            }
            textView3.setTextColor(Color.parseColor(SFConstants.SF_WHITE_COLOR_CONSTANT));
            TextView textView4 = this.tvOff;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvOff");
            } else {
                textView = textView4;
            }
            textView.setTextColor(Color.parseColor(SFConstants.SF_WHITE_COLOR_CONSTANT));
        } else if (lksRT6 == LksRT6.ON) {
            AppCompatImageView appCompatImageView2 = this.ivFlashCamera;
            if (appCompatImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivFlashCamera");
                appCompatImageView2 = null;
            }
            appCompatImageView2.setImageResource(S8.VVpVRy.flash_on);
            TextView textView5 = this.tvAuto;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAuto");
                textView5 = null;
            }
            textView5.setTextColor(Color.parseColor(SFConstants.SF_WHITE_COLOR_CONSTANT));
            TextView textView6 = this.tvOn;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvOn");
                textView6 = null;
            }
            textView6.setTextColor(Color.parseColor("#00B9FF"));
            TextView textView7 = this.tvOff;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvOff");
            } else {
                textView = textView7;
            }
            textView.setTextColor(Color.parseColor(SFConstants.SF_WHITE_COLOR_CONSTANT));
        } else if (lksRT6 == LksRT6.OFF) {
            AppCompatImageView appCompatImageView3 = this.ivFlashCamera;
            if (appCompatImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivFlashCamera");
                appCompatImageView3 = null;
            }
            appCompatImageView3.setImageResource(S8.VVpVRy.flash_off);
            TextView textView8 = this.tvAuto;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAuto");
                textView8 = null;
            }
            textView8.setTextColor(Color.parseColor(SFConstants.SF_WHITE_COLOR_CONSTANT));
            TextView textView9 = this.tvOn;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvOn");
                textView9 = null;
            }
            textView9.setTextColor(Color.parseColor(SFConstants.SF_WHITE_COLOR_CONSTANT));
            TextView textView10 = this.tvOff;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvOff");
            } else {
                textView = textView10;
            }
            textView.setTextColor(Color.parseColor("#00B9FF"));
        }
        if (ytgMq() != null) {
            jac3rpKK().uTIfLNK0(this.flashValue);
        }
    }

    public void utI2b6() {
        finish();
    }

    public final ConstraintLayout vzUOf() {
        ConstraintLayout constraintLayout = this.cameraLayout;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cameraLayout");
        return null;
    }

    public final ConstraintLayout xDFeab8G() {
        ConstraintLayout constraintLayout = this.pictureLayout;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pictureLayout");
        return null;
    }

    public final Boolean ytgMq() {
        if (this.camera2 != null) {
            return Boolean.TRUE;
        }
        return null;
    }

    public final String z4RQA(Bitmap bitmap) {
        try {
            Intrinsics.checkNotNull(bitmap);
            bitmap.getAllocationByteCount();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 40, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            int length = byteArray.length;
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        } catch (Exception unused) {
            s();
            return null;
        }
    }

    public void a(String imageValue) throws JSONException {
        String strN = n();
        if (TextUtils.isEmpty(p497q7.VVpVRy.zDWsfFRp(this))) {
            s();
            return;
        }
        if (!URLUtil.isValidUrl(strN)) {
            s();
            return;
        }
        String strAXYSYCVY = Lx1jI.aXYSYCVY(this, strN);
        Map<String, String> mapRNBr2J6 = rNBr2J6();
        mapRNBr2J6.put("channel", com.paytmbank.upgradeKyc.MY3jR.eszJ2B0a.jAM6dcNA());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("application", "paytmApp");
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ext", "png");
        jSONObject2.put(HawkEyeUtils.FILE_NAME, "selfie");
        jSONObject2.put(SFMiYa.KEY_CONTACT_MIMETYPE, "image/jpeg");
        jSONObject2.put("fileStream", imageValue);
        jSONArray.put(jSONObject2);
        jSONObject.put("documentDetailList", jSONArray);
        CJRCommonNetworkCallBuilder userFacing = com.paytmbank.upgradeKyc.helper.MY3jR.eszJ2B0a.eszJ2B0a().setContext(this).setType(CJRCommonNetworkCall.MethodType.POST).setRequestHeaders(mapRNBr2J6).setRequestBody(jSONObject.toString()).setModel(new RFQ3AA8()).setUrl(strAXYSYCVY).setScreenName("CustomCameraUI").setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING);
        com.paytmbank.upgradeKyc.AAnYcst aAnYcst = com.paytmbank.upgradeKyc.AAnYcst.eszJ2B0a;
        Intrinsics.checkNotNull(userFacing, "null cannot be cast to non-null type com.paytmbank.upgradeKyc.kycwrapper.KYCCJRCommonNetworkCallBuilder");
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = aAnYcst.eszJ2B0a((RNKsLmd) userFacing, new MY3jR()).build();
        if (Lx1jI.eGN7m5(getApplicationContext())) {
            cJRCommonNetworkCallBuild.performNetworkRequest();
            return;
        }
        s();
        String string = getString(VI3TfJlk.err_enable_network_heading);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(VI3TfJlk.err_nonetwork_msg);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        c1pvtY(string, string2);
    }

    public void b(String dmsId) {
        boolean z10 = !TextUtils.isEmpty(dmsId);
        Intent intent = new Intent();
        intent.putExtra("dmsID", dmsId);
        intent.putExtra("isSelfiUploaded", z10);
        setResult(-1, intent);
        finish();
    }

    public final void b(boolean isOnCrete) {
        ConstraintLayout constraintLayoutVzUOf = vzUOf();
        if (constraintLayoutVzUOf != null) {
            constraintLayoutVzUOf.setVisibility(0);
        }
        View viewFindViewById = findViewById(S8.SFMiYa.camera_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        nimiGA(new XR9Xco(this, (AutoFitTextureView) viewFindViewById));
        u();
        if (isOnCrete) {
            return;
        }
        rIHX3();
    }

    public final void a(boolean isOnCrete) {
        if (!VVpVRy.eLbhX59K(this, "android.permission.CAMERA")) {
            f();
        } else {
            b(isOnCrete);
        }
    }

    public final void a(Context context, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (context != null || isFinishing()) {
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
    }

    public final void a(String action, String screenName) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        a(screenName, action, null, "signal", true);
    }

    public final void a(String screenName, String action, HashMap eventMap, String analytics, boolean isPulse) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        UpgradeKycHelper.INSTANCE.getUpgradeKycListener().sendCustomGTMEvents(this, "kyc", action, eventMap, screenName, "kyc_new", analytics, isPulse);
    }

    public void a() {
        finish();
    }
}
