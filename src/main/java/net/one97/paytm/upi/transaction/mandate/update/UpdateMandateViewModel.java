package net.one97.paytm.upi.transaction.mandate.update;

import Hj.Lx1jI;
import Io.MandateDefaultResponseModelPlugin;
import Io.MandateItem;
import Io.VI3TfJlk;
import Mj.UpiBankPspDetail;
import Mj.UpiCredsAllowed;
import Mj.UpiSinglePspBankAccount;
import Wo.VVpVRy;
import Zo.CreateMandateUiModelPlugin;
import Zo.UpdateInfo;
import android.R;
import android.app.Activity;
import android.app.Application;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.network.XbU7b;
import net.one97.paytm.pluginupi.common.repository.GU39Hcg;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.upi.transaction.mandate.update.UpdateMandateViewModel;
import net.one97.paytm.upi.transaction.mandate.utils.Bv3FS;
import net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010!\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b#\u0010$J%\u0010)\u001a\u00020\r2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020%¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b.\u0010\u0014J)\u00102\u001a\u00020\u00122\u0006\u00100\u001a\u00020/2\b\u0010-\u001a\u0004\u0018\u00010\r2\b\u00101\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b2\u00103J!\u00104\u001a\u00020\u00122\u0006\u00100\u001a\u00020/2\b\u00101\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0012H\u0007¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0012H\u0016¢\u0006\u0004\b8\u00107J!\u0010:\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\r2\b\u00109\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010>\u001a\u00020\u00122\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\r\u0010A\u001a\u00020@¢\u0006\u0004\bA\u0010BJ\r\u0010D\u001a\u00020C¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010C¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u0004\u0018\u00010\u001d2\u0006\u0010H\u001a\u00020\r¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020\u0012¢\u0006\u0004\bK\u00107R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\"\u0010[\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020X\u0018\u00010W0V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR*\u0010b\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\\\u0010]\u0012\u0004\ba\u00107\u001a\u0004\b^\u0010_\"\u0004\b`\u0010\u0014R\u0018\u0010d\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010]R*\u0010i\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\be\u0010]\u0012\u0004\bh\u00107\u001a\u0004\bf\u0010_\"\u0004\bg\u0010\u0014R(\u0010-\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bj\u0010]\u0012\u0004\bm\u00107\u001a\u0004\bk\u0010_\"\u0004\bl\u0010\u0014R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bn\u0010oR(\u0010x\u001a\u00020p8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bq\u0010r\u0012\u0004\bw\u00107\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR#\u0010}\u001a\n y*\u0004\u0018\u00010\r0\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010_R\u0017\u0010\u0080\u0001\u001a\u00020X8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001a\u0010\u0082\u0001\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010]R\u001a\u0010\u0086\u0001\u001a\u00030\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R#\u0010\u0089\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00160\u0087\u00010V8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010ZR*\u0010\u008f\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00160\u0087\u00010\u008a\u00018\u0006¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0016\u0010\u0091\u0001\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010]R\u0016\u0010\u0093\u0001\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010]R#\u0010\u0095\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020X\u0018\u00010W0\u008a\u00018F¢\u0006\b\u001a\u0006\b\u0094\u0001\u0010\u008e\u0001¨\u0006\u0096\u0001"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/update/UpdateMandateViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/upi/transaction/mandate/utils/MandateMpinHelper$MY3jR;", "Landroid/app/Application;", CJRConstants.APP, "Lnet/one97/paytm/pluginupi/common/repository/GU39Hcg;", "upiProfileRepository", "LHo/AAnYcst;", "mandateRepository", "Lnet/one97/paytm/upi/transaction/mandate/utils/MandateMpinHelper;", "mpinHelper", "<init>", "(Landroid/app/Application;Lnet/one97/paytm/pluginupi/common/repository/GU39Hcg;LHo/AAnYcst;Lnet/one97/paytm/upi/transaction/mandate/utils/MandateMpinHelper;)V", "", "date", "i8UtiT", "(Ljava/lang/String;)Ljava/lang/String;", "mpin", "", "dQccS3", "(Ljava/lang/String;)V", "rGuJugJ", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "userUpiDetails", "vBYu1", "(Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;)V", "resultFormat", "vZ7b2", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "LHj/Lx1jI;", "updateType", "LIo/HicDZW;", "mandateItem", "lLajV96G", "(LHj/Lx1jI;LIo/HicDZW;)V", "lAA5v0F", "(LHj/Lx1jI;)V", "", "year", "month", "dayOfMonth", "lRish", "(III)Ljava/lang/String;", "mO2eijT", "()LHj/Lx1jI;", "updatedAmount", "rOicYIrx", "Landroid/app/Activity;", "activity", HicDZW.KEY_ACC_REF_ID, "vtWRdB6", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V", "pRC4y", "(Landroid/app/Activity;Ljava/lang/String;)V", "ueK9oLv", "()V", "rtsRj", "txnId", "bzHsCEa", "(Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/upi/transaction/mandate/utils/Lx1jI;", AddMoneyConstants.THIRD_PARTY_ERROR, "oFBLnx7", "(Lnet/one97/paytm/upi/transaction/mandate/utils/Lx1jI;)V", "LZo/MY3jR;", "vY04b", "()LZo/MY3jR;", "", "pYrsb", "()J", "hk3cm", "(Ljava/lang/Long;)Ljava/lang/String;", "type", "kHUok5hr", "(Ljava/lang/String;)LHj/Lx1jI;", "zY0gbzI", "njNibPNp", "Landroid/app/Application;", "vo5p9AUA", "Lnet/one97/paytm/pluginupi/common/repository/GU39Hcg;", "gmzPK", "LHo/AAnYcst;", "zYD7SXW6", "Lnet/one97/paytm/upi/transaction/mandate/utils/MandateMpinHelper;", "xINpNt2d", "LIo/HicDZW;", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/upi/transaction/mandate/utils/GU39Hcg;", "LIo/W7Cnq5;", "fdmP9GD", "Landroidx/lifecycle/AfGFIA;", "_updateLiveData", "vskcqLTQ", "Ljava/lang/String;", "getValidityEndDate", "()Ljava/lang/String;", "setValidityEndDate", "getValidityEndDate$annotations", "validityEndDate", "pz7TsV", "pauseStartDate", "dNE3s", "getPauseEndDate", "setPauseEndDate", "getPauseEndDate$annotations", "pauseEndDate", "i2VlO", "getUpdatedAmount", "setUpdatedAmount", "getUpdatedAmount$annotations", "zigsCJW", "LHj/Lx1jI;", "LMj/AXWzg4r;", "ca3iT", "LMj/AXWzg4r;", "t6NhO2", "()LMj/AXWzg4r;", "xaBTL6e", "(LMj/AXWzg4r;)V", "getSelectedBankAcc$annotations", "selectedBankAcc", "kotlin.jvm.PlatformType", "bBHqyf", "Lkotlin/Lazy;", "bbHLTg0", SDKConstants.SEQUENCE_NUMBER, "xnFvJEz", "LIo/W7Cnq5;", "mandateDefaultResponseModel", "cOkM2", "ncpiTrustValue", "", "sRtu3PUY", "Z", "isMPinScreenOpened", "LHo/MY3jR;", "ytgMq", "_openSetMpinScreen", "Landroidx/lifecycle/ZKBAd;", "lw3QOa", "Landroidx/lifecycle/ZKBAd;", "p5ixf7A", "()Landroidx/lifecycle/ZKBAd;", "openSetMpinScreen", "qLTwSRg", "mandateSuffix", "kEFka3", "mandatePrefix", "znIff", "updateLiveData", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdateMandateViewModel extends Q5YIo implements MandateMpinHelper.MY3jR {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final Lazy seqNo;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public String ncpiTrustValue;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public UpiSinglePspBankAccount selectedBankAcc;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String pauseEndDate;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final AfGFIA _updateLiveData;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Ho.AAnYcst mandateRepository;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String updatedAmount;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final String mandatePrefix;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final ZKBAd openSetMpinScreen;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Application app;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String pauseStartDate;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final String mandateSuffix;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public boolean isMPinScreenOpened;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final GU39Hcg upiProfileRepository;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String validityEndDate;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public MandateItem mandateItem;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public MandateDefaultResponseModelPlugin mandateDefaultResponseModel;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final AfGFIA _openSetMpinScreen;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final MandateMpinHelper mpinHelper;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public Lx1jI updateType;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Ho.AAnYcst.MY3jR {
        public AAnYcst() {
        }

        @Override // Ho.AAnYcst.MY3jR
        public void eszJ2B0a(SFMiYa response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response instanceof MandateDefaultResponseModelPlugin) {
                MandateDefaultResponseModelPlugin mandateDefaultResponseModelPlugin = (MandateDefaultResponseModelPlugin) response;
                UpdateMandateViewModel.this.mandateDefaultResponseModel = mandateDefaultResponseModelPlugin;
                if (Intrinsics.areEqual(mandateDefaultResponseModelPlugin.getStatus(), "FAILURE")) {
                    if (!StringsKt.equals(mandateDefaultResponseModelPlugin.getRespCode(), "1006", true)) {
                        UpdateMandateViewModel.this._updateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, new net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.MY3jR(mandateDefaultResponseModelPlugin.getRespMessage()), false, 10, null));
                        return;
                    } else {
                        ZTkvew3.rrOpSI();
                        UpdateMandateViewModel.this._updateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.RFQ3AA8.eszJ2B0a, false, 10, null));
                        return;
                    }
                }
                if (!StringsKt.equals(mandateDefaultResponseModelPlugin.getRespCode(), "1006", true)) {
                    UpdateMandateViewModel.this._updateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.SUCCESS, response, null, false, 12, null));
                } else {
                    ZTkvew3.rrOpSI();
                    UpdateMandateViewModel.this._updateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.RFQ3AA8.eszJ2B0a, false, 10, null));
                }
            }
        }

        @Override // Ho.AAnYcst.MY3jR
        public void onError(N1vNRFSd n1vNRFSd) {
            String str = n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null;
            if (StringsKt.equals(str, "1006", true)) {
                ZTkvew3.rrOpSI();
                UpdateMandateViewModel.this._updateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.RFQ3AA8.eszJ2B0a, false, 10, null));
                return;
            }
            if (str == null) {
                str = "";
            }
            if (Gyx10a.ydGaB1bU(str)) {
                UpdateMandateViewModel.this._updateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.JQAVH.eszJ2B0a, false, 10, null));
            } else {
                UpdateMandateViewModel.this._updateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.W7Cnq5.eszJ2B0a, false, 10, null));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Lx1jI.values().length];
            try {
                iArr[Lx1jI.PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lx1jI.UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Ho.AAnYcst.MY3jR {
        public RFQ3AA8() {
        }

        @Override // Ho.AAnYcst.MY3jR
        public void eszJ2B0a(SFMiYa response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response instanceof MandateDefaultResponseModelPlugin) {
                MandateDefaultResponseModelPlugin mandateDefaultResponseModelPlugin = (MandateDefaultResponseModelPlugin) response;
                UpdateMandateViewModel.this.mandateDefaultResponseModel = mandateDefaultResponseModelPlugin;
                if (Intrinsics.areEqual(mandateDefaultResponseModelPlugin.getStatus(), "FAILURE")) {
                    if (!StringsKt.equals(mandateDefaultResponseModelPlugin.getRespCode(), "1006", true)) {
                        UpdateMandateViewModel.this._updateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, new net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.MY3jR(mandateDefaultResponseModelPlugin.getRespMessage()), false, 10, null));
                        return;
                    } else {
                        ZTkvew3.rrOpSI();
                        UpdateMandateViewModel.this._updateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.RFQ3AA8.eszJ2B0a, false, 10, null));
                        return;
                    }
                }
                if (!StringsKt.equals(mandateDefaultResponseModelPlugin.getRespCode(), "1006", true)) {
                    UpdateMandateViewModel.this._updateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.SUCCESS, response, null, false, 12, null));
                } else {
                    ZTkvew3.rrOpSI();
                    UpdateMandateViewModel.this._updateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.RFQ3AA8.eszJ2B0a, false, 10, null));
                }
            }
        }

        @Override // Ho.AAnYcst.MY3jR
        public void onError(N1vNRFSd n1vNRFSd) {
            String str = n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null;
            if (StringsKt.equals(str, "1006", true)) {
                ZTkvew3.rrOpSI();
                UpdateMandateViewModel.this._updateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.RFQ3AA8.eszJ2B0a, false, 10, null));
                return;
            }
            if (str == null) {
                str = "";
            }
            if (Gyx10a.ydGaB1bU(str)) {
                UpdateMandateViewModel.this._updateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.JQAVH.eszJ2B0a, false, 10, null));
            } else {
                UpdateMandateViewModel.this._updateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.W7Cnq5.eszJ2B0a, false, 10, null));
            }
        }
    }

    public UpdateMandateViewModel(Application app2, GU39Hcg upiProfileRepository, Ho.AAnYcst mandateRepository, MandateMpinHelper mpinHelper) {
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(upiProfileRepository, "upiProfileRepository");
        Intrinsics.checkNotNullParameter(mandateRepository, "mandateRepository");
        Intrinsics.checkNotNullParameter(mpinHelper, "mpinHelper");
        this.app = app2;
        this.upiProfileRepository = upiProfileRepository;
        this.mandateRepository = mandateRepository;
        this.mpinHelper = mpinHelper;
        this._updateLiveData = new AfGFIA();
        this.updatedAmount = "";
        this.seqNo = LazyKt.lazy(new Function0() { // from class: Wo.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UpdateMandateViewModel.fxjjp3L();
            }
        });
        AfGFIA afGFIA = new AfGFIA();
        this._openSetMpinScreen = afGFIA;
        this.openSetMpinScreen = afGFIA;
        this.mandateSuffix = "_MANDATE";
        this.mandatePrefix = "BEFORE_";
        mpinHelper.mTWLV(this);
    }

    private final String bbHLTg0() {
        return (String) this.seqNo.getValue();
    }

    public static final String fxjjp3L() {
        return ZTkvew3.fIz14cTt();
    }

    public static final Unit n40GqHTQ(UpdateMandateViewModel updateMandateViewModel, GMtmhHQ it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2 instanceof GMtmhHQ.MY3jR) {
            updateMandateViewModel._updateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.C2066Lx1jI.eszJ2B0a, false, 10, null));
        } else if (it2 instanceof GMtmhHQ.AAnYcst) {
            updateMandateViewModel.xaBTL6e((UpiSinglePspBankAccount) ((GMtmhHQ.AAnYcst) it2).eLbhX59K());
            if (!updateMandateViewModel.isMPinScreenOpened) {
                updateMandateViewModel.ueK9oLv();
            }
        }
        return Unit.INSTANCE;
    }

    @Override // net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper.MY3jR
    public void bzHsCEa(String mpin, String txnId) {
        Intrinsics.checkNotNullParameter(mpin, "mpin");
        this.ncpiTrustValue = XbU7b.eszJ2B0a.qLLw0g(this.app.getApplicationContext());
        MandateItem mandateItem = this.mandateItem;
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem = null;
        }
        if (Intrinsics.areEqual(mandateItem.getType(), PostPaymentConstants.MANDATE_TYPE_RM)) {
            rGuJugJ(mpin);
        } else {
            dQccS3(mpin);
        }
    }

    public final void dQccS3(String mpin) {
        String strBbHLTg0 = bbHLTg0();
        Intrinsics.checkNotNullExpressionValue(strBbHLTg0, "<get-seqNo>(...)");
        String strC1pvtY = ZTkvew3.c1pvtY(this.app);
        Intrinsics.checkNotNullExpressionValue(strC1pvtY, "getDeviceId(...)");
        MandateItem mandateItem = this.mandateItem;
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem = null;
        }
        String umn = mandateItem.getUmn();
        Lx1jI lx1jIMO2eijT = mO2eijT();
        String value = lx1jIMO2eijT != null ? lx1jIMO2eijT.getValue() : null;
        String str = this.validityEndDate;
        MandateItem mandateItem2 = null;
        String str2 = value;
        String str3 = this.updatedAmount;
        MandateItem mandateItem3 = this.mandateItem;
        if (mandateItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem3 = null;
        }
        String refUrl = mandateItem3.getRefUrl();
        MandateItem mandateItem4 = this.mandateItem;
        if (mandateItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
        } else {
            mandateItem2 = mandateItem4;
        }
        this.mandateRepository.dUI84(new VI3TfJlk(strBbHLTg0, strC1pvtY, mpin, umn, str2, str, str3, "", refUrl, mandateItem2.getRefCategory(), ""), new AAnYcst());
    }

    public final String hk3cm(Long date) {
        if (date == null) {
            return new String();
        }
        try {
            String str = new SimpleDateFormat("dd MMM yyyy").format(date);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            return new String();
        }
    }

    public final String i8UtiT(String date) {
        try {
            return new SimpleDateFormat("ddMMyyyy").format(Long.valueOf(Long.parseLong(date)));
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            return date;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Lx1jI kHUok5hr(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (type.hashCode()) {
            case -1740166113:
                if (type.equals("PAUSE_ALLOWED")) {
                    return Lx1jI.PAUSE;
                }
                return null;
            case 7047186:
                if (type.equals("UPDATE_ALLOWED")) {
                    return Lx1jI.UPDATE;
                }
                return null;
            case 865816783:
                if (type.equals("REVOKE_ALLOWED")) {
                    return Lx1jI.CANCEL;
                }
                return null;
            case 1068818982:
                if (type.equals("UNPAUSE_ALLOWED")) {
                    return Lx1jI.RESUME;
                }
                return null;
            default:
                return null;
        }
    }

    public final void lAA5v0F(Lx1jI updateType) {
        Intrinsics.checkNotNullParameter(updateType, "updateType");
        this.updateType = updateType;
    }

    public final void lLajV96G(Lx1jI updateType, MandateItem mandateItem) {
        Intrinsics.checkNotNullParameter(updateType, "updateType");
        Intrinsics.checkNotNullParameter(mandateItem, "mandateItem");
        this.mandateItem = mandateItem;
        this.updateType = updateType;
        this.updatedAmount = mandateItem.getTransactionalAmount();
        String validityEndDate = mandateItem.getValidityEndDate();
        if (validityEndDate == null) {
            validityEndDate = "";
        }
        this.validityEndDate = i8UtiT(validityEndDate);
        this.pauseStartDate = new SimpleDateFormat("ddMMyyyy").format(Long.valueOf(new Date().getTime()));
        Lx1jI lx1jIMO2eijT = mO2eijT();
        int i10 = lx1jIMO2eijT == null ? -1 : MY3jR.eszJ2B0a[lx1jIMO2eijT.ordinal()];
        if (i10 == 1) {
            String str = this.pauseEndDate;
            if (str == null || str.length() == 0) {
                this.pauseEndDate = mandateItem.getPauseEndDate();
                return;
            }
            return;
        }
        if (i10 != 2) {
            this.validityEndDate = null;
            this.pauseEndDate = null;
            return;
        }
        String str2 = this.validityEndDate;
        if (str2 == null || str2.length() == 0) {
            String validityEndDate2 = mandateItem.getValidityEndDate();
            this.validityEndDate = i8UtiT(validityEndDate2 != null ? validityEndDate2 : "");
        }
    }

    public final String lRish(int year, int month, int dayOfMonth) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, year);
        calendar.set(2, month);
        calendar.set(5, dayOfMonth);
        String str = new SimpleDateFormat("ddMMyyyy", Locale.getDefault()).format(Long.valueOf(calendar.getTimeInMillis()));
        Lx1jI lx1jIMO2eijT = mO2eijT();
        int i10 = lx1jIMO2eijT == null ? -1 : MY3jR.eszJ2B0a[lx1jIMO2eijT.ordinal()];
        if (i10 == 1) {
            this.pauseEndDate = str;
        } else if (i10 != 2) {
            this.validityEndDate = null;
            this.pauseEndDate = null;
        } else {
            this.validityEndDate = str;
        }
        Intrinsics.checkNotNull(str);
        return vZ7b2("dd MMM yyyy", str);
    }

    public final Lx1jI mO2eijT() {
        Lx1jI lx1jI = this.updateType;
        if (lx1jI == null) {
            return null;
        }
        if (lx1jI != null) {
            return lx1jI;
        }
        Intrinsics.throwUninitializedPropertyAccessException("updateType");
        return null;
    }

    @Override // net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper.MY3jR
    public void oFBLnx7(net.one97.paytm.upi.transaction.mandate.utils.Lx1jI error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this._updateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, error, false, 10, null));
    }

    /* JADX INFO: renamed from: p5ixf7A, reason: from getter */
    public final ZKBAd getOpenSetMpinScreen() {
        return this.openSetMpinScreen;
    }

    public final void pRC4y(Activity activity, String accRefId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.isMPinScreenOpened = false;
        this._updateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.LOADING, null, null, false, 14, null));
        net.one97.paytm.pluginupi.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a;
        if (accRefId == null) {
            accRefId = "";
        }
        gU39Hcg.yxejkub(activity, accRefId, null, new Function1() { // from class: Wo.U080F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UpdateMandateViewModel.n40GqHTQ(this.njNibPNp, (GMtmhHQ) obj);
            }
        });
    }

    public final long pYrsb() {
        Calendar calendar = Calendar.getInstance();
        MandateItem mandateItem = this.mandateItem;
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem = null;
        }
        String validityEndDate = mandateItem.getValidityEndDate();
        calendar.setTimeInMillis(validityEndDate != null ? Long.parseLong(validityEndDate) : 0L);
        calendar.add(5, -1);
        return calendar.getTime().getTime();
    }

    public final void rGuJugJ(String mpin) {
        String strBbHLTg0 = bbHLTg0();
        Intrinsics.checkNotNullExpressionValue(strBbHLTg0, "<get-seqNo>(...)");
        String strC1pvtY = ZTkvew3.c1pvtY(this.app);
        Intrinsics.checkNotNullExpressionValue(strC1pvtY, "getDeviceId(...)");
        MandateItem mandateItem = this.mandateItem;
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem = null;
        }
        String umn = mandateItem.getUmn();
        Lx1jI lx1jIMO2eijT = mO2eijT();
        this.mandateRepository.zDWsfFRp(new VVpVRy(strBbHLTg0, strC1pvtY, umn, lx1jIMO2eijT != null ? lx1jIMO2eijT.getValue() : null, this.pauseStartDate, this.pauseEndDate, this.validityEndDate, this.updatedAmount, mpin, "net.one97.paytm"), new RFQ3AA8());
    }

    public final void rOicYIrx(String updatedAmount) {
        if ((updatedAmount == null || updatedAmount.length() == 0) && mO2eijT() == Lx1jI.UPDATE) {
            this._updateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, new net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.AAnYcst(new net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.MY3jR("")), false, 10, null));
            return;
        }
        if (this.pauseEndDate == null && mO2eijT() == Lx1jI.PAUSE) {
            this._updateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, new net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.AAnYcst(new net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.AAnYcst("")), false, 10, null));
        } else if (mO2eijT() == Lx1jI.UPDATE) {
            if (updatedAmount == null) {
                updatedAmount = this.updatedAmount;
            }
            this.updatedAmount = updatedAmount;
        }
    }

    public final UpiSinglePspBankAccount t6NhO2() {
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.selectedBankAcc;
        if (upiSinglePspBankAccount != null) {
            return upiSinglePspBankAccount;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectedBankAcc");
        return null;
    }

    public final void ueK9oLv() {
        String value;
        this.isMPinScreenOpened = true;
        String strOsx7Pl0E = ZTkvew3.osx7Pl0E(this.updatedAmount);
        Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E, "convertToTwoPlaces(...)");
        MandateItem mandateItem = this.mandateItem;
        String strDUI84 = null;
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem = null;
        }
        String vpa = mandateItem.getPayee().getVpa();
        if (vpa == null) {
            vpa = "";
        }
        MandateItem mandateItem2 = this.mandateItem;
        if (mandateItem2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem2 = null;
        }
        String vpa2 = mandateItem2.getPayer().getVpa();
        if (vpa2 == null) {
            vpa2 = "";
        }
        MandateItem mandateItem3 = this.mandateItem;
        if (mandateItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem3 = null;
        }
        String userName = mandateItem3.getPayee().getUserName();
        if (userName == null) {
            userName = "";
        }
        MandateItem mandateItem4 = this.mandateItem;
        if (mandateItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem4 = null;
        }
        String strWZvYQ = ZTkvew3.wZvYQ(mandateItem4.getPayer().getBankAccount());
        String str = userName;
        String strBbHLTg0 = bbHLTg0();
        Intrinsics.checkNotNullExpressionValue(strBbHLTg0, "<get-seqNo>(...)");
        MandateItem mandateItem5 = this.mandateItem;
        if (mandateItem5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem5 = null;
        }
        String mcc = mandateItem5.getPayee().getMcc();
        String str2 = mcc != null ? mcc : "";
        UpiBankPspDetail pspLinkedAccount = t6NhO2().getPspLinkedAccount();
        ArrayList<UpiCredsAllowed> upiCredsAllowed = pspLinkedAccount != null ? pspLinkedAccount.getUpiCredsAllowed() : null;
        String bank = t6NhO2().getBank();
        UpiSinglePspBankAccount upiSinglePspBankAccountT6NhO2 = t6NhO2();
        Lx1jI lx1jIMO2eijT = mO2eijT();
        if (lx1jIMO2eijT != null && (value = lx1jIMO2eijT.getValue()) != null) {
            strDUI84 = net.one97.paytm.pluginupi.common.utils.ZKBAd.dUI84(value);
        }
        this.mpinHelper.uYRSwDm(new net.one97.paytm.upi.transaction.mandate.utils.MY3jR(strOsx7Pl0E, vpa, vpa2, str, null, strWZvYQ, strBbHLTg0, str2, "", "https://paytm.com", upiCredsAllowed, bank, upiSinglePspBankAccountT6NhO2, strDUI84, true));
    }

    @Override // net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper.MY3jR
    public void vBYu1(ItX6BnZf userUpiDetails) {
        Intrinsics.checkNotNullParameter(userUpiDetails, "userUpiDetails");
        this._openSetMpinScreen.postValue(Ho.MY3jR.C0074MY3jR.dUI84(Ho.MY3jR.ivfTYNl, userUpiDetails, false, 2, null));
    }

    public final CreateMandateUiModelPlugin vY04b() {
        String str = this.updatedAmount;
        MandateItem mandateItem = this.mandateItem;
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem = null;
        }
        String vpa = mandateItem.getPayee().getVpa();
        MandateItem mandateItem2 = this.mandateItem;
        if (mandateItem2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem2 = null;
        }
        String userName = mandateItem2.getPayee().getUserName();
        MandateItem mandateItem3 = this.mandateItem;
        if (mandateItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem3 = null;
        }
        String note = mandateItem3.getNote();
        MandateItem mandateItem4 = this.mandateItem;
        if (mandateItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem4 = null;
        }
        String mcc = mandateItem4.getPayee().getMcc();
        MandateItem mandateItem5 = this.mandateItem;
        if (mandateItem5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem5 = null;
        }
        String category = mandateItem5.getCategory();
        MandateItem mandateItem6 = this.mandateItem;
        if (mandateItem6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem6 = null;
        }
        String vpa2 = mandateItem6.getPayer().getVpa();
        MandateItem mandateItem7 = this.mandateItem;
        if (mandateItem7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem7 = null;
        }
        String bankIfsc = mandateItem7.getPayer().getBankIfsc();
        String bank = t6NhO2().getBank();
        UpiBankPspDetail pspLinkedAccount = t6NhO2().getPspLinkedAccount();
        ArrayList<UpiCredsAllowed> upiCredsAllowed = pspLinkedAccount != null ? pspLinkedAccount.getUpiCredsAllowed() : null;
        MandateItem mandateItem8 = this.mandateItem;
        if (mandateItem8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem8 = null;
        }
        String validityStartDate = mandateItem8.getValidityStartDate();
        MandateItem mandateItem9 = this.mandateItem;
        if (mandateItem9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem9 = null;
        }
        String validityEndDate = mandateItem9.getValidityEndDate();
        MandateItem mandateItem10 = this.mandateItem;
        if (mandateItem10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem10 = null;
        }
        String umn = mandateItem10.getUmn();
        MandateItem mandateItem11 = this.mandateItem;
        if (mandateItem11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem11 = null;
        }
        String refUrl = mandateItem11.getRefUrl();
        MandateItem mandateItem12 = this.mandateItem;
        if (mandateItem12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem12 = null;
        }
        String refCategory = mandateItem12.getRefCategory();
        MandateItem mandateItem13 = this.mandateItem;
        if (mandateItem13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem13 = null;
        }
        List<String> operationsAllowed = mandateItem13.getOperationsAllowed();
        Oo.MY3jR mY3jR = Oo.MY3jR.eszJ2B0a;
        MandateItem mandateItem14 = this.mandateItem;
        if (mandateItem14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem14 = null;
        }
        Bo.AAnYcst aAnYcstDUI84 = Oo.MY3jR.dUI84(mY3jR, mandateItem14, null, 2, null);
        MandateItem mandateItem15 = this.mandateItem;
        if (mandateItem15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem15 = null;
        }
        return new CreateMandateUiModelPlugin(str, vpa, userName, note, mcc, null, category, vpa2, bankIfsc, bank, "", upiCredsAllowed, validityStartDate, validityEndDate, umn, "", refUrl, refCategory, null, null, null, operationsAllowed, aAnYcstDUI84, new UpdateInfo(mandateItem15.getValidityStartDate(), this.validityEndDate, this.pauseStartDate, this.pauseEndDate, mO2eijT(), this.updatedAmount), null, this.ncpiTrustValue, R.string.cancel, null);
    }

    public final String vZ7b2(String resultFormat, String date) {
        Intrinsics.checkNotNullParameter(resultFormat, "resultFormat");
        Intrinsics.checkNotNullParameter(date, "date");
        String strIvfTYNl = ZTkvew3.ivfTYNl("ddMMyyyy", resultFormat, date);
        Intrinsics.checkNotNullExpressionValue(strIvfTYNl, "convertDateFromTo(...)");
        return strIvfTYNl;
    }

    public final void vtWRdB6(Activity activity, String updatedAmount, String accRefId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((updatedAmount == null || updatedAmount.length() == 0) && mO2eijT() == Lx1jI.UPDATE) {
            this._updateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, new net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.AAnYcst(new net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.MY3jR("")), false, 10, null));
            return;
        }
        if (this.pauseEndDate == null && mO2eijT() == Lx1jI.PAUSE) {
            this._updateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, new net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.AAnYcst(new net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.AAnYcst("")), false, 10, null));
            return;
        }
        if (mO2eijT() == Lx1jI.UPDATE) {
            if (updatedAmount == null) {
                updatedAmount = this.updatedAmount;
            }
            this.updatedAmount = updatedAmount;
        }
        pRC4y(activity, accRefId);
    }

    public final void xaBTL6e(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        Intrinsics.checkNotNullParameter(upiSinglePspBankAccount, "<set-?>");
        this.selectedBankAcc = upiSinglePspBankAccount;
    }

    public final void zY0gbzI() {
        this._updateLiveData.postValue(null);
    }

    public final ZKBAd znIff() {
        return this._updateLiveData;
    }

    @Override // net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper.MY3jR
    public void rtsRj() {
    }
}
