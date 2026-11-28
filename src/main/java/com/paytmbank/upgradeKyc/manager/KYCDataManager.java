package com.paytmbank.upgradeKyc.manager;

import S8.AfGFIA;
import S8.RNKsLmd;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.upgradeKyc.helper.GTMConstants;
import com.paytmbank.upgradeKyc.helper.UpgradeKycGTMHelper;
import com.paytmbank.upgradeKyc.utils.KycSharedPrefs;
import com.paytmbank.upgradeKyc.utils.Utility;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.CJRAadharPanDocList;
import net.one97.paytm.common.entity.CJRAadharPanGet;
import p497q7.Lx1jI;
import p497q7.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 42\u00020\u0001:\u000556784B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\f\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0011J\r\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u0003J\u001d\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001f¢\u0006\u0004\b\u0017\u0010 J\r\u0010!\u001a\u00020\u0007¢\u0006\u0004\b!\u0010\u0003R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\"R\u0018\u0010#\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00100\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00069"}, d2 = {"Lcom/paytmbank/upgradeKyc/manager/KYCDataManager;", "", "<init>", "()V", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lcom/paytmbank/upgradeKyc/kyclibalias/KYCIJRPaytmBankDataModel;", "response", "", "handlefullKycResponse", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "", "isNewWraper", "handleResponse", "(Lcom/paytm/network/model/IJRPaytmDataModel;Z)V", "KYCDataManager", "", "getErrorKycName", "()Ljava/lang/String;", "mKycName", "callNameinitializerResponse", "(Ljava/lang/String;)V", "Landroid/content/Context;", "context", "getKycName", "(Landroid/content/Context;Z)V", "getAuthName", "onLogout", "Lcom/paytmbank/upgradeKyc/manager/KYCDataManager$UpgradedNameInitailizeListner;", "listner", "getUpgradedKycName", "(Landroid/content/Context;Lcom/paytmbank/upgradeKyc/manager/KYCDataManager$UpgradedNameInitailizeListner;)V", "Lcom/paytmbank/upgradeKyc/manager/KYCDataManager$NameInitailizeListner;", "(Landroid/content/Context;Lcom/paytmbank/upgradeKyc/manager/KYCDataManager$NameInitailizeListner;)V", "destroyInstance", "Ljava/lang/String;", "mPanNumber", "mAadhaarNumber", "mFullKycName", "mListner", "Lcom/paytmbank/upgradeKyc/manager/KYCDataManager$NameInitailizeListner;", "mUpgradedListener", "Lcom/paytmbank/upgradeKyc/manager/KYCDataManager$UpgradedNameInitailizeListner;", "Lcom/paytmbank/upgradeKyc/manager/KYCDataManager$AAnYcst;", "mPanListener", "Lcom/paytmbank/upgradeKyc/manager/KYCDataManager$AAnYcst;", "Lcom/paytmbank/upgradeKyc/manager/KYCDataManager$MY3jR;", "mAadhaarListener", "Lcom/paytmbank/upgradeKyc/manager/KYCDataManager$MY3jR;", "mContext", "Landroid/content/Context;", "isAuthNameDisabled", "Z", "Companion", "NameInitailizeListner", "UpgradedNameInitailizeListner", "AAnYcst", "MY3jR", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KYCDataManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static KYCDataManager mInstance;
    private boolean isAuthNameDisabled;
    private MY3jR mAadhaarListener;
    private String mAadhaarNumber;
    private Context mContext;
    private String mFullKycName;
    private String mKycName;
    private NameInitailizeListner mListner;
    private AAnYcst mPanListener;
    private String mPanNumber;
    private UpgradedNameInitailizeListner mUpgradedListener;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/paytmbank/upgradeKyc/manager/KYCDataManager$Companion;", "", "<init>", "()V", "mInstance", "Lcom/paytmbank/upgradeKyc/manager/KYCDataManager;", "getInstance", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KYCDataManager getInstance() {
            if (KYCDataManager.mInstance == null) {
                synchronized (Reflection.getOrCreateKotlinClass(KYCDataManager.class)) {
                    try {
                        if (KYCDataManager.mInstance == null) {
                            KYCDataManager.mInstance = new KYCDataManager();
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            KYCDataManager kYCDataManager = KYCDataManager.mInstance;
            Intrinsics.checkNotNull(kYCDataManager);
            return kYCDataManager;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&¨\u0006\b"}, d2 = {"Lcom/paytmbank/upgradeKyc/manager/KYCDataManager$NameInitailizeListner;", "", "onNameInitialize", "", "name", "", "onNameInitializationError", "authName", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface NameInitailizeListner {
        void onNameInitializationError(String authName);

        void onNameInitialize(String name);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements AfGFIA {
        public final /* synthetic */ KYCDataManager aXYSYCVY;
        public final /* synthetic */ boolean eszJ2B0a;

        public RFQ3AA8(boolean z10, KYCDataManager kYCDataManager) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = kYCDataManager;
        }

        @Override // S8.AfGFIA
        public void aXYSYCVY(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            if (this.eszJ2B0a) {
                KYCDataManager kYCDataManager = this.aXYSYCVY;
                kYCDataManager.callNameinitializerResponse(kYCDataManager.getErrorKycName());
            } else {
                NameInitailizeListner nameInitailizeListner = this.aXYSYCVY.mListner;
                if (nameInitailizeListner != null) {
                    nameInitailizeListner.onNameInitializationError(this.aXYSYCVY.getAuthName());
                }
            }
        }

        @Override // S8.AfGFIA
        public void eszJ2B0a(IJRPaytmDataModel iJRPaytmDataModel) {
            boolean z10 = this.eszJ2B0a;
            if (z10) {
                this.aXYSYCVY.handlefullKycResponse(iJRPaytmDataModel);
            } else {
                this.aXYSYCVY.handleResponse(iJRPaytmDataModel, z10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/paytmbank/upgradeKyc/manager/KYCDataManager$UpgradedNameInitailizeListner;", "", "onNameInitialize", "", "name", "", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface UpgradedNameInitailizeListner {
        void onNameInitialize(String name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callNameinitializerResponse(String mKycName) {
        UpgradedNameInitailizeListner upgradedNameInitailizeListner = this.mUpgradedListener;
        if (upgradedNameInitailizeListner != null) {
            upgradedNameInitailizeListner.onNameInitialize(mKycName);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getAuthName() {
        String string = "";
        if (this.isAuthNameDisabled) {
            return "";
        }
        if (!TextUtils.isEmpty(Lx1jI.ax4dV(this.mContext))) {
            String strAx4dV = Lx1jI.ax4dV(this.mContext);
            Intrinsics.checkNotNullExpressionValue(strAx4dV, "getFirstName(...)");
            string = StringsKt.trim((CharSequence) strAx4dV).toString();
        }
        if (!TextUtils.isEmpty(Lx1jI.pwNLHN6(this.mContext))) {
            String strPwNLHN6 = Lx1jI.pwNLHN6(this.mContext);
            Intrinsics.checkNotNullExpressionValue(strPwNLHN6, "getLastName(...)");
            string = string + " " + StringsKt.trim((CharSequence) strPwNLHN6).toString();
        }
        String strQ1ORKN = Lx1jI.q1ORKN(StringsKt.trim((CharSequence) string).toString());
        Intrinsics.checkNotNullExpressionValue(strQ1ORKN, "capitalizeFirstLetter(...)");
        return strQ1ORKN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getErrorKycName() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleResponse(IJRPaytmDataModel response, boolean isNewWraper) {
        NameInitailizeListner nameInitailizeListner;
        if (response == null || !(response instanceof CJRAadharPanGet)) {
            return;
        }
        CJRAadharPanGet cJRAadharPanGet = (CJRAadharPanGet) response;
        if (cJRAadharPanGet.getStatus() == null || !StringsKt.equals(cJRAadharPanGet.getStatus(), "ERROR", true) || (nameInitailizeListner = this.mListner) == null) {
            String firstname = !TextUtils.isEmpty(cJRAadharPanGet.getFirstname()) ? cJRAadharPanGet.getFirstname() : "";
            if (!TextUtils.isEmpty(cJRAadharPanGet.getLastname())) {
                firstname = firstname + " " + cJRAadharPanGet.getLastname();
            }
            if (!TextUtils.isEmpty(firstname)) {
                this.mKycName = firstname;
                KycSharedPrefs kycSharedPrefs = KycSharedPrefs.INSTANCE;
                Context context = this.mContext;
                Intrinsics.checkNotNull(context);
                String str = this.mKycName;
                Intrinsics.checkNotNull(str);
                kycSharedPrefs.setKYCName(context, str);
                if (isNewWraper) {
                    callNameinitializerResponse(Lx1jI.q1ORKN(this.mKycName));
                } else {
                    NameInitailizeListner nameInitailizeListner2 = this.mListner;
                    if (nameInitailizeListner2 != null) {
                        nameInitailizeListner2.onNameInitialize(Utility.getEncryptedData(Lx1jI.q1ORKN(this.mKycName)));
                    }
                }
            } else if (isNewWraper) {
                callNameinitializerResponse(getErrorKycName());
            } else {
                NameInitailizeListner nameInitailizeListner3 = this.mListner;
                if (nameInitailizeListner3 != null) {
                    nameInitailizeListner3.onNameInitializationError(getAuthName());
                }
            }
        } else if (isNewWraper) {
            callNameinitializerResponse(getErrorKycName());
        } else {
            nameInitailizeListner.onNameInitializationError(getAuthName());
        }
        if (cJRAadharPanGet.getStatus() == null || cJRAadharPanGet.getDocuments() == null) {
            return;
        }
        List<CJRAadharPanDocList> documents = cJRAadharPanGet.getDocuments();
        Intrinsics.checkNotNullExpressionValue(documents, "getDocuments(...)");
        int size = documents.size();
        if (size < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            if (documents.get(i10).getDocCode() != null) {
                if (StringsKt.equals(documents.get(i10).getDocCode(), "aadhar", true)) {
                    KycSharedPrefs kycSharedPrefs2 = KycSharedPrefs.INSTANCE;
                    Context context2 = this.mContext;
                    Intrinsics.checkNotNull(context2);
                    String docValue = documents.get(i10).getDocValue();
                    Intrinsics.checkNotNullExpressionValue(docValue, "getDocValue(...)");
                    kycSharedPrefs2.setAadhaarNumber(context2, docValue);
                } else if (StringsKt.equals(documents.get(i10).getDocCode(), "pan", true)) {
                    KycSharedPrefs kycSharedPrefs3 = KycSharedPrefs.INSTANCE;
                    Context context3 = this.mContext;
                    Intrinsics.checkNotNull(context3);
                    String docValue2 = documents.get(i10).getDocValue();
                    Intrinsics.checkNotNullExpressionValue(docValue2, "getDocValue(...)");
                    kycSharedPrefs3.setPanNumber(context3, docValue2);
                }
            }
            if (i10 == size) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlefullKycResponse(IJRPaytmDataModel response) {
        if (response == null || !(response instanceof CJRAadharPanGet)) {
            callNameinitializerResponse(getErrorKycName());
            return;
        }
        CJRAadharPanGet cJRAadharPanGet = (CJRAadharPanGet) response;
        if (cJRAadharPanGet.getStatus() != null && StringsKt.equals(cJRAadharPanGet.getStatus(), "ERROR", true)) {
            callNameinitializerResponse(getErrorKycName());
            return;
        }
        if (!cJRAadharPanGet.isKycDone()) {
            callNameinitializerResponse(getErrorKycName());
            return;
        }
        String firstname = !TextUtils.isEmpty(cJRAadharPanGet.getFirstname()) ? cJRAadharPanGet.getFirstname() : "";
        if (!TextUtils.isEmpty(cJRAadharPanGet.getLastname())) {
            firstname = firstname + " " + cJRAadharPanGet.getLastname();
        }
        if (TextUtils.isEmpty(firstname)) {
            callNameinitializerResponse(getErrorKycName());
            return;
        }
        this.mFullKycName = firstname;
        KycSharedPrefs kycSharedPrefs = KycSharedPrefs.INSTANCE;
        Context context = this.mContext;
        Intrinsics.checkNotNull(context);
        String str = this.mFullKycName;
        Intrinsics.checkNotNull(str);
        kycSharedPrefs.setfullKYCName(context, str);
        callNameinitializerResponse(Lx1jI.q1ORKN(this.mFullKycName));
    }

    public final void destroyInstance() {
        mInstance = null;
    }

    public final void getKycName(Context context, NameInitailizeListner listner) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listner, "listner");
        this.mListner = listner;
        if (TextUtils.isEmpty(this.mKycName)) {
            String kYCName = KycSharedPrefs.INSTANCE.getKYCName(context);
            this.mKycName = kYCName;
            if (TextUtils.isEmpty(kYCName)) {
                this.mListner = listner;
                this.mContext = context.getApplicationContext();
                getKycName(context, false);
                return;
            }
        }
        NameInitailizeListner nameInitailizeListner = this.mListner;
        if (nameInitailizeListner != null) {
            nameInitailizeListner.onNameInitialize(Utility.getEncryptedData(Lx1jI.q1ORKN(this.mKycName)));
        }
    }

    public final void getUpgradedKycName(Context context, UpgradedNameInitailizeListner listner) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listner, "listner");
        this.mUpgradedListener = listner;
        if (listner != null) {
            listner.onNameInitialize(getErrorKycName());
        }
    }

    public final void onLogout() {
        this.mKycName = "";
        this.mPanNumber = "";
        this.mAadhaarNumber = "";
        mInstance = null;
    }

    private final void getKycName(Context context, boolean isNewWraper) {
        UpgradeKycGTMHelper companion;
        UpgradeKycGTMHelper.Companion companion2 = UpgradeKycGTMHelper.INSTANCE;
        String string = null;
        if (companion2.getInstance() != null && (companion = companion2.getInstance()) != null) {
            string = companion.getString(GTMConstants.KEY_KYC_PROFILE_FETCH_V2);
        }
        if (!URLUtil.isValidUrl(string)) {
            if (isNewWraper) {
                callNameinitializerResponse(getErrorKycName());
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(VVpVRy.zDWsfFRp(context))) {
            if (isNewWraper) {
                callNameinitializerResponse(getErrorKycName());
                return;
            }
            return;
        }
        String strAXYSYCVY = Lx1jI.aXYSYCVY(context, string);
        HashMap map = new HashMap();
        String strZDWsfFRp = VVpVRy.zDWsfFRp(context);
        Intrinsics.checkNotNullExpressionValue(strZDWsfFRp, "getSSOToken(...)");
        map.put("session_token", strZDWsfFRp);
        map.put("channel", com.paytmbank.upgradeKyc.MY3jR.eszJ2B0a.jAM6dcNA());
        CJRCommonNetworkCallBuilder userFacing = com.paytmbank.upgradeKyc.helper.MY3jR.eszJ2B0a.eszJ2B0a().setContext(context).setType(CJRCommonNetworkCall.MethodType.GET).setRequestHeaders(map).setModel(new CJRAadharPanGet()).setUrl(strAXYSYCVY).setScreenName(KYCDataManager.class.getName()).setVerticalId(CJRCommonNetworkCall.VerticalId.KYC).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING);
        com.paytmbank.upgradeKyc.AAnYcst aAnYcst = com.paytmbank.upgradeKyc.AAnYcst.eszJ2B0a;
        Intrinsics.checkNotNull(userFacing, "null cannot be cast to non-null type com.paytmbank.upgradeKyc.kycwrapper.KYCCJRCommonNetworkCallBuilder");
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = aAnYcst.eszJ2B0a((RNKsLmd) userFacing, new RFQ3AA8(isNewWraper, this)).build();
        if (Lx1jI.eGN7m5(context)) {
            cJRCommonNetworkCallBuild.performNetworkRequest();
        } else if (isNewWraper) {
            callNameinitializerResponse(getErrorKycName());
        }
    }

    private final void KYCDataManager() {
    }
}
