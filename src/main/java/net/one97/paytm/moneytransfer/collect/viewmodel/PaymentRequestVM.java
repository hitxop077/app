package net.one97.paytm.moneytransfer.collect.viewmodel;

import Io.AuthMandateRequestModelPlugin;
import Io.MandateDefaultResponseModelPlugin;
import Io.MandateItem;
import android.app.Application;
import android.os.SystemClock;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import com.android.volley.VolleyError;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.pluginupi.common.model.H8UuVVi;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.transaction.I1KGSb0S;
import net.one97.paytm.pluginupi.common.model.transaction.Jg4Z0Io9;
import net.one97.paytm.pluginupi.common.model.transaction.QChIE25g;
import net.one97.paytm.pluginupi.common.model.transaction.YcaGN;
import net.one97.paytm.pluginupi.common.network.Lx1jI;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.upi.transaction.common.models.BlockUserResponse;
import net.one97.paytm.upi.transaction.common.models.BlockedUserItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0087\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b'\n\u0002\u0010\t\n\u0002\b\u0015*\u0001\u0010\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001d\u001a \u0012\u001c\u0012\u001a\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001c\u0018\u00010\u00190\u0018¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010 \u001a \u0012\u001c\u0012\u001a\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001f0\u001aj\b\u0012\u0004\u0012\u00020\u001f`\u001c\u0018\u00010\u00190\u0018¢\u0006\u0004\b \u0010\u001eJ)\u0010!\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e0\u001aj\b\u0012\u0004\u0012\u00020\u000e`\u001c0\u00190\u0018¢\u0006\u0004\b!\u0010\u001eJ\u001b\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00190\u0018¢\u0006\u0004\b\"\u0010\u001eJ\u001b\u0010#\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00190\u0018¢\u0006\u0004\b#\u0010\u001eJ\u001b\u0010$\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00190\u0018¢\u0006\u0004\b$\u0010\u001eJ\u0019\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u00190\u0018¢\u0006\u0004\b&\u0010\u001eJ!\u0010+\u001a\u00020\u00152\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J#\u0010.\u001a\u00020\u00152\b\b\u0002\u0010*\u001a\u00020)2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010)¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00152\b\b\u0002\u0010(\u001a\u00020'¢\u0006\u0004\b0\u00101J\u001f\u00102\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010*\u001a\u00020)¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\u00020\u00152\u0006\u00104\u001a\u00020\u000e2\b\b\u0002\u0010*\u001a\u00020)¢\u0006\u0004\b5\u00103J\u001f\u00106\u001a\u00020\u00152\u0006\u00104\u001a\u00020\u001b2\b\b\u0002\u0010*\u001a\u00020)¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u0015¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u0015¢\u0006\u0004\b:\u00109J\r\u0010;\u001a\u00020\u0015¢\u0006\u0004\b;\u00109J\r\u0010=\u001a\u00020<¢\u0006\u0004\b=\u0010>J\u0015\u0010@\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u0013¢\u0006\u0004\b@\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\"\u0010T\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u00101R\"\u0010[\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010_\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010P\u001a\u0004\b]\u0010R\"\u0004\b^\u00101R\"\u0010c\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010P\u001a\u0004\ba\u0010R\"\u0004\bb\u00101R\u0016\u0010g\u001a\u00020d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR4\u0010j\u001a \u0012\u001c\u0012\u001a\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001f0\u001aj\b\u0012\u0004\u0012\u00020\u001f`\u001c\u0018\u00010\u00190\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR4\u0010l\u001a \u0012\u001c\u0012\u001a\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001c\u0018\u00010\u00190\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010iR2\u0010n\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e0\u001aj\b\u0012\u0004\u0012\u00020\u000e`\u001c0\u00190\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010iR$\u0010p\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00190\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010iR$\u0010r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00190\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010iR$\u0010t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00190\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010iR\"\u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u00190\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010iR\u0014\u0010x\u001a\u00020)8\u0002X\u0082D¢\u0006\u0006\n\u0004\bw\u0010V¨\u0006y"}, d2 = {"Lnet/one97/paytm/moneytransfer/collect/viewmodel/PaymentRequestVM;", "Landroidx/lifecycle/AndroidViewModel;", "Lip/MY3jR;", "upiPassbookRepository", "LHo/AAnYcst;", "dataSourceRepository", "Luk/MY3jR;", "upiRegistrationRepository", "LMe/AAnYcst;", "collectDataSourceRepo", "Landroid/app/Application;", "pApplication", "<init>", "(Lip/MY3jR;LHo/AAnYcst;Luk/MY3jR;LMe/AAnYcst;Landroid/app/Application;)V", "Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;", "pendingRequest", "net/one97/paytm/moneytransfer/collect/viewmodel/PaymentRequestVM$RFQ3AA8", "t6NhO2", "(Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;)Lnet/one97/paytm/moneytransfer/collect/viewmodel/PaymentRequestVM$RFQ3AA8;", "LIo/HicDZW;", "_mandateItem", "", "i8UtiT", "(LIo/HicDZW;)V", "Landroidx/lifecycle/AfGFIA;", "LGe/MY3jR;", "Ljava/util/ArrayList;", "Lnet/one97/paytm/upi/transaction/common/models/AAnYcst;", "Lkotlin/collections/ArrayList;", "mO2eijT", "()Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/pluginupi/common/model/transaction/YcaGN;", "aaT6EaG", "lAA5v0F", "kHUok5hr", "zY0gbzI", "fxjjp3L", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "n40GqHTQ", "", "pageNumberRequest", "", "screenName", "bbHLTg0", "(ILjava/lang/String;)V", "rrn", "lLajV96G", "(Ljava/lang/String;Ljava/lang/String;)V", "vtWRdB6", "(I)V", "p5ixf7A", "(Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;Ljava/lang/String;)V", "upiPendingRequestModel", "ueK9oLv", "gUh8W", "(Lnet/one97/paytm/upi/transaction/common/models/AAnYcst;Ljava/lang/String;)V", "m8rcW6", "()V", "hOufK", "cS1hSU", "", "vZ7b2", "()Z", "mandateItem", "hk3cm", "njNibPNp", "Lip/MY3jR;", "vo5p9AUA", "LHo/AAnYcst;", "getDataSourceRepository", "()LHo/AAnYcst;", "gmzPK", "Luk/MY3jR;", "getUpiRegistrationRepository", "()Luk/MY3jR;", "zYD7SXW6", "LMe/AAnYcst;", "xINpNt2d", "Landroid/app/Application;", "fdmP9GD", "I", "xaBTL6e", "()I", "lJEvO", "pageNumber", "vskcqLTQ", "Ljava/lang/String;", "rOicYIrx", "()Ljava/lang/String;", "nTsRtF9", "(Ljava/lang/String;)V", "subReason", "pz7TsV", "dQccS3", "rJZoEBN", "transactionRequestPageNumber", "dNE3s", "rGuJugJ", "setTransactionRequestThreshold", "transactionRequestThreshold", "", "i2VlO", "J", "lastExecutionTimeForBlockedUserRefresh", "zigsCJW", "Landroidx/lifecycle/AfGFIA;", "transactionList", "ca3iT", "blockedUserListLiveData", "bBHqyf", "pendingRequestsLiveData", "xnFvJEz", "declinePaymentRequestsLiveData", "cOkM2", "onRequestMarkedAsBlock", "sRtu3PUY", "onRequestMarkedAsUnBlock", "ytgMq", "_authorizeMandateLiveData", "lw3QOa", "deviceBindingErrorCode", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaymentRequestVM extends AndroidViewModel {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public AfGFIA pendingRequestsLiveData;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public AfGFIA onRequestMarkedAsBlock;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public AfGFIA blockedUserListLiveData;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public int transactionRequestThreshold;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public int pageNumber;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final p630uk.MY3jR upiRegistrationRepository;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public long lastExecutionTimeForBlockedUserRefresh;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final String deviceBindingErrorCode;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final p270ip.MY3jR upiPassbookRepository;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public int transactionRequestPageNumber;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public AfGFIA onRequestMarkedAsUnBlock;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Ho.AAnYcst dataSourceRepository;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String subReason;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Application pApplication;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public AfGFIA declinePaymentRequestsLiveData;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public AfGFIA _authorizeMandateLiveData;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Me.AAnYcst collectDataSourceRepo;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public AfGFIA transactionList;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class AAnYcst implements Ho.AAnYcst.MY3jR {
        public final /* synthetic */ MandateItem vo5p9AUA;

        public AAnYcst(MandateItem mandateItem) {
            this.vo5p9AUA = mandateItem;
        }

        @Override // Ho.AAnYcst.MY3jR
        public void eszJ2B0a(SFMiYa response) {
            String subReason;
            Intrinsics.checkNotNullParameter(response, "response");
            if (response instanceof MandateDefaultResponseModelPlugin) {
                MandateDefaultResponseModelPlugin mandateDefaultResponseModelPlugin = (MandateDefaultResponseModelPlugin) response;
                if (!Intrinsics.areEqual(Hj.MY3jR.FAILURE.getType(), mandateDefaultResponseModelPlugin.getStatus())) {
                    PaymentRequestVM.this._authorizeMandateLiveData.postValue(Ge.MY3jR.C0060MY3jR.rjljd6i(Ge.MY3jR.ivfTYNl, this.vo5p9AUA, false, 2, null));
                    return;
                }
                if (!StringsKt.equals(mandateDefaultResponseModelPlugin.getRespCode(), "1006", true)) {
                    PaymentRequestVM.this._authorizeMandateLiveData.postValue(Ge.MY3jR.C0060MY3jR.rjljd6i(Ge.MY3jR.ivfTYNl, this.vo5p9AUA, false, 2, null));
                    return;
                }
                PaymentRequestVM paymentRequestVM = PaymentRequestVM.this;
                Lx1jI lx1jI = Lx1jI.eszJ2B0a;
                String strOZ7qYn = lx1jI.oZ7qYn(response);
                if (strOZ7qYn == null) {
                    strOZ7qYn = "";
                }
                paymentRequestVM.nTsRtF9(strOZ7qYn);
                if (StringsKt.isBlank(PaymentRequestVM.this.getSubReason()) || (subReason = PaymentRequestVM.this.getSubReason()) == null || subReason.length() == 0) {
                    lx1jI.oyaOvpOs(UhFXwfhx.pOWyalWZ.q1ORKN().mVyDwN(), PaymentRequestVM.this.pApplication.getApplicationContext().getString(XR9Xco.mt_deb_failure_reason), PaymentRequestVM.this.pApplication.getApplicationContext().getString(XR9Xco.mt_deb_failure_sub_reason));
                } else {
                    ZTkvew3.baBvqf(PaymentRequestVM.this.getSubReason());
                }
                ZTkvew3.rrOpSI();
                PaymentRequestVM.this._authorizeMandateLiveData.setValue(Ge.MY3jR.C0060MY3jR.ivfTYNl(Ge.MY3jR.ivfTYNl, new net.one97.paytm.pluginupi.common.network.N1vNRFSd(mandateDefaultResponseModelPlugin.getRespCode(), mandateDefaultResponseModelPlugin.getRespMessage(), "", null), false, 2, null));
            }
        }

        @Override // Ho.AAnYcst.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            String str = n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null;
            if (!Lx1jI.uYRSwDm(str) && (str == null || !StringsKt.equals(str, "1006", true))) {
                PaymentRequestVM.this._authorizeMandateLiveData.postValue(Ge.MY3jR.C0060MY3jR.rjljd6i(Ge.MY3jR.ivfTYNl, this.vo5p9AUA, false, 2, null));
            } else {
                ZTkvew3.rrOpSI();
                PaymentRequestVM.this._authorizeMandateLiveData.setValue(Ge.MY3jR.ivfTYNl.aXYSYCVY());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class LNd998w implements Me.AAnYcst.MY3jR {
        public LNd998w() {
        }

        @Override // Me.AAnYcst.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            ArrayList arrayList;
            BlockUserResponse blockUserResponse;
            ArrayList<BlockedUserItem> blockedUserList;
            if (sFMiYa instanceof BlockUserResponse) {
                if (PaymentRequestVM.this.getPageNumber() == 1) {
                    Ge.MY3jR.C0060MY3jR c0060MY3jR = Ge.MY3jR.ivfTYNl;
                    ArrayList<BlockedUserItem> blockedUserList2 = ((BlockUserResponse) sFMiYa).getBlockedUserList();
                    if (blockedUserList2 == null) {
                        blockedUserList2 = new ArrayList<>();
                    }
                    PaymentRequestVM.this.getBlockedUserListLiveData().setValue(Ge.MY3jR.C0060MY3jR.rjljd6i(c0060MY3jR, blockedUserList2, false, 2, null));
                } else {
                    Ge.MY3jR mY3jR = (Ge.MY3jR) PaymentRequestVM.this.getBlockedUserListLiveData().getValue();
                    if (mY3jR == null || (arrayList = (ArrayList) mY3jR.eszJ2B0a()) == null) {
                        arrayList = new ArrayList();
                    }
                    if (!arrayList.isEmpty() && (blockedUserList = (blockUserResponse = (BlockUserResponse) sFMiYa).getBlockedUserList()) != null && !blockedUserList.isEmpty()) {
                        ArrayList<BlockedUserItem> blockedUserList3 = blockUserResponse.getBlockedUserList();
                        Intrinsics.checkNotNull(blockedUserList3);
                        arrayList.addAll(blockedUserList3);
                        PaymentRequestVM.this.getBlockedUserListLiveData().setValue(Ge.MY3jR.C0060MY3jR.rjljd6i(Ge.MY3jR.ivfTYNl, arrayList, false, 2, null));
                    }
                }
                ArrayList<BlockedUserItem> blockedUserList4 = ((BlockUserResponse) sFMiYa).getBlockedUserList();
                if (blockedUserList4 == null || blockedUserList4.isEmpty()) {
                    PaymentRequestVM.this.lJEvO(PaymentRequestVM.this.getPageNumber() - 1);
                }
            }
        }

        @Override // Me.AAnYcst.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            PaymentRequestVM.this.getBlockedUserListLiveData().setValue(Ge.MY3jR.C0060MY3jR.ivfTYNl(Ge.MY3jR.ivfTYNl, n1vNRFSd, false, 2, null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class MY3jR implements Me.AAnYcst.InterfaceC0122AAnYcst {
        public final /* synthetic */ QChIE25g aXYSYCVY;

        public MY3jR(QChIE25g qChIE25g) {
            this.aXYSYCVY = qChIE25g;
        }

        @Override // Me.AAnYcst.InterfaceC0122AAnYcst
        public void eszJ2B0a(SFMiYa response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response instanceof H8UuVVi) {
                H8UuVVi h8UuVVi = (H8UuVVi) response;
                if (StringsKt.equals(Ae.AAnYcst.XbU7b.SUCCESS.getType(), h8UuVVi.getStatus(), true)) {
                    PaymentRequestVM.this.onRequestMarkedAsBlock.setValue(Ge.MY3jR.C0060MY3jR.rjljd6i(Ge.MY3jR.ivfTYNl, this.aXYSYCVY, false, 2, null));
                } else if (!StringsKt.equals(PaymentRequestVM.this.deviceBindingErrorCode, h8UuVVi.getRespCode(), true)) {
                    PaymentRequestVM.this.onRequestMarkedAsBlock.postValue(Ge.MY3jR.C0060MY3jR.rjljd6i(Ge.MY3jR.ivfTYNl, this.aXYSYCVY, false, 2, null));
                } else {
                    ZTkvew3.rrOpSI();
                    PaymentRequestVM.this.onRequestMarkedAsBlock.postValue(Ge.MY3jR.ivfTYNl.aXYSYCVY());
                }
            }
        }

        @Override // Me.AAnYcst.InterfaceC0122AAnYcst
        public void onError(VolleyError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            if (!(error instanceof net.one97.paytm.pluginupi.common.network.N1vNRFSd) || !Intrinsics.areEqual(((net.one97.paytm.pluginupi.common.network.N1vNRFSd) error).getmErrorCode(), PaymentRequestVM.this.deviceBindingErrorCode)) {
                PaymentRequestVM.this.onRequestMarkedAsBlock.setValue(Ge.MY3jR.C0060MY3jR.ivfTYNl(Ge.MY3jR.ivfTYNl, new net.one97.paytm.pluginupi.common.network.N1vNRFSd(error, error.getLocalizedMessage()), false, 2, null));
            } else {
                ZTkvew3.rrOpSI();
                PaymentRequestVM.this.onRequestMarkedAsBlock.postValue(Ge.MY3jR.ivfTYNl.aXYSYCVY());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class N1vNRFSd implements Me.AAnYcst.MY3jR {
        public N1vNRFSd() {
        }

        @Override // Me.AAnYcst.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (sFMiYa instanceof Jg4Z0Io9) {
                PaymentRequestVM.this.getPendingRequestsLiveData().setValue(Ge.MY3jR.C0060MY3jR.rjljd6i(Ge.MY3jR.ivfTYNl, ((Jg4Z0Io9) sFMiYa).getPendingRequests(), false, 2, null));
            }
        }

        @Override // Me.AAnYcst.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            PaymentRequestVM.this.getPendingRequestsLiveData().setValue(Ge.MY3jR.C0060MY3jR.ivfTYNl(Ge.MY3jR.ivfTYNl, n1vNRFSd, false, 2, null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class RFQ3AA8 implements p270ip.MY3jR.InterfaceC1457MY3jR {
        public final /* synthetic */ QChIE25g aXYSYCVY;

        public RFQ3AA8(QChIE25g qChIE25g) {
            this.aXYSYCVY = qChIE25g;
        }

        @Override // p270ip.MY3jR.InterfaceC1457MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            Intrinsics.checkNotNull(sFMiYa, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.BaseUpiResponsePlugin");
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.model.AAnYcst) sFMiYa;
            if (aAnYcst.isSuccess()) {
                PaymentRequestVM.this.getDeclinePaymentRequestsLiveData().setValue(Ge.MY3jR.C0060MY3jR.rjljd6i(Ge.MY3jR.ivfTYNl, this.aXYSYCVY, false, 2, null));
            } else if (!StringsKt.equals("1006", aAnYcst.getResponse(), true)) {
                PaymentRequestVM.this.getDeclinePaymentRequestsLiveData().setValue(Ge.MY3jR.C0060MY3jR.rjljd6i(Ge.MY3jR.ivfTYNl, this.aXYSYCVY, false, 2, null));
            } else {
                ZTkvew3.rrOpSI();
                PaymentRequestVM.this.getDeclinePaymentRequestsLiveData().setValue(Ge.MY3jR.ivfTYNl.eLbhX59K(this.aXYSYCVY));
            }
        }

        @Override // p270ip.MY3jR.InterfaceC1457MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            PaymentRequestVM.this.getDeclinePaymentRequestsLiveData().setValue(Ge.MY3jR.C0060MY3jR.ivfTYNl(Ge.MY3jR.ivfTYNl, n1vNRFSd, false, 2, null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class W7Cnq5 implements Me.AAnYcst.InterfaceC0122AAnYcst {
        public final /* synthetic */ BlockedUserItem aXYSYCVY;

        public W7Cnq5(BlockedUserItem blockedUserItem) {
            this.aXYSYCVY = blockedUserItem;
        }

        @Override // Me.AAnYcst.InterfaceC0122AAnYcst
        public void eszJ2B0a(SFMiYa response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response instanceof H8UuVVi) {
                H8UuVVi h8UuVVi = (H8UuVVi) response;
                if (StringsKt.equals(Ae.AAnYcst.XbU7b.SUCCESS.getType(), h8UuVVi.getStatus(), true)) {
                    PaymentRequestVM.this.onRequestMarkedAsUnBlock.setValue(Ge.MY3jR.C0060MY3jR.rjljd6i(Ge.MY3jR.ivfTYNl, this.aXYSYCVY, false, 2, null));
                    PaymentRequestVM.lRish(PaymentRequestVM.this, null, null, 3, null);
                } else if (StringsKt.equals(PaymentRequestVM.this.deviceBindingErrorCode, h8UuVVi.getRespCode(), true)) {
                    ZTkvew3.rrOpSI();
                    PaymentRequestVM.this.onRequestMarkedAsUnBlock.postValue(Ge.MY3jR.ivfTYNl.aXYSYCVY());
                } else {
                    PaymentRequestVM.this.onRequestMarkedAsUnBlock.postValue(Ge.MY3jR.C0060MY3jR.rjljd6i(Ge.MY3jR.ivfTYNl, this.aXYSYCVY, false, 2, null));
                    PaymentRequestVM.lRish(PaymentRequestVM.this, null, null, 3, null);
                }
            }
        }

        @Override // Me.AAnYcst.InterfaceC0122AAnYcst
        public void onError(VolleyError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            if (!(error instanceof net.one97.paytm.pluginupi.common.network.N1vNRFSd) || !Intrinsics.areEqual(((net.one97.paytm.pluginupi.common.network.N1vNRFSd) error).getmErrorCode(), PaymentRequestVM.this.deviceBindingErrorCode)) {
                PaymentRequestVM.this.onRequestMarkedAsUnBlock.setValue(Ge.MY3jR.C0060MY3jR.ivfTYNl(Ge.MY3jR.ivfTYNl, new net.one97.paytm.pluginupi.common.network.N1vNRFSd(error, error.getLocalizedMessage()), false, 2, null));
            } else {
                ZTkvew3.rrOpSI();
                PaymentRequestVM.this.onRequestMarkedAsUnBlock.postValue(Ge.MY3jR.ivfTYNl.aXYSYCVY());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class XbU7b implements Me.AAnYcst.MY3jR {
        public XbU7b() {
        }

        @Override // Me.AAnYcst.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (sFMiYa instanceof I1KGSb0S) {
                I1KGSb0S i1KGSb0S = (I1KGSb0S) sFMiYa;
                PaymentRequestVM.this.getTransactionList().setValue(Ge.MY3jR.C0060MY3jR.rjljd6i(Ge.MY3jR.ivfTYNl, i1KGSb0S.getTransactions(), false, 2, null));
                ArrayList<YcaGN> transactions = i1KGSb0S.getTransactions();
                if (transactions == null || transactions.isEmpty() || i1KGSb0S.getTransactions().size() < PaymentRequestVM.this.getTransactionRequestThreshold()) {
                    PaymentRequestVM.this.rJZoEBN(-1);
                }
            }
        }

        @Override // Me.AAnYcst.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            PaymentRequestVM.this.getTransactionList().setValue(Ge.MY3jR.C0060MY3jR.ivfTYNl(Ge.MY3jR.ivfTYNl, n1vNRFSd, false, 2, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentRequestVM(p270ip.MY3jR upiPassbookRepository, Ho.AAnYcst dataSourceRepository, p630uk.MY3jR upiRegistrationRepository, Me.AAnYcst collectDataSourceRepo, Application pApplication) {
        super(pApplication);
        Intrinsics.checkNotNullParameter(upiPassbookRepository, "upiPassbookRepository");
        Intrinsics.checkNotNullParameter(dataSourceRepository, "dataSourceRepository");
        Intrinsics.checkNotNullParameter(upiRegistrationRepository, "upiRegistrationRepository");
        Intrinsics.checkNotNullParameter(collectDataSourceRepo, "collectDataSourceRepo");
        Intrinsics.checkNotNullParameter(pApplication, "pApplication");
        this.upiPassbookRepository = upiPassbookRepository;
        this.dataSourceRepository = dataSourceRepository;
        this.upiRegistrationRepository = upiRegistrationRepository;
        this.collectDataSourceRepo = collectDataSourceRepo;
        this.pApplication = pApplication;
        this.subReason = "";
        this.transactionRequestThreshold = 18;
        this.transactionList = new AfGFIA();
        this.blockedUserListLiveData = new AfGFIA();
        this.pendingRequestsLiveData = new AfGFIA();
        this.declinePaymentRequestsLiveData = new AfGFIA();
        this.onRequestMarkedAsBlock = new AfGFIA();
        this.onRequestMarkedAsUnBlock = new AfGFIA();
        this._authorizeMandateLiveData = new AfGFIA();
        this.deviceBindingErrorCode = "1006";
    }

    public static /* synthetic */ void kYt7w(PaymentRequestVM paymentRequestVM, BlockedUserItem blockedUserItem, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "";
        }
        paymentRequestVM.gUh8W(blockedUserItem, str);
    }

    public static /* synthetic */ void lRish(PaymentRequestVM paymentRequestVM, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        paymentRequestVM.lLajV96G(str, str2);
    }

    public static /* synthetic */ void pYrsb(PaymentRequestVM paymentRequestVM, QChIE25g qChIE25g, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "";
        }
        paymentRequestVM.p5ixf7A(qChIE25g, str);
    }

    public static /* synthetic */ void vY04b(PaymentRequestVM paymentRequestVM, QChIE25g qChIE25g, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "";
        }
        paymentRequestVM.ueK9oLv(qChIE25g, str);
    }

    public static /* synthetic */ void znIff(PaymentRequestVM paymentRequestVM, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            str = "";
        }
        paymentRequestVM.bbHLTg0(i10, str);
    }

    /* JADX INFO: renamed from: aaT6EaG, reason: from getter */
    public final AfGFIA getTransactionList() {
        return this.transactionList;
    }

    public final void bbHLTg0(int pageNumberRequest, String screenName) {
        int i10;
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        if (pageNumberRequest == 0 || (i10 = this.pageNumber) == 0) {
            this.pageNumber = 1;
            getBlockedUserListLiveData().setValue(Ge.MY3jR.C0060MY3jR.dUI84(Ge.MY3jR.ivfTYNl, false, 1, null));
        } else {
            this.pageNumber = i10 + 1;
        }
        this.collectDataSourceRepo.eLbhX59K(new LNd998w(), "", this.pageNumber, screenName);
    }

    public final void cS1hSU() {
        this.blockedUserListLiveData.setValue(null);
    }

    /* JADX INFO: renamed from: dQccS3, reason: from getter */
    public final int getTransactionRequestPageNumber() {
        return this.transactionRequestPageNumber;
    }

    /* JADX INFO: renamed from: fxjjp3L, reason: from getter */
    public final AfGFIA getOnRequestMarkedAsUnBlock() {
        return this.onRequestMarkedAsUnBlock;
    }

    public final void gUh8W(BlockedUserItem upiPendingRequestModel, String screenName) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.collectDataSourceRepo.eszJ2B0a(new W7Cnq5(upiPendingRequestModel), "", upiPendingRequestModel.getPayeeVPA(), "", upiPendingRequestModel.getPayeeName(), "R", screenName, "", Boolean.FALSE, upiPendingRequestModel.getPayerPspName());
    }

    public final void hOufK() {
        this.onRequestMarkedAsBlock.setValue(null);
    }

    public final void hk3cm(MandateItem mandateItem) {
        Intrinsics.checkNotNullParameter(mandateItem, "mandateItem");
        i8UtiT(mandateItem);
    }

    public final void i8UtiT(MandateItem _mandateItem) {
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
        String vpa = _mandateItem.getPayer().getVpa();
        String str4 = vpa == null ? "" : vpa;
        String accRefId = _mandateItem.getAccRefId();
        AuthMandateRequestModelPlugin authMandateRequestModelPlugin = new AuthMandateRequestModelPlugin(txnId, strC1pvtY, type2, "", umn, str3, str4, accRefId == null ? "" : accRefId, str2);
        this._authorizeMandateLiveData.setValue(Ge.MY3jR.C0060MY3jR.dUI84(Ge.MY3jR.ivfTYNl, false, 1, null));
        this.dataSourceRepository.eLbhX59K(authMandateRequestModelPlugin, new AAnYcst(_mandateItem));
    }

    /* JADX INFO: renamed from: kHUok5hr, reason: from getter */
    public final AfGFIA getDeclinePaymentRequestsLiveData() {
        return this.declinePaymentRequestsLiveData;
    }

    /* JADX INFO: renamed from: lAA5v0F, reason: from getter */
    public final AfGFIA getPendingRequestsLiveData() {
        return this.pendingRequestsLiveData;
    }

    public final void lJEvO(int i10) {
        this.pageNumber = i10;
    }

    public final void lLajV96G(String screenName, String rrn) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        getPendingRequestsLiveData().setValue(Ge.MY3jR.C0060MY3jR.dUI84(Ge.MY3jR.ivfTYNl, false, 1, null));
        this.collectDataSourceRepo.aXYSYCVY(new N1vNRFSd(), "", screenName, rrn);
    }

    public final void m8rcW6() {
        this.onRequestMarkedAsUnBlock.setValue(null);
    }

    /* JADX INFO: renamed from: mO2eijT, reason: from getter */
    public final AfGFIA getBlockedUserListLiveData() {
        return this.blockedUserListLiveData;
    }

    /* JADX INFO: renamed from: n40GqHTQ, reason: from getter */
    public final AfGFIA get_authorizeMandateLiveData() {
        return this._authorizeMandateLiveData;
    }

    public final void nTsRtF9(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subReason = str;
    }

    public final void p5ixf7A(QChIE25g pendingRequest, String screenName) {
        Intrinsics.checkNotNullParameter(pendingRequest, "pendingRequest");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Ge.AAnYcst aAnYcst = Ge.AAnYcst.LOADING;
        Ge.MY3jR mY3jR = (Ge.MY3jR) getDeclinePaymentRequestsLiveData().getValue();
        if (aAnYcst != (mY3jR != null ? mY3jR.eLbhX59K() : null)) {
            getDeclinePaymentRequestsLiveData().setValue(Ge.MY3jR.C0060MY3jR.dUI84(Ge.MY3jR.ivfTYNl, false, 1, null));
            this.upiPassbookRepository.rjljd6i(t6NhO2(pendingRequest), "PaymentRequest", "", pendingRequest.getPayeeVa(), pendingRequest.getPayerVa(), pendingRequest.getAmount(), pendingRequest.getNote(), pendingRequest.getAmount(), pendingRequest.getTxnId(), "R", PaymentBankConstants.EXTRA_ALL_SLFD, screenName, pendingRequest.getPayerDefaultAccRefId(), pendingRequest.getPayerPspName());
        }
    }

    /* JADX INFO: renamed from: rGuJugJ, reason: from getter */
    public final int getTransactionRequestThreshold() {
        return this.transactionRequestThreshold;
    }

    public final void rJZoEBN(int i10) {
        this.transactionRequestPageNumber = i10;
    }

    /* JADX INFO: renamed from: rOicYIrx, reason: from getter */
    public final String getSubReason() {
        return this.subReason;
    }

    public final RFQ3AA8 t6NhO2(QChIE25g pendingRequest) {
        return new RFQ3AA8(pendingRequest);
    }

    public final void ueK9oLv(QChIE25g upiPendingRequestModel, String screenName) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Me.AAnYcst aAnYcst = this.collectDataSourceRepo;
        MY3jR mY3jR = new MY3jR(upiPendingRequestModel);
        String payeeVa = upiPendingRequestModel.getPayeeVa();
        String payerVa = upiPendingRequestModel.getPayerVa();
        String payeeName = upiPendingRequestModel.getPayeeName();
        String txnId = upiPendingRequestModel.getTxnId();
        if (txnId == null) {
            txnId = "";
        }
        aAnYcst.eszJ2B0a(mY3jR, "", payeeVa, payerVa, payeeName, PaymentBankConstants.EXTRA_ALL_SLFD, screenName, txnId, Boolean.TRUE, upiPendingRequestModel.getPayerPspName());
    }

    public final boolean vZ7b2() {
        if (SystemClock.elapsedRealtime() - this.lastExecutionTimeForBlockedUserRefresh < 30000) {
            String simpleName = PaymentRequestVM.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            O0DWnU.eszJ2B0a(simpleName, "checkContinuousPendingRequest true");
            return false;
        }
        String simpleName2 = PaymentRequestVM.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
        O0DWnU.eszJ2B0a(simpleName2, "checkContinuousPendingRequest false");
        this.lastExecutionTimeForBlockedUserRefresh = SystemClock.elapsedRealtime();
        return true;
    }

    public final void vtWRdB6(int pageNumberRequest) {
        int i10;
        if (pageNumberRequest == 0 || (i10 = this.transactionRequestPageNumber) == 0) {
            this.transactionRequestPageNumber = 1;
            getTransactionList().setValue(Ge.MY3jR.C0060MY3jR.dUI84(Ge.MY3jR.ivfTYNl, false, 1, null));
        } else if (i10 == -1) {
            return;
        } else {
            this.transactionRequestPageNumber = i10 + 1;
        }
        p780zo.RFQ3AA8 rfq3aa8 = new p780zo.RFQ3AA8();
        zo.RFQ3AA8.N1vNRFSd n1vNRFSd = new zo.RFQ3AA8.N1vNRFSd();
        n1vNRFSd.setParam("date");
        n1vNRFSd.setOrder("dsc");
        rfq3aa8.setSort(n1vNRFSd);
        rfq3aa8.setPageNo(this.transactionRequestPageNumber);
        rfq3aa8.setPageSize(this.transactionRequestThreshold);
        this.collectDataSourceRepo.zDWsfFRp(new XbU7b(), "", rfq3aa8);
    }

    /* JADX INFO: renamed from: xaBTL6e, reason: from getter */
    public final int getPageNumber() {
        return this.pageNumber;
    }

    /* JADX INFO: renamed from: zY0gbzI, reason: from getter */
    public final AfGFIA getOnRequestMarkedAsBlock() {
        return this.onRequestMarkedAsBlock;
    }
}
