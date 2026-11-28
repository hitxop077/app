package com.paytmbank.imageupload.camera;

import S8.Lx1jI;
import S8.N1vNRFSd;
import S8.VI3TfJlk;
import S8.XR9Xco;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.Volley;
import com.paytmbank.imageupload.camera.CustomCKycCameraUI;
import com.paytmbank.kych5.bridge.ImageUploadLibraryPlugin;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;
import p497q7.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0015\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0018\u0010\u0006J\u000f\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u0006J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u0006J!\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b%\u0010#J\u0019\u0010'\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b'\u0010#J\u0019\u0010*\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010\u0006J\u000f\u0010,\u001a\u00020\tH\u0002¢\u0006\u0004\b,\u0010\u0006J\u000f\u0010-\u001a\u00020\tH\u0002¢\u0006\u0004\b-\u0010\u0006J\u000f\u0010.\u001a\u00020\tH\u0002¢\u0006\u0004\b.\u0010\u0006J\u000f\u0010/\u001a\u00020\tH\u0002¢\u0006\u0004\b/\u0010\u0006R\u0018\u00102\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0018\u00106\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00101R\u0018\u00108\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00101R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u00101R\u0016\u0010C\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010;R\u0016\u0010E\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010;R\u0018\u0010H\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010K\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010JR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010Q\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010NR\u0016\u0010S\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010N¨\u0006T"}, d2 = {"Lcom/paytmbank/imageupload/camera/CustomCKycCameraUI;", "Lcom/paytmbank/imageupload/camera/CustomCameraUI;", "Lcom/android/volley/Response$Listener;", "", "Lcom/android/volley/Response$ErrorListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "n", "()Ljava/lang/String;", "", "rNBr2J6", "()Ljava/util/Map;", "apiResonse", "base64Image", "", "isFooterTextClicked", "pJRO5", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", SFMiYa.CREDIT_BANK, "onBackPressed", "utI2b6", "egsKh", "Landroid/content/Context;", "context", "imageData", "Ljava/io/File;", "t6vEnjR", "(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;", "imageValue", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Ljava/lang/String;)V", "dmsId", "b", "response", "c", "Lcom/android/volley/VolleyError;", AddMoneyConstants.THIRD_PARTY_ERROR, "onErrorResponse", "(Lcom/android/volley/VolleyError;)V", "B", "akPTh9t", "j22Ow9vN", "f4bPf", "aunfN", "Ljava/lang/String;", "title", "lxTJQA", "subTitle", "c7YX1WU9", "footerTitle", "unpHX", "uploadType", "", "jac3rpKK", "I", "cameraFacing", "egwiL", "Z", "isFlipCamera", "hPPIn", "apiDetail", "tEbMphw", "blockSide", "vzUOf", "defaultCameraSlide", "tsE7SX", "Ljava/lang/Boolean;", "apiRequired", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "bottomPanView", "Landroid/widget/TextView;", "gWHlGdCk", "Landroid/widget/TextView;", "titleView", "mmRtg", "footerTextView", "iAc5tE", "descpView", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomCKycCameraUI extends CustomCameraUI implements Response.Listener<String>, Response.ErrorListener {

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public boolean isFlipCamera;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public TextView titleView;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public String apiDetail;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public TextView descpView;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public int cameraFacing;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public TextView footerTextView;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public ConstraintLayout bottomPanView;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public int blockSide;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public Boolean apiRequired;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public int defaultCameraSlide;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public String title = "";

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public String subTitle = "";

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public String footerTitle = "";

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public String uploadType = "";

    public CustomCKycCameraUI() {
        ImageUploadLibraryPlugin.Companion mY3jR = ImageUploadLibraryPlugin.INSTANCE;
        this.cameraFacing = mY3jR.uTIfLNK0();
        this.apiDetail = "";
        this.blockSide = mY3jR.osx7Pl0E();
        this.defaultCameraSlide = mY3jR.oZ7qYn();
        this.apiRequired = Boolean.FALSE;
    }

    public static final void fuOP47Cb(CustomCKycCameraUI customCKycCameraUI, View view) {
        customCKycCameraUI.c();
    }

    public static final void lMYBjm1Z(CustomCKycCameraUI customCKycCameraUI, View view) throws JSONException {
        customCKycCameraUI.egsKh();
    }

    public static final void rpQQ1bZ(CustomCKycCameraUI customCKycCameraUI, View view) {
        customCKycCameraUI.pJRO5(null, null, Boolean.TRUE);
    }

    public final void B() {
        this.bottomPanView = (ConstraintLayout) findViewById(S8.SFMiYa.bottomPanView);
        this.titleView = (TextView) findViewById(S8.SFMiYa.titleView);
        this.footerTextView = (TextView) findViewById(S8.SFMiYa.footerTextView);
        this.descpView = (TextView) findViewById(S8.SFMiYa.descpView);
    }

    public final void C() {
        Intent intent = new Intent();
        intent.putExtra(ImageUploadLibraryPlugin.INSTANCE.uYRSwDm(), true);
        intent.putExtra("isClosed", true);
        setResult(0, intent);
        finish();
        try {
            if (N1vNRFSd.eLbhX59K() == null || N1vNRFSd.eLbhX59K().eszJ2B0a() == null) {
                return;
            }
            N1vNRFSd.eLbhX59K().eszJ2B0a().callBack(-1, intent);
        } catch (Exception unused) {
        }
    }

    @Override // com.paytmbank.imageupload.camera.CustomCameraUI
    public void a(String imageValue) throws IOException {
        String strN = n();
        if (TextUtils.isEmpty(VVpVRy.zDWsfFRp(this))) {
            s();
            return;
        }
        if (!URLUtil.isValidUrl(strN)) {
            s();
            return;
        }
        Map mapRNBr2J6 = rNBr2J6();
        File fileT6vEnjR = t6vEnjR(this, imageValue);
        HashMap map = new HashMap();
        if (fileT6vEnjR != null) {
            map.put("file", fileT6vEnjR);
            Lx1jI lx1jI = new Lx1jI(this, strN, this, this, map, null, mapRNBr2J6, 1);
            if (p497q7.Lx1jI.eGN7m5(getApplicationContext())) {
                RequestQueue requestQueueNewRequestQueue = Volley.newRequestQueue(this);
                Intrinsics.checkNotNullExpressionValue(requestQueueNewRequestQueue, "newRequestQueue(...)");
                requestQueueNewRequestQueue.add(lx1jI);
            } else {
                s();
                String string = getString(VI3TfJlk.err_enable_network_heading);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = getString(VI3TfJlk.err_nonetwork_msg);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                c1pvtY(string, string2);
            }
        }
    }

    public final void akPTh9t() {
        ConstraintLayout constraintLayout = null;
        if (!TextUtils.isEmpty(this.title)) {
            TextView textView = this.titleView;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                textView = null;
            }
            textView.setText(this.title);
        }
        if (TextUtils.isEmpty(this.footerTitle)) {
            ConstraintLayout constraintLayout2 = this.bottomPanView;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomPanView");
            } else {
                constraintLayout = constraintLayout2;
            }
            constraintLayout.setVisibility(8);
        } else {
            TextView textView2 = this.footerTextView;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("footerTextView");
                textView2 = null;
            }
            textView2.setText(this.footerTitle);
            ConstraintLayout constraintLayout3 = this.bottomPanView;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomPanView");
            } else {
                constraintLayout = constraintLayout3;
            }
            constraintLayout.setVisibility(0);
        }
        j22Ow9vN();
    }

    @Override // com.paytmbank.imageupload.camera.CustomCameraUI
    public void b(String dmsId) {
        super.b(dmsId);
    }

    @Override // com.android.volley.Response.Listener
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onResponse(String response) {
        if (TextUtils.isEmpty(response)) {
            C();
            return;
        }
        ImageView imageViewQfNLGfG = qfNLGfG();
        Drawable drawable = imageViewQfNLGfG != null ? imageViewQfNLGfG.getDrawable() : null;
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        String strZ4RQA = z4RQA(bitmapDrawable != null ? bitmapDrawable.getBitmap() : null);
        if (strZ4RQA != null) {
            pJRO5(response, strZ4RQA, Boolean.FALSE);
        }
    }

    @Override // com.paytmbank.imageupload.camera.CustomCameraUI
    public void egsKh() throws JSONException {
        Boolean bool = this.apiRequired;
        Boolean bool2 = Boolean.FALSE;
        if (!Intrinsics.areEqual(bool, bool2)) {
            super.egsKh();
            return;
        }
        ImageView imageViewQfNLGfG = qfNLGfG();
        Drawable drawable = imageViewQfNLGfG != null ? imageViewQfNLGfG.getDrawable() : null;
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        String strZ4RQA = z4RQA(bitmapDrawable != null ? bitmapDrawable.getBitmap() : null);
        if (strZ4RQA != null) {
            pJRO5(null, strZ4RQA, bool2);
        }
    }

    public final void f4bPf() {
        XR9Xco xR9XcoJac3rpKK;
        XR9Xco xR9XcoJac3rpKK2;
        XR9Xco xR9XcoJac3rpKK3;
        XR9Xco xR9XcoJac3rpKK4;
        try {
            int i10 = this.blockSide;
            ImageUploadLibraryPlugin.Companion mY3jR = ImageUploadLibraryPlugin.INSTANCE;
            if (i10 == mY3jR.osx7Pl0E()) {
                AppCompatImageView appCompatImageViewJjhZYMmG = jjhZYMmG();
                if (appCompatImageViewJjhZYMmG != null) {
                    appCompatImageViewJjhZYMmG.setVisibility(0);
                }
                if (this.defaultCameraSlide == mY3jR.oZ7qYn()) {
                    if (ytgMq() == null || (xR9XcoJac3rpKK4 = jac3rpKK()) == null) {
                        return;
                    }
                    xR9XcoJac3rpKK4.rtsRj(1);
                    return;
                }
                if (this.defaultCameraSlide != mY3jR.rjljd6i() || ytgMq() == null || (xR9XcoJac3rpKK3 = jac3rpKK()) == null) {
                    return;
                }
                xR9XcoJac3rpKK3.rtsRj(0);
                return;
            }
            if (this.blockSide == mY3jR.zDWsfFRp()) {
                if (ytgMq() != null && (xR9XcoJac3rpKK2 = jac3rpKK()) != null) {
                    xR9XcoJac3rpKK2.rtsRj(0);
                }
                AppCompatImageView appCompatImageViewJjhZYMmG2 = jjhZYMmG();
                if (appCompatImageViewJjhZYMmG2 != null) {
                    appCompatImageViewJjhZYMmG2.setVisibility(4);
                    return;
                }
                return;
            }
            if (this.blockSide == mY3jR.eLbhX59K()) {
                if (ytgMq() != null && (xR9XcoJac3rpKK = jac3rpKK()) != null) {
                    xR9XcoJac3rpKK.rtsRj(1);
                }
                AppCompatImageView appCompatImageViewJjhZYMmG3 = jjhZYMmG();
                if (appCompatImageViewJjhZYMmG3 != null) {
                    appCompatImageViewJjhZYMmG3.setVisibility(4);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void j22Ow9vN() {
        TextView textView = null;
        if (TextUtils.isEmpty(this.subTitle)) {
            TextView textView2 = this.descpView;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descpView");
            } else {
                textView = textView2;
            }
            textView.setVisibility(8);
            return;
        }
        TextView textView3 = this.descpView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descpView");
            textView3 = null;
        }
        textView3.setVisibility(0);
        TextView textView4 = this.descpView;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descpView");
        } else {
            textView = textView4;
        }
        textView.setText(this.subTitle);
    }

    @Override // com.paytmbank.imageupload.camera.CustomCameraUI
    public String n() {
        return !TextUtils.isEmpty(this.apiDetail) ? new JSONObject(this.apiDetail).optString("url") : "";
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (vzUOf().getVisibility() == 0) {
            C();
            super.onBackPressed();
            return;
        }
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

    @Override // com.paytmbank.imageupload.camera.CustomCameraUI, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getIntent() != null) {
            Intent intent = getIntent();
            ImageUploadLibraryPlugin.Companion mY3jR = ImageUploadLibraryPlugin.INSTANCE;
            if (intent.hasExtra(mY3jR.mTWLV())) {
                this.title = getIntent().getStringExtra(mY3jR.mTWLV());
            }
        }
        if (getIntent() != null) {
            Intent intent2 = getIntent();
            ImageUploadLibraryPlugin.Companion mY3jR2 = ImageUploadLibraryPlugin.INSTANCE;
            if (intent2.hasExtra(mY3jR2.yxejkub())) {
                this.subTitle = getIntent().getStringExtra(mY3jR2.yxejkub());
            }
        }
        if (getIntent() != null) {
            Intent intent3 = getIntent();
            ImageUploadLibraryPlugin.Companion mY3jR3 = ImageUploadLibraryPlugin.INSTANCE;
            if (intent3.hasExtra(mY3jR3.q1ORKN())) {
                this.footerTitle = getIntent().getStringExtra(mY3jR3.q1ORKN());
            }
        }
        if (getIntent() != null) {
            Intent intent4 = getIntent();
            ImageUploadLibraryPlugin.Companion mY3jR4 = ImageUploadLibraryPlugin.INSTANCE;
            if (intent4.hasExtra(mY3jR4.dUI84())) {
                this.cameraFacing = getIntent().getIntExtra(mY3jR4.dUI84(), mY3jR4.uTIfLNK0());
            }
        }
        if (getIntent() != null) {
            Intent intent5 = getIntent();
            ImageUploadLibraryPlugin.Companion mY3jR5 = ImageUploadLibraryPlugin.INSTANCE;
            if (intent5.hasExtra(mY3jR5.qLLw0g())) {
                this.isFlipCamera = getIntent().getBooleanExtra(mY3jR5.qLLw0g(), false);
            }
        }
        if (getIntent() != null) {
            Intent intent6 = getIntent();
            ImageUploadLibraryPlugin.Companion mY3jR6 = ImageUploadLibraryPlugin.INSTANCE;
            if (intent6.hasExtra(mY3jR6.eszJ2B0a())) {
                String stringExtra = getIntent().getStringExtra(mY3jR6.eszJ2B0a());
                Intrinsics.checkNotNull(stringExtra);
                this.apiDetail = stringExtra;
            }
        }
        if (getIntent() != null) {
            Intent intent7 = getIntent();
            ImageUploadLibraryPlugin.Companion mY3jR7 = ImageUploadLibraryPlugin.INSTANCE;
            if (intent7.hasExtra(mY3jR7.ivfTYNl())) {
                this.blockSide = getIntent().getIntExtra(mY3jR7.ivfTYNl(), mY3jR7.osx7Pl0E());
            }
        }
        if (getIntent() != null) {
            Intent intent8 = getIntent();
            ImageUploadLibraryPlugin.Companion mY3jR8 = ImageUploadLibraryPlugin.INSTANCE;
            if (intent8.hasExtra(mY3jR8.zPJpxWz())) {
                this.defaultCameraSlide = getIntent().getIntExtra(mY3jR8.zPJpxWz(), mY3jR8.oZ7qYn());
            }
        }
        if (getIntent() != null) {
            Intent intent9 = getIntent();
            ImageUploadLibraryPlugin.Companion mY3jR9 = ImageUploadLibraryPlugin.INSTANCE;
            if (intent9.hasExtra(mY3jR9.aXYSYCVY())) {
                this.apiRequired = Boolean.valueOf(getIntent().getBooleanExtra(mY3jR9.aXYSYCVY(), false));
            }
        }
        B();
        f4bPf();
        akPTh9t();
        Button button = (Button) findViewById(S8.SFMiYa.btn_proceed);
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: m8.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws JSONException {
                    CustomCKycCameraUI.lMYBjm1Z(this.njNibPNp, view);
                }
            });
        }
        TextView textView = (TextView) findViewById(S8.SFMiYa.tv_retakeSelfie);
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: m8.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CustomCKycCameraUI.fuOP47Cb(this.njNibPNp, view);
                }
            });
        }
        ConstraintLayout constraintLayout = this.bottomPanView;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomPanView");
            constraintLayout = null;
        }
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: m8.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomCKycCameraUI.rpQQ1bZ(this.njNibPNp, view);
            }
        });
    }

    @Override // com.android.volley.Response.ErrorListener
    public void onErrorResponse(VolleyError error) {
        C();
    }

    public final void pJRO5(String apiResonse, String base64Image, Boolean isFooterTextClicked) {
        Intent intent = new Intent();
        intent.putExtra(ImageUploadLibraryPlugin.INSTANCE.uYRSwDm(), true);
        if (Intrinsics.areEqual(isFooterTextClicked, Boolean.TRUE)) {
            intent.putExtra("textclicked", true);
        } else if (!TextUtils.isEmpty(base64Image)) {
            intent.putExtra("base64Image", base64Image);
        }
        setResult(-1, intent);
        finish();
        try {
            if (N1vNRFSd.eLbhX59K() == null || N1vNRFSd.eLbhX59K().eszJ2B0a() == null) {
                return;
            }
            N1vNRFSd.eLbhX59K().eszJ2B0a().callBack(-1, intent);
        } catch (Exception unused) {
        }
    }

    @Override // com.paytmbank.imageupload.camera.CustomCameraUI
    public Map rNBr2J6() {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(this.apiDetail)) {
            String strOptString = new JSONObject(this.apiDetail).optString(SFAsyncDataSourceManager.DESTINATION_HEADER);
            if (!TextUtils.isEmpty(strOptString)) {
                JSONObject jSONObject = new JSONObject(strOptString);
                Iterator<String> itKeys = jSONObject.keys();
                while (true) {
                    Intrinsics.checkNotNull(itKeys);
                    if (!itKeys.hasNext()) {
                        break;
                    }
                    String next = itKeys.next();
                    map.put(next, jSONObject.optString(next));
                }
            }
        }
        return map;
    }

    public final File t6vEnjR(Context context, String imageData) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        byte[] bArrDecode = Base64.decode(imageData, 0);
        File fileCreateTempFile = File.createTempFile("image", null, context.getCacheDir());
        Intrinsics.checkNotNullExpressionValue(fileCreateTempFile, "createTempFile(...)");
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileCreateTempFile));
            try {
                bufferedOutputStream.write(bArrDecode);
                try {
                    return fileCreateTempFile;
                } catch (IOException e10) {
                    return fileCreateTempFile;
                }
            } catch (IOException e11) {
                ImageUploadLibraryPlugin.INSTANCE.uYRSwDm();
                e11.getMessage();
                return null;
            } finally {
                try {
                    bufferedOutputStream.close();
                } catch (IOException e12) {
                    ImageUploadLibraryPlugin.INSTANCE.uYRSwDm();
                    e12.getMessage();
                }
            }
        } catch (FileNotFoundException e13) {
            ImageUploadLibraryPlugin.INSTANCE.uYRSwDm();
            e13.getMessage();
            return null;
        }
    }

    @Override // com.paytmbank.imageupload.camera.CustomCameraUI
    public void utI2b6() {
        C();
        super.utI2b6();
    }

    @Override // com.paytmbank.imageupload.camera.CustomCameraUI, com.paytmbank.imageupload.camera.MY3jR.InterfaceC1269MY3jR
    public void a() {
        C();
        super.a();
    }
}
