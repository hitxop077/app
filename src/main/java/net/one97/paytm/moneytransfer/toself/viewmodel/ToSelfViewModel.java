package net.one97.paytm.moneytransfer.toself.viewmodel;

import Mj.UpiLrnDetails;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import Nf.AAnYcst;
import Nf.MY3jR;
import Nf.RFQ3AA8;
import android.app.Activity;
import android.app.Application;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.CuakH3s9;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.toself.viewmodel.ToSelfViewModel;
import net.one97.paytm.pluginupi.GU39Hcg;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0012\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0014\u0010\u0011\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\n0\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0005R,\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u001b0\u001a0\u00198\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR)\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u001b0\u001a0\u00198\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u001fR\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010&R,\u00103\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002000.\u0012\u0004\u0012\u00020\n0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Lnet/one97/paytm/moneytransfer/toself/viewmodel/ToSelfViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", CJRConstants.APP, "<init>", "(Landroid/app/Application;)V", "Landroid/app/Activity;", "activity", "Lnet/one97/paytm/pluginupi/AAnYcst;", "upiInteractionMetaInfo", "", "vY04b", "(Landroid/app/Activity;Lnet/one97/paytm/pluginupi/AAnYcst;)V", "LMj/Bv3FS;", "lrnDetails", "Lkotlin/Function1;", "LNf/AAnYcst;", "callback", "vZ7b2", "(LMj/Bv3FS;Lkotlin/jvm/functions/Function1;)V", "njNibPNp", "Landroid/app/Application;", "getApp", "()Landroid/app/Application;", "setApp", "Landroidx/lifecycle/AfGFIA;", "LGe/MY3jR;", "", "vo5p9AUA", "Landroidx/lifecycle/AfGFIA;", "get_bankUiModelList", "()Landroidx/lifecycle/AfGFIA;", "_bankUiModelList", "gmzPK", "i8UtiT", "bankUiModelList", "", "zYD7SXW6", "Z", "znIff", "()Z", "mO2eijT", "(Z)V", "isUpiUser", "xINpNt2d", "isUPIAccountListApiCalled", "Lnet/one97/paytm/pluginupi/common/utils/GMtmhHQ;", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", "LMj/U080F;", "fdmP9GD", "Lkotlin/jvm/functions/Function1;", "bankAccountListHandler", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ToSelfViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Function1 bankAccountListHandler;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final AfGFIA bankUiModelList;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Application app;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final AfGFIA _bankUiModelList;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean isUPIAccountListApiCalled;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean isUpiUser;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToSelfViewModel(Application app2) {
        super(app2);
        Intrinsics.checkNotNullParameter(app2, "app");
        this.app = app2;
        AfGFIA afGFIA = new AfGFIA();
        this._bankUiModelList = afGFIA;
        this.bankUiModelList = afGFIA;
        this.bankAccountListHandler = new Function1() { // from class: Pf.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ToSelfViewModel.n40GqHTQ(this.njNibPNp, (GMtmhHQ) obj);
            }
        };
    }

    public static final void bbHLTg0(AAnYcst aAnYcst, Function1 function1) {
        aAnYcst.setLiteItem(new MY3jR(null, Ae.AAnYcst.N1vNRFSd.SHOW_CHECK_BALANCE_SCREEN, null, 5, null));
        function1.invoke(aAnYcst);
    }

    public static final Unit hk3cm(final UpiLrnDetails upiLrnDetails, final ToSelfViewModel toSelfViewModel, final AAnYcst aAnYcst, final Function1 function1, boolean z10) {
        if (z10) {
            UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
            String accRefId = upiLrnDetails.getAccRefId();
            Intrinsics.checkNotNull(accRefId);
            upiPluginUPILiteInteractor.jAMNa31d(accRefId, new Function1() { // from class: Pf.LNd998w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ToSelfViewModel.p5ixf7A(upiLrnDetails, toSelfViewModel, aAnYcst, function1, ((Boolean) obj).booleanValue());
                }
            });
        } else {
            bbHLTg0(aAnYcst, function1);
        }
        return Unit.INSTANCE;
    }

    public static final Unit n40GqHTQ(final ToSelfViewModel toSelfViewModel, GMtmhHQ it2) {
        UpiProfileDetail upiProfileDetail;
        UpiProfileDetail upiProfileDetail2;
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2 instanceof GMtmhHQ.AAnYcst) {
            GMtmhHQ.AAnYcst aAnYcst = (GMtmhHQ.AAnYcst) it2;
            UpiRespDetails upiRespDetails = ((UpiMultiPspProfileResponse) aAnYcst.eLbhX59K()).getUpiRespDetails();
            List<UpiSinglePspBankAccount> bankAccountList = (upiRespDetails == null || (upiProfileDetail2 = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail2.getBankAccountList();
            UpiRespDetails upiRespDetails2 = ((UpiMultiPspProfileResponse) aAnYcst.eLbhX59K()).getUpiRespDetails();
            UpiLrnDetails upiLrnDetails = (upiRespDetails2 == null || (upiProfileDetail = upiRespDetails2.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getUpiLrnDetails();
            toSelfViewModel.isUPIAccountListApiCalled = true;
            final ArrayList arrayList = new ArrayList();
            if (bankAccountList != null) {
                Iterator<T> it3 = bankAccountList.iterator();
                while (it3.hasNext()) {
                    arrayList.add(RFQ3AA8.aXYSYCVY((UpiSinglePspBankAccount) it3.next()));
                }
            }
            if (arrayList.size() > 1) {
                toSelfViewModel.vZ7b2(upiLrnDetails, new Function1() { // from class: Pf.AAnYcst
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ToSelfViewModel.ueK9oLv(arrayList, toSelfViewModel, (Nf.AAnYcst) obj);
                    }
                });
            } else {
                toSelfViewModel._bankUiModelList.postValue(Ge.MY3jR.C0060MY3jR.rjljd6i(Ge.MY3jR.ivfTYNl, arrayList, false, 2, null));
            }
        } else {
            toSelfViewModel.isUPIAccountListApiCalled = true;
            toSelfViewModel._bankUiModelList.postValue(Ge.MY3jR.C0060MY3jR.ivfTYNl(Ge.MY3jR.ivfTYNl, null, false, 2, null));
        }
        return Unit.INSTANCE;
    }

    public static final Unit p5ixf7A(final UpiLrnDetails upiLrnDetails, ToSelfViewModel toSelfViewModel, final AAnYcst aAnYcst, final Function1 function1, boolean z10) {
        if (z10) {
            bbHLTg0(aAnYcst, function1);
        } else {
            UpiPluginUPILiteInteractor.eszJ2B0a.fDw2PHn(upiLrnDetails.getAccRefId(), "TPAP_MONEYTRANSFER", CuakH3s9.eszJ2B0a(toSelfViewModel), new Function1() { // from class: Pf.N1vNRFSd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ToSelfViewModel.pYrsb(aAnYcst, upiLrnDetails, function1, (String) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Unit pYrsb(AAnYcst aAnYcst, UpiLrnDetails upiLrnDetails, Function1 function1, String str) {
        if (str == null || str.length() == 0) {
            bbHLTg0(aAnYcst, function1);
        } else {
            aAnYcst.setLiteItem(new MY3jR(upiLrnDetails.getAccRefId(), Ae.AAnYcst.N1vNRFSd.SHOW_LITE_BALANCE_SCREEN, str));
            function1.invoke(aAnYcst);
        }
        return Unit.INSTANCE;
    }

    public static final void t6NhO2(AAnYcst aAnYcst, Function1 function1) {
        aAnYcst.setLiteItem(new MY3jR(null, Ae.AAnYcst.N1vNRFSd.SHOW_ACTIVATE_LITE_SCREEN, null, 5, null));
        function1.invoke(aAnYcst);
    }

    public static final Unit ueK9oLv(ArrayList arrayList, ToSelfViewModel toSelfViewModel, AAnYcst aAnYcst) {
        if (aAnYcst != null) {
            arrayList.add(aAnYcst);
        }
        arrayList.add(RFQ3AA8.eszJ2B0a());
        toSelfViewModel._bankUiModelList.postValue(Ge.MY3jR.C0060MY3jR.rjljd6i(Ge.MY3jR.ivfTYNl, arrayList, false, 2, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: i8UtiT, reason: from getter */
    public final AfGFIA getBankUiModelList() {
        return this.bankUiModelList;
    }

    public final void mO2eijT(boolean z10) {
        this.isUpiUser = z10;
    }

    public final void vY04b(Activity activity, net.one97.paytm.pluginupi.AAnYcst upiInteractionMetaInfo) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(upiInteractionMetaInfo, "upiInteractionMetaInfo");
        this._bankUiModelList.postValue(Ge.MY3jR.C0060MY3jR.dUI84(Ge.MY3jR.ivfTYNl, false, 1, null));
        GU39Hcg.eszJ2B0a.sMxPLer(activity, upiInteractionMetaInfo, this.bankAccountListHandler);
    }

    public final void vZ7b2(final UpiLrnDetails lrnDetails, final Function1 callback) {
        String accRefId;
        Intrinsics.checkNotNullParameter(callback, "callback");
        final AAnYcst aAnYcst = new AAnYcst(null, null, null, null, null, null, null, false, null, 4, null, 1535, null);
        aAnYcst.setBankLogoUrl(UhFXwfhx.pOWyalWZ.q1ORKN().nQhc4EwB());
        aAnYcst.setAccRefId(lrnDetails != null ? lrnDetails.getAccRefId() : null);
        if (lrnDetails == null || (accRefId = lrnDetails.getAccRefId()) == null || accRefId.length() == 0) {
            t6NhO2(aAnYcst, callback);
        } else if (Intrinsics.areEqual(lrnDetails.getStatus(), "ACTIVE") || Intrinsics.areEqual(lrnDetails.getStatus(), "EXPIRED_PENDING")) {
            UpiPluginUPILiteInteractor.eszJ2B0a.hdY4U1I(lrnDetails.getAccRefId(), new Function1() { // from class: Pf.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ToSelfViewModel.hk3cm(lrnDetails, this, aAnYcst, callback, ((Boolean) obj).booleanValue());
                }
            });
        } else {
            t6NhO2(aAnYcst, callback);
        }
    }

    /* JADX INFO: renamed from: znIff, reason: from getter */
    public final boolean getIsUpiUser() {
        return this.isUpiUser;
    }
}
