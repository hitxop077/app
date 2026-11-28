package com.paytmbank.upgradeKyc.activity;

import S8.Bv3FS;
import S8.HicDZW;
import S8.IMpOqqn;
import S8.ItX6BnZf;
import S8.U080F;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import com.paytmbank.kych5.utils.KycH5FlowUtil;
import com.paytmbank.upgradeKyc.K;
import com.paytmbank.upgradeKyc.MY3jR;
import fc6oya3h.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.deeplink.DeepLinkData;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013R*\u0010\u0017\u001a\n\u0018\u00010\u0015j\u0004\u0018\u0001`\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0012\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0016\u0010\u000f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001cR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001dR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/paytmbank/upgradeKyc/activity/KYCNavigationActivity;", "Lcom/paytmbank/upgradeKyc/K;", "<init>", "()V", "", "getPageCalledFor", SFMiYa.PUSH_GOLD_PROCEED, "", "getLayoutId", "()I", "getToolbarLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", KYCConstants.EXTRA_PAGE_CALLED_FOR, "", "flowType", "getDeepLinkData$kyc_consumerAppRelease", "(ILjava/lang/String;)V", "getDeepLinkData", "Lnet/one97/paytm/deeplink/DeepLinkData;", "Lcom/paytmbank/upgradeKyc/kyclibalias/KYCDeepLinkData;", "deepLinkData", "Lnet/one97/paytm/deeplink/DeepLinkData;", "()Lnet/one97/paytm/deeplink/DeepLinkData;", "setDeepLinkData$kyc_consumerAppRelease", "(Lnet/one97/paytm/deeplink/DeepLinkData;)V", "I", "Ljava/lang/String;", "keyToAddFetchKeyBridge", "valueToAddFetchKeyBridge", "", "isOpenAsBottomSheet", "Z", "Companion", "MY3jR", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KYCNavigationActivity extends K {
    private static final String FEATURE_TYPE_KYC_COMMON = "common";
    private static final String FEATURE_TYPE_KYC_COMMON_MINI = "common_mini";
    private static final String INTERNAL_FEATURE_TYPE = "proceed_video_kyc_internal";
    private DeepLinkData deepLinkData;
    private String flowType = "minKyc_others";
    private boolean isOpenAsBottomSheet;
    private String keyToAddFetchKeyBridge;
    private int pageCalledFor;
    private String valueToAddFetchKeyBridge;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements MY3jR.AAnYcst {
        public AAnYcst() {
        }

        @Override // com.paytmbank.upgradeKyc.MY3jR.AAnYcst
        public void a() {
            KYCNavigationActivity.this.proceed();
        }
    }

    private final void getPageCalledFor() {
        String stringExtra;
        if (getIntent() != null && getIntent().hasExtra(KYCConstants.EXTRA_PAGE_CALLED_FOR)) {
            this.pageCalledFor = getIntent().getIntExtra(KYCConstants.EXTRA_PAGE_CALLED_FOR, 0);
        }
        if (getIntent().getExtras() == null || !getIntent().hasExtra("flowType")) {
            stringExtra = "minKyc_others";
        } else {
            stringExtra = getIntent().getStringExtra("flowType");
            Intrinsics.checkNotNull(stringExtra);
        }
        this.flowType = stringExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void proceed() {
        Intent intent = getIntent();
        switch (this.pageCalledFor) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                String str = this.keyToAddFetchKeyBridge;
                if (str != null && this.valueToAddFetchKeyBridge != null) {
                    intent.putExtra("key", str);
                    intent.putExtra("value", this.valueToAddFetchKeyBridge);
                }
                intent.putExtra("isOpenAsBottomSheet", this.isOpenAsBottomSheet);
                intent.setClass(this, KYCH5HelperActivity.class);
                intent.putExtra(KYCConstants.EXTRA_DEEPLINK_DATA, this.deepLinkData);
                intent.setFlags(33554432);
                startActivity(intent);
                finish();
                break;
            default:
                finish();
                break;
        }
    }

    /* JADX INFO: renamed from: getDeepLinkData$kyc_consumerAppRelease, reason: from getter */
    public final DeepLinkData getDeepLinkData() {
        return this.deepLinkData;
    }

    @Override // com.paytmbank.upgradeKyc.K
    public int getLayoutId() {
        return U080F.activity_kyc_flow;
    }

    @Override // com.paytmbank.upgradeKyc.K
    public int getToolbarLayoutId() {
        return U080F.base_toolbar;
    }

    @Override // com.paytmbank.upgradeKyc.K, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        HicDZW.eszJ2B0a.aXYSYCVY(this, RFQ3AA8.eLbhX59K(this, Bv3FS.app_theme_color), true);
        getPageCalledFor();
        getDeepLinkData$kyc_consumerAppRelease(this.pageCalledFor, this.flowType);
        MY3jR.C1280MY3jR c1280MY3jR = MY3jR.eszJ2B0a;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        c1280MY3jR.osx7Pl0E(applicationContext, this, new AAnYcst());
    }

    public final void setDeepLinkData$kyc_consumerAppRelease(DeepLinkData deepLinkData) {
        this.deepLinkData = deepLinkData;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0091  */
    public final void getDeepLinkData$kyc_consumerAppRelease(int pageCalledFor, String flowType) {
        Uri.Builder builder;
        DeepLinkData deepLinkDataAXYSYCVY;
        Uri mDeepLinkUri;
        String mDeepLinkUrl;
        String mDeepLinkUrl2;
        String str;
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        if (pageCalledFor == 5 && getIntent() != null && getIntent().hasExtra("EXTRA_DEEP_LINK_DATA")) {
            Intent intent = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            this.deepLinkData = (DeepLinkData) ItX6BnZf.eszJ2B0a(intent, "EXTRA_DEEP_LINK_DATA", DeepLinkData.class);
        } else if (getIntent() != null && getIntent().hasExtra(KYCConstants.EXTRA_DEEPLINK_DATA)) {
            Intent intent2 = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
            this.deepLinkData = (DeepLinkData) ItX6BnZf.eszJ2B0a(intent2, KYCConstants.EXTRA_DEEPLINK_DATA, DeepLinkData.class);
        }
        DeepLinkData deepLinkData = this.deepLinkData;
        String str2 = YXAkFhvmrjl.GQpojyLPKSfuN;
        if (deepLinkData == null || (mDeepLinkUrl = deepLinkData.getMDeepLinkUrl()) == null || mDeepLinkUrl.length() == 0) {
            builder = null;
            if (pageCalledFor != 0) {
                switch (pageCalledFor) {
                    case 2:
                        deepLinkDataAXYSYCVY = IMpOqqn.eszJ2B0a(Intrinsics.areEqual(flowType, "minKyc_others") ? "nearby_kyc_centre" : "nearby_kyc_centre&flowType=" + flowType);
                        break;
                    case 3:
                        deepLinkDataAXYSYCVY = IMpOqqn.aXYSYCVY(str2);
                        break;
                    case 4:
                        deepLinkDataAXYSYCVY = IMpOqqn.aXYSYCVY("pan_update");
                        break;
                    case 5:
                        deepLinkDataAXYSYCVY = IMpOqqn.aXYSYCVY(Intrinsics.areEqual(flowType, "minKyc_others") ? "h5_vkyc" : "h5_vkyc&flowType=" + flowType);
                        break;
                    case 6:
                        deepLinkDataAXYSYCVY = IMpOqqn.aXYSYCVY(Intrinsics.areEqual(flowType, "minKyc_others") ? "homevisit" : "homevisit&flowType=" + flowType);
                        break;
                    case 7:
                        deepLinkDataAXYSYCVY = IMpOqqn.aXYSYCVY("app_update");
                        break;
                    case 8:
                        deepLinkDataAXYSYCVY = IMpOqqn.aXYSYCVY("upgrade_wallet");
                        break;
                    default:
                        deepLinkDataAXYSYCVY = IMpOqqn.aXYSYCVY("min_kyc&flowType=" + flowType);
                        break;
                }
            } else {
                deepLinkDataAXYSYCVY = IMpOqqn.aXYSYCVY("min_kyc&flowType=" + flowType);
            }
            this.deepLinkData = deepLinkDataAXYSYCVY;
        } else {
            DeepLinkData deepLinkData2 = this.deepLinkData;
            if (deepLinkData2 == null || (mDeepLinkUrl2 = deepLinkData2.getMDeepLinkUrl()) == null || mDeepLinkUrl2.length() == 0) {
                builder = null;
            } else {
                KycH5FlowUtil kycH5FlowUtil = KycH5FlowUtil.INSTANCE;
                Object objFindAQueryValue = kycH5FlowUtil.findAQueryValue(this.deepLinkData, "popup");
                if (objFindAQueryValue == null) {
                    objFindAQueryValue = Boolean.FALSE;
                }
                this.isOpenAsBottomSheet = Intrinsics.areEqual(objFindAQueryValue, Boolean.TRUE) || Intrinsics.areEqual(objFindAQueryValue, "true");
                if (pageCalledFor != 0) {
                    switch (pageCalledFor) {
                        case 3:
                            str = str2;
                            break;
                        case 4:
                            str = "pan_update";
                            break;
                        case 5:
                            if (Intrinsics.areEqual(flowType, INTERNAL_FEATURE_TYPE)) {
                                DeepLinkData deepLinkData3 = this.deepLinkData;
                                if ((deepLinkData3 != null ? deepLinkData3.getMDeepLinkUri() : null) != null) {
                                    this.valueToAddFetchKeyBridge = kycH5FlowUtil.appendQueryParams(kycH5FlowUtil.getUrl(this.deepLinkData), kycH5FlowUtil.getQueryParametrsMap(this.deepLinkData));
                                    this.keyToAddFetchKeyBridge = "vkycinternalH5Url";
                                }
                            }
                            str = !Intrinsics.areEqual(flowType, "minKyc_others") ? "h5_vkyc&flowType=" + flowType : "h5_vkyc";
                            break;
                        case 6:
                            str = !Intrinsics.areEqual(flowType, "minKyc_others") ? "homevisit&flowType=" + flowType : "homevisit";
                            break;
                        case 7:
                            str = "app_update";
                            break;
                        case 8:
                            str = "upgrade_wallet";
                            break;
                        default:
                            str = "min_kyc&flowType=" + flowType;
                            break;
                    }
                } else {
                    str = "min_kyc&flowType=" + flowType;
                }
                if (pageCalledFor == 2 || Intrinsics.areEqual(flowType, INTERNAL_FEATURE_TYPE)) {
                    builder = null;
                } else {
                    DeepLinkData deepLinkData4 = this.deepLinkData;
                    builder = null;
                    if (!StringsKt.equals$default(deepLinkData4 != null ? deepLinkData4.getMFeatureType() : null, FEATURE_TYPE_KYC_COMMON_MINI, false, 2, null)) {
                        DeepLinkData deepLinkData5 = this.deepLinkData;
                        if (!StringsKt.equals$default(deepLinkData5 != null ? deepLinkData5.getMFeatureType() : null, FEATURE_TYPE_KYC_COMMON, false, 2, null)) {
                            DeepLinkData deepLinkData6 = this.deepLinkData;
                            if (deepLinkData6 != null) {
                                deepLinkData6.setMFeatureType(FEATURE_TYPE_KYC_COMMON_MINI);
                            }
                            DeepLinkData deepLinkData7 = this.deepLinkData;
                            if (deepLinkData7 != null) {
                                String mDeepLinkUrl3 = deepLinkData7.getMDeepLinkUrl();
                                deepLinkData7.setMDeepLinkUrl((mDeepLinkUrl3 != null ? new Regex("\\bfeaturetype=.*?(&|$)").replaceFirst(mDeepLinkUrl3, "featuretype=" + FEATURE_TYPE_KYC_COMMON_MINI + "$1") : null) + "&open_screen=" + str);
                            }
                            DeepLinkData deepLinkData8 = this.deepLinkData;
                            if (deepLinkData8 != null) {
                                deepLinkData8.setMDeepLinkUri(Uri.parse(deepLinkData8.getMDeepLinkUrl()));
                            }
                        }
                    }
                }
            }
        }
        if (getIntent() == null || !getIntent().hasExtra("extra_home_data")) {
            return;
        }
        Intent intent3 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent3, "getIntent(...)");
        CJRHomePageItem cJRHomePageItem = (CJRHomePageItem) ItX6BnZf.aXYSYCVY(intent3, "extra_home_data", CJRHomePageItem.class);
        String kyc_name = cJRHomePageItem.getKyc_name();
        String aadhar_number = cJRHomePageItem.getAadhar_number();
        String callBackUrl = cJRHomePageItem.getCallBackUrl();
        DeepLinkData deepLinkData9 = this.deepLinkData;
        Uri.Builder builderBuildUpon = (deepLinkData9 == null || (mDeepLinkUri = deepLinkData9.getMDeepLinkUri()) == null) ? builder : mDeepLinkUri.buildUpon();
        if (builderBuildUpon != null) {
            builderBuildUpon.appendQueryParameter("name", kyc_name);
        }
        if (builderBuildUpon != null) {
            builderBuildUpon.appendQueryParameter("adhaarNumber", aadhar_number);
        }
        if (builderBuildUpon != null) {
            builderBuildUpon.appendQueryParameter("callbackUrl", callBackUrl);
        }
        DeepLinkData deepLinkData10 = this.deepLinkData;
        if (deepLinkData10 != null) {
            deepLinkData10.setMDeepLinkUri(builderBuildUpon != null ? builderBuildUpon.build() : builder);
        }
    }
}
