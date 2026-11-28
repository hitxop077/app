package net.one97.paytm.upi.transaction.mandate.view.model;

import Io.AuthMandateRequestModelPlugin;
import Io.MandateDefaultResponseModelPlugin;
import Io.MandateItem;
import Mj.UpiBankPspDetail;
import Mj.UpiCredsAllowed;
import Mj.UpiSinglePspBankAccount;
import Zo.CreateMandateUiModelPlugin;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ZKBAd;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.transaction.QChIE25g;
import net.one97.paytm.pluginupi.common.model.transaction.UjGBKKw;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginCommonPayRequestModelPlugin;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.GU39Hcg;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.upi.transaction.mandate.utils.Bv3FS;
import net.one97.paytm.upi.transaction.mandate.utils.Lx1jI;
import net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper;
import net.one97.paytm.upi.transaction.mandate.view.model.PendingMandatePagerItemViewModel;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\tJ!\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b!\u0010\"J\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010%J!\u0010*\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b.\u0010-R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001c\u00107\u001a\n 4*\u0004\u0018\u000103038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u0010;\u001a\n 4*\u0004\u0018\u000108088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001c\u0010?\u001a\n 4*\u0004\u0018\u00010<0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001c\u0010C\u001a\n 4*\u0004\u0018\u00010@0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR \u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR \u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00130H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010JR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020\u000e0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010JR\u0016\u0010R\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010U\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010X\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010[\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010TR\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010b\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR \u0010e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0c0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010JR#\u0010i\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0c0\u00128\u0006¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010\u0016¨\u0006j"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/view/model/PendingMandatePagerItemViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lnet/one97/paytm/upi/transaction/mandate/utils/MandateMpinHelper$MY3jR;", "Landroid/app/Application;", CJRConstants.APP, "<init>", "(Landroid/app/Application;)V", "", "pRC4y", "()V", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "userUpiDetails", "vBYu1", "(Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;)V", "LIo/HicDZW;", "mandateItem", "hk3cm", "(LIo/HicDZW;)V", "Landroidx/lifecycle/ZKBAd;", "Lnet/one97/paytm/upi/transaction/mandate/utils/GU39Hcg;", "LIo/W7Cnq5;", "n40GqHTQ", "()Landroidx/lifecycle/ZKBAd;", "rtsRj", "", "mpin", "txnId", "bzHsCEa", "(Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/upi/transaction/mandate/utils/Lx1jI;", AddMoneyConstants.THIRD_PARTY_ERROR, "oFBLnx7", "(Lnet/one97/paytm/upi/transaction/mandate/utils/Lx1jI;)V", "vY04b", "()LIo/W7Cnq5;", "LZo/MY3jR;", "ueK9oLv", "()LZo/MY3jR;", "Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;", "upiPendingRequestModel", "LMj/AXWzg4r;", "defaultBank", "vZ7b2", "(Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;LMj/AXWzg4r;)V", "wsnPLH", "(Ljava/lang/String;)V", "mdZSo", "njNibPNp", "Landroid/app/Application;", "getApp", "()Landroid/app/Application;", "LHo/AAnYcst;", "kotlin.jvm.PlatformType", "vo5p9AUA", "LHo/AAnYcst;", "upiMandateRepository", "Lnet/one97/paytm/pluginupi/common/repository/HicDZW;", "gmzPK", "Lnet/one97/paytm/pluginupi/common/repository/HicDZW;", "upiProfileRepository", "Lip/AAnYcst;", "zYD7SXW6", "Lip/AAnYcst;", "upiPassbookRepository", "Luk/AAnYcst;", "xINpNt2d", "Luk/AAnYcst;", "upiRegistrationRepository", "Lnet/one97/paytm/upi/transaction/mandate/utils/MandateMpinHelper;", "fdmP9GD", "Lnet/one97/paytm/upi/transaction/mandate/utils/MandateMpinHelper;", "mpinHelper", "Landroidx/lifecycle/AfGFIA;", "vskcqLTQ", "Landroidx/lifecycle/AfGFIA;", "_authorizeMandateLiveData", "pz7TsV", "_markSpamLiveData", "dNE3s", "_uiStateLiveData", "i2VlO", "LIo/HicDZW;", "_mandateItem", "zigsCJW", "Ljava/lang/String;", "_authorizationType", "ca3iT", "LZo/MY3jR;", "_createMandateUiModel", "bBHqyf", "LIo/W7Cnq5;", "mandateDefaultResponseModel", "xnFvJEz", HicDZW.KEY_ACC_REF_ID, "cOkM2", "Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;", "sRtu3PUY", "LMj/AXWzg4r;", "userSelectedBank", "LHo/MY3jR;", "ytgMq", "_openSetMpinScreen", "lw3QOa", "Landroidx/lifecycle/ZKBAd;", "i8UtiT", "openSetMpinScreen", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PendingMandatePagerItemViewModel extends AndroidViewModel implements MandateMpinHelper.MY3jR {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public MandateDefaultResponseModelPlugin mandateDefaultResponseModel;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public QChIE25g upiPendingRequestModel;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public CreateMandateUiModelPlugin _createMandateUiModel;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final AfGFIA _uiStateLiveData;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final MandateMpinHelper mpinHelper;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final net.one97.paytm.pluginupi.common.repository.HicDZW upiProfileRepository;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public MandateItem _mandateItem;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final ZKBAd openSetMpinScreen;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Application app;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final AfGFIA _markSpamLiveData;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public UpiSinglePspBankAccount userSelectedBank;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Ho.AAnYcst upiMandateRepository;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final AfGFIA _authorizeMandateLiveData;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final p630uk.AAnYcst upiRegistrationRepository;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public String accRefId;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final AfGFIA _openSetMpinScreen;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final p270ip.AAnYcst upiPassbookRepository;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String _authorizationType;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements GU39Hcg.MY3jR {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (sFMiYa instanceof net.one97.paytm.pluginupi.common.model.AAnYcst) {
                net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.model.AAnYcst) sFMiYa;
                if (!aAnYcst.isSuccess()) {
                    PendingMandatePagerItemViewModel.this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, new Lx1jI.MY3jR(aAnYcst.getMessage()), false, 10, null));
                    return;
                }
                PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel = PendingMandatePagerItemViewModel.this;
                String seqNo = aAnYcst.getSeqNo();
                Intrinsics.checkNotNullExpressionValue(seqNo, "getSeqNo(...)");
                String response = aAnYcst.getResponse();
                Intrinsics.checkNotNullExpressionValue(response, "getResponse(...)");
                String message = aAnYcst.getMessage();
                Intrinsics.checkNotNullExpressionValue(message, "getMessage(...)");
                pendingMandatePagerItemViewModel.mandateDefaultResponseModel = new MandateDefaultResponseModelPlugin("PENDING", seqNo, response, message, null, null, null);
                AfGFIA afGFIA = PendingMandatePagerItemViewModel.this._authorizeMandateLiveData;
                Bv3FS bv3FS = Bv3FS.SUCCESS;
                String seqNo2 = aAnYcst.getSeqNo();
                Intrinsics.checkNotNullExpressionValue(seqNo2, "getSeqNo(...)");
                String response2 = aAnYcst.getResponse();
                Intrinsics.checkNotNullExpressionValue(response2, "getResponse(...)");
                String message2 = aAnYcst.getMessage();
                Intrinsics.checkNotNullExpressionValue(message2, "getMessage(...)");
                afGFIA.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(bv3FS, new MandateDefaultResponseModelPlugin("Success", seqNo2, response2, message2, null, null, null), null, false, 12, null));
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(N1vNRFSd n1vNRFSd) {
            String str = n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null;
            if (str == null) {
                str = "";
            }
            if (Gyx10a.ydGaB1bU(str)) {
                PendingMandatePagerItemViewModel.this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, Lx1jI.JQAVH.eszJ2B0a, false, 10, null));
            } else {
                PendingMandatePagerItemViewModel.this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, Lx1jI.W7Cnq5.eszJ2B0a, false, 10, null));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Ho.AAnYcst.MY3jR {
        public MY3jR() {
        }

        public static final void eLbhX59K(PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel, SFMiYa sFMiYa) {
            pendingMandatePagerItemViewModel._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.SUCCESS, sFMiYa, null, false, 12, null));
        }

        @Override // Ho.AAnYcst.MY3jR
        public void eszJ2B0a(final SFMiYa response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response instanceof MandateDefaultResponseModelPlugin) {
                MandateDefaultResponseModelPlugin mandateDefaultResponseModelPlugin = (MandateDefaultResponseModelPlugin) response;
                PendingMandatePagerItemViewModel.this.mandateDefaultResponseModel = mandateDefaultResponseModelPlugin;
                if (Intrinsics.areEqual(Hj.MY3jR.FAILURE.getType(), mandateDefaultResponseModelPlugin.getStatus())) {
                    PendingMandatePagerItemViewModel.this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, new Lx1jI.MY3jR(mandateDefaultResponseModelPlugin.getRespMessage()), false, 10, null));
                    return;
                }
                Handler handler = new Handler();
                final PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel = PendingMandatePagerItemViewModel.this;
                handler.postDelayed(new Runnable() { // from class: Zo.RFQ3AA8
                    @Override // java.lang.Runnable
                    public final void run() {
                        PendingMandatePagerItemViewModel.MY3jR.eLbhX59K(pendingMandatePagerItemViewModel, response);
                    }
                }, 2000L);
            }
        }

        @Override // Ho.AAnYcst.MY3jR
        public void onError(N1vNRFSd n1vNRFSd) {
            String str = n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null;
            if (str == null) {
                str = "";
            }
            if (Gyx10a.ydGaB1bU(str)) {
                PendingMandatePagerItemViewModel.this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, Lx1jI.JQAVH.eszJ2B0a, false, 10, null));
            } else {
                PendingMandatePagerItemViewModel.this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, Lx1jI.W7Cnq5.eszJ2B0a, false, 10, null));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PendingMandatePagerItemViewModel(Application app2) {
        super(app2);
        Intrinsics.checkNotNullParameter(app2, "app");
        this.app = app2;
        this.upiMandateRepository = Rn.MY3jR.aXYSYCVY(getApplication());
        this.upiProfileRepository = Vj.MY3jR.oZ7qYn(app2);
        this.upiPassbookRepository = Rn.MY3jR.eLbhX59K(app2);
        this.upiRegistrationRepository = Vj.MY3jR.rjljd6i(app2, null);
        Context applicationContext = app2.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        MandateMpinHelper mandateMpinHelper = new MandateMpinHelper(applicationContext);
        this.mpinHelper = mandateMpinHelper;
        this._authorizeMandateLiveData = new AfGFIA();
        this._markSpamLiveData = new AfGFIA();
        this._uiStateLiveData = new AfGFIA();
        this.accRefId = "";
        AfGFIA afGFIA = new AfGFIA();
        this._openSetMpinScreen = afGFIA;
        this.openSetMpinScreen = afGFIA;
        mandateMpinHelper.mTWLV(this);
    }

    private final void pRC4y() {
        String umn;
        UpiBankPspDetail pspLinkedAccount;
        QChIE25g qChIE25g = this.upiPendingRequestModel;
        if (qChIE25g == null) {
            MandateItem mandateItem = this._mandateItem;
            if (mandateItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
                mandateItem = null;
            }
            umn = mandateItem.getPayer().getVpa();
        } else {
            Intrinsics.checkNotNull(qChIE25g);
            UjGBKKw mandateDetails = qChIE25g.getMandateDetails();
            Intrinsics.checkNotNull(mandateDetails);
            umn = mandateDetails.getUmn();
        }
        MandateItem mandateItem2 = this._mandateItem;
        if (mandateItem2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem2 = null;
        }
        String strOsx7Pl0E = ZTkvew3.osx7Pl0E(mandateItem2.getTransactionalAmount());
        Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E, "convertToTwoPlaces(...)");
        MandateItem mandateItem3 = this._mandateItem;
        if (mandateItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem3 = null;
        }
        String vpa = mandateItem3.getPayee().getVpa();
        if (vpa == null) {
            vpa = "";
        }
        if (umn == null) {
            umn = "";
        }
        MandateItem mandateItem4 = this._mandateItem;
        if (mandateItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem4 = null;
        }
        String userName = mandateItem4.getPayee().getUserName();
        if (userName == null) {
            userName = "";
        }
        MandateItem mandateItem5 = this._mandateItem;
        if (mandateItem5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem5 = null;
        }
        String note = mandateItem5.getNote();
        MandateItem mandateItem6 = this._mandateItem;
        if (mandateItem6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem6 = null;
        }
        String bankAccount = mandateItem6.getPayee().getBankAccount();
        MandateItem mandateItem7 = this._mandateItem;
        if (mandateItem7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem7 = null;
        }
        String txnId = mandateItem7.getTxnId();
        MandateItem mandateItem8 = this._mandateItem;
        if (mandateItem8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem8 = null;
        }
        String mcc = mandateItem8.getPayee().getMcc();
        if (mcc == null) {
            mcc = "";
        }
        MandateItem mandateItem9 = this._mandateItem;
        if (mandateItem9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem9 = null;
        }
        String refUrl = mandateItem9.getRefUrl();
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.userSelectedBank;
        ArrayList<UpiCredsAllowed> upiCredsAllowed = (upiSinglePspBankAccount == null || (pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount()) == null) ? null : pspLinkedAccount.getUpiCredsAllowed();
        UpiSinglePspBankAccount upiSinglePspBankAccount2 = this.userSelectedBank;
        this.mpinHelper.uYRSwDm(new net.one97.paytm.upi.transaction.mandate.utils.MY3jR(strOsx7Pl0E, vpa, umn, userName, note, bankAccount, txnId, mcc, "", refUrl, upiCredsAllowed, upiSinglePspBankAccount2 != null ? upiSinglePspBankAccount2.getBank() : null, this.userSelectedBank, "Create", true));
    }

    @Override // net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper.MY3jR
    public void bzHsCEa(String mpin, String txnId) {
        Intrinsics.checkNotNullParameter(mpin, "mpin");
        if (this.upiPendingRequestModel == null) {
            wsnPLH(mpin);
        } else {
            mdZSo(mpin);
        }
    }

    public final void hk3cm(MandateItem mandateItem) {
        MandateItem mandateItem2;
        Intrinsics.checkNotNullParameter(mandateItem, "mandateItem");
        this._mandateItem = mandateItem;
        AfGFIA afGFIA = this._uiStateLiveData;
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem2 = null;
        } else {
            mandateItem2 = mandateItem;
        }
        afGFIA.setValue(mandateItem2);
        MandateItem mandateItem3 = this._mandateItem;
        if (mandateItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem3 = null;
        }
        String amount = mandateItem3.getAmount();
        MandateItem mandateItem4 = this._mandateItem;
        if (mandateItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem4 = null;
        }
        String vpa = mandateItem4.getPayee().getVpa();
        MandateItem mandateItem5 = this._mandateItem;
        if (mandateItem5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem5 = null;
        }
        String userName = mandateItem5.getPayee().getUserName();
        MandateItem mandateItem6 = this._mandateItem;
        if (mandateItem6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem6 = null;
        }
        String note = mandateItem6.getNote();
        MandateItem mandateItem7 = this._mandateItem;
        if (mandateItem7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem7 = null;
        }
        String mcc = mandateItem7.getPayee().getMcc();
        MandateItem mandateItem8 = this._mandateItem;
        if (mandateItem8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem8 = null;
        }
        String vpa2 = mandateItem8.getPayer().getVpa();
        MandateItem mandateItem9 = this._mandateItem;
        if (mandateItem9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem9 = null;
        }
        String bankIfsc = mandateItem9.getPayer().getBankIfsc();
        MandateItem mandateItem10 = this._mandateItem;
        if (mandateItem10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem10 = null;
        }
        String bankName = mandateItem10.getPayer().getBankName();
        MandateItem mandateItem11 = this._mandateItem;
        if (mandateItem11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem11 = null;
        }
        String bankAccount = mandateItem11.getPayer().getBankAccount();
        MandateItem mandateItem12 = this._mandateItem;
        if (mandateItem12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem12 = null;
        }
        String validityStartDate = mandateItem12.getValidityStartDate();
        MandateItem mandateItem13 = this._mandateItem;
        if (mandateItem13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem13 = null;
        }
        String validityEndDate = mandateItem13.getValidityEndDate();
        MandateItem mandateItem14 = this._mandateItem;
        if (mandateItem14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem14 = null;
        }
        String umn = mandateItem14.getUmn();
        MandateItem mandateItem15 = this._mandateItem;
        if (mandateItem15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem15 = null;
        }
        String refUrl = mandateItem15.getRefUrl();
        MandateItem mandateItem16 = this._mandateItem;
        if (mandateItem16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem16 = null;
        }
        String refCategory = mandateItem16.getRefCategory();
        MandateItem mandateItem17 = this._mandateItem;
        if (mandateItem17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem17 = null;
        }
        this._createMandateUiModel = new CreateMandateUiModelPlugin(amount, vpa, userName, note, mcc, null, SDKConstants.P2M, vpa2, bankIfsc, bankName, bankAccount, null, validityStartDate, validityEndDate, umn, null, refUrl, refCategory, null, null, null, mandateItem17.getOperationsAllowed(), Oo.MY3jR.dUI84(Oo.MY3jR.eszJ2B0a, mandateItem, null, 2, null), null, null, null, 60590112, null);
        String accRefId = mandateItem.getAccRefId();
        if (accRefId == null) {
            accRefId = "";
        }
        this.accRefId = accRefId;
    }

    /* JADX INFO: renamed from: i8UtiT, reason: from getter */
    public final ZKBAd getOpenSetMpinScreen() {
        return this.openSetMpinScreen;
    }

    public final void mdZSo(String mpin) {
        QChIE25g qChIE25g = this.upiPendingRequestModel;
        Intrinsics.checkNotNull(qChIE25g);
        this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.LOADING, null, null, false, 14, null));
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.userSelectedBank;
        Intrinsics.checkNotNull(upiSinglePspBankAccount);
        String txnId = qChIE25g.getTxnId();
        String payeeVa = qChIE25g.getPayeeVa();
        UpiBankPspDetail pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount();
        this.upiProfileRepository.qLLw0g(new AAnYcst(), new UpiPluginCommonPayRequestModelPlugin(txnId, upiSinglePspBankAccount.getDerivedAccRefId(), mpin, null, payeeVa, pspLinkedAccount != null ? pspLinkedAccount.getVpa() : null, qChIE25g.getAmount(), qChIE25g.getNote(), qChIE25g.getPayeeName(), null, null, null, null, null, null, false, null, null, null, qChIE25g.getMandateDetails().getUmn(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, -524792, 2097151, null));
    }

    public final ZKBAd n40GqHTQ() {
        return this._authorizeMandateLiveData;
    }

    @Override // net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper.MY3jR
    public void oFBLnx7(Lx1jI error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.ERROR, null, error, false, 10, null));
    }

    public final CreateMandateUiModelPlugin ueK9oLv() {
        String bank;
        UjGBKKw mandateDetails;
        UpiBankPspDetail pspLinkedAccount;
        MandateItem mandateItem = this._mandateItem;
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem = null;
        }
        String amount = mandateItem.getAmount();
        MandateItem mandateItem2 = this._mandateItem;
        if (mandateItem2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem2 = null;
        }
        String vpa = mandateItem2.getPayee().getVpa();
        MandateItem mandateItem3 = this._mandateItem;
        if (mandateItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem3 = null;
        }
        String userName = mandateItem3.getPayee().getUserName();
        MandateItem mandateItem4 = this._mandateItem;
        if (mandateItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem4 = null;
        }
        String note = mandateItem4.getNote();
        MandateItem mandateItem5 = this._mandateItem;
        if (mandateItem5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem5 = null;
        }
        String mcc = mandateItem5.getPayee().getMcc();
        MandateItem mandateItem6 = this._mandateItem;
        if (mandateItem6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem6 = null;
        }
        String category = mandateItem6.getCategory();
        MandateItem mandateItem7 = this._mandateItem;
        if (mandateItem7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem7 = null;
        }
        String vpa2 = mandateItem7.getPayer().getVpa();
        MandateItem mandateItem8 = this._mandateItem;
        if (mandateItem8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem8 = null;
        }
        String bankIfsc = mandateItem8.getPayer().getBankIfsc();
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.userSelectedBank;
        if (upiSinglePspBankAccount == null || (bank = upiSinglePspBankAccount.getBank()) == null) {
            bank = "";
        }
        UpiSinglePspBankAccount upiSinglePspBankAccount2 = this.userSelectedBank;
        ArrayList<UpiCredsAllowed> upiCredsAllowed = (upiSinglePspBankAccount2 == null || (pspLinkedAccount = upiSinglePspBankAccount2.getPspLinkedAccount()) == null) ? null : pspLinkedAccount.getUpiCredsAllowed();
        MandateItem mandateItem9 = this._mandateItem;
        if (mandateItem9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem9 = null;
        }
        String validityStartDate = mandateItem9.getValidityStartDate();
        MandateItem mandateItem10 = this._mandateItem;
        if (mandateItem10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem10 = null;
        }
        String validityEndDate = mandateItem10.getValidityEndDate();
        MandateItem mandateItem11 = this._mandateItem;
        if (mandateItem11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem11 = null;
        }
        String umn = mandateItem11.getUmn();
        MandateItem mandateItem12 = this._mandateItem;
        if (mandateItem12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem12 = null;
        }
        String refUrl = mandateItem12.getRefUrl();
        MandateItem mandateItem13 = this._mandateItem;
        if (mandateItem13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem13 = null;
        }
        String refCategory = mandateItem13.getRefCategory();
        UpiSinglePspBankAccount upiSinglePspBankAccount3 = this.userSelectedBank;
        Intrinsics.checkNotNull(upiSinglePspBankAccount3);
        String derivedAccRefId = upiSinglePspBankAccount3.getDerivedAccRefId();
        MandateItem mandateItem14 = this._mandateItem;
        if (mandateItem14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem14 = null;
        }
        List<String> operationsAllowed = mandateItem14.getOperationsAllowed();
        Oo.MY3jR mY3jR = Oo.MY3jR.eszJ2B0a;
        MandateItem mandateItem15 = this._mandateItem;
        if (mandateItem15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem15 = null;
        }
        String maxDebitAmount = null;
        Bo.AAnYcst aAnYcstDUI84 = Oo.MY3jR.dUI84(mY3jR, mandateItem15, null, 2, null);
        QChIE25g qChIE25g = this.upiPendingRequestModel;
        if (qChIE25g != null && (mandateDetails = qChIE25g.getMandateDetails()) != null) {
            maxDebitAmount = mandateDetails.getMaxDebitAmount();
        }
        return new CreateMandateUiModelPlugin(amount, vpa, userName, note, mcc, null, category, vpa2, bankIfsc, bank, "", upiCredsAllowed, validityStartDate, validityEndDate, umn, "", refUrl, refCategory, derivedAccRefId, null, null, operationsAllowed, aAnYcstDUI84, null, maxDebitAmount, null, 41943040, null);
    }

    @Override // net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper.MY3jR
    public void vBYu1(ItX6BnZf userUpiDetails) {
        Intrinsics.checkNotNullParameter(userUpiDetails, "userUpiDetails");
        this._openSetMpinScreen.postValue(Ho.MY3jR.C0074MY3jR.dUI84(Ho.MY3jR.ivfTYNl, userUpiDetails, false, 2, null));
    }

    /* JADX INFO: renamed from: vY04b, reason: from getter */
    public final MandateDefaultResponseModelPlugin getMandateDefaultResponseModel() {
        return this.mandateDefaultResponseModel;
    }

    public final void vZ7b2(QChIE25g upiPendingRequestModel, UpiSinglePspBankAccount defaultBank) {
        this.upiPendingRequestModel = upiPendingRequestModel;
        this.userSelectedBank = defaultBank;
        this._authorizationType = Hj.AAnYcst.APPROVE.getType();
        pRC4y();
    }

    public final void wsnPLH(String mpin) {
        String str;
        String derivedAccRefId;
        MandateItem mandateItem = this._mandateItem;
        MandateItem mandateItem2 = null;
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem = null;
        }
        String type = mandateItem.getType();
        String str2 = PostPaymentConstants.MANDATE_TYPE_RM;
        if (!Intrinsics.areEqual(type, PostPaymentConstants.MANDATE_TYPE_RM)) {
            str2 = "ONETIME";
        }
        String str3 = str2;
        MandateItem mandateItem3 = this._mandateItem;
        if (mandateItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem3 = null;
        }
        String txnId = mandateItem3.getTxnId();
        String strC1pvtY = ZTkvew3.c1pvtY(getApplication());
        Intrinsics.checkNotNullExpressionValue(strC1pvtY, "getDeviceId(...)");
        String str4 = this._authorizationType;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_authorizationType");
            str = null;
        } else {
            str = str4;
        }
        MandateItem mandateItem4 = this._mandateItem;
        if (mandateItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem4 = null;
        }
        String umn = mandateItem4.getUmn();
        MandateItem mandateItem5 = this._mandateItem;
        if (mandateItem5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem5 = null;
        }
        String bankIfsc = mandateItem5.getPayer().getBankIfsc();
        String str5 = bankIfsc == null ? "" : bankIfsc;
        MandateItem mandateItem6 = this._mandateItem;
        if (mandateItem6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
        } else {
            mandateItem2 = mandateItem6;
        }
        String bankAccount = mandateItem2.getPayer().getBankAccount();
        String str6 = bankAccount == null ? "" : bankAccount;
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.userSelectedBank;
        AuthMandateRequestModelPlugin authMandateRequestModelPlugin = new AuthMandateRequestModelPlugin(txnId, strC1pvtY, str, mpin, umn, str5, str6, (upiSinglePspBankAccount == null || (derivedAccRefId = upiSinglePspBankAccount.getDerivedAccRefId()) == null) ? "" : derivedAccRefId, str3);
        this._authorizeMandateLiveData.setValue(new net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg(Bv3FS.LOADING, null, null, false, 14, null));
        this.upiMandateRepository.eLbhX59K(authMandateRequestModelPlugin, new MY3jR());
    }

    @Override // net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper.MY3jR
    public void rtsRj() {
    }
}
