package net.one97.paytm.moneytransfer.toself.viewmodel;

import Ae.AAnYcst;
import Vn.PYiNAdIe;
import Vn.ZbNvtLI;
import android.app.Application;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.cllibsdk.analytics.AnalyticsBaseViewModel;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\nJ\u001d\u0010\u0016\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u000fJ\u001d\u0010\u0017\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u000fJ!\u0010\u001b\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u0011J\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u0011J\r\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010\u0011¨\u0006 "}, d2 = {"Lnet/one97/paytm/moneytransfer/toself/viewmodel/ToSelfAnalyticsViewModel;", "Lnet/one97/paytm/cllibsdk/analytics/AnalyticsBaseViewModel;", "Landroid/app/Application;", CJRConstants.APP, "<init>", "(Landroid/app/Application;)V", "", "noOfBanks", "", "hk3cm", "(I)V", "", Constants.EVENTS_BANK_NAME, "indexOfSelectedBank", "i8UtiT", "(Ljava/lang/String;I)V", "pRC4y", "()V", "typeOfBack", "q621agW", "(Ljava/lang/String;)V", "hdY4U1I", "mdZSo", "wsnPLH", "LAe/AAnYcst$N1vNRFSd;", "toSelfUpiLiteState", "liteBalance", "vY04b", "(LAe/AAnYcst$N1vNRFSd;Ljava/lang/String;)V", "ueK9oLv", "n40GqHTQ", "vZ7b2", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToSelfAnalyticsViewModel extends AnalyticsBaseViewModel {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AAnYcst.N1vNRFSd.values().length];
            try {
                iArr[AAnYcst.N1vNRFSd.SHOW_ACTIVATE_LITE_SCREEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AAnYcst.N1vNRFSd.SHOW_LITE_BALANCE_SCREEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AAnYcst.N1vNRFSd.SHOW_CHECK_BALANCE_SCREEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToSelfAnalyticsViewModel(Application app2) {
        super(app2);
        Intrinsics.checkNotNullParameter(app2, "app");
    }

    public final void hdY4U1I(int noOfBanks) {
        if (noOfBanks > 1) {
            noOfBanks--;
        }
        getEventBuilder("AddBankClickedEvent").category(getCategory()).screenName(getScreenName()).action(ZbNvtLI.eszJ2B0a.nOrgi2F4()).label(1, String.valueOf(noOfBanks)).logMoneyTransferEvent(getContext());
    }

    public final void hk3cm(int noOfBanks) {
        if (noOfBanks > 1) {
            noOfBanks--;
        }
        getEventBuilder("SelfScreenLoadEvent").category(getCategory()).screenName(getScreenName()).action(ZbNvtLI.eszJ2B0a.vrMnTL()).label(1, String.valueOf(noOfBanks)).label(3, "").label(4, "p2p::self").logMoneyTransferEvent(getContext());
    }

    public final void i8UtiT(String bankName, int indexOfSelectedBank) {
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        getEventBuilder("ProceedClickEvent").category(getCategory()).screenName(getScreenName()).action(ZbNvtLI.eszJ2B0a.bSWlk2Z()).label(1, bankName).label(2, String.valueOf(indexOfSelectedBank + 1)).logMoneyTransferEvent(getContext());
    }

    public final void mdZSo(String bankName, int indexOfSelectedBank) {
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        getEventBuilder("CheckBalanceClickedEvent").category(getCategory()).screenName(getScreenName()).action(ZbNvtLI.eszJ2B0a.g4wJm()).label(1, bankName).label(2, String.valueOf(indexOfSelectedBank + 1)).logMoneyTransferEvent(getContext());
    }

    public final void n40GqHTQ() {
        getEventBuilder("Click on UPI Lite check balance CTA").category(getCategory()).screenName(getScreenName()).action(ZbNvtLI.eszJ2B0a.twGkNBv()).logMoneyTransferEvent(getContext());
    }

    public final void pRC4y() {
        getEventBuilder("HelpClickedEvent").category(getCategory()).screenName(getScreenName()).action(ZbNvtLI.eszJ2B0a.ahcAgsxX()).logMoneyTransferEvent(getContext());
    }

    public final void q621agW(String typeOfBack) {
        Intrinsics.checkNotNullParameter(typeOfBack, "typeOfBack");
        getEventBuilder("BackClickedEvent").category(getCategory()).screenName(getScreenName()).action(ZbNvtLI.eszJ2B0a.rQM0RBQ1()).label(1, typeOfBack).logMoneyTransferEvent(getContext());
    }

    public final void ueK9oLv() {
        getEventBuilder("when you click on upi lite and land on upi lite  H5 page").category(getCategory()).screenName(getScreenName()).action(ZbNvtLI.eszJ2B0a.gz0McJW()).logMoneyTransferEvent(getContext());
    }

    public final void vY04b(AAnYcst.N1vNRFSd toSelfUpiLiteState, String liteBalance) {
        String strG51I2wZE;
        int i10 = toSelfUpiLiteState == null ? -1 : MY3jR.eszJ2B0a[toSelfUpiLiteState.ordinal()];
        if (i10 == 1) {
            strG51I2wZE = PYiNAdIe.eszJ2B0a.g51I2wZE();
        } else if (i10 != 2) {
            strG51I2wZE = i10 != 3 ? null : PYiNAdIe.eszJ2B0a.fZ00kz();
        } else {
            strG51I2wZE = PYiNAdIe.eszJ2B0a.rgYE3AU();
        }
        AnalyticsEventBuilder analyticsEventBuilderLabel = getEventBuilder("Event UPI Lite widget is visible").category(getCategory()).screenName(getScreenName()).action(ZbNvtLI.eszJ2B0a.fwqBfA()).label(1, strG51I2wZE);
        Pair pairSVizei = UpiUtilsKT.eszJ2B0a.sVizei(liteBalance);
        analyticsEventBuilderLabel.label(2, pairSVizei != null ? (String) pairSVizei.getFirst() : null).logMoneyTransferEvent(getContext());
    }

    public final void vZ7b2() {
        getEventBuilder("ThreeDotsClickedEvent").category(getCategory()).screenName(getScreenName()).action(ZbNvtLI.eszJ2B0a.tRWwZ1()).logMoneyTransferEvent(getContext());
    }

    public final void wsnPLH(String bankName, int indexOfSelectedBank) {
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        getEventBuilder("BalanceShownEvent").category(getCategory()).screenName(getScreenName()).action(ZbNvtLI.eszJ2B0a.ndr3tYv()).label(1, bankName).label(2, String.valueOf(indexOfSelectedBank + 1)).logMoneyTransferEvent(getContext());
    }
}
