package com.paytmbank.walletnew;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import androidx.fragment.app.Fragment;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import com.paytmbank.walletnew.utilitycommon.WalletEncryptedResult;
import com.paytmbank.walletnew.utilitycommon.WalletNetworkDataEncryption;
import com.paytmbank.walletnew.utilitycommon.common.model.ContactRecentResponse;
import com.paytmbank.walletnew.utilitycommon.common.model.RecentPayeeDetailsRequest;
import com.paytmbank.walletnew.utilitycommon.common.model.SendMoneyRequestModel;
import com.paytmbank.walletnew.utilitycommon.common.model.SendMoneyV2;
import com.paytmbank.walletnew.utilitycommon.common.model.UpdateRecentResponse;
import com.paytmbank.walletnew.utilitycommon.common.model.WalletLimitsResponseModelAddMoneyV2;
import com.paytmbank.walletnew.utilitycommon.common.paymethodresponse.CJPayMethodResponse;
import com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack;
import com.paytmbank.walletnew.walletaddmoney.newdesign.listeners.NameInitailizeListenerAddMoneyKYC;
import com.paytmbank.walletnew.walletaddmoney.newdesign.model.WalletLimitsReqDataModelV2;
import com.paytmbank.walletnew.walletforMT.WalletAPIConstant;
import com.paytmbank.walletnew.walletlanding.model.AMCashWalletV2;
import com.paytmbank.walletnew.walletlanding.model.HawkEyeFlowName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.common.entity.p2p.WalletPaymentCallbackListener;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W implements IKE5V1 {
    public static W dUI84;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public final Fragment aXYSYCVY;
    public final String eLbhX59K;
    public final Context eszJ2B0a;
    public final CJRQRScanResultModel ivfTYNl;
    public boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PBNetworkCommonApiListener {
        public final /* synthetic */ DuP75 njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public AAnYcst(DuP75 duP75, String str) {
            this.njNibPNp = duP75;
            this.vo5p9AUA = str;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            networkCustomError.setUrl(this.vo5p9AUA);
            DuP75 duP75 = this.njNibPNp;
            if (duP75 != null) {
                duP75.onError(networkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            DuP75 duP75 = this.njNibPNp;
            if (duP75 != null) {
                duP75.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r implements PBNetworkCommonApiListener {
        public final /* synthetic */ DuP75 njNibPNp;

        public AXWzg4r(DuP75 duP75) {
            this.njNibPNp = duP75;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            DuP75 duP75 = this.njNibPNp;
            if (duP75 != null) {
                duP75.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            DuP75 duP75 = this.njNibPNp;
            if (duP75 != null) {
                duP75.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements PBNetworkCommonApiListener {
        public final /* synthetic */ DuP75 njNibPNp;

        public Bv3FS(DuP75 duP75) {
            this.njNibPNp = duP75;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            DuP75 duP75 = this.njNibPNp;
            if (duP75 != null) {
                duP75.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            DuP75 duP75 = this.njNibPNp;
            if (duP75 != null) {
                duP75.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements FtzTzIH2.LNd998w {
        public final /* synthetic */ DuP75 eszJ2B0a;

        public GU39Hcg(DuP75 duP75) {
            this.eszJ2B0a = duP75;
        }

        @Override // com.paytmbank.walletnew.FtzTzIH2.RFQ3AA8
        public void a() {
            DuP75 duP75 = this.eszJ2B0a;
            if (duP75 != null) {
                duP75.onError(null);
            }
        }

        @Override // com.paytmbank.walletnew.FtzTzIH2.LNd998w
        public void aXYSYCVY(JnjO6rX jnjO6rX) {
            DuP75 duP75 = this.eszJ2B0a;
            if (duP75 != null) {
                duP75.onSuccess(jnjO6rX);
            }
        }

        @Override // com.paytmbank.walletnew.FtzTzIH2.RFQ3AA8
        public void handleError(PBNetworkCustomError pBNetworkCustomError) {
            DuP75 duP75 = this.eszJ2B0a;
            if (duP75 != null) {
                duP75.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.walletnew.FtzTzIH2.RFQ3AA8
        public void jdF33N(PBCommonNetworkCall cjrCommonNetworkCall) {
            Intrinsics.checkNotNullParameter(cjrCommonNetworkCall, "cjrCommonNetworkCall");
            DuP75 duP75 = this.eszJ2B0a;
            if (duP75 != null) {
                duP75.onError(null);
            }
        }

        @Override // com.paytmbank.walletnew.FtzTzIH2.RFQ3AA8
        public void wtGiK9b(PBNetworkCustomError customError) {
            Intrinsics.checkNotNullParameter(customError, "customError");
            DuP75 duP75 = this.eszJ2B0a;
            if (duP75 != null) {
                duP75.onError(null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a implements PBNetworkCommonApiListener {
        public final /* synthetic */ DuP75 njNibPNp;

        public Gyx10a(DuP75 duP75) {
            this.njNibPNp = duP75;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            DuP75 duP75 = this.njNibPNp;
            if (duP75 != null) {
                duP75.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            DuP75 duP75 = this.njNibPNp;
            if (duP75 != null) {
                duP75.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements PBNetworkCommonApiListener {
        public final /* synthetic */ DuP75 njNibPNp;

        public HicDZW(DuP75 duP75) {
            this.njNibPNp = duP75;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            DuP75 duP75 = this.njNibPNp;
            if (duP75 != null) {
                duP75.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            DuP75 duP75 = this.njNibPNp;
            if (duP75 != null) {
                duP75.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements NameInitailizeListenerAddMoneyKYC {
        public final /* synthetic */ DuP75 eszJ2B0a;

        public JQAVH(DuP75 duP75) {
            this.eszJ2B0a = duP75;
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.newdesign.listeners.NameInitailizeListenerAddMoneyKYC
        public void onNameInitializationError(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            FGC3qkj fGC3qkj = new FGC3qkj(name);
            DuP75 duP75 = this.eszJ2B0a;
            if (duP75 != null) {
                duP75.onSuccess(fGC3qkj);
            }
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.newdesign.listeners.NameInitailizeListenerAddMoneyKYC
        public void onNameInitialize(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            FGC3qkj fGC3qkj = new FGC3qkj(name);
            DuP75 duP75 = this.eszJ2B0a;
            if (duP75 != null) {
                duP75.onSuccess(fGC3qkj);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi implements PBNetworkCommonApiListener {
        public final /* synthetic */ WalletMTCallBack njNibPNp;

        public JmXmcSi(WalletMTCallBack walletMTCallBack) {
            this.njNibPNp = walletMTCallBack;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            WalletMTCallBack walletMTCallBack = this.njNibPNp;
            if (walletMTCallBack != null) {
                walletMTCallBack.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            WalletMTCallBack walletMTCallBack = this.njNibPNp;
            if (walletMTCallBack != null) {
                walletMTCallBack.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements FtzTzIH2.MY3jR {
        public final /* synthetic */ DuP75 eszJ2B0a;

        public LNd998w(DuP75 duP75) {
            this.eszJ2B0a = duP75;
        }

        @Override // com.paytmbank.walletnew.FtzTzIH2.RFQ3AA8
        public void a() {
            DuP75 duP75 = this.eszJ2B0a;
            if (duP75 != null) {
                duP75.onError(null);
            }
        }

        @Override // com.paytmbank.walletnew.FtzTzIH2.MY3jR
        public void eLbhX59K(SwmaT swmaT) {
            DuP75 duP75 = this.eszJ2B0a;
            if (duP75 != null) {
                duP75.onSuccess(swmaT);
            }
        }

        @Override // com.paytmbank.walletnew.FtzTzIH2.RFQ3AA8
        public void handleError(PBNetworkCustomError pBNetworkCustomError) {
            DuP75 duP75 = this.eszJ2B0a;
            if (duP75 != null) {
                duP75.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.walletnew.FtzTzIH2.RFQ3AA8
        public void jdF33N(PBCommonNetworkCall cjrCommonNetworkCall) {
            Intrinsics.checkNotNullParameter(cjrCommonNetworkCall, "cjrCommonNetworkCall");
            DuP75 duP75 = this.eszJ2B0a;
            if (duP75 != null) {
                duP75.onError(null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements PBNetworkCommonApiListener {
        public final /* synthetic */ DuP75 njNibPNp;

        public Lx1jI(DuP75 duP75) {
            this.njNibPNp = duP75;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            DuP75 duP75 = this.njNibPNp;
            if (duP75 != null) {
                duP75.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            DuP75 duP75 = this.njNibPNp;
            if (duP75 != null) {
                duP75.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized W eszJ2B0a(Context context, Fragment fragment) {
            try {
                Intrinsics.checkNotNullParameter(context, "context");
                if (W.dUI84 == null) {
                    W.dUI84 = new W(context, fragment, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return W.dUI84;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements FtzTzIH2.AAnYcst {
        @Override // com.paytmbank.walletnew.FtzTzIH2.RFQ3AA8
        public void jdF33N(PBCommonNetworkCall cjrCommonNetworkCall) {
            Intrinsics.checkNotNullParameter(cjrCommonNetworkCall, "cjrCommonNetworkCall");
        }

        @Override // com.paytmbank.walletnew.FtzTzIH2.AAnYcst
        public void a(String str) {
        }

        @Override // com.paytmbank.walletnew.FtzTzIH2.RFQ3AA8
        public void a() {
        }

        @Override // com.paytmbank.walletnew.FtzTzIH2.AAnYcst
        public void eszJ2B0a(REBykYG rEBykYG) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc implements PBNetworkCommonApiListener {
        public final /* synthetic */ DuP75 njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public NUIvmoc(DuP75 duP75, String str) {
            this.njNibPNp = duP75;
            this.vo5p9AUA = str;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            networkCustomError.setUrl(this.vo5p9AUA);
            DuP75 duP75 = this.njNibPNp;
            if (duP75 != null) {
                duP75.onError(networkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            DuP75 duP75 = this.njNibPNp;
            if (duP75 != null) {
                duP75.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 implements PBNetworkCommonApiListener {
        public final /* synthetic */ WalletMTCallBack njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public O5Z56VT6(WalletMTCallBack walletMTCallBack, String str) {
            this.njNibPNp = walletMTCallBack;
            this.vo5p9AUA = str;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            networkCustomError.setUrl(this.vo5p9AUA);
            WalletMTCallBack walletMTCallBack = this.njNibPNp;
            if (walletMTCallBack != null) {
                walletMTCallBack.onError(networkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            WalletMTCallBack walletMTCallBack = this.njNibPNp;
            if (walletMTCallBack != null) {
                walletMTCallBack.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PBNetworkCommonApiListener {
        public final /* synthetic */ WalletMTCallBack njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public RFQ3AA8(WalletMTCallBack walletMTCallBack, String str) {
            this.njNibPNp = walletMTCallBack;
            this.vo5p9AUA = str;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            networkCustomError.setUrl(this.vo5p9AUA);
            WalletMTCallBack walletMTCallBack = this.njNibPNp;
            if (walletMTCallBack != null) {
                walletMTCallBack.onError(networkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            WalletMTCallBack walletMTCallBack = this.njNibPNp;
            if (walletMTCallBack != null) {
                walletMTCallBack.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa implements PBNetworkCommonApiListener {
        public final /* synthetic */ DuP75 njNibPNp;

        public SFMiYa(DuP75 duP75) {
            this.njNibPNp = duP75;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            DuP75 duP75 = this.njNibPNp;
            if (duP75 != null) {
                duP75.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            DuP75 duP75 = this.njNibPNp;
            if (duP75 != null) {
                duP75.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F implements PBNetworkCommonApiListener {
        public final /* synthetic */ WalletMTCallBack njNibPNp;

        public U080F(WalletMTCallBack walletMTCallBack) {
            this.njNibPNp = walletMTCallBack;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            WalletMTCallBack walletMTCallBack = this.njNibPNp;
            if (walletMTCallBack != null) {
                walletMTCallBack.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            WalletMTCallBack walletMTCallBack = this.njNibPNp;
            if (walletMTCallBack != null) {
                walletMTCallBack.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk implements PBNetworkCommonApiListener {
        public final /* synthetic */ WalletMTCallBack njNibPNp;

        public VI3TfJlk(WalletMTCallBack walletMTCallBack) {
            this.njNibPNp = walletMTCallBack;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            WalletMTCallBack walletMTCallBack = this.njNibPNp;
            if (walletMTCallBack != null) {
                walletMTCallBack.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            WalletMTCallBack walletMTCallBack = this.njNibPNp;
            if (walletMTCallBack != null) {
                walletMTCallBack.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy implements PBNetworkCommonApiListener {
        public final /* synthetic */ DuP75 njNibPNp;

        public VVpVRy(DuP75 duP75) {
            this.njNibPNp = duP75;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            DuP75 duP75 = this.njNibPNp;
            if (duP75 != null) {
                duP75.onError(pBNetworkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            DuP75 duP75 = this.njNibPNp;
            if (duP75 != null) {
                duP75.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements PBNetworkCommonApiListener {
        public final /* synthetic */ Ref.ObjectRef fdmP9GD;
        public final /* synthetic */ Ref.ObjectRef gmzPK;
        public final /* synthetic */ DuP75 njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String vskcqLTQ;
        public final /* synthetic */ Ref.ObjectRef xINpNt2d;
        public final /* synthetic */ Ref.LongRef zYD7SXW6;

        public W7Cnq5(DuP75 duP75, String str, Ref.ObjectRef objectRef, Ref.LongRef longRef, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, String str2) {
            this.njNibPNp = duP75;
            this.vo5p9AUA = str;
            this.gmzPK = objectRef;
            this.zYD7SXW6 = longRef;
            this.xINpNt2d = objectRef2;
            this.fdmP9GD = objectRef3;
            this.vskcqLTQ = str2;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            this.njNibPNp.onError(pBNetworkCustomError);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            this.njNibPNp.onSuccess(pBNetworkDataModel);
            String json = new Gson().toJson(pBNetworkDataModel);
            AZpXlk8 aZpXlk8 = AZpXlk8.eszJ2B0a;
            AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
            aZpXlk8.zPJpxWz(companion.getAddMoneyListener().getApplicationContext(), (String) this.gmzPK.element, json, true);
            this.zYD7SXW6.element = System.currentTimeMillis() / ((long) 1000);
            long j10 = this.zYD7SXW6.element;
            aZpXlk8.rjljd6i(companion.getAddMoneyListener().getApplicationContext(), (String) this.xINpNt2d.element, this.zYD7SXW6.element, true);
            aZpXlk8.zPJpxWz(companion.getAddMoneyListener().getApplicationContext(), (String) this.fdmP9GD.element, this.vskcqLTQ, true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements PBNetworkCommonApiListener {
        public final /* synthetic */ DuP75 njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public XbU7b(DuP75 duP75, String str) {
            this.njNibPNp = duP75;
            this.vo5p9AUA = str;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            networkCustomError.setUrl(this.vo5p9AUA);
            DuP75 duP75 = this.njNibPNp;
            if (duP75 != null) {
                duP75.onError(networkCustomError);
            }
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            DuP75 duP75 = this.njNibPNp;
            if (duP75 != null) {
                duP75.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001¨\u0006\u0005"}, d2 = {"com/paytmbank/walletnew/W$d", "Lcom/google/gson/reflect/TypeToken;", "", "", "", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends TypeToken<Map<String, ? extends Object>> {
    }

    public /* synthetic */ W(Context context, Fragment fragment, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, fragment);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public boolean a() {
        return this.zDWsfFRp;
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void bsO5Vo(DuP75 duP75) {
        Context context = this.eszJ2B0a;
        if (context == null) {
            return;
        }
        YPuLKyXn.zDWsfFRp(context).eszJ2B0a(new GU39Hcg(duP75));
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void c1pvtY(String str, DuP75 duP75) {
        String strRjljd6i;
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String strELbhX59K = p497q7.Lx1jI.eLbhX59K(this.eszJ2B0a, companion.getAddMoneyListener().getStringfromGTM("amWalletCardApi", "https://product.paytmbank.com/product/ext/v1/cards/") + str + companion.getAddMoneyListener().getStringfromGTM("amWalletCardApiUnblock", "/unblock?product=PREPAID_CARD"));
        HashMap map = new HashMap();
        map.put("User-Token", p497q7.VVpVRy.zDWsfFRp(this.eszJ2B0a));
        String bankSSOToken = companion.getAddMoneyListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.eszJ2B0a().eszJ2B0a(new AXWzg4r(duP75)).setUrl(strELbhX59K).setModel(new AMUnblockedCard(null, null, null, null, null, 31, null)).setRequestHeaders(map).setType(PBCommonNetworkCall.MethodType.PUT).setContext(this.eszJ2B0a).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        if (p497q7.Lx1jI.eGN7m5(this.eszJ2B0a)) {
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void dUI84(DuP75 duP75, String str) {
        if (p497q7.Lx1jI.eGN7m5(this.eszJ2B0a)) {
            String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_WALLET_FREEZE_BANNER_DETAILS_URL, AddMoneyGTMConstants.BANk_FETCH_LANDING_DETAIL_URL);
            String str2 = p497q7.Lx1jI.eLbhX59K(this.eszJ2B0a, stringfromGTM) + "&channel=paytmbank";
            if (!URLUtil.isValidUrl(str2)) {
                HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, "fetchWalletFreezeDetails()", "", "LOG_DATA", "WALLET_LANDING", "CONFIGURATION_ISSUE"), "Invalid URL of GTM Key: am_wallet_freeze_banner_details_url", stringfromGTM);
                return;
            }
            HashMap map = new HashMap();
            map.put("ssotoken", p497q7.VVpVRy.zDWsfFRp(this.eszJ2B0a));
            map.put("Content-Type", "application/json");
            map.put("channel", "paytmbank");
            PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.eszJ2B0a().eszJ2B0a(new HicDZW(duP75)).setUrl(str2).setModel(new DUbrP2J()).setRequestHeaders(map).setContext(this.eszJ2B0a).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            pBCommonNetworkCallBuild.setTag(str);
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void eImdmIyv(String str, boolean z10) {
        Context context = this.eszJ2B0a;
        if (context == null) {
            return;
        }
        QFe8e qFe8eZDWsfFRp = YPuLKyXn.zDWsfFRp(context);
        Intrinsics.checkNotNull(str);
        qFe8eZDWsfFRp.eLbhX59K(str, z10, new N1vNRFSd());
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void eLbhX59K(DuP75 duP75, String str) {
        if (this.eszJ2B0a == null) {
            return;
        }
        AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getKycName(this.eszJ2B0a, new JQAVH(duP75));
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void eTQUrp(String str, String str2, DuP75 duP75) {
        HashMap map = new HashMap();
        String lowerCase = "Authorization".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        map.put(lowerCase, p497q7.VVpVRy.zDWsfFRp(companion.getAddMoneyListener().getApplicationContext()));
        map.put("Content-Type", "application/json");
        map.put("channel", "B2C_ANDROID");
        PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.eszJ2B0a().eszJ2B0a(new Lx1jI(duP75)).setModel(new XbZQF()).setRequestHeaders(map).setUrl(companion.getAddMoneyListener().getStringfromGTM("fetch_payment_bank_balance_new_URL")).setScreenName(AddMoneyConstants.BANK_WALLET + W.class.getSimpleName()).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void eszJ2B0a(DuP75 duP75, String str, String str2, int i10, String str3) {
        NZ3tK.aXYSYCVY(duP75, str, str2, i10, str3, this.eszJ2B0a, this.aXYSYCVY);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void getUserTransactionHistoryForContactV2(Context context, WalletMTCallBack walletMTCallBack) throws JSONException {
        String keyHex;
        String ivHex;
        Intrinsics.checkNotNullParameter(context, "context");
        String bankSSOToken = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getBankSSOToken();
        String strRjljd6i = bankSSOToken != null ? com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken) : null;
        if (strRjljd6i == null || strRjljd6i.length() == 0) {
            return;
        }
        HashMap map = new HashMap();
        String lowerCase = "ssotoken".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map.put(lowerCase, strRjljd6i);
        map.put("Content-Type", "application/json");
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("phoneNumber", p497q7.Lx1jI.jQ1un5PA(context)));
        WalletNetworkDataEncryption walletNetworkDataEncryption = WalletNetworkDataEncryption.INSTANCE;
        WalletEncryptedResult walletEncryptedResultAesEncrypt$default = WalletNetworkDataEncryption.aesEncrypt$default(walletNetworkDataEncryption, mapMapOf, false, 2, null);
        if (walletEncryptedResultAesEncrypt$default == null || (keyHex = walletEncryptedResultAesEncrypt$default.getKeyHex()) == null) {
            keyHex = "";
        }
        String strEncryptRSA = walletNetworkDataEncryption.encryptRSA(keyHex);
        if (strEncryptRSA == null) {
            strEncryptRSA = "";
        }
        if (walletEncryptedResultAesEncrypt$default == null || (ivHex = walletEncryptedResultAesEncrypt$default.getIvHex()) == null) {
            ivHex = "";
        }
        String strEncryptRSA2 = walletNetworkDataEncryption.encryptRSA(ivHex);
        String str = strEncryptRSA2 != null ? strEncryptRSA2 : "";
        try {
            WalletAPIConstant walletAPIConstant = WalletAPIConstant.INSTANCE;
            map.put(walletAPIConstant.getX_KEY(), strEncryptRSA);
            map.put(walletAPIConstant.getINIT_VECTOR(), str);
        } catch (Exception unused) {
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request", walletEncryptedResultAesEncrypt$default != null ? walletEncryptedResultAesEncrypt$default.getPayload() : null);
        WalletAPIConstant walletAPIConstant2 = WalletAPIConstant.INSTANCE;
        jSONObject.put("operationType", walletAPIConstant2.getP2P_TRANSFER());
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        if (companion.getAddMoneyListener().isStaging()) {
            jSONObject.put("ipAddress", walletAPIConstant2.getVALUE_IPADDRESS());
            jSONObject.put("platformName", walletAPIConstant2.getVALUE_PLATFORM());
        }
        ContactRecentResponse contactRecentResponse = new ContactRecentResponse(null, null, null, null, null, null, 63, null);
        contactRecentResponse.setKey(walletEncryptedResultAesEncrypt$default != null ? walletEncryptedResultAesEncrypt$default.getKeyHex() : null);
        contactRecentResponse.setIv(walletEncryptedResultAesEncrypt$default != null ? walletEncryptedResultAesEncrypt$default.getIvHex() : null);
        PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.eszJ2B0a().eszJ2B0a(new VI3TfJlk(walletMTCallBack)).setModel(contactRecentResponse).setRequestHeaders(map).setRequestBody(jSONObject.toString()).setUrl(companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.RECENT_PAYMENT, AddMoneyGTMConstants.RECENT_PAYMENT_URL)).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void ivfTYNl(DuP75 duP75, String str) {
        String strRjljd6i;
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM("check_user_balance_service", "https://trust.paytmbank.com/service/checkUserBalance");
        if (stringfromGTM != null) {
            try {
                if (URLUtil.isValidUrl(stringfromGTM)) {
                    String str2 = p497q7.Lx1jI.aXYSYCVY(this.eszJ2B0a, stringfromGTM) + "&channel=paytmbank";
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("isDetailInfo", "YES");
                    jSONObject2.put("userWalletFreezeDetailsRequired", "true");
                    jSONObject2.put("computeAddableAmount", true);
                    jSONObject2.put("cashLoadingExpiryDetailRequired", true);
                    jSONObject.put("request", jSONObject2);
                    HashMap map = new HashMap();
                    String bankSSOToken = companion.getAddMoneyListener().getBankSSOToken();
                    if (bankSSOToken != null && (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) != null) {
                        map.put("ssotoken", strRjljd6i);
                        map.put("Accept-Encoding", "gzip");
                        map.put("channel", "paytmbank");
                        if (!p497q7.Lx1jI.eGN7m5(this.eszJ2B0a)) {
                            PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError();
                            pBNetworkCustomError.setUrl(str2);
                            if (duP75 != null) {
                                duP75.onError(pBNetworkCustomError);
                                return;
                            }
                            return;
                        }
                        PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(new SFMiYa(duP75)).setRequestHeaders(map).setUrl(str2).setModel(new ZKlYMVf()).setRequestBody(jSONObject.toString()).setVolleyCacheKey(AddMoneyConstants.AMCASHWALLET_KEY).setScreenName(AddMoneyConstants.BANK_WALLET + W.class.getSimpleName()).build();
                        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
                        pBCommonNetworkCallBuild.setTag(str);
                        pBCommonNetworkCallBuild.performNetworkRequest();
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                PBNetworkCustomError pBNetworkCustomError2 = new PBNetworkCustomError();
                pBNetworkCustomError2.setUrl(stringfromGTM);
                if (duP75 != null) {
                    duP75.onError(pBNetworkCustomError2);
                }
            }
        }
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void jAM6dcNA(WalletMTCallBack walletMTCallBack, String str) {
        String stringfromGTM;
        String keyHex;
        String ivHex;
        String ivHex2;
        String keyHex2;
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String bankSSOToken = companion.getAddMoneyListener().getBankSSOToken();
        String strRjljd6i = bankSSOToken != null ? com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken) : null;
        if (strRjljd6i == null || strRjljd6i.length() == 0 || (stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_CHECK_BALANCE_URL_ENC, AddMoneyGTMConstants.BANK_CHECK_USER_BALANCE_DEFAULT_URL_ENC)) == null) {
            return;
        }
        try {
            if (URLUtil.isValidUrl(stringfromGTM)) {
                String str2 = p497q7.Lx1jI.aXYSYCVY(this.eszJ2B0a, stringfromGTM) + "&channel=paytmbank";
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                WalletAPIConstant walletAPIConstant = WalletAPIConstant.INSTANCE;
                jSONObject2.put(walletAPIConstant.getIS_DETAIL_INFO(), "YES");
                jSONObject2.put(walletAPIConstant.getUSER_WALLET_FREEZE_DETAIL_REQUIRED(), "true");
                jSONObject2.put(walletAPIConstant.getIS_2FA_DETAILS_REQUIRED(), true);
                jSONObject2.put(walletAPIConstant.getTXN_TYPE(), "P2P");
                jSONObject2.put(walletAPIConstant.getCOMPUTE_ADDABLE_AMOUNT(), true);
                HashMap map = new HashMap();
                map.put("ssotoken", strRjljd6i);
                map.put("Accept-Encoding", "gzip");
                map.put("channel", "paytmbank");
                WalletNetworkDataEncryption walletNetworkDataEncryption = WalletNetworkDataEncryption.INSTANCE;
                WalletEncryptedResult walletEncryptedResultAesEncrypt$default = WalletNetworkDataEncryption.aesEncrypt$default(walletNetworkDataEncryption, wtGiK9b(jSONObject2), false, 2, null);
                String str3 = "";
                if (walletEncryptedResultAesEncrypt$default == null || (keyHex = walletEncryptedResultAesEncrypt$default.getKeyHex()) == null) {
                    keyHex = "";
                }
                String strEncryptRSA = walletNetworkDataEncryption.encryptRSA(keyHex);
                if (strEncryptRSA == null) {
                    strEncryptRSA = "";
                }
                if (walletEncryptedResultAesEncrypt$default == null || (ivHex = walletEncryptedResultAesEncrypt$default.getIvHex()) == null) {
                    ivHex = "";
                }
                String strEncryptRSA2 = walletNetworkDataEncryption.encryptRSA(ivHex);
                if (strEncryptRSA2 == null) {
                    strEncryptRSA2 = "";
                }
                try {
                    map.put(walletAPIConstant.getX_KEY(), strEncryptRSA);
                    map.put(walletAPIConstant.getINIT_VECTOR(), strEncryptRSA2);
                } catch (Exception unused) {
                }
                jSONObject.put("request", walletEncryptedResultAesEncrypt$default != null ? walletEncryptedResultAesEncrypt$default.getPayload() : null);
                AMCashWalletV2 aMCashWalletV2 = new AMCashWalletV2();
                if (walletEncryptedResultAesEncrypt$default == null || (ivHex2 = walletEncryptedResultAesEncrypt$default.getIvHex()) == null) {
                    ivHex2 = "";
                }
                aMCashWalletV2.setIv(ivHex2);
                if (walletEncryptedResultAesEncrypt$default != null && (keyHex2 = walletEncryptedResultAesEncrypt$default.getKeyHex()) != null) {
                    str3 = keyHex2;
                }
                aMCashWalletV2.setKey(str3);
                if (!p497q7.Lx1jI.eGN7m5(this.eszJ2B0a)) {
                    PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError();
                    pBNetworkCustomError.setUrl(str2);
                    if (walletMTCallBack != null) {
                        walletMTCallBack.onError(pBNetworkCustomError);
                        return;
                    }
                    return;
                }
                PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(new U080F(walletMTCallBack)).setRequestHeaders(map).setUrl(str2).setModel(aMCashWalletV2).setRequestBody(jSONObject.toString()).setVolleyCacheKey(AddMoneyConstants.AMCASHWALLET_KEY).setScreenName(AddMoneyConstants.BANK_WALLET + W.class.getSimpleName()).build();
                Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
                pBCommonNetworkCallBuild.setTag(str);
                pBCommonNetworkCallBuild.performNetworkRequest();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            PBNetworkCustomError pBNetworkCustomError2 = new PBNetworkCustomError();
            pBNetworkCustomError2.setUrl(stringfromGTM);
            if (walletMTCallBack != null) {
                walletMTCallBack.onError(pBNetworkCustomError2);
            }
        }
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void mTWLV(String str, String str2, String str3, DuP75 duP75) {
        Context context = this.eszJ2B0a;
        if (context == null) {
            return;
        }
        YPuLKyXn.zDWsfFRp(context).aXYSYCVY(str, str2, str3, "ADD", new LNd998w(duP75));
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void n84TFkA9(String str, String str2, String str3, DuP75 duP75, String str4) {
        String strRjljd6i;
        if (this.eszJ2B0a == null) {
            return;
        }
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.P2b_STATUS_V2);
        if (URLUtil.isValidUrl(stringfromGTM)) {
            String strAXYSYCVY = p497q7.Lx1jI.aXYSYCVY(this.eszJ2B0a, stringfromGTM);
            HashMap map = new HashMap();
            String bankSSOToken = companion.getAddMoneyListener().getBankSSOToken();
            if (bankSSOToken == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
                return;
            }
            map.put("ssotoken", strRjljd6i);
            map.put("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("txnType", "PAYER_TO_BANK_TRANSFER");
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("ifscCode", str);
                if (!TextUtils.isEmpty(str2)) {
                    jSONObject3.put("accountNumber", str2);
                }
                if (!TextUtils.isEmpty(str3)) {
                    jSONObject3.put("txnAmount", str3);
                }
                jSONObject2.put("additionalParams", jSONObject3);
                jSONObject.put("request", jSONObject2);
                jSONObject.put("ipAddress", p497q7.Lx1jI.r5PETn(this.eszJ2B0a));
                jSONObject.put("platformName", "PayTM");
                jSONObject.put("operationType", "P2B_TRANSFER");
                jSONObject.put("channel", "MP-ANDROID");
                Object objANB31q = p497q7.Lx1jI.aNB31q(this.eszJ2B0a);
                Intrinsics.checkNotNullExpressionValue(objANB31q, "getAppVersionName(...)");
                jSONObject.put("version", objANB31q);
            } catch (JSONException e10) {
                e10.printStackTrace();
                PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError();
                pBNetworkCustomError.setUrl(strAXYSYCVY);
                if (duP75 != null) {
                    duP75.onError(pBNetworkCustomError);
                }
            }
            if (!p497q7.Lx1jI.eGN7m5(this.eszJ2B0a)) {
                PBNetworkCustomError pBNetworkCustomError2 = new PBNetworkCustomError();
                pBNetworkCustomError2.setUrl(strAXYSYCVY);
                if (duP75 != null) {
                    duP75.onError(pBNetworkCustomError2);
                    return;
                }
                return;
            }
            PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(new NUIvmoc(duP75, strAXYSYCVY)).setRequestHeaders(map).setUrl(strAXYSYCVY).setModel(new PxxW8Q1()).setRequestBody(jSONObject.toString()).setScreenName(AddMoneyConstants.BANK_WALLET + W.class.getSimpleName()).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            pBCommonNetworkCallBuild.setTag(str4);
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void nyeBEo(DuP75 duP75, String str) {
        String strRjljd6i;
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM("check_user_balance_service");
        if (stringfromGTM != null) {
            try {
                if (URLUtil.isValidUrl(stringfromGTM)) {
                    String strAXYSYCVY = p497q7.Lx1jI.aXYSYCVY(this.eszJ2B0a, stringfromGTM);
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("isDetailInfo", "YES");
                    jSONObject2.put("userWalletFreezeDetailsRequired", "true");
                    jSONObject2.put("computeAddableAmount", true);
                    jSONObject.put("request", jSONObject2);
                    HashMap map = new HashMap();
                    String bankSSOToken = companion.getAddMoneyListener().getBankSSOToken();
                    if (bankSSOToken != null && (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) != null) {
                        map.put("ssotoken", strRjljd6i);
                        map.put("Accept-Encoding", "gzip");
                        if (!p497q7.Lx1jI.eGN7m5(this.eszJ2B0a)) {
                            PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError();
                            pBNetworkCustomError.setUrl(strAXYSYCVY);
                            if (duP75 != null) {
                                duP75.onError(pBNetworkCustomError);
                                return;
                            }
                            return;
                        }
                        PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(new VVpVRy(duP75)).setRequestHeaders(map).setUrl(strAXYSYCVY).setModel(new NTSBUX()).setRequestBody(jSONObject.toString()).setVolleyCacheKey(AddMoneyConstants.CJRCASHWALLET_KEY).setScreenName(AddMoneyConstants.BANK_WALLET + W.class.getSimpleName()).build();
                        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
                        pBCommonNetworkCallBuild.setTag(str);
                        pBCommonNetworkCallBuild.performNetworkRequest();
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                PBNetworkCustomError pBNetworkCustomError2 = new PBNetworkCustomError();
                pBNetworkCustomError2.setUrl(stringfromGTM);
                if (duP75 != null) {
                    duP75.onError(pBNetworkCustomError2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.paytmbank.walletnew.IKE5V1
    public void osx7Pl0E(boolean z10, DuP75 callback, String requestTag) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(requestTag, "requestTag");
        if (p497q7.Lx1jI.eGN7m5(this.eszJ2B0a)) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = "";
            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            objectRef3.element = "";
            AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
            int intfromGTM = companion.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.WALLET_LANDING_SF_CACHE_TIMEOUT, 72) * 3600;
            objectRef.element = AddMoneyConstants.PREF_KEY_WALLET_LANDING_SF_CACHE_TIME_GENERIC;
            objectRef2.element = AddMoneyConstants.PREF_KEY_WALLET_LANDING_SF_URL_GENERIC;
            objectRef3.element = AddMoneyConstants.PREF_KEY_WALLET_LANDING_SF_RESPONSE_GENERIC;
            AZpXlk8 aZpXlk8 = AZpXlk8.eszJ2B0a;
            long jELbhX59K = aZpXlk8.eLbhX59K(companion.getAddMoneyListener().getApplicationContext(), (String) objectRef.element, 0L, true);
            String strZDWsfFRp = aZpXlk8.zDWsfFRp(companion.getAddMoneyListener().getApplicationContext(), (String) objectRef2.element, "", true);
            Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = System.currentTimeMillis() / ((long) 1000);
            String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.DYNAMIC_WALLET_LANDING_GENERIC_URL);
            if (stringfromGTM == null || stringfromGTM.length() == 0) {
                callback.onError(null);
                return;
            }
            String strANB31q = p497q7.Lx1jI.aNB31q(this.eszJ2B0a);
            String stringfromGTM2 = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.WALLET_LANDING_SF_CACHING_SUPPORTED_VERSION, AddMoneyConstants.WALLET_SF_LANDING_CACHE_DEFAULT_VERSION);
            Intrinsics.areEqual(stringfromGTM, strZDWsfFRp);
            long j10 = jELbhX59K + ((long) intfromGTM);
            CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
            Intrinsics.checkNotNull(strANB31q);
            cJRWalletUtility.isFeatureCompatibleWithMinVersion(stringfromGTM2, strANB31q);
            String strZDWsfFRp2 = (Intrinsics.areEqual(stringfromGTM, strZDWsfFRp) && longRef.element <= j10 && cJRWalletUtility.isFeatureCompatibleWithMinVersion(stringfromGTM2, strANB31q)) ? aZpXlk8.zDWsfFRp(companion.getAddMoneyListener().getApplicationContext(), (String) objectRef3.element, "", true) : null;
            if (strZDWsfFRp2 != null && strZDWsfFRp2.length() != 0) {
                try {
                    HcxteB hcxteB = (HcxteB) new Gson().fromJson(strZDWsfFRp2, HcxteB.class);
                    hcxteB.a();
                    callback.onSuccess(hcxteB);
                    return;
                } catch (Exception e10) {
                    e10.toString();
                }
            }
            String strELbhX59K = p497q7.Lx1jI.eLbhX59K(this.eszJ2B0a, stringfromGTM);
            if (!URLUtil.isValidUrl(strELbhX59K)) {
                HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(requestTag, "fetchRemoteWalletLandingJson()", "", "LOG_DATA", "WALLET_LANDING", "CONFIGURATION_ISSUE"), "Invalid URL of GTM Key: " + AddMoneyConstants.PREF_KEY_WALLET_LANDING_SF_URL_GENERIC, stringfromGTM);
                return;
            }
            HashMap map = new HashMap();
            map.put("channel", "paytmbank");
            PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.eszJ2B0a().eszJ2B0a(new W7Cnq5(callback, "walletlandingsf", objectRef3, longRef, objectRef, objectRef2, stringfromGTM)).setUrl(strELbhX59K).setModel(new HcxteB(null, 1, null)).setRequestHeaders(map).setContext(this.eszJ2B0a).setTimeOut(ModuleDescriptor.MODULE_VERSION).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            pBCommonNetworkCallBuild.setTag(requestTag);
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void qLLw0g(DuP75 duP75, String str, String str2, int i10, String str3) {
        com.paytmbank.walletnew.utilitycommon.MY3jR mY3jR = new com.paytmbank.walletnew.utilitycommon.MY3jR(this.eszJ2B0a, this.aXYSYCVY);
        Intrinsics.checkNotNull(duP75);
        if (str2 == null) {
            str2 = "";
        }
        mY3jR.zDWsfFRp(duP75, str, str2, i10, str3);
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void rJCQt16(String str, String str2, String str3, DuP75 duP75) {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        String str4 = p497q7.Lx1jI.d3penA(this.eszJ2B0a) + System.currentTimeMillis();
        try {
            String str5 = p497q7.Lx1jI.eszJ2B0a;
            AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
            jSONObject2.put(str5, companion.getAddMoneyListener().getClientId());
            jSONObject2.put(p497q7.SFMiYa.OFFLINE_PG_MID, str);
            jSONObject2.put(p497q7.Lx1jI.eLbhX59K, str4);
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(jCurrentTimeMillis);
            jSONObject2.put("requestTimestamp", sb2.toString());
            jSONObject2.put("token", p497q7.VVpVRy.zDWsfFRp(companion.getAddMoneyListener().getApplicationContext()));
            String strHdY4U1I = p497q7.Lx1jI.hdY4U1I();
            Intrinsics.checkNotNullExpressionValue(strHdY4U1I, "getTokenType(...)");
            String upperCase = strHdY4U1I.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            jSONObject2.put("tokenType", upperCase);
            jSONObject2.put(AddMoneyConstants.VERSION, companion.getAddMoneyListener().getBuildConfigVersionName());
            jSONObject3.put(p497q7.Lx1jI.osx7Pl0E, "");
            jSONObject3.put(p497q7.Lx1jI.dUI84, "WEB");
            jSONObject3.put(p497q7.Lx1jI.oZ7qYn, "Retail");
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(PayUtility.CURRENCY, "INR");
            jSONObject4.put("value", "100");
            jSONObject3.put(p497q7.Lx1jI.rjljd6i, jSONObject4);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put("ALL");
            jSONArray.put(p497q7.SFMiYa.NET_BANKING_TOP);
            jSONObject3.put(p497q7.Lx1jI.zPJpxWz, jSONArray);
            jSONObject3.put(p497q7.Lx1jI.qLLw0g, jSONArray);
            jSONObject3.put(p497q7.Lx1jI.q1ORKN, (Object) null);
            jSONObject3.put(p497q7.Lx1jI.uTIfLNK0, (Object) null);
            jSONObject.put(p497q7.Lx1jI.uYRSwDm, jSONObject2);
            jSONObject.put(p497q7.Lx1jI.yxejkub, jSONObject3);
        } catch (JSONException unused) {
        }
        String strAXYSYCVY = p497q7.Lx1jI.aXYSYCVY(this.eszJ2B0a, AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_FETCH_INSTRUMENT_OFFLINE_V2));
        PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(new XbU7b(duP75, strAXYSYCVY)).setRequestHeaders(map).setUrl(strAXYSYCVY).setModel(new CJPayMethodResponse()).setRequestBody(jSONObject.toString()).setScreenName(AddMoneyConstants.BANK_WALLET + W.class.getSimpleName()).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.setTag(str3);
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void rjljd6i(String str, DuP75 duP75, String str2) {
        String strRjljd6i;
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM("walletLimitV2");
        if (!URLUtil.isValidUrl(stringfromGTM)) {
            PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError("No Url");
            if (duP75 != null) {
                duP75.onError(pBNetworkCustomError);
                return;
            }
            return;
        }
        HashMap map = new HashMap();
        String bankSSOToken = companion.getAddMoneyListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        map.put(p497q7.SFMiYa.TOKEN_TYPE, "OAUTH");
        map.put(AddMoneyConstants.IS_ADMIN, SDKConstants.FALSE);
        map.put(AddMoneyConstants.CACHE_CONTROL, "no-cache");
        map.put("Content-Type", "application/json");
        ZVXB15 zvxb15 = new ZVXB15();
        zvxb15.a(AddMoneyConstants.OPERATION_TYPE);
        zvxb15.b("PayTM");
        ZVXB15.MY3jR mY3jR = new ZVXB15.MY3jR();
        mY3jR.a(Double.valueOf(str));
        mY3jR.a("MAIN");
        mY3jR.b("ADD_MONEY");
        zvxb15.a(mY3jR);
        String json = new Gson().toJson(zvxb15, ZVXB15.class);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(new AAnYcst(duP75, stringfromGTM)).setRequestHeaders(map).setUrl(stringfromGTM).setModel(new WjPD3pJK()).setRequestBody(json).setScreenName(AddMoneyConstants.BANK_WALLET + W.class.getSimpleName()).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.setTag(str2);
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void rtsRj(String str, WalletMTCallBack walletMTCallBack, String str2) {
        String keyHex;
        String ivHex;
        String keyHex2;
        String ivHex2;
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String bankSSOToken = companion.getAddMoneyListener().getBankSSOToken();
        String strRjljd6i = bankSSOToken != null ? com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken) : null;
        if (strRjljd6i == null || strRjljd6i.length() == 0) {
            return;
        }
        String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.GTM_KEY_WALLET_LIMITS_P2P, "https://trust.paytmbank.com/wallet-web/v5/walletLimits");
        if (!URLUtil.isValidUrl(stringfromGTM)) {
            PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError("No Url");
            if (walletMTCallBack != null) {
                walletMTCallBack.onError(pBNetworkCustomError);
                return;
            }
            return;
        }
        HashMap map = new HashMap();
        map.put("ssotoken", strRjljd6i);
        map.put(p497q7.SFMiYa.TOKEN_TYPE, "OAUTH");
        map.put(AddMoneyConstants.IS_ADMIN, SDKConstants.FALSE);
        map.put(AddMoneyConstants.CACHE_CONTROL, "no-cache");
        map.put("Content-Type", "application/json");
        WalletLimitsReqDataModelV2 walletLimitsReqDataModelV2 = new WalletLimitsReqDataModelV2();
        walletLimitsReqDataModelV2.setOperationType(AddMoneyConstants.OPERATION_TYPE);
        walletLimitsReqDataModelV2.setPlatformName("PayTM");
        WalletLimitsReqDataModelV2.MY3jR mY3jR = new WalletLimitsReqDataModelV2.MY3jR();
        mY3jR.a(Double.valueOf(str));
        mY3jR.a("MAIN");
        WalletAPIConstant walletAPIConstant = WalletAPIConstant.INSTANCE;
        mY3jR.b(walletAPIConstant.getP2P_TRANSFER());
        String json = new Gson().toJson(mY3jR, WalletLimitsReqDataModelV2.MY3jR.class);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        Object objFromJson = new Gson().fromJson(json, new d().getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        WalletNetworkDataEncryption walletNetworkDataEncryption = WalletNetworkDataEncryption.INSTANCE;
        WalletEncryptedResult walletEncryptedResultAesEncrypt$default = WalletNetworkDataEncryption.aesEncrypt$default(walletNetworkDataEncryption, (Map) objFromJson, false, 2, null);
        walletLimitsReqDataModelV2.setRequest(walletEncryptedResultAesEncrypt$default != null ? walletEncryptedResultAesEncrypt$default.getPayload() : null);
        String json2 = new Gson().toJson(walletLimitsReqDataModelV2, WalletLimitsReqDataModelV2.class);
        Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
        String str3 = "";
        if (walletEncryptedResultAesEncrypt$default == null || (keyHex = walletEncryptedResultAesEncrypt$default.getKeyHex()) == null) {
            keyHex = "";
        }
        String strEncryptRSA = walletNetworkDataEncryption.encryptRSA(keyHex);
        if (strEncryptRSA == null) {
            strEncryptRSA = "";
        }
        if (walletEncryptedResultAesEncrypt$default == null || (ivHex = walletEncryptedResultAesEncrypt$default.getIvHex()) == null) {
            ivHex = "";
        }
        String strEncryptRSA2 = walletNetworkDataEncryption.encryptRSA(ivHex);
        if (strEncryptRSA2 == null) {
            strEncryptRSA2 = "";
        }
        try {
            map.put(walletAPIConstant.getX_KEY(), strEncryptRSA);
            map.put(walletAPIConstant.getINIT_VECTOR(), strEncryptRSA2);
        } catch (Exception unused) {
        }
        WalletLimitsResponseModelAddMoneyV2 walletLimitsResponseModelAddMoneyV2 = new WalletLimitsResponseModelAddMoneyV2();
        if (walletEncryptedResultAesEncrypt$default == null || (keyHex2 = walletEncryptedResultAesEncrypt$default.getKeyHex()) == null) {
            keyHex2 = "";
        }
        walletLimitsResponseModelAddMoneyV2.setKey(keyHex2);
        if (walletEncryptedResultAesEncrypt$default != null && (ivHex2 = walletEncryptedResultAesEncrypt$default.getIvHex()) != null) {
            str3 = ivHex2;
        }
        walletLimitsResponseModelAddMoneyV2.setIv(str3);
        PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(new RFQ3AA8(walletMTCallBack, stringfromGTM)).setRequestHeaders(map).setUrl(stringfromGTM).setModel(walletLimitsResponseModelAddMoneyV2).setRequestBody(json2).setScreenName(AddMoneyConstants.BANK_WALLET + W.class.getSimpleName()).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.setTag(str2);
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void uYRSwDm(Boolean bool, DuP75 duP75) {
        String strRjljd6i;
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String strELbhX59K = p497q7.Lx1jI.eLbhX59K(this.eszJ2B0a, companion.getAddMoneyListener().getStringfromGTM("amWalletCardApi", "https://product.paytmbank.com/product/ext/v1/cards/") + companion.getAddMoneyListener().getStringfromGTM("amWalletCardApiStatus", "status?product=PREPAID_CARD"));
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("Channel", "B2C_ANDROID");
        String bankSSOToken = companion.getAddMoneyListener().getBankSSOToken();
        if ((bankSSOToken != null ? com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken) : null) == null) {
            this.zDWsfFRp = false;
            return;
        }
        this.zDWsfFRp = true;
        String bankSSOToken2 = companion.getAddMoneyListener().getBankSSOToken();
        if (bankSSOToken2 == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken2)) == null) {
            return;
        }
        map.put("User-Token", strRjljd6i);
        PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.eszJ2B0a().eszJ2B0a(new Gyx10a(duP75)).setUrl(strELbhX59K).setModel(new AMWalletCard(null, null, null, null, 15, null)).setRequestHeaders(map).setContext(this.eszJ2B0a).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        if (p497q7.Lx1jI.eGN7m5(this.eszJ2B0a)) {
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void updateUserTransactionHistoryForContactV3(Context context, ArrayList recentList, String type, WalletMTCallBack walletMTCallBack) {
        String keyHex;
        String ivHex;
        String keyHex2;
        String ivHex2;
        String str = "";
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recentList, "recentList");
        Intrinsics.checkNotNullParameter(type, "type");
        String bankSSOToken = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getBankSSOToken();
        String strRjljd6i = bankSSOToken != null ? com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken) : null;
        if (strRjljd6i == null || strRjljd6i.length() == 0) {
            return;
        }
        HashMap map = new HashMap();
        String lowerCase = "ssotoken".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map.put(lowerCase, strRjljd6i);
        map.put("Content-Type", "application/json");
        try {
            Gson gson = new Gson();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(recentList, 10));
            Iterator it2 = recentList.iterator();
            while (it2.hasNext()) {
                JsonObject asJsonObject = gson.toJsonTree((RecentPayeeDetailsRequest) it2.next()).getAsJsonObject();
                asJsonObject.addProperty("type", type);
                arrayList.add(asJsonObject);
            }
            JsonObject[] jsonObjectArr = (JsonObject[]) arrayList.toArray(new JsonObject[0]);
            JSONObject jSONObject = new JSONObject();
            WalletNetworkDataEncryption walletNetworkDataEncryption = WalletNetworkDataEncryption.INSTANCE;
            WalletEncryptedResult walletEncryptedResultAesEncrypt = walletNetworkDataEncryption.aesEncrypt(ArraysKt.asList(jsonObjectArr).toString(), true);
            jSONObject.put("request", walletEncryptedResultAesEncrypt != null ? walletEncryptedResultAesEncrypt.getPayload() : null);
            WalletAPIConstant walletAPIConstant = WalletAPIConstant.INSTANCE;
            jSONObject.put("operationType", walletAPIConstant.getP2P_TRANSFER());
            if (AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().isStaging()) {
                jSONObject.put("ipAddress", walletAPIConstant.getVALUE_IPADDRESS());
                jSONObject.put("platformName", walletAPIConstant.getVALUE_PLATFORM());
            }
            try {
                String x_key = walletAPIConstant.getX_KEY();
                if (walletEncryptedResultAesEncrypt == null || (keyHex2 = walletEncryptedResultAesEncrypt.getKeyHex()) == null) {
                    keyHex2 = "";
                }
                String strEncryptRSA = walletNetworkDataEncryption.encryptRSA(keyHex2);
                if (strEncryptRSA == null) {
                    strEncryptRSA = "";
                }
                map.put(x_key, strEncryptRSA);
                String init_vector = walletAPIConstant.getINIT_VECTOR();
                if (walletEncryptedResultAesEncrypt == null || (ivHex2 = walletEncryptedResultAesEncrypt.getIvHex()) == null) {
                    ivHex2 = "";
                }
                String strEncryptRSA2 = walletNetworkDataEncryption.encryptRSA(ivHex2);
                if (strEncryptRSA2 == null) {
                    strEncryptRSA2 = "";
                }
                map.put(init_vector, strEncryptRSA2);
            } catch (Exception unused) {
            }
            UpdateRecentResponse updateRecentResponse = new UpdateRecentResponse(null, null, null, null, null, null, 63, null);
            if (walletEncryptedResultAesEncrypt == null || (keyHex = walletEncryptedResultAesEncrypt.getKeyHex()) == null) {
                keyHex = "";
            }
            updateRecentResponse.setKey(keyHex);
            if (walletEncryptedResultAesEncrypt != null && (ivHex = walletEncryptedResultAesEncrypt.getIvHex()) != null) {
                str = ivHex;
            }
            updateRecentResponse.setIv(str);
            PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(new JmXmcSi(walletMTCallBack)).setRequestHeaders(map).setUrl(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.UPDATE_RECENT_PAYMENT, AddMoneyGTMConstants.UPDATE_RECENT_PAYMENT_URL)).setModel(updateRecentResponse).setRequestBody(jSONObject.toString()).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            pBCommonNetworkCallBuild.performNetworkRequest();
        } catch (Exception unused2) {
        }
    }

    public final Map wtGiK9b(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jsonObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            linkedHashMap.put(next, jsonObject.get(next));
        }
        return linkedHashMap;
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void zDWsfFRp(DuP75 duP75, String str) {
        HashMap map = new HashMap();
        map.put("User-Token", p497q7.VVpVRy.zDWsfFRp(this.eszJ2B0a));
        map.put("Content-Type", "application/json");
        map.put("channel", "B2C_ANDROID");
        PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.eszJ2B0a().eszJ2B0a(new Bv3FS(duP75)).setContext(this.eszJ2B0a).setScreenName(AddMoneyConstants.BANK_WALLET + W.class.getSimpleName()).setUrl(p497q7.Lx1jI.aXYSYCVY(this.eszJ2B0a, AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM("ppb_get_fin_product"))).setRequestHeaders(map).setModel(new KUMoJVd()).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.setTag(str);
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    public W(Context context, Fragment fragment) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = fragment;
        this.eLbhX59K = context.getClass().getSimpleName();
    }

    @Override // com.paytmbank.walletnew.IKE5V1
    public void sendMoneyP2P(Activity mActivity, SendMoneyRequestModel sendMoneyRequestModel, WalletMTCallBack walletMTCallBack, WalletPaymentCallbackListener walletPaymentCallbackListener) throws JSONException {
        JSONObject jSONObject;
        String keyHex;
        String ivHex;
        String keyHex2;
        String ivHex2;
        String str = "";
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(sendMoneyRequestModel, "sendMoneyRequestModel");
        Intrinsics.checkNotNullParameter(walletPaymentCallbackListener, "walletPaymentCallbackListener");
        if (mActivity.isFinishing()) {
            return;
        }
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String bankSSOToken = companion.getAddMoneyListener().getBankSSOToken();
        String str2 = null;
        String strRjljd6i = bankSSOToken != null ? com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken) : null;
        if (strRjljd6i == null || strRjljd6i.length() == 0) {
            return;
        }
        String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.SEND_MONEY, AddMoneyGTMConstants.SEND_MONEY_URL);
        if (URLUtil.isValidUrl(stringfromGTM)) {
            HashMap map = new HashMap();
            JSONObject jSONObject2 = new JSONObject();
            CJRQRScanResultModel cJRQRScanResultModel = this.ivfTYNl;
            if (cJRQRScanResultModel != null) {
                jSONObject = cJRQRScanResultModel.getJson();
                Intrinsics.checkNotNull(jSONObject);
            } else {
                jSONObject = new JSONObject();
            }
            WalletAPIConstant walletAPIConstant = WalletAPIConstant.INSTANCE;
            jSONObject.put(walletAPIConstant.getTWO_FA_REQUIRED(), sendMoneyRequestModel.getTwoFaRequired());
            jSONObject.put(walletAPIConstant.getIS_TO_VERIFY(), 1);
            jSONObject.put(walletAPIConstant.getIS_LIMIT_APPLICABLE(), 1);
            jSONObject.put(walletAPIConstant.getPAYEE_PHONE_NUMBER(), sendMoneyRequestModel.getMPhoneNumber());
            if (sendMoneyRequestModel.isPcFailed()) {
                jSONObject.put(walletAPIConstant.getPC_FAIL(), true);
            }
            jSONObject.put(walletAPIConstant.getAMOUNT(), sendMoneyRequestModel.getMSendMoneyAmount());
            jSONObject.put(walletAPIConstant.getCURRENCY_CODE(), "INR");
            jSONObject.put(walletAPIConstant.getCOMMENT(), sendMoneyRequestModel.getMComment());
            jSONObject.put(walletAPIConstant.getMODE(), sendMoneyRequestModel.getMMode());
            jSONObject.put(walletAPIConstant.getSKIP_2FA_IN_FALLBACK_P2P_FLOW(), true);
            jSONObject.put("simSubscriptionId", 1);
            WalletEncryptedResult walletEncryptedResultAesEncrypt$default = WalletNetworkDataEncryption.aesEncrypt$default(WalletNetworkDataEncryption.INSTANCE, wtGiK9b(jSONObject), false, 2, null);
            jSONObject2.put("request", walletEncryptedResultAesEncrypt$default != null ? walletEncryptedResultAesEncrypt$default.getPayload() : null);
            jSONObject2.put("operationType", walletAPIConstant.getP2P_TRANSFER());
            jSONObject2.put("simSubscriptionId", 1);
            if (companion.getAddMoneyListener().isStaging()) {
                jSONObject2.put(YXAkFhvmrjl.xrMwB, walletAPIConstant.getVALUE_IPADDRESS());
                jSONObject2.put("platformName", walletAPIConstant.getVALUE_PLATFORM());
            }
            try {
                str2 = mActivity.getPackageManager().getPackageInfo(mActivity.getPackageName(), 0).versionName;
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.toString();
                }
            }
            if (str2 != null) {
                jSONObject2.put("version", str2);
            }
            HashMap map2 = new HashMap();
            map2.put("Content-Type", "application/json");
            map2.put("ssotoken", strRjljd6i);
            WalletAPIConstant walletAPIConstant2 = WalletAPIConstant.INSTANCE;
            map2.put(walletAPIConstant2.getTOKEN_TYPE(), walletAPIConstant2.getOAUTH());
            if (AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().isStaging()) {
                map2.put(walletAPIConstant2.getPROFILE(), walletAPIConstant2.getSTAGING());
            }
            if (sendMoneyRequestModel.getPassCodeToken() != null) {
                String passcode_token = walletAPIConstant2.getPASSCODE_TOKEN();
                String passCodeToken = sendMoneyRequestModel.getPassCodeToken();
                Intrinsics.checkNotNull(passCodeToken);
                map2.put(passcode_token, passCodeToken);
            }
            try {
                String x_key = walletAPIConstant2.getX_KEY();
                WalletNetworkDataEncryption walletNetworkDataEncryption = WalletNetworkDataEncryption.INSTANCE;
                if (walletEncryptedResultAesEncrypt$default == null || (keyHex2 = walletEncryptedResultAesEncrypt$default.getKeyHex()) == null) {
                    keyHex2 = "";
                }
                String strEncryptRSA = walletNetworkDataEncryption.encryptRSA(keyHex2);
                if (strEncryptRSA == null) {
                    strEncryptRSA = "";
                }
                map2.put(x_key, strEncryptRSA);
                String init_vector = walletAPIConstant2.getINIT_VECTOR();
                if (walletEncryptedResultAesEncrypt$default == null || (ivHex2 = walletEncryptedResultAesEncrypt$default.getIvHex()) == null) {
                    ivHex2 = "";
                }
                String strEncryptRSA2 = walletNetworkDataEncryption.encryptRSA(ivHex2);
                if (strEncryptRSA2 == null) {
                    strEncryptRSA2 = "";
                }
                map2.put(init_vector, strEncryptRSA2);
            } catch (Exception unused) {
            }
            SendMoneyV2 sendMoneyV2 = new SendMoneyV2();
            if (walletEncryptedResultAesEncrypt$default == null || (keyHex = walletEncryptedResultAesEncrypt$default.getKeyHex()) == null) {
                keyHex = "";
            }
            sendMoneyV2.setKey(keyHex);
            if (walletEncryptedResultAesEncrypt$default != null && (ivHex = walletEncryptedResultAesEncrypt$default.getIvHex()) != null) {
                str = ivHex;
            }
            sendMoneyV2.setIv(str);
            sendMoneyV2.setTxnStartTime(Long.valueOf(System.currentTimeMillis()));
            PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(new O5Z56VT6(walletMTCallBack, stringfromGTM)).setRequestHeaders(map2).setUrl(stringfromGTM).setVerticalId(sendMoneyRequestModel.getVerticalId()).setRequestQueryParamsMap(map).setModel(sendMoneyV2).setRequestBody(jSONObject2.toString()).setScreenName(AddMoneyConstants.BANK_WALLET + W.class.getSimpleName()).appendSimSubscriptionId(true).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
    }
}
