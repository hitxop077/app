package net.one97.paytm.upi.transaction.mandate.viewmodels;

import Hj.O5Z56VT6;
import Io.CheckMandateStatusRequestModelPlugin;
import Io.CheckMandateStatusResponseModelPlugin;
import Io.Details;
import Io.MandateDefaultResponseModelPlugin;
import Io.MandateItem;
import Io.MandatePayee;
import Io.MandatePayer;
import Io.U080F;
import Zo.CreateMandateUiModelPlugin;
import Zo.PostTransactionUiModelPlugin;
import android.app.Application;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ZKBAd;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import hby71.NwCF.cGjUweLtXwkulA;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.transaction.MandateDetails;
import net.one97.paytm.pluginupi.common.model.transaction.QLaNltKD;
import net.one97.paytm.pluginupi.common.model.transaction.YcaGN;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.HicDZW;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.upi.transaction.mandate.utils.JQAVH;
import net.one97.storefront.utils.SFConstants;
import p497q7.LNd998w;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0011\n\u0002\b\u000b\u0018\u0000 }2\u00020\u00012\u00020\u0002:\u0004~\u007f\u0080\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000bH\u0014¢\u0006\u0004\b#\u0010\u000fJ\r\u0010%\u001a\u00020$¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020\u0014¢\u0006\u0004\b)\u0010*JG\u00101\u001a\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010\u00142\b\u0010,\u001a\u0004\u0018\u00010\u00142\u0006\u0010-\u001a\u00020\u00142\b\u0010.\u001a\u0004\u0018\u00010\u00142\b\u0010/\u001a\u0004\u0018\u00010\u00142\b\u00100\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b1\u00102J%\u00106\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u0014¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0011H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u000bH\u0002¢\u0006\u0004\b:\u0010\u000fJ\u000f\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b?\u0010@J\u0019\u0010B\u001a\u00020;2\b\u0010A\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\bB\u0010CJ\u0015\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00140DH\u0002¢\u0006\u0004\bE\u0010FR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u001c\u0010O\u001a\n L*\u0004\u0018\u00010K0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001c\u0010S\u001a\n L*\u0004\u0018\u00010P0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00110T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020Y0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010_\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010c\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010f\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010h\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010eR\u0016\u0010j\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010eR\u0018\u0010m\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010o\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bn\u0010lR\u0014\u0010q\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\bp\u0010lR\u0014\u0010s\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\br\u0010lR\u0014\u0010u\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\bt\u0010lR\u001a\u0010y\u001a\b\u0012\u0004\u0012\u00020>0v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u0011\u0010|\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\bz\u0010{¨\u0006\u0081\u0001"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/viewmodels/MandatePostTransactionViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "LHo/AAnYcst$MY3jR;", "Landroid/app/Application;", CJRConstants.APP, "<init>", "(Landroid/app/Application;)V", "LZo/MY3jR;", "createMandateData", "LIo/W7Cnq5;", "createMandateStatus", "", "mO2eijT", "(LZo/MY3jR;LIo/W7Cnq5;)V", "wsnPLH", "()V", "Landroidx/lifecycle/ZKBAd;", "LZo/LNd998w;", "vZ7b2", "()Landroidx/lifecycle/ZKBAd;", "", "action", "bbHLTg0", "(Ljava/lang/String;)V", "pRC4y", "()LZo/MY3jR;", "n40GqHTQ", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "response", "eszJ2B0a", "(Lnet/one97/paytm/pluginupi/common/model/SFMiYa;)V", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", AddMoneyConstants.THIRD_PARTY_ERROR, "onError", "(Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;)V", "onCleared", "LIo/HicDZW;", "ueK9oLv", "()LIo/HicDZW;", "tvScheduleStatusTitle", "Lnet/one97/paytm/pluginupi/common/model/transaction/YcaGN;", "p5ixf7A", "(Ljava/lang/String;)Lnet/one97/paytm/pluginupi/common/model/transaction/YcaGN;", "txnId", "resCode", "trustValue", "amount", "payerAddress", "payeeAddress", "hdY4U1I", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "postTxnUiModel", "screenName", "flow", "q621agW", "(LZo/LNd998w;Ljava/lang/String;Ljava/lang/String;)V", "mdZSo", "()LZo/LNd998w;", "znIff", "", "t6NhO2", "()Z", "", "vY04b", "()I", "respCode", "pYrsb", "(Ljava/lang/String;)Z", "", "i8UtiT", "()Ljava/util/List;", "njNibPNp", "Landroid/app/Application;", "getApp", "()Landroid/app/Application;", "LHo/AAnYcst;", "kotlin.jvm.PlatformType", "vo5p9AUA", "LHo/AAnYcst;", "upiMandateRepository", "Lnet/one97/paytm/pluginupi/common/repository/HicDZW;", "gmzPK", "Lnet/one97/paytm/pluginupi/common/repository/HicDZW;", "upiProfileRepository", "Landroidx/lifecycle/AfGFIA;", "zYD7SXW6", "Landroidx/lifecycle/AfGFIA;", "uiStateLiveData", "Lnet/one97/paytm/upi/transaction/mandate/utils/JQAVH;", "Lnet/one97/paytm/upi/transaction/mandate/viewmodels/MandatePostTransactionViewModel$AAnYcst;", "xINpNt2d", "Lnet/one97/paytm/upi/transaction/mandate/utils/JQAVH;", "commandLiveData", "fdmP9GD", "LZo/MY3jR;", "_createMandateData", "Ljava/util/Timer;", "vskcqLTQ", "Ljava/util/Timer;", "checkStatusTimer", "pz7TsV", "I", "retryCount", "dNE3s", "retryLimit", "i2VlO", "delay", "zigsCJW", "Ljava/lang/String;", "qrData", "ca3iT", "_umn", "bBHqyf", "keyTrust", "xnFvJEz", "keyDeviceToken", "cOkM2", "keyUpdatedSaltFlow", "", "sRtu3PUY", "[Ljava/lang/Integer;", "pollingDelay", "hk3cm", "()Ljava/lang/String;", "umn", "ytgMq", "RFQ3AA8", "MY3jR", "AAnYcst", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MandatePostTransactionViewModel extends AndroidViewModel implements Ho.AAnYcst.MY3jR {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final String keyTrust;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final String keyUpdatedSaltFlow;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String _umn;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final int retryLimit;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public CreateMandateUiModelPlugin _createMandateData;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final HicDZW upiProfileRepository;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public int delay;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Application app;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public int retryCount;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final Integer[] pollingDelay;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Ho.AAnYcst upiMandateRepository;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public Timer checkStatusTimer;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final JQAVH commandLiveData;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final String keyDeviceToken;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final AfGFIA uiStateLiveData;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String qrData;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends AAnYcst {
            public final String aXYSYCVY;
            public final String dUI84;
            public final String eLbhX59K;
            public final String eszJ2B0a;
            public final String ivfTYNl;
            public final String osx7Pl0E;
            public final String zDWsfFRp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(String url, String payeeName, String amount, String str, String str2, String str3, String qrDate) {
                super(null);
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(payeeName, "payeeName");
                Intrinsics.checkNotNullParameter(amount, "amount");
                Intrinsics.checkNotNullParameter(qrDate, "qrDate");
                this.eszJ2B0a = url;
                this.aXYSYCVY = payeeName;
                this.eLbhX59K = amount;
                this.zDWsfFRp = str;
                this.ivfTYNl = str2;
                this.osx7Pl0E = str3;
                this.dUI84 = qrDate;
            }
        }

        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends TimerTask {
        public MY3jR() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            MandatePostTransactionViewModel.this.wsnPLH();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MandatePostTransactionViewModel(Application app2) {
        super(app2);
        Intrinsics.checkNotNullParameter(app2, "app");
        this.app = app2;
        this.upiMandateRepository = Rn.MY3jR.aXYSYCVY(getApplication());
        this.upiProfileRepository = Vj.MY3jR.oZ7qYn(getApplication());
        this.uiStateLiveData = new AfGFIA();
        this.commandLiveData = new JQAVH();
        this.delay = 1;
        this.keyTrust = "trust";
        this.keyDeviceToken = "deviceToken";
        this.keyUpdatedSaltFlow = "updatedSaltFlow";
        Integer[] numArrEszJ2B0a = O5Z56VT6.eszJ2B0a();
        this.pollingDelay = numArrEszJ2B0a;
        this.retryLimit = numArrEszJ2B0a.length;
    }

    @Override // Ho.AAnYcst.MY3jR
    public void eszJ2B0a(SFMiYa response) {
        String umn;
        String rc2;
        String respCode;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response instanceof CheckMandateStatusResponseModelPlugin) {
            CheckMandateStatusResponseModelPlugin checkMandateStatusResponseModelPlugin = (CheckMandateStatusResponseModelPlugin) response;
            if (!checkMandateStatusResponseModelPlugin.isSuccess()) {
                this.uiStateLiveData.setValue(PostTransactionUiModelPlugin.copy$default(mdZSo(), false, "FAILURE", null, checkMandateStatusResponseModelPlugin.getMessage(), null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, false, 8352756, null));
                return;
            }
            U080F mobileAppData = checkMandateStatusResponseModelPlugin.getMobileAppData();
            if (mobileAppData != null) {
                Details details = mobileAppData.getDetails();
                if (details == null || (umn = details.getUmn()) == null) {
                    umn = "";
                }
                this._umn = umn;
                Details details2 = mobileAppData.getDetails();
                String status = details2 != null ? details2.getStatus() : null;
                Details details3 = mobileAppData.getDetails();
                if (details3 == null || (rc2 = details3.getRc()) == null) {
                    rc2 = "";
                }
                boolean zContains = StringsKt.contains((CharSequence) rc2, (CharSequence) "ZM", true);
                PostTransactionUiModelPlugin postTransactionUiModelPluginMdZSo = mdZSo();
                if (t6NhO2() && (status == null || StringsKt.equals(status, "PENDING", true))) {
                    AfGFIA afGFIA = this.uiStateLiveData;
                    boolean zT6NhO2 = t6NhO2();
                    Details details4 = mobileAppData.getDetails();
                    String rrn = details4 != null ? details4.getRrn() : null;
                    Details details5 = mobileAppData.getDetails();
                    String importantNote = details5 != null ? details5.getImportantNote() : null;
                    Details details6 = mobileAppData.getDetails();
                    String impInfo = details6 != null ? details6.getImpInfo() : null;
                    Details details7 = mobileAppData.getDetails();
                    afGFIA.setValue(PostTransactionUiModelPlugin.copy$default(postTransactionUiModelPluginMdZSo, zT6NhO2, status, null, "", null, null, null, null, null, null, rrn, importantNote, null, null, null, zContains, null, null, null, null, impInfo, details7 != null ? details7.isAmountLimit() : null, false, 5207028, null));
                } else {
                    AfGFIA afGFIA2 = this.uiStateLiveData;
                    boolean zT6NhO3 = t6NhO2();
                    Details details8 = mobileAppData.getDetails();
                    String rrn2 = details8 != null ? details8.getRrn() : null;
                    Details details9 = mobileAppData.getDetails();
                    String message = details9 != null ? details9.getMessage() : null;
                    Details details10 = mobileAppData.getDetails();
                    String importantNote2 = details10 != null ? details10.getImportantNote() : null;
                    Details details11 = mobileAppData.getDetails();
                    String impInfo2 = details11 != null ? details11.getImpInfo() : null;
                    Details details12 = mobileAppData.getDetails();
                    String strIsAmountLimit = details12 != null ? details12.isAmountLimit() : null;
                    Details details13 = mobileAppData.getDetails();
                    afGFIA2.setValue(PostTransactionUiModelPlugin.copy$default(postTransactionUiModelPluginMdZSo, zT6NhO3, status, ((details13 == null || (respCode = details13.getRc()) == null) && (respCode = postTransactionUiModelPluginMdZSo.getRespCode()) == null) ? "" : respCode, message, null, null, null, null, null, null, rrn2, importantNote2, null, null, null, zContains, null, null, null, null, impInfo2, strIsAmountLimit, false, 5207024, null));
                }
                if (Hj.MY3jR.PENDING.getType().equals(status) && t6NhO2()) {
                    znIff();
                }
            }
        }
    }

    public final void hdY4U1I(String txnId, String resCode, String trustValue, String amount, String payerAddress, String payeeAddress) {
        String strIvfTYNl;
        Intrinsics.checkNotNullParameter(trustValue, "trustValue");
        p630uk.AAnYcst aAnYcstJAM6dcNA = this.upiProfileRepository.jAM6dcNA();
        if (aAnYcstJAM6dcNA == null || (strIvfTYNl = aAnYcstJAM6dcNA.ivfTYNl()) == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(this.keyTrust, trustValue);
        map.put(this.keyDeviceToken, strIvfTYNl);
        this.upiProfileRepository.dUI84(resCode, txnId, amount, payerAddress, payeeAddress, map);
    }

    public final String hk3cm() {
        String str = this._umn;
        if (str == null) {
            return "";
        }
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("_umn");
        return null;
    }

    public final List i8UtiT() {
        String strEgsKh = UpiGTMLoader.pv6OM().egsKh();
        Intrinsics.checkNotNull(strEgsKh);
        return StringsKt.split$default((CharSequence) strEgsKh, new String[]{","}, false, 0, 6, (Object) null);
    }

    public final void mO2eijT(CreateMandateUiModelPlugin createMandateData, MandateDefaultResponseModelPlugin createMandateStatus) {
        Intrinsics.checkNotNullParameter(createMandateData, "createMandateData");
        Intrinsics.checkNotNullParameter(createMandateStatus, "createMandateStatus");
        this._createMandateData = createMandateData;
        String status = createMandateStatus.getStatus();
        String respCode = createMandateStatus.getRespCode();
        String respMessage = createMandateStatus.getRespMessage();
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this._createMandateData;
        CreateMandateUiModelPlugin createMandateUiModelPlugin2 = null;
        if (createMandateUiModelPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin = null;
        }
        String amount = createMandateUiModelPlugin.getAmount();
        CreateMandateUiModelPlugin createMandateUiModelPlugin3 = this._createMandateData;
        if (createMandateUiModelPlugin3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin3 = null;
        }
        String payeeAccountVpa = createMandateUiModelPlugin3.getPayeeAccountVpa();
        CreateMandateUiModelPlugin createMandateUiModelPlugin4 = this._createMandateData;
        if (createMandateUiModelPlugin4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin4 = null;
        }
        String payeeAccountName = createMandateUiModelPlugin4.getPayeeAccountName();
        CreateMandateUiModelPlugin createMandateUiModelPlugin5 = this._createMandateData;
        if (createMandateUiModelPlugin5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin5 = null;
        }
        String payerBankName = createMandateUiModelPlugin5.getPayerBankName();
        CreateMandateUiModelPlugin createMandateUiModelPlugin6 = this._createMandateData;
        if (createMandateUiModelPlugin6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin6 = null;
        }
        String payerBankAcc = createMandateUiModelPlugin6.getPayerBankAcc();
        String seqNo = createMandateStatus.getSeqNo();
        CreateMandateUiModelPlugin createMandateUiModelPlugin7 = this._createMandateData;
        if (createMandateUiModelPlugin7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin7 = null;
        }
        String comments = createMandateUiModelPlugin7.getComments();
        CreateMandateUiModelPlugin createMandateUiModelPlugin8 = this._createMandateData;
        if (createMandateUiModelPlugin8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin8 = null;
        }
        String startDate = createMandateUiModelPlugin8.getStartDate();
        CreateMandateUiModelPlugin createMandateUiModelPlugin9 = this._createMandateData;
        if (createMandateUiModelPlugin9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin9 = null;
        }
        String endDate = createMandateUiModelPlugin9.getEndDate();
        CreateMandateUiModelPlugin createMandateUiModelPlugin10 = this._createMandateData;
        if (createMandateUiModelPlugin10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin10 = null;
        }
        String category = createMandateUiModelPlugin10.getCategory();
        CreateMandateUiModelPlugin createMandateUiModelPlugin11 = this._createMandateData;
        if (createMandateUiModelPlugin11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin11 = null;
        }
        String npicTrust = createMandateUiModelPlugin11.getNpicTrust();
        CreateMandateUiModelPlugin createMandateUiModelPlugin12 = this._createMandateData;
        if (createMandateUiModelPlugin12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin12 = null;
        }
        String payerVpa = createMandateUiModelPlugin12.getPayerVpa();
        CreateMandateUiModelPlugin createMandateUiModelPlugin13 = this._createMandateData;
        if (createMandateUiModelPlugin13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin13 = null;
        }
        String impInfo = createMandateUiModelPlugin13.getMandateConfirmationUiModel().getImpInfo();
        CreateMandateUiModelPlugin createMandateUiModelPlugin14 = this._createMandateData;
        if (createMandateUiModelPlugin14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin14 = null;
        }
        String isIpoTxn = createMandateUiModelPlugin14.getMandateConfirmationUiModel().getIsIpoTxn();
        CreateMandateUiModelPlugin createMandateUiModelPlugin15 = this._createMandateData;
        if (createMandateUiModelPlugin15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
        } else {
            createMandateUiModelPlugin2 = createMandateUiModelPlugin15;
        }
        PostTransactionUiModelPlugin postTransactionUiModelPlugin = new PostTransactionUiModelPlugin(true, status, respCode, respMessage, amount, payeeAccountVpa, payeeAccountName, payerBankName, payerBankAcc, seqNo, null, null, comments, startDate, endDate, false, category, npicTrust, payerVpa, isIpoTxn, impInfo, null, createMandateUiModelPlugin2.getMandateConfirmationUiModel().isQRScanRequest(), 2132992, null);
        this.qrData = createMandateStatus.getQrData();
        this.uiStateLiveData.setValue(postTransactionUiModelPlugin);
        if (Hj.MY3jR.PENDING.getType().equals(createMandateStatus.getStatus())) {
            znIff();
        }
    }

    public final PostTransactionUiModelPlugin mdZSo() {
        Object value = this.uiStateLiveData.getValue();
        Intrinsics.checkNotNull(value);
        return (PostTransactionUiModelPlugin) value;
    }

    public final CreateMandateUiModelPlugin n40GqHTQ() {
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this._createMandateData;
        if (createMandateUiModelPlugin == null) {
            return null;
        }
        if (createMandateUiModelPlugin != null) {
            return createMandateUiModelPlugin;
        }
        Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
        return null;
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        super.onCleared();
        Timer timer = this.checkStatusTimer;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = this.checkStatusTimer;
        if (timer2 != null) {
            timer2.purge();
        }
    }

    @Override // Ho.AAnYcst.MY3jR
    public void onError(N1vNRFSd error) {
        if (Intrinsics.areEqual(error != null ? error.getmErrorCode() : null, "401")) {
            return;
        }
        znIff();
    }

    public final YcaGN p5ixf7A(String tvScheduleStatusTitle) {
        Intrinsics.checkNotNullParameter(tvScheduleStatusTitle, "tvScheduleStatusTitle");
        PostTransactionUiModelPlugin postTransactionUiModelPluginMdZSo = mdZSo();
        return new YcaGN(postTransactionUiModelPluginMdZSo.getSeqNo(), postTransactionUiModelPluginMdZSo.getStatus(), postTransactionUiModelPluginMdZSo.getAmount(), String.valueOf(new Date().getTime()), postTransactionUiModelPluginMdZSo.getNote(), p497q7.SFMiYa.DEBIT_UPI, pRC4y().getMandateConfirmationUiModel().getExtraIntentParams() == null ? SFConstants.COLLECT : "INTENT", postTransactionUiModelPluginMdZSo.getRrn(), new QLaNltKD(LNd998w.gOqrBax(this.app.getApplicationContext()), "", Lx1jI.ueK9oLv(this.app.getApplicationContext()), postTransactionUiModelPluginMdZSo.getPayerBankAccNum(), pRC4y().getPayerIfsc(), postTransactionUiModelPluginMdZSo.getPayerBankName(), ZTkvew3.fk0tr(this.app, Boolean.FALSE), "", pRC4y().getPayerVpa()), new QLaNltKD(LNd998w.gOqrBax(this.app.getApplicationContext()), "", pRC4y().getMandateConfirmationUiModel().getPayeeName(), "", "", "", "", "", pRC4y().getPayeeAccountVpa()), "Automatic Payment", "", SDKConstants.P2M, "MANDATE", new MandateDetails(hk3cm(), Long.valueOf(new SimpleDateFormat("ddMMyyyy", Locale.getDefault()).parse(pRC4y().getStartDate()).getTime()), Long.valueOf(new SimpleDateFormat("ddMMyyyy", Locale.getDefault()).parse(pRC4y().getEndDate()).getTime()), "", PostPaymentConstants.MANDATE_TYPE_RM));
    }

    public final CreateMandateUiModelPlugin pRC4y() {
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this._createMandateData;
        if (createMandateUiModelPlugin != null) {
            return createMandateUiModelPlugin;
        }
        Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
        return null;
    }

    public final boolean pYrsb(String respCode) {
        if (respCode != null && respCode.length() != 0) {
            List listI8UtiT = i8UtiT();
            List list = listI8UtiT;
            if (list != null && !list.isEmpty() && listI8UtiT.contains(respCode)) {
                return true;
            }
        }
        return false;
    }

    public final void q621agW(PostTransactionUiModelPlugin postTxnUiModel, String screenName, String flow) {
        Intrinsics.checkNotNullParameter(postTxnUiModel, "postTxnUiModel");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(flow, "flow");
        String status = postTxnUiModel.getStatus();
        if (status != null && Intrinsics.areEqual(status, Hj.MY3jR.FAILURE.getType()) && pYrsb(postTxnUiModel.getRespCode())) {
            String seqNo = postTxnUiModel.getSeqNo();
            String respCode = postTxnUiModel.getRespCode();
            String npicTrust = postTxnUiModel.getNpicTrust();
            if (npicTrust == null) {
                npicTrust = "";
            }
            hdY4U1I(seqNo, respCode, npicTrust, postTxnUiModel.getAmount(), postTxnUiModel.getPayerVpa(), postTxnUiModel.getPayeeAccountVpa());
        }
    }

    public final boolean t6NhO2() {
        return this.retryCount < this.retryLimit;
    }

    public final MandateItem ueK9oLv() {
        String amount;
        String rrn;
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this._createMandateData;
        CreateMandateUiModelPlugin createMandateUiModelPlugin2 = null;
        if (createMandateUiModelPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin = null;
        }
        String maxDebitAmount = createMandateUiModelPlugin.getMaxDebitAmount();
        if (maxDebitAmount == null || StringsKt.isBlank(maxDebitAmount)) {
            CreateMandateUiModelPlugin createMandateUiModelPlugin3 = this._createMandateData;
            if (createMandateUiModelPlugin3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
                createMandateUiModelPlugin3 = null;
            }
            amount = createMandateUiModelPlugin3.getAmount();
        } else {
            CreateMandateUiModelPlugin createMandateUiModelPlugin4 = this._createMandateData;
            if (createMandateUiModelPlugin4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
                createMandateUiModelPlugin4 = null;
            }
            amount = createMandateUiModelPlugin4.getMaxDebitAmount();
        }
        String str = amount;
        String strHk3cm = hk3cm();
        CreateMandateUiModelPlugin createMandateUiModelPlugin5 = this._createMandateData;
        if (createMandateUiModelPlugin5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin5 = null;
        }
        String maxDebitAmount2 = createMandateUiModelPlugin5.getMandateConfirmationUiModel().getMaxDebitAmount();
        CreateMandateUiModelPlugin createMandateUiModelPlugin6 = this._createMandateData;
        if (createMandateUiModelPlugin6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin6 = null;
        }
        List<String> operationsAllowed = createMandateUiModelPlugin6.getMandateConfirmationUiModel().getOperationsAllowed();
        CreateMandateUiModelPlugin createMandateUiModelPlugin7 = this._createMandateData;
        if (createMandateUiModelPlugin7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin7 = null;
        }
        String amountRule = createMandateUiModelPlugin7.getMandateConfirmationUiModel().getAmountRule();
        CreateMandateUiModelPlugin createMandateUiModelPlugin8 = this._createMandateData;
        if (createMandateUiModelPlugin8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin8 = null;
        }
        String payerBankAcc = createMandateUiModelPlugin8.getPayerBankAcc();
        CreateMandateUiModelPlugin createMandateUiModelPlugin9 = this._createMandateData;
        if (createMandateUiModelPlugin9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin9 = null;
        }
        String payerIfsc = createMandateUiModelPlugin9.getPayerIfsc();
        CreateMandateUiModelPlugin createMandateUiModelPlugin10 = this._createMandateData;
        if (createMandateUiModelPlugin10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin10 = null;
        }
        String payerBankName = createMandateUiModelPlugin10.getPayerBankName();
        CreateMandateUiModelPlugin createMandateUiModelPlugin11 = this._createMandateData;
        if (createMandateUiModelPlugin11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin11 = null;
        }
        MandatePayer mandatePayer = new MandatePayer(null, null, payerBankAcc, payerIfsc, payerBankName, createMandateUiModelPlugin11.getPayeeAccountVpa(), null, "", "");
        CreateMandateUiModelPlugin createMandateUiModelPlugin12 = this._createMandateData;
        if (createMandateUiModelPlugin12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin12 = null;
        }
        String payeeAccountName = createMandateUiModelPlugin12.getPayeeAccountName();
        CreateMandateUiModelPlugin createMandateUiModelPlugin13 = this._createMandateData;
        if (createMandateUiModelPlugin13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin13 = null;
        }
        MandatePayee mandatePayee = new MandatePayee(null, payeeAccountName, null, null, null, createMandateUiModelPlugin13.getPayeeAccountVpa(), null, null, "", "");
        PostTransactionUiModelPlugin postTransactionUiModelPlugin = (PostTransactionUiModelPlugin) this.uiStateLiveData.getValue();
        if (postTransactionUiModelPlugin == null || (rrn = postTransactionUiModelPlugin.getRrn()) == null) {
            rrn = "";
        }
        String str2 = rrn;
        CreateMandateUiModelPlugin createMandateUiModelPlugin14 = this._createMandateData;
        if (createMandateUiModelPlugin14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin14 = null;
        }
        String pauseStartDate = createMandateUiModelPlugin14.getMandateConfirmationUiModel().getPauseStartDate();
        CreateMandateUiModelPlugin createMandateUiModelPlugin15 = this._createMandateData;
        if (createMandateUiModelPlugin15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin15 = null;
        }
        String pauseEndDate = createMandateUiModelPlugin15.getMandateConfirmationUiModel().getPauseEndDate();
        CreateMandateUiModelPlugin createMandateUiModelPlugin16 = this._createMandateData;
        if (createMandateUiModelPlugin16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin16 = null;
        }
        String purpose = createMandateUiModelPlugin16.getMandateConfirmationUiModel().getPurpose();
        CreateMandateUiModelPlugin createMandateUiModelPlugin17 = this._createMandateData;
        if (createMandateUiModelPlugin17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin17 = null;
        }
        String isIpoTxn = createMandateUiModelPlugin17.getMandateConfirmationUiModel().getIsIpoTxn();
        CreateMandateUiModelPlugin createMandateUiModelPlugin18 = this._createMandateData;
        if (createMandateUiModelPlugin18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin18 = null;
        }
        String impInfo = createMandateUiModelPlugin18.getMandateConfirmationUiModel().getImpInfo();
        CreateMandateUiModelPlugin createMandateUiModelPlugin19 = this._createMandateData;
        if (createMandateUiModelPlugin19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
            createMandateUiModelPlugin19 = null;
        }
        String firstDebitAmount = createMandateUiModelPlugin19.getMandateConfirmationUiModel().getFirstDebitAmount();
        CreateMandateUiModelPlugin createMandateUiModelPlugin20 = this._createMandateData;
        if (createMandateUiModelPlugin20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
        } else {
            createMandateUiModelPlugin2 = createMandateUiModelPlugin20;
        }
        return new MandateItem(null, strHk3cm, null, "", str, maxDebitAmount2, null, null, null, null, null, null, null, operationsAllowed, null, null, null, amountRule, mandatePayer, mandatePayee, null, str2, null, null, "", null, null, pauseStartDate, pauseEndDate, null, null, null, null, "", purpose, isIpoTxn, impInfo, null, null, null, firstDebitAmount, createMandateUiModelPlugin2.getMandateConfirmationUiModel().getIsAmountLimit(), null, false, false, 0, 6144, null);
    }

    public final int vY04b() {
        return this.pollingDelay[this.retryCount].intValue();
    }

    public final ZKBAd vZ7b2() {
        return this.uiStateLiveData;
    }

    public final void wsnPLH() {
        String strFIz14cTt = ZTkvew3.fIz14cTt();
        String seqNo = mdZSo().getSeqNo();
        Intrinsics.checkNotNull(seqNo);
        String strC1pvtY = ZTkvew3.c1pvtY(this.app.getApplicationContext());
        Intrinsics.checkNotNull(strFIz14cTt);
        Intrinsics.checkNotNull(strC1pvtY);
        String strFk0tr = ZTkvew3.fk0tr(this.app.getApplicationContext(), Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(strFk0tr, "getMobile(...)");
        this.upiMandateRepository.oZ7qYn(new CheckMandateStatusRequestModelPlugin(strFIz14cTt, seqNo, strC1pvtY, "paytm", strFk0tr), this);
    }

    public final void znIff() {
        if (t6NhO2()) {
            this.delay = vY04b();
            MY3jR mY3jR = new MY3jR();
            Timer timer = new Timer();
            this.checkStatusTimer = timer;
            Intrinsics.checkNotNull(timer);
            timer.schedule(mY3jR, ((long) this.delay) * 1000);
            this.retryCount++;
        }
    }

    public final void bbHLTg0(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.areEqual(action, cGjUweLtXwkulA.aaKnzRFTCulanno)) {
            CreateMandateUiModelPlugin createMandateUiModelPlugin = this._createMandateData;
            CreateMandateUiModelPlugin createMandateUiModelPlugin2 = null;
            if (createMandateUiModelPlugin == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
                createMandateUiModelPlugin = null;
            }
            ZTkvew3.ivfTYNl("dd/MM/yyyy", "dd MMM yyyy", createMandateUiModelPlugin.getStartDate());
            CreateMandateUiModelPlugin createMandateUiModelPlugin3 = this._createMandateData;
            if (createMandateUiModelPlugin3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
                createMandateUiModelPlugin3 = null;
            }
            ZTkvew3.ivfTYNl("dd/MM/yyyy", "dd MMM yyyy", createMandateUiModelPlugin3.getEndDate());
            String str = this.qrData;
            if (str != null) {
                JQAVH jqavh = this.commandLiveData;
                CreateMandateUiModelPlugin createMandateUiModelPlugin4 = this._createMandateData;
                if (createMandateUiModelPlugin4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
                    createMandateUiModelPlugin4 = null;
                }
                String payeeAccountName = createMandateUiModelPlugin4.getPayeeAccountName();
                Intrinsics.checkNotNull(payeeAccountName);
                CreateMandateUiModelPlugin createMandateUiModelPlugin5 = this._createMandateData;
                if (createMandateUiModelPlugin5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
                    createMandateUiModelPlugin5 = null;
                }
                String amount = createMandateUiModelPlugin5.getAmount();
                Intrinsics.checkNotNull(amount);
                CreateMandateUiModelPlugin createMandateUiModelPlugin6 = this._createMandateData;
                if (createMandateUiModelPlugin6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
                    createMandateUiModelPlugin6 = null;
                }
                String startDate = createMandateUiModelPlugin6.getStartDate();
                CreateMandateUiModelPlugin createMandateUiModelPlugin7 = this._createMandateData;
                if (createMandateUiModelPlugin7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
                    createMandateUiModelPlugin7 = null;
                }
                String endDate = createMandateUiModelPlugin7.getEndDate();
                CreateMandateUiModelPlugin createMandateUiModelPlugin8 = this._createMandateData;
                if (createMandateUiModelPlugin8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_createMandateData");
                } else {
                    createMandateUiModelPlugin2 = createMandateUiModelPlugin8;
                }
                jqavh.setValue(new AAnYcst.MY3jR("mandate_qr_activity", payeeAccountName, amount, startDate, endDate, createMandateUiModelPlugin2.getComments(), str));
            }
        }
    }
}
