package net.one97.paytm.moneytransfer.eas.helper;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.moneytransfer.eas.model.BeneficiaryContactPaymentModel;
import net.one97.paytm.moneytransfer.eas.view.activity.MTEnterAmountActivity;
import net.one97.paytm.pluginupi.common.model.transaction.ExtraDataPlugin;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public static /* synthetic */ void dUI84(LNd998w lNd998w, Context context, IJRDataModel iJRDataModel, net.one97.paytm.upi.transaction.common.models.GU39Hcg gU39Hcg, MPCChatSourceTracker mPCChatSourceTracker, Integer num, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            mPCChatSourceTracker = null;
        }
        if ((i10 & 16) != 0) {
            num = null;
        }
        lNd998w.osx7Pl0E(context, iJRDataModel, gU39Hcg, mPCChatSourceTracker, num);
    }

    public static /* synthetic */ void zDWsfFRp(LNd998w lNd998w, Context context, PaymentBaseClass paymentBaseClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg gU39Hcg, MPCChatSourceTracker mPCChatSourceTracker, Bundle bundle, boolean z10, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        if ((i10 & 32) != 0) {
            z10 = false;
        }
        lNd998w.eLbhX59K(context, paymentBaseClass, gU39Hcg, mPCChatSourceTracker, bundle2, z10);
    }

    public final void aXYSYCVY(Context context, PaymentBaseClass paymentBaseClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg enterAmountFlow, MPCChatSourceTracker mPCChatSourceTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterAmountFlow, "enterAmountFlow");
        zDWsfFRp(this, context, paymentBaseClass, enterAmountFlow, mPCChatSourceTracker, null, false, 48, null);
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
    public final void eLbhX59K(Context context, PaymentBaseClass paymentBaseClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg enterAmountFlow, MPCChatSourceTracker mPCChatSourceTracker, Bundle bundle, boolean z10) {
        ExtraDataPlugin extraDataPluginYxejkub;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterAmountFlow, "enterAmountFlow");
        if (!Intrinsics.areEqual(enterAmountFlow, net.one97.paytm.upi.transaction.common.models.GU39Hcg.VVpVRy.INSTANCE) && !Intrinsics.areEqual(enterAmountFlow, net.one97.paytm.upi.transaction.common.models.GU39Hcg.LNd998w.INSTANCE)) {
            net.one97.paytm.upi.transaction.common.models.GU39Hcg.MY3jR mY3jR = net.one97.paytm.upi.transaction.common.models.GU39Hcg.MY3jR.INSTANCE;
            if (!Intrinsics.areEqual(enterAmountFlow, mY3jR)) {
                if (Intrinsics.areEqual(enterAmountFlow, net.one97.paytm.upi.transaction.common.models.GU39Hcg.HicDZW.INSTANCE)) {
                    if (bundle == null || mPCChatSourceTracker == null) {
                        N1vNRFSd.aXYSYCVY("invalid data to start EAS for Post Txn flow");
                        return;
                    }
                    Intent intentELbhX59K = MTEnterAmountActivity.INSTANCE.eLbhX59K(context, enterAmountFlow, null, mPCChatSourceTracker, bundle);
                    intentELbhX59K.setFlags(805306368);
                    context.startActivity(intentELbhX59K);
                    return;
                }
                net.one97.paytm.upi.transaction.common.models.GU39Hcg.AAnYcst aAnYcst = net.one97.paytm.upi.transaction.common.models.GU39Hcg.AAnYcst.INSTANCE;
                if (Intrinsics.areEqual(enterAmountFlow, aAnYcst)) {
                    GU39Hcg.eszJ2B0a.jAM6dcNA();
                    CollectPaymentModelClass collectPaymentModelClass = paymentBaseClass instanceof CollectPaymentModelClass ? (CollectPaymentModelClass) paymentBaseClass : null;
                    if (collectPaymentModelClass != null) {
                        Intent intentDUI84 = MTEnterAmountActivity.INSTANCE.dUI84(context, aAnYcst, collectPaymentModelClass, mPCChatSourceTracker == null ? UpiUtilsKT.d3penA(UpiUtilsKT.eszJ2B0a, null, null, null, 7, null) : mPCChatSourceTracker);
                        intentDUI84.putExtra(p497q7.SFMiYa.EXTRA_INTENT_UPI_IS_SELF, z10);
                        ((Activity) context).startActivityForResult(intentDUI84, p497q7.SFMiYa.REQUEST_CODE_GRID_FILTERS);
                        return;
                    }
                    return;
                }
                net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH jqavh = net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE;
                if (Intrinsics.areEqual(enterAmountFlow, jqavh)) {
                    if (mPCChatSourceTracker == null || paymentBaseClass == null) {
                        return;
                    }
                    Intent intentZDWsfFRp = MTEnterAmountActivity.Companion.zDWsfFRp(MTEnterAmountActivity.INSTANCE, context, jqavh, paymentBaseClass, mPCChatSourceTracker, null, 16, null);
                    ScanPaymentModelClass scanPaymentModelClass = paymentBaseClass instanceof ScanPaymentModelClass ? (ScanPaymentModelClass) paymentBaseClass : null;
                    Boolean boolMdZSo = scanPaymentModelClass != null ? scanPaymentModelClass.getIsReferrerFlow() : null;
                    if (boolMdZSo != null) {
                        intentZDWsfFRp.putExtra("key_is_referrel_flow", boolMdZSo.booleanValue());
                    }
                    intentZDWsfFRp.setFlags(537001984);
                    context.startActivity(intentZDWsfFRp);
                    return;
                }
                if (!Intrinsics.areEqual(enterAmountFlow, mY3jR)) {
                    N1vNRFSd.aXYSYCVY("unexpected combination of parameters to start EAS");
                    return;
                }
                if (mPCChatSourceTracker != null) {
                    if (paymentBaseClass != null && (extraDataPluginYxejkub = paymentBaseClass.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String()) != null) {
                        extraDataPluginYxejkub.getRefId();
                    }
                    MTEnterAmountActivity.Companion companion = MTEnterAmountActivity.INSTANCE;
                    Intrinsics.checkNotNull(paymentBaseClass, "null cannot be cast to non-null type net.one97.paytm.moneytransfer.eas.model.BeneficiaryContactPaymentModel");
                    MTEnterAmountActivity.Companion.q1ORKN(companion, context, enterAmountFlow, (BeneficiaryContactPaymentModel) paymentBaseClass, mPCChatSourceTracker, null, 16, null);
                    return;
                }
                return;
            }
        }
        if (mPCChatSourceTracker != null) {
            MTEnterAmountActivity.Companion companion2 = MTEnterAmountActivity.INSTANCE;
            Intrinsics.checkNotNull(paymentBaseClass, "null cannot be cast to non-null type net.one97.paytm.moneytransfer.eas.model.BeneficiaryContactPaymentModel");
            MTEnterAmountActivity.Companion.q1ORKN(companion2, context, enterAmountFlow, (BeneficiaryContactPaymentModel) paymentBaseClass, mPCChatSourceTracker, null, 16, null);
        }
    }

    public final Intent eszJ2B0a(Context context, net.one97.paytm.upi.transaction.common.models.GU39Hcg enterAmountFlow, MPCChatSourceTracker mPCChatSourceTracker, PaymentBaseClass paymentBaseClass) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterAmountFlow, "enterAmountFlow");
        net.one97.paytm.upi.transaction.common.models.GU39Hcg.RFQ3AA8 rfq3aa8 = net.one97.paytm.upi.transaction.common.models.GU39Hcg.RFQ3AA8.INSTANCE;
        if (Intrinsics.areEqual(enterAmountFlow, rfq3aa8)) {
            MTEnterAmountActivity.Companion companion = MTEnterAmountActivity.INSTANCE;
            if (mPCChatSourceTracker == null) {
                mPCChatSourceTracker = UpiUtilsKT.d3penA(UpiUtilsKT.eszJ2B0a, null, null, null, 7, null);
            }
            return MTEnterAmountActivity.Companion.aXYSYCVY(companion, context, null, rfq3aa8, mPCChatSourceTracker, null, 16, null);
        }
        if (!Intrinsics.areEqual(enterAmountFlow, net.one97.paytm.upi.transaction.common.models.GU39Hcg.N1vNRFSd.INSTANCE)) {
            N1vNRFSd.aXYSYCVY("unexpected combination of parameters to provide intent");
            return MTEnterAmountActivity.INSTANCE.rjljd6i(context);
        }
        IntentPaymentModelClass intentPaymentModelClass = paymentBaseClass instanceof IntentPaymentModelClass ? (IntentPaymentModelClass) paymentBaseClass : null;
        if (intentPaymentModelClass != null) {
            return MTEnterAmountActivity.INSTANCE.zPJpxWz(context, intentPaymentModelClass, mPCChatSourceTracker);
        }
        N1vNRFSd.aXYSYCVY("unexpected combination of parameters to provide intent");
        return MTEnterAmountActivity.INSTANCE.rjljd6i(context);
    }

    public final void ivfTYNl(Context context, IJRDataModel model, net.one97.paytm.upi.transaction.common.models.GU39Hcg flow) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(flow, "flow");
        dUI84(this, context, model, flow, null, null, 24, null);
    }

    public final void osx7Pl0E(Context context, IJRDataModel model, net.one97.paytm.upi.transaction.common.models.GU39Hcg flow, MPCChatSourceTracker mPCChatSourceTracker, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(flow, "flow");
        net.one97.paytm.upi.transaction.common.models.GU39Hcg.C2064GU39Hcg c2064GU39Hcg = net.one97.paytm.upi.transaction.common.models.GU39Hcg.C2064GU39Hcg.INSTANCE;
        Unit unit = null;
        if (Intrinsics.areEqual(flow, c2064GU39Hcg)) {
            Intent intentEszJ2B0a = MTEnterAmountActivity.INSTANCE.eszJ2B0a(context, model, c2064GU39Hcg, mPCChatSourceTracker == null ? UpiUtilsKT.d3penA(UpiUtilsKT.eszJ2B0a, null, null, null, 7, null) : mPCChatSourceTracker, "pay");
            if (num != null) {
                int iIntValue = num.intValue();
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity != null) {
                    activity.startActivityForResult(intentEszJ2B0a, iIntValue);
                    unit = Unit.INSTANCE;
                }
                if (unit != null) {
                    return;
                }
            }
            context.startActivity(intentEszJ2B0a);
            return;
        }
        net.one97.paytm.upi.transaction.common.models.GU39Hcg.RFQ3AA8 rfq3aa8 = net.one97.paytm.upi.transaction.common.models.GU39Hcg.RFQ3AA8.INSTANCE;
        if (Intrinsics.areEqual(flow, rfq3aa8)) {
            Intent intentEszJ2B0a2 = MTEnterAmountActivity.INSTANCE.eszJ2B0a(context, model, rfq3aa8, mPCChatSourceTracker == null ? UpiUtilsKT.d3penA(UpiUtilsKT.eszJ2B0a, null, null, null, 7, null) : mPCChatSourceTracker, "DEEPLINK");
            if (num != null) {
                int iIntValue2 = num.intValue();
                Activity activity2 = context instanceof Activity ? (Activity) context : null;
                if (activity2 != null) {
                    activity2.startActivityForResult(intentEszJ2B0a2, iIntValue2);
                    unit = Unit.INSTANCE;
                }
                if (unit != null) {
                    return;
                }
            }
            context.startActivity(intentEszJ2B0a2);
            return;
        }
        net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH jqavh = net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE;
        if (Intrinsics.areEqual(flow, jqavh)) {
            Intent intentEszJ2B0a3 = MTEnterAmountActivity.INSTANCE.eszJ2B0a(context, model, jqavh, mPCChatSourceTracker == null ? UpiUtilsKT.d3penA(UpiUtilsKT.eszJ2B0a, null, null, null, 7, null) : mPCChatSourceTracker, "pay");
            if (num != null) {
                int iIntValue3 = num.intValue();
                Activity activity3 = context instanceof Activity ? (Activity) context : null;
                if (activity3 != null) {
                    activity3.startActivityForResult(intentEszJ2B0a3, iIntValue3);
                    unit = Unit.INSTANCE;
                }
                if (unit != null) {
                    return;
                }
            }
            context.startActivity(intentEszJ2B0a3);
            return;
        }
        if (Intrinsics.areEqual(flow, net.one97.paytm.upi.transaction.common.models.GU39Hcg.MY3jR.INSTANCE)) {
            Intent intentOsx7Pl0E = MTEnterAmountActivity.INSTANCE.osx7Pl0E(context, model, null, flow, mPCChatSourceTracker == null ? UpiUtilsKT.d3penA(UpiUtilsKT.eszJ2B0a, null, null, null, 7, null) : mPCChatSourceTracker);
            if (num != null) {
                int iIntValue4 = num.intValue();
                Activity activity4 = context instanceof Activity ? (Activity) context : null;
                if (activity4 != null) {
                    activity4.startActivityForResult(intentOsx7Pl0E, iIntValue4);
                    unit = Unit.INSTANCE;
                }
                if (unit != null) {
                    return;
                }
            }
            context.startActivity(intentOsx7Pl0E);
            return;
        }
        net.one97.paytm.upi.transaction.common.models.GU39Hcg.W7Cnq5 w7Cnq5 = net.one97.paytm.upi.transaction.common.models.GU39Hcg.W7Cnq5.INSTANCE;
        if (Intrinsics.areEqual(flow, w7Cnq5)) {
            Intent intentAXYSYCVY = MTEnterAmountActivity.Companion.aXYSYCVY(MTEnterAmountActivity.INSTANCE, context, model, w7Cnq5, mPCChatSourceTracker == null ? UpiUtilsKT.d3penA(UpiUtilsKT.eszJ2B0a, null, null, null, 7, null) : mPCChatSourceTracker, null, 16, null);
            if (num != null) {
                int iIntValue5 = num.intValue();
                Activity activity5 = context instanceof Activity ? (Activity) context : null;
                if (activity5 != null) {
                    activity5.startActivityForResult(intentAXYSYCVY, iIntValue5);
                    unit = Unit.INSTANCE;
                }
                if (unit != null) {
                    return;
                }
            }
            context.startActivity(intentAXYSYCVY);
            return;
        }
        net.one97.paytm.upi.transaction.common.models.GU39Hcg.Lx1jI lx1jI = net.one97.paytm.upi.transaction.common.models.GU39Hcg.Lx1jI.INSTANCE;
        if (!Intrinsics.areEqual(flow, lx1jI)) {
            N1vNRFSd.aXYSYCVY("incompatible data for IJRDataModel");
            return;
        }
        Intent intentAXYSYCVY2 = MTEnterAmountActivity.Companion.aXYSYCVY(MTEnterAmountActivity.INSTANCE, context, model, lx1jI, mPCChatSourceTracker == null ? UpiUtilsKT.d3penA(UpiUtilsKT.eszJ2B0a, null, null, null, 7, null) : mPCChatSourceTracker, null, 16, null);
        if (num != null) {
            int iIntValue6 = num.intValue();
            Activity activity6 = context instanceof Activity ? (Activity) context : null;
            if (activity6 != null) {
                activity6.startActivityForResult(intentAXYSYCVY2, iIntValue6);
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                return;
            }
        }
        context.startActivity(intentAXYSYCVY2);
    }
}
