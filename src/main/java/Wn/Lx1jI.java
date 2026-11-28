package Wn;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.accountlinking.multilinking.view.activity.UpiAddBankHelperActivity;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.helper.model.BankLinkingMetaData;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.onboarding.helper.UpiAddBankHelperForSettingActivity;
import net.one97.paytm.upi.onboarding.setdefaultbank.view.UpiSetPrimaryBankActivity;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class Lx1jI {
    public static final Lx1jI eszJ2B0a = new Lx1jI();

    public static /* synthetic */ void dUI84(Lx1jI lx1jI, Context context, BankLinkingMetaData bankLinkingMetaData, int i10, String str, String str2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = -1;
        }
        lx1jI.osx7Pl0E(context, bankLinkingMetaData, i10, str, str2);
    }

    public static final Unit q1ORKN(final BankLinkingMetaData bankLinkingMetaData, Context context, String str, String str2, p023ak.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Lx1jI lx1jI = eszJ2B0a;
        lx1jI.jAM6dcNA(it2.oZ7qYn(), bankLinkingMetaData.getInvocationSource());
        p023ak.AAnYcst aAnYcstOZ7qYn = it2.oZ7qYn();
        if (aAnYcstOZ7qYn instanceof ak.AAnYcst.MY3jR) {
            VVpVRy.osx7Pl0E(VVpVRy.eszJ2B0a, (Activity) context, null, 101, new Function0() { // from class: Wn.GU39Hcg
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Lx1jI.uTIfLNK0(bankLinkingMetaData);
                }
            }, null, str, str2, 18, null);
        } else if (aAnYcstOZ7qYn instanceof p023ak.AAnYcst.C0276AAnYcst) {
            VVpVRy.osx7Pl0E(VVpVRy.eszJ2B0a, (Activity) context, null, 101, new Function0() { // from class: Wn.HicDZW
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Lx1jI.uYRSwDm(bankLinkingMetaData);
                }
            }, null, str, str2, 18, null);
        } else if (aAnYcstOZ7qYn instanceof ak.AAnYcst.RFQ3AA8) {
            QChIE25g.zDWsfFRp().ivfTYNl().egsKh((Activity) context, UpiGTMLoader.pv6OM().fDw2PHn());
        } else {
            dUI84(lx1jI, context, bankLinkingMetaData, 0, str, str2, 4, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit rJCQt16(p023ak.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        it2.oZ7qYn();
        O0DWnU.eszJ2B0a("UPI_DLR", "User upi already activated!");
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void rjljd6i(Lx1jI lx1jI, Context context, BankLinkingMetaData bankLinkingMetaData, String str, String str2, int i10, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            i10 = -1;
        }
        lx1jI.oZ7qYn(context, bankLinkingMetaData, str, str2, i10);
    }

    public static final p023ak.AAnYcst uTIfLNK0(BankLinkingMetaData bankLinkingMetaData) {
        return new ak.AAnYcst.MY3jR(new BankLinkingMetaData(bankLinkingMetaData.getIsMultiBankFlow(), bankLinkingMetaData.getWillShowCongratulation(), bankLinkingMetaData.getInvocationSource(), "", "", false, 32, null));
    }

    public static final p023ak.AAnYcst uYRSwDm(BankLinkingMetaData bankLinkingMetaData) {
        return new p023ak.AAnYcst.C0276AAnYcst(true, bankLinkingMetaData.getWillShowCongratulation(), false, null, 12, null);
    }

    public static final Unit zPJpxWz(Context context, BankLinkingMetaData bankLinkingMetaData, int i10, String str, String str2, p023ak.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        O0DWnU.eszJ2B0a("UPI_DLR", String.valueOf(it2));
        it2.oZ7qYn();
        eszJ2B0a.osx7Pl0E(context, bankLinkingMetaData, i10, str, str2);
        return Unit.INSTANCE;
    }

    public final void jAM6dcNA(p023ak.AAnYcst aAnYcst, String str) {
        String str2;
        if (aAnYcst instanceof p023ak.AAnYcst.C0276AAnYcst) {
            str2 = "onboarding_flow_invoked";
        } else if (aAnYcst instanceof ak.AAnYcst.MY3jR) {
            str2 = "bank_linking_flow_invoked";
        } else {
            str2 = aAnYcst instanceof ak.AAnYcst.RFQ3AA8 ? "h5_deeplink_invoked" : "NA";
        }
        Qq2TyU2J.aXYSYCVY(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext(), "multiple_vpa_native", "multiple_vpa_native_deeplink_triggered", str, str2, "", "/multiple_vpa_native_deeplink_fired", "TPAP_UPI");
    }

    public final void mTWLV(Context context, DeepLinkData deepLinkData, String screenName, String flowName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        O0DWnU.eszJ2B0a("UPI_DLR", "[OnboardingDeeplinkRouter] routeUpiActivationFlow#[screenName= " + screenName + ", flowName=" + flowName + " ]");
        if (context instanceof Activity) {
            VVpVRy.eLbhX59K(VVpVRy.eszJ2B0a, (Activity) context, null, new Function1() { // from class: Wn.W7Cnq5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Lx1jI.rJCQt16((p023ak.MY3jR) obj);
                }
            }, 2, null);
        }
    }

    public final void oZ7qYn(final Context context, final BankLinkingMetaData metaData, final String screenName, final String flowName, final int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        O0DWnU.eszJ2B0a("UPI_DLR", "[OnboardingDeeplinkRouter] data: " + metaData);
        O0DWnU.eszJ2B0a("UPI_DLR", "routeMultiBankDeeplink#[screenName= " + screenName + ", flowName=" + flowName + " ]");
        if (context instanceof Activity) {
            VVpVRy.eLbhX59K(VVpVRy.eszJ2B0a, (Activity) context, null, new Function1() { // from class: Wn.JQAVH
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Lx1jI.zPJpxWz(context, metaData, i10, screenName, flowName, (p023ak.MY3jR) obj);
                }
            }, 2, null);
        } else {
            O0DWnU.eszJ2B0a("UPI_DLR", "Required activity context for a deeplink");
        }
    }

    public final void osx7Pl0E(Context context, BankLinkingMetaData bankLinkingMetaData, int i10, String str, String str2) {
        O0DWnU.eszJ2B0a("UPI_DLR", "[OnboardingDeeplinkRouter] initiateBankLinkingFlow selfDestroyAndResultCode: " + i10);
        O0DWnU.eszJ2B0a("UPI_DLR", "[OnboardingDeeplinkRouter] initiateBankLinkingFlow#[screenName= " + str + ", flowName=" + str2 + " ]");
        if (i10 == -1) {
            Intent intent = new Intent(context, (Class<?>) UpiAddBankHelperActivity.class);
            intent.putExtra("upi_plugin_bank_linking_data", bankLinkingMetaData);
            intent.putExtra("bank_selection_type", 205);
            intent.putExtra("extra_screenName", str);
            intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, str2);
            context.startActivity(intent);
            return;
        }
        Intent intent2 = new Intent(context, (Class<?>) UpiAddBankHelperForSettingActivity.class);
        intent2.putExtra("upi_plugin_bank_linking_data", bankLinkingMetaData);
        intent2.putExtra("bank_selection_type", 205);
        intent2.putExtra("self_destroy", i10);
        intent2.putExtra("extra_screenName", str);
        intent2.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, str2);
        context.startActivity(intent2);
    }

    public final void qLLw0g(final Context context, final BankLinkingMetaData metaData, final String screenName, final String flowName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        O0DWnU.eszJ2B0a("UPI_DLR", "[OnboardingDeeplinkRouter] data: " + metaData);
        O0DWnU.eszJ2B0a("UPI_DLR", "routeMultiVPAH5Deeplink#[screenName= " + screenName + ", flowName=" + flowName + " ]");
        if (!(context instanceof Activity)) {
            O0DWnU.eszJ2B0a("UPI_DLR", "Required activity context for the deeplink");
            return;
        }
        if (flowName.length() == 0) {
            flowName = "manage_upi_id_deeplink";
        }
        Zj.GU39Hcg.q1ORKN(Zj.GU39Hcg.ivfTYNl.eszJ2B0a(), (Activity) context, null, new Function1() { // from class: Wn.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.q1ORKN(metaData, context, screenName, flowName, (p023ak.MY3jR) obj);
            }
        }, false, 10, null);
    }

    public final void yxejkub(Context context, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        Qq2TyU2J.aXYSYCVY(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext(), "change_primary_bank_bottom_sheet", "deeplink_triggered", source.length() == 0 ? "NA" : source, "", "", "/change_primary_bank_bottom_sheet", "");
        Intent intent = new Intent(context, (Class<?>) UpiSetPrimaryBankActivity.class);
        intent.putExtra("source", source);
        intent.addFlags(536870912);
        context.startActivity(intent);
    }
}
