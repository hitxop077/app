package net.one97.paytm.passbook.ptl.domain;

import Ac.HicDZW;
import com.google.gson.Gson;
import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.eventflux.sdk.N1vNRFSd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.passbook.OfflineTransactionStatusUIUpdate;
import net.one97.paytm.eventflux.model.passbook.OfflineTransactionStatusUpdate;
import net.one97.paytm.passbook.caching.db.uthListing.relation.OfflineTxnStatusModel;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.QChIE25g;
import p289jd.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 {
    public final net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aXYSYCVY;
    public final UjGBKKw eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ OfflineTxnStatusModel $offlineModel;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ RFQ3AA8 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(OfflineTxnStatusModel offlineTxnStatusModel, RFQ3AA8 rfq3aa8, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$offlineModel = offlineTxnStatusModel;
            this.this$0 = rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$offlineModel, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Bv3FS bv3FSEszJ2B0a;
            RFQ3AA8 rfq3aa8;
            OfflineTxnStatusModel offlineTxnStatusModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                OfflineTxnStatusModel offlineTxnStatusModel2 = this.$offlineModel;
                if (offlineTxnStatusModel2 != null && (bv3FSEszJ2B0a = Yg.MY3jR.eszJ2B0a(offlineTxnStatusModel2)) != null) {
                    rfq3aa8 = this.this$0;
                    OfflineTxnStatusModel offlineTxnStatusModel3 = this.$offlineModel;
                    bv3FSEszJ2B0a.toString();
                    net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcst = rfq3aa8.aXYSYCVY;
                    String txnID = offlineTxnStatusModel3.getTxnID();
                    if (txnID == null) {
                        txnID = "";
                    }
                    String key = bv3FSEszJ2B0a.getKey();
                    String message = offlineTxnStatusModel3.getMessage();
                    String responseCode = offlineTxnStatusModel3.getResponseCode();
                    this.L$0 = rfq3aa8;
                    this.L$1 = offlineTxnStatusModel3;
                    this.label = 1;
                    obj = aAnYcst.m7KrVcu(txnID, key, message, responseCode, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    offlineTxnStatusModel = offlineTxnStatusModel3;
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            offlineTxnStatusModel = (OfflineTxnStatusModel) this.L$1;
            rfq3aa8 = (RFQ3AA8) this.L$0;
            ResultKt.throwOnFailure(obj);
            Integer num = (Integer) obj;
            boolean z10 = num != null && num.intValue() > 0;
            if (z10) {
                rfq3aa8.osx7Pl0E(offlineTxnStatusModel.getTxnID());
            }
            p657vh.MY3jR mY3jR = p657vh.MY3jR.eszJ2B0a;
            String txnID2 = offlineTxnStatusModel.getTxnID();
            mY3jR.aXYSYCVY(txnID2 != null ? txnID2 : "", z10);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public RFQ3AA8(UjGBKKw dispatcherIo, net.one97.paytm.passbook.caching.db.uthListing.AAnYcst uthListingCacheInstance) {
        Intrinsics.checkNotNullParameter(dispatcherIo, "dispatcherIo");
        Intrinsics.checkNotNullParameter(uthListingCacheInstance, "uthListingCacheInstance");
        this.eszJ2B0a = dispatcherIo;
        this.aXYSYCVY = uthListingCacheInstance;
    }

    public final void eLbhX59K(GU39Hcg gU39Hcg) {
        String txnID;
        String responseCode;
        try {
            OfflineTransactionStatusUpdate offlineTransactionStatusUpdate = gU39Hcg instanceof OfflineTransactionStatusUpdate ? (OfflineTransactionStatusUpdate) gU39Hcg : null;
            String str = (offlineTransactionStatusUpdate != null ? offlineTransactionStatusUpdate.getJsonString() : null);
            OfflineTxnStatusModel offlineTxnStatusModelIvfTYNl = ivfTYNl(str);
            p657vh.MY3jR mY3jR = p657vh.MY3jR.eszJ2B0a;
            String str2 = "";
            if (offlineTxnStatusModelIvfTYNl == null || (txnID = offlineTxnStatusModelIvfTYNl.getTxnID()) == null) {
                txnID = "";
            }
            if (offlineTxnStatusModelIvfTYNl != null && (responseCode = offlineTxnStatusModelIvfTYNl.getResponseCode()) != null) {
                str2 = responseCode;
            }
            mY3jR.eszJ2B0a(txnID, str2, str);
            boolean zZDWsfFRp = zDWsfFRp(offlineTxnStatusModelIvfTYNl);
            Objects.toString(offlineTxnStatusModelIvfTYNl);
            if (zZDWsfFRp) {
                Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(this.eszJ2B0a), null, null, new MY3jR(offlineTxnStatusModelIvfTYNl, this, null), 3, null);
            }
        } catch (Exception e10) {
            e10.getLocalizedMessage();
            HicDZW.zDWsfFRp(e10);
        }
    }

    public final OfflineTxnStatusModel ivfTYNl(String str) {
        try {
            return (OfflineTxnStatusModel) new Gson().fromJson(str, OfflineTxnStatusModel.class);
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            return null;
        }
    }

    public final void osx7Pl0E(String str) {
        N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
        QChIE25g.MY3jR mY3jR = QChIE25g.MY3jR.njNibPNp;
        EventType eventType = EventType.PASSBOOK_OFFLINE_TRANSACTION_STATUS_UI_EVENT;
        n1vNRFSd.yxejkub(mY3jR, CollectionsKt.arrayListOf(eventType));
        n1vNRFSd.uTIfLNK0(mY3jR, eventType, new OfflineTransactionStatusUIUpdate(str));
        n1vNRFSd.bsO5Vo(mY3jR);
    }

    public final boolean zDWsfFRp(OfflineTxnStatusModel offlineTxnStatusModel) {
        String str;
        String txnID;
        String txnID2;
        try {
            List listSplit$default = StringsKt.split$default((CharSequence) GTMLoader.eszJ2B0a.oG3PNj(), new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                String upperCase = StringsKt.trim((CharSequence) it2.next()).toString().toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                arrayList.add(upperCase);
            }
            Set set = CollectionsKt.toSet(arrayList);
            if (!GTMLoader.eszJ2B0a.mtvoSHYx()) {
                str = "gtm_disabled";
            } else if (offlineTxnStatusModel == null || (txnID = offlineTxnStatusModel.getTxnID()) == null || StringsKt.isBlank(txnID)) {
                str = "invalid_model";
            } else {
                String status = offlineTxnStatusModel.getStatus();
                if (status == null || StringsKt.isBlank(status)) {
                    str = "invalid_status";
                } else {
                    String responseCode = offlineTxnStatusModel.getResponseCode();
                    if (responseCode == null || StringsKt.isBlank(responseCode)) {
                        str = "invalid_resp_code";
                    } else {
                        String upperCase2 = offlineTxnStatusModel.getResponseCode().toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                        str = !set.contains(upperCase2) ? "resp_code_not_matched" : null;
                    }
                }
            }
            boolean z10 = str == null;
            p657vh.MY3jR mY3jR = p657vh.MY3jR.eszJ2B0a;
            if (offlineTxnStatusModel == null || (txnID2 = offlineTxnStatusModel.getTxnID()) == null) {
                txnID2 = "";
            }
            mY3jR.dUI84(txnID2, z10, str);
            return z10;
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            return false;
        }
    }
}
