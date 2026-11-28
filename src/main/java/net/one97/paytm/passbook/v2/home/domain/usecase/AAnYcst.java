package net.one97.paytm.passbook.v2.home.domain.usecase;

import Mj.UpiBankPspDetail;
import Mj.UpiCircleDetails;
import Mj.UpiCircleMetaDetails;
import Mj.UpiCircleSecondaryAccountDetail;
import Mj.UpiLrnDetails;
import Mj.UpiMultiPspBankAccount;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import android.content.Context;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.passbook.Gyx10a;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.RNKsLmd;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.storefront.utils.SFConstants;
import p537ri.Category;
import p537ri.Desc;
import p537ri.Info;
import p537ri.Instrument;
import p537ri.Meta;
import p537ri.PassbookAccountsV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst implements net.one97.paytm.passbook.v2.home.domain.usecase.MY3jR {
    public final GTMLoader aXYSYCVY;
    public final N1vNRFSd eLbhX59K;
    public final Context eszJ2B0a;

    /* JADX INFO: renamed from: net.one97.paytm.passbook.v2.home.domain.usecase.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1796AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C1796AAnYcst(Continuation<? super C1796AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.oZ7qYn(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ UpiMultiPspProfileResponse $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(UpiMultiPspProfileResponse upiMultiPspProfileResponse, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$data = upiMultiPspProfileResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new LNd998w(this.$data, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AAnYcst aAnYcst = AAnYcst.this;
                UpiMultiPspProfileResponse upiMultiPspProfileResponse = this.$data;
                this.label = 1;
                obj = aAnYcst.zPJpxWz(upiMultiPspProfileResponse, this);
                if (obj != coroutine_suspended) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            N1vNRFSd n1vNRFSd = AAnYcst.this.eLbhX59K;
            this.label = 2;
            Object objEszJ2B0a = n1vNRFSd.eszJ2B0a((p597th.AAnYcst) obj, this);
            return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super p658vi.N1vNRFSd> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[net.one97.paytm.passbook.v2.util.N1vNRFSd.values().length];
            try {
                iArr[net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_LITE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_LITE_RELINK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_LITE_REACTIVATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_BANK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_RELINK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_CREDIT_RELINK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_CREDIT_LINE_RELINK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_SET_PIN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_CREDIT_LINE_POSTPAID.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_CREDIT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_CREDIT_LINE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_CREDIT_SET_PIN.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_CREDIT_LINE_SET_PIN.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.zPJpxWz(null, this);
        }
    }

    public AAnYcst(Context appContext, GTMLoader gtmLoader, N1vNRFSd handleResponseUseCase) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(gtmLoader, "gtmLoader");
        Intrinsics.checkNotNullParameter(handleResponseUseCase, "handleResponseUseCase");
        this.eszJ2B0a = appContext;
        this.aXYSYCVY = gtmLoader;
        this.eLbhX59K = handleResponseUseCase;
    }

    public static /* synthetic */ String uTIfLNK0(AAnYcst aAnYcst, int i10, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        return aAnYcst.q1ORKN(i10, str);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a4  */
    public final Instrument dUI84(UpiMultiPspBankAccount upiMultiPspBankAccount) {
        net.one97.paytm.passbook.v2.util.N1vNRFSd n1vNRFSd;
        Desc desc;
        Desc desc2;
        String strUTIfLNK0;
        String strKHUok5hr;
        String str;
        String strQ1ORKN;
        boolean zUYRSwDm = uYRSwDm(upiMultiPspBankAccount.getPspWiseLinkedDetails());
        Boolean boolIsPostpaidUser = upiMultiPspBankAccount.isPostpaidUser();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolIsPostpaidUser, bool)) {
            n1vNRFSd = net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_CREDIT_LINE_POSTPAID;
        } else if (zUYRSwDm && Intrinsics.areEqual(upiMultiPspBankAccount.isUpiCreditLine(), bool)) {
            n1vNRFSd = net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_CREDIT_LINE_RELINK;
        } else if (zUYRSwDm && Intrinsics.areEqual(upiMultiPspBankAccount.getAccountType(), "CREDIT")) {
            n1vNRFSd = net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_CREDIT_RELINK;
        } else if (zUYRSwDm) {
            n1vNRFSd = net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_RELINK;
        } else {
            UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
            if (upiUtilsKT.qCP0O(upiMultiPspBankAccount) && Intrinsics.areEqual(upiMultiPspBankAccount.isUpiCreditLine(), bool)) {
                n1vNRFSd = net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_CREDIT_LINE;
            } else if (upiUtilsKT.qCP0O(upiMultiPspBankAccount) && Intrinsics.areEqual(upiMultiPspBankAccount.getAccountType(), "CREDIT")) {
                n1vNRFSd = net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_CREDIT;
            } else if (upiUtilsKT.qCP0O(upiMultiPspBankAccount)) {
                n1vNRFSd = net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_BANK;
            } else if (Intrinsics.areEqual(upiMultiPspBankAccount.isUpiCreditLine(), bool)) {
                n1vNRFSd = net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_CREDIT_LINE_SET_PIN;
            } else {
                n1vNRFSd = Intrinsics.areEqual(upiMultiPspBankAccount.getAccountType(), "CREDIT") ? net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_CREDIT_SET_PIN : net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_SET_PIN;
            }
        }
        int[] iArr = MY3jR.eszJ2B0a;
        int i10 = iArr[n1vNRFSd.ordinal()];
        if (i10 != 4) {
            if (i10 == 5) {
                desc2 = new Desc(null, null, uTIfLNK0(this, Gyx10a.pb_fb_relink_bank, null, 2, null), SFConstants.TEXT_FORMAT, 3, null);
            } else if (i10 == 6) {
                desc2 = new Desc(null, null, uTIfLNK0(this, Gyx10a.pb_fb_relink_cc, null, 2, null), SFConstants.TEXT_FORMAT, 3, null);
            } else if (i10 != 7) {
                desc2 = null;
            } else {
                desc = new Desc(null, null, uTIfLNK0(this, Gyx10a.pb_fb_relink_cl, null, 2, null), SFConstants.TEXT_FORMAT, 3, null);
                desc2 = desc;
            }
        } else if (RNKsLmd.eszJ2B0a.hFmLjv(upiMultiPspBankAccount.getIfsc()) || !this.aXYSYCVY.nuVNgEgU()) {
            desc2 = null;
        } else {
            desc = new Desc(null, this.aXYSYCVY.ivfTYNl() + upiMultiPspBankAccount.getPrefferedAccRefId(), uTIfLNK0(this, Gyx10a.pb_fb_add_money, null, 2, null), "BUTTON", 1, null);
            desc2 = desc;
        }
        int i11 = iArr[n1vNRFSd.ordinal()];
        String str2 = (i11 == 4 || i11 == 5 || i11 == 8) ? "2" : "6";
        switch (iArr[n1vNRFSd.ordinal()]) {
            case 4:
                strUTIfLNK0 = uTIfLNK0(this, Gyx10a.pb_fb_check_balance, null, 2, null);
                break;
            case 5:
            case 6:
            case 7:
                strUTIfLNK0 = uTIfLNK0(this, Gyx10a.pb_fb_link_now, null, 2, null);
                break;
            case 8:
            default:
                strUTIfLNK0 = uTIfLNK0(this, Gyx10a.pb_fb_set_pin, null, 2, null);
                break;
            case 9:
            case 10:
            case 11:
                strUTIfLNK0 = uTIfLNK0(this, Gyx10a.pb_fb_check_limit, null, 2, null);
                break;
        }
        int i12 = iArr[n1vNRFSd.ordinal()];
        if (i12 == 5) {
            strKHUok5hr = this.aXYSYCVY.kHUok5hr();
        } else if (i12 == 6) {
            strKHUok5hr = this.aXYSYCVY.vY04b();
        } else if (i12 == 7) {
            strKHUok5hr = this.aXYSYCVY.i8UtiT();
        } else if (i12 == 8 || i12 == 12 || i12 == 13) {
            strKHUok5hr = "paytmmp://upi?featuretype=resetPin&source=Passbook&flowName=SetPin&ac=" + upiMultiPspBankAccount.getPrefferedAccRefId();
        } else {
            strKHUok5hr = null;
        }
        int i13 = iArr[n1vNRFSd.ordinal()];
        if (i13 != 4) {
            switch (i13) {
                case 9:
                case 11:
                    str = "UPI_CREDIT_LINE_CHECK_LIMIT";
                    break;
                case 10:
                    str = "UPI_CREDIT_CHECK_LIMIT";
                    break;
                default:
                    str = null;
                    break;
            }
        } else {
            str = CJRConstants.UPI_CHECK_BALANCE;
        }
        Info info = new Info(str, strKHUok5hr, strUTIfLNK0, "BUTTON");
        int i14 = (n1vNRFSd == net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_BANK || n1vNRFSd == net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_CREDIT || n1vNRFSd == net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_CREDIT_LINE_POSTPAID) ? 1 : 0;
        String displayBankName = upiMultiPspBankAccount.getDisplayBankName();
        if (displayBankName == null || StringsKt.isBlank(displayBankName)) {
            displayBankName = null;
        }
        if (!this.aXYSYCVY.jG8vLKI() || displayBankName == null) {
            displayBankName = upiMultiPspBankAccount.getBank();
        }
        String strU4hrVG5i = "";
        switch (iArr[n1vNRFSd.ordinal()]) {
            case 4:
            case 5:
            case 8:
                int i15 = Gyx10a.pb_fb_ac_no;
                String maskedAccountNumber = upiMultiPspBankAccount.getMaskedAccountNumber();
                strQ1ORKN = q1ORKN(i15, maskedAccountNumber != null ? StringsKt.takeLast(maskedAccountNumber, 4) : null);
                break;
            case 6:
            case 10:
            case 12:
                int i16 = Gyx10a.pb_fb_cc_ending;
                String maskedAccountNumber2 = upiMultiPspBankAccount.getMaskedAccountNumber();
                strQ1ORKN = q1ORKN(i16, maskedAccountNumber2 != null ? StringsKt.takeLast(maskedAccountNumber2, 2) : null);
                break;
            case 7:
            case 11:
            case 13:
                int i17 = Gyx10a.pb_fb_cl_ending;
                String maskedAccountNumber3 = upiMultiPspBankAccount.getMaskedAccountNumber();
                strQ1ORKN = q1ORKN(i17, maskedAccountNumber3 != null ? StringsKt.takeLast(maskedAccountNumber3, 4) : null);
                break;
            case 9:
                strQ1ORKN = yxejkub(upiMultiPspBankAccount);
                break;
            default:
                strQ1ORKN = "";
                break;
        }
        switch (iArr[n1vNRFSd.ordinal()]) {
            case 4:
            case 5:
            case 8:
                strU4hrVG5i = "paytmmp://cash_wallet?featuretype=cash_ledger&tab=upi&accRefId=" + upiMultiPspBankAccount.getPrefferedAccRefId();
                break;
            case 6:
            case 10:
            case 12:
                strU4hrVG5i = "paytmmp://cash_wallet?featuretype=cash_ledger&tab=upi&isUpiCCPassbook=true&accRefId=" + upiMultiPspBankAccount.getPrefferedAccRefId();
                break;
            case 9:
                strU4hrVG5i = this.aXYSYCVY.u4hrVG5i();
                break;
        }
        String str3 = strU4hrVG5i;
        String strAB0u11 = iArr[n1vNRFSd.ordinal()] == 9 ? this.aXYSYCVY.aB0u11() : upiMultiPspBankAccount.getLogoUrl();
        String strName = n1vNRFSd.name();
        Map mapQLLw0g = qLLw0g(n1vNRFSd, upiMultiPspBankAccount);
        String strUTIfLNK1 = (Intrinsics.areEqual(upiMultiPspBankAccount.isPrimary(), bool) && this.aXYSYCVY.xh7Miikf()) ? uTIfLNK0(this, Gyx10a.pb_fb_primary, null, 2, null) : null;
        String prefferedAccRefId = upiMultiPspBankAccount.getPrefferedAccRefId();
        String maskedAccountNumber4 = upiMultiPspBankAccount.getMaskedAccountNumber();
        return new Instrument(strName, str3, desc2, str2, info, "UPI", strUTIfLNK1, strAB0u11, new Meta(prefferedAccRefId, upiMultiPspBankAccount.getIfsc(), maskedAccountNumber4 != null ? StringsKt.takeLast(maskedAccountNumber4, 4) : null, null, i14, Intrinsics.areEqual(upiMultiPspBankAccount.isPrimary(), bool), ((Number) net.one97.paytm.passbook.v2.util.Lx1jI.eszJ2B0a.eszJ2B0a().getOrDefault(n1vNRFSd, 0)).intValue(), null, null, 392, null), mapQLLw0g, strQ1ORKN, displayBankName);
    }

    @Override // net.one97.paytm.passbook.v2.home.domain.usecase.MY3jR
    public Object eszJ2B0a(UpiMultiPspProfileResponse upiMultiPspProfileResponse, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), new LNd998w(upiMultiPspProfileResponse, null), continuation);
    }

    public final void ivfTYNl(UpiProfileDetail upiProfileDetail, List list, List list2) {
        if (mTWLV(list, list2)) {
            list2.add(rjljd6i(net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_CREDIT_LINE_POSTPAID_ONBOARDING, this.aXYSYCVY.pv6OM(), this.aXYSYCVY.sgCXktTD()));
        }
        if (jAM6dcNA(upiProfileDetail, list2)) {
            list2.add(rjljd6i(net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_CIRCLE_ONBOARDING, this.aXYSYCVY.ueK9oLv(), this.aXYSYCVY.n40GqHTQ()));
        }
        list2.add(rjljd6i(net.one97.paytm.passbook.v2.util.N1vNRFSd.ADD_UPI_CREDIT_ACCOUNT, this.aXYSYCVY.dUI84(), this.aXYSYCVY.osx7Pl0E()));
    }

    public final boolean jAM6dcNA(UpiProfileDetail upiProfileDetail, List listOfInstrument) {
        UpiCircleDetails upiCircleDetails;
        Intrinsics.checkNotNullParameter(listOfInstrument, "listOfInstrument");
        List list = listOfInstrument;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(((Instrument) it2.next()).getCardType(), "UPI_CIRCLE")) {
                    return false;
                }
            }
        }
        if (upiProfileDetail == null || (upiCircleDetails = upiProfileDetail.getUpiCircleDetails()) == null) {
            return true;
        }
        return !rJCQt16(upiCircleDetails);
    }

    public final boolean mTWLV(List linkedBankAccounts, List listOfInstrument) {
        Intrinsics.checkNotNullParameter(linkedBankAccounts, "linkedBankAccounts");
        Intrinsics.checkNotNullParameter(listOfInstrument, "listOfInstrument");
        List list = listOfInstrument;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(((Instrument) it2.next()).getCardType(), "UPI_CREDIT_LINE_POSTPAID")) {
                    return false;
                }
            }
        }
        List list2 = linkedBankAccounts;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return true;
        }
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            if (Intrinsics.areEqual(((UpiMultiPspBankAccount) it3.next()).isPostpaidUser(), Boolean.TRUE)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0127  */
    /* JADX WARN: Code duplicated, block: B:78:0x0149  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x0169  */
    /* JADX WARN: Code duplicated, block: B:82:0x016c  */
    /* JADX WARN: Code duplicated, block: B:85:0x018f  */
    public final Object oZ7qYn(UpiProfileDetail upiProfileDetail, Continuation continuation) {
        C1796AAnYcst c1796AAnYcst;
        AAnYcst aAnYcst;
        net.one97.paytm.passbook.v2.util.N1vNRFSd n1vNRFSd;
        Desc desc;
        Desc desc2;
        int i10;
        String strUTIfLNK0;
        UpiLrnDetails upiLrnDetails;
        String strUTIfLNK1;
        int i11;
        UpiProfileDetail upiProfileDetail2 = upiProfileDetail;
        if (continuation instanceof C1796AAnYcst) {
            c1796AAnYcst = (C1796AAnYcst) continuation;
            int i12 = c1796AAnYcst.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c1796AAnYcst.label = i12 - Integer.MIN_VALUE;
            } else {
                c1796AAnYcst = new C1796AAnYcst(continuation);
            }
        } else {
            c1796AAnYcst = new C1796AAnYcst(continuation);
        }
        Object objIsUpiLiteBinded = c1796AAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i13 = c1796AAnYcst.label;
        if (i13 == 0) {
            ResultKt.throwOnFailure(objIsUpiLiteBinded);
            if (upiProfileDetail2 == null) {
                return null;
            }
            net.one97.paytm.passbook.MY3jR mY3jRAXYSYCVY = net.one97.paytm.passbook.AAnYcst.aXYSYCVY();
            c1796AAnYcst.L$0 = this;
            c1796AAnYcst.L$1 = upiProfileDetail2;
            c1796AAnYcst.label = 1;
            objIsUpiLiteBinded = mY3jRAXYSYCVY.isUpiLiteBinded(c1796AAnYcst);
            if (objIsUpiLiteBinded == coroutine_suspended) {
                return coroutine_suspended;
            }
            aAnYcst = this;
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            upiProfileDetail2 = (UpiProfileDetail) c1796AAnYcst.L$1;
            aAnYcst = (AAnYcst) c1796AAnYcst.L$0;
            ResultKt.throwOnFailure(objIsUpiLiteBinded);
        }
        boolean zBooleanValue = ((Boolean) objIsUpiLiteBinded).booleanValue();
        UpiLrnDetails upiLrnDetails2 = upiProfileDetail2.getUpiLrnDetails();
        if (Intrinsics.areEqual(upiLrnDetails2 != null ? upiLrnDetails2.getStatus() : null, "ACTIVE") && zBooleanValue) {
            n1vNRFSd = net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_LITE;
        } else {
            UpiLrnDetails upiLrnDetails3 = upiProfileDetail2.getUpiLrnDetails();
            if (!Intrinsics.areEqual(upiLrnDetails3 != null ? upiLrnDetails3.getStatus() : null, "ACTIVE") || zBooleanValue) {
                UpiLrnDetails upiLrnDetails4 = upiProfileDetail2.getUpiLrnDetails();
                if (Intrinsics.areEqual(upiLrnDetails4 != null ? upiLrnDetails4.getStatus() : null, "EXPIRED")) {
                    n1vNRFSd = net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_LITE_REACTIVATION;
                } else {
                    UpiLrnDetails upiLrnDetails5 = upiProfileDetail2.getUpiLrnDetails();
                    if (Intrinsics.areEqual(upiLrnDetails5 != null ? upiLrnDetails5.getStatus() : null, "DORMANT")) {
                        n1vNRFSd = net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_LITE_DORMANT;
                    } else {
                        if (!Intrinsics.areEqual(upiProfileDetail2.isLiteOnboardEligible(), Boxing.boxBoolean(true))) {
                            return null;
                        }
                        n1vNRFSd = net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_LITE_ONBOARDING;
                    }
                }
            } else {
                n1vNRFSd = net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_LITE_RELINK;
            }
        }
        String strP5ixf7A = aAnYcst.aXYSYCVY.p5ixf7A();
        int[] iArr = MY3jR.eszJ2B0a;
        int i14 = iArr[n1vNRFSd.ordinal()];
        if (i14 == 1 || i14 == 2) {
            if (aAnYcst.aXYSYCVY.nuVNgEgU()) {
                desc2 = new Desc(null, strP5ixf7A, uTIfLNK0(aAnYcst, Gyx10a.pb_fb_add_money, null, 2, null), "BUTTON", 1, null);
            } else {
                desc = null;
            }
            i10 = iArr[n1vNRFSd.ordinal()];
            if (i10 != 1 || i10 == 2) {
                strUTIfLNK0 = uTIfLNK0(aAnYcst, Gyx10a.pb_fb_check_balance, null, 2, null);
            } else {
                strUTIfLNK0 = i10 != 3 ? uTIfLNK0(aAnYcst, Gyx10a.pb_fb_lite_activate, null, 2, null) : uTIfLNK0(aAnYcst, Gyx10a.pb_fb_reactivate, null, 2, null);
            }
            Info info = new Info(null, strP5ixf7A, strUTIfLNK0, "BUTTON", 1, null);
            upiLrnDetails = upiProfileDetail2.getUpiLrnDetails();
            if (upiLrnDetails != null || (strUTIfLNK1 = upiLrnDetails.getTitle()) == null) {
                strUTIfLNK1 = uTIfLNK0(aAnYcst, Gyx10a.pb_fb_upi_lite, null, 2, null);
            }
            String str = strUTIfLNK1;
            int iIntValue = ((Number) net.one97.paytm.passbook.v2.util.Lx1jI.eszJ2B0a.eszJ2B0a().getOrDefault(n1vNRFSd, Boxing.boxInt(0))).intValue();
            if (n1vNRFSd == net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_LITE) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            return new Instrument(n1vNRFSd.name(), strP5ixf7A, desc, "1", info, "UPI", null, aAnYcst.aXYSYCVY.pYrsb(), new Meta(null, null, null, null, i11, false, iIntValue, null, null, 431, null), n1vNRFSd != net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_LITE_ONBOARDING ? p477pi.GU39Hcg.eszJ2B0a.qLLw0g() : null, null, str, 1088, null);
        }
        desc2 = new Desc(null, strP5ixf7A, uTIfLNK0(aAnYcst, Gyx10a.pb_fb_lite_desc, null, 2, null), SFConstants.TEXT_FORMAT, 1, null);
        desc = desc2;
        i10 = iArr[n1vNRFSd.ordinal()];
        if (i10 != 1) {
            strUTIfLNK0 = uTIfLNK0(aAnYcst, Gyx10a.pb_fb_check_balance, null, 2, null);
        } else {
            strUTIfLNK0 = uTIfLNK0(aAnYcst, Gyx10a.pb_fb_check_balance, null, 2, null);
        }
        Info info2 = new Info(null, strP5ixf7A, strUTIfLNK0, "BUTTON", 1, null);
        upiLrnDetails = upiProfileDetail2.getUpiLrnDetails();
        if (upiLrnDetails != null) {
            strUTIfLNK1 = uTIfLNK0(aAnYcst, Gyx10a.pb_fb_upi_lite, null, 2, null);
        } else {
            strUTIfLNK1 = uTIfLNK0(aAnYcst, Gyx10a.pb_fb_upi_lite, null, 2, null);
        }
        String str2 = strUTIfLNK1;
        int iIntValue2 = ((Number) net.one97.paytm.passbook.v2.util.Lx1jI.eszJ2B0a.eszJ2B0a().getOrDefault(n1vNRFSd, Boxing.boxInt(0))).intValue();
        if (n1vNRFSd == net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_LITE) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        return new Instrument(n1vNRFSd.name(), strP5ixf7A, desc, "1", info2, "UPI", null, aAnYcst.aXYSYCVY.pYrsb(), new Meta(null, null, null, null, i11, false, iIntValue2, null, null, 431, null), n1vNRFSd != net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_LITE_ONBOARDING ? p477pi.GU39Hcg.eszJ2B0a.qLLw0g() : null, null, str2, 1088, null);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0035  */
    public final Instrument osx7Pl0E(UpiProfileDetail upiProfileDetail) {
        UpiCircleDetails upiCircleDetails;
        String strUTIfLNK0;
        if (upiProfileDetail == null || (upiCircleDetails = upiProfileDetail.getUpiCircleDetails()) == null || !rJCQt16(upiCircleDetails)) {
            return null;
        }
        UpiCircleMetaDetails metaDetails = upiCircleDetails.getMetaDetails();
        String strMdZSo = this.aXYSYCVY.mdZSo();
        if (metaDetails == null || (strUTIfLNK0 = metaDetails.getTitle()) == null) {
            strUTIfLNK0 = uTIfLNK0(this, Gyx10a.pb_fb_pocket_money, null, 2, null);
        } else {
            if (StringsKt.isBlank(strUTIfLNK0)) {
                strUTIfLNK0 = null;
            }
            if (strUTIfLNK0 == null) {
                strUTIfLNK0 = uTIfLNK0(this, Gyx10a.pb_fb_pocket_money, null, 2, null);
            }
        }
        return new Instrument("UPI_CIRCLE", strMdZSo, null, "2", new Info(null, strMdZSo, uTIfLNK0(this, Gyx10a.pb_fb_check_balance, null, 2, null), "BUTTON", 1, null), "UPI", null, this.aXYSYCVY.pRC4y(), new Meta(null, null, null, null, 1, false, ((Number) net.one97.paytm.passbook.v2.util.Lx1jI.eszJ2B0a.eszJ2B0a().getOrDefault(net.one97.paytm.passbook.v2.util.N1vNRFSd.UPI_CIRCLE, 1)).intValue(), null, null, 431, null), p477pi.GU39Hcg.eszJ2B0a.zPJpxWz(), null, strUTIfLNK0, 1092, null);
    }

    public final String q1ORKN(int i10, String str) {
        String string = this.eszJ2B0a.getString(i10, str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final Map qLLw0g(net.one97.paytm.passbook.v2.util.N1vNRFSd n1vNRFSd, UpiMultiPspBankAccount upiMultiPspBankAccount) {
        switch (MY3jR.eszJ2B0a[n1vNRFSd.ordinal()]) {
            case 1:
                return p477pi.GU39Hcg.eszJ2B0a.qLLw0g();
            case 2:
            case 3:
            case 8:
            default:
                return null;
            case 4:
            case 5:
            case 7:
            case 11:
                return p477pi.GU39Hcg.eszJ2B0a.ivfTYNl(upiMultiPspBankAccount);
            case 6:
            case 10:
                return p477pi.GU39Hcg.eszJ2B0a.osx7Pl0E(upiMultiPspBankAccount);
            case 9:
                return p477pi.GU39Hcg.eszJ2B0a.dUI84(upiMultiPspBankAccount);
        }
    }

    public final boolean rJCQt16(UpiCircleDetails circleDetails) {
        Intrinsics.checkNotNullParameter(circleDetails, "circleDetails");
        List<UpiCircleSecondaryAccountDetail> secondaryAccountDetails = circleDetails.getSecondaryAccountDetails();
        return !(secondaryAccountDetails == null || secondaryAccountDetails.isEmpty());
    }

    public final Instrument rjljd6i(net.one97.paytm.passbook.v2.util.N1vNRFSd n1vNRFSd, String str, String str2) {
        return new Instrument(n1vNRFSd.name(), str2, null, "4", null, "UPI", null, str, null, null, null, null, 3924, null);
    }

    public final boolean uYRSwDm(Map map) {
        Collection collectionValues;
        if (map == null || (collectionValues = map.values()) == null) {
            return false;
        }
        Collection collection = collectionValues;
        if (collection.isEmpty()) {
            return true;
        }
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            if (!Intrinsics.areEqual(((UpiBankPspDetail) it2.next()).getPspName(), "paytm")) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    public final String yxejkub(UpiMultiPspBankAccount upiMultiPspBankAccount) {
        String maskedAccountNumber;
        String strRemovePrefix;
        String displayAccountNumber = upiMultiPspBankAccount.getDisplayAccountNumber();
        String strTakeLast = null;
        if (displayAccountNumber == null || (strRemovePrefix = StringsKt.removePrefix(displayAccountNumber, (CharSequence) Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER)) == null) {
            maskedAccountNumber = upiMultiPspBankAccount.getMaskedAccountNumber();
            if (maskedAccountNumber != null) {
                strTakeLast = StringsKt.takeLast(maskedAccountNumber, 4);
            }
        } else {
            if (StringsKt.isBlank(strRemovePrefix)) {
                strRemovePrefix = null;
            }
            if (strRemovePrefix != null) {
                strTakeLast = strRemovePrefix;
            } else {
                maskedAccountNumber = upiMultiPspBankAccount.getMaskedAccountNumber();
                if (maskedAccountNumber != null) {
                    strTakeLast = StringsKt.takeLast(maskedAccountNumber, 4);
                }
            }
        }
        return q1ORKN(Gyx10a.pb_fb_ac_no, strTakeLast);
    }

    public final Instrument zDWsfFRp() {
        return new Instrument("ADD_UPI_ACCOUNT", this.aXYSYCVY.eLbhX59K(), null, "4", null, null, null, this.aXYSYCVY.zDWsfFRp(), null, null, null, null, 3956, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object zPJpxWz(UpiMultiPspProfileResponse upiMultiPspProfileResponse, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        ArrayList arrayList;
        List listEmptyList;
        UpiProfileDetail upiProfileDetail;
        ArrayList arrayList2;
        AAnYcst aAnYcst;
        ArrayList<UpiMultiPspBankAccount> upiMultiPspBankAccounts;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object obj = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                UpiRespDetails upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails();
                UpiProfileDetail upiProfileDetail2 = upiRespDetails != null ? upiRespDetails.getUpiProfileDetail() : null;
                if (upiProfileDetail2 == null || (upiMultiPspBankAccounts = upiProfileDetail2.getUpiMultiPspBankAccounts()) == null) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList();
                    for (Object obj2 : upiMultiPspBankAccounts) {
                        if (((UpiMultiPspBankAccount) obj2).getPspWiseLinkedDetails() != null) {
                            arrayList.add(obj2);
                        }
                    }
                }
                listEmptyList = arrayList == null ? CollectionsKt.emptyList() : arrayList;
                ArrayList arrayList3 = new ArrayList();
                rfq3aa8.L$0 = this;
                rfq3aa8.L$1 = upiProfileDetail2;
                rfq3aa8.L$2 = listEmptyList;
                rfq3aa8.L$3 = arrayList3;
                rfq3aa8.label = 1;
                Object objOZ7qYn = oZ7qYn(upiProfileDetail2, rfq3aa8);
                if (objOZ7qYn == coroutine_suspended) {
                    return coroutine_suspended;
                }
                upiProfileDetail = upiProfileDetail2;
                obj = objOZ7qYn;
                arrayList2 = arrayList3;
                aAnYcst = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                arrayList2 = (ArrayList) rfq3aa8.L$3;
                listEmptyList = (List) rfq3aa8.L$2;
                upiProfileDetail = (UpiProfileDetail) rfq3aa8.L$1;
                aAnYcst = (AAnYcst) rfq3aa8.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Instrument instrument = (Instrument) obj;
            if (instrument != null) {
                Boxing.boxBoolean(arrayList2.add(instrument));
            }
            Instrument instrumentOsx7Pl0E = aAnYcst.osx7Pl0E(upiProfileDetail);
            if (instrumentOsx7Pl0E != null) {
                Boxing.boxBoolean(arrayList2.add(instrumentOsx7Pl0E));
            }
            Iterator it2 = listEmptyList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(aAnYcst.dUI84((UpiMultiPspBankAccount) it2.next()));
            }
            aAnYcst.ivfTYNl(upiProfileDetail, listEmptyList, arrayList2);
            arrayList2.add(aAnYcst.zDWsfFRp());
            return p597th.AAnYcst.zDWsfFRp.aXYSYCVY(new PassbookAccountsV2(CollectionsKt.listOf(new Category("1", net.one97.paytm.passbook.v2.util.XbU7b.eszJ2B0a.aXYSYCVY(arrayList2), uTIfLNK0(aAnYcst, Gyx10a.pb_fb_account_title, null, 2, null))), null, null, null, null, null, null, 126, null));
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return p597th.AAnYcst.zDWsfFRp.eszJ2B0a(0, null, new NetworkCustomError());
        }
    }
}
