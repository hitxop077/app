package M8;

import android.content.Context;
import com.paytmbank.ppssdk.R0;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSSourceVertical;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus;
import com.paytmbank.ppssdk.util.BankMTPpsConstants;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class NUIvmoc implements kotlinx.coroutines.flow.JQAVH {
    public final /* synthetic */ VxC6IxVA njNibPNp;

    public NUIvmoc(VxC6IxVA vxC6IxVA) {
        this.njNibPNp = vxC6IxVA;
    }

    @Override // kotlinx.coroutines.flow.JQAVH
    public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
        return eszJ2B0a((DztMZac) obj);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00be  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00db  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:50:0x0117  */
    /* JADX WARN: Code duplicated, block: B:51:0x011c  */
    /* JADX WARN: Code duplicated, block: B:55:0x014a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0154  */
    /* JADX WARN: Code duplicated, block: B:60:0x017f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0187  */
    /* JADX WARN: Code duplicated, block: B:63:0x0194  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ab  */
    public final Unit eszJ2B0a(DztMZac dztMZac) {
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS;
        BankPPSTxnStatus bankPPSTxnStatus;
        BankPPSTxnStatus bankPPSTxnStatus2;
        Context context;
        R0 r10;
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel;
        BankPPSSourceVertical source;
        if (dztMZac instanceof IoNC2g6m) {
            IoNC2g6m ioNC2g6m = (IoNC2g6m) dztMZac;
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = ioNC2g6m.eszJ2B0a;
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = this.njNibPNp.xINpNt2d;
            if (bankPPSPostTxnEventSharedViewModelBankPPS2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                bankPPSPostTxnEventSharedViewModelBankPPS2 = null;
            }
            bankPPSPostTxnEventSharedViewModelBankPPS2.getLastBankPPSTxnStatus();
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS3 = this.njNibPNp.xINpNt2d;
            if (bankPPSPostTxnEventSharedViewModelBankPPS3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                bankPPSPostTxnEventSharedViewModelBankPPS3 = null;
            }
            bankPPSPostTxnEventSharedViewModelBankPPS3.getLastBankPPSTxnStatus();
            ioNC2g6m.eszJ2B0a.getBankPPSTxnStatus();
            if (ioNC2g6m.eszJ2B0a.isFdProcessing()) {
                ioNC2g6m.eszJ2B0a.getBankPPSTxnStatus();
                BankPPSTxnStatus bankPPSTxnStatus3 = BankPPSTxnStatus.PROCESSING;
            }
            Objects.toString(bankPPSPostTransactionUIDataModel2);
            BankPPSTxnStatus bankPPSTxnStatus4 = ioNC2g6m.eszJ2B0a.getBankPPSTxnStatus();
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS4 = this.njNibPNp.xINpNt2d;
            if (bankPPSPostTxnEventSharedViewModelBankPPS4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                bankPPSPostTxnEventSharedViewModelBankPPS4 = null;
            }
            BankPPSTxnStatus lastBankPPSTxnStatus = bankPPSPostTxnEventSharedViewModelBankPPS4.getLastBankPPSTxnStatus();
            Objects.toString(bankPPSTxnStatus4);
            Objects.toString(lastBankPPSTxnStatus);
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS5 = this.njNibPNp.xINpNt2d;
            if (bankPPSPostTxnEventSharedViewModelBankPPS5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                bankPPSPostTxnEventSharedViewModelBankPPS5 = null;
            }
            Objects.toString(bankPPSPostTxnEventSharedViewModelBankPPS5.getIsActivityRecreated().getValue());
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS6 = this.njNibPNp.xINpNt2d;
            if (bankPPSPostTxnEventSharedViewModelBankPPS6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                bankPPSPostTxnEventSharedViewModelBankPPS6 = null;
            }
            if (bankPPSPostTxnEventSharedViewModelBankPPS6.getLastBankPPSTxnStatus() == null) {
                bankPPSPostTxnEventSharedViewModelBankPPS = this.njNibPNp.xINpNt2d;
                if (bankPPSPostTxnEventSharedViewModelBankPPS == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                    bankPPSPostTxnEventSharedViewModelBankPPS = null;
                }
                Objects.toString(bankPPSPostTxnEventSharedViewModelBankPPS.getIsActivityRecreated().getValue());
                if (!ioNC2g6m.eszJ2B0a.isTerminalState() && (context = this.njNibPNp.getContext()) != null) {
                    r10 = this.njNibPNp.fdmP9GD;
                    if (r10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("analyticsViewModel");
                        r10 = null;
                    }
                    bankPPSPostTransactionUIDataModel = ioNC2g6m.eszJ2B0a;
                    r10.getClass();
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter("Processing_screen_impression", "eventDescription");
                    Ctz0A ctz0AELbhX59K = new Ctz0A("Processing_screen_impression").eLbhX59K("event_action", "Processing_screen_impression").eLbhX59K("screenName", "mt_post_txn_screen_sdk");
                    BankMTPpsConstants bankMTPpsConstants = BankMTPpsConstants.INSTANCE;
                    if (bankPPSPostTransactionUIDataModel != null) {
                        source = bankPPSPostTransactionUIDataModel.getSource();
                    } else {
                        source = null;
                    }
                    Ctz0A ctz0AEszJ2B0a = ctz0AELbhX59K.eszJ2B0a(bankMTPpsConstants.getVerticalName(source));
                    BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
                    ctz0AEszJ2B0a.eLbhX59K("event_category", bankMTPpsUtils.getEventCategory(bankPPSPostTransactionUIDataModel)).aXYSYCVY(bankMTPpsUtils.getPaymentMode(bankPPSPostTransactionUIDataModel), 1).aXYSYCVY(bankMTPpsUtils.getPaymentCategory(bankPPSPostTransactionUIDataModel), 2);
                }
                if (ioNC2g6m.eszJ2B0a.getShowFullSuccessAnimation()) {
                    bankPPSTxnStatus = ioNC2g6m.eszJ2B0a.getBankPPSTxnStatus();
                    bankPPSTxnStatus2 = BankPPSTxnStatus.SUCCESS;
                    if (bankPPSTxnStatus != bankPPSTxnStatus2 && ioNC2g6m.eszJ2B0a.getStartFullSuccessAnimationFromMiddle()) {
                        androidx.lifecycle.RkdvoZ viewLifecycleOwner = this.njNibPNp.getViewLifecycleOwner();
                        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new RFQ3AA8(this.njNibPNp, null), 3, null);
                        Objects.toString(ioNC2g6m.eszJ2B0a);
                    } else if (ioNC2g6m.eszJ2B0a.getBankPPSTxnStatus() == bankPPSTxnStatus2) {
                        this.njNibPNp.zQo6G(ioNC2g6m.eszJ2B0a);
                        Objects.toString(ioNC2g6m.eszJ2B0a);
                    } else {
                        this.njNibPNp.zQo6G(ioNC2g6m.eszJ2B0a);
                        Objects.toString(ioNC2g6m.eszJ2B0a);
                    }
                } else {
                    if (ioNC2g6m.eszJ2B0a.getBankPPSTxnStatus() == BankPPSTxnStatus.SUCCESS) {
                        this.njNibPNp.a();
                    }
                    this.njNibPNp.zQo6G(ioNC2g6m.eszJ2B0a);
                }
            } else {
                BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS7 = this.njNibPNp.xINpNt2d;
                if (bankPPSPostTxnEventSharedViewModelBankPPS7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                    bankPPSPostTxnEventSharedViewModelBankPPS7 = null;
                }
                if (bankPPSPostTxnEventSharedViewModelBankPPS7.getLastBankPPSTxnStatus() != ioNC2g6m.eszJ2B0a.getBankPPSTxnStatus() || (ioNC2g6m.eszJ2B0a.isFdProcessing() && ioNC2g6m.eszJ2B0a.getBankPPSTxnStatus() == BankPPSTxnStatus.PROCESSING)) {
                    bankPPSPostTxnEventSharedViewModelBankPPS = this.njNibPNp.xINpNt2d;
                    if (bankPPSPostTxnEventSharedViewModelBankPPS == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                        bankPPSPostTxnEventSharedViewModelBankPPS = null;
                    }
                    Objects.toString(bankPPSPostTxnEventSharedViewModelBankPPS.getIsActivityRecreated().getValue());
                    if (!ioNC2g6m.eszJ2B0a.isTerminalState()) {
                        r10 = this.njNibPNp.fdmP9GD;
                        if (r10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("analyticsViewModel");
                            r10 = null;
                        }
                        bankPPSPostTransactionUIDataModel = ioNC2g6m.eszJ2B0a;
                        r10.getClass();
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter("Processing_screen_impression", "eventDescription");
                        Ctz0A ctz0AELbhX59K2 = new Ctz0A("Processing_screen_impression").eLbhX59K("event_action", "Processing_screen_impression").eLbhX59K("screenName", "mt_post_txn_screen_sdk");
                        BankMTPpsConstants bankMTPpsConstants2 = BankMTPpsConstants.INSTANCE;
                        if (bankPPSPostTransactionUIDataModel != null) {
                            source = bankPPSPostTransactionUIDataModel.getSource();
                        } else {
                            source = null;
                        }
                        Ctz0A ctz0AEszJ2B0a2 = ctz0AELbhX59K2.eszJ2B0a(bankMTPpsConstants2.getVerticalName(source));
                        BankMTPpsUtils bankMTPpsUtils2 = BankMTPpsUtils.INSTANCE;
                        ctz0AEszJ2B0a2.eLbhX59K("event_category", bankMTPpsUtils2.getEventCategory(bankPPSPostTransactionUIDataModel)).aXYSYCVY(bankMTPpsUtils2.getPaymentMode(bankPPSPostTransactionUIDataModel), 1).aXYSYCVY(bankMTPpsUtils2.getPaymentCategory(bankPPSPostTransactionUIDataModel), 2);
                    }
                    if (ioNC2g6m.eszJ2B0a.getShowFullSuccessAnimation()) {
                        bankPPSTxnStatus = ioNC2g6m.eszJ2B0a.getBankPPSTxnStatus();
                        bankPPSTxnStatus2 = BankPPSTxnStatus.SUCCESS;
                        if (bankPPSTxnStatus != bankPPSTxnStatus2) {
                            if (ioNC2g6m.eszJ2B0a.getBankPPSTxnStatus() == bankPPSTxnStatus2) {
                                this.njNibPNp.zQo6G(ioNC2g6m.eszJ2B0a);
                                Objects.toString(ioNC2g6m.eszJ2B0a);
                            } else {
                                this.njNibPNp.zQo6G(ioNC2g6m.eszJ2B0a);
                                Objects.toString(ioNC2g6m.eszJ2B0a);
                            }
                        } else if (ioNC2g6m.eszJ2B0a.getBankPPSTxnStatus() == bankPPSTxnStatus2) {
                            this.njNibPNp.zQo6G(ioNC2g6m.eszJ2B0a);
                            Objects.toString(ioNC2g6m.eszJ2B0a);
                        } else {
                            this.njNibPNp.zQo6G(ioNC2g6m.eszJ2B0a);
                            Objects.toString(ioNC2g6m.eszJ2B0a);
                        }
                    } else {
                        if (ioNC2g6m.eszJ2B0a.getBankPPSTxnStatus() == BankPPSTxnStatus.SUCCESS) {
                            this.njNibPNp.a();
                        }
                        this.njNibPNp.zQo6G(ioNC2g6m.eszJ2B0a);
                    }
                } else {
                    BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS8 = this.njNibPNp.xINpNt2d;
                    if (bankPPSPostTxnEventSharedViewModelBankPPS8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                        bankPPSPostTxnEventSharedViewModelBankPPS8 = null;
                    }
                    if (((Boolean) bankPPSPostTxnEventSharedViewModelBankPPS8.getIsActivityRecreated().getValue()).booleanValue()) {
                        bankPPSPostTxnEventSharedViewModelBankPPS = this.njNibPNp.xINpNt2d;
                        if (bankPPSPostTxnEventSharedViewModelBankPPS == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                            bankPPSPostTxnEventSharedViewModelBankPPS = null;
                        }
                        Objects.toString(bankPPSPostTxnEventSharedViewModelBankPPS.getIsActivityRecreated().getValue());
                        if (!ioNC2g6m.eszJ2B0a.isTerminalState()) {
                            r10 = this.njNibPNp.fdmP9GD;
                            if (r10 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("analyticsViewModel");
                                r10 = null;
                            }
                            bankPPSPostTransactionUIDataModel = ioNC2g6m.eszJ2B0a;
                            r10.getClass();
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter("Processing_screen_impression", "eventDescription");
                            Ctz0A ctz0AELbhX59K3 = new Ctz0A("Processing_screen_impression").eLbhX59K("event_action", "Processing_screen_impression").eLbhX59K("screenName", "mt_post_txn_screen_sdk");
                            BankMTPpsConstants bankMTPpsConstants3 = BankMTPpsConstants.INSTANCE;
                            if (bankPPSPostTransactionUIDataModel != null) {
                                source = bankPPSPostTransactionUIDataModel.getSource();
                            } else {
                                source = null;
                            }
                            Ctz0A ctz0AEszJ2B0a3 = ctz0AELbhX59K3.eszJ2B0a(bankMTPpsConstants3.getVerticalName(source));
                            BankMTPpsUtils bankMTPpsUtils3 = BankMTPpsUtils.INSTANCE;
                            ctz0AEszJ2B0a3.eLbhX59K("event_category", bankMTPpsUtils3.getEventCategory(bankPPSPostTransactionUIDataModel)).aXYSYCVY(bankMTPpsUtils3.getPaymentMode(bankPPSPostTransactionUIDataModel), 1).aXYSYCVY(bankMTPpsUtils3.getPaymentCategory(bankPPSPostTransactionUIDataModel), 2);
                        }
                        if (ioNC2g6m.eszJ2B0a.getShowFullSuccessAnimation()) {
                            bankPPSTxnStatus = ioNC2g6m.eszJ2B0a.getBankPPSTxnStatus();
                            bankPPSTxnStatus2 = BankPPSTxnStatus.SUCCESS;
                            if (bankPPSTxnStatus != bankPPSTxnStatus2) {
                                if (ioNC2g6m.eszJ2B0a.getBankPPSTxnStatus() == bankPPSTxnStatus2) {
                                    this.njNibPNp.zQo6G(ioNC2g6m.eszJ2B0a);
                                    Objects.toString(ioNC2g6m.eszJ2B0a);
                                } else {
                                    this.njNibPNp.zQo6G(ioNC2g6m.eszJ2B0a);
                                    Objects.toString(ioNC2g6m.eszJ2B0a);
                                }
                            } else if (ioNC2g6m.eszJ2B0a.getBankPPSTxnStatus() == bankPPSTxnStatus2) {
                                this.njNibPNp.zQo6G(ioNC2g6m.eszJ2B0a);
                                Objects.toString(ioNC2g6m.eszJ2B0a);
                            } else {
                                this.njNibPNp.zQo6G(ioNC2g6m.eszJ2B0a);
                                Objects.toString(ioNC2g6m.eszJ2B0a);
                            }
                        } else {
                            if (ioNC2g6m.eszJ2B0a.getBankPPSTxnStatus() == BankPPSTxnStatus.SUCCESS) {
                                this.njNibPNp.a();
                            }
                            this.njNibPNp.zQo6G(ioNC2g6m.eszJ2B0a);
                        }
                    }
                }
            }
        } else {
            VxC6IxVA vxC6IxVA = this.njNibPNp;
            vxC6IxVA.a("fun-- observeData()-BankPPSPostTxnFragmentV2 #### ELSE  eventViewModel.postTxnUIData is NOt DATASET Data = " + vxC6IxVA.gmzPK);
        }
        return Unit.INSTANCE;
    }
}
