package net.one97.paytm.passbook.ptl.domain;

import Ac.HicDZW;
import Hg.SecondPartyBankDetail;
import Hg.SecondPartyInfo;
import Mg.LksRT6;
import Mg.PaymentHistoryTransactionItems;
import com.paytm.eventflux.sdk.GU39Hcg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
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
import net.one97.paytm.eventflux.model.PassbookEventFluxGenericModel;
import net.one97.paytm.passbook.caching.db.uthListing.ROakya;
import net.one97.paytm.passbook.caching.db.uthListing.UthInstrumentEntity;
import net.one97.paytm.passbook.utility.GTMLoader;
import p289jd.PassbookEventFluxBankModel;
import p289jd.SFMiYa;
import p289jd.UTHInstrument;
import p289jd.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w {
    public final net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aXYSYCVY;
    public final UjGBKKw eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ GU39Hcg $data;
        final /* synthetic */ List<UthInstrumentEntity> $dataToBeInsertedInUthInstrumentEntity;
        final /* synthetic */ ROakya $dataToBeInsertedInUthListingDB;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(ROakya rOakya, List<UthInstrumentEntity> list, GU39Hcg gU39Hcg, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$dataToBeInsertedInUthListingDB = rOakya;
            this.$dataToBeInsertedInUthInstrumentEntity = list;
            this.$data = gU39Hcg;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new MY3jR(this.$dataToBeInsertedInUthListingDB, this.$dataToBeInsertedInUthInstrumentEntity, this.$data, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcst = LNd998w.this.aXYSYCVY;
                ROakya rOakya = this.$dataToBeInsertedInUthListingDB;
                List<UthInstrumentEntity> list = this.$dataToBeInsertedInUthInstrumentEntity;
                this.label = 1;
                obj = aAnYcst.ydGaB1bU(rOakya, list, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List list2 = (List) obj;
            if (list2 == null || list2.isEmpty()) {
                p686wh.MY3jR.eszJ2B0a.eszJ2B0a((PassbookEventFluxGenericModel) this.$data);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public LNd998w(UjGBKKw dispatcherIo, net.one97.paytm.passbook.caching.db.uthListing.AAnYcst uthListingCacheInstance) {
        Intrinsics.checkNotNullParameter(dispatcherIo, "dispatcherIo");
        Intrinsics.checkNotNullParameter(uthListingCacheInstance, "uthListingCacheInstance");
        this.eszJ2B0a = dispatcherIo;
        this.aXYSYCVY = uthListingCacheInstance;
    }

    public final List aXYSYCVY(List list, String str) {
        String str2;
        if (list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            VI3TfJlk uthInstrumentType = ((UTHInstrument) it2.next()).getUthInstrumentType();
            if (Intrinsics.areEqual(uthInstrumentType, VI3TfJlk.MY3jR.eszJ2B0a)) {
                arrayList.add(new LksRT6(Integer.valueOf(uthInstrumentType.eszJ2B0a()), uthInstrumentType.aXYSYCVY(), null, null, str, null, 40, null));
            } else if (uthInstrumentType instanceof VI3TfJlk.AAnYcst) {
                VI3TfJlk.AAnYcst aAnYcst = (VI3TfJlk.AAnYcst) uthInstrumentType;
                Integer numValueOf = Integer.valueOf(aAnYcst.eszJ2B0a());
                Integer numAXYSYCVY = aAnYcst.aXYSYCVY();
                if (aAnYcst.eLbhX59K().length() >= 4) {
                    String strSubstring = aAnYcst.eLbhX59K().substring(aAnYcst.eLbhX59K().length() - 4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    str2 = strSubstring + "_" + aAnYcst.zDWsfFRp();
                } else {
                    str2 = null;
                }
                arrayList.add(new LksRT6(numValueOf, numAXYSYCVY, str2, aAnYcst.ivfTYNl().getAccountName(), str, null, 32, null));
            } else if (uthInstrumentType instanceof VI3TfJlk.LNd998w) {
                VI3TfJlk.LNd998w lNd998w = (VI3TfJlk.LNd998w) uthInstrumentType;
                arrayList.add(new LksRT6(Integer.valueOf(lNd998w.eszJ2B0a()), lNd998w.aXYSYCVY(), lNd998w.eLbhX59K(), null, str, null, 40, null));
            } else if (Intrinsics.areEqual(uthInstrumentType, VI3TfJlk.N1vNRFSd.eszJ2B0a)) {
                arrayList.add(new LksRT6(Integer.valueOf(uthInstrumentType.eszJ2B0a()), uthInstrumentType.aXYSYCVY(), null, null, str, null, 40, null));
            } else if (Intrinsics.areEqual(uthInstrumentType, VI3TfJlk.RFQ3AA8.eszJ2B0a)) {
                arrayList.add(new LksRT6(Integer.valueOf(uthInstrumentType.eszJ2B0a()), uthInstrumentType.aXYSYCVY(), null, null, str, null, 40, null));
            }
        }
        return arrayList;
    }

    public final void eLbhX59K(GU39Hcg gU39Hcg) {
        try {
            PassbookEventFluxGenericModel passbookEventFluxGenericModel = gU39Hcg instanceof PassbookEventFluxGenericModel ? (PassbookEventFluxGenericModel) gU39Hcg : null;
            if (passbookEventFluxGenericModel == null) {
                p686wh.MY3jR.eszJ2B0a.aXYSYCVY();
            } else if (ivfTYNl(passbookEventFluxGenericModel)) {
                PaymentHistoryTransactionItems paymentHistoryTransactionItemsZDWsfFRp = zDWsfFRp(passbookEventFluxGenericModel);
                Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(this.eszJ2B0a), null, null, new MY3jR(Zg.AAnYcst.eszJ2B0a.eszJ2B0a(paymentHistoryTransactionItemsZDWsfFRp), Zg.MY3jR.eszJ2B0a.eszJ2B0a(paymentHistoryTransactionItemsZDWsfFRp), gU39Hcg, null), 3, null);
            }
        } catch (Exception e10) {
            e10.getLocalizedMessage();
        }
    }

    public final boolean ivfTYNl(PassbookEventFluxGenericModel passbookEventFluxGenericModel) {
        boolean zContains = StringsKt.split$default((CharSequence) GTMLoader.eszJ2B0a.bzHsCEa(), new String[]{","}, false, 0, 6, (Object) null).contains(passbookEventFluxGenericModel.getVerticalId().name());
        if (StringsKt.isBlank(passbookEventFluxGenericModel.getAmount())) {
            zContains = false;
        }
        try {
            Double.parseDouble(passbookEventFluxGenericModel.getAmount());
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            zContains = false;
        }
        if (StringsKt.isBlank(passbookEventFluxGenericModel.getTxnId())) {
            zContains = false;
        }
        if (StringsKt.isBlank(passbookEventFluxGenericModel.getSecondPartyName())) {
            zContains = false;
        }
        if (StringsKt.isBlank(passbookEventFluxGenericModel.getFirstPartyName())) {
            zContains = false;
        }
        if (passbookEventFluxGenericModel.getTxnDate() < 0) {
            zContains = false;
        }
        if (passbookEventFluxGenericModel.getUthInstrumentList().isEmpty()) {
            return false;
        }
        return zContains;
    }

    public final PaymentHistoryTransactionItems zDWsfFRp(PassbookEventFluxGenericModel passbookEventFluxGenericModel) {
        Object next;
        Double doubleOrNull = StringsKt.toDoubleOrNull(passbookEventFluxGenericModel.getAmount());
        Integer intOrNull = StringsKt.toIntOrNull(passbookEventFluxGenericModel.getTxnIndicator().getIndicator());
        String secondPartyIdentifier = passbookEventFluxGenericModel.getSecondPartyIdentifier();
        String secondPartyName = passbookEventFluxGenericModel.getSecondPartyName();
        String secondPartyVpa = passbookEventFluxGenericModel.getSecondPartyVpa();
        String secondPartyImgUrl = passbookEventFluxGenericModel.getSecondPartyImgUrl();
        String secondPartyPhone = passbookEventFluxGenericModel.getSecondPartyPhone();
        PassbookEventFluxBankModel secondPartyBankDetail = passbookEventFluxGenericModel.getSecondPartyBankDetail();
        String logo = secondPartyBankDetail != null ? secondPartyBankDetail.getLogo() : null;
        PassbookEventFluxBankModel secondPartyBankDetail2 = passbookEventFluxGenericModel.getSecondPartyBankDetail();
        String name = secondPartyBankDetail2 != null ? secondPartyBankDetail2.getName() : null;
        PassbookEventFluxBankModel secondPartyBankDetail3 = passbookEventFluxGenericModel.getSecondPartyBankDetail();
        SecondPartyInfo secondPartyInfo = new SecondPartyInfo(secondPartyImgUrl, null, secondPartyName, secondPartyIdentifier, null, secondPartyPhone, null, new SecondPartyBankDetail(logo, name, secondPartyBankDetail3 != null ? secondPartyBankDetail3.getAccountNumber() : null), secondPartyVpa, 82, null);
        Hg.HicDZW hicDZW = new Hg.HicDZW(passbookEventFluxGenericModel.getFirstPartyName(), passbookEventFluxGenericModel.getFirstPartyVpa());
        String txnId = passbookEventFluxGenericModel.getTxnId();
        SFMiYa txnMode = passbookEventFluxGenericModel.getTxnMode();
        int mode = txnMode != null ? txnMode.getMode() : 0;
        Integer intOrNull2 = StringsKt.toIntOrNull(passbookEventFluxGenericModel.getStatusKey().getKey());
        String txnId2 = passbookEventFluxGenericModel.getTxnId();
        long txnDate = passbookEventFluxGenericModel.getTxnDate();
        String message = passbookEventFluxGenericModel.getMessage();
        net.one97.paytm.eventflux.model.MY3jR dedupeCategory = passbookEventFluxGenericModel.getDedupeCategory();
        int iEszJ2B0a = dedupeCategory != null ? dedupeCategory.eszJ2B0a() : 0;
        net.one97.paytm.eventflux.model.MY3jR dedupeCategory2 = passbookEventFluxGenericModel.getDedupeCategory();
        int iAXYSYCVY = -1;
        if (!Intrinsics.areEqual(dedupeCategory2, net.one97.paytm.eventflux.model.MY3jR.RFQ3AA8.aXYSYCVY) && !Intrinsics.areEqual(dedupeCategory2, net.one97.paytm.eventflux.model.MY3jR.C1623MY3jR.aXYSYCVY)) {
            if (dedupeCategory2 instanceof net.one97.paytm.eventflux.model.MY3jR.AAnYcst) {
                net.one97.paytm.eventflux.model.MY3jR dedupeCategory3 = passbookEventFluxGenericModel.getDedupeCategory();
                Intrinsics.checkNotNull(dedupeCategory3, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.DedupeCategory.RemoveWithAPIResponseAfterTimeInterval");
                iAXYSYCVY = ((net.one97.paytm.eventflux.model.MY3jR.AAnYcst) dedupeCategory3).aXYSYCVY();
            } else if (dedupeCategory2 != null) {
                throw new NoWhenBranchMatchedException();
            }
        }
        String strName = passbookEventFluxGenericModel.getVerticalId().name();
        String metaData = passbookEventFluxGenericModel.getMetaData();
        Integer instrumentResId = passbookEventFluxGenericModel.getInstrumentResId();
        List listAXYSYCVY = aXYSYCVY(passbookEventFluxGenericModel.getUthInstrumentList(), passbookEventFluxGenericModel.getInstrumentImgUrl());
        Iterator<T> it2 = passbookEventFluxGenericModel.getUthInstrumentList().iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            String errorCode = ((UTHInstrument) next).getErrorCode();
            if (errorCode != null && errorCode.length() > 0) {
                break;
            }
        }
        UTHInstrument uTHInstrument = (UTHInstrument) next;
        return new PaymentHistoryTransactionItems(doubleOrNull, intOrNull, secondPartyInfo, intOrNull2, null, txnId2, Long.valueOf(txnDate), txnId, "UPI", null, null, null, null, listAXYSYCVY, null, Boolean.valueOf(passbookEventFluxGenericModel.isSelfTransfer()), null, null, null, passbookEventFluxGenericModel.getRepeatPaymentUrl(), passbookEventFluxGenericModel.getTxnType(), uTHInstrument != null ? uTHInstrument.getErrorCode() : null, passbookEventFluxGenericModel.getRemarks(), false, null, null, false, false, false, null, iEszJ2B0a, Integer.valueOf(iAXYSYCVY), mode, hicDZW, message, null, instrumentResId, strName, metaData, false, 1065836048, 136, null);
    }
}
