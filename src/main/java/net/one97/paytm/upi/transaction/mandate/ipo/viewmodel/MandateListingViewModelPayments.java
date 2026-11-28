package net.one97.paytm.upi.transaction.mandate.ipo.viewmodel;

import Hj.O5Z56VT6;
import Io.AuthMandateRequestModelPlugin;
import Io.MandateDefaultResponseModelPlugin;
import Io.MandateItem;
import Io.MandateListResponseModelPlugin;
import Mj.UpiSinglePspBankAccount;
import android.app.Activity;
import android.app.Application;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.upi.HicDZW;
import net.one97.paytm.upi.Lx1jI;
import net.one97.paytm.upi.QChIE25g;
import p746yj.EY5bX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\bJ-\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u0016j\b\u0012\u0004\u0012\u00020\u0017`\u00182\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\bJ5\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\"0\u0016j\b\u0012\u0004\u0012\u00020\"`\u00182\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00142\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b#\u0010$J5\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u0016j\b\u0012\u0004\u0012\u00020\u0017`\u00182\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00142\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b%\u0010$J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J!\u00101\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b1\u0010\u000eJ\u0015\u00104\u001a\u00020\u00062\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u0006¢\u0006\u0004\b6\u0010\bJ\r\u00108\u001a\u000207¢\u0006\u0004\b8\u00109R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/ipo/viewmodel/MandateListingViewModelPayments;", "Lnet/one97/paytm/upi/transaction/mandate/ipo/viewmodel/PaymentsBaseViewModel;", "Landroid/app/Application;", "appplication", "<init>", "(Landroid/app/Application;)V", "", "nTsRtF9", "()V", "LIo/HicDZW;", "_mandateItem", "LMj/AXWzg4r;", "userSelectedBank", "rOicYIrx", "(LIo/HicDZW;LMj/AXWzg4r;)V", "hdY4U1I", "Landroid/text/Spannable;", "rGuJugJ", "()Landroid/text/Spannable;", "n40GqHTQ", "", "mandateItemList", "Ljava/util/ArrayList;", "LQo/MY3jR;", "Lkotlin/collections/ArrayList;", "cS1hSU", "(Ljava/util/List;)Ljava/util/ArrayList;", "", "pageNum", "ueK9oLv", "(I)V", "i8UtiT", "", "isPaginatedLoading", "LQo/LNd998w;", "hOufK", "(Ljava/util/List;Z)Ljava/util/ArrayList;", "m8rcW6", "LQo/MY3jR$RFQ3AA8;", "wsnPLH", "()LQo/MY3jR$RFQ3AA8;", "LQo/MY3jR$AAnYcst;", "mdZSo", "()LQo/MY3jR$AAnYcst;", "LQo/MY3jR$MY3jR;", "q621agW", "()LQo/MY3jR$MY3jR;", "mandateItem", "defaultBank", "pRC4y", "Landroid/app/Activity;", "context", "aaT6EaG", "(Landroid/app/Activity;)V", "lJEvO", "", "dQccS3", "()Ljava/lang/String;", "sRtu3PUY", "Landroid/app/Application;", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MandateListingViewModelPayments extends PaymentsBaseViewModel {

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public Application appplication;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Ho.AAnYcst.MY3jR {
        public AAnYcst() {
        }

        @Override // Ho.AAnYcst.MY3jR
        public void eszJ2B0a(SFMiYa response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response instanceof MandateListResponseModelPlugin) {
                MandateListResponseModelPlugin mandateListResponseModelPlugin = (MandateListResponseModelPlugin) response;
                if (StringsKt.equals("FAILURE", mandateListResponseModelPlugin.getStatus(), true)) {
                    MandateListingViewModelPayments.this.get_pendingMandateData().setValue(Ho.MY3jR.ivfTYNl.aXYSYCVY(new N1vNRFSd(mandateListResponseModelPlugin.getRespCode(), mandateListResponseModelPlugin.getRespMessage()), MandateListingViewModelPayments.this.getIsPaginatedLoading()));
                } else {
                    MandateListingViewModelPayments.this.get_pendingMandateData().setValue(Ho.MY3jR.ivfTYNl.osx7Pl0E(MandateListingViewModelPayments.this.cS1hSU(mandateListResponseModelPlugin.getMandateItemList()), MandateListingViewModelPayments.this.getIsPaginatedLoading()));
                }
            }
        }

        @Override // Ho.AAnYcst.MY3jR
        public void onError(N1vNRFSd n1vNRFSd) {
            MandateListingViewModelPayments.this.get_pendingMandateData().setValue(Ho.MY3jR.ivfTYNl.aXYSYCVY(n1vNRFSd, MandateListingViewModelPayments.this.getIsPaginatedLoading()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ClickableSpan {
        public LNd998w() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View textView) {
            Intrinsics.checkNotNullParameter(textView, "textView");
            MandateListingViewModelPayments.this.getKnowMoreBottomSheetCallback().postValue(textView);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Ho.AAnYcst.MY3jR {
        public final /* synthetic */ MandateItem vo5p9AUA;

        public MY3jR(MandateItem mandateItem) {
            this.vo5p9AUA = mandateItem;
        }

        @Override // Ho.AAnYcst.MY3jR
        public void eszJ2B0a(SFMiYa response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response instanceof MandateDefaultResponseModelPlugin) {
                MandateDefaultResponseModelPlugin mandateDefaultResponseModelPlugin = (MandateDefaultResponseModelPlugin) response;
                if (Intrinsics.areEqual(Hj.MY3jR.FAILURE.getType(), mandateDefaultResponseModelPlugin.getStatus())) {
                    MandateListingViewModelPayments.this.get_authorizeMandateLiveData().setValue(Ho.MY3jR.C0074MY3jR.eLbhX59K(Ho.MY3jR.ivfTYNl, new N1vNRFSd(mandateDefaultResponseModelPlugin.getRespCode(), mandateDefaultResponseModelPlugin.getRespMessage(), "", null), false, 2, null));
                } else {
                    MandateListingViewModelPayments.this.get_authorizeMandateLiveData().postValue(Ho.MY3jR.C0074MY3jR.dUI84(Ho.MY3jR.ivfTYNl, this.vo5p9AUA, false, 2, null));
                }
            }
        }

        @Override // Ho.AAnYcst.MY3jR
        public void onError(N1vNRFSd n1vNRFSd) {
            String str = n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null;
            if (str == null) {
                str = "";
            }
            if (Gyx10a.ydGaB1bU(str)) {
                MandateListingViewModelPayments.this.get_authorizeMandateLiveData().setValue(Ho.MY3jR.ivfTYNl.eszJ2B0a());
            } else {
                MandateListingViewModelPayments.this.get_authorizeMandateLiveData().postValue(Ho.MY3jR.C0074MY3jR.dUI84(Ho.MY3jR.ivfTYNl, this.vo5p9AUA, false, 2, null));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Ho.AAnYcst.MY3jR {
        public RFQ3AA8() {
        }

        @Override // Ho.AAnYcst.MY3jR
        public void eszJ2B0a(SFMiYa response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response instanceof MandateListResponseModelPlugin) {
                MandateListingViewModelPayments.this.lRish(false);
                MandateListResponseModelPlugin mandateListResponseModelPlugin = (MandateListResponseModelPlugin) response;
                if (StringsKt.equals("FAILURE", mandateListResponseModelPlugin.getStatus(), true)) {
                    MandateListingViewModelPayments.this.get_scheduledMandateData().setValue(Ho.MY3jR.ivfTYNl.aXYSYCVY(new N1vNRFSd(mandateListResponseModelPlugin.getRespCode(), mandateListResponseModelPlugin.getRespMessage()), MandateListingViewModelPayments.this.getIsPaginatedLoading()));
                    return;
                }
                ArrayList arrayListM8rcW6 = MandateListingViewModelPayments.this.m8rcW6(mandateListResponseModelPlugin.getRenewableMandate(), MandateListingViewModelPayments.this.getIsPaginatedLoading());
                arrayListM8rcW6.addAll(MandateListingViewModelPayments.this.hOufK(mandateListResponseModelPlugin.getMandateItemList(), MandateListingViewModelPayments.this.getIsPaginatedLoading()));
                MandateListingViewModelPayments.this.get_scheduledMandateData().postValue(Ho.MY3jR.ivfTYNl.osx7Pl0E(arrayListM8rcW6, MandateListingViewModelPayments.this.getIsPaginatedLoading()));
                List<MandateItem> mandateItemList = mandateListResponseModelPlugin.getMandateItemList();
                if (mandateItemList == null || mandateItemList.isEmpty()) {
                    MandateListingViewModelPayments.this.vtWRdB6(-1);
                } else {
                    MandateListingViewModelPayments.this.vtWRdB6(MandateListingViewModelPayments.this.get_pageNum() + 1);
                }
            }
        }

        @Override // Ho.AAnYcst.MY3jR
        public void onError(N1vNRFSd n1vNRFSd) {
            MandateListingViewModelPayments.this.lRish(false);
            MandateListingViewModelPayments.this.get_scheduledMandateData().setValue(Ho.MY3jR.ivfTYNl.aXYSYCVY(n1vNRFSd, MandateListingViewModelPayments.this.getIsPaginatedLoading()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MandateListingViewModelPayments(Application appplication) {
        super(appplication);
        Intrinsics.checkNotNullParameter(appplication, "appplication");
        this.appplication = appplication;
    }

    private final void nTsRtF9() {
        EY5bX.eszJ2B0a.eszJ2B0a(this.appplication.getApplicationContext(), "", "Mandate_decline_proceed_bottomsheet_clicked", "/mt_upi_automatic_payments", "", "", "");
    }

    private final void rOicYIrx(MandateItem _mandateItem, UpiSinglePspBankAccount userSelectedBank) {
        String derivedAccRefId;
        String type = _mandateItem.getType();
        String str = PostPaymentConstants.MANDATE_TYPE_RM;
        if (!Intrinsics.areEqual(type, PostPaymentConstants.MANDATE_TYPE_RM)) {
            str = "ONETIME";
        }
        String str2 = str;
        String txnId = _mandateItem.getTxnId();
        String strC1pvtY = ZTkvew3.c1pvtY(getApplication());
        Intrinsics.checkNotNullExpressionValue(strC1pvtY, "getDeviceId(...)");
        String type2 = Hj.AAnYcst.DECLINE.getType();
        String umn = _mandateItem.getUmn();
        String bankIfsc = _mandateItem.getPayer().getBankIfsc();
        String str3 = bankIfsc == null ? "" : bankIfsc;
        String bankAccount = _mandateItem.getPayer().getBankAccount();
        AuthMandateRequestModelPlugin authMandateRequestModelPlugin = new AuthMandateRequestModelPlugin(txnId, strC1pvtY, type2, "", umn, str3, bankAccount == null ? "" : bankAccount, (userSelectedBank == null || (derivedAccRefId = userSelectedBank.getDerivedAccRefId()) == null) ? "" : derivedAccRefId, str2);
        get_authorizeMandateLiveData().setValue(Ho.MY3jR.C0074MY3jR.ivfTYNl(Ho.MY3jR.ivfTYNl, false, 1, null));
        getDataSourceRepository().eLbhX59K(authMandateRequestModelPlugin, new MY3jR(_mandateItem));
    }

    public final void aaT6EaG(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        QChIE25g.zDWsfFRp().ivfTYNl().egsKh(context, dQccS3());
    }

    public final ArrayList cS1hSU(List mandateItemList) {
        ArrayList arrayList = new ArrayList();
        if (mandateItemList != null) {
            Iterator it2 = mandateItemList.iterator();
            while (it2.hasNext()) {
                MandateItem mandateItem = (MandateItem) it2.next();
                if (!mandateItem.checkIsIpoTxn()) {
                    arrayList.add(new Qo.LNd998w.C0171LNd998w(mandateItem));
                }
            }
        }
        return arrayList;
    }

    public final String dQccS3() {
        String strLJEvO = UpiGTMLoader.pv6OM().lJEvO();
        Intrinsics.checkNotNullExpressionValue(strLJEvO, "getSetUpNewDeepLinkUrl(...)");
        return strLJEvO;
    }

    public final ArrayList hOufK(List mandateItemList, boolean isPaginatedLoading) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        if (mandateItemList != null) {
            arrayList = new ArrayList();
            for (Object obj : mandateItemList) {
                if (!((MandateItem) obj).checkIsIpoTxn()) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty() && !isPaginatedLoading) {
            String string = this.appplication.getString(net.one97.paytm.upi.Gyx10a.mandate_payment_history_txt);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            arrayList2.add(new Qo.LNd998w.RFQ3AA8(new So.N1vNRFSd(string)));
        }
        if (mandateItemList != null) {
            Iterator it2 = mandateItemList.iterator();
            while (it2.hasNext()) {
                MandateItem mandateItem = (MandateItem) it2.next();
                if (!mandateItem.checkIsIpoTxn()) {
                    arrayList2.add(new Qo.LNd998w.N1vNRFSd(mandateItem));
                }
            }
        }
        return arrayList2;
    }

    @Override // net.one97.paytm.upi.transaction.mandate.ipo.viewmodel.PaymentsBaseViewModel
    public void hdY4U1I() {
        String strDQccS3 = dQccS3();
        String string = (strDQccS3 == null || strDQccS3.length() == 0) ? this.appplication.getString(net.one97.paytm.upi.Gyx10a.upi_automatic_payment_txt) : this.appplication.getString(net.one97.paytm.upi.Gyx10a.upi_automatic_payment_txt_multiline);
        Intrinsics.checkNotNull(string);
        Spannable spannableRGuJugJ = rGuJugJ();
        String strDQccS4 = dQccS3();
        getDefaultOptions().add(new Qo.LNd998w.MY3jR(new So.AAnYcst(string, spannableRGuJugJ, !(strDQccS4 == null || strDQccS4.length() == 0))));
        getIpoOptionsLiveData().postValue(getDefaultOptions());
    }

    @Override // net.one97.paytm.upi.transaction.mandate.ipo.viewmodel.PaymentsBaseViewModel
    public void i8UtiT() {
        if (get_pageNum() == -1 || get_isPaginationCallLoadig() || !Gyx10a.sVizei(this.appplication)) {
            return;
        }
        ueK9oLv(get_pageNum());
        lRish(true);
    }

    public final void lJEvO() {
        EY5bX.eszJ2B0a.eszJ2B0a(this.appplication.getApplicationContext(), "Automatic_Scheduled_Payment_Section", "Setup_New_Clicked", "mt_upi_automatic_payments", "", "", "");
    }

    public final ArrayList m8rcW6(List mandateItemList, boolean isPaginatedLoading) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        if (mandateItemList != null) {
            arrayList = new ArrayList();
            for (Object obj : mandateItemList) {
                if (!((MandateItem) obj).checkIsIpoTxn()) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty() && !isPaginatedLoading) {
            arrayList2.add(new Qo.N1vNRFSd.MY3jR(new So.N1vNRFSd("Upcoming Payment")));
            if (mandateItemList != null) {
                Iterator it2 = mandateItemList.iterator();
                while (it2.hasNext()) {
                    MandateItem mandateItem = (MandateItem) it2.next();
                    if (!mandateItem.checkIsIpoTxn()) {
                        arrayList2.add(new Qo.N1vNRFSd.AAnYcst(mandateItem));
                    }
                }
            }
        }
        return arrayList2;
    }

    @Override // net.one97.paytm.upi.transaction.mandate.ipo.viewmodel.PaymentsBaseViewModel
    public Qo.MY3jR.AAnYcst mdZSo() {
        return new Qo.MY3jR.AAnYcst(Unit.INSTANCE);
    }

    @Override // net.one97.paytm.upi.transaction.mandate.ipo.viewmodel.PaymentsBaseViewModel
    public void n40GqHTQ() {
        if (Gyx10a.sVizei(this.appplication)) {
            lLajV96G(O5Z56VT6.aXYSYCVY(get_pageNumForPendingRequest()));
            get_pendingMandateData().setValue(Ho.MY3jR.ivfTYNl.zDWsfFRp(getIsPaginatedLoading()));
            getDataSourceRepository().rjljd6i(get_pageNumForPendingRequest(), new AAnYcst());
        } else {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(this.appplication.getString(net.one97.paytm.upi.Gyx10a.no_internet_message));
            n1vNRFSd.setmErrorType(NetworkCustomError.ErrorType.NoConnectionError);
            get_pendingMandateData().setValue(Ho.MY3jR.ivfTYNl.aXYSYCVY(n1vNRFSd, false));
        }
    }

    @Override // net.one97.paytm.upi.transaction.mandate.ipo.viewmodel.PaymentsBaseViewModel
    public void pRC4y(MandateItem mandateItem, UpiSinglePspBankAccount defaultBank) {
        Intrinsics.checkNotNullParameter(mandateItem, "mandateItem");
        nTsRtF9();
        if (getUpiRegistrationRepository().uTIfLNK0()) {
            rOicYIrx(mandateItem, defaultBank);
        } else {
            get_authorizeMandateLiveData().setValue(Ho.MY3jR.ivfTYNl.eszJ2B0a());
        }
    }

    @Override // net.one97.paytm.upi.transaction.mandate.ipo.viewmodel.PaymentsBaseViewModel
    public Qo.MY3jR.C0172MY3jR q621agW() {
        return new Qo.MY3jR.C0172MY3jR(new So.MY3jR(net.one97.paytm.upi.Gyx10a.upi_mandate_empty_scheduled_msg, fc6oya3h.RFQ3AA8.osx7Pl0E(this.appplication, Lx1jI.ic_img_no_scheduled_mandates)));
    }

    public Spannable rGuJugJ() {
        String string = this.appplication.getString(net.one97.paytm.upi.Gyx10a.upi_mandate_know_more);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = this.appplication.getString(net.one97.paytm.upi.Gyx10a.automatic_payment_know_more) + "  " + string;
        SpannableString spannableString = new SpannableString(str);
        LNd998w lNd998w = new LNd998w();
        if (!TextUtils.isEmpty(string)) {
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, string, 0, false, 6, (Object) null);
            int length = string.length() + iIndexOf$default;
            if (iIndexOf$default > 0 && length > 0 && iIndexOf$default < length) {
                spannableString.setSpan(lNd998w, iIndexOf$default, length, 17);
                spannableString.setSpan(new ForegroundColorSpan(fc6oya3h.RFQ3AA8.eLbhX59K(this.appplication, HicDZW.color_00b8f5)), iIndexOf$default, length, 17);
            }
        }
        return spannableString;
    }

    @Override // net.one97.paytm.upi.transaction.mandate.ipo.viewmodel.PaymentsBaseViewModel
    public void ueK9oLv(int pageNum) {
        if (Gyx10a.sVizei(this.appplication)) {
            if (pageNum == 0) {
                vtWRdB6(0);
            }
            lLajV96G(O5Z56VT6.aXYSYCVY(get_pageNum()));
            get_scheduledMandateData().setValue(Ho.MY3jR.ivfTYNl.zDWsfFRp(getIsPaginatedLoading()));
            getDataSourceRepository().aXYSYCVY(get_pageNum(), new RFQ3AA8());
            return;
        }
        lRish(false);
        if (getIsPaginatedLoading()) {
            return;
        }
        N1vNRFSd n1vNRFSd = new N1vNRFSd(this.appplication.getString(net.one97.paytm.upi.Gyx10a.no_internet_message));
        n1vNRFSd.setmErrorType(NetworkCustomError.ErrorType.NoConnectionError);
        get_scheduledMandateData().setValue(Ho.MY3jR.ivfTYNl.aXYSYCVY(n1vNRFSd, getIsPaginatedLoading()));
    }

    @Override // net.one97.paytm.upi.transaction.mandate.ipo.viewmodel.PaymentsBaseViewModel
    public Qo.MY3jR.RFQ3AA8 wsnPLH() {
        return new Qo.MY3jR.RFQ3AA8(new So.RFQ3AA8(net.one97.paytm.upi.Gyx10a.upi_some_went_wrong, fc6oya3h.RFQ3AA8.osx7Pl0E(this.appplication, Lx1jI.upi_error_server)));
    }
}
