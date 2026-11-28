package p444of;

import Fe.AAnYcst;
import Vn.GlDZha1l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.transaction.ExtraDataPlugin;
import net.one97.paytm.pluginupi.common.model.transaction.SourcePayment;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.deeplink.DeeplinkPaymentModel;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class N1vNRFSd {
    public final LNd998w aXYSYCVY;
    public final XbU7b dUI84;
    public final RFQ3AA8 eLbhX59K;
    public final AAnYcst eszJ2B0a;
    public final GU39Hcg ivfTYNl;
    public final MY3jR osx7Pl0E;
    public final W7Cnq5 zDWsfFRp;

    public N1vNRFSd(AAnYcst deduplicator, LNd998w reorderer, RFQ3AA8 identifierAssigner, W7Cnq5 selfInstrumentFilter, GU39Hcg updateDestinationInstrument, MY3jR addBankInstrumentUseCase, XbU7b profileToCombinationConverter) {
        Intrinsics.checkNotNullParameter(deduplicator, "deduplicator");
        Intrinsics.checkNotNullParameter(reorderer, "reorderer");
        Intrinsics.checkNotNullParameter(identifierAssigner, "identifierAssigner");
        Intrinsics.checkNotNullParameter(selfInstrumentFilter, "selfInstrumentFilter");
        Intrinsics.checkNotNullParameter(updateDestinationInstrument, "updateDestinationInstrument");
        Intrinsics.checkNotNullParameter(addBankInstrumentUseCase, "addBankInstrumentUseCase");
        Intrinsics.checkNotNullParameter(profileToCombinationConverter, "profileToCombinationConverter");
        this.eszJ2B0a = deduplicator;
        this.aXYSYCVY = reorderer;
        this.eLbhX59K = identifierAssigner;
        this.zDWsfFRp = selfInstrumentFilter;
        this.ivfTYNl = updateDestinationInstrument;
        this.osx7Pl0E = addBankInstrumentUseCase;
        this.dUI84 = profileToCombinationConverter;
    }

    public final boolean aXYSYCVY(PaymentBaseClass baseClass) {
        Boolean isFromGalleryScan;
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        ExtraDataPlugin extraDataPlugin = baseClass.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
        if (extraDataPlugin != null ? extraDataPlugin.isGalleryScan() : false) {
            return true;
        }
        ScanPaymentModelClass scanPaymentModelClass = baseClass instanceof ScanPaymentModelClass ? (ScanPaymentModelClass) baseClass : null;
        return (scanPaymentModelClass == null || (isFromGalleryScan = scanPaymentModelClass.getIsFromGalleryScan()) == null) ? false : isFromGalleryScan.booleanValue();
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
    public final Object eszJ2B0a(List list, PaymentBaseClass paymentBaseClass, ArrayList arrayList, ArrayList arrayList2, String str, Continuation continuation) {
        PaymentInstrumentItem selectedReceiverInstrument;
        AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
        Pair pair = TuplesKt.to("rawInstrumentCount", Boxing.boxInt(list.size()));
        Pair pair2 = TuplesKt.to("mccBlockCount", Boxing.boxInt(arrayList.size()));
        SourcePayment sourcePaymentEszJ2B0a = null;
        pspName = null;
        String pspName = null;
        DeeplinkPaymentModel deeplinkPaymentModel = paymentBaseClass instanceof DeeplinkPaymentModel ? (DeeplinkPaymentModel) paymentBaseClass : null;
        aAnYcst.osx7Pl0E("MT_SDK", "fallback_instrument_list_started", pair, pair2, TuplesKt.to("isSelfTransfer", Boxing.boxBoolean(deeplinkPaymentModel != null && deeplinkPaymentModel.ceTXybVl())));
        List listEszJ2B0a = this.eLbhX59K.eszJ2B0a(this.aXYSYCVY.eszJ2B0a(this.eszJ2B0a.eszJ2B0a(list, paymentBaseClass, arrayList), arrayList2));
        W7Cnq5 w7Cnq5 = this.zDWsfFRp;
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        p291jf.N1vNRFSd n1vNRFSdEszJ2B0a = w7Cnq5.eszJ2B0a(listEszJ2B0a, instrumentData != null ? instrumentData.getReceiverAccountRefId() : null);
        DeeplinkPaymentModel deeplinkPaymentModel2 = paymentBaseClass instanceof DeeplinkPaymentModel ? (DeeplinkPaymentModel) paymentBaseClass : null;
        if (deeplinkPaymentModel2 != null && deeplinkPaymentModel2.ceTXybVl()) {
            this.ivfTYNl.eszJ2B0a(paymentBaseClass, n1vNRFSdEszJ2B0a.aXYSYCVY());
        }
        CollectPaymentModelClass collectPaymentModelClass = paymentBaseClass instanceof CollectPaymentModelClass ? (CollectPaymentModelClass) paymentBaseClass : null;
        if (!(collectPaymentModelClass != null ? Intrinsics.areEqual(collectPaymentModelClass.getIsMandateAFA(), Boxing.boxBoolean(true)) : false)) {
            GlDZha1l glDZha1l = GlDZha1l.eszJ2B0a;
            String str2 = str + "&source=" + glDZha1l.rrOpSI() + "&srcVal=" + glDZha1l.rrOpSI();
            if (paymentBaseClass.ceTXybVl()) {
                InstrumentData instrumentData2 = paymentBaseClass.getInstrumentData();
                if (instrumentData2 != null && (selectedReceiverInstrument = instrumentData2.getSelectedReceiverInstrument()) != null) {
                    pspName = selectedReceiverInstrument.getPspName();
                }
                str2 = str2 + "&psp=" + pspName;
            }
            sourcePaymentEszJ2B0a = this.osx7Pl0E.eszJ2B0a(str2);
        }
        Object objEszJ2B0a = this.dUI84.eszJ2B0a(n1vNRFSdEszJ2B0a.eszJ2B0a(), paymentBaseClass, sourcePaymentEszJ2B0a, aXYSYCVY(paymentBaseClass));
        aAnYcst.osx7Pl0E("MT_SDK", "fallback_instrument_list_completed", TuplesKt.to("nonSelfInstrumentCount", Boxing.boxInt(n1vNRFSdEszJ2B0a.eszJ2B0a().size())));
        return objEszJ2B0a;
    }
}
