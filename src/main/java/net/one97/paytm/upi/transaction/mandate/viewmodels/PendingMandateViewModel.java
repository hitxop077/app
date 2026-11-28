package net.one97.paytm.upi.transaction.mandate.viewmodels;

import Ho.AAnYcst;
import Io.AuthMandateRequestModelPlugin;
import Io.MandateDefaultResponseModelPlugin;
import Io.MandateItem;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ZKBAd;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.model.JQAVH;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.transaction.mandate.utils.Lx1jI;
import net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010!\u001a\n \u001e*\u0004\u0018\u00010\u001d0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R&\u00106\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0302018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R \u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000702018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00105R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R \u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f02018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00105R#\u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f020?8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/viewmodels/PendingMandateViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lnet/one97/paytm/upi/transaction/mandate/utils/MandateMpinHelper$MY3jR;", "Landroid/app/Application;", CJRConstants.APP, "<init>", "(Landroid/app/Application;)V", "", "mpin", "", "wsnPLH", "(Ljava/lang/String;)V", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "userUpiDetails", "vBYu1", "(Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;)V", "rtsRj", "()V", "txnId", "bzHsCEa", "(Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/upi/transaction/mandate/utils/Lx1jI;", AddMoneyConstants.THIRD_PARTY_ERROR, "oFBLnx7", "(Lnet/one97/paytm/upi/transaction/mandate/utils/Lx1jI;)V", "njNibPNp", "Landroid/app/Application;", "getApp", "()Landroid/app/Application;", "LHo/AAnYcst;", "kotlin.jvm.PlatformType", "vo5p9AUA", "LHo/AAnYcst;", "upiMandateRepository", "Lnet/one97/paytm/upi/transaction/mandate/utils/MandateMpinHelper;", "gmzPK", "Lnet/one97/paytm/upi/transaction/mandate/utils/MandateMpinHelper;", "mpinHelper", "LIo/HicDZW;", "zYD7SXW6", "LIo/HicDZW;", "_mandateItem", "xINpNt2d", "Ljava/lang/String;", "_authorizationType", "Lnet/one97/paytm/pluginupi/common/model/JQAVH;", "fdmP9GD", "Lnet/one97/paytm/pluginupi/common/model/JQAVH;", "_payerSelectedBank", "Landroidx/lifecycle/AfGFIA;", "LHo/MY3jR;", "", "vskcqLTQ", "Landroidx/lifecycle/AfGFIA;", "_pendingMandateData", "pz7TsV", "_authorizeMandateLiveData", "LIo/W7Cnq5;", "dNE3s", "LIo/W7Cnq5;", "mandateDefaultResponseModel", "i2VlO", "_openSetMpinScreen", "Landroidx/lifecycle/ZKBAd;", "zigsCJW", "Landroidx/lifecycle/ZKBAd;", "getOpenSetMpinScreen", "()Landroidx/lifecycle/ZKBAd;", "openSetMpinScreen", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PendingMandateViewModel extends AndroidViewModel implements MandateMpinHelper.MY3jR {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public MandateDefaultResponseModelPlugin mandateDefaultResponseModel;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public JQAVH _payerSelectedBank;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final MandateMpinHelper mpinHelper;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final AfGFIA _openSetMpinScreen;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Application app;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final AfGFIA _authorizeMandateLiveData;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final AAnYcst upiMandateRepository;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final AfGFIA _pendingMandateData;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String _authorizationType;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public MandateItem _mandateItem;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final ZKBAd openSetMpinScreen;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements AAnYcst.MY3jR {
        public MY3jR() {
        }

        @Override // Ho.AAnYcst.MY3jR
        public void eszJ2B0a(SFMiYa response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response instanceof MandateDefaultResponseModelPlugin) {
                MandateDefaultResponseModelPlugin mandateDefaultResponseModelPlugin = (MandateDefaultResponseModelPlugin) response;
                if (Intrinsics.areEqual(Hj.MY3jR.FAILURE.getType(), mandateDefaultResponseModelPlugin.getStatus())) {
                    PendingMandateViewModel.this._authorizeMandateLiveData.setValue(Ho.MY3jR.C0074MY3jR.eLbhX59K(Ho.MY3jR.ivfTYNl, new N1vNRFSd(mandateDefaultResponseModelPlugin.getRespCode(), mandateDefaultResponseModelPlugin.getRespMessage(), "", null), false, 2, null));
                } else {
                    PendingMandateViewModel.this._authorizeMandateLiveData.setValue(Ho.MY3jR.C0074MY3jR.dUI84(Ho.MY3jR.ivfTYNl, mandateDefaultResponseModelPlugin.getRespMessage(), false, 2, null));
                    PendingMandateViewModel.this.mandateDefaultResponseModel = mandateDefaultResponseModelPlugin;
                }
            }
        }

        @Override // Ho.AAnYcst.MY3jR
        public void onError(N1vNRFSd n1vNRFSd) {
            PendingMandateViewModel.this._authorizeMandateLiveData.setValue(Ho.MY3jR.C0074MY3jR.eLbhX59K(Ho.MY3jR.ivfTYNl, n1vNRFSd, false, 2, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PendingMandateViewModel(Application app2) {
        super(app2);
        Intrinsics.checkNotNullParameter(app2, "app");
        this.app = app2;
        this.upiMandateRepository = Rn.MY3jR.aXYSYCVY(getApplication());
        Context applicationContext = app2.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        MandateMpinHelper mandateMpinHelper = new MandateMpinHelper(applicationContext);
        this.mpinHelper = mandateMpinHelper;
        this._pendingMandateData = new AfGFIA();
        this._authorizeMandateLiveData = new AfGFIA();
        AfGFIA afGFIA = new AfGFIA();
        this._openSetMpinScreen = afGFIA;
        this.openSetMpinScreen = afGFIA;
        mandateMpinHelper.mTWLV(this);
    }

    private final void wsnPLH(String mpin) {
        String accRefId;
        MandateItem mandateItem = this._mandateItem;
        MandateItem mandateItem2 = null;
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem = null;
        }
        String txnId = mandateItem.getTxnId();
        String strC1pvtY = ZTkvew3.c1pvtY(getApplication());
        Intrinsics.checkNotNullExpressionValue(strC1pvtY, "getDeviceId(...)");
        String str = this._authorizationType;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_authorizationType");
            str = null;
        }
        MandateItem mandateItem3 = this._mandateItem;
        if (mandateItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem3 = null;
        }
        String umn = mandateItem3.getUmn();
        MandateItem mandateItem4 = this._mandateItem;
        if (mandateItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem4 = null;
        }
        String bankIfsc = mandateItem4.getPayer().getBankIfsc();
        Intrinsics.checkNotNull(bankIfsc);
        MandateItem mandateItem5 = this._mandateItem;
        if (mandateItem5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
        } else {
            mandateItem2 = mandateItem5;
        }
        String bankAccount = mandateItem2.getPayer().getBankAccount();
        Intrinsics.checkNotNull(bankAccount);
        JQAVH jqavh = this._payerSelectedBank;
        if (jqavh == null || (accRefId = jqavh.getAccRefId()) == null) {
            accRefId = "";
        }
        this.upiMandateRepository.eLbhX59K(new AuthMandateRequestModelPlugin(txnId, strC1pvtY, str, mpin, umn, bankIfsc, bankAccount, accRefId, ""), new MY3jR());
    }

    @Override // net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper.MY3jR
    public void bzHsCEa(String mpin, String txnId) {
        Intrinsics.checkNotNullParameter(mpin, "mpin");
        wsnPLH(mpin);
    }

    @Override // net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper.MY3jR
    public void oFBLnx7(Lx1jI error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper.MY3jR
    public void vBYu1(ItX6BnZf userUpiDetails) {
        Intrinsics.checkNotNullParameter(userUpiDetails, "userUpiDetails");
        this._openSetMpinScreen.postValue(Ho.MY3jR.C0074MY3jR.dUI84(Ho.MY3jR.ivfTYNl, userUpiDetails, false, 2, null));
    }

    @Override // net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper.MY3jR
    public void rtsRj() {
    }
}
