package net.one97.paytm.vipcashback.helper;

import Jk.lHPv.dmEsJK;
import android.content.Context;
import android.text.TextUtils;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.ref.WeakReference;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.vipcashback.BlankData;
import net.one97.paytm.common.entity.vipcashback.CashbackPreferenceUtility;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.internal.ISFVerticalCacheDataManager;
import net.one97.storefront.client.internal.SFVerticalDataFormatter;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.SFVerticalDataModel;
import net.one97.storefront.modal.SFVerticalErrorModel;
import net.one97.storefront.modal.sfcommon.Accessibility;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class JourneyWidgetImpl {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JourneyWidgetImpl.this.aXYSYCVY(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements kotlinx.coroutines.flow.JQAVH {
        public final /* synthetic */ SFVerticalDataModel fdmP9GD;
        public final /* synthetic */ ArrayList gmzPK;
        public final /* synthetic */ Context vo5p9AUA;
        public final /* synthetic */ IVerticalCallbackListener xINpNt2d;
        public final /* synthetic */ SFJsonObject zYD7SXW6;

        public LNd998w(Context context, ArrayList arrayList, SFJsonObject sFJsonObject, IVerticalCallbackListener iVerticalCallbackListener, SFVerticalDataModel sFVerticalDataModel) {
            this.vo5p9AUA = context;
            this.gmzPK = arrayList;
            this.zYD7SXW6 = sFJsonObject;
            this.xINpNt2d = iVerticalCallbackListener;
            this.fdmP9GD = sFVerticalDataModel;
        }

        @Override // kotlinx.coroutines.flow.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Object emit(net.one97.paytm.vipcashback.helper.XbU7b xbU7b, Continuation continuation) {
            if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) {
                JourneyWidgetImpl.this.rtsRj("Offer tag Api -> success");
                JourneyWidgetImpl.this.yxejkub(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, (net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) xbU7b, true, this.xINpNt2d, this.fdmP9GD);
                CommonUtility.eszJ2B0a.nZaGFW(false);
            } else if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) {
                JourneyWidgetImpl.this.rtsRj("Offer tag api -> error");
                JourneyWidgetImpl.this.oyaOvpOs(this.xINpNt2d, this.fdmP9GD, new ArrayList());
                CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                commonUtility.nZaGFW(false);
                commonUtility.rjljd6i();
            } else if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) {
                JourneyWidgetImpl.this.rtsRj("Offer tag api -> No network error");
                JourneyWidgetImpl.this.oyaOvpOs(this.xINpNt2d, this.fdmP9GD, new ArrayList());
                CommonUtility commonUtility2 = CommonUtility.eszJ2B0a;
                commonUtility2.nZaGFW(false);
                commonUtility2.rjljd6i();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements ISFVerticalCacheDataManager {
        public final /* synthetic */ String njNibPNp;

        public N1vNRFSd(String str) {
            this.njNibPNp = str;
        }

        @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
        public Object getVerticalData(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return this.njNibPNp;
        }

        @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
        public SFCacheDataType getVerticalDataEnum(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return null;
        }

        @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
        public void removeData(List listOfKeys, Boolean bool) {
            Intrinsics.checkNotNullParameter(listOfKeys, "listOfKeys");
        }

        @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
        public void updateVerticalData(List listOfVerticalCacheData, Boolean bool) {
            Intrinsics.checkNotNullParameter(listOfVerticalCacheData, "listOfVerticalCacheData");
        }

        @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
        public void deleteAllVerticalCache(HashSet excludedKeys) {
            Intrinsics.checkNotNullParameter(excludedKeys, "excludedKeys");
        }

        @Override // net.one97.storefront.client.internal.ISFVerticalCacheDataManager
        public void deleteAllVerticalCache() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JourneyWidgetImpl.this.eLbhX59K(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class XbU7b extends FunctionReferenceImpl implements Function1 {
        public XbU7b(Object obj) {
            super(1, obj, Item.class, "setmName", "setmName(Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            ((Item) this.receiver).setmName(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object aXYSYCVY(IVerticalCallbackListener iVerticalCallbackListener, Context context, SFVerticalDataModel sFVerticalDataModel, Continuation continuation) {
        AAnYcst aAnYcst;
        JourneyWidgetImpl journeyWidgetImpl;
        IVerticalCallbackListener iVerticalCallbackListener2;
        String storefrontId;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        AAnYcst aAnYcst2 = aAnYcst;
        Object obj = aAnYcst2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                String strQ1ORKN = q1ORKN(sFVerticalDataModel);
                if (TextUtils.isEmpty(strQ1ORKN)) {
                    rtsRj("offer tag is empty " + strQ1ORKN);
                    uYRSwDm(iVerticalCallbackListener, new ArrayList());
                } else {
                    CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                    rtsRj("Journey Widget existing cache " + commonUtility.ceTXybVl().containsKey(strQ1ORKN));
                    if (rJCQt16(strQ1ORKN)) {
                        rtsRj("fetchDataFromServerOrCache -> returning data from Cache " + strQ1ORKN);
                        Object destinationItemList = sFVerticalDataModel.getDestinationItemList();
                        Intrinsics.checkNotNull(destinationItemList, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.Item>");
                        ArrayList arrayList = (ArrayList) destinationItemList;
                        SFJsonObject verticalProperties = sFVerticalDataModel.getVerticalProperties();
                        Object blankData = (p411nc.XbU7b) commonUtility.ceTXybVl().get(strQ1ORKN);
                        if (blankData == null) {
                            blankData = new BlankData();
                        }
                        yxejkub(context, arrayList, verticalProperties, new net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8(blankData), false, iVerticalCallbackListener, sFVerticalDataModel);
                    } else {
                        View originalView = sFVerticalDataModel.getOriginalView();
                        if (originalView == null || (storefrontId = originalView.getStorefrontId()) == null) {
                            storefrontId = "";
                        }
                        rtsRj("CommonUtility isOfferInProgress =  " + commonUtility.htsFy() + " storefrontId " + storefrontId + "}");
                        if (commonUtility.htsFy()) {
                            rtsRj("CommonUtility.isOfferApiInProgress is true before");
                            commonUtility.eLbhX59K(storefrontId, iVerticalCallbackListener);
                            rtsRj("CommonUtility.isOfferApiInProgress is true after");
                            return Unit.INSTANCE;
                        }
                        rtsRj("CommonUtility.isOfferApiInProgress is false");
                        commonUtility.nZaGFW(true);
                        rtsRj("fetchDataFromServerOrCache -> Calling offer tag api " + strQ1ORKN);
                        Object destinationItemList2 = sFVerticalDataModel.getDestinationItemList();
                        Intrinsics.checkNotNull(destinationItemList2, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.Item>");
                        SFJsonObject verticalProperties2 = sFVerticalDataModel.getVerticalProperties();
                        aAnYcst2.L$0 = this;
                        aAnYcst2.L$1 = iVerticalCallbackListener;
                        aAnYcst2.label = 1;
                        if (eLbhX59K(context, (ArrayList) destinationItemList2, verticalProperties2, iVerticalCallbackListener, sFVerticalDataModel, aAnYcst2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            } catch (Exception e10) {
                e = e10;
                journeyWidgetImpl = this;
                iVerticalCallbackListener2 = iVerticalCallbackListener;
                journeyWidgetImpl.rtsRj("exception called returning empty data " + e.getMessage());
                journeyWidgetImpl.uYRSwDm(iVerticalCallbackListener2, new ArrayList());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            IVerticalCallbackListener iVerticalCallbackListener3 = (IVerticalCallbackListener) aAnYcst2.L$1;
            journeyWidgetImpl = (JourneyWidgetImpl) aAnYcst2.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e11) {
                e = e11;
                iVerticalCallbackListener2 = iVerticalCallbackListener3;
                journeyWidgetImpl.rtsRj("exception called returning empty data " + e.getMessage());
                journeyWidgetImpl.uYRSwDm(iVerticalCallbackListener2, new ArrayList());
            }
        }
        return Unit.INSTANCE;
    }

    public final HashMap dUI84() {
        String strSMxPLer = C6.AAnYcst.sMxPLer(qLLw0g(), "cb_redcarpet_tags", "", false, 4, null);
        rtsRj("getH5ExpiracyMap = " + strSMxPLer);
        return (HashMap) new Gson().fromJson(strSMxPLer, new TypeToken<HashMap<String, String>>() { // from class: net.one97.paytm.vipcashback.helper.JourneyWidgetImpl$getH5ExpiracyMap$1
        }.getType());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a8, code lost:
    
        if (((kotlinx.coroutines.flow.HicDZW) r1).collect(r6, r2) == r3) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object eLbhX59K(android.content.Context r14, java.util.ArrayList r15, net.one97.storefront.modal.sfcommon.SFJsonObject r16, net.one97.storefront.listeners.IVerticalCallbackListener r17, net.one97.storefront.modal.SFVerticalDataModel r18, kotlin.coroutines.Continuation r19) {
        /*
            r13 = this;
            r0 = r16
            r1 = r19
            boolean r2 = r1 instanceof net.one97.paytm.vipcashback.helper.JourneyWidgetImpl.RFQ3AA8
            if (r2 == 0) goto L17
            r2 = r1
            net.one97.paytm.vipcashback.helper.JourneyWidgetImpl$RFQ3AA8 r2 = (net.one97.paytm.vipcashback.helper.JourneyWidgetImpl.RFQ3AA8) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            net.one97.paytm.vipcashback.helper.JourneyWidgetImpl$RFQ3AA8 r2 = new net.one97.paytm.vipcashback.helper.JourneyWidgetImpl$RFQ3AA8
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r2.label
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L5c
            if (r4 == r6) goto L39
            if (r4 != r5) goto L31
            kotlin.ResultKt.throwOnFailure(r1)
            goto Lab
        L31:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L39:
            java.lang.Object r14 = r2.L$5
            net.one97.storefront.modal.SFVerticalDataModel r14 = (net.one97.storefront.modal.SFVerticalDataModel) r14
            java.lang.Object r0 = r2.L$4
            net.one97.storefront.listeners.IVerticalCallbackListener r0 = (net.one97.storefront.listeners.IVerticalCallbackListener) r0
            java.lang.Object r4 = r2.L$3
            net.one97.storefront.modal.sfcommon.SFJsonObject r4 = (net.one97.storefront.modal.sfcommon.SFJsonObject) r4
            java.lang.Object r6 = r2.L$2
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            java.lang.Object r7 = r2.L$1
            android.content.Context r7 = (android.content.Context) r7
            java.lang.Object r8 = r2.L$0
            net.one97.paytm.vipcashback.helper.JourneyWidgetImpl r8 = (net.one97.paytm.vipcashback.helper.JourneyWidgetImpl) r8
            kotlin.ResultKt.throwOnFailure(r1)
            r9 = r8
            r8 = r7
            r7 = r9
            r12 = r14
            r11 = r0
            r10 = r4
            r9 = r6
            goto L8e
        L5c:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.String r1 = "offer_tag"
            java.lang.String r1 = r13.uTIfLNK0(r0, r1)
            net.one97.paytm.v2.repo.RFQ3AA8 r4 = new net.one97.paytm.v2.repo.RFQ3AA8
            net.one97.paytm.v2.repo.AAnYcst r7 = new net.one97.paytm.v2.repo.AAnYcst
            r7.<init>(r14)
            r4.<init>(r7)
            r2.L$0 = r13
            r2.L$1 = r14
            r2.L$2 = r15
            r2.L$3 = r0
            r8 = r17
            r2.L$4 = r8
            r9 = r18
            r2.L$5 = r9
            r2.label = r6
            java.lang.Object r1 = r4.aXYSYCVY(r1, r2)
            if (r1 != r3) goto L88
            goto Laa
        L88:
            r7 = r13
            r10 = r0
            r11 = r8
            r12 = r9
            r8 = r14
            r9 = r15
        L8e:
            kotlinx.coroutines.flow.HicDZW r1 = (kotlinx.coroutines.flow.HicDZW) r1
            net.one97.paytm.vipcashback.helper.JourneyWidgetImpl$LNd998w r6 = new net.one97.paytm.vipcashback.helper.JourneyWidgetImpl$LNd998w
            r6.<init>(r8, r9, r10, r11, r12)
            r14 = 0
            r2.L$0 = r14
            r2.L$1 = r14
            r2.L$2 = r14
            r2.L$3 = r14
            r2.L$4 = r14
            r2.L$5 = r14
            r2.label = r5
            java.lang.Object r14 = r1.collect(r6, r2)
            if (r14 != r3) goto Lab
        Laa:
            return r3
        Lab:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.vipcashback.helper.JourneyWidgetImpl.eLbhX59K(android.content.Context, java.util.ArrayList, net.one97.storefront.modal.sfcommon.SFJsonObject, net.one97.storefront.listeners.IVerticalCallbackListener, net.one97.storefront.modal.SFVerticalDataModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String ivfTYNl(String expiryDateInString, String requiredFormat) {
        Intrinsics.checkNotNullParameter(expiryDateInString, "expiryDateInString");
        Intrinsics.checkNotNullParameter(requiredFormat, "requiredFormat");
        try {
            Locale locale = Locale.ENGLISH;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", locale);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(p497q7.SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT));
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(requiredFormat, locale);
            Date date = simpleDateFormat.parse(expiryDateInString);
            simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("GMT"));
            if (date != null) {
                String str = simpleDateFormat2.format(date);
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
            rtsRj("getExpiryDateForSF  expiryDateInString = " + expiryDateInString + " and requiredFormat = " + requiredFormat);
            return "";
        } catch (Exception e10) {
            net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a("JourneyWidgetDelegate", "getExpiryDateForSF: failed to format timestamp", e10);
            return "";
        }
    }

    public final void jAM6dcNA(String str) {
        rtsRj("isUpdateH5LocallyActivatedCampaignStatus = " + str);
        CashbackPreferenceUtility.Companion companion = CashbackPreferenceUtility.INSTANCE;
        Context applicationContext = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C6.AAnYcst homeLaunchPreference = companion.getHomeLaunchPreference(applicationContext);
        HashMap mapOZ7qYn = oZ7qYn();
        if (mapOZ7qYn != null) {
            mapOZ7qYn.put(str, Boolean.FALSE);
        }
        homeLaunchPreference.wtGiK9b("cb_redcarpet_activate_tags", new Gson().toJson(mapOZ7qYn), false);
        HashMap mapDUI84 = dUI84();
        if (mapDUI84 != null) {
            mapDUI84.put(str, 0L);
        }
        homeLaunchPreference.wtGiK9b("cb_redcarpet_tags", new Gson().toJson(mapDUI84), false);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    public final boolean mTWLV(String offerTag) {
        boolean z10;
        Intrinsics.checkNotNullParameter(offerTag, "offerTag");
        HashMap mapOZ7qYn = oZ7qYn();
        if (mapOZ7qYn != null) {
            if (mapOZ7qYn.containsKey(offerTag)) {
                z10 = CommonUtility.eszJ2B0a.zlPyDfl(mapOZ7qYn != null ? mapOZ7qYn.get(offerTag) : null);
            }
        }
        rtsRj("isH5LocallyActivatedCampaign = " + z10 + ", " + offerTag);
        return z10;
    }

    public final void n84TFkA9(String str) {
        Context applicationContext;
        HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
        if (hicDZWELbhX59K != null && (applicationContext = hicDZWELbhX59K.getApplicationContext()) != null) {
            C6.AAnYcst homeLaunchPreference = CashbackPreferenceUtility.INSTANCE.getHomeLaunchPreference(applicationContext);
            String strSMxPLer = C6.AAnYcst.sMxPLer(homeLaunchPreference, "cb_redcarpet_tags", "", false, 4, null);
            HashMap map = (HashMap) new Gson().fromJson(strSMxPLer, new TypeToken<HashMap<String, Object>>() { // from class: net.one97.paytm.vipcashback.helper.JourneyWidgetImpl$resetExpiryTime$1$h5PrefMap$1
            }.getType());
            if (strSMxPLer == null) {
                strSMxPLer = "";
            }
            if (strSMxPLer.length() > 0 && map != null && map.containsKey(str)) {
                map.put(str, 0L);
                homeLaunchPreference.wtGiK9b("cb_redcarpet_tags", new Gson().toJson(map), false);
            }
        }
        rtsRj("resetting expiry time " + str);
    }

    public final HashMap oZ7qYn() {
        CashbackPreferenceUtility.Companion companion = CashbackPreferenceUtility.INSTANCE;
        Context applicationContext = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        String strSMxPLer = C6.AAnYcst.sMxPLer(companion.getHomeLaunchPreference(applicationContext), "cb_redcarpet_activate_tags", "", false, 4, null);
        rtsRj("H5 locally activated map = " + strSMxPLer);
        return (HashMap) new Gson().fromJson(strSMxPLer, new TypeToken<HashMap<String, String>>() { // from class: net.one97.paytm.vipcashback.helper.JourneyWidgetImpl$getH5LocallyActivatedMap$1
        }.getType());
    }

    public final String osx7Pl0E(Context context) {
        String strAx4dV = p497q7.Lx1jI.ax4dV(context);
        rtsRj("User original name " + strAx4dV);
        if (strAx4dV != null && !StringsKt.isBlank(strAx4dV)) {
            try {
                String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) strAx4dV, new String[]{" "}, false, 0, 6, (Object) null));
                if (str != null) {
                    Locale locale = Locale.ROOT;
                    String lowerCase = str.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (lowerCase != null) {
                        if (StringsKt.toDoubleOrNull(lowerCase) != null) {
                            lowerCase = null;
                        }
                        if (lowerCase != null) {
                            if (lowerCase.length() > 0) {
                                StringBuilder sb2 = new StringBuilder();
                                String strValueOf = String.valueOf(lowerCase.charAt(0));
                                Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                                String upperCase = strValueOf.toUpperCase(locale);
                                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                sb2.append((Object) upperCase);
                                String strSubstring = lowerCase.substring(1);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                sb2.append(strSubstring);
                                lowerCase = sb2.toString();
                            }
                            if (lowerCase != null && lowerCase.length() > 0) {
                                return lowerCase;
                            }
                        }
                    }
                }
                return null;
            } catch (Exception e10) {
                net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a("JourneyWidgetDelegate", "getFirstNameOfUser: failed to parse name", e10);
            }
        }
        return null;
    }

    public final void oyaOvpOs(IVerticalCallbackListener iVerticalCallbackListener, SFVerticalDataModel sfVerticalDataModel, List list) {
        String storefrontId;
        IVerticalCallbackListener iVerticalCallbackListener2;
        Intrinsics.checkNotNullParameter(sfVerticalDataModel, "sfVerticalDataModel");
        Intrinsics.checkNotNullParameter(list, "list");
        uYRSwDm(iVerticalCallbackListener, list);
        View originalView = sfVerticalDataModel.getOriginalView();
        if (originalView == null || (storefrontId = originalView.getStorefrontId()) == null) {
            return;
        }
        HashMap mapD3penA = CommonUtility.eszJ2B0a.d3penA();
        WeakReference weakReference = (WeakReference) mapD3penA.get(storefrontId);
        if (weakReference == null || (iVerticalCallbackListener2 = (IVerticalCallbackListener) weakReference.get()) == null) {
            return;
        }
        uYRSwDm(iVerticalCallbackListener2, list);
    }

    public final String q1ORKN(SFVerticalDataModel sfVerticalDataModel) {
        Intrinsics.checkNotNullParameter(sfVerticalDataModel, "sfVerticalDataModel");
        String string = sfVerticalDataModel.getVerticalProperties().getString("offer_tag");
        return string == null ? "" : string;
    }

    public final C6.AAnYcst qLLw0g() {
        CashbackPreferenceUtility.Companion companion = CashbackPreferenceUtility.INSTANCE;
        Context applicationContext = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return companion.getHomeLaunchPreference(applicationContext);
    }

    public final boolean rJCQt16(String offerTag) {
        Intrinsics.checkNotNullParameter(offerTag, "offerTag");
        p497q7.ZQB7k zQB7k = p497q7.ZQB7k.eszJ2B0a;
        long jIvfTYNl = zQB7k.ivfTYNl();
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        Object orDefault = commonUtility.c1pvtY().getOrDefault(offerTag, Long.valueOf(zQB7k.ivfTYNl()));
        Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
        long jLongValue = jIvfTYNl - ((Number) orDefault).longValue();
        Tp.N1vNRFSd n1vNRFSd = Tp.N1vNRFSd.eszJ2B0a;
        boolean z10 = jLongValue < n1vNRFSd.rxiMtKDl();
        rtsRj("is Cache local time valid = " + z10 + " === " + n1vNRFSd.rxiMtKDl());
        if (commonUtility.ceTXybVl().containsKey(offerTag)) {
            long jIvfTYNl2 = zQB7k.ivfTYNl();
            Object orDefault2 = commonUtility.c1pvtY().getOrDefault(offerTag, Long.valueOf(zQB7k.ivfTYNl()));
            Intrinsics.checkNotNullExpressionValue(orDefault2, "getOrDefault(...)");
            if (jIvfTYNl2 - ((Number) orDefault2).longValue() < n1vNRFSd.rxiMtKDl()) {
                return true;
            }
        }
        return false;
    }

    public final String rjljd6i(String redemptionType, SFJsonObject verticalProperties, boolean z10) {
        Intrinsics.checkNotNullParameter(redemptionType, "redemptionType");
        Intrinsics.checkNotNullParameter(verticalProperties, "verticalProperties");
        if (StringsKt.equals(redemptionType, "coins", true)) {
            return uTIfLNK0(verticalProperties, z10 ? "coin_image_active" : "coin_image_inactive");
        }
        if (StringsKt.equals(redemptionType, "goldcoins", true)) {
            return uTIfLNK0(verticalProperties, z10 ? "gold_image_active" : "gold_image_inactive");
        }
        if (StringsKt.equals(redemptionType, "random_bonus", true)) {
            return uTIfLNK0(verticalProperties, z10 ? "random_image_active" : "random_image_inactive");
        }
        if (CommonMethods.eszJ2B0a.rCZ0V(redemptionType)) {
            return uTIfLNK0(verticalProperties, z10 ? "cb_image_active" : "cb_image_inactive");
        }
        return uTIfLNK0(verticalProperties, z10 ? "deal_image_active" : "deal_image_inactive");
    }

    public final String uTIfLNK0(SFJsonObject sFJsonObject, String str) {
        String string = sFJsonObject.getString(str);
        return string == null ? "" : string;
    }

    public final void uYRSwDm(IVerticalCallbackListener iVerticalCallbackListener, List list) {
        rtsRj("Returning data to sf " + new Gson().toJson(list) + " ");
        if (!list.isEmpty()) {
            if (iVerticalCallbackListener != null) {
                iVerticalCallbackListener.onSuccess(list);
            }
        } else {
            rtsRj("sending sf empty data ");
            if (iVerticalCallbackListener != null) {
                iVerticalCallbackListener.onError(new SFVerticalErrorModel("iVerticalCallBackOnInvocationThread: no journey widget items to display", null, null, null, 14, null));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:241:0x050b A[Catch: Error -> 0x04fd, TryCatch #3 {Error -> 0x04fd, blocks: (B:231:0x04e8, B:233:0x04ee, B:235:0x04f4, B:239:0x0500, B:241:0x050b, B:243:0x0511, B:245:0x0517, B:248:0x051f), top: B:353:0x04e8 }] */
    /* JADX WARN: Code duplicated, block: B:247:0x051d  */
    /* JADX WARN: Code duplicated, block: B:295:0x05fc A[Catch: Error -> 0x05f8, TryCatch #4 {Error -> 0x05f8, blocks: (B:291:0x05ea, B:295:0x05fc, B:298:0x0604), top: B:355:0x05ea }] */
    /* JADX WARN: Code duplicated, block: B:297:0x0602  */
    public final void yxejkub(Context context, ArrayList sfItems, SFJsonObject verticalProperties, net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8 cashbackResource, boolean z10, IVerticalCallbackListener iVerticalCallbackListener, SFVerticalDataModel sfVerticalDataModel) {
        ArrayList<p411nc.MY3jR> newOffers;
        String offerKeyword;
        ArrayList<p411nc.Jg4Z0Io9> myOffers;
        p411nc.Jg4Z0Io9 jg4Z0Io9;
        p411nc.MY3jR campaign;
        p411nc.NUIvmoc info;
        String offerKeyword2;
        p411nc.MY3jR campaign2;
        String offerTextOverride;
        p411nc.MY3jR campaign3;
        String redemptionType;
        ArrayList<p411nc.RFQ3AA8> transactions;
        p411nc.RFQ3AA8 rfq3aa8;
        p411nc.Lx1jI stages;
        ArrayList<p411nc.U080F> gratification;
        p411nc.U080F u080f;
        Object objValueOf;
        ArrayList<p411nc.RFQ3AA8> transactions2;
        String txn_id;
        String redemptionType2;
        p411nc.MY3jR campaign4;
        ArrayList<p411nc.RFQ3AA8> transactions3;
        p411nc.RFQ3AA8 rfq3aa9;
        p411nc.Lx1jI stages2;
        ArrayList<p411nc.U080F> gratification2;
        p411nc.U080F u080f2;
        p411nc.MY3jR campaign5;
        String shortDescription;
        p411nc.MY3jR campaign6;
        String newOffersImageUrl;
        p411nc.MY3jR campaign7;
        String deeplinkUrl;
        p411nc.MY3jR campaign8;
        String progressScreenCta;
        Context applicationContext;
        String offerKeyword3;
        p411nc.MY3jR campaign9;
        ArrayList<p411nc.RFQ3AA8> transactions4;
        p411nc.RFQ3AA8 rfq3aa10;
        ArrayList<p411nc.RFQ3AA8> transactions5;
        String status;
        ArrayList<p411nc.RFQ3AA8> transactions6;
        p411nc.RFQ3AA8 rfq3aa11;
        p411nc.Lx1jI stages3;
        ArrayList<p411nc.U080F> gratification3;
        p411nc.U080F u080f3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sfItems, "sfItems");
        Intrinsics.checkNotNullParameter(verticalProperties, "verticalProperties");
        Intrinsics.checkNotNullParameter(cashbackResource, "cashbackResource");
        Intrinsics.checkNotNullParameter(sfVerticalDataModel, "sfVerticalDataModel");
        rtsRj("internalLogicToMakeSFItem function triggered with isApiCall = " + z10);
        if (!(cashbackResource.eszJ2B0a() instanceof p411nc.XbU7b)) {
            rtsRj("internalLogicToMakeSFItem -> Api return 200 but CashbackBaseTagOfferListModel Object is null or empty");
            oyaOvpOs(iVerticalCallbackListener, sfVerticalDataModel, new ArrayList());
            Unit unit = Unit.INSTANCE;
            return;
        }
        String strUTIfLNK0 = uTIfLNK0(verticalProperties, "offer_tag");
        if (z10) {
            CommonUtility.eszJ2B0a.c1pvtY().put(strUTIfLNK0, Long.valueOf(p497q7.ZQB7k.eszJ2B0a.ivfTYNl()));
        }
        ArrayList arrayList = new ArrayList();
        p411nc.Bv3FS data = ((p411nc.XbU7b) cashbackResource.eszJ2B0a()).getData();
        ArrayList<p411nc.Jg4Z0Io9> myOffers2 = data != null ? data.getMyOffers() : null;
        if (myOffers2 == null || myOffers2.isEmpty()) {
            p411nc.Bv3FS data2 = ((p411nc.XbU7b) cashbackResource.eszJ2B0a()).getData();
            ArrayList<p411nc.MY3jR> newOffers2 = data2 != null ? data2.getNewOffers() : null;
            if (newOffers2 == null || newOffers2.isEmpty()) {
                CommonUtility.eszJ2B0a.aXYSYCVY(strUTIfLNK0, (p411nc.XbU7b) cashbackResource.eszJ2B0a());
                oyaOvpOs(iVerticalCallbackListener, sfVerticalDataModel, arrayList);
                rtsRj("internalLogicToMakeSFItem -> No offers available for corresponding tag " + strUTIfLNK0);
                Unit unit2 = Unit.INSTANCE;
                return;
            }
        }
        p411nc.Bv3FS data3 = ((p411nc.XbU7b) cashbackResource.eszJ2B0a()).getData();
        ArrayList<p411nc.Jg4Z0Io9> myOffers3 = data3 != null ? data3.getMyOffers() : null;
        int i10 = 0;
        if (myOffers3 == null || myOffers3.isEmpty()) {
            p411nc.Bv3FS data4 = ((p411nc.XbU7b) cashbackResource.eszJ2B0a()).getData();
            ArrayList<p411nc.MY3jR> newOffers3 = data4 != null ? data4.getNewOffers() : null;
            p411nc.MY3jR mY3jR = newOffers3 != null ? (p411nc.MY3jR) CollectionsKt.getOrNull(newOffers3, 0) : null;
            if (newOffers3 == null || newOffers3.isEmpty() || mY3jR == null || !mY3jR.isOptedIn()) {
                rtsRj("internalLogicToMakeSFItem -> Case execute when not campaign is activated " + strUTIfLNK0);
                Iterator it2 = sfItems.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    Object next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    Item item = (Item) next;
                    if (Intrinsics.areEqual("inactive", item.getTag())) {
                        item.setUrlType(uTIfLNK0(verticalProperties, "url_type"));
                        String strOsx7Pl0E = osx7Pl0E(context);
                        rtsRj("User first name " + strOsx7Pl0E);
                        SFVerticalDataFormatter.INSTANCE.formatField(new N1vNRFSd(strOsx7Pl0E), item.getmName(), new XbU7b(item));
                        try {
                            p411nc.Bv3FS data5 = ((p411nc.XbU7b) cashbackResource.eszJ2B0a()).getData();
                            if (data5 != null && (newOffers = data5.getNewOffers()) != null) {
                                try {
                                    p411nc.MY3jR mY3jR2 = (p411nc.MY3jR) CollectionsKt.getOrNull(newOffers, 0);
                                    if (mY3jR2 != null) {
                                        item.setmSource(String.valueOf(mY3jR2.getId()));
                                        Unit unit3 = Unit.INSTANCE;
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                    net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a("JourneyWidgetDelegate", "formatDateTime: failed to convert timestamp", e);
                                }
                            }
                            CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                            HashMap mapDUI84 = dUI84();
                            long jOFBLnx7 = commonUtility.oFBLnx7(mapDUI84 != null ? mapDUI84.get(strUTIfLNK0) : null);
                            if (jOFBLnx7 != 0) {
                                item.setmExpiryDate(CommonMethods.eszJ2B0a.sMxPLer(jOFBLnx7, "EEE, dd MMM yyyy HH:mm:ss 'GMT'"));
                            }
                        } catch (Exception e11) {
                            e = e11;
                        }
                        arrayList.add(item);
                        CommonUtility.eszJ2B0a.aXYSYCVY(strUTIfLNK0, (p411nc.XbU7b) cashbackResource.eszJ2B0a());
                        oyaOvpOs(iVerticalCallbackListener, sfVerticalDataModel, arrayList);
                    }
                }
            } else {
                rtsRj("internalLogicToMakeSFItem -> Case execute when campaign opted_in is true " + strUTIfLNK0);
                n84TFkA9(strUTIfLNK0);
                Iterator it3 = sfItems.iterator();
                Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                Item item2 = null;
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                    Item item3 = (Item) next2;
                    it3 = it3;
                    if (Intrinsics.areEqual("activated", item3.getTag())) {
                        item2 = item3;
                    }
                }
                if (item2 != null) {
                    String offerTextOverride2 = mY3jR.getOfferTextOverride();
                    if (offerTextOverride2 == null) {
                        offerTextOverride2 = "";
                    }
                    item2.setmName(offerTextOverride2);
                    Unit unit4 = Unit.INSTANCE;
                }
                if (item2 != null) {
                    try {
                        item2.setmSource(String.valueOf(mY3jR.getId()));
                        Unit unit5 = Unit.INSTANCE;
                        if (item2 != null) {
                            offerKeyword = mY3jR.getOfferKeyword();
                            if (offerKeyword == null) {
                                offerKeyword = "";
                            }
                            item2.setItemSubtitle(offerKeyword);
                            Unit unit6 = Unit.INSTANCE;
                        }
                    } catch (Error e12) {
                        net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a("JourneyWidgetDelegate", "setActivatedItemSubtitle: failed to set subtitle", e12);
                    }
                } else if (item2 != null) {
                    offerKeyword = mY3jR.getOfferKeyword();
                    if (offerKeyword == null) {
                        offerKeyword = "";
                    }
                    item2.setItemSubtitle(offerKeyword);
                    Unit unit7 = Unit.INSTANCE;
                }
                if (item2 != null) {
                    String validUpto = mY3jR.getValidUpto();
                    if (validUpto == null) {
                        validUpto = "";
                    }
                    item2.setmExpiryDate(ivfTYNl(validUpto, "EEE, dd MMM yyyy HH:mm:ss 'GMT'"));
                    Unit unit8 = Unit.INSTANCE;
                }
                if (item2 != null) {
                    item2.setUrlType(uTIfLNK0(verticalProperties, "url_type"));
                    Unit unit9 = Unit.INSTANCE;
                }
                rtsRj("internalLogicToMakeSFItem -> Campaign opted_in activated item return");
                if (item2 == null) {
                    item2 = new Item();
                }
                arrayList.add(item2);
                CommonUtility.eszJ2B0a.aXYSYCVY(strUTIfLNK0, (p411nc.XbU7b) cashbackResource.eszJ2B0a());
                oyaOvpOs(iVerticalCallbackListener, sfVerticalDataModel, arrayList);
            }
            Unit unit10 = Unit.INSTANCE;
            return;
        }
        n84TFkA9(strUTIfLNK0);
        p411nc.Bv3FS data6 = ((p411nc.XbU7b) cashbackResource.eszJ2B0a()).getData();
        if (data6 == null || (myOffers = data6.getMyOffers()) == null || (jg4Z0Io9 = (p411nc.Jg4Z0Io9) CollectionsKt.getOrNull(myOffers, 0)) == null) {
            return;
        }
        p411nc.NUIvmoc info2 = jg4Z0Io9.getInfo();
        ArrayList<p411nc.RFQ3AA8> transactions7 = info2 != null ? info2.getTransactions() : null;
        if (transactions7 == null || transactions7.isEmpty() || jg4Z0Io9.getSuccessTxnCount() == 0) {
            rtsRj("internalLogicToMakeSFItem -> Case execute when campaign is activated with zero transaction " + strUTIfLNK0);
            Iterator it4 = sfItems.iterator();
            Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
            Item item4 = null;
            while (it4.hasNext()) {
                Object next3 = it4.next();
                Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                Item item5 = (Item) next3;
                if (Intrinsics.areEqual("activated", item5.getTag())) {
                    item4 = item5;
                }
            }
            if (item4 != null) {
                p411nc.NUIvmoc info3 = jg4Z0Io9.getInfo();
                if (info3 == null || (campaign3 = info3.getCampaign()) == null || (offerTextOverride = campaign3.getOfferTextOverride()) == null) {
                    offerTextOverride = "";
                }
                item4.setmName(offerTextOverride);
                Unit unit11 = Unit.INSTANCE;
            }
            if (item4 != null) {
                try {
                    p411nc.NUIvmoc info4 = jg4Z0Io9.getInfo();
                    item4.setmSource(String.valueOf((info4 == null || (campaign = info4.getCampaign()) == null) ? null : Integer.valueOf(campaign.getId())));
                    Unit unit12 = Unit.INSTANCE;
                    if (item4 != null) {
                        info = jg4Z0Io9.getInfo();
                        if (info != null || (campaign2 = info.getCampaign()) == null || (offerKeyword2 = campaign2.getOfferKeyword()) == null) {
                            offerKeyword2 = "";
                        }
                        item4.setItemSubtitle(offerKeyword2);
                        Unit unit13 = Unit.INSTANCE;
                    }
                } catch (Error e13) {
                    net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a("JourneyWidgetDelegate", "setActivatedItemSubtitle: failed to set subtitle", e13);
                }
            } else if (item4 != null) {
                info = jg4Z0Io9.getInfo();
                if (info != null) {
                    offerKeyword2 = "";
                } else {
                    offerKeyword2 = "";
                }
                item4.setItemSubtitle(offerKeyword2);
                Unit unit14 = Unit.INSTANCE;
            }
            if (item4 != null) {
                String gameExpiry = jg4Z0Io9.getGameExpiry();
                if (gameExpiry == null) {
                    gameExpiry = "";
                }
                item4.setmExpiryDate(ivfTYNl(gameExpiry, "EEE, dd MMM yyyy HH:mm:ss 'GMT'"));
                Unit unit15 = Unit.INSTANCE;
            }
            if (item4 != null) {
                item4.setUrlType(uTIfLNK0(verticalProperties, "url_type"));
                Unit unit16 = Unit.INSTANCE;
            }
            rtsRj("internalLogicToMakeSFItem -> Campaign activated with zero transaction item return");
            if (item4 == null) {
                item4 = new Item();
            }
            arrayList.add(item4);
            CommonUtility.eszJ2B0a.aXYSYCVY(strUTIfLNK0, (p411nc.XbU7b) cashbackResource.eszJ2B0a());
            oyaOvpOs(iVerticalCallbackListener, sfVerticalDataModel, arrayList);
        } else {
            rtsRj("internalLogicToMakeSFItem -> Case execute when campaign is activated with more then one transaction " + strUTIfLNK0);
            if (jg4Z0Io9.getSuccessTxnCount() != jg4Z0Io9.getTotalTxnCount()) {
                int i11 = 0;
                int i12 = 0;
                for (int successTxnCount = jg4Z0Io9.getSuccessTxnCount(); i11 < successTxnCount; successTxnCount = successTxnCount) {
                    Item item6 = new Item();
                    p411nc.NUIvmoc info5 = jg4Z0Io9.getInfo();
                    p411nc.AXWzg4r scratchCardInfo = (info5 == null || (transactions6 = info5.getTransactions()) == null || (rfq3aa11 = (p411nc.RFQ3AA8) CollectionsKt.getOrNull(transactions6, i11)) == null || (stages3 = rfq3aa11.getStages()) == null || (gratification3 = stages3.getGratification()) == null || (u080f3 = (p411nc.U080F) CollectionsKt.getOrNull(gratification3, i10)) == null) ? null : u080f3.getScratchCardInfo();
                    if (scratchCardInfo == null || (status = scratchCardInfo.getStatus()) == null) {
                        item6.setmImageUrl(uTIfLNK0(verticalProperties, "done_img"));
                        Unit unit17 = Unit.INSTANCE;
                    } else {
                        if (TextUtils.isEmpty(status) || !"UNSCRATCHED".equals(status)) {
                            item6.setmImageUrl(uTIfLNK0(verticalProperties, "done_img"));
                        } else {
                            item6.setmImageUrl(uTIfLNK0(verticalProperties, "sc_image"));
                        }
                        Unit unit18 = Unit.INSTANCE;
                    }
                    item6.setmId(String.valueOf(i12));
                    item6.setUrlType(uTIfLNK0(verticalProperties, "url_type"));
                    arrayList.add(item6);
                    i11++;
                    i12++;
                    i10 = 0;
                }
                int successTxnCount2 = jg4Z0Io9.getSuccessTxnCount();
                p411nc.NUIvmoc info6 = jg4Z0Io9.getInfo();
                int size = (info6 == null || (transactions5 = info6.getTransactions()) == null) ? 0 : transactions5.size();
                String str = YXAkFhvmrjl.lRUZxALvsnuLPIC;
                if (successTxnCount2 < size) {
                    Item item7 = new Item();
                    p411nc.NUIvmoc info7 = jg4Z0Io9.getInfo();
                    if (info7 == null || (transactions4 = info7.getTransactions()) == null || (rfq3aa10 = transactions4.get(successTxnCount2 - 1)) == null || (txn_id = rfq3aa10.getTxn_id()) == null) {
                        txn_id = "";
                    }
                    item7.setmId(String.valueOf(txn_id.hashCode()));
                    item7.setTag("current");
                    item7.getCustomProperties().put("isHaptic", Boolean.valueOf(zDWsfFRp(verticalProperties, "isHaptic")));
                    try {
                        p411nc.NUIvmoc info8 = jg4Z0Io9.getInfo();
                        if (info8 == null || (campaign9 = info8.getCampaign()) == null || (offerKeyword3 = campaign9.getOfferKeyword()) == null) {
                            offerKeyword3 = "";
                        }
                        item7.setItemSubtitle(offerKeyword3);
                        Unit unit19 = Unit.INSTANCE;
                    } catch (Error e14) {
                        net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a("JourneyWidgetDelegate", dmEsJK.UeiblXDmyPPGm, e14);
                    }
                    Accessibility accessibility = new Accessibility();
                    HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
                    if (hicDZWELbhX59K == null || (applicationContext = hicDZWELbhX59K.getApplicationContext()) == null) {
                        accessibility.setAccessibilityLabel("%d out of %d steps completed");
                        Unit unit20 = Unit.INSTANCE;
                    } else {
                        accessibility.setAccessibilityLabel(applicationContext.getString(Mp.HicDZW.red_carpet_accessibility_current_item));
                        Unit unit21 = Unit.INSTANCE;
                    }
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String accessibilityLabel = accessibility.getAccessibilityLabel();
                    Intrinsics.checkNotNullExpressionValue(accessibilityLabel, "getAccessibilityLabel(...)");
                    String str2 = String.format(accessibilityLabel, Arrays.copyOf(new Object[]{Integer.valueOf(jg4Z0Io9.getSuccessTxnCount()), Integer.valueOf(jg4Z0Io9.getTotalTxnCount())}, 2));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    accessibility.setAccessibilityLabel(str2);
                    item7.setAccessibility(accessibility);
                    String gameExpiry2 = jg4Z0Io9.getGameExpiry();
                    if (gameExpiry2 == null) {
                        gameExpiry2 = "";
                    }
                    item7.setmExpiryDate(ivfTYNl(gameExpiry2, "EEE, dd MMM yyyy HH:mm:ss 'GMT'"));
                    Item.LayoutData layoutData = new Item.LayoutData();
                    layoutData.setBgColor(uTIfLNK0(verticalProperties, "view_bg_color"));
                    layoutData.setBorderColor(uTIfLNK0(verticalProperties, "view_outline_color"));
                    p411nc.NUIvmoc info9 = jg4Z0Io9.getInfo();
                    String str3 = (info9 == null || (campaign8 = info9.getCampaign()) == null || (progressScreenCta = campaign8.getProgressScreenCta()) == null) ? "" : progressScreenCta;
                    p411nc.NUIvmoc info10 = jg4Z0Io9.getInfo();
                    String str4 = (info10 == null || (campaign7 = info10.getCampaign()) == null || (deeplinkUrl = campaign7.getDeeplinkUrl()) == null) ? "" : deeplinkUrl;
                    String strUTIfLNK1 = uTIfLNK0(verticalProperties, "url_type");
                    String strUTIfLNK2 = uTIfLNK0(verticalProperties, "cta_bg_color");
                    String strUTIfLNK3 = uTIfLNK0(verticalProperties, "label_text_color");
                    p411nc.NUIvmoc info11 = jg4Z0Io9.getInfo();
                    String str5 = (info11 == null || (campaign6 = info11.getCampaign()) == null || (newOffersImageUrl = campaign6.getNewOffersImageUrl()) == null) ? "" : newOffersImageUrl;
                    p411nc.NUIvmoc info12 = jg4Z0Io9.getInfo();
                    ItemCTA itemCTA = new ItemCTA(str3, str4, strUTIfLNK1, "", strUTIfLNK2, "", "", "", "", "", strUTIfLNK3, str5, (info12 == null || (campaign5 = info12.getCampaign()) == null || (shortDescription = campaign5.getShortDescription()) == null) ? "" : shortDescription, "", "");
                    item7.setLayout(layoutData);
                    item7.setCta(itemCTA);
                    item7.getCustomProperties().put(p497q7.SFMiYa.DATE_FORMAT, uTIfLNK0(verticalProperties, p497q7.SFMiYa.DATE_FORMAT));
                    item7.setUrlType(uTIfLNK0(verticalProperties, "url_type"));
                    p411nc.NUIvmoc info13 = jg4Z0Io9.getInfo();
                    if (info13 == null || (transactions3 = info13.getTransactions()) == null || (rfq3aa9 = (p411nc.RFQ3AA8) CollectionsKt.getOrNull(transactions3, successTxnCount2)) == null || (stages2 = rfq3aa9.getStages()) == null || (gratification2 = stages2.getGratification()) == null || (u080f2 = (p411nc.U080F) CollectionsKt.getOrNull(gratification2, 0)) == null || (redemptionType2 = u080f2.getRedemptionType()) == null) {
                        redemptionType2 = "";
                    }
                    String upperCase = redemptionType2.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, str);
                    item7.setmImageUrl(rjljd6i(upperCase, verticalProperties, true));
                    p411nc.NUIvmoc info14 = jg4Z0Io9.getInfo();
                    item7.setmSource(String.valueOf((info14 == null || (campaign4 = info14.getCampaign()) == null) ? null : Integer.valueOf(campaign4.getId())));
                    arrayList.add(item7);
                    successTxnCount2++;
                }
                p411nc.NUIvmoc info15 = jg4Z0Io9.getInfo();
                int size2 = (info15 == null || (transactions2 = info15.getTransactions()) == null) ? 0 : transactions2.size();
                int i13 = i12;
                for (int i14 = successTxnCount2; i14 < size2; i14++) {
                    Item item8 = new Item();
                    if (i14 == successTxnCount2) {
                        try {
                            String str6 = ((Item) arrayList.get(i14 - 1)).getmId();
                            Intrinsics.checkNotNullExpressionValue(str6, "getmId(...)");
                            objValueOf = Integer.valueOf(Integer.parseInt(str6) + 1);
                        } catch (Exception e15) {
                            net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a("JourneyWidgetDelegate", "item ID parse fallback to random", e15);
                            objValueOf = Double.valueOf(new SecureRandom().nextDouble());
                        }
                        item8.setmId(objValueOf.toString());
                    } else {
                        item8.setmId(String.valueOf(i13));
                        i13++;
                    }
                    p411nc.NUIvmoc info16 = jg4Z0Io9.getInfo();
                    if (info16 == null || (transactions = info16.getTransactions()) == null || (rfq3aa8 = (p411nc.RFQ3AA8) CollectionsKt.getOrNull(transactions, i14)) == null || (stages = rfq3aa8.getStages()) == null || (gratification = stages.getGratification()) == null || (u080f = (p411nc.U080F) CollectionsKt.getOrNull(gratification, 0)) == null || (redemptionType = u080f.getRedemptionType()) == null) {
                        redemptionType = "";
                    }
                    String upperCase2 = redemptionType.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase2, str);
                    item8.setmImageUrl(rjljd6i(upperCase2, verticalProperties, false));
                    item8.setUrlType(uTIfLNK0(verticalProperties, "url_type"));
                    arrayList.add(item8);
                }
            } else {
                rtsRj("internalLogicToMakeSFItem -> Total transaction count is equal to success txn count");
            }
            rtsRj("internalLogicToMakeSFItem -> items with transaction data returned");
            CommonUtility.eszJ2B0a.aXYSYCVY(strUTIfLNK0, (p411nc.XbU7b) cashbackResource.eszJ2B0a());
            oyaOvpOs(iVerticalCallbackListener, sfVerticalDataModel, arrayList);
        }
        Unit unit22 = Unit.INSTANCE;
    }

    public final boolean zDWsfFRp(SFJsonObject sFJsonObject, String str) {
        return sFJsonObject.getBoolean(str);
    }

    public Object zPJpxWz(IVerticalCallbackListener iVerticalCallbackListener, Context context, SFVerticalDataModel sFVerticalDataModel, Continuation continuation) {
        rtsRj("triggered getJourneyWidgetData function");
        String strQ1ORKN = q1ORKN(sFVerticalDataModel);
        if (TextUtils.isEmpty(strQ1ORKN)) {
            rtsRj("Offer Tag is empty");
            String json = new Gson().toJson(sFVerticalDataModel);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            rtsRj(json);
            uYRSwDm(iVerticalCallbackListener, new ArrayList());
            return Unit.INSTANCE;
        }
        if (!p497q7.LNd998w.iQPti(context)) {
            rtsRj("User is Already LogOut");
            CommonUtility.eszJ2B0a.rjljd6i();
            uYRSwDm(iVerticalCallbackListener, new ArrayList());
            return Unit.INSTANCE;
        }
        rtsRj("Received Offers tag in getJourneyWidgetData = " + strQ1ORKN);
        if (mTWLV(strQ1ORKN)) {
            rtsRj("campaign was activated from H5");
            CommonUtility.eszJ2B0a.pIeOLUO0(true);
            jAM6dcNA(strQ1ORKN);
        }
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        if (commonUtility.dhljW()) {
            rtsRj("Referral Association Called");
            uYRSwDm(iVerticalCallbackListener, new ArrayList());
        } else {
            if (commonUtility.kOOHmYh()) {
                rtsRj("Data is marked as stale so clearing all data and fetching from server");
                commonUtility.rjljd6i();
                Object objAXYSYCVY = aXYSYCVY(iVerticalCallbackListener, context, sFVerticalDataModel, continuation);
                return objAXYSYCVY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY : Unit.INSTANCE;
            }
            HashMap mapDUI84 = dUI84();
            if (mapDUI84 == null || !mapDUI84.containsKey(strQ1ORKN)) {
                rtsRj("H5 data does not exist, so calling promo API or picking from cache");
                Object objAXYSYCVY2 = aXYSYCVY(iVerticalCallbackListener, context, sFVerticalDataModel, continuation);
                return objAXYSYCVY2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY2 : Unit.INSTANCE;
            }
            long jOFBLnx7 = commonUtility.oFBLnx7(mapDUI84.get(strQ1ORKN));
            if (jOFBLnx7 == 0 || jOFBLnx7 > p497q7.ZQB7k.eszJ2B0a.ivfTYNl()) {
                rtsRj("fetch promo data from api or cache from, h5 expiracy exist = " + jOFBLnx7);
                Object objAXYSYCVY3 = aXYSYCVY(iVerticalCallbackListener, context, sFVerticalDataModel, continuation);
                return objAXYSYCVY3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY3 : Unit.INSTANCE;
            }
            rtsRj("Campaign is expired so returning empty list");
            uYRSwDm(iVerticalCallbackListener, new ArrayList());
        }
        return Unit.INSTANCE;
    }

    public final void rtsRj(String str) {
    }
}
