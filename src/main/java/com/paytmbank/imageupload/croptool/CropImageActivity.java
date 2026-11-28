package com.paytmbank.imageupload.croptool;

import S8.Bv3FS;
import S8.HicDZW;
import S8.U080F;
import S8.VI3TfJlk;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import bvyou.W7Cnq5;
import com.paytm.utility.permission.JQAVH;
import com.paytm.utility.permission.VVpVRy;
import com.paytmbank.imageupload.croptool.CropImageActivity;
import com.paytmbank.upgradeKyc.helper.UpgradeKycHelper;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0015¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u0007J\u000f\u0010\u000e\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000e\u0010\u0007J\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0007J)\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u000e\u0010\u001d\u001a\n\u0018\u00010\u001bj\u0004\u0018\u0001`\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\nH\u0004¢\u0006\u0004\b$\u0010\u0007J\u0017\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u0010H\u0004¢\u0006\u0004\b&\u0010'J\u0011\u0010(\u001a\u0004\u0018\u00010\u0019H\u0004¢\u0006\u0004\b(\u0010)J1\u0010+\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u000e\u0010\u001d\u001a\n\u0018\u00010\u001bj\u0004\u0018\u0001`\u001c2\u0006\u0010*\u001a\u00020\u0010H\u0004¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\nH\u0004¢\u0006\u0004\b-\u0010\u0007J1\u0010.\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u000e\u0010\u001d\u001a\n\u0018\u00010\u001bj\u0004\u0018\u0001`\u001c2\u0006\u0010*\u001a\u00020\u0010H\u0004¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\n2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\nH\u0002¢\u0006\u0004\b4\u0010\u0007J\u000f\u0010&\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010\u0007J)\u0010;\u001a\u00020\n2\f\u00107\u001a\b\u0012\u0004\u0012\u000206052\n\u0010:\u001a\u000608j\u0002`9H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\nH\u0002¢\u0006\u0004\b=\u0010\u0007R\u0016\u0010@\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010B\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010AR\u0018\u0010D\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010CR\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020N0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006R"}, d2 = {"Lcom/paytmbank/imageupload/croptool/CropImageActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "Lcom/paytmbank/upgradeKyc/kyclibalias/KYCBaseActivity;", "Lcom/paytmbank/imageupload/croptool/PBCropImageView$GU39Hcg;", "Lcom/paytmbank/imageupload/croptool/PBCropImageView$LNd998w;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "onBackPressed", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/paytmbank/imageupload/croptool/PBCropImageView;", SFConstants.VIEW, "Landroid/net/Uri;", "uri", "Ljava/lang/Exception;", "Lkotlin/Exception;", AddMoneyConstants.THIRD_PARTY_ERROR, "fDw2PHn", "(Lcom/paytmbank/imageupload/croptool/PBCropImageView;Landroid/net/Uri;Ljava/lang/Exception;)V", "Lcom/paytmbank/imageupload/croptool/PBCropImageView$MY3jR;", "result", "iH2Sq1o7", "(Lcom/paytmbank/imageupload/croptool/PBCropImageView;Lcom/paytmbank/imageupload/croptool/PBCropImageView$MY3jR;)V", "b", "degrees", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(I)V", "gmzPK", "()Landroid/net/Uri;", "sampleSize", "vo5p9AUA", "(Landroid/net/Uri;Ljava/lang/Exception;I)V", "f", "z4RQA", "(Landroid/net/Uri;Ljava/lang/Exception;I)Landroid/content/Intent;", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "e", "", "", "permission", "Lcom/paytm/utility/permission/VVpVRy$MY3jR;", "Lcom/paytmbank/upgradeKyc/kyclibalias/KYCPermissionWrapperConsentType;", "consentType", "ldrPnFf5", "([Ljava/lang/String;Lcom/paytm/utility/permission/VVpVRy$MY3jR;)V", "d", "njNibPNp", "Lcom/paytmbank/imageupload/croptool/PBCropImageView;", "mPBCropImageView", "Landroid/net/Uri;", "mCropImageUri", "Ljava/lang/String;", "filePath", "", "zYD7SXW6", "Z", "isForCameraFlow", "Lcom/paytmbank/imageupload/croptool/e;", "xINpNt2d", "Lcom/paytmbank/imageupload/croptool/e;", "mOptions", "Lby9d0b1/AAnYcst;", "Lby9d0b1/XbU7b;", "fdmP9GD", "Lby9d0b1/AAnYcst;", "pickImage", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CropImageActivity extends PaytmActivity implements PBCropImageView.GU39Hcg, PBCropImageView.LNd998w, View.OnClickListener {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final by9d0b1.AAnYcst pickImage = registerForActivityResult(new W7Cnq5(), new by9d0b1.MY3jR() { // from class: n8.MY3jR
        @Override // by9d0b1.MY3jR
        public final void eszJ2B0a(Object obj) {
            CropImageActivity.nimiGA(this.eszJ2B0a, (Uri) obj);
        }
    });

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String filePath;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public PBCropImageView mPBCropImageView;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Uri mCropImageUri;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public e mOptions;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean isForCameraFlow;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends JQAVH {
        public MY3jR() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onCancelled() {
            super.onCancelled();
            CropImageActivity.this.f();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList deniedPermissions) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deniedPermissions, "deniedPermissions");
            super.onDenied(context, deniedPermissions);
            Toast.makeText(CropImageActivity.this, VI3TfJlk.kyc_permission_not_granted, 1).show();
            CropImageActivity.this.f();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList grantedPermissions) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(grantedPermissions, "grantedPermissions");
            if (((String) grantedPermissions.get(0)).equals("android.permission.CAMERA")) {
                CropImageActivity.this.a();
                return;
            }
            if (CropImageActivity.this.isForCameraFlow) {
                CropImageActivity.this.a();
                return;
            }
            if (CropImageActivity.this.mCropImageUri == null) {
                Toast.makeText(CropImageActivity.this, VI3TfJlk.kyc_permission_not_granted, 1).show();
                CropImageActivity.this.f();
                return;
            }
            PBCropImageView pBCropImageView = CropImageActivity.this.mPBCropImageView;
            if (pBCropImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPBCropImageView");
                pBCropImageView = null;
            }
            pBCropImageView.setImageUriAsync(CropImageActivity.this.mCropImageUri);
        }
    }

    public static final void nimiGA(CropImageActivity cropImageActivity, Uri uri) {
        if (uri == null) {
            cropImageActivity.e();
            return;
        }
        cropImageActivity.isForCameraFlow = false;
        cropImageActivity.mCropImageUri = uri;
        PBCropImageView pBCropImageView = cropImageActivity.mPBCropImageView;
        if (pBCropImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPBCropImageView");
            pBCropImageView = null;
        }
        pBCropImageView.setImageUriAsync(cropImageActivity.mCropImageUri);
    }

    public final void a() {
        this.pickImage.aXYSYCVY(by9d0b1.W7Cnq5.eszJ2B0a(W7Cnq5.LNd998w.eszJ2B0a));
    }

    public final void b() {
        PBCropImageView pBCropImageView;
        e eVar = this.mOptions;
        if (eVar != null) {
            Intrinsics.checkNotNull(eVar);
            if (eVar.xDFeab8G) {
                vo5p9AUA(null, null, 1);
                return;
            }
            Uri uriGmzPK = gmzPK();
            PBCropImageView pBCropImageView2 = this.mPBCropImageView;
            if (pBCropImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPBCropImageView");
                pBCropImageView = null;
            } else {
                pBCropImageView = pBCropImageView2;
            }
            e eVar2 = this.mOptions;
            Intrinsics.checkNotNull(eVar2);
            Bitmap.CompressFormat compressFormat = eVar2.rNBr2J6;
            e eVar3 = this.mOptions;
            Intrinsics.checkNotNull(eVar3);
            int i10 = eVar3.gWHlGdCk;
            e eVar4 = this.mOptions;
            Intrinsics.checkNotNull(eVar4);
            int i11 = eVar4.mmRtg;
            e eVar5 = this.mOptions;
            Intrinsics.checkNotNull(eVar5);
            int i12 = eVar5.iAc5tE;
            e eVar6 = this.mOptions;
            Intrinsics.checkNotNull(eVar6);
            pBCropImageView.oZ7qYn(uriGmzPK, compressFormat, i10, i11, i12, eVar6.jjhZYMmG);
        }
    }

    public final void d() {
        ((ImageView) findViewById(S8.SFMiYa.close)).setOnClickListener(this);
        ((LinearLayout) findViewById(S8.SFMiYa.rel_center_crop)).setOnClickListener(this);
        ((LinearLayout) findViewById(S8.SFMiYa.rel_left_crop)).setOnClickListener(this);
        ((LinearLayout) findViewById(S8.SFMiYa.rel_ryt_crop)).setOnClickListener(this);
        ((TextView) findViewById(S8.SFMiYa.done_crop_tv)).setOnClickListener(this);
    }

    public final void e() {
        UpgradeKycHelper.INSTANCE.getUpgradeKycListener().logHawkEyeEventForRootedDeviceCheck(getApplicationContext(), "CropImageActivity", "Android_Picker", "uri is null in result", "uri is null in result");
    }

    public final void f() {
        setResult(0);
        finish();
        try {
            if (S8.N1vNRFSd.eLbhX59K() == null || S8.N1vNRFSd.eLbhX59K().eszJ2B0a() == null) {
                return;
            }
            S8.N1vNRFSd.eLbhX59K().eszJ2B0a().callBack(0, null);
        } catch (Exception unused) {
        }
    }

    @Override // com.paytmbank.imageupload.croptool.PBCropImageView.GU39Hcg
    public void fDw2PHn(PBCropImageView view, Uri uri, Exception error) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(uri, "uri");
        PBCropImageView pBCropImageView = null;
        if (error != null) {
            vo5p9AUA(null, error, 1);
            return;
        }
        e eVar = this.mOptions;
        if (eVar != null) {
            if (eVar.kTQyJgB != null) {
                PBCropImageView pBCropImageView2 = this.mPBCropImageView;
                if (pBCropImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPBCropImageView");
                    pBCropImageView2 = null;
                }
                pBCropImageView2.setCropRect(eVar.kTQyJgB);
            }
            if (eVar.qfNLGfG > -1) {
                PBCropImageView pBCropImageView3 = this.mPBCropImageView;
                if (pBCropImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPBCropImageView");
                } else {
                    pBCropImageView = pBCropImageView3;
                }
                pBCropImageView.setRotatedDegrees(eVar.qfNLGfG);
            }
        }
    }

    public final Uri gmzPK() {
        if (StringsKt.equals(Environment.getExternalStorageState(), "mounted", true)) {
            try {
                String strValueOf = this.filePath;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(getExternalFilesDir(Environment.DIRECTORY_PICTURES));
                }
                File file = new File(strValueOf);
                if (file.exists() ? true : file.mkdirs()) {
                    return Uri.fromFile(new File(strValueOf + "/picture.jpg"));
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // com.paytmbank.imageupload.croptool.PBCropImageView.LNd998w
    public void iH2Sq1o7(PBCropImageView view, PBCropImageView.MY3jR result) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(result, "result");
        vo5p9AUA(result.dUI84(), result.eLbhX59K(), result.osx7Pl0E());
    }

    public final void ldrPnFf5(String[] permission, VVpVRy.MY3jR consentType) {
        VVpVRy.rjljd6i(this, permission, consentType, "kyc", CropImageActivity.class.getSimpleName(), "permission_on_crop_img", new MY3jR());
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 200) {
            if (resultCode == 0) {
                f();
            }
            if (resultCode == -1) {
                this.isForCameraFlow = false;
                this.mCropImageUri = d.aXYSYCVY(this, data);
                PBCropImageView pBCropImageView = this.mPBCropImageView;
                if (pBCropImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPBCropImageView");
                    pBCropImageView = null;
                }
                pBCropImageView.setImageUriAsync(this.mCropImageUri);
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        f();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        if (v10.getId() == S8.SFMiYa.close) {
            f();
            return;
        }
        if (v10.getId() == S8.SFMiYa.rel_center_crop) {
            b();
            return;
        }
        if (v10.getId() == S8.SFMiYa.rel_left_crop) {
            e eVar = this.mOptions;
            if (eVar != null) {
                a(-eVar.utI2b6);
                return;
            }
            return;
        }
        if (v10.getId() != S8.SFMiYa.rel_ryt_crop) {
            if (v10.getId() == S8.SFMiYa.done_crop_tv) {
                b();
            }
        } else {
            e eVar2 = this.mOptions;
            if (eVar2 != null) {
                a(eVar2.utI2b6);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0081  */
    /* JADX WARN: Code duplicated, block: B:24:0x0089  */
    /* JADX WARN: Code duplicated, block: B:25:0x0095  */
    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        com.paytmbank.upgradeKyc.MY3jR.eszJ2B0a.zDWsfFRp(this);
        setContentView(U080F.kyc_crop_image_activity);
        HicDZW.eszJ2B0a.aXYSYCVY(this, fc6oya3h.RFQ3AA8.eLbhX59K(this, Bv3FS.app_theme_color), true);
        this.mPBCropImageView = (PBCropImageView) findViewById(S8.SFMiYa.cropImageView);
        this.filePath = getIntent().getStringExtra("CROP_IMAGE_FILE_PATH");
        Bundle bundleExtra = getIntent().getBundleExtra("CROP_IMAGE_EXTRA_BUNDLE");
        PBCropImageView pBCropImageView = null;
        this.mCropImageUri = bundleExtra != null ? (Uri) bundleExtra.getParcelable("CROP_IMAGE_EXTRA_SOURCE") : null;
        this.mOptions = bundleExtra != null ? (e) bundleExtra.getParcelable("CROP_IMAGE_EXTRA_OPTIONS") : null;
        if (savedInstanceState == null) {
            Uri uri = this.mCropImageUri;
            if (uri != null) {
                Boolean boolValueOf = Boolean.valueOf(uri.equals(Uri.EMPTY));
                Intrinsics.checkNotNull(boolValueOf);
                if (boolValueOf.booleanValue()) {
                    this.isForCameraFlow = true;
                    if (d.osx7Pl0E(this)) {
                        ldrPnFf5(new String[]{"android.permission.CAMERA"}, VVpVRy.MY3jR.CAMERA);
                    } else {
                        a();
                    }
                } else {
                    PBCropImageView pBCropImageView2 = this.mPBCropImageView;
                    if (pBCropImageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mPBCropImageView");
                    } else {
                        pBCropImageView = pBCropImageView2;
                    }
                    pBCropImageView.setImageUriAsync(this.mCropImageUri);
                }
            } else {
                this.isForCameraFlow = true;
                if (d.osx7Pl0E(this)) {
                    ldrPnFf5(new String[]{"android.permission.CAMERA"}, VVpVRy.MY3jR.CAMERA);
                } else {
                    a();
                }
            }
        }
        d();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        PBCropImageView pBCropImageView = this.mPBCropImageView;
        PBCropImageView pBCropImageView2 = null;
        if (pBCropImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPBCropImageView");
            pBCropImageView = null;
        }
        pBCropImageView.setOnSetImageUriCompleteListener(this);
        PBCropImageView pBCropImageView3 = this.mPBCropImageView;
        if (pBCropImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPBCropImageView");
        } else {
            pBCropImageView2 = pBCropImageView3;
        }
        pBCropImageView2.setOnCropImageCompleteListener(this);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        PBCropImageView pBCropImageView = this.mPBCropImageView;
        if (pBCropImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPBCropImageView");
            pBCropImageView = null;
        }
        pBCropImageView.setOnSetImageUriCompleteListener(null);
        PBCropImageView pBCropImageView2 = this.mPBCropImageView;
        if (pBCropImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPBCropImageView");
            pBCropImageView2 = null;
        }
        pBCropImageView2.setOnCropImageCompleteListener(null);
    }

    public final void vo5p9AUA(Uri uri, Exception error, int sampleSize) {
        int i10 = error == null ? -1 : 204;
        Intent intentZ4RQA = z4RQA(uri, error, sampleSize);
        setResult(i10, intentZ4RQA);
        finish();
        try {
            if (S8.N1vNRFSd.eLbhX59K() == null || S8.N1vNRFSd.eLbhX59K().eszJ2B0a() == null) {
                return;
            }
            S8.N1vNRFSd.eLbhX59K().eszJ2B0a().callBack(i10, intentZ4RQA);
        } catch (Exception unused) {
        }
    }

    public final Intent z4RQA(Uri uri, Exception error, int sampleSize) {
        PBCropImageView pBCropImageView = this.mPBCropImageView;
        PBCropImageView pBCropImageView2 = null;
        if (pBCropImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPBCropImageView");
            pBCropImageView = null;
        }
        Uri imageUri = pBCropImageView.getImageUri();
        PBCropImageView pBCropImageView3 = this.mPBCropImageView;
        if (pBCropImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPBCropImageView");
            pBCropImageView3 = null;
        }
        float[] cropPoints = pBCropImageView3.getCropPoints();
        PBCropImageView pBCropImageView4 = this.mPBCropImageView;
        if (pBCropImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPBCropImageView");
            pBCropImageView4 = null;
        }
        Rect cropRect = pBCropImageView4.getCropRect();
        PBCropImageView pBCropImageView5 = this.mPBCropImageView;
        if (pBCropImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPBCropImageView");
            pBCropImageView5 = null;
        }
        int rotatedDegrees = pBCropImageView5.getRotatedDegrees();
        PBCropImageView pBCropImageView6 = this.mPBCropImageView;
        if (pBCropImageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPBCropImageView");
        } else {
            pBCropImageView2 = pBCropImageView6;
        }
        d.b bVar = new d.b(imageUri, uri, error, cropPoints, cropRect, rotatedDegrees, pBCropImageView2.getWholeImageRect(), sampleSize);
        Intent intent = new Intent();
        intent.putExtras(getIntent());
        intent.putExtra("CROP_IMAGE_EXTRA_RESULT", bVar);
        return intent;
    }

    public final void a(int degrees) {
        PBCropImageView pBCropImageView = this.mPBCropImageView;
        if (pBCropImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPBCropImageView");
            pBCropImageView = null;
        }
        pBCropImageView.ivfTYNl(degrees);
    }
}
