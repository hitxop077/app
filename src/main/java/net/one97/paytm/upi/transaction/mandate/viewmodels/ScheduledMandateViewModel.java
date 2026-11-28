package net.one97.paytm.upi.transaction.mandate.viewmodels;

import Ho.AAnYcst;
import Io.MandateDefaultResponseModelPlugin;
import Io.MandateItem;
import Io.MandateListResponseModelPlugin;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ZKBAd;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.HicDZW;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.upi.transaction.mandate.utils.Bv3FS;
import net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg;
import net.one97.paytm.upi.transaction.mandate.utils.JQAVH;
import net.one97.paytm.upi.transaction.mandate.utils.Lx1jI;
import net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 W2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002XYB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010'\u001a\n $*\u0004\u0018\u00010#0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001c\u0010+\u001a\n $*\u0004\u0018\u00010(0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R&\u00102\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0.0-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R \u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00101R\u001a\u00109\u001a\b\u0012\u0004\u0012\u000206058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010@\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010FR \u0010P\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0N0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u00101R#\u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0N0Q8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U¨\u0006Z"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/viewmodels/ScheduledMandateViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "LHo/AAnYcst$MY3jR;", "Lnet/one97/paytm/upi/transaction/mandate/utils/MandateMpinHelper$MY3jR;", "Landroid/app/Application;", CJRConstants.APP, "<init>", "(Landroid/app/Application;)V", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "userUpiDetails", "", "vBYu1", "(Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;)V", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "response", "eszJ2B0a", "(Lnet/one97/paytm/pluginupi/common/model/SFMiYa;)V", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", AddMoneyConstants.THIRD_PARTY_ERROR, "onError", "(Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;)V", "rtsRj", "()V", "", "mpin", "txnId", "bzHsCEa", "(Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/upi/transaction/mandate/utils/Lx1jI;", "oFBLnx7", "(Lnet/one97/paytm/upi/transaction/mandate/utils/Lx1jI;)V", "njNibPNp", "Landroid/app/Application;", "getApp", "()Landroid/app/Application;", "LHo/AAnYcst;", "kotlin.jvm.PlatformType", "vo5p9AUA", "LHo/AAnYcst;", "upiMandateRepository", "Lnet/one97/paytm/pluginupi/common/repository/HicDZW;", "gmzPK", "Lnet/one97/paytm/pluginupi/common/repository/HicDZW;", "upiProfileRepository", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/upi/transaction/mandate/utils/GU39Hcg;", "", "LIo/HicDZW;", "zYD7SXW6", "Landroidx/lifecycle/AfGFIA;", "_scheduledMandateLiveData", "xINpNt2d", "_revokeMandateLiveData", "Lnet/one97/paytm/upi/transaction/mandate/utils/JQAVH;", "Lnet/one97/paytm/upi/transaction/mandate/viewmodels/ScheduledMandateViewModel$MY3jR;", "fdmP9GD", "Lnet/one97/paytm/upi/transaction/mandate/utils/JQAVH;", "_commandLiveData", "Lnet/one97/paytm/upi/transaction/mandate/utils/MandateMpinHelper;", "vskcqLTQ", "Lnet/one97/paytm/upi/transaction/mandate/utils/MandateMpinHelper;", "mpinHelper", "pz7TsV", "Ljava/lang/String;", "_txnId", "dNE3s", "LIo/HicDZW;", "_mandateItem", "", "i2VlO", "Z", "showBanner", "", "zigsCJW", "I", "pageNum", "ca3iT", "isPaginatedLoading", "LHo/MY3jR;", "bBHqyf", "_openSetMpinScreen", "Landroidx/lifecycle/ZKBAd;", "xnFvJEz", "Landroidx/lifecycle/ZKBAd;", "getOpenSetMpinScreen", "()Landroidx/lifecycle/ZKBAd;", "openSetMpinScreen", "cOkM2", "AAnYcst", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScheduledMandateViewModel extends AndroidViewModel implements AAnYcst.MY3jR, MandateMpinHelper.MY3jR {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final AfGFIA _openSetMpinScreen;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public boolean isPaginatedLoading;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public MandateItem _mandateItem;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final JQAVH _commandLiveData;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final HicDZW upiProfileRepository;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean showBanner;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Application app;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String _txnId;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final AAnYcst upiMandateRepository;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final MandateMpinHelper mpinHelper;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final AfGFIA _revokeMandateLiveData;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final ZKBAd openSetMpinScreen;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final AfGFIA _scheduledMandateLiveData;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public int pageNum;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {

        /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.mandate.viewmodels.ScheduledMandateViewModel$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2072MY3jR extends MY3jR {
            public final String aXYSYCVY;
            public final String dUI84;
            public final String eLbhX59K;
            public final String eszJ2B0a;
            public final String ivfTYNl;
            public final String oZ7qYn;
            public final String osx7Pl0E;
            public final String zDWsfFRp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2072MY3jR(String str, String amount, String startDate, String endDate, String umn, String dateFormat, String mpin, String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(amount, "amount");
                Intrinsics.checkNotNullParameter(startDate, "startDate");
                Intrinsics.checkNotNullParameter(endDate, "endDate");
                Intrinsics.checkNotNullParameter(umn, "umn");
                Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
                Intrinsics.checkNotNullParameter(mpin, "mpin");
                this.eszJ2B0a = str;
                this.aXYSYCVY = amount;
                this.eLbhX59K = startDate;
                this.zDWsfFRp = endDate;
                this.ivfTYNl = umn;
                this.osx7Pl0E = dateFormat;
                this.dUI84 = mpin;
                this.oZ7qYn = str2;
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScheduledMandateViewModel(Application app2) {
        super(app2);
        Intrinsics.checkNotNullParameter(app2, "app");
        this.app = app2;
        this.upiMandateRepository = Rn.MY3jR.aXYSYCVY(app2.getApplicationContext());
        this.upiProfileRepository = Vj.MY3jR.oZ7qYn(app2.getApplicationContext());
        this._scheduledMandateLiveData = new AfGFIA();
        this._revokeMandateLiveData = new AfGFIA();
        this._commandLiveData = new JQAVH();
        Context applicationContext = app2.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        MandateMpinHelper mandateMpinHelper = new MandateMpinHelper(applicationContext);
        this.mpinHelper = mandateMpinHelper;
        this.showBanner = true;
        AfGFIA afGFIA = new AfGFIA();
        this._openSetMpinScreen = afGFIA;
        this.openSetMpinScreen = afGFIA;
        mandateMpinHelper.mTWLV(this);
    }

    @Override // net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper.MY3jR
    public void bzHsCEa(String mpin, String txnId) {
        String str;
        Intrinsics.checkNotNullParameter(mpin, "mpin");
        JQAVH jqavh = this._commandLiveData;
        MandateItem mandateItem = this._mandateItem;
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem = null;
        }
        String userName = mandateItem.getPayer().getUserName();
        MandateItem mandateItem2 = this._mandateItem;
        if (mandateItem2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem2 = null;
        }
        String amount = mandateItem2.getAmount();
        Intrinsics.checkNotNull(amount);
        MandateItem mandateItem3 = this._mandateItem;
        if (mandateItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem3 = null;
        }
        String validityStartDate = mandateItem3.getValidityStartDate();
        Intrinsics.checkNotNull(validityStartDate);
        MandateItem mandateItem4 = this._mandateItem;
        if (mandateItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem4 = null;
        }
        String validityEndDate = mandateItem4.getValidityEndDate();
        Intrinsics.checkNotNull(validityEndDate);
        MandateItem mandateItem5 = this._mandateItem;
        if (mandateItem5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_mandateItem");
            mandateItem5 = null;
        }
        String umn = mandateItem5.getUmn();
        String str2 = this._txnId;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_txnId");
            str = null;
        } else {
            str = str2;
        }
        jqavh.setValue(new MY3jR.C2072MY3jR(userName, amount, validityStartDate, validityEndDate, umn, "date_millis", mpin, str));
        this._revokeMandateLiveData.setValue(new GU39Hcg(Bv3FS.SUCCESS, null, null, false, 14, null));
    }

    @Override // Ho.AAnYcst.MY3jR
    public void eszJ2B0a(SFMiYa response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!(response instanceof MandateListResponseModelPlugin)) {
            if (response instanceof MandateDefaultResponseModelPlugin) {
                MandateDefaultResponseModelPlugin mandateDefaultResponseModelPlugin = (MandateDefaultResponseModelPlugin) response;
                if (Hj.MY3jR.SUCCESS.getType().equals(mandateDefaultResponseModelPlugin.getStatus())) {
                    this._revokeMandateLiveData.setValue(new GU39Hcg(Bv3FS.SUCCESS, mandateDefaultResponseModelPlugin.getRespMessage(), null, false, 12, null));
                    return;
                } else {
                    this._revokeMandateLiveData.setValue(new GU39Hcg(Bv3FS.ERROR, null, new Lx1jI.MY3jR(mandateDefaultResponseModelPlugin.getRespMessage()), false, 10, null));
                    return;
                }
            }
            return;
        }
        MandateListResponseModelPlugin mandateListResponseModelPlugin = (MandateListResponseModelPlugin) response;
        if (StringsKt.equals("FAILURE", mandateListResponseModelPlugin.getStatus(), true)) {
            int i10 = this.pageNum;
            if (i10 != 0) {
                this.pageNum = i10 - 1;
                this.isPaginatedLoading = true;
            }
            this._scheduledMandateLiveData.setValue(new GU39Hcg(Bv3FS.ERROR, null, new Lx1jI.MY3jR(mandateListResponseModelPlugin.getRespMessage()), this.isPaginatedLoading, 2, null));
            return;
        }
        List<MandateItem> mandateItemList = mandateListResponseModelPlugin.getMandateItemList();
        this.isPaginatedLoading = (mandateItemList != null ? mandateItemList.size() : 0) == 20;
        List<MandateItem> mandateItemList2 = mandateListResponseModelPlugin.getMandateItemList();
        if (mandateItemList2 != null) {
            for (MandateItem mandateItem : mandateItemList2) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("ddMMyyyy", Locale.getDefault());
                String validityStartDate = mandateItem.getValidityStartDate();
                Long lValueOf = null;
                mandateItem.setValidityStartDate(simpleDateFormat.format(validityStartDate != null ? Long.valueOf(Long.parseLong(validityStartDate)) : null));
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("ddMMyyyy", Locale.getDefault());
                String validityEndDate = mandateItem.getValidityEndDate();
                if (validityEndDate != null) {
                    lValueOf = Long.valueOf(Long.parseLong(validityEndDate));
                }
                mandateItem.setValidityEndDate(simpleDateFormat2.format(lValueOf));
            }
        }
        this._scheduledMandateLiveData.setValue(new GU39Hcg(Bv3FS.SUCCESS, mandateListResponseModelPlugin.getMandateItemList(), null, this.isPaginatedLoading, 4, null));
    }

    @Override // net.one97.paytm.upi.transaction.mandate.utils.MandateMpinHelper.MY3jR
    public void oFBLnx7(Lx1jI error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this._revokeMandateLiveData.setValue(new GU39Hcg(Bv3FS.ERROR, null, error, false, 10, null));
    }

    @Override // Ho.AAnYcst.MY3jR
    public void onError(N1vNRFSd error) {
        String str = error != null ? error.getmErrorCode() : null;
        if (str == null) {
            str = "";
        }
        if (Gyx10a.ydGaB1bU(str)) {
            this._scheduledMandateLiveData.setValue(new GU39Hcg(Bv3FS.ERROR, null, Lx1jI.JQAVH.eszJ2B0a, this.isPaginatedLoading, 2, null));
        } else {
            this._scheduledMandateLiveData.setValue(new GU39Hcg(Bv3FS.ERROR, null, Lx1jI.W7Cnq5.eszJ2B0a, this.isPaginatedLoading, 2, null));
        }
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
