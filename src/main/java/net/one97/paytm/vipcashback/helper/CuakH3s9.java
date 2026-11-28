package net.one97.paytm.vipcashback.helper;

import Jq.nWf.npHpAFFKC;
import android.content.Context;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.CashBackTxnOrderStatus;
import net.one97.paytm.common.entity.vipcashback.CashbackPreferenceUtility;
import net.one97.paytm.common.entity.vipcashback.Data;
import net.one97.paytm.common.entity.vipcashback.GratificationDataModel;
import net.one97.paytm.common.entity.vipcashback.GratificationScratchCardData;
import net.one97.paytm.common.entity.vipcashback.ScratchCardCount;
import net.one97.paytm.common.entity.vipcashback.ScratchCardCountModel;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.SFVerticalDataModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class CuakH3s9 {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final int zDWsfFRp = 8;
    public static final String ivfTYNl = "default";
    public static final String osx7Pl0E = "hidden";
    public static final String dUI84 = "local_data_state";
    public static final String oZ7qYn = "single_received_event";
    public static final String rjljd6i = "multiple_received_event";
    public static final String zPJpxWz = "isActive";
    public static final String qLLw0g = "unique_id";
    public static final String q1ORKN = "source";
    public static final String uTIfLNK0 = aOrlEQzSQza.QlsSWW;
    public static final String uYRSwDm = SFConstants.ITEM_TAG_UPDATE;
    public static final String yxejkub = "itemTransactionId";
    public static final String mTWLV = "scratchCardReceivedOnPtsEvent";
    public static final String rJCQt16 = "upi_inward";
    public static final String jAM6dcNA = "ScratchCardWidgetImpl";
    public static final String rtsRj = "scratch_card_clicked";
    public static final String oyaOvpOs = "scratch_card_loaded";
    public static final String n84TFkA9 = "scratch_card_banner_removed";
    public static final String bsO5Vo = "scartch_card_banner_widget";
    public static final String sMxPLer = "new";
    public static final String c1pvtY = "existing";
    public static final String eImdmIyv = "scratch_card";
    public static final String mK94T = "sc_received_money";
    public final Lazy eszJ2B0a = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.vipcashback.helper.Q5YIo
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CuakH3s9.m7KrVcu();
        }
    });
    public final ConcurrentHashMap aXYSYCVY = new ConcurrentHashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function1 {
        final /* synthetic */ Context $context;
        final /* synthetic */ IVerticalCallbackListener<List<Item>> $iVerticalCallbackListener;
        final /* synthetic */ SFVerticalDataModel $sfVerticalDataModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(Context context, IVerticalCallbackListener<List<Item>> iVerticalCallbackListener, SFVerticalDataModel sFVerticalDataModel, Continuation<? super GU39Hcg> continuation) {
            super(1, continuation);
            this.$context = context;
            this.$iVerticalCallbackListener = iVerticalCallbackListener;
            this.$sfVerticalDataModel = sFVerticalDataModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return CuakH3s9.this.new GU39Hcg(this.$context, this.$iVerticalCallbackListener, this.$sfVerticalDataModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                CuakH3s9.this.eTQUrp("handleDefaultCase -> Api Call required action executed");
                CuakH3s9 cuakH3s9 = CuakH3s9.this;
                Context context = this.$context;
                IVerticalCallbackListener<List<Item>> iVerticalCallbackListener = this.$iVerticalCallbackListener;
                SFVerticalDataModel sFVerticalDataModel = this.$sfVerticalDataModel;
                this.label = 1;
                if (cuakH3s9.wtGiK9b(context, iVerticalCallbackListener, sFVerticalDataModel, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CuakH3s9.this.sgXstV(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements kotlinx.coroutines.flow.JQAVH {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ SFVerticalDataModel vo5p9AUA;

        public JQAVH(SFVerticalDataModel sFVerticalDataModel, String str) {
            this.vo5p9AUA = sFVerticalDataModel;
            this.gmzPK = str;
        }

        @Override // kotlinx.coroutines.flow.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Object emit(net.one97.paytm.vipcashback.helper.XbU7b xbU7b, Continuation continuation) {
            CuakH3s9.this.eTQUrp("handleReceivedMoneyEvent -> getV6Gratification api response received");
            CuakH3s9.this.fIz14cTt(xbU7b, this.vo5p9AUA, this.gmzPK);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CuakH3s9.this.wtGiK9b(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY() {
            return CuakH3s9.zPJpxWz;
        }

        public final String dUI84() {
            return CuakH3s9.rJCQt16;
        }

        public final String eLbhX59K() {
            return CuakH3s9.n84TFkA9;
        }

        public final String eszJ2B0a() {
            return CuakH3s9.bsO5Vo;
        }

        public final String ivfTYNl() {
            return CuakH3s9.oyaOvpOs;
        }

        public final String mTWLV() {
            return CuakH3s9.oZ7qYn;
        }

        public final String oZ7qYn() {
            return CuakH3s9.qLLw0g;
        }

        public final String osx7Pl0E() {
            return CuakH3s9.q1ORKN;
        }

        public final String q1ORKN() {
            return CuakH3s9.eImdmIyv;
        }

        public final String qLLw0g() {
            return CuakH3s9.mK94T;
        }

        public final String rJCQt16() {
            return CuakH3s9.jAM6dcNA;
        }

        public final String rjljd6i() {
            return CuakH3s9.c1pvtY;
        }

        public final String uTIfLNK0() {
            return CuakH3s9.osx7Pl0E;
        }

        public final String uYRSwDm() {
            return CuakH3s9.dUI84;
        }

        public final String yxejkub() {
            return CuakH3s9.rjljd6i;
        }

        public final String zDWsfFRp() {
            return CuakH3s9.rtsRj;
        }

        public final String zPJpxWz() {
            return CuakH3s9.sMxPLer;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements kotlinx.coroutines.flow.JQAVH {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ SFVerticalDataModel vo5p9AUA;

        public N1vNRFSd(SFVerticalDataModel sFVerticalDataModel, Context context) {
            this.vo5p9AUA = sFVerticalDataModel;
            this.gmzPK = context;
        }

        @Override // kotlinx.coroutines.flow.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Object emit(net.one97.paytm.vipcashback.helper.XbU7b xbU7b, Continuation continuation) {
            CuakH3s9.this.ydGaB1bU(xbU7b, this.vo5p9AUA, this.gmzPK);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends RFQ3AA8 {
            public static final AAnYcst eszJ2B0a = new AAnYcst();

            public AAnYcst() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends RFQ3AA8 {
            public static final LNd998w eszJ2B0a = new LNd998w();

            public LNd998w() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends RFQ3AA8 {
            public static final MY3jR eszJ2B0a = new MY3jR();

            public MY3jR() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.vipcashback.helper.CuakH3s9$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2094RFQ3AA8 extends RFQ3AA8 {
            public static final C2094RFQ3AA8 eszJ2B0a = new C2094RFQ3AA8();

            public C2094RFQ3AA8() {
                super(null);
            }
        }

        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public RFQ3AA8() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CuakH3s9.this.myMyVU(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CuakH3s9.this.egsKh(null, null, null, this);
        }
    }

    public static final net.one97.paytm.vipcashback.utils.Qq2TyU2J m7KrVcu() {
        Context applicationContext = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new net.one97.paytm.vipcashback.utils.Qq2TyU2J(applicationContext);
    }

    public final boolean aNB31q(Context context) {
        CashbackPreferenceUtility.Companion companion = CashbackPreferenceUtility.INSTANCE;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return companion.getHomeLaunchPreference(applicationContext).qLLw0g("SCRATCH_CARD_LOCAL_COUNT_STATUS", false, false);
    }

    public final void c1pvtY(Context context, IVerticalCallbackListener iVerticalCallbackListener, SFVerticalDataModel sFVerticalDataModel) {
        boolean zANB31q = aNB31q(context);
        eTQUrp("checkDataInExistingCacheAndReturnSFCallback -> isLocalScratchCardExist : " + zANB31q);
        ArrayList<Item> arrayListGA0EO = gA0EO(sFVerticalDataModel);
        if (zANB31q) {
            rrOpSI(arrayListGA0EO, iVerticalCallbackListener, "checkDataInExistingCacheAndReturnSFCallback -> isLocalScratchCardExist");
            return;
        }
        String strJdF33N = jdF33N(arrayListGA0EO);
        if (!Intrinsics.areEqual(ivfTYNl, strJdF33N) && !Intrinsics.areEqual(osx7Pl0E, strJdF33N)) {
            for (Item item : arrayListGA0EO) {
                HashMap<Object, Object> stateMap = item.getStateMap();
                Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
                String str = zPJpxWz;
                stateMap.put(str, Boolean.valueOf(Intrinsics.areEqual(item.getTag(), osx7Pl0E)));
                eTQUrp("handleDefaultCase item updated state Map value -> " + item.getTag() + " -> " + item.getStateMap().get(str));
            }
        }
        eTQUrp("Returning data to sf checkDataInExistingCacheAndReturnSFCallback -> else case");
        iVerticalCallbackListener.onSuccess(arrayListGA0EO);
    }

    public final String ceTXybVl(ArrayList arrayList) {
        GratificationDataModel gratificationDataModel;
        GratificationScratchCardData scratchCardData;
        String id2;
        if (arrayList != null && !arrayList.isEmpty() && (gratificationDataModel = (GratificationDataModel) CollectionsKt.firstOrNull((List) arrayList)) != null && (scratchCardData = gratificationDataModel.getScratchCardData()) != null && (id2 = scratchCardData.getId()) != null) {
            if (id2.length() <= 0) {
                id2 = null;
            }
            if (id2 != null) {
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                String strAkPTh9t = companion.akPTh9t(id2, companion.oFBLnx7());
                eTQUrp("Scratch Card Image URL path: " + strAkPTh9t);
                return strAkPTh9t;
            }
        }
        return "";
    }

    public final net.one97.paytm.vipcashback.utils.Qq2TyU2J d3penA() {
        return (net.one97.paytm.vipcashback.utils.Qq2TyU2J) this.eszJ2B0a.getValue();
    }

    public final HashMap eImdmIyv(String str) {
        HashMap map = new HashMap();
        if (str != null && str.length() != 0) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() != 0) {
                    JSONObject jSONObject = jSONArray.getJSONObject(0);
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObject.optString(next, ""));
                    }
                }
            } catch (Exception e10) {
                eTQUrp("convertToHashMap error: " + e10.getMessage());
            }
        }
        return map;
    }

    public final void eTQUrp(String str) {
        try {
            String buildType = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getBuildType();
            if (buildType != null) {
                int iHashCode = buildType.hashCode();
                if (iHashCode == -1897523141) {
                    buildType.equals(SDKConstants.KEY_STAGING_API);
                } else if (iHashCode == 95458899) {
                    buildType.equals("debug");
                } else {
                    if (iHashCode != 547382528) {
                        return;
                    }
                    buildType.equals("launchtime");
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c9, code lost:
    
        if (myMyVU(r19, r5, r20, r7) == r8) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object egsKh(net.one97.storefront.listeners.IVerticalCallbackListener r18, android.content.Context r19, net.one97.storefront.modal.SFVerticalDataModel r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.vipcashback.helper.CuakH3s9.egsKh(net.one97.storefront.listeners.IVerticalCallbackListener, android.content.Context, net.one97.storefront.modal.SFVerticalDataModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void f4bPf(Context context, IVerticalCallbackListener iVerticalCallbackListener, SFVerticalDataModel sFVerticalDataModel) {
        eTQUrp("handleAllScratchCardEvent function triggered");
        ArrayList arrayListGA0EO = gA0EO(sFVerticalDataModel);
        Iterator it2 = arrayListGA0EO.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Item item = (Item) next;
            HashMap<Object, Object> stateMap = item.getStateMap();
            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
            String str = zPJpxWz;
            stateMap.put(str, Boolean.valueOf(Intrinsics.areEqual(item.getTag(), osx7Pl0E)));
            eTQUrp("handleAllScratchCardEvent item updated state Map value -> " + item.getTag() + " -> " + item.getStateMap().get(str));
        }
        eTQUrp("Returning data to sf -> handleAllScratchCardEvent");
        iVerticalCallbackListener.onSuccess(arrayListGA0EO);
    }

    public final void fIz14cTt(net.one97.paytm.vipcashback.helper.XbU7b xbU7b, SFVerticalDataModel sFVerticalDataModel, String str) {
        ArrayList<GratificationDataModel> gratificationDataModel;
        if (!(xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8)) {
            if (!(xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR)) {
                if (!(xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.AAnYcst) && !(xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.LNd998w) && !(xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd)) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
            Object objAXYSYCVY = ((net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) xbU7b).aXYSYCVY();
            if (objAXYSYCVY instanceof IJRPaytmDataModel) {
                String uniqueRequestId = ((IJRPaytmDataModel) objAXYSYCVY).getUniqueRequestId();
                ArrayList arrayListGA0EO = gA0EO(sFVerticalDataModel);
                eTQUrp("Returning data to sf -> processGratificationResult -> error");
                IVerticalCallbackListener iVerticalCallbackListener = (IVerticalCallbackListener) this.aXYSYCVY.get(uniqueRequestId);
                if (iVerticalCallbackListener != null) {
                    iVerticalCallbackListener.onSuccess(arrayListGA0EO);
                }
                this.aXYSYCVY.remove(uniqueRequestId);
                eTQUrp("processGratificationResult -> Error case with requestId :  -> " + uniqueRequestId);
                return;
            }
            return;
        }
        Object objEszJ2B0a = ((net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) xbU7b).eszJ2B0a();
        String uniqueRequestId2 = objEszJ2B0a instanceof IJRPaytmDataModel ? ((IJRPaytmDataModel) objEszJ2B0a).getUniqueRequestId() : "";
        ArrayList arrayListGA0EO2 = gA0EO(sFVerticalDataModel);
        eTQUrp("processGratificationResult -> -> getV6Gratification api -> success response received with requestId : " + uniqueRequestId2);
        if (objEszJ2B0a instanceof CashBackTxnOrderStatus) {
            CashBackTxnOrderStatus cashBackTxnOrderStatus = (CashBackTxnOrderStatus) objEszJ2B0a;
            Data data = cashBackTxnOrderStatus.getData();
            if (((data == null || (gratificationDataModel = data.getGratificationDataModel()) == null) ? 0 : gratificationDataModel.size()) > 0) {
                Data data2 = cashBackTxnOrderStatus.getData();
                String strCeTXybVl = ceTXybVl(data2 != null ? data2.getGratificationDataModel() : null);
                String strJdF33N = jdF33N(arrayListGA0EO2);
                eTQUrp("processGratificationResult -> getV6Gratification api -> success -> currentState : " + strJdF33N);
                String strFk0tr = fk0tr(strJdF33N);
                eTQUrp("processGratificationResult -> getV6Gratification api -> success -> nextState : " + strFk0tr);
                Iterator it2 = arrayListGA0EO2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Item item = (Item) it2.next();
                    HashMap<Object, Object> stateMap = item.getStateMap();
                    Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
                    String str2 = zPJpxWz;
                    stateMap.put(str2, Boolean.valueOf(Intrinsics.areEqual(item.getTag(), strFk0tr)));
                    if (Intrinsics.areEqual(item.getTag(), strFk0tr)) {
                        HashMap<Object, Object> stateMap2 = item.getStateMap();
                        Intrinsics.checkNotNullExpressionValue(stateMap2, "getStateMap(...)");
                        stateMap2.put(yxejkub, str);
                    }
                    if (!Intrinsics.areEqual(item.getTag(), dUI84)) {
                        if (strCeTXybVl.length() > 0) {
                            item.setmImageUrl(strCeTXybVl);
                        }
                    }
                    eTQUrp("processGratificationResult item updated state Map value -> " + item.getStateMap().get(str2));
                }
                eTQUrp("Returning data to sf -> processGratificationResult -> success");
                IVerticalCallbackListener iVerticalCallbackListener2 = (IVerticalCallbackListener) this.aXYSYCVY.get(uniqueRequestId2);
                if (iVerticalCallbackListener2 != null) {
                    iVerticalCallbackListener2.onSuccess(arrayListGA0EO2);
                }
                this.aXYSYCVY.remove(uniqueRequestId2);
                CommonUtility.eszJ2B0a.pfHToxF(1);
                eTQUrp("processGratificationResult -> callback returned with updated list ");
                return;
            }
        }
        eTQUrp("processGratificationResult -> -> getV6Gratification api -> success with empty card response with requestId : " + uniqueRequestId2);
        IVerticalCallbackListener iVerticalCallbackListener3 = (IVerticalCallbackListener) this.aXYSYCVY.get(uniqueRequestId2);
        if (iVerticalCallbackListener3 != null) {
            iVerticalCallbackListener3.onSuccess(arrayListGA0EO2);
        }
        this.aXYSYCVY.remove(uniqueRequestId2);
        eTQUrp("Returning data to sf  > processGratificationResult -> success with 0 ");
        eTQUrp("processGratificationResult -> callback returned with updated list ");
    }

    public final String fk0tr(String str) {
        if (Intrinsics.areEqual(str, ivfTYNl) || Intrinsics.areEqual(str, osx7Pl0E) || Intrinsics.areEqual(str, dUI84)) {
            return oZ7qYn;
        }
        String str2 = oZ7qYn;
        return (Intrinsics.areEqual(str, str2) || Intrinsics.areEqual(str, rjljd6i)) ? rjljd6i : str2;
    }

    public final ArrayList gA0EO(SFVerticalDataModel sFVerticalDataModel) {
        Object destinationItemList = sFVerticalDataModel.getDestinationItemList();
        Intrinsics.checkNotNull(destinationItemList, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.Item>");
        return new ArrayList((ArrayList) destinationItemList);
    }

    public final boolean mK94T(SFVerticalDataModel sFVerticalDataModel) {
        Object destinationItemList = sFVerticalDataModel.getDestinationItemList();
        List list = destinationItemList instanceof List ? (List) destinationItemList : null;
        if (list != null) {
            return !list.isEmpty();
        }
        eTQUrp("customWidgetItemExist -> destinationItemList is null or unexpected type");
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object myMyVU(Context context, IVerticalCallbackListener iVerticalCallbackListener, SFVerticalDataModel sFVerticalDataModel, Continuation continuation) {
        W7Cnq5 w7Cnq5;
        CuakH3s9 cuakH3s9;
        Context context2;
        IVerticalCallbackListener iVerticalCallbackListener2;
        SFVerticalDataModel sFVerticalDataModel2;
        if (continuation instanceof W7Cnq5) {
            w7Cnq5 = (W7Cnq5) continuation;
            int i10 = w7Cnq5.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w7Cnq5.label = i10 - Integer.MIN_VALUE;
            } else {
                w7Cnq5 = new W7Cnq5(continuation);
            }
        } else {
            w7Cnq5 = new W7Cnq5(continuation);
        }
        Object objAXYSYCVY = w7Cnq5.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = w7Cnq5.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objAXYSYCVY);
            eTQUrp("defaultCaseHandling function triggered");
            net.one97.paytm.vipcashback.utils.Qq2TyU2J qq2TyU2JD3penA = d3penA();
            int iE0iijGfH = Tp.N1vNRFSd.eszJ2B0a.e0iijGfH();
            GU39Hcg gU39Hcg = new GU39Hcg(context, iVerticalCallbackListener, sFVerticalDataModel, null);
            w7Cnq5.L$0 = this;
            w7Cnq5.L$1 = context;
            w7Cnq5.L$2 = iVerticalCallbackListener;
            w7Cnq5.L$3 = sFVerticalDataModel;
            w7Cnq5.label = 1;
            objAXYSYCVY = qq2TyU2JD3penA.aXYSYCVY("scratch_card_widget_cache_key", iE0iijGfH, gU39Hcg, w7Cnq5);
            if (objAXYSYCVY == coroutine_suspended) {
                return coroutine_suspended;
            }
            cuakH3s9 = this;
            context2 = context;
            iVerticalCallbackListener2 = iVerticalCallbackListener;
            sFVerticalDataModel2 = sFVerticalDataModel;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sFVerticalDataModel2 = (SFVerticalDataModel) w7Cnq5.L$3;
            iVerticalCallbackListener2 = (IVerticalCallbackListener) w7Cnq5.L$2;
            context2 = (Context) w7Cnq5.L$1;
            cuakH3s9 = (CuakH3s9) w7Cnq5.L$0;
            ResultKt.throwOnFailure(objAXYSYCVY);
        }
        if (!((Boolean) objAXYSYCVY).booleanValue()) {
            cuakH3s9.c1pvtY(context2, iVerticalCallbackListener2, sFVerticalDataModel2);
        }
        return Unit.INSTANCE;
    }

    public final AAnYcst nyeBEo(SFVerticalDataModel sFVerticalDataModel) {
        HashMap<Object, Object> map;
        View originalView = sFVerticalDataModel.getOriginalView();
        if (originalView == null || (map = originalView.getStateMap()) == null) {
            map = new HashMap<>();
        }
        Object obj = map.get(uYRSwDm);
        HashMap mapEImdmIyv = eImdmIyv(obj != null ? obj.toString() : null);
        String str = q1ORKN;
        if (mapEImdmIyv.containsKey(str)) {
            Object orDefault = mapEImdmIyv.getOrDefault(str, "");
            Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
            if (((String) orDefault).length() == 0) {
                eTQUrp("extractEventData -> Source is empty, defaulting to upi_inward");
                mapEImdmIyv.put(str, rJCQt16);
            }
        }
        if (mapEImdmIyv.containsKey(uTIfLNK0)) {
            return new AAnYcst(RFQ3AA8.C2094RFQ3AA8.eszJ2B0a, null, null, 6, null);
        }
        String str2 = qLLw0g;
        if (mapEImdmIyv.containsKey(str2) && mapEImdmIyv.containsKey(str)) {
            return new AAnYcst(RFQ3AA8.AAnYcst.eszJ2B0a, (String) mapEImdmIyv.get(str2), (String) mapEImdmIyv.get(str));
        }
        return mapEImdmIyv.containsKey(mTWLV) ? new AAnYcst(RFQ3AA8.LNd998w.eszJ2B0a, null, null, 6, null) : new AAnYcst(RFQ3AA8.MY3jR.eszJ2B0a, null, null, 6, null);
    }

    public final void rrOpSI(ArrayList arrayList, IVerticalCallbackListener iVerticalCallbackListener, String str) {
        String strJdF33N = jdF33N(arrayList);
        eTQUrp("transitionToLocalData  -> currentState : " + strJdF33N);
        String strZ3luKc = z3luKc(strJdF33N);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Item item = (Item) it2.next();
            HashMap<Object, Object> stateMap = item.getStateMap();
            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
            String str2 = zPJpxWz;
            stateMap.put(str2, Boolean.valueOf(Intrinsics.areEqual(item.getTag(), strZ3luKc)));
            eTQUrp("transitionToLocalData item updated state Map value -> " + item.getTag() + " -> " + item.getStateMap().get(str2) + " ");
        }
        eTQUrp("transitionToLocalData -> Cache valid, returning default items");
        eTQUrp("Returning data to sf -> transitionToLocalData -> " + str + " ->");
        iVerticalCallbackListener.onSuccess(arrayList);
    }

    public final void sVizei(Context context, IVerticalCallbackListener iVerticalCallbackListener, SFVerticalDataModel sFVerticalDataModel) {
        boolean zANB31q = aNB31q(context);
        eTQUrp("ptsEventFluxHandling -> isLocalScratchCardExist : " + zANB31q);
        ArrayList arrayListGA0EO = gA0EO(sFVerticalDataModel);
        String strJdF33N = jdF33N(arrayListGA0EO);
        if (zANB31q && (Intrinsics.areEqual(ivfTYNl, strJdF33N) || Intrinsics.areEqual(osx7Pl0E, strJdF33N))) {
            rrOpSI(arrayListGA0EO, iVerticalCallbackListener, "ptsEventFluxHandling Flow");
        } else {
            eTQUrp("ptsEventFluxHandling -> Same SF item return to widget on ptsEventFluxHandling");
            iVerticalCallbackListener.onSuccess(arrayListGA0EO);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00bf, code lost:
    
        if (((kotlinx.coroutines.flow.HicDZW) r14).collect(r11, r6) == r0) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object sgXstV(java.lang.String r9, java.lang.String r10, android.content.Context r11, net.one97.storefront.listeners.IVerticalCallbackListener r12, net.one97.storefront.modal.SFVerticalDataModel r13, kotlin.coroutines.Continuation r14) {
        /*
            r8 = this;
            boolean r0 = r14 instanceof net.one97.paytm.vipcashback.helper.CuakH3s9.HicDZW
            if (r0 == 0) goto L14
            r0 = r14
            net.one97.paytm.vipcashback.helper.CuakH3s9$HicDZW r0 = (net.one97.paytm.vipcashback.helper.CuakH3s9.HicDZW) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            net.one97.paytm.vipcashback.helper.CuakH3s9$HicDZW r0 = new net.one97.paytm.vipcashback.helper.CuakH3s9$HicDZW
            r0.<init>(r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r7 = 2
            r2 = 1
            if (r1 == 0) goto L48
            if (r1 == r2) goto L37
            if (r1 != r7) goto L2f
            kotlin.ResultKt.throwOnFailure(r14)
            goto Lc2
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            java.lang.Object r9 = r6.L$2
            r13 = r9
            net.one97.storefront.modal.SFVerticalDataModel r13 = (net.one97.storefront.modal.SFVerticalDataModel) r13
            java.lang.Object r9 = r6.L$1
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r10 = r6.L$0
            net.one97.paytm.vipcashback.helper.CuakH3s9 r10 = (net.one97.paytm.vipcashback.helper.CuakH3s9) r10
            kotlin.ResultKt.throwOnFailure(r14)
            goto Lab
        L48:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r1 = "handleReceivedMoneyEvent function triggered with params: "
            r14.append(r1)
            r14.append(r9)
            java.lang.String r1 = " and SOURCE : "
            r14.append(r1)
            r14.append(r10)
            java.lang.String r14 = r14.toString()
            r8.eTQUrp(r14)
            r14 = r1
            net.one97.paytm.vipcashback.pps.injection.repo.N1vNRFSd r1 = new net.one97.paytm.vipcashback.pps.injection.repo.N1vNRFSd
            net.one97.paytm.vipcashback.pps.injection.repo.AAnYcst r3 = new net.one97.paytm.vipcashback.pps.injection.repo.AAnYcst
            android.content.Context r11 = r11.getApplicationContext()
            java.lang.String r4 = "getApplicationContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r4)
            r3.<init>(r11)
            r1.<init>(r3)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r3 = "handleReceivedMoneyEvent -> getV6Gratification api initiated with txnId: "
            r11.append(r3)
            r11.append(r9)
            r11.append(r14)
            r11.append(r10)
            java.lang.String r11 = r11.toString()
            r8.eTQUrp(r11)
            java.util.concurrent.ConcurrentHashMap r4 = r8.aXYSYCVY
            r6.L$0 = r8
            r6.L$1 = r9
            r6.L$2 = r13
            r6.label = r2
            r2 = r9
            r3 = r10
            r5 = r12
            java.lang.Object r14 = r1.zDWsfFRp(r2, r3, r4, r5, r6)
            if (r14 != r0) goto La9
            goto Lc1
        La9:
            r10 = r8
            r9 = r2
        Lab:
            kotlinx.coroutines.flow.HicDZW r14 = (kotlinx.coroutines.flow.HicDZW) r14
            net.one97.paytm.vipcashback.helper.CuakH3s9$JQAVH r11 = new net.one97.paytm.vipcashback.helper.CuakH3s9$JQAVH
            r11.<init>(r13, r9)
            r9 = 0
            r6.L$0 = r9
            r6.L$1 = r9
            r6.L$2 = r9
            r6.label = r7
            java.lang.Object r9 = r14.collect(r11, r6)
            if (r9 != r0) goto Lc2
        Lc1:
            return r0
        Lc2:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.vipcashback.helper.CuakH3s9.sgXstV(java.lang.String, java.lang.String, android.content.Context, net.one97.storefront.listeners.IVerticalCallbackListener, net.one97.storefront.modal.SFVerticalDataModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0086, code lost:
    
        if (((kotlinx.coroutines.flow.HicDZW) r11).collect(r2, r0) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object wtGiK9b(android.content.Context r8, net.one97.storefront.listeners.IVerticalCallbackListener r9, net.one97.storefront.modal.SFVerticalDataModel r10, kotlin.coroutines.Continuation r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof net.one97.paytm.vipcashback.helper.CuakH3s9.LNd998w
            if (r0 == 0) goto L13
            r0 = r11
            net.one97.paytm.vipcashback.helper.CuakH3s9$LNd998w r0 = (net.one97.paytm.vipcashback.helper.CuakH3s9.LNd998w) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            net.one97.paytm.vipcashback.helper.CuakH3s9$LNd998w r0 = new net.one97.paytm.vipcashback.helper.CuakH3s9$LNd998w
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r11)
            goto L89
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L34:
            java.lang.Object r8 = r0.L$2
            r10 = r8
            net.one97.storefront.modal.SFVerticalDataModel r10 = (net.one97.storefront.modal.SFVerticalDataModel) r10
            java.lang.Object r8 = r0.L$1
            android.content.Context r8 = (android.content.Context) r8
            java.lang.Object r9 = r0.L$0
            net.one97.paytm.vipcashback.helper.CuakH3s9 r9 = (net.one97.paytm.vipcashback.helper.CuakH3s9) r9
            kotlin.ResultKt.throwOnFailure(r11)
            goto L72
        L45:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.String r11 = "fetchScratchCardCountFromServer function triggered"
            r7.eTQUrp(r11)
            net.one97.paytm.vipcashback.pps.injection.repo.N1vNRFSd r11 = new net.one97.paytm.vipcashback.pps.injection.repo.N1vNRFSd
            net.one97.paytm.vipcashback.pps.injection.repo.AAnYcst r2 = new net.one97.paytm.vipcashback.pps.injection.repo.AAnYcst
            android.content.Context r5 = r8.getApplicationContext()
            java.lang.String r6 = "getApplicationContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            r2.<init>(r5)
            r11.<init>(r2)
            java.util.concurrent.ConcurrentHashMap r2 = r7.aXYSYCVY
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r10
            r0.label = r4
            java.lang.Object r11 = r11.eLbhX59K(r2, r9, r0)
            if (r11 != r1) goto L71
            goto L88
        L71:
            r9 = r7
        L72:
            kotlinx.coroutines.flow.HicDZW r11 = (kotlinx.coroutines.flow.HicDZW) r11
            net.one97.paytm.vipcashback.helper.CuakH3s9$N1vNRFSd r2 = new net.one97.paytm.vipcashback.helper.CuakH3s9$N1vNRFSd
            r2.<init>(r10, r8)
            r8 = 0
            r0.L$0 = r8
            r0.L$1 = r8
            r0.L$2 = r8
            r0.label = r3
            java.lang.Object r8 = r11.collect(r2, r0)
            if (r8 != r1) goto L89
        L88:
            return r1
        L89:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.vipcashback.helper.CuakH3s9.wtGiK9b(android.content.Context, net.one97.storefront.listeners.IVerticalCallbackListener, net.one97.storefront.modal.SFVerticalDataModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String z3luKc(String str) {
        if (!Intrinsics.areEqual(str, ivfTYNl)) {
            String str2 = osx7Pl0E;
            if (!Intrinsics.areEqual(str, str2)) {
                String str3 = dUI84;
                return Intrinsics.areEqual(str, str3) ? str3 : str2;
            }
        }
        return dUI84;
    }

    public final void ydGaB1bU(net.one97.paytm.vipcashback.helper.XbU7b xbU7b, SFVerticalDataModel sfVerticalDataModel, Context context) {
        Intrinsics.checkNotNullParameter(xbU7b, npHpAFFKC.aumQyzUP);
        Intrinsics.checkNotNullParameter(sfVerticalDataModel, "sfVerticalDataModel");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8)) {
            if (!(xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR)) {
                if (!(xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.AAnYcst) && !(xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.LNd998w) && !(xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd)) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
            Object objAXYSYCVY = ((net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) xbU7b).aXYSYCVY();
            if (objAXYSYCVY instanceof IJRPaytmDataModel) {
                String uniqueRequestId = ((IJRPaytmDataModel) objAXYSYCVY).getUniqueRequestId();
                Object obj = this.aXYSYCVY.get(uniqueRequestId);
                Intrinsics.checkNotNull(obj);
                c1pvtY(context, (IVerticalCallbackListener) obj, sfVerticalDataModel);
                this.aXYSYCVY.remove(uniqueRequestId);
                d3penA().dUI84("scratch_card_widget_cache_key");
                return;
            }
            return;
        }
        Object objEszJ2B0a = ((net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) xbU7b).eszJ2B0a();
        String uniqueRequestId2 = objEszJ2B0a instanceof IJRPaytmDataModel ? ((IJRPaytmDataModel) objEszJ2B0a).getUniqueRequestId() : "";
        ArrayList arrayListGA0EO = gA0EO(sfVerticalDataModel);
        eTQUrp("handleScratchCardCountResult -> getScratchCardCount api -> success response received with requestId : " + ((Object) uniqueRequestId2));
        if (objEszJ2B0a instanceof ScratchCardCountModel) {
            ScratchCardCount data = ((ScratchCardCountModel) objEszJ2B0a).getData();
            if ((data != null ? data.getUnscratchedCount() : 0L) > 0) {
                IVerticalCallbackListener iVerticalCallbackListener = (IVerticalCallbackListener) this.aXYSYCVY.get(uniqueRequestId2);
                if (iVerticalCallbackListener != null) {
                    rrOpSI(arrayListGA0EO, iVerticalCallbackListener, "handleScratchCardCountResult -> Success");
                    CommonUtility.eszJ2B0a.pfHToxF(1);
                } else {
                    eTQUrp("handleScratchCardCountResult -> callback is not foun for  : " + ((Object) uniqueRequestId2));
                }
                return;
            }
        }
        Object obj2 = this.aXYSYCVY.get(uniqueRequestId2);
        Intrinsics.checkNotNull(obj2);
        c1pvtY(context, (IVerticalCallbackListener) obj2, sfVerticalDataModel);
    }

    public final String jdF33N(ArrayList arrayList) {
        Object orDefault;
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Item item = (Item) next;
            HashMap<Object, Object> stateMap = item.getStateMap();
            if (stateMap == null || (orDefault = stateMap.getOrDefault(zPJpxWz, Boolean.FALSE)) == null) {
                orDefault = Boolean.FALSE;
            }
            if ((orDefault instanceof Boolean) && ((Boolean) orDefault).booleanValue()) {
                eTQUrp("getCurrentState  -> " + item.getTag() + gVZkz.SdsCrlGMLkRJ + item.getStateMap().get(zPJpxWz));
                String tag = item.getTag();
                if (tag == null) {
                    return ivfTYNl;
                }
                return tag;
            }
        }
        return ivfTYNl;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final RFQ3AA8 eszJ2B0a;

        public AAnYcst(RFQ3AA8 type, String str, String str2) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.eszJ2B0a = type;
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
        }

        public final RFQ3AA8 aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final String eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K);
        }

        public final String eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            String str = this.aXYSYCVY;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.eLbhX59K;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "EventData(type=" + this.eszJ2B0a + ", uniqueId=" + this.aXYSYCVY + ", source=" + this.eLbhX59K + ")";
        }

        public /* synthetic */ AAnYcst(RFQ3AA8 rfq3aa8, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(rfq3aa8, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2);
        }
    }
}
