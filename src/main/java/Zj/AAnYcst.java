package Zj;

import Mj.UpiBankPspDetail;
import Mj.UpiMultiPspBankAccount;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import android.app.Activity;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.UpiPluginSetPrimaryBankAccountDataModel;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public static volatile AAnYcst aXYSYCVY;
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: renamed from: Zj.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0260AAnYcst implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ Function1 eszJ2B0a;

        public C0260AAnYcst(Function1 function1) {
            this.eszJ2B0a = function1;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (!(sFMiYa instanceof UpiPluginSetPrimaryBankAccountDataModel)) {
                this.eszJ2B0a.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                return;
            }
            UpiPluginSetPrimaryBankAccountDataModel upiPluginSetPrimaryBankAccountDataModel = (UpiPluginSetPrimaryBankAccountDataModel) sFMiYa;
            if ((Intrinsics.areEqual(upiPluginSetPrimaryBankAccountDataModel.getStatus(), "SUCCESS") && Intrinsics.areEqual("0", upiPluginSetPrimaryBankAccountDataModel.getRespCode())) || (Intrinsics.areEqual(upiPluginSetPrimaryBankAccountDataModel.getStatus(), "FAILURE") && Intrinsics.areEqual("INT-1345", upiPluginSetPrimaryBankAccountDataModel.getRespCode()))) {
                this.eszJ2B0a.invoke(new GMtmhHQ.AAnYcst(sFMiYa));
                return;
            }
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setAlertMessage(upiPluginSetPrimaryBankAccountDataModel.getRespMessage());
            this.eszJ2B0a.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(n1vNRFSd)));
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            String str;
            if ((n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null) == null || !n1vNRFSd.getmErrorCode().equals(p497q7.SFMiYa.NETWORK_ERROR_CODE)) {
                if ((n1vNRFSd != null ? n1vNRFSd.getmErrorType() : null) == null || !n1vNRFSd.getmErrorType().equals(NetworkCustomError.ErrorType.NoConnectionError)) {
                    if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                        str = "";
                    }
                    if (net.one97.paytm.pluginupi.common.network.Lx1jI.uYRSwDm(str)) {
                        this.eszJ2B0a.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(n1vNRFSd)));
                        return;
                    }
                    return;
                }
            }
            this.eszJ2B0a.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst eszJ2B0a() {
            AAnYcst aAnYcst;
            AAnYcst aAnYcst2 = AAnYcst.aXYSYCVY;
            if (aAnYcst2 != null) {
                return aAnYcst2;
            }
            synchronized (this) {
                aAnYcst = AAnYcst.aXYSYCVY;
                if (aAnYcst == null) {
                    aAnYcst = new AAnYcst();
                    AAnYcst.aXYSYCVY = aAnYcst;
                }
            }
            return aAnYcst;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ Function1 aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ Ref.ObjectRef eszJ2B0a;
        public final /* synthetic */ Activity ivfTYNl;
        public final /* synthetic */ AAnYcst zDWsfFRp;

        public RFQ3AA8(Ref.ObjectRef objectRef, Function1 function1, String str, AAnYcst aAnYcst, Activity activity) {
            this.eszJ2B0a = objectRef;
            this.aXYSYCVY = function1;
            this.eLbhX59K = str;
            this.zDWsfFRp = aAnYcst;
            this.ivfTYNl = activity;
        }

        /* JADX WARN: Type inference failed for: r5v3, types: [Mj.SFMiYa, T] */
        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            UpiProfileDetail upiProfileDetail;
            ArrayList<UpiMultiPspBankAccount> upiMultiPspBankAccounts;
            List listEmptyList;
            Set<String> setKeySet;
            if (sFMiYa instanceof UpiMultiPspProfileResponse) {
                UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) sFMiYa;
                if (StringsKt.equals(upiMultiPspProfileResponse.getStatus(), "SUCCESS", true) && StringsKt.equals("0", upiMultiPspProfileResponse.getRespCode(), true) && upiMultiPspProfileResponse.getUpiRespDetails() != null) {
                    UpiRespDetails upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails();
                    if ((upiRespDetails != null ? upiRespDetails.getUpiProfileDetail() : null) != null) {
                        UpiRespDetails upiRespDetails2 = upiMultiPspProfileResponse.getUpiRespDetails();
                        if (upiRespDetails2 != null && (upiProfileDetail = upiRespDetails2.getUpiProfileDetail()) != null && (upiMultiPspBankAccounts = upiProfileDetail.getUpiMultiPspBankAccounts()) != null) {
                            String str = this.eLbhX59K;
                            Ref.ObjectRef objectRef = this.eszJ2B0a;
                            AAnYcst aAnYcst = this.zDWsfFRp;
                            Function1 function1 = this.aXYSYCVY;
                            Activity activity = this.ivfTYNl;
                            Iterator<UpiMultiPspBankAccount> it2 = upiMultiPspBankAccounts.iterator();
                            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                            while (it2.hasNext()) {
                                UpiMultiPspBankAccount next = it2.next();
                                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                UpiMultiPspBankAccount upiMultiPspBankAccount = next;
                                Map<String, UpiBankPspDetail> pspWiseLinkedDetails = upiMultiPspBankAccount.getPspWiseLinkedDetails();
                                if (pspWiseLinkedDetails == null || (setKeySet = pspWiseLinkedDetails.keySet()) == null || (listEmptyList = CollectionsKt.toList(setKeySet)) == null) {
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                if (listEmptyList.contains(str)) {
                                    objectRef.element = upiMultiPspBankAccount;
                                    aAnYcst.zDWsfFRp(upiMultiPspBankAccount, function1, activity);
                                }
                            }
                        }
                        if (this.eszJ2B0a.element == 0) {
                            this.aXYSYCVY.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
                        }
                    }
                }
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            this.aXYSYCVY.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
        }
    }

    public final List ivfTYNl(UpiMultiPspBankAccount upiMultiPspBankAccount) {
        Set<String> setKeySet;
        List list;
        Map<String, UpiBankPspDetail> pspWiseLinkedDetails = upiMultiPspBankAccount.getPspWiseLinkedDetails();
        return (pspWiseLinkedDetails == null || (setKeySet = pspWiseLinkedDetails.keySet()) == null || (list = CollectionsKt.toList(setKeySet)) == null) ? CollectionsKt.emptyList() : list;
    }

    public final void osx7Pl0E(Activity context, String accRefId, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Function1 callback) {
        String strOsx7Pl0E;
        String strZDWsfFRp;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSdZDWsfFRp = Vj.MY3jR.zDWsfFRp(null, null);
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(objectRef, callback, accRefId, this, context);
        String str = "";
        if (aAnYcst == null || (strOsx7Pl0E = aAnYcst.osx7Pl0E()) == null) {
            strOsx7Pl0E = "";
        }
        if (aAnYcst != null && (strZDWsfFRp = aAnYcst.zDWsfFRp()) != null) {
            str = strZDWsfFRp;
        }
        n1vNRFSdZDWsfFRp.oZ7qYn(rfq3aa8, strOsx7Pl0E, str);
    }

    public final void zDWsfFRp(UpiMultiPspBankAccount upiMultiPspBankAccount, Function1 function1, Activity activity) {
        List listIvfTYNl = ivfTYNl(upiMultiPspBankAccount);
        O0DWnU.eszJ2B0a("UPI_OB", "[SetDefaultBottomSheet] accrefIds = " + listIvfTYNl.size());
        if (Gyx10a.sVizei(activity)) {
            Lk.MY3jR.zDWsfFRp.eszJ2B0a(activity).zDWsfFRp(new C0260AAnYcst(function1), listIvfTYNl);
        } else {
            function1.invoke(new GMtmhHQ.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd()));
        }
    }
}
