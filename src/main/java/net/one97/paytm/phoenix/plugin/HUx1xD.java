package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.appsflyer.AdRevenueScheme;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.CJRWWalletKYCDetails;
import com.paytmbank.walletnew.utilitycommon.CJRWWalletKYCStatus;
import com.paytmbank.walletnew.utilitycommon.CJRWalletKYCDetailsListener;
import com.paytmbank.walletnew.utilitycommon.CJRWalletKYCManager;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.shopping.CJRAddress;
import net.one97.paytm.common.entity.shopping.CJRLocation;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.SFVerticalErrorModel;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class HUx1xD extends net.one97.paytm.phoenix.core.AAnYcst {
    public boolean dNE3s;
    public final String fdmP9GD;
    public final String gmzPK;
    public Fi.RFQ3AA8 njNibPNp;
    public final String pz7TsV;
    public final Gson vo5p9AUA;
    public final String vskcqLTQ;
    public final String xINpNt2d;
    public final String zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ HUx1xD gmzPK;
        public final /* synthetic */ JSONObject njNibPNp;
        public final /* synthetic */ H5Event vo5p9AUA;

        public AAnYcst(JSONObject jSONObject, H5Event h5Event, HUx1xD hUx1xD) {
            this.njNibPNp = jSONObject;
            this.vo5p9AUA = h5Event;
            this.gmzPK = hUx1xD;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) throws JSONException {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, this.vo5p9AUA, Integer.valueOf(Fi.AAnYcst.UNKNOWN_ERROR.ordinal()), "Unable to process your request", this.gmzPK.njNibPNp, null, null, 48, null);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel dataModel) throws JSONException {
            Vi.MY3jR mY3jR;
            ArrayList<CJRAddress> address;
            Intrinsics.checkNotNullParameter(dataModel, "dataModel");
            if (!(dataModel instanceof Vi.MY3jR) || (address = (mY3jR = (Vi.MY3jR) dataModel).getAddress()) == null || address.isEmpty()) {
                return;
            }
            JSONArray jSONArray = new JSONArray();
            ArrayList<CJRAddress> address2 = mY3jR.getAddress();
            if (address2 != null) {
                for (CJRAddress cJRAddress : address2) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(p497q7.SFMiYa.KEY_ADDRESS_1, cJRAddress.getAddress1());
                    jSONObject.put(p497q7.SFMiYa.KEY_ADDRESS_2, cJRAddress.getAddress2());
                    jSONObject.put("title", cJRAddress.getTitle());
                    jSONObject.put("priority", cJRAddress.getPriority());
                    jSONObject.put("state", cJRAddress.getState());
                    jSONObject.put(p497q7.SFMiYa.KEY_PIN, cJRAddress.getPin());
                    jSONObject.put("city", cJRAddress.getCity());
                    jSONObject.put("mobile", cJRAddress.getMobile());
                    jSONObject.put("name", cJRAddress.getName());
                    String id2 = cJRAddress.getId();
                    if (id2 != null) {
                        jSONObject.put("id", Long.parseLong(id2));
                    }
                    jSONObject.put("countryCode", cJRAddress.getCountryCode());
                    jSONObject.put(AdRevenueScheme.COUNTRY, cJRAddress.getCountry());
                    jSONObject.put("type", cJRAddress.getType());
                    jSONObject.put(p497q7.SFMiYa.KEY_IS_DELETED, cJRAddress.isDeleted());
                    jSONObject.put("id_str", cJRAddress.getIdStr());
                    jSONObject.put("areaName", cJRAddress.getAreaName());
                    CJRLocation location = cJRAddress.getLocation();
                    if (location != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("latitude", location.getLatitude());
                        jSONObject2.put("longitude", location.getLongitude());
                        Unit unit = Unit.INSTANCE;
                        jSONObject.put("location", jSONObject2);
                    }
                    jSONArray.put(jSONObject);
                }
            }
            this.njNibPNp.put("address", jSONArray);
            PaytmPhoenixCommonUtil.eszJ2B0a.eTQUrp(this.vo5p9AUA, this.njNibPNp, this.gmzPK.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ JSONObject $jsonObjectResult;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(JSONObject jSONObject, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$jsonObjectResult = jSONObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HUx1xD.this.new LNd998w(this.$jsonObjectResult, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = HUx1xD.eTQUrp(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (obj == null) {
                    return null;
                }
                HUx1xD hUx1xD = HUx1xD.this;
                hUx1xD.nyeBEo(this.$jsonObjectResult, "get_kyc_details", hUx1xD.vo5p9AUA.toJson(obj));
                return Unit.INSTANCE;
            } catch (Exception unused) {
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[yc.AAnYcst.W7Cnq5.values().length];
            try {
                iArr[yc.AAnYcst.W7Cnq5.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[yc.AAnYcst.W7Cnq5.KYC_NAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[yc.AAnYcst.W7Cnq5.BANK_ACCOUNT_NAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[yc.AAnYcst.W7Cnq5.ACCOUNT_PHONE_NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class N1vNRFSd implements CJRWalletKYCDetailsListener {
        public final /* synthetic */ Continuation eszJ2B0a;

        public N1vNRFSd(Continuation continuation) {
            this.eszJ2B0a = continuation;
        }

        @Override // com.paytmbank.walletnew.utilitycommon.CJRWalletKYCDetailsListener
        public void onRawResult(Object obj) {
            this.eszJ2B0a.resumeWith(Result.m429constructorimpl(obj));
        }

        @Override // com.paytmbank.walletnew.utilitycommon.CJRWalletKYCDetailsListener
        public void onResult(CJRWWalletKYCDetails cJRWWalletKYCDetails) {
            this.eszJ2B0a.resumeWith(Result.m429constructorimpl(cJRWWalletKYCDetails));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 implements IVerticalCallbackListener {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ JSONArray eLbhX59K;

        public RFQ3AA8(H5Event h5Event, JSONArray jSONArray) {
            this.aXYSYCVY = h5Event;
            this.eLbhX59K = jSONArray;
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Pair data) throws JSONException {
            Intrinsics.checkNotNullParameter(data, "data");
            HUx1xD.this.eImdmIyv(this.aXYSYCVY, this.eLbhX59K, (String) data.getSecond(), HUx1xD.this.c1pvtY(yc.AAnYcst.W7Cnq5.values()[((Number) data.getFirst()).intValue()]));
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        public void onError(SFVerticalErrorModel errorModel) throws JSONException {
            Intrinsics.checkNotNullParameter(errorModel, "errorModel");
            CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
            if (companion.aXYSYCVY() != null) {
                HUx1xD.mK94T(HUx1xD.this, this.aXYSYCVY, this.eLbhX59K, p497q7.Lx1jI.supclA(companion.aXYSYCVY()), null, 8, null);
            } else {
                PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, this.aXYSYCVY, Integer.valueOf(Fi.AAnYcst.UNKNOWN_ERROR.ordinal()), "Something went wrong. Please try again", HUx1xD.this.njNibPNp, null, null, 48, null);
            }
        }
    }

    public HUx1xD() {
        super("paytmFetchCustomerId", "paytmGetUserInfo");
        this.vo5p9AUA = new Gson();
        this.gmzPK = CJRWalletConstants.PAYTM_PRIME_WALLET;
        this.zYD7SXW6 = "PAYTM_MIN_KYC";
        this.xINpNt2d = "PAYTM_ADHAR_OTP_KYC";
        this.fdmP9GD = "userProfilePic";
        this.vskcqLTQ = "displayName";
        this.pz7TsV = "displayNameType";
    }

    private final void bsO5Vo(H5Event h5Event) throws JSONException {
        Object objOpt;
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity != null) {
            String bridgeName = h5Event.getBridgeName();
            if (Intrinsics.areEqual(bridgeName, "paytmFetchCustomerId")) {
                String strGOqrBax = p497q7.LNd998w.gOqrBax(containerActivity);
                if (strGOqrBax == null) {
                    strGOqrBax = "";
                }
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, strGOqrBax, false, 4, null);
                return;
            }
            if (Intrinsics.areEqual(bridgeName, "paytmGetUserInfo")) {
                JSONObject params = h5Event.getParams();
                if (params == null || (objOpt = params.opt("infoKeys")) == null || !(objOpt instanceof JSONArray)) {
                    objOpt = null;
                }
                if (objOpt != null) {
                    JSONArray jSONArray = (JSONArray) objOpt;
                    if (jSONArray.length() != 0) {
                        if (PaytmPhoenixCommonUtil.eszJ2B0a.jAM6dcNA(h5Event, getArchServiceProviderImpl(), containerActivity, "whitelisted_aids_userinfo")) {
                            String string = jSONArray.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            if (StringsKt.contains$default((CharSequence) string, (CharSequence) this.vskcqLTQ, false, 2, (Object) null)) {
                                this.dNE3s = true;
                            }
                            if (this.dNE3s) {
                                sMxPLer(h5Event, jSONArray);
                                return;
                            } else {
                                mK94T(this, h5Event, jSONArray, null, null, 12, null);
                                return;
                            }
                        }
                        return;
                    }
                }
                PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, h5Event, Integer.valueOf(Fi.AAnYcst.INVALID_PARAM.ordinal()), "Invalid param. Please pass valid input parameters.", this.njNibPNp, null, null, 48, null);
            }
        }
    }

    public static final Object eTQUrp(Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        CJRWalletKYCManager.getKYCRawDetails(new N1vNRFSd(safeContinuation));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public static /* synthetic */ void mK94T(HUx1xD hUx1xD, H5Event h5Event, JSONArray jSONArray, String str, String str2, int i10, Object obj) throws JSONException {
        if ((i10 & 4) != 0) {
            str = "";
        }
        if ((i10 & 8) != 0) {
            str2 = "";
        }
        hUx1xD.eImdmIyv(h5Event, jSONArray, str, str2);
    }

    public final String c1pvtY(yc.AAnYcst.W7Cnq5 w7Cnq5) {
        int i10 = MY3jR.eszJ2B0a[w7Cnq5.ordinal()];
        if (i10 == 1) {
            return p497q7.SFMiYa.BRAND_STORE_SEARCH_ACTIVITY_KEY;
        }
        if (i10 == 2) {
            return "KYC_NAME";
        }
        if (i10 != 3) {
            return i10 != 4 ? p497q7.SFMiYa.BRAND_STORE_SEARCH_ACTIVITY_KEY : "ACCOUNT_PHONE_NUMBER";
        }
        return "BANK_ACCOUNT_NAME";
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void eImdmIyv(H5Event h5Event, JSONArray jSONArray, String str, String str2) throws JSONException {
        boolean z10;
        int i10;
        int i11;
        String str3;
        String str4;
        String str5 = p497q7.SFMiYa.KEY_EXT_USER_ID;
        String str6 = p497q7.SFMiYa.KEY_IS_EMAIL_NOTIFICATION_ENABLED;
        FragmentActivity containerActivity = getContainerActivity();
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray2 = new JSONArray();
        if (containerActivity != null) {
            int i12 = 0;
            boolean z11 = false;
            for (int length = jSONArray.length(); i12 < length; length = i10) {
                String str7 = str6;
                String string = jSONArray.getString(i12);
                String str8 = str5;
                if (!p497q7.Lx1jI.eGN7m5(containerActivity)) {
                    PaytmPhoenixCommonUtil.Companion companion = PaytmPhoenixCommonUtil.eszJ2B0a;
                    if (companion.q1ORKN().contains(string)) {
                        Integer numValueOf = Integer.valueOf(Fi.AAnYcst.UNKNOWN_ERROR.ordinal());
                        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
                        Fi.RFQ3AA8 rfq3aa8AXYSYCVY = archServiceProviderImpl != null ? archServiceProviderImpl.aXYSYCVY() : null;
                        Intrinsics.checkNotNull(string);
                        companion.c1pvtY(h5Event, numValueOf, "Unable to process your request", rfq3aa8AXYSYCVY, p497q7.SFMiYa.STORE_DISCOVERABILITY_OFFLINE, string);
                        return;
                    }
                }
                if (Intrinsics.areEqual(string, "name")) {
                    String strSupclA = p497q7.Lx1jI.supclA(containerActivity);
                    String strUeK9oLv = p497q7.Lx1jI.ueK9oLv(containerActivity);
                    if (!TextUtils.isEmpty(strSupclA)) {
                        jSONObject.put("name", strSupclA);
                    } else if (!TextUtils.isEmpty(strUeK9oLv)) {
                        jSONObject.put("name", strUeK9oLv);
                    }
                } else if (Intrinsics.areEqual(string, "mobile")) {
                    nyeBEo(jSONObject, "mobile", p497q7.Lx1jI.jQ1un5PA(containerActivity));
                } else if (Intrinsics.areEqual(string, "dob")) {
                    nyeBEo(jSONObject, "dob", p497q7.Lx1jI.cn2fu(containerActivity));
                } else if (Intrinsics.areEqual(string, "gender")) {
                    nyeBEo(jSONObject, "gender", p497q7.Lx1jI.pv6OM(containerActivity));
                } else if (Intrinsics.areEqual(string, "email")) {
                    nyeBEo(jSONObject, "email", p497q7.Lx1jI.ajI4U(containerActivity));
                } else if (Intrinsics.areEqual(string, this.vskcqLTQ)) {
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject.put(this.vskcqLTQ, str);
                        jSONObject.put(this.pz7TsV, str2);
                    }
                } else if (Intrinsics.areEqual(string, p497q7.SFMiYa.KEY_SIGN_UP_FIRST_NAME)) {
                    nyeBEo(jSONObject, p497q7.SFMiYa.KEY_SIGN_UP_FIRST_NAME, p497q7.Lx1jI.ax4dV(containerActivity));
                } else if (Intrinsics.areEqual(string, p497q7.SFMiYa.KEY_SIGN_UP_LAST_NAME)) {
                    nyeBEo(jSONObject, p497q7.SFMiYa.KEY_SIGN_UP_LAST_NAME, p497q7.Lx1jI.pwNLHN6(containerActivity));
                } else if (Intrinsics.areEqual(string, p497q7.SFMiYa.KEY_KYC_STATE)) {
                    nyeBEo(jSONObject, p497q7.SFMiYa.KEY_KYC_STATE, p497q7.Lx1jI.rxiMtKDl(containerActivity));
                } else if (Intrinsics.areEqual(string, "userId")) {
                    if (!TextUtils.isEmpty(p497q7.LNd998w.gOqrBax(containerActivity))) {
                        jSONObject.put("userId", p497q7.LNd998w.bzHsCEa(containerActivity, "paytmGetUserInfo bridge"));
                    }
                } else if (Intrinsics.areEqual(string, p497q7.SFMiYa.KEY_PICTURE)) {
                    nyeBEo(jSONObject, p497q7.SFMiYa.KEY_PICTURE, p497q7.Lx1jI.pRC4y(containerActivity));
                } else if (Intrinsics.areEqual(string, this.fdmP9GD)) {
                    nyeBEo(jSONObject, this.fdmP9GD, p497q7.Lx1jI.k3b39g5(containerActivity));
                } else if (Intrinsics.areEqual(string, p497q7.SFMiYa.KEY_IS_PRIME_USER)) {
                    jSONObject.put(p497q7.SFMiYa.KEY_IS_PRIME_USER, p497q7.Lx1jI.pfHToxF(containerActivity));
                } else if (Intrinsics.areEqual(string, p497q7.SFMiYa.KEY_IS_MOBILE_VERIFIED)) {
                    jSONObject.put(p497q7.SFMiYa.KEY_IS_MOBILE_VERIFIED, p497q7.Lx1jI.cSo0B(containerActivity) == 1);
                } else if (Intrinsics.areEqual(string, p497q7.SFMiYa.KEY_IS_EMAIL_VERIFIED)) {
                    jSONObject.put(p497q7.SFMiYa.KEY_IS_EMAIL_VERIFIED, p497q7.Lx1jI.o2Yc6s8(containerActivity) == 1);
                } else if (Intrinsics.areEqual(string, p497q7.SFMiYa.KEY_IS_USER_PRIME_KYC)) {
                    jSONObject.put(p497q7.SFMiYa.KEY_IS_USER_PRIME_KYC, p497q7.Lx1jI.rxiMtKDl(containerActivity).equals(this.gmzPK));
                } else {
                    if (Intrinsics.areEqual(string, p497q7.SFMiYa.KEY_IS_PAYTM_MIN_KYC)) {
                        jSONObject.put(p497q7.SFMiYa.KEY_IS_PAYTM_MIN_KYC, p497q7.Lx1jI.rxiMtKDl(containerActivity).equals(this.zYD7SXW6));
                    } else {
                        if (Intrinsics.areEqual(string, p497q7.SFMiYa.KEY_IS_USER_FULL_KYC)) {
                            String strRxiMtKDl = p497q7.Lx1jI.rxiMtKDl(containerActivity);
                            Intrinsics.checkNotNull(strRxiMtKDl);
                            i10 = length;
                            i11 = i12;
                            jSONObject.put(p497q7.SFMiYa.KEY_IS_USER_FULL_KYC, StringsKt.contains$default((CharSequence) strRxiMtKDl, (CharSequence) this.gmzPK, false, 2, (Object) null) && StringsKt.contains$default((CharSequence) strRxiMtKDl, (CharSequence) this.xINpNt2d, false, 2, (Object) null));
                        } else {
                            i10 = length;
                            i11 = i12;
                            if (Intrinsics.areEqual(string, p497q7.SFMiYa.HAS_CREDIT_CARD)) {
                                jSONObject.put(p497q7.SFMiYa.HAS_CREDIT_CARD, p497q7.Lx1jI.eeGvX4e(containerActivity));
                            } else if (Intrinsics.areEqual(string, p497q7.SFMiYa.KEY_HAS_DIGITAL_GOLD)) {
                                jSONObject.put(p497q7.SFMiYa.KEY_HAS_DIGITAL_GOLD, p497q7.Lx1jI.cS1hSU(containerActivity));
                            } else if (Intrinsics.areEqual(string, p497q7.SFMiYa.KEY_IS_BANK_CUSTOMER)) {
                                jSONObject.put(p497q7.SFMiYa.KEY_IS_BANK_CUSTOMER, p497q7.Lx1jI.lLajV96G(containerActivity));
                            } else {
                                str3 = str7;
                                if (Intrinsics.areEqual(string, str3)) {
                                    jSONObject.put(str3, p497q7.Lx1jI.vtWRdB6(containerActivity));
                                } else if (Intrinsics.areEqual(string, "get_cached_kyc_details")) {
                                    try {
                                        Object cachedKYCRawDetails = CJRWalletKYCManager.getCachedKYCRawDetails();
                                        if (cachedKYCRawDetails != null) {
                                            nyeBEo(jSONObject, "get_cached_kyc_details", this.vo5p9AUA.toJson(cachedKYCRawDetails));
                                            Unit unit = Unit.INSTANCE;
                                        }
                                    } catch (Exception unused) {
                                        Unit unit2 = Unit.INSTANCE;
                                    }
                                } else if (Intrinsics.areEqual(string, "get_kyc_details")) {
                                    kotlinx.coroutines.JQAVH.aXYSYCVY(null, new LNd998w(jSONObject, null), 1, null);
                                } else if (Intrinsics.areEqual(string, "get_cached_kyc_status")) {
                                    CJRWWalletKYCStatus cachedKYCStatus = CJRWalletKYCManager.getCachedKYCStatus();
                                    nyeBEo(jSONObject, "get_cached_kyc_status", cachedKYCStatus != null ? cachedKYCStatus.toString() : null);
                                } else if (Intrinsics.areEqual(string, "get_cached_wallet_rbi_state")) {
                                    nyeBEo(jSONObject, "get_cached_wallet_rbi_state", CJRWalletKYCManager.getCachedWalletRbiState());
                                } else if (Intrinsics.areEqual(string, p497q7.SFMiYa.COUNTRY_CODE)) {
                                    nyeBEo(jSONObject, p497q7.SFMiYa.COUNTRY_CODE, p497q7.Lx1jI.wsnPLH(containerActivity));
                                } else if (Intrinsics.areEqual(string, "address")) {
                                    str4 = str8;
                                    z11 = true;
                                } else if (Intrinsics.areEqual(string, "enc_user_id")) {
                                    nyeBEo(jSONObject, "enc_user_id", p497q7.Lx1jI.yRhi0ouT(containerActivity));
                                } else {
                                    str4 = str8;
                                    if (Intrinsics.areEqual(string, str4)) {
                                        nyeBEo(jSONObject, str4, p497q7.Lx1jI.pGHyP(containerActivity));
                                    } else {
                                        jSONArray2.put(string);
                                    }
                                }
                                str4 = str8;
                            }
                        }
                        str3 = str7;
                        str4 = str8;
                    }
                    i12 = i11 + 1;
                    str6 = str3;
                    str5 = str4;
                }
                i10 = length;
                i11 = i12;
                str3 = str7;
                str4 = str8;
                i12 = i11 + 1;
                str6 = str3;
                str5 = str4;
            }
            z10 = z11;
        } else {
            z10 = false;
        }
        if (jSONArray2.length() > 0) {
            Fi.RFQ3AA8 rfq3aa8 = this.njNibPNp;
            if (rfq3aa8 != null) {
                wtGiK9b(h5Event, Integer.valueOf(Fi.AAnYcst.NOT_FOUND.ordinal()), "Key not found", rfq3aa8, jSONArray2);
                return;
            }
            return;
        }
        if (z10) {
            n84TFkA9(h5Event, containerActivity, jSONObject);
        } else {
            PaytmPhoenixCommonUtil.eszJ2B0a.eTQUrp(h5Event, jSONObject, this.njNibPNp);
        }
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidEvent(event, bridgeContext)) {
            return true;
        }
        this.njNibPNp = bridgeContext;
        bsO5Vo(event);
        return true;
    }

    public final void n84TFkA9(H5Event h5Event, Activity activity, JSONObject jSONObject) throws JSONException {
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(activity, GTMLoader.pGHyP().ivfTYNl() + p497q7.Bv3FS.eLbhX59K(activity, false), new AAnYcst(jSONObject, h5Event, this), net.one97.paytm.utils.O0DWnU.zDWsfFRp(activity), null, CJRCommonNetworkCall.MethodType.GET, null, new Vi.MY3jR(), CJRCommonNetworkCall.VerticalId.f809H5, CJRCommonNetworkCall.UserFacing.SILENT);
        if (!p497q7.Lx1jI.eGN7m5(activity)) {
            PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, h5Event, Integer.valueOf(Fi.AAnYcst.UNKNOWN_ERROR.ordinal()), "Unable to process your request", this.njNibPNp, null, null, 48, null);
        } else if (cJRCommonNetworkCallAXYSYCVY != null) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        }
    }

    public final void nyeBEo(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (str2 == null || str2.length() == 0) {
            return;
        }
        jSONObject.put(str, str2);
    }

    public final void sMxPLer(H5Event h5Event, JSONArray jSONArray) {
        net.one97.paytm.utils.Qq2TyU2J.eszJ2B0a.dUI84(CJRJarvisApplication.INSTANCE.aXYSYCVY(), new RFQ3AA8(h5Event, jSONArray));
    }

    public final void wtGiK9b(H5Event h5Event, Object obj, String str, Fi.RFQ3AA8 rfq3aa8, JSONArray jSONArray) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, obj);
        jSONObject.put("message", str);
        jSONObject.put("success", false);
        jSONObject.put("InvalidKeys", jSONArray);
        rfq3aa8.zDWsfFRp(h5Event, jSONObject);
    }
}
