package net.one97.paytm.upi.common.util;

import Lj.UpiPluginGetOtpV3StatusModel;
import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import androidx.fragment.app.Fragment;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.ListKeyServiceData;
import net.one97.paytm.pluginupi.common.model.UpiPluginListKeysResponse;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.setmpin.model.UpiPluginAOTPSupportDataModel;
import net.one97.paytm.upi.onboarding.profile.view.UpiSetMPINActivity;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.services.CLRemoteResultReceiver;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class UpiSetPinHelper {
    public androidx.lifecycle.RkdvoZ aXYSYCVY;
    public Context dUI84;
    public String eLbhX59K;
    public ZKBAd eszJ2B0a;
    public int ivfTYNl;
    public net.one97.paytm.pluginupi.common.repository.HicDZW oZ7qYn;
    public p539rk.W7Cnq5 osx7Pl0E;
    public String q1ORKN;
    public String qLLw0g;
    public p630uk.AAnYcst rjljd6i;
    public int uTIfLNK0;
    public Activity uYRSwDm;
    public Fragment yxejkub;
    public net.one97.paytm.pluginupi.common.model.ItX6BnZf zDWsfFRp;
    public net.one97.paytm.pluginupi.common.repository.N1vNRFSd zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public Activity aXYSYCVY;
        public Integer dUI84;
        public Context eLbhX59K;
        public ZKBAd eszJ2B0a;
        public String ivfTYNl;
        public androidx.lifecycle.RkdvoZ oZ7qYn;
        public String osx7Pl0E;
        public int qLLw0g;
        public String rjljd6i;
        public Fragment zDWsfFRp;
        public net.one97.paytm.pluginupi.common.model.ItX6BnZf zPJpxWz;

        public AAnYcst(Context context, ZKBAd listener) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.eszJ2B0a = listener;
            this.eLbhX59K = context;
            this.ivfTYNl = AAnYcst.class.getName();
            this.osx7Pl0E = AAnYcst.class.getName();
            this.dUI84 = 10520;
            this.rjljd6i = "";
            this.qLLw0g = -1;
        }

        public final AAnYcst aXYSYCVY(int i10) {
            this.qLLw0g = i10;
            return this;
        }

        public final AAnYcst eLbhX59K(String str) {
            if (str != null) {
                this.osx7Pl0E = str;
            }
            return this;
        }

        public final UpiSetPinHelper eszJ2B0a() {
            Context context = this.eLbhX59K;
            ZKBAd zKBAd = this.eszJ2B0a;
            String str = this.ivfTYNl;
            Intrinsics.checkNotNull(str);
            String str2 = this.osx7Pl0E;
            Intrinsics.checkNotNull(str2);
            Integer num = this.dUI84;
            Intrinsics.checkNotNull(num);
            return new UpiSetPinHelper(context, zKBAd, str, str2, num.intValue(), this.zDWsfFRp, this.aXYSYCVY, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, this.qLLw0g, null);
        }

        public final AAnYcst ivfTYNl(net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf) {
            this.zPJpxWz = itX6BnZf;
            return this;
        }

        public final AAnYcst zDWsfFRp(String str) {
            if (str != null) {
                this.ivfTYNl = str;
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR {
        public final /* synthetic */ UpiPluginAOTPSupportDataModel aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ String zDWsfFRp;

        public LNd998w(UpiPluginAOTPSupportDataModel upiPluginAOTPSupportDataModel, String str, String str2) {
            this.aXYSYCVY = upiPluginAOTPSupportDataModel;
            this.eLbhX59K = str;
            this.zDWsfFRp = str2;
        }

        public static final Unit dUI84(UpiSetPinHelper upiSetPinHelper) {
            upiSetPinHelper.eszJ2B0a.onError(UpiSetPinHelper.rJCQt16(upiSetPinHelper, null, 1, null));
            return Unit.INSTANCE;
        }

        public static final Unit ivfTYNl(UpiSetPinHelper upiSetPinHelper, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            upiSetPinHelper.eszJ2B0a.onError(n1vNRFSd);
            return Unit.INSTANCE;
        }

        public static final Unit osx7Pl0E(UpiSetPinHelper upiSetPinHelper) {
            upiSetPinHelper.eszJ2B0a.onError(UpiSetPinHelper.rJCQt16(upiSetPinHelper, null, 1, null));
            return Unit.INSTANCE;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa response) throws JSONException {
            Intrinsics.checkNotNullParameter(response, "response");
            if (!(response instanceof UpiPluginGetOtpV3StatusModel)) {
                if (UpiSetPinHelper.this.n84TFkA9(this.aXYSYCVY)) {
                    UpiSetPinHelper.this.uTIfLNK0(this.aXYSYCVY, "-1");
                }
                final UpiSetPinHelper upiSetPinHelper = UpiSetPinHelper.this;
                upiSetPinHelper.eImdmIyv(this.aXYSYCVY, new Function0() { // from class: net.one97.paytm.upi.common.util.IMpOqqn
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UpiSetPinHelper.LNd998w.dUI84(upiSetPinHelper);
                    }
                });
                return;
            }
            UpiPluginGetOtpV3StatusModel upiPluginGetOtpV3StatusModel = (UpiPluginGetOtpV3StatusModel) response;
            if (Intrinsics.areEqual(upiPluginGetOtpV3StatusModel.getStatus(), "SUCCESS") && Intrinsics.areEqual("0", upiPluginGetOtpV3StatusModel.getRespCode())) {
                if (UpiSetPinHelper.this.n84TFkA9(this.aXYSYCVY)) {
                    UpiSetPinHelper.this.uTIfLNK0(this.aXYSYCVY, "0");
                    return;
                } else {
                    UpiSetPinHelper.this.oyaOvpOs(this.eLbhX59K, this.zDWsfFRp, this.aXYSYCVY);
                    return;
                }
            }
            if (UpiSetPinHelper.this.n84TFkA9(this.aXYSYCVY)) {
                UpiSetPinHelper.this.uTIfLNK0(this.aXYSYCVY, "-1");
            }
            final UpiSetPinHelper upiSetPinHelper2 = UpiSetPinHelper.this;
            upiSetPinHelper2.eImdmIyv(this.aXYSYCVY, new Function0() { // from class: net.one97.paytm.upi.common.util.RkdvoZ
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UpiSetPinHelper.LNd998w.osx7Pl0E(upiSetPinHelper2);
                }
            });
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(final net.one97.paytm.pluginupi.common.network.N1vNRFSd error) throws JSONException {
            Intrinsics.checkNotNullParameter(error, "error");
            if (UpiSetPinHelper.this.n84TFkA9(this.aXYSYCVY)) {
                UpiSetPinHelper.this.uTIfLNK0(this.aXYSYCVY, "-1");
            }
            final UpiSetPinHelper upiSetPinHelper = UpiSetPinHelper.this;
            upiSetPinHelper.eImdmIyv(this.aXYSYCVY, new Function0() { // from class: net.one97.paytm.upi.common.util.LksRT6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UpiSetPinHelper.LNd998w.ivfTYNl(upiSetPinHelper, error);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ UpiPluginAOTPSupportDataModel aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;

        public RFQ3AA8(UpiPluginAOTPSupportDataModel upiPluginAOTPSupportDataModel, String str) {
            this.aXYSYCVY = upiPluginAOTPSupportDataModel;
            this.eLbhX59K = str;
        }

        public static final Unit dUI84(UpiSetPinHelper upiSetPinHelper) {
            upiSetPinHelper.eszJ2B0a.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd());
            return Unit.INSTANCE;
        }

        public static final Unit oZ7qYn(UpiSetPinHelper upiSetPinHelper) {
            upiSetPinHelper.eszJ2B0a.aXYSYCVY();
            return Unit.INSTANCE;
        }

        public static final Unit osx7Pl0E(UpiSetPinHelper upiSetPinHelper, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            upiSetPinHelper.eszJ2B0a.onError(n1vNRFSd);
            return Unit.INSTANCE;
        }

        public static final Unit rjljd6i(UpiSetPinHelper upiSetPinHelper) {
            upiSetPinHelper.eszJ2B0a.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd());
            return Unit.INSTANCE;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            if (!(sFMiYa instanceof net.one97.paytm.pluginupi.common.model.IMpOqqn)) {
                final UpiSetPinHelper upiSetPinHelper = UpiSetPinHelper.this;
                upiSetPinHelper.eImdmIyv(this.aXYSYCVY, new Function0() { // from class: net.one97.paytm.upi.common.util.H8UuVVi
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UpiSetPinHelper.RFQ3AA8.rjljd6i(upiSetPinHelper);
                    }
                });
                return;
            }
            final UpiSetPinHelper upiSetPinHelper2 = UpiSetPinHelper.this;
            upiSetPinHelper2.eImdmIyv(this.aXYSYCVY, new Function0() { // from class: net.one97.paytm.upi.common.util.XR9Xco
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UpiSetPinHelper.RFQ3AA8.oZ7qYn(upiSetPinHelper2);
                }
            });
            if (UpiSetPinHelper.this.ivfTYNl == 1) {
                UpiSetPinHelper upiSetPinHelper3 = UpiSetPinHelper.this;
                String str = this.eLbhX59K;
                String upiToken = ((net.one97.paytm.pluginupi.common.model.IMpOqqn) sFMiYa).getUpiToken();
                Intrinsics.checkNotNullExpressionValue(upiToken, "getUpiToken(...)");
                upiSetPinHelper3.oyaOvpOs(str, upiToken, this.aXYSYCVY);
                return;
            }
            UpiSetPinHelper upiSetPinHelper4 = UpiSetPinHelper.this;
            String str2 = this.eLbhX59K;
            String upiToken2 = ((net.one97.paytm.pluginupi.common.model.IMpOqqn) sFMiYa).getUpiToken();
            Intrinsics.checkNotNullExpressionValue(upiToken2, "getUpiToken(...)");
            upiSetPinHelper4.yxejkub(str2, upiToken2, this.aXYSYCVY);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(final net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (n1vNRFSd != null) {
                final UpiSetPinHelper upiSetPinHelper = UpiSetPinHelper.this;
                upiSetPinHelper.eImdmIyv(this.aXYSYCVY, new Function0() { // from class: net.one97.paytm.upi.common.util.JmXmcSi
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UpiSetPinHelper.RFQ3AA8.osx7Pl0E(upiSetPinHelper, n1vNRFSd);
                    }
                });
            } else {
                final UpiSetPinHelper upiSetPinHelper2 = UpiSetPinHelper.this;
                upiSetPinHelper2.eImdmIyv(this.aXYSYCVY, new Function0() { // from class: net.one97.paytm.upi.common.util.Jg4Z0Io9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UpiSetPinHelper.RFQ3AA8.dUI84(upiSetPinHelper2);
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ UpiPluginAOTPSupportDataModel aXYSYCVY;

        public XbU7b(UpiPluginAOTPSupportDataModel upiPluginAOTPSupportDataModel) {
            this.aXYSYCVY = upiPluginAOTPSupportDataModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit dUI84(UpiSetPinHelper upiSetPinHelper) {
            upiSetPinHelper.eszJ2B0a.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd());
            return Unit.INSTANCE;
        }

        public static final Unit ivfTYNl(UpiSetPinHelper upiSetPinHelper, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            upiSetPinHelper.eszJ2B0a.onError(n1vNRFSd);
            return Unit.INSTANCE;
        }

        public static final Unit osx7Pl0E(UpiSetPinHelper upiSetPinHelper) {
            upiSetPinHelper.eszJ2B0a.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd());
            return Unit.INSTANCE;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            if (!(sFMiYa instanceof UpiPluginListKeysResponse)) {
                final UpiSetPinHelper upiSetPinHelper = UpiSetPinHelper.this;
                upiSetPinHelper.eImdmIyv(this.aXYSYCVY, new Function0() { // from class: net.one97.paytm.upi.common.util.AliKj1I
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UpiSetPinHelper.XbU7b.dUI84(upiSetPinHelper);
                    }
                });
                return;
            }
            UpiSetPinHelper upiSetPinHelper2 = UpiSetPinHelper.this;
            ListKeyServiceData respDetails = ((UpiPluginListKeysResponse) sFMiYa).getRespDetails();
            String serviceResponse = respDetails != null ? respDetails.getServiceResponse() : null;
            Intrinsics.checkNotNull(serviceResponse, "null cannot be cast to non-null type kotlin.String");
            upiSetPinHelper2.uYRSwDm(serviceResponse, this.aXYSYCVY);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(final net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (n1vNRFSd != null) {
                final UpiSetPinHelper upiSetPinHelper = UpiSetPinHelper.this;
                upiSetPinHelper.eImdmIyv(this.aXYSYCVY, new Function0() { // from class: net.one97.paytm.upi.common.util.ItX6BnZf
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UpiSetPinHelper.XbU7b.ivfTYNl(upiSetPinHelper, n1vNRFSd);
                    }
                });
            } else {
                final UpiSetPinHelper upiSetPinHelper2 = UpiSetPinHelper.this;
                upiSetPinHelper2.eImdmIyv(this.aXYSYCVY, new Function0() { // from class: net.one97.paytm.upi.common.util.GMtmhHQ
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UpiSetPinHelper.XbU7b.osx7Pl0E(upiSetPinHelper2);
                    }
                });
            }
        }
    }

    public /* synthetic */ UpiSetPinHelper(Context context, ZKBAd zKBAd, String str, String str2, int i10, Fragment fragment, Activity activity, androidx.lifecycle.RkdvoZ rkdvoZ, String str3, net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, zKBAd, str, str2, i10, fragment, activity, rkdvoZ, str3, itX6BnZf, i11);
    }

    public static final Unit c1pvtY(UpiSetPinHelper upiSetPinHelper) {
        upiSetPinHelper.eszJ2B0a.onRequestStart();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ net.one97.paytm.pluginupi.common.network.N1vNRFSd rJCQt16(UpiSetPinHelper upiSetPinHelper, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        return upiSetPinHelper.mTWLV(str);
    }

    public static final Unit rtsRj(UpiSetPinHelper upiSetPinHelper) {
        upiSetPinHelper.eszJ2B0a.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd());
        return Unit.INSTANCE;
    }

    public final void bsO5Vo(Bundle bundle, UpiPluginAOTPSupportDataModel upiPluginAOTPSupportDataModel) {
        String string = bundle.getString(AddMoneyConstants.THIRD_PARTY_ERROR);
        if (string != null && string.length() > 0) {
            if (Intrinsics.areEqual(string, SDKConstants.MPIN_BACK_PRESS_MESSAGE)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(string);
                jSONObject.getString("errorCode");
                jSONObject.getString("errorText");
                this.eszJ2B0a.onError(mTWLV(string));
                return;
            } catch (JSONException unused) {
                this.eszJ2B0a.onError(mTWLV(string));
                return;
            }
        }
        Serializable serializable = bundle.getSerializable("credBlocks");
        HashMap map = serializable instanceof HashMap ? (HashMap) serializable : null;
        ArrayList arrayList = new ArrayList();
        if (map == null) {
            this.eszJ2B0a.onError(mTWLV(""));
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            try {
                JSONObject jSONObject2 = new JSONObject((String) entry.getValue());
                JSONObject jSONObject3 = new JSONObject(jSONObject2.getString(jSONObject2.keys().next()));
                jSONObject3.put("credType", jSONObject2.keys().next());
                map.put(str, jSONObject3.toString());
            } catch (JSONException unused2) {
                this.eszJ2B0a.onError(rJCQt16(this, null, 1, null));
            }
        }
        for (Object obj : map.keySet()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            String str2 = (String) obj;
            try {
                net.one97.paytm.pluginupi.common.model.Gyx10a gyx10a = (net.one97.paytm.pluginupi.common.model.Gyx10a) new Gson().fromJson((String) map.get(str2), net.one97.paytm.pluginupi.common.model.Gyx10a.class);
                gyx10a.setSubtype(str2);
                arrayList.add(gyx10a);
            } catch (JsonSyntaxException unused3) {
                this.eszJ2B0a.onError(rJCQt16(this, null, 1, null));
                Unit unit = Unit.INSTANCE;
            }
        }
        this.eszJ2B0a.zDWsfFRp(arrayList, upiPluginAOTPSupportDataModel);
    }

    public final void eImdmIyv(UpiPluginAOTPSupportDataModel upiPluginAOTPSupportDataModel, Function0 function0) {
        if (n84TFkA9(upiPluginAOTPSupportDataModel)) {
            return;
        }
        function0.invoke();
    }

    public final void jAM6dcNA(UpiPluginAOTPSupportDataModel upiPluginAOTPSupportDataModel) {
        String pspName;
        UpiSinglePspBankAccount selectedBankAccount;
        UpiBankPspDetail pspLinkedAccount;
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd = this.zPJpxWz;
        if (n1vNRFSd == null) {
            eImdmIyv(upiPluginAOTPSupportDataModel, new Function0() { // from class: net.one97.paytm.upi.common.util.AXWzg4r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UpiSetPinHelper.rtsRj(this.njNibPNp);
                }
            });
            return;
        }
        XbU7b xbU7b = new XbU7b(upiPluginAOTPSupportDataModel);
        String str = this.qLLw0g;
        String str2 = this.q1ORKN;
        net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf = this.zDWsfFRp;
        if (itX6BnZf == null || (selectedBankAccount = itX6BnZf.getSelectedBankAccount()) == null || (pspLinkedAccount = selectedBankAccount.getPspLinkedAccount()) == null || (pspName = pspLinkedAccount.getPspName()) == null) {
            pspName = "";
        }
        n1vNRFSd.rjljd6i(xbU7b, str, str2, pspName);
    }

    public final net.one97.paytm.pluginupi.common.network.N1vNRFSd mTWLV(String str) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setAlertMessage(str);
        n1vNRFSd.setUrl(net.one97.paytm.pluginupi.common.network.LNd998w.Lx1jI.eszJ2B0a());
        return n1vNRFSd;
    }

    public final boolean n84TFkA9(UpiPluginAOTPSupportDataModel aotpSupportDataModel) {
        Intrinsics.checkNotNullParameter(aotpSupportDataModel, "aotpSupportDataModel");
        return aotpSupportDataModel.getIsResendAadhaarOTP() || aotpSupportDataModel.getIsResendBankOTP();
    }

    public final void oyaOvpOs(String str, String str2, final UpiPluginAOTPSupportDataModel upiPluginAOTPSupportDataModel) {
        upiPluginAOTPSupportDataModel.yxejkub(ZTkvew3.fIz14cTt());
        final Handler handler = new Handler();
        CLRemoteResultReceiver cLRemoteResultReceiver = new CLRemoteResultReceiver(new ResultReceiver(handler) { // from class: net.one97.paytm.upi.common.util.UpiSetPinHelper$getSetMpinCredential$remoteResultReceiver$1
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int resultCode, Bundle resultData) {
                String derivedAccRefId;
                UpiSinglePspBankAccount selectedBankAccount;
                Intrinsics.checkNotNullParameter(resultData, "resultData");
                super.onReceiveResult(resultCode, resultData);
                if (resultCode == 2) {
                    upiPluginAOTPSupportDataModel.mTWLV(SDKConstants.TYPE_BANK);
                    upiPluginAOTPSupportDataModel.uYRSwDm(true);
                    this.sMxPLer(upiPluginAOTPSupportDataModel);
                    return;
                }
                if (resultCode != 3) {
                    if (resultCode != 4) {
                        this.bsO5Vo(resultData, upiPluginAOTPSupportDataModel);
                        return;
                    }
                    upiPluginAOTPSupportDataModel.mTWLV("UIDAI");
                    upiPluginAOTPSupportDataModel.uTIfLNK0(true);
                    upiPluginAOTPSupportDataModel.q1ORKN(ZTkvew3.fIz14cTt());
                    upiPluginAOTPSupportDataModel.qLLw0g(UpiUtilsKT.mTWLV(System.currentTimeMillis()));
                    this.sMxPLer(upiPluginAOTPSupportDataModel);
                    return;
                }
                UpiSetMPINActivity.Companion companion = UpiSetMPINActivity.INSTANCE;
                Activity activity = (Activity) this.dUI84;
                net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf = this.zDWsfFRp;
                if (itX6BnZf == null || (selectedBankAccount = itX6BnZf.getSelectedBankAccount()) == null || (derivedAccRefId = selectedBankAccount.getDerivedAccRefId()) == null) {
                    derivedAccRefId = "";
                }
                UpiSetMPINActivity.Companion.zDWsfFRp(companion, activity, derivedAccRefId, 0, true, false, null, null, false, 224, null);
            }
        });
        this.eszJ2B0a.eLbhX59K();
        O0DWnU.eszJ2B0a("UPI_OB", "-- New CL AOTP  CHECK-- ");
        p539rk.W7Cnq5.rJCQt16(this.dUI84, new W7Cnq5(upiPluginAOTPSupportDataModel, str2, upiPluginAOTPSupportDataModel.getIsRememberOldPinFlow() ? net.one97.paytm.pluginupi.common.utils.NUIvmoc.ChangeMpin : net.one97.paytm.pluginupi.common.utils.NUIvmoc.SetMpin, cLRemoteResultReceiver));
    }

    public final void sMxPLer(UpiPluginAOTPSupportDataModel aotpSupportDataModel) {
        Intrinsics.checkNotNullParameter(aotpSupportDataModel, "aotpSupportDataModel");
        eImdmIyv(aotpSupportDataModel, new Function0() { // from class: net.one97.paytm.upi.common.util.O5Z56VT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UpiSetPinHelper.c1pvtY(this.njNibPNp);
            }
        });
        jAM6dcNA(aotpSupportDataModel);
    }

    public final void uTIfLNK0(UpiPluginAOTPSupportDataModel upiPluginAOTPSupportDataModel, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", str);
        JSONObject jSONObject2 = new JSONObject();
        if (upiPluginAOTPSupportDataModel.getIsResendBankOTP() && upiPluginAOTPSupportDataModel.getIsResendAadhaarOTP()) {
            jSONObject2.put("type", "TRIGGERED_OTP_RESPONSE|TRIGGERED_AADHAAR_OTP_RESPONSE");
        } else if (upiPluginAOTPSupportDataModel.getIsResendBankOTP()) {
            jSONObject2.put("type", "TRIGGERED_OTP_RESPONSE");
        } else if (upiPluginAOTPSupportDataModel.getIsResendAadhaarOTP()) {
            jSONObject2.put("type", "TRIGGERED_AADHAAR_OTP_RESPONSE");
        }
        jSONObject2.put("data", jSONObject);
        p539rk.W7Cnq5 w7Cnq5 = this.osx7Pl0E;
        if (w7Cnq5 != null) {
            w7Cnq5.zPJpxWz(jSONObject2.toString());
        }
    }

    public final void uYRSwDm(String str, UpiPluginAOTPSupportDataModel upiPluginAOTPSupportDataModel) {
        String pspName;
        UpiSinglePspBankAccount selectedBankAccount;
        UpiBankPspDetail pspLinkedAccount;
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd = this.zPJpxWz;
        if (n1vNRFSd != null) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(upiPluginAOTPSupportDataModel, str);
            String str2 = this.qLLw0g;
            String str3 = this.q1ORKN;
            net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf = this.zDWsfFRp;
            if (itX6BnZf == null || (selectedBankAccount = itX6BnZf.getSelectedBankAccount()) == null || (pspLinkedAccount = selectedBankAccount.getPspLinkedAccount()) == null || (pspName = pspLinkedAccount.getPspName()) == null) {
                pspName = "";
            }
            n1vNRFSd.yxejkub(rfq3aa8, str2, str3, pspName);
        }
    }

    public final void yxejkub(String str, String str2, UpiPluginAOTPSupportDataModel upiPluginAOTPSupportDataModel) {
        net.one97.paytm.pluginupi.common.repository.HicDZW hicDZW = this.oZ7qYn;
        if (hicDZW != null) {
            hicDZW.yxejkub(this.zDWsfFRp, new Ej.N1vNRFSd(), new LNd998w(upiPluginAOTPSupportDataModel, str, str2), upiPluginAOTPSupportDataModel, new N1vNRFSd(upiPluginAOTPSupportDataModel), this.q1ORKN);
        }
    }

    public UpiSetPinHelper(Context context, ZKBAd zKBAd, String str, String str2, int i10, Fragment fragment, Activity activity, androidx.lifecycle.RkdvoZ rkdvoZ, String str3, net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf, int i11) {
        this.eszJ2B0a = zKBAd;
        this.aXYSYCVY = rkdvoZ;
        this.eLbhX59K = str3;
        this.zDWsfFRp = itX6BnZf;
        this.ivfTYNl = i11;
        this.dUI84 = context;
        this.qLLw0g = str;
        this.q1ORKN = str2;
        this.uTIfLNK0 = i10;
        this.uYRSwDm = activity;
        this.yxejkub = fragment;
        this.oZ7qYn = Vj.MY3jR.oZ7qYn(context);
        Context context2 = this.dUI84;
        this.rjljd6i = Vj.MY3jR.rjljd6i(context2, Vj.MY3jR.aXYSYCVY(context2, null));
        p539rk.W7Cnq5 w7Cnq5AXYSYCVY = Vj.MY3jR.aXYSYCVY(this.dUI84, new MY3jR());
        this.osx7Pl0E = w7Cnq5AXYSYCVY;
        this.zPJpxWz = Vj.MY3jR.zDWsfFRp(null, w7Cnq5AXYSYCVY);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements rk.W7Cnq5.XbU7b {
        @Override // rk.W7Cnq5.XbU7b
        public void onServiceConnected() {
        }

        @Override // rk.W7Cnq5.XbU7b
        public void onServiceDisconnected() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Mk.MY3jR {
        public final /* synthetic */ UpiPluginAOTPSupportDataModel aXYSYCVY;

        public N1vNRFSd(UpiPluginAOTPSupportDataModel upiPluginAOTPSupportDataModel) {
            this.aXYSYCVY = upiPluginAOTPSupportDataModel;
        }

        public static final Unit zDWsfFRp(UpiSetPinHelper upiSetPinHelper) {
            upiSetPinHelper.eszJ2B0a.eszJ2B0a();
            return Unit.INSTANCE;
        }

        @Override // Mk.MY3jR
        public void eszJ2B0a() {
            final UpiSetPinHelper upiSetPinHelper = UpiSetPinHelper.this;
            upiSetPinHelper.eImdmIyv(this.aXYSYCVY, new Function0() { // from class: net.one97.paytm.upi.common.util.PGzD6265
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UpiSetPinHelper.N1vNRFSd.zDWsfFRp(upiSetPinHelper);
                }
            });
        }

        @Override // Mk.MY3jR
        public void aXYSYCVY() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements rk.W7Cnq5.XbU7b {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ UpiPluginAOTPSupportDataModel vo5p9AUA;
        public final /* synthetic */ CLRemoteResultReceiver xINpNt2d;
        public final /* synthetic */ net.one97.paytm.pluginupi.common.utils.NUIvmoc zYD7SXW6;

        public W7Cnq5(UpiPluginAOTPSupportDataModel upiPluginAOTPSupportDataModel, String str, net.one97.paytm.pluginupi.common.utils.NUIvmoc nUIvmoc, CLRemoteResultReceiver cLRemoteResultReceiver) {
            this.vo5p9AUA = upiPluginAOTPSupportDataModel;
            this.gmzPK = str;
            this.zYD7SXW6 = nUIvmoc;
            this.xINpNt2d = cLRemoteResultReceiver;
        }

        @Override // rk.W7Cnq5.XbU7b
        public void onServiceConnected() {
            UpiSinglePspBankAccount selectedBankAccount;
            Boolean isFromMerchantSDK;
            UpiSinglePspBankAccount selectedBankAccount2;
            UpiSinglePspBankAccount selectedBankAccount3;
            UpiBankPspDetail pspLinkedAccount;
            UpiSinglePspBankAccount selectedBankAccount4;
            UpiBankPspDetail pspLinkedAccount2;
            net.one97.paytm.pluginupi.common.network.W7Cnq5 w7Cnq5 = net.one97.paytm.pluginupi.common.network.W7Cnq5.eszJ2B0a;
            Context context = UpiSetPinHelper.this.dUI84;
            net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf = UpiSetPinHelper.this.zDWsfFRp;
            String name = null;
            String vpa = (itX6BnZf == null || (selectedBankAccount4 = itX6BnZf.getSelectedBankAccount()) == null || (pspLinkedAccount2 = selectedBankAccount4.getPspLinkedAccount()) == null) ? null : pspLinkedAccount2.getVpa();
            Intrinsics.checkNotNull(vpa);
            net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf2 = UpiSetPinHelper.this.zDWsfFRp;
            String vpa2 = (itX6BnZf2 == null || (selectedBankAccount3 = itX6BnZf2.getSelectedBankAccount()) == null || (pspLinkedAccount = selectedBankAccount3.getPspLinkedAccount()) == null) ? null : pspLinkedAccount.getVpa();
            Intrinsics.checkNotNull(vpa2);
            net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf3 = UpiSetPinHelper.this.zDWsfFRp;
            UpiSinglePspBankAccount selectedBankAccount5 = itX6BnZf3 != null ? itX6BnZf3.getSelectedBankAccount() : null;
            Intrinsics.checkNotNull(selectedBankAccount5);
            ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(this.vo5p9AUA.getSetPinRequestId());
            net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf4 = UpiSetPinHelper.this.zDWsfFRp;
            String bank = (itX6BnZf4 == null || (selectedBankAccount2 = itX6BnZf4.getSelectedBankAccount()) == null) ? null : selectedBankAccount2.getBank();
            net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf5 = UpiSetPinHelper.this.zDWsfFRp;
            boolean zBooleanValue = (itX6BnZf5 == null || (isFromMerchantSDK = itX6BnZf5.getIsFromMerchantSDK()) == null) ? false : isFromMerchantSDK.booleanValue();
            String str = this.gmzPK;
            net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf6 = UpiSetPinHelper.this.zDWsfFRp;
            if (itX6BnZf6 != null && (selectedBankAccount = itX6BnZf6.getSelectedBankAccount()) != null) {
                name = selectedBankAccount.getName();
            }
            w7Cnq5.rJCQt16(context, CJRNetworkConstants.LOCATION_DEFAULT_VALUE, vpa, vpa2, selectedBankAccount5, arrayListArrayListOf, bank, null, true, zBooleanValue, str, name, UpiSetPinHelper.this.ivfTYNl, this.zYD7SXW6, this.xINpNt2d);
        }

        @Override // rk.W7Cnq5.XbU7b
        public void onServiceDisconnected() {
        }
    }
}
