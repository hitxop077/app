package If;

import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.eventflux.model.PassbookEventFluxGenericModel;
import net.one97.paytm.moneytransfer.NUIvmoc;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.postpaymentsdk.model.p002enum.PPSTxnChannel;
import p289jd.Bv3FS;
import p289jd.PassbookEventFluxBankModel;
import p289jd.SFMiYa;
import p289jd.UTHInstrument;
import p289jd.VI3TfJlk;
import p289jd.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class GU39Hcg {
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: If.W7Cnq5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(GU39Hcg.aXYSYCVY());
        }
    });
    public static final int eLbhX59K = 8;

    public static final int aXYSYCVY() {
        return UhFXwfhx.pOWyalWZ.q1ORKN().qIFPdAS();
    }

    public final void dUI84(PassbookEventFluxGenericModel contract) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        try {
            new Gson().toJson(contract);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        net.one97.paytm.pluginupi.eventflux.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp;
        gU39Hcg.uTIfLNK0();
        gU39Hcg.zDWsfFRp(contract);
    }

    public final int eLbhX59K() {
        return ((Number) aXYSYCVY.getValue()).intValue();
    }

    public final boolean ivfTYNl(Hf.RFQ3AA8 uTHParamsModel, long j10, String payerName) {
        Intrinsics.checkNotNullParameter(uTHParamsModel, "uTHParamsModel");
        Intrinsics.checkNotNullParameter(payerName, "payerName");
        return (StringsKt.isBlank(uTHParamsModel.getAmount()) || StringsKt.isBlank(uTHParamsModel.getTxnID()) || StringsKt.isBlank(uTHParamsModel.getReceiverName()) || StringsKt.isBlank(payerName) || j10 < 0 || uTHParamsModel.getInstrumentType() == null) ? false : true;
    }

    public final PassbookEventFluxGenericModel osx7Pl0E(Hf.RFQ3AA8 offlineEventModel, long j10, String payerName, Bv3FS txnStatusKey, String str, List instrumentList) {
        Intrinsics.checkNotNullParameter(offlineEventModel, "offlineEventModel");
        Intrinsics.checkNotNullParameter(payerName, "payerName");
        Intrinsics.checkNotNullParameter(txnStatusKey, "txnStatusKey");
        Intrinsics.checkNotNullParameter(instrumentList, "instrumentList");
        Integer numValueOf = null;
        try {
            new Gson().toJson(offlineEventModel);
            if (Intrinsics.areEqual(((UTHInstrument) instrumentList.get(0)).getUthInstrumentType(), VI3TfJlk.N1vNRFSd.eszJ2B0a)) {
                numValueOf = Integer.valueOf(NUIvmoc.ic_upi_lite);
            }
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        Integer num = numValueOf;
        int iZDWsfFRp = zDWsfFRp(offlineEventModel);
        String amount = offlineEventModel.getAmount();
        String txnID = offlineEventModel.getTxnID();
        String receiverName = offlineEventModel.getReceiverName();
        String receiverPhoneNo = offlineEventModel.getReceiverPhoneNo();
        VVpVRy vVpVRy = VVpVRy.TXN_INDICATOR_DEBIT;
        SFMiYa sFMiYa = SFMiYa.DEFAULT;
        String receiverVPA = offlineEventModel.getReceiverVPA();
        String senderVPA = offlineEventModel.getSenderVPA();
        net.one97.paytm.eventflux.model.MY3jR.AAnYcst aAnYcst = new net.one97.paytm.eventflux.model.MY3jR.AAnYcst(eLbhX59K());
        String instrumentImgUrl = offlineEventModel.getInstrumentImgUrl();
        String receiverImgUrl = offlineEventModel.getReceiverImgUrl();
        boolean zIsSelfTransfer = offlineEventModel.isSelfTransfer();
        PassbookEventFluxBankModel receiverBankDetails = offlineEventModel.getReceiverBankDetails();
        String receiverIdentifier = offlineEventModel.getReceiverIdentifier();
        String receiverType = offlineEventModel.getReceiverType();
        return new PassbookEventFluxGenericModel(txnStatusKey, amount, instrumentList, instrumentImgUrl, num, j10, txnID, receiverName, receiverPhoneNo, receiverImgUrl, receiverVPA, payerName, senderVPA, vVpVRy, sFMiYa, aAnYcst, str, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, null, offlineEventModel.getTxnNote(), null, zIsSelfTransfer, receiverType, receiverIdentifier, receiverBankDetails, Integer.valueOf(iZDWsfFRp), 1310720, null);
    }

    public final int zDWsfFRp(Hf.RFQ3AA8 offlineEventModel) {
        Intrinsics.checkNotNullParameter(offlineEventModel, "offlineEventModel");
        if (offlineEventModel.isInternationalTxn()) {
            return 55;
        }
        return offlineEventModel.getTxnChannel() == PPSTxnChannel.P2M ? 4 : 1;
    }
}
