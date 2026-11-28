package net.one97.paytm.upi.onboarding.helper;

import Mj.UpiBankPspDetail;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import android.app.Activity;
import android.content.Context;
import com.google.gson.Gson;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.transaction.QChIE25g;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.onboarding.profile.view.UpiQrCodeActivity;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import org.json.JSONObject;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class MY3jR {
    public static final C2048MY3jR eszJ2B0a = new C2048MY3jR(null);

    /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.helper.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2048MY3jR {

        /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.helper.MY3jR$MY3jR$AAnYcst */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements JQAVH {
            public final /* synthetic */ Xn.AAnYcst eszJ2B0a;

            public AAnYcst(Xn.AAnYcst aAnYcst) {
                this.eszJ2B0a = aAnYcst;
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void eszJ2B0a(SFMiYa sFMiYa) {
                UpiProfileDetail upiProfileDetail;
                List<UpiSinglePspBankAccount> singlePspInstrumentList;
                UpiSinglePspBankAccount upiSinglePspBankAccount;
                UpiProfileDetail upiProfileDetail2;
                if (sFMiYa instanceof UpiMultiPspProfileResponse) {
                    UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) sFMiYa;
                    if (StringsKt.equals(upiMultiPspProfileResponse.getStatus(), "SUCCESS", true) && StringsKt.equals("0", upiMultiPspProfileResponse.getRespCode(), true)) {
                        UpiRespDetails upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails();
                        UpiSinglePspBankAccount primaryInstrument = (upiRespDetails == null || (upiProfileDetail2 = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail2.getPrimaryInstrument();
                        if (primaryInstrument != null) {
                            Xn.AAnYcst aAnYcst = this.eszJ2B0a;
                            UpiBankPspDetail pspLinkedAccount = primaryInstrument.getPspLinkedAccount();
                            if (pspLinkedAccount != null) {
                                pspLinkedAccount.getVpa();
                            }
                            aAnYcst.eszJ2B0a(primaryInstrument);
                            return;
                        }
                        Xn.AAnYcst aAnYcst2 = this.eszJ2B0a;
                        UpiRespDetails upiRespDetails2 = upiMultiPspProfileResponse.getUpiRespDetails();
                        if (upiRespDetails2 == null || (upiProfileDetail = upiRespDetails2.getUpiProfileDetail()) == null || (singlePspInstrumentList = upiProfileDetail.getSinglePspInstrumentList()) == null || (upiSinglePspBankAccount = singlePspInstrumentList.get(0)) == null) {
                            return;
                        }
                        aAnYcst2.eszJ2B0a(upiSinglePspBankAccount);
                        return;
                    }
                }
                this.eszJ2B0a.onError();
            }

            @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
            public void onError(N1vNRFSd n1vNRFSd) {
                this.eszJ2B0a.onError();
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.helper.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public interface InterfaceC2049MY3jR {
            void eszJ2B0a(JSONObject jSONObject);

            void onError(N1vNRFSd n1vNRFSd);
        }

        /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.helper.MY3jR$MY3jR$RFQ3AA8 */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 implements Xn.AAnYcst {
            public final /* synthetic */ Context eszJ2B0a;

            public RFQ3AA8(Context context) {
                this.eszJ2B0a = context;
            }

            @Override // Xn.AAnYcst
            public void eszJ2B0a(UpiSinglePspBankAccount primaryBank) {
                Intrinsics.checkNotNullParameter(primaryBank, "primaryBank");
                UpiQrCodeActivity.INSTANCE.eszJ2B0a(this.eszJ2B0a, primaryBank);
            }

            @Override // Xn.AAnYcst
            public void onError() {
                Context context = this.eszJ2B0a;
                String string = context.getString(Gyx10a.error_fetching_profile_details_retry);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                ExtensionsKt.fk0tr(context, string, 0, 2, null);
            }
        }

        public /* synthetic */ C2048MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY() {
            String strP7HVIC = UpiGTMLoader.pv6OM().p7HVIC();
            Intrinsics.checkNotNullExpressionValue(strP7HVIC, "h5MtSettingsDeeplink(...)");
            return strP7HVIC;
        }

        public final void dUI84(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            eszJ2B0a(context, new RFQ3AA8(context));
        }

        public final void eLbhX59K(InterfaceC2049MY3jR lighterDataCallBack, String umn) {
            Intrinsics.checkNotNullParameter(lighterDataCallBack, "lighterDataCallBack");
            Intrinsics.checkNotNullParameter(umn, "umn");
            QChIE25g qChIE25gOsx7Pl0E = p117dp.MY3jR.oZ7qYn().osx7Pl0E(umn);
            if (qChIE25gOsx7Pl0E != null) {
                lighterDataCallBack.eszJ2B0a(new JSONObject(new Gson().toJson(qChIE25gOsx7Pl0E)));
                return;
            }
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setmErrorCode("102");
            lighterDataCallBack.onError(n1vNRFSd);
        }

        public final void eszJ2B0a(Context context, Xn.AAnYcst callback) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(callback, "callback");
            zDWsfFRp(context, new AAnYcst(callback));
        }

        public final String ivfTYNl(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return Zj.JQAVH.eszJ2B0a(context);
        }

        public final void oZ7qYn(QChIE25g upiPendingRequestModel, Context context, String source) {
            Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(source, "source");
            CollectPaymentModelClass collectPaymentModelClassAsrpyB = new CollectPaymentModelClass().asrpyB(upiPendingRequestModel);
            collectPaymentModelClassAsrpyB.r5PETn(source);
            net.one97.paytm.upi.QChIE25g.zDWsfFRp().ivfTYNl().jNLC3lHE(context, collectPaymentModelClassAsrpyB);
            String payeeVa = upiPendingRequestModel.getPayeeVa();
            Intrinsics.checkNotNullExpressionValue(payeeVa, "getPayeeVa(...)");
            Qq2TyU2J.zDWsfFRp(context, "upi_collect_pay_v1", "screen_open", source, "", "", payeeVa, upiPendingRequestModel.getAmount(), "/mt_enter_amt_screen", "TPAP_UPI");
        }

        public final void osx7Pl0E(Activity context) {
            Intrinsics.checkNotNullParameter(context, "context");
            net.one97.paytm.upi.QChIE25g.zDWsfFRp().ivfTYNl().egsKh(context, aXYSYCVY());
        }

        public final void zDWsfFRp(Context context, JQAVH callback) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(callback, "callback");
            Vj.MY3jR.zDWsfFRp(context, null).oZ7qYn(callback, "", "");
        }

        public C2048MY3jR() {
        }
    }
}
