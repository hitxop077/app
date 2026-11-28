package com.paytmbank.commontools.ppblh5.plugin;

import Fi.RFQ3AA8;
import Y7.AfGFIA;
import Y7.AliKj1I;
import Y7.EY5bX;
import Y7.GMtmhHQ;
import Y7.HicDZW;
import Y7.I1KGSb0S;
import Y7.IMpOqqn;
import Y7.KpPYc30;
import Y7.PGzD6265;
import Y7.RNKsLmd;
import Y7.RkdvoZ;
import android.app.Activity;
import com.paytmbank.commontools.appmanager.BankAppManagerDataProvider;
import com.paytmbank.commontools.bankcachemanager.BankCacheManager;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.core.AAnYcst;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONException;
import org.json.JSONObject;
import p346l8.IjfY.LwAUqfUpxBRxY;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ2\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J^\u0010\u0018\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J(\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ(\u0010\u001c\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u001c\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/paytmbank/commontools/ppblh5/plugin/BankResponseFromOrToCache;", "Lnet/one97/paytm/phoenix/core/AAnYcst;", "<init>", "()V", "Lnet/one97/paytm/phoenix/api/H5Event;", GAUtil.EVENT, "LFi/RFQ3AA8;", "bridgeContext", "", "handleGetResponseBridgeCall", "(Lnet/one97/paytm/phoenix/api/H5Event;LFi/RFQ3AA8;)V", "handleAddResponseBridgeCall", "handleDeletionBridgeCall", "", "url", "cacheKey", "getAResponseFromCache", "(Ljava/lang/String;Ljava/lang/String;LFi/RFQ3AA8;Lnet/one97/paytm/phoenix/api/H5Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "response", "vertical", "", SFMiYa.AUTOMATIC_INTERVAL, "", "shouldMapCacheToUser", "addOrUpdateAResponse", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;LFi/RFQ3AA8;Lnet/one97/paytm/phoenix/api/H5Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteVerticalCache", "(Ljava/lang/String;LFi/RFQ3AA8;Lnet/one97/paytm/phoenix/api/H5Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteACache", "handleEvent", "(Lnet/one97/paytm/phoenix/api/H5Event;LFi/RFQ3AA8;)Z", "ev", "Lnet/one97/paytm/phoenix/api/H5Event;", "commontools_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankResponseFromOrToCache extends AAnYcst {
    private H5Event ev;

    public BankResponseFromOrToCache() {
        super("bankUrlRequestCache");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object addOrUpdateAResponse(String str, String str2, String str3, String str4, Integer num, Boolean bool, RFQ3AA8 rfq3aa8, H5Event h5Event, Continuation<? super Unit> continuation) throws JSONException {
        RkdvoZ rkdvoZ;
        String userMobile;
        RFQ3AA8 rfq3aa9;
        H5Event h5Event2;
        Pair pair;
        RNKsLmd rNKsLmd;
        BankAppManagerDataProvider bankAppManagerDataProvider;
        if (continuation instanceof RkdvoZ) {
            rkdvoZ = (RkdvoZ) continuation;
            int i10 = rkdvoZ.f564e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rkdvoZ.f564e = i10 - Integer.MIN_VALUE;
            } else {
                rkdvoZ = new RkdvoZ(this, continuation);
            }
        } else {
            rkdvoZ = new RkdvoZ(this, continuation);
        }
        RkdvoZ rkdvoZ2 = rkdvoZ;
        Object objAddOrUpdateAResponseToCache = rkdvoZ2.f562c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rkdvoZ2.f564e;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objAddOrUpdateAResponseToCache);
            if (!Intrinsics.areEqual(bool, Boxing.boxBoolean(true)) || (rNKsLmd = RNKsLmd.aXYSYCVY) == null || (bankAppManagerDataProvider = rNKsLmd.eszJ2B0a) == null) {
                userMobile = null;
            } else {
                Activity activity = h5Event.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
                userMobile = bankAppManagerDataProvider.getUserMobile(activity);
            }
            String str5 = userMobile;
            if (Intrinsics.areEqual(bool, Boxing.boxBoolean(false)) || !(str5 == null || str5.length() == 0)) {
                BankCacheManager bankCacheManager = BankCacheManager.INSTANCE;
                Activity activity2 = h5Event.getActivity();
                Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type android.content.Context");
                rfq3aa9 = rfq3aa8;
                rkdvoZ2.f560a = rfq3aa9;
                h5Event2 = h5Event;
                rkdvoZ2.f561b = h5Event2;
                rkdvoZ2.f564e = 1;
                objAddOrUpdateAResponseToCache = bankCacheManager.addOrUpdateAResponseToCache(activity2, str, str2, str4, num, str3, str5, rkdvoZ2);
                if (objAddOrUpdateAResponseToCache == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                HicDZW hicDZW = HicDZW.eszJ2B0a;
                KpPYc30[] kpPYc30Arr = KpPYc30.f530a;
                HicDZW.aXYSYCVY(hicDZW, "failedToFetchUser", 13);
                pair = new Pair(Boxing.boxBoolean(false), "failedToFetchUser");
                rfq3aa9 = rfq3aa8;
                h5Event2 = h5Event;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isSuccess", ((Boolean) pair.getFirst()).booleanValue());
            jSONObject.put("msg", pair.getSecond());
            jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, pair.getSecond());
            rfq3aa9.zDWsfFRp(h5Event2, jSONObject);
            return Unit.INSTANCE;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        H5Event h5Event3 = rkdvoZ2.f561b;
        RFQ3AA8 rfq3aa10 = rkdvoZ2.f560a;
        ResultKt.throwOnFailure(objAddOrUpdateAResponseToCache);
        h5Event2 = h5Event3;
        rfq3aa9 = rfq3aa10;
        pair = (Pair) objAddOrUpdateAResponseToCache;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("isSuccess", ((Boolean) pair.getFirst()).booleanValue());
        jSONObject2.put("msg", pair.getSecond());
        jSONObject2.put(AddMoneyConstants.THIRD_PARTY_ERROR, pair.getSecond());
        rfq3aa9.zDWsfFRp(h5Event2, jSONObject2);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object addOrUpdateAResponse$default(BankResponseFromOrToCache bankResponseFromOrToCache, String str, String str2, String str3, String str4, Integer num, Boolean bool, RFQ3AA8 rfq3aa8, H5Event h5Event, Continuation continuation, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        if ((i10 & 16) != 0) {
            num = null;
        }
        if ((i10 & 32) != 0) {
            bool = Boolean.FALSE;
        }
        return bankResponseFromOrToCache.addOrUpdateAResponse(str, str2, str3, str4, num, bool, rfq3aa8, h5Event, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object deleteACache(String str, RFQ3AA8 rfq3aa8, H5Event h5Event, Continuation<? super Unit> continuation) throws JSONException {
        IMpOqqn iMpOqqn;
        if (continuation instanceof IMpOqqn) {
            iMpOqqn = (IMpOqqn) continuation;
            int i10 = iMpOqqn.f528e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iMpOqqn.f528e = i10 - Integer.MIN_VALUE;
            } else {
                iMpOqqn = new IMpOqqn(this, continuation);
            }
        } else {
            iMpOqqn = new IMpOqqn(this, continuation);
        }
        Object objDeleteACache = iMpOqqn.f526c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = iMpOqqn.f528e;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDeleteACache);
            BankCacheManager bankCacheManager = BankCacheManager.INSTANCE;
            iMpOqqn.f524a = rfq3aa8;
            iMpOqqn.f525b = h5Event;
            iMpOqqn.f528e = 1;
            objDeleteACache = bankCacheManager.deleteACache(str, iMpOqqn);
            if (objDeleteACache == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h5Event = iMpOqqn.f525b;
            rfq3aa8 = iMpOqqn.f524a;
            ResultKt.throwOnFailure(objDeleteACache);
        }
        boolean zBooleanValue = ((Boolean) objDeleteACache).booleanValue();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isSuccess", zBooleanValue);
        rfq3aa8.zDWsfFRp(h5Event, jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object deleteVerticalCache(String str, RFQ3AA8 rfq3aa8, H5Event h5Event, Continuation<? super Unit> continuation) throws JSONException {
        PGzD6265 pGzD6265;
        if (continuation instanceof PGzD6265) {
            pGzD6265 = (PGzD6265) continuation;
            int i10 = pGzD6265.f545e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                pGzD6265.f545e = i10 - Integer.MIN_VALUE;
            } else {
                pGzD6265 = new PGzD6265(this, continuation);
            }
        } else {
            pGzD6265 = new PGzD6265(this, continuation);
        }
        Object objDeleteVerticalCache = pGzD6265.f543c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = pGzD6265.f545e;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDeleteVerticalCache);
            BankCacheManager bankCacheManager = BankCacheManager.INSTANCE;
            pGzD6265.f541a = rfq3aa8;
            pGzD6265.f542b = h5Event;
            pGzD6265.f545e = 1;
            objDeleteVerticalCache = bankCacheManager.deleteVerticalCache(str, pGzD6265);
            if (objDeleteVerticalCache == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h5Event = pGzD6265.f542b;
            rfq3aa8 = pGzD6265.f541a;
            ResultKt.throwOnFailure(objDeleteVerticalCache);
        }
        boolean zBooleanValue = ((Boolean) objDeleteVerticalCache).booleanValue();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isSuccess", zBooleanValue);
        rfq3aa8.zDWsfFRp(h5Event, jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getAResponseFromCache(String str, String str2, RFQ3AA8 rfq3aa8, H5Event h5Event, Continuation<? super Unit> continuation) throws JSONException {
        AliKj1I aliKj1I;
        if (continuation instanceof AliKj1I) {
            aliKj1I = (AliKj1I) continuation;
            int i10 = aliKj1I.f489e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aliKj1I.f489e = i10 - Integer.MIN_VALUE;
            } else {
                aliKj1I = new AliKj1I(this, continuation);
            }
        } else {
            aliKj1I = new AliKj1I(this, continuation);
        }
        Object responseFromCache = aliKj1I.f487c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aliKj1I.f489e;
        if (i11 == 0) {
            ResultKt.throwOnFailure(responseFromCache);
            BankCacheManager bankCacheManager = BankCacheManager.INSTANCE;
            Activity activity = h5Event.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
            aliKj1I.f485a = rfq3aa8;
            aliKj1I.f486b = h5Event;
            aliKj1I.f489e = 1;
            responseFromCache = bankCacheManager.getResponseFromCache(activity, str, str2, aliKj1I);
            if (responseFromCache == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h5Event = aliKj1I.f486b;
            rfq3aa8 = aliKj1I.f485a;
            ResultKt.throwOnFailure(responseFromCache);
        }
        Pair pair = (Pair) responseFromCache;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isSuccess", pair.getSecond() != null);
        jSONObject.put("cacheStatus", pair.getFirst());
        jSONObject.put("response", pair.getSecond());
        rfq3aa8.zDWsfFRp(h5Event, jSONObject);
        return Unit.INSTANCE;
    }

    private final void handleAddResponseBridgeCall(H5Event event, RFQ3AA8 bridgeContext) throws JSONException {
        JSONObject params = event.getParams();
        String strOptString = params != null ? params.optString("url") : null;
        JSONObject params2 = event.getParams();
        String strOptString2 = params2 != null ? params2.optString("response") : null;
        JSONObject params3 = event.getParams();
        String strOptString3 = params3 != null ? params3.optString("vertical") : null;
        if (strOptString == null || strOptString.length() == 0 || strOptString2 == null || strOptString2.length() == 0 || strOptString3 == null || strOptString3.length() == 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isSuccess", false);
            jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, "Invalid url/response/vertical!");
            bridgeContext.zDWsfFRp(event, jSONObject);
            return;
        }
        JSONObject params4 = event.getParams();
        String strOptString4 = params4 != null ? params4.optString("cacheKey") : null;
        JSONObject params5 = event.getParams();
        boolean zOptBoolean = params5 != null ? params5.optBoolean("shouldMapCacheToUser") : false;
        JSONObject params6 = event.getParams();
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new GMtmhHQ(this, strOptString2, strOptString, strOptString3, strOptString4, params6 != null ? Integer.valueOf(params6.optInt(SFMiYa.AUTOMATIC_INTERVAL)) : null, zOptBoolean, bridgeContext, event, null), 3, null);
    }

    private final void handleDeletionBridgeCall(H5Event event, RFQ3AA8 bridgeContext) throws JSONException {
        JSONObject params = event.getParams();
        String str = null;
        String strOptString = params != null ? params.optString("url") : null;
        JSONObject params2 = event.getParams();
        String strOptString2 = params2 != null ? params2.optString("vertical") : null;
        JSONObject params3 = event.getParams();
        boolean zOptBoolean = params3 != null ? params3.optBoolean("isDeleteAll") : false;
        if (zOptBoolean && (strOptString2 == null || strOptString2.length() == 0)) {
            str = "In order to delete all cache, you need to pass vertical name.";
        } else if (strOptString == null || strOptString.length() == 0) {
            str = "url can't be null.";
        }
        if (str != null && str.length() != 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isSuccess", false);
            jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, str);
            bridgeContext.zDWsfFRp(event, jSONObject);
            return;
        }
        if (zOptBoolean && strOptString2 != null && strOptString2.length() != 0) {
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new EY5bX(this, strOptString2, bridgeContext, event, null), 3, null);
        } else {
            if (strOptString == null || strOptString.length() == 0) {
                return;
            }
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AfGFIA(this, strOptString, bridgeContext, event, null), 3, null);
        }
    }

    private final void handleGetResponseBridgeCall(H5Event event, RFQ3AA8 bridgeContext) throws JSONException {
        JSONObject params = event.getParams();
        String strOptString = params != null ? params.optString("url") : null;
        if (strOptString == null || strOptString.length() == 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isSuccess", false);
            jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, "Invalid url!");
            bridgeContext.zDWsfFRp(event, jSONObject);
            return;
        }
        JSONObject params2 = event.getParams();
        String strOptString2 = params2 != null ? params2.optString("cacheKey") : null;
        JSONObject params3 = event.getParams();
        if (params3 != null) {
            params3.optInt(SFMiYa.AUTOMATIC_INTERVAL);
        }
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new I1KGSb0S(this, strOptString, strOptString2, bridgeContext, event, null), 3, null);
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, RFQ3AA8 bridgeContext) throws JSONException {
        String strOptString;
        Intrinsics.checkNotNullParameter(event, LwAUqfUpxBRxY.hiL);
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidEvent(event, bridgeContext)) {
            return false;
        }
        this.ev = event;
        JSONObject params = event.getParams();
        if (params == null || (strOptString = params.optString("action")) == null) {
            strOptString = "";
        }
        int iHashCode = strOptString.hashCode();
        if (iHashCode != -1377048315) {
            if (iHashCode != -1115579127) {
                if (iHashCode == 287040933 && strOptString.equals("getResponseFromBankCache")) {
                    handleGetResponseBridgeCall(event, bridgeContext);
                    return true;
                }
            } else if (strOptString.equals("addResponseToBankCache")) {
                handleAddResponseBridgeCall(event, bridgeContext);
                return true;
            }
        } else if (strOptString.equals("deleteAResponseFromBankCache")) {
            handleDeletionBridgeCall(event, bridgeContext);
            return true;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isSuccess", false);
        jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, "action can't be empty!");
        bridgeContext.zDWsfFRp(event, jSONObject);
        return true;
    }
}
