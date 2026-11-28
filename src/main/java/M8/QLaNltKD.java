package M8;

import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.ppssdk.model.BankPPPSMetaInfo;
import com.paytmbank.ppssdk.model.BankPPSBalanceState;
import com.paytmbank.ppssdk.model.BankPPSInternationalTxnDetails;
import com.paytmbank.ppssdk.model.BankPPSTimeline;
import com.paytmbank.ppssdk.model.BankPPSTxnMeta;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSUITheme;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class QLaNltKD {
    public static final void aXYSYCVY(final BankPPSTxnMeta bankPPSTxnMetadata, String str, final BankPPSBalanceState bankPPSBalanceState, BankPPSInternationalTxnDetails bankPPSInternationalTxnDetails, final FgkUs1 communicator, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        final BankPPSInternationalTxnDetails bankPPSInternationalTxnDetails2;
        Intrinsics.checkNotNullParameter(bankPPSTxnMetadata, "bankPPSTxnMetadata");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-447967120);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(bankPPSTxnMetadata) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(str) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(bankPPSBalanceState) ? 256 : 128;
        }
        int i14 = i11 & 8;
        if (i14 != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(bankPPSInternationalTxnDetails) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= (32768 & i10) == 0 ? sFMiYaMK94T.mTWLV(communicator) : sFMiYaMK94T.aNB31q(communicator) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i12 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            bankPPSInternationalTxnDetails2 = bankPPSInternationalTxnDetails;
        } else {
            if (i13 != 0) {
                str = null;
            }
            BankPPSInternationalTxnDetails bankPPSInternationalTxnDetails3 = i14 != 0 ? null : bankPPSInternationalTxnDetails;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-447967120, i12, -1, "com.paytmbank.ppssdk.view.fragments.BottomSheetCompose (BankPPSMinimalisticBottomSheetDialogFragment.kt:431)");
            }
            ArrayList<BankPPSTimeline> timeLine = bankPPSTxnMetadata.getTimeLine();
            boolean z10 = false;
            if ((timeLine != null && (timeLine.isEmpty() ^ true)) && bankPPSTxnMetadata.getBankPPSUITheme() == BankPPSUITheme.UNIFIEDSHEET) {
                sFMiYaMK94T.rJCQt16(-1018577704);
                HX5kI.q1ORKN(bankPPSTxnMetadata, str, bankPPSBalanceState, bankPPSInternationalTxnDetails3, communicator, sFMiYaMK94T, i12 & 65534, 0);
                sFMiYaMK94T.uYRSwDm();
            } else {
                ArrayList<BankPPPSMetaInfo> bankPPPSMetaInfo = bankPPSTxnMetadata.getBankPPPSMetaInfo();
                if (bankPPPSMetaInfo != null && (!bankPPPSMetaInfo.isEmpty())) {
                    z10 = true;
                }
                if (z10 && bankPPSTxnMetadata.getBankPPSUITheme() == BankPPSUITheme.MINIMILISTIC) {
                    sFMiYaMK94T.rJCQt16(-1018314917);
                    CpUzy.dUI84(bankPPSTxnMetadata, communicator, sFMiYaMK94T, ((i12 >> 9) & 112) | (i12 & 14));
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-725581736);
                    sFMiYaMK94T.uYRSwDm();
                    ((Jg4Z0Io9) communicator).eszJ2B0a();
                }
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            bankPPSInternationalTxnDetails2 = bankPPSInternationalTxnDetails3;
        }
        final String str2 = str;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: M8.O0DWnU
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QLaNltKD.eszJ2B0a(bankPPSTxnMetadata, str2, bankPPSBalanceState, bankPPSInternationalTxnDetails2, communicator, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eszJ2B0a(BankPPSTxnMeta bankPPSTxnMeta, String str, BankPPSBalanceState bankPPSBalanceState, BankPPSInternationalTxnDetails bankPPSInternationalTxnDetails, FgkUs1 fgkUs1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        aXYSYCVY(bankPPSTxnMeta, str, bankPPSBalanceState, bankPPSInternationalTxnDetails, fgkUs1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
