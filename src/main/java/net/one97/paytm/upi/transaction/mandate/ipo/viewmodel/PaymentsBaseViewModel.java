package net.one97.paytm.upi.transaction.mandate.ipo.viewmodel;

import Ho.AAnYcst;
import Io.MandateItem;
import Mj.UpiSinglePspBankAccount;
import Rn.MY3jR;
import android.app.Application;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.repository.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\"\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t0\u0006¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\r\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t0\f0\u0006¢\u0006\u0004\b\r\u0010\u000bJ)\u0010\u000e\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t0\f0\u0006¢\u0006\u0004\b\u000e\u0010\u000bJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006¢\u0006\u0004\b\u0010\u0010\u000bJ\u000f\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H&¢\u0006\u0004\b\u0014\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H&¢\u0006\u0004\b\u0019\u0010\u0013J\u000f\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H&¢\u0006\u0004\b!\u0010\"J!\u0010'\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010%H&¢\u0006\u0004\b'\u0010(R2\u0010/\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0017\u00105\u001a\u0002008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001f\u0010<\u001a\n 7*\u0004\u0018\u000106068\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001f\u0010B\u001a\n 7*\u0004\u0018\u00010=0=8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001f\u0010H\u001a\n 7*\u0004\u0018\u00010C0C8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR.\u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0\f0\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010\u000b\"\u0004\bM\u0010NR\"\u0010W\u001a\u00020P8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010]\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010\u0018R\"\u0010a\u001a\u00020P8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010R\u001a\u0004\b_\u0010T\"\u0004\b`\u0010VR\"\u0010e\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010Y\u001a\u0004\bc\u0010[\"\u0004\bd\u0010\u0018R\"\u0010i\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010Y\u001a\u0004\bg\u0010[\"\u0004\bh\u0010\u0018R0\u0010k\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t0\f0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010KR0\u0010m\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t0\f0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010KR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010KR0\u0010q\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t0\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010K¨\u0006r"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/ipo/viewmodel/PaymentsBaseViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "applicationBaseViewModel", "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/AfGFIA;", "Ljava/util/ArrayList;", "LQo/MY3jR;", "Lkotlin/collections/ArrayList;", "pYrsb", "()Landroidx/lifecycle/AfGFIA;", "LHo/MY3jR;", "t6NhO2", "bbHLTg0", "Landroid/view/View;", "p5ixf7A", "", "hdY4U1I", "()V", "n40GqHTQ", "", "pageNum", "ueK9oLv", "(I)V", "i8UtiT", "LQo/MY3jR$RFQ3AA8;", "wsnPLH", "()LQo/MY3jR$RFQ3AA8;", "LQo/MY3jR$MY3jR;", "q621agW", "()LQo/MY3jR$MY3jR;", "LQo/MY3jR$AAnYcst;", "mdZSo", "()LQo/MY3jR$AAnYcst;", "LIo/HicDZW;", "mandateItem", "LMj/AXWzg4r;", "defaultBank", "pRC4y", "(LIo/HicDZW;LMj/AXWzg4r;)V", "njNibPNp", "Ljava/util/ArrayList;", "hk3cm", "()Ljava/util/ArrayList;", "setDefaultOptions", "(Ljava/util/ArrayList;)V", "defaultOptions", "LHo/AAnYcst;", "vo5p9AUA", "LHo/AAnYcst;", "vZ7b2", "()LHo/AAnYcst;", "dataSourceRepository", "Lnet/one97/paytm/pluginupi/common/repository/HicDZW;", "kotlin.jvm.PlatformType", "gmzPK", "Lnet/one97/paytm/pluginupi/common/repository/HicDZW;", "getUpiProfileRepository", "()Lnet/one97/paytm/pluginupi/common/repository/HicDZW;", "upiProfileRepository", "Lip/AAnYcst;", "zYD7SXW6", "Lip/AAnYcst;", "getUpiPassbookRepository", "()Lip/AAnYcst;", "upiPassbookRepository", "Luk/AAnYcst;", "xINpNt2d", "Luk/AAnYcst;", "znIff", "()Luk/AAnYcst;", "upiRegistrationRepository", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "fdmP9GD", "Landroidx/lifecycle/AfGFIA;", "mO2eijT", "set_authorizeMandateLiveData", "(Landroidx/lifecycle/AfGFIA;)V", "_authorizeMandateLiveData", "", "vskcqLTQ", "Z", "lAA5v0F", "()Z", "lLajV96G", "(Z)V", "isPaginatedLoading", "pz7TsV", "I", "zY0gbzI", "()I", "vtWRdB6", "_pageNum", "dNE3s", "kHUok5hr", "lRish", "_isPaginationCallLoadig", "i2VlO", "fxjjp3L", "set_pageNumForPendingRequest", "_pageNumForPendingRequest", "zigsCJW", "xaBTL6e", "set_thresholdForScheduledMandate", "_thresholdForScheduledMandate", "ca3iT", "_pendingMandateData", "bBHqyf", "_scheduledMandateData", "xnFvJEz", "knowMoreBottomSheetCallback", "cOkM2", "ipoOptionsLiveData", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class PaymentsBaseViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final AfGFIA _scheduledMandateData;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public AfGFIA ipoOptionsLiveData;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final AfGFIA _pendingMandateData;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean _isPaginationCallLoadig;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public AfGFIA _authorizeMandateLiveData;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final HicDZW upiProfileRepository;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public int _pageNumForPendingRequest;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public ArrayList defaultOptions;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public int _pageNum;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final AAnYcst dataSourceRepository;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean isPaginatedLoading;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final p630uk.AAnYcst upiRegistrationRepository;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final AfGFIA knowMoreBottomSheetCallback;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final p270ip.AAnYcst upiPassbookRepository;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public int _thresholdForScheduledMandate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentsBaseViewModel(Application applicationBaseViewModel) {
        super(applicationBaseViewModel);
        Intrinsics.checkNotNullParameter(applicationBaseViewModel, "applicationBaseViewModel");
        this.defaultOptions = new ArrayList();
        AAnYcst aAnYcstAXYSYCVY = MY3jR.aXYSYCVY(applicationBaseViewModel);
        Intrinsics.checkNotNullExpressionValue(aAnYcstAXYSYCVY, "provideUpiMandateRepository(...)");
        this.dataSourceRepository = aAnYcstAXYSYCVY;
        this.upiProfileRepository = Vj.MY3jR.oZ7qYn(applicationBaseViewModel);
        this.upiPassbookRepository = MY3jR.eLbhX59K(applicationBaseViewModel);
        this.upiRegistrationRepository = Vj.MY3jR.rjljd6i(applicationBaseViewModel, null);
        this._authorizeMandateLiveData = new AfGFIA();
        this._thresholdForScheduledMandate = 18;
        this._pendingMandateData = new AfGFIA();
        this._scheduledMandateData = new AfGFIA();
        this.knowMoreBottomSheetCallback = new AfGFIA();
        this.ipoOptionsLiveData = new AfGFIA();
    }

    public static /* synthetic */ void vY04b(PaymentsBaseViewModel paymentsBaseViewModel, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchScheduledMandateList");
        }
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        paymentsBaseViewModel.ueK9oLv(i10);
    }

    /* JADX INFO: renamed from: bbHLTg0, reason: from getter */
    public final AfGFIA get_scheduledMandateData() {
        return this._scheduledMandateData;
    }

    /* JADX INFO: renamed from: fxjjp3L, reason: from getter */
    public final int get_pageNumForPendingRequest() {
        return this._pageNumForPendingRequest;
    }

    public abstract void hdY4U1I();

    /* JADX INFO: renamed from: hk3cm, reason: from getter */
    public final ArrayList getDefaultOptions() {
        return this.defaultOptions;
    }

    public abstract void i8UtiT();

    /* JADX INFO: renamed from: kHUok5hr, reason: from getter */
    public final boolean get_isPaginationCallLoadig() {
        return this._isPaginationCallLoadig;
    }

    /* JADX INFO: renamed from: lAA5v0F, reason: from getter */
    public final boolean getIsPaginatedLoading() {
        return this.isPaginatedLoading;
    }

    public final void lLajV96G(boolean z10) {
        this.isPaginatedLoading = z10;
    }

    public final void lRish(boolean z10) {
        this._isPaginationCallLoadig = z10;
    }

    /* JADX INFO: renamed from: mO2eijT, reason: from getter */
    public final AfGFIA get_authorizeMandateLiveData() {
        return this._authorizeMandateLiveData;
    }

    public abstract Qo.MY3jR.AAnYcst mdZSo();

    public abstract void n40GqHTQ();

    /* JADX INFO: renamed from: p5ixf7A, reason: from getter */
    public final AfGFIA getKnowMoreBottomSheetCallback() {
        return this.knowMoreBottomSheetCallback;
    }

    public abstract void pRC4y(MandateItem mandateItem, UpiSinglePspBankAccount defaultBank);

    /* JADX INFO: renamed from: pYrsb, reason: from getter */
    public final AfGFIA getIpoOptionsLiveData() {
        return this.ipoOptionsLiveData;
    }

    public abstract Qo.MY3jR.C0172MY3jR q621agW();

    /* JADX INFO: renamed from: t6NhO2, reason: from getter */
    public final AfGFIA get_pendingMandateData() {
        return this._pendingMandateData;
    }

    public abstract void ueK9oLv(int pageNum);

    /* JADX INFO: renamed from: vZ7b2, reason: from getter */
    public final AAnYcst getDataSourceRepository() {
        return this.dataSourceRepository;
    }

    public final void vtWRdB6(int i10) {
        this._pageNum = i10;
    }

    public abstract Qo.MY3jR.RFQ3AA8 wsnPLH();

    /* JADX INFO: renamed from: xaBTL6e, reason: from getter */
    public final int get_thresholdForScheduledMandate() {
        return this._thresholdForScheduledMandate;
    }

    /* JADX INFO: renamed from: zY0gbzI, reason: from getter */
    public final int get_pageNum() {
        return this._pageNum;
    }

    /* JADX INFO: renamed from: znIff, reason: from getter */
    public final p630uk.AAnYcst getUpiRegistrationRepository() {
        return this.upiRegistrationRepository;
    }
}
