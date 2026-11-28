package net.one97.paytm.upi.transaction.mandate.p2p;

import Hj.HicDZW;
import Hj.RFQ3AA8;
import Hj.W7Cnq5;
import Mj.UpiBankPspDetail;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.GU39Hcg;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;
import net.one97.paytm.upi.transaction.mandate.p2p.CreateMandateViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\f¢\u0006\u0004\b(\u0010\u000eJ\r\u0010)\u001a\u00020\u0013¢\u0006\u0004\b)\u0010*J-\u00101\u001a\u0002002\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020\f2\u0006\u0010/\u001a\u00020\f¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u0016¢\u0006\u0004\b4\u00105J\u0015\u00106\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u0016¢\u0006\u0004\b6\u00105J\u0015\u00107\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u0016¢\u0006\u0004\b7\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\"\u0010?\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010\u000e\"\u0004\b=\u0010>R$\u0010F\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010M\u001a\u00020G2\u0006\u0010H\u001a\u00020G8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR$\u0010S\u001a\u00020N2\u0006\u0010H\u001a\u00020N8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR$\u0010Y\u001a\u00020T2\u0006\u0010H\u001a\u00020T8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\"\u0010_\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u00105R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020G0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020N0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020T0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010m\u001a\u00020j8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010lR$\u0010p\u001a\u00020\f2\u0006\u0010H\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bn\u0010;\u001a\u0004\bo\u0010\u000eR$\u0010s\u001a\u00020\f2\u0006\u0010H\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bq\u0010;\u001a\u0004\br\u0010\u000eR \u0010x\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130u0t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010z\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010AR0\u0010~\u001a\b\u0012\u0004\u0012\u00020\"0!2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0006@BX\u0086.¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010$R\u0017\u0010\u0080\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010;R!\u0010\u0084\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130u0\u0081\u00018F¢\u0006\b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0013\u0010\u0086\u0001\u001a\u00020\"8F¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010CR\u0019\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\"0!8F¢\u0006\u0007\u001a\u0005\b\u0087\u0001\u0010$¨\u0006\u0089\u0001"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/p2p/CreateMandateViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/pluginupi/common/repository/GU39Hcg;", "upiProfileRepository", "<init>", "(Lnet/one97/paytm/pluginupi/common/repository/GU39Hcg;)V", "Lnet/one97/paytm/pluginupi/AAnYcst;", "lLajV96G", "()Lnet/one97/paytm/pluginupi/AAnYcst;", "Ljava/util/Calendar;", "ueK9oLv", "()Ljava/util/Calendar;", "", "mO2eijT", "()Ljava/lang/String;", "znIff", "bbHLTg0", "Landroid/app/Activity;", "activity", "", "wsnPLH", "(Landroid/app/Activity;)V", "", "year", "month", "dayOfMonth", "LHj/RFQ3AA8;", "mandateDateType", "i8UtiT", "(IIILHj/RFQ3AA8;)Ljava/lang/String;", "", "pYrsb", "()J", "", "LMj/AXWzg4r;", "n40GqHTQ", "()Ljava/util/List;", "", "rOicYIrx", "()Z", "p5ixf7A", "q621agW", "()V", "Landroid/content/Context;", "context", "amount", SDKConstants.PAYEE_VPA, "payeeName", "LOo/MY3jR$MY3jR;", "hk3cm", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LOo/MY3jR$MY3jR;", "index", "cS1hSU", "(I)V", "hOufK", "aaT6EaG", "njNibPNp", "Lnet/one97/paytm/pluginupi/common/repository/GU39Hcg;", "vo5p9AUA", "Ljava/lang/String;", "getAmountRule", "dQccS3", "(Ljava/lang/String;)V", "amountRule", "gmzPK", "LMj/AXWzg4r;", "vY04b", "()LMj/AXWzg4r;", "rGuJugJ", "(LMj/AXWzg4r;)V", "currentSelectedBank", "LHj/GU39Hcg;", "value", "zYD7SXW6", "LHj/GU39Hcg;", "fxjjp3L", "()LHj/GU39Hcg;", "selectedPaymentFrequency", "LHj/HicDZW;", "xINpNt2d", "LHj/HicDZW;", "xaBTL6e", "()LHj/HicDZW;", "selectedPaymentSchedule", "LHj/W7Cnq5;", "fdmP9GD", "LHj/W7Cnq5;", "kHUok5hr", "()LHj/W7Cnq5;", "selectedMandateMode", "vskcqLTQ", "I", "zY0gbzI", "()I", "m8rcW6", "selectedPaymentDayIndex", "", "pz7TsV", "[LHj/GU39Hcg;", "paymentFrequencyArray", "dNE3s", "[LHj/HicDZW;", "paymentScheduleArray", "i2VlO", "[LHj/W7Cnq5;", "mandateTypeArray", "LMj/U080F;", "zigsCJW", "LMj/U080F;", "profileResponse", "ca3iT", "vtWRdB6", "validityStartDate", "bBHqyf", "lRish", "validityEndDate", "Landroidx/lifecycle/AfGFIA;", "LHo/MY3jR;", "xnFvJEz", "Landroidx/lifecycle/AfGFIA;", "_bankLiveData", "cOkM2", "_primaryBank", "sRtu3PUY", "Ljava/util/List;", "lAA5v0F", "UpiDefaultBankMappedList", "ytgMq", "vpa", "Landroidx/lifecycle/ZKBAd;", "pRC4y", "()Landroidx/lifecycle/ZKBAd;", "bankLiveData", "t6NhO2", "primaryBank", "vZ7b2", "getAllBanks", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CreateMandateViewModel extends Q5YIo {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public String validityEndDate;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public UpiSinglePspBankAccount _primaryBank;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String validityStartDate;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final HicDZW[] paymentScheduleArray;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public W7Cnq5 selectedMandateMode;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public UpiSinglePspBankAccount currentSelectedBank;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final W7Cnq5[] mandateTypeArray;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final GU39Hcg upiProfileRepository;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Hj.GU39Hcg[] paymentFrequencyArray;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public List UpiDefaultBankMappedList;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String amountRule;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public int selectedPaymentDayIndex;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public HicDZW selectedPaymentSchedule;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final AfGFIA _bankLiveData;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public String vpa;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Hj.GU39Hcg selectedPaymentFrequency;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public UpiMultiPspProfileResponse profileResponse;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RFQ3AA8.values().length];
            try {
                iArr[RFQ3AA8.START_DATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RFQ3AA8.END_DATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[Hj.GU39Hcg.values().length];
            try {
                iArr2[Hj.GU39Hcg.MONTHLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Hj.GU39Hcg.DAILY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Hj.GU39Hcg.WEEKLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Hj.GU39Hcg.FORTNIGHTLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Hj.GU39Hcg.BIMONTHLY.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[Hj.GU39Hcg.QUARTERLY.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[Hj.GU39Hcg.HALF_YEARLY.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[Hj.GU39Hcg.YEARLY.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            aXYSYCVY = iArr2;
        }
    }

    public CreateMandateViewModel(GU39Hcg upiProfileRepository) {
        Intrinsics.checkNotNullParameter(upiProfileRepository, "upiProfileRepository");
        this.upiProfileRepository = upiProfileRepository;
        this.amountRule = "EXACT";
        this.selectedPaymentFrequency = Hj.GU39Hcg.MONTHLY;
        this.selectedPaymentSchedule = HicDZW.ON;
        this.selectedMandateMode = W7Cnq5.RECURRING;
        this.selectedPaymentDayIndex = -1;
        this.paymentFrequencyArray = Hj.GU39Hcg.values();
        this.paymentScheduleArray = HicDZW.values();
        this.mandateTypeArray = W7Cnq5.values();
        this.validityStartDate = "";
        this.validityEndDate = "";
        this._bankLiveData = new AfGFIA();
        this.vpa = "";
    }

    private final net.one97.paytm.pluginupi.AAnYcst lLajV96G() {
        return new net.one97.paytm.pluginupi.AAnYcst("Mandate", "CreateMandateFlow", "TPAP_MONEYTRANSFER", "Mandate", null, null, 48, null);
    }

    public static final Unit mdZSo(CreateMandateViewModel createMandateViewModel, GMtmhHQ it2) {
        UpiProfileDetail upiProfileDetail;
        UpiSinglePspBankAccount primaryInstrument;
        String vpa;
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2 instanceof GMtmhHQ.MY3jR) {
            createMandateViewModel._bankLiveData.setValue(Ho.MY3jR.C0074MY3jR.eLbhX59K(Ho.MY3jR.ivfTYNl, (N1vNRFSd) ((GMtmhHQ.MY3jR) it2).eLbhX59K(), false, 2, null));
            return Unit.INSTANCE;
        }
        if (it2 instanceof GMtmhHQ.AAnYcst) {
            UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) ((GMtmhHQ.AAnYcst) it2).eLbhX59K();
            createMandateViewModel.profileResponse = upiMultiPspProfileResponse;
            UpiRespDetails upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails();
            if (upiRespDetails != null && (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) != null && (primaryInstrument = upiProfileDetail.getPrimaryInstrument()) != null) {
                createMandateViewModel._primaryBank = primaryInstrument;
                UpiBankPspDetail pspLinkedAccount = primaryInstrument.getPspLinkedAccount();
                if (pspLinkedAccount == null || (vpa = pspLinkedAccount.getVpa()) == null) {
                    vpa = "";
                }
                createMandateViewModel.vpa = vpa;
                createMandateViewModel._bankLiveData.setValue(Ho.MY3jR.C0074MY3jR.dUI84(Ho.MY3jR.ivfTYNl, Unit.INSTANCE, false, 2, null));
            }
        }
        return Unit.INSTANCE;
    }

    public final void aaT6EaG(int index) {
        this.selectedMandateMode = this.mandateTypeArray[index];
    }

    public final String bbHLTg0() {
        if (this.selectedMandateMode == W7Cnq5.RECURRING) {
            return this.selectedPaymentFrequency.getValue();
        }
        return null;
    }

    public final void cS1hSU(int index) {
        this.selectedPaymentFrequency = this.paymentFrequencyArray[index];
    }

    public final void dQccS3(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.amountRule = str;
    }

    /* JADX INFO: renamed from: fxjjp3L, reason: from getter */
    public final Hj.GU39Hcg getSelectedPaymentFrequency() {
        return this.selectedPaymentFrequency;
    }

    public final void hOufK(int index) {
        this.selectedPaymentSchedule = this.paymentScheduleArray[index];
    }

    public final Oo.MY3jR.C0149MY3jR hk3cm(Context context, String amount, String payeeVpa, String payeeName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(payeeVpa, "payeeVpa");
        Intrinsics.checkNotNullParameter(payeeName, "payeeName");
        String str = this.validityStartDate;
        String str2 = this.validityEndDate;
        String str3 = this.amountRule;
        String strBbHLTg0 = bbHLTg0();
        String strZnIff = znIff();
        String strMO2eijT = mO2eijT();
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.currentSelectedBank;
        Intrinsics.checkNotNull(upiSinglePspBankAccount);
        return new Oo.MY3jR.C0149MY3jR(context, new Bo.AAnYcst(payeeVpa, payeeName, amount, str, str2, "", "", str3, strBbHLTg0, strZnIff, strMO2eijT, "", "", "", "", upiSinglePspBankAccount.getDerivedAccRefId(), "", null, null, null, null, null, null, null, "", null, "", SDKConstants.P2M, "", null, null, false, null, null, null, false, "", -2137128960, 15, null), false);
    }

    public final String i8UtiT(int year, int month, int dayOfMonth, RFQ3AA8 mandateDateType) {
        Intrinsics.checkNotNullParameter(mandateDateType, "mandateDateType");
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, year);
        calendar.set(2, month);
        calendar.set(5, dayOfMonth);
        String str = new SimpleDateFormat("ddMMyyyy", Locale.getDefault()).format(Long.valueOf(calendar.getTimeInMillis()));
        int i10 = MY3jR.eszJ2B0a[mandateDateType.ordinal()];
        if (i10 == 1) {
            this.validityStartDate = str;
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.validityEndDate = str;
        }
        String str2 = new SimpleDateFormat("dd MMM''yy", Locale.getDefault()).format(Long.valueOf(calendar.getTimeInMillis()));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    /* JADX INFO: renamed from: kHUok5hr, reason: from getter */
    public final W7Cnq5 getSelectedMandateMode() {
        return this.selectedMandateMode;
    }

    public final List lAA5v0F() {
        List list = this.UpiDefaultBankMappedList;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("UpiDefaultBankMappedList");
        return null;
    }

    /* JADX INFO: renamed from: lRish, reason: from getter */
    public final String getValidityEndDate() {
        return this.validityEndDate;
    }

    public final void m8rcW6(int i10) {
        this.selectedPaymentDayIndex = i10;
    }

    public final String mO2eijT() {
        if (this.selectedMandateMode == W7Cnq5.RECURRING) {
            return this.selectedPaymentSchedule.getValue();
        }
        return null;
    }

    public final List n40GqHTQ() {
        ArrayList<String> bankAccountFeatureList;
        ArrayList<String> bankAccountFeatureList2;
        if (this.selectedMandateMode == W7Cnq5.RECURRING) {
            List listVZ7b2 = vZ7b2();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listVZ7b2) {
                UpiBankPspDetail pspLinkedAccount = ((UpiSinglePspBankAccount) obj).getPspLinkedAccount();
                if ((pspLinkedAccount == null || (bankAccountFeatureList2 = pspLinkedAccount.getBankAccountFeatureList()) == null) ? false : bankAccountFeatureList2.contains("SUBSCRIPTION")) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        List listLAA5v0F = lAA5v0F();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listLAA5v0F) {
            UpiBankPspDetail pspLinkedAccount2 = ((UpiSinglePspBankAccount) obj2).getPspLinkedAccount();
            if ((pspLinkedAccount2 == null || (bankAccountFeatureList = pspLinkedAccount2.getBankAccountFeatureList()) == null) ? false : bankAccountFeatureList.contains("OTM")) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    public final String p5ixf7A() {
        return this.selectedMandateMode == W7Cnq5.RECURRING ? "SUBSCRIPTION" : "OTM";
    }

    public final ZKBAd pRC4y() {
        return this._bankLiveData;
    }

    public final long pYrsb() throws ParseException {
        switch (MY3jR.aXYSYCVY[this.selectedPaymentFrequency.ordinal()]) {
            case 1:
                Calendar calendarUeK9oLv = ueK9oLv();
                calendarUeK9oLv.add(2, 1);
                return calendarUeK9oLv.getTimeInMillis();
            case 2:
                Calendar calendarUeK9oLv2 = ueK9oLv();
                calendarUeK9oLv2.add(5, 1);
                return calendarUeK9oLv2.getTimeInMillis();
            case 3:
                Calendar calendarUeK9oLv3 = ueK9oLv();
                calendarUeK9oLv3.add(5, 7);
                return calendarUeK9oLv3.getTimeInMillis();
            case 4:
                Calendar calendarUeK9oLv4 = ueK9oLv();
                calendarUeK9oLv4.add(5, 15);
                return calendarUeK9oLv4.getTimeInMillis();
            case 5:
                Calendar calendarUeK9oLv5 = ueK9oLv();
                calendarUeK9oLv5.add(2, 2);
                return calendarUeK9oLv5.getTimeInMillis();
            case 6:
                Calendar calendarUeK9oLv6 = ueK9oLv();
                calendarUeK9oLv6.add(2, 3);
                return calendarUeK9oLv6.getTimeInMillis();
            case 7:
                Calendar calendarUeK9oLv7 = ueK9oLv();
                calendarUeK9oLv7.add(2, 6);
                return calendarUeK9oLv7.getTimeInMillis();
            case 8:
                Calendar calendarUeK9oLv8 = ueK9oLv();
                calendarUeK9oLv8.add(1, 1);
                return calendarUeK9oLv8.getTimeInMillis();
            default:
                throw new IllegalStateException();
        }
    }

    public final void q621agW() {
        this.validityEndDate = "";
    }

    public final void rGuJugJ(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        this.currentSelectedBank = upiSinglePspBankAccount;
    }

    public final boolean rOicYIrx() {
        return this.UpiDefaultBankMappedList != null;
    }

    public final UpiSinglePspBankAccount t6NhO2() {
        UpiSinglePspBankAccount upiSinglePspBankAccount = this._primaryBank;
        if (upiSinglePspBankAccount != null) {
            return upiSinglePspBankAccount;
        }
        Intrinsics.throwUninitializedPropertyAccessException("_primaryBank");
        return null;
    }

    public final Calendar ueK9oLv() throws ParseException {
        Date date = new SimpleDateFormat("ddMMyyyy", Locale.getDefault()).parse(this.validityStartDate);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Intrinsics.checkNotNull(calendar);
        return calendar;
    }

    /* JADX INFO: renamed from: vY04b, reason: from getter */
    public final UpiSinglePspBankAccount getCurrentSelectedBank() {
        return this.currentSelectedBank;
    }

    public final List vZ7b2() {
        UpiProfileDetail upiProfileDetail;
        List<UpiSinglePspBankAccount> bankAccountList;
        UpiMultiPspProfileResponse upiMultiPspProfileResponse = this.profileResponse;
        if (upiMultiPspProfileResponse == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileResponse");
            upiMultiPspProfileResponse = null;
        }
        UpiRespDetails upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails();
        return (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null || (bankAccountList = upiProfileDetail.getBankAccountList()) == null) ? CollectionsKt.emptyList() : bankAccountList;
    }

    /* JADX INFO: renamed from: vtWRdB6, reason: from getter */
    public final String getValidityStartDate() {
        return this.validityStartDate;
    }

    public final void wsnPLH(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this._bankLiveData.setValue(Ho.MY3jR.C0074MY3jR.ivfTYNl(Ho.MY3jR.ivfTYNl, false, 1, null));
        net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.sMxPLer(activity, lLajV96G(), new Function1() { // from class: To.O5Z56VT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreateMandateViewModel.mdZSo(this.njNibPNp, (GMtmhHQ) obj);
            }
        });
    }

    /* JADX INFO: renamed from: xaBTL6e, reason: from getter */
    public final HicDZW getSelectedPaymentSchedule() {
        return this.selectedPaymentSchedule;
    }

    /* JADX INFO: renamed from: zY0gbzI, reason: from getter */
    public final int getSelectedPaymentDayIndex() {
        return this.selectedPaymentDayIndex;
    }

    public final String znIff() {
        if (this.selectedMandateMode == W7Cnq5.RECURRING) {
            return String.valueOf(this.selectedPaymentDayIndex);
        }
        return null;
    }
}
