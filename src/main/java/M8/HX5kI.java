package M8;

import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.ppssdk.model.BankPPSBalanceState;
import com.paytmbank.ppssdk.model.BankPPSInternationalTxnDetails;
import com.paytmbank.ppssdk.model.BankPPSPairDetails;
import com.paytmbank.ppssdk.model.BankPPSTimeline;
import com.paytmbank.ppssdk.model.BankPPSTxnMeta;
import com.paytmbank.ppssdk.model.BankPPSTxnReferenceInfo;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTimeLineNodeStatus;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class HX5kI {
    public static final Unit aXYSYCVY(FgkUs1 fgkUs1) {
        ((Jg4Z0Io9) fgkUs1).eszJ2B0a();
        return Unit.INSTANCE;
    }

    public static final Unit dUI84(String str, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        uTIfLNK0(str, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit eLbhX59K(FgkUs1 fgkUs1, BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo) {
        ((Jg4Z0Io9) fgkUs1).aXYSYCVY(bankPPSTxnReferenceInfo.getReferenceNo());
        return Unit.INSTANCE;
    }

    public static final int eszJ2B0a(BankPPSTimeline rowData, androidx.compose.runtime.SFMiYa sFMiYa) {
        int i10;
        Intrinsics.checkNotNullParameter(rowData, "rowData");
        sFMiYa.rJCQt16(500587482);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(500587482, 0, -1, "com.paytmbank.ppssdk.view.widget.getDrawableResource (BankPPSUnifiedSheetView.kt:637)");
        }
        BankPPSTimeLineNodeStatus nodeStatusRes = rowData.getNodeStatusRes();
        int i11 = nodeStatusRes != null ? ZSCv5.eszJ2B0a[nodeStatusRes.ordinal()] : -1;
        if (i11 == 1) {
            i10 = S9Hj6Bxi.bank_pps_ic_tick_pps;
        } else if (i11 != 2) {
            i10 = (i11 == 3 || i11 != 4) ? S9Hj6Bxi.bank_pps_ic_pps_timeline_pending : S9Hj6Bxi.bank_pps_ic_pps_timeline_future;
        } else {
            i10 = S9Hj6Bxi.bank_pps_ic_bank_pps_timeline_status_failed;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return i10;
    }

    public static final Unit ivfTYNl(BankPPSTxnMeta bankPPSTxnMeta, String str, BankPPSBalanceState bankPPSBalanceState, BankPPSInternationalTxnDetails bankPPSInternationalTxnDetails, FgkUs1 fgkUs1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        q1ORKN(bankPPSTxnMeta, str, bankPPSBalanceState, bankPPSInternationalTxnDetails, fgkUs1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit oZ7qYn(List list, BankPPSBalanceState bankPPSBalanceState, FgkUs1 fgkUs1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        uYRSwDm(list, bankPPSBalanceState, fgkUs1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo, FgkUs1 fgkUs1) {
        bankPPSTxnReferenceInfo.getUmnNo();
        ((Jg4Z0Io9) fgkUs1).aXYSYCVY(bankPPSTxnReferenceInfo.getUmnNo());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:107:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:110:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:112:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:115:0x0353  */
    /* JADX WARN: Code duplicated, block: B:117:0x0363  */
    /* JADX WARN: Code duplicated, block: B:121:0x036c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0372  */
    /* JADX WARN: Code duplicated, block: B:126:0x039a  */
    /* JADX WARN: Code duplicated, block: B:132:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:135:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:137:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:141:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:145:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:147:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:149:0x0415  */
    /* JADX WARN: Code duplicated, block: B:155:0x0422  */
    /* JADX WARN: Code duplicated, block: B:158:0x042f  */
    /* JADX WARN: Code duplicated, block: B:160:0x0437  */
    /* JADX WARN: Code duplicated, block: B:162:0x0449  */
    /* JADX WARN: Code duplicated, block: B:166:0x0466  */
    /* JADX WARN: Code duplicated, block: B:168:0x0472  */
    /* JADX WARN: Code duplicated, block: B:173:0x0507  */
    /* JADX WARN: Code duplicated, block: B:174:0x0509  */
    /* JADX WARN: Code duplicated, block: B:177:0x056f  */
    /* JADX WARN: Code duplicated, block: B:179:0x0575  */
    /* JADX WARN: Code duplicated, block: B:180:0x0578  */
    /* JADX WARN: Code duplicated, block: B:183:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:184:0x0608  */
    /* JADX WARN: Code duplicated, block: B:187:0x0615  */
    /* JADX WARN: Code duplicated, block: B:188:0x061a  */
    /* JADX WARN: Code duplicated, block: B:191:0x0625  */
    /* JADX WARN: Code duplicated, block: B:193:0x062d  */
    /* JADX WARN: Code duplicated, block: B:196:0x0669  */
    /* JADX WARN: Code duplicated, block: B:199:0x0675  */
    /* JADX WARN: Code duplicated, block: B:200:0x0679  */
    /* JADX WARN: Code duplicated, block: B:203:0x069a  */
    /* JADX WARN: Code duplicated, block: B:205:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:208:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:211:0x0786  */
    /* JADX WARN: Code duplicated, block: B:212:0x0789  */
    /* JADX WARN: Code duplicated, block: B:216:0x0807  */
    /* JADX WARN: Code duplicated, block: B:218:0x080d  */
    /* JADX WARN: Code duplicated, block: B:224:0x0867  */
    /* JADX WARN: Code duplicated, block: B:225:0x0871  */
    /* JADX WARN: Code duplicated, block: B:228:0x087e  */
    /* JADX WARN: Code duplicated, block: B:229:0x0881  */
    /* JADX WARN: Code duplicated, block: B:232:0x088c  */
    /* JADX WARN: Code duplicated, block: B:234:0x0895  */
    /* JADX WARN: Code duplicated, block: B:237:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:240:0x08d9  */
    /* JADX WARN: Code duplicated, block: B:241:0x08dd  */
    /* JADX WARN: Code duplicated, block: B:244:0x08fc  */
    /* JADX WARN: Code duplicated, block: B:246:0x090a  */
    /* JADX WARN: Code duplicated, block: B:249:0x0929  */
    /* JADX WARN: Code duplicated, block: B:252:0x0932  */
    /* JADX WARN: Code duplicated, block: B:254:0x0935  */
    /* JADX WARN: Code duplicated, block: B:256:0x0952  */
    /* JADX WARN: Code duplicated, block: B:258:0x09f1  */
    /* JADX WARN: Code duplicated, block: B:260:0x0a04  */
    /* JADX WARN: Code duplicated, block: B:264:0x0a89  */
    /* JADX WARN: Code duplicated, block: B:267:0x0a92  */
    /* JADX WARN: Code duplicated, block: B:269:0x0a95  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:270:0x0aaa  */
    /* JADX WARN: Code duplicated, block: B:273:0x0ab5  */
    /* JADX WARN: Code duplicated, block: B:276:0x0abe  */
    /* JADX WARN: Code duplicated, block: B:278:0x0ac1  */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:280:0x0acd  */
    /* JADX WARN: Code duplicated, block: B:281:0x0ad0  */
    /* JADX WARN: Code duplicated, block: B:283:0x0b4c  */
    /* JADX WARN: Code duplicated, block: B:285:0x0b5a  */
    /* JADX WARN: Code duplicated, block: B:286:0x0b5d  */
    /* JADX WARN: Code duplicated, block: B:291:0x0be1  */
    /* JADX WARN: Code duplicated, block: B:293:0x0be7  */
    /* JADX WARN: Code duplicated, block: B:296:0x0c00  */
    /* JADX WARN: Code duplicated, block: B:299:0x0c0c  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:301:0x0c0f  */
    /* JADX WARN: Code duplicated, block: B:302:0x0c1e  */
    /* JADX WARN: Code duplicated, block: B:306:0x0c4b  */
    /* JADX WARN: Code duplicated, block: B:310:0x0c5d  */
    /* JADX WARN: Code duplicated, block: B:313:0x0c7a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    /* JADX WARN: Code duplicated, block: B:322:0x0c8f  */
    /* JADX WARN: Code duplicated, block: B:324:0x0c92  */
    /* JADX WARN: Code duplicated, block: B:325:0x0d32  */
    /* JADX WARN: Code duplicated, block: B:328:0x0d40  */
    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    /* JADX WARN: Code duplicated, block: B:332:0x0d4b  */
    /* JADX WARN: Code duplicated, block: B:340:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    /* JADX WARN: Code duplicated, block: B:41:0x007c  */
    /* JADX WARN: Code duplicated, block: B:42:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0089  */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x009a  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:73:0x0128  */
    /* JADX WARN: Code duplicated, block: B:76:0x0134  */
    /* JADX WARN: Code duplicated, block: B:77:0x0138  */
    /* JADX WARN: Code duplicated, block: B:80:0x0159  */
    /* JADX WARN: Code duplicated, block: B:82:0x0167  */
    /* JADX WARN: Code duplicated, block: B:85:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:94:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:97:0x0206  */
    /* JADX WARN: Code duplicated, block: B:98:0x0209  */
    /* JADX WARN: Instruction removed from duplicated block: B:124:0x0372, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:147:0x03f1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:254:0x0935, please report this as an issue */
    public static final void q1ORKN(final BankPPSTxnMeta bankPPSTxnMetadata, String str, final BankPPSBalanceState bankPPSBalanceState, final BankPPSInternationalTxnDetails bankPPSInternationalTxnDetails, final FgkUs1 communicator, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        String str2;
        int i13;
        int i14;
        boolean zANB31q;
        int i15;
        int i16;
        String str3;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        androidx.compose.ui.graphics.ANa7XE.MY3jR mY3jR2;
        int i17;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        String header;
        String str4;
        int i18;
        androidx.compose.ui.text.font.VI3TfJlk.MY3jR mY3jR3;
        androidx.compose.ui.text.font.ZKBAd.MY3jR mY3jR4;
        int i19;
        int i20;
        boolean z10;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        String str5;
        String str6;
        ArrayList<BankPPSTimeline> timeLine;
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo;
        boolean z11;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        final String str7;
        String referenceSecondDescription;
        String header2;
        String str8;
        List<BankPPSPairDetails> paymentDetails;
        Integer numValueOf;
        List<BankPPSPairDetails> paymentDetails2;
        int i21;
        int i22;
        androidx.compose.ui.JQAVH.MY3jR mY3jR5;
        int iEszJ2B0a3;
        Function0 function0EszJ2B0a3;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3;
        Integer num;
        Function2 function2AXYSYCVY3;
        String field;
        String value;
        String str9;
        List<BankPPSPairDetails> convertedDetails;
        Integer numValueOf2;
        List<BankPPSPairDetails> convertedDetails2;
        int i23;
        int i24;
        BankPPSPairDetails bankPPSPairDetails;
        androidx.compose.ui.JQAVH.MY3jR mY3jR6;
        int iEszJ2B0a4;
        Function0 function0EszJ2B0a4;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4;
        Function2 function2AXYSYCVY4;
        androidx.compose.foundation.layout.BcXKTU bcXKTU;
        String field2;
        boolean z12;
        String str10;
        String field3;
        androidx.compose.runtime.SFMiYa sFMiYa4;
        String field4;
        boolean z13;
        androidx.compose.ui.JQAVH.MY3jR mY3jR7;
        String field5;
        boolean z14;
        String value2;
        String str11;
        boolean z15;
        String value3;
        String str12;
        String str13;
        final BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo2;
        String umnNo;
        boolean z16;
        String referenceNo;
        boolean z17;
        int i25;
        String referenceDescription;
        boolean z18;
        boolean zANB31q2;
        Object objSgXstV2;
        boolean z19;
        boolean z20;
        Object objSgXstV3;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(bankPPSTxnMetadata, "bankPPSTxnMetadata");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-722938660);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(bankPPSTxnMetadata) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i26 = i11 & 2;
        if (i26 == 0) {
            if ((i10 & 48) == 0) {
                str2 = str;
                i12 |= sFMiYaMK94T.mTWLV(str2) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= 384;
            } else if ((i10 & 384) == 0) {
                if (sFMiYaMK94T.mTWLV(bankPPSBalanceState)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(bankPPSInternationalTxnDetails)) {
                    i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i14;
            }
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if ((i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) == 0) {
                    zANB31q = sFMiYaMK94T.mTWLV(communicator);
                } else {
                    zANB31q = sFMiYaMK94T.aNB31q(communicator);
                }
                if (zANB31q) {
                    i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i15 = 8192;
                }
                i12 |= i15;
            }
            i16 = i12;
            if ((i16 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i26 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-722938660, i16, -1, "com.paytmbank.ppssdk.view.widget.TimeLineView (BankPPSUnifiedSheetView.kt:56)");
                }
                mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
                mY3jR2 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY;
                androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhOZ7qYn, mY3jR2.dUI84(), r11p5ikb.GU39Hcg.zDWsfFRp(5, 5, 0, 0, 12, null));
                i17 = KPH7ZX6.dimen_15dp;
                androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(jqavhELbhX59K, yse280u.XbU7b.eszJ2B0a(i17, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_24dp, sFMiYaMK94T, 0));
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR8 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR8.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR9 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR9.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR9.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR9.dUI84());
                function2AXYSYCVY = mY3jR9.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR9.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn2 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR8.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn2);
                function0EszJ2B0a2 = mY3jR9.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR9.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR9.dUI84());
                function2AXYSYCVY2 = mY3jR9.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR9.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU2 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                header = bankPPSTxnMetadata.getHeader();
                if (header == null) {
                    str4 = "";
                } else {
                    str4 = header;
                }
                i18 = PxxW8Q1.bank_pps_color_101010;
                long jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(i18, sFMiYaMK94T, 0);
                long jQ1ORKN = N5qkh45.q1ORKN(KPH7ZX6.dimen_24sp, sFMiYaMK94T);
                mY3jR3 = androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA;
                androidx.compose.ui.text.font.RNKsLmd rNKsLmdZDWsfFRp = mY3jR3.zDWsfFRp();
                mY3jR4 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA;
                androidx.compose.ui.text.ZTkvew3 zTkvew3 = new androidx.compose.ui.text.ZTkvew3(jEszJ2B0a, jQ1ORKN, mY3jR4.aXYSYCVY(), null, null, rNKsLmdZDWsfFRp, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777176, null);
                i19 = 1;
                androidx.compose.material.HTDmd.aXYSYCVY(str4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3, sFMiYaMK94T, 0, 0, 65534);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU2, mY3jR, 1.0f, false, 2, null), sFMiYaMK94T, 0);
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(S9Hj6Bxi.bank_pps_ic_pps_close, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_32dp, sFMiYaMK94T, 0));
                sFMiYaMK94T.rJCQt16(1440296282);
                i20 = i16 & 57344;
                if (i20 != 16384 || ((i16 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 && sFMiYaMK94T.aNB31q(communicator))) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: M8.IulfvIP
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HX5kI.aXYSYCVY(communicator);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, null, androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhJAM6dcNA, true, null, null, (Function0) objSgXstV, 6, null), mY3jR8.osx7Pl0E(), null, 0.0f, null, sFMiYaMK94T, 3120, 112);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i17, sFMiYa2, 0)), sFMiYa2, 0);
                sFMiYa2.rJCQt16(-516976738);
                if (bankPPSTxnMetadata.getBankPPSTxnReferenceInfo() != null) {
                    bankPPSTxnReferenceInfo2 = bankPPSTxnMetadata.getBankPPSTxnReferenceInfo();
                    sFMiYa2.rJCQt16(-516972404);
                    umnNo = bankPPSTxnReferenceInfo2.getUmnNo();
                    if (umnNo != null || umnNo.length() == 0) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if (!z16) {
                        String str14 = bankPPSTxnReferenceInfo2.getUmnLabel() + " " + bankPPSTxnReferenceInfo2.getUmnNo();
                        sFMiYa2.rJCQt16(-516967613);
                        boolean zANB31q3 = sFMiYa2.aNB31q(bankPPSTxnReferenceInfo2);
                        if (i20 != 16384 || ((i16 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 && sFMiYa2.aNB31q(communicator))) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        z20 = zANB31q3 | z19;
                        objSgXstV3 = sFMiYa2.sgXstV();
                        if (z20 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: M8.AJaMBK
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HX5kI.osx7Pl0E(bankPPSTxnReferenceInfo2, communicator);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV3);
                        }
                        sFMiYa2.uYRSwDm();
                        uTIfLNK0(str14, (Function0) objSgXstV3, sFMiYa2, 0);
                    }
                    sFMiYa2.uYRSwDm();
                    int i27 = KPH7ZX6.bank_pps_dimen_10dp;
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i27, sFMiYa2, 0)), sFMiYa2, 0);
                    sFMiYa2.rJCQt16(-516956679);
                    referenceNo = bankPPSTxnReferenceInfo2.getReferenceNo();
                    if (referenceNo != null || referenceNo.length() == 0) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        i25 = 0;
                    } else {
                        String str15 = bankPPSTxnReferenceInfo2.getReferenceLabel() + " " + bankPPSTxnReferenceInfo2.getReferenceNo();
                        sFMiYa2.rJCQt16(-516951330);
                        if (i20 != 16384 || ((i16 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 && sFMiYa2.aNB31q(communicator))) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zANB31q2 = z18 | sFMiYa2.aNB31q(bankPPSTxnReferenceInfo2);
                        objSgXstV2 = sFMiYa2.sgXstV();
                        if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: M8.IstGFG
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HX5kI.eLbhX59K(communicator, bankPPSTxnReferenceInfo2);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        }
                        sFMiYa2.uYRSwDm();
                        i25 = 0;
                        uTIfLNK0(str15, (Function0) objSgXstV2, sFMiYa2, 0);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i27, sFMiYa2, i25)), sFMiYa2, i25);
                    referenceDescription = bankPPSTxnReferenceInfo2.getReferenceDescription();
                    sFMiYa2.rJCQt16(-516941778);
                    if (referenceDescription != null) {
                        sFMiYa2.rJCQt16(-516941110);
                        if (!StringsKt.isBlank(referenceDescription)) {
                            androidx.compose.material.HTDmd.aXYSYCVY(referenceDescription, null, yse280u.AAnYcst.eszJ2B0a(i18, sFMiYa2, 0), N5qkh45.q1ORKN(KPH7ZX6.dimen_14sp, sFMiYa2), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(0L, 0L, mY3jR4.dUI84(), null, null, mY3jR3.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.zDWsfFRp(1.5d), null, null, null, 0, 0, null, 16646107, null), sFMiYa2, 0, 0, 65522);
                            sFMiYa2 = sFMiYa2;
                        }
                        sFMiYa2.uYRSwDm();
                        Unit unit = Unit.INSTANCE;
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i17, sFMiYa2, 0)), sFMiYa2, 0);
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.rJCQt16(-516919581);
                if (str3 == null) {
                    str5 = str3;
                } else {
                    String str16 = str3;
                    androidx.compose.runtime.SFMiYa sFMiYa5 = sFMiYa2;
                    androidx.compose.material.HTDmd.aXYSYCVY(str16, null, mY3jR2.eLbhX59K(), N5qkh45.q1ORKN(KPH7ZX6.bank_pps_dimen_13sp, sFMiYa2), null, mY3jR4.dUI84(), mY3jR3.zDWsfFRp(), 0L, null, null, N5qkh45.q1ORKN(KPH7ZX6.dimen_2sp, sFMiYa2), 0, false, 0, 0, null, null, sFMiYa5, 196992, 0, 129938);
                    str5 = str16;
                    sFMiYa2 = sFMiYa5;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i17, sFMiYa2, 0)), sFMiYa2, 0);
                N5qkh45.oZ7qYn(0, sFMiYa2);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_20dp, sFMiYa2, 0)), sFMiYa2, 0);
                sFMiYa2.rJCQt16(-516895823);
                if (bankPPSInternationalTxnDetails != null) {
                    header2 = bankPPSTxnMetadata.getHeader();
                    if (header2 == null) {
                        str8 = "";
                    } else {
                        str8 = header2;
                    }
                    androidx.compose.runtime.SFMiYa sFMiYa6 = sFMiYa2;
                    androidx.compose.material.HTDmd.aXYSYCVY(str8, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(yse280u.AAnYcst.eszJ2B0a(i18, sFMiYa2, 0), N5qkh45.q1ORKN(KPH7ZX6.dimen_14sp, sFMiYa2), mY3jR4.aXYSYCVY(), null, null, mY3jR3.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777176, null), sFMiYa6, 0, 0, 65534);
                    sFMiYa2 = sFMiYa6;
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_16dp, sFMiYa2, 0)), sFMiYa2, 0);
                    paymentDetails = bankPPSInternationalTxnDetails.getPaymentDetails();
                    if (paymentDetails != null) {
                        numValueOf = Integer.valueOf(CollectionsKt.getLastIndex(paymentDetails));
                    } else {
                        numValueOf = null;
                    }
                    paymentDetails2 = bankPPSInternationalTxnDetails.getPaymentDetails();
                    sFMiYa2.rJCQt16(-516877611);
                    if (paymentDetails2 == null) {
                        str6 = str5;
                        i22 = 0;
                    } else {
                        i21 = 0;
                        for (Object obj : paymentDetails2) {
                            int i28 = i21 + 1;
                            if (i21 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            BankPPSPairDetails bankPPSPairDetails2 = (BankPPSPairDetails) obj;
                            mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            androidx.compose.ui.JQAVH jqavhOZ7qYn3 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR5, 0.0f, i19, null);
                            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYa2, 48);
                            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYa2.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhOZ7qYn3);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR10 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            String str17 = str5;
                            function0EszJ2B0a3 = mY3jR10.eszJ2B0a();
                            if (sFMiYa2.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa2.rjljd6i();
                            if (sFMiYa2.eImdmIyv()) {
                                sFMiYa2.rrOpSI(function0EszJ2B0a3);
                            } else {
                                sFMiYa2.ivfTYNl();
                            }
                            sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                            num = numValueOf;
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY2, mY3jR10.ivfTYNl());
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR10.dUI84());
                            function2AXYSYCVY3 = mY3jR10.aXYSYCVY();
                            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                            }
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR10.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU3 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            field = bankPPSPairDetails2.getField();
                            if (field == null) {
                                field = "";
                            }
                            int i29 = PxxW8Q1.bank_pps_color_101010;
                            long jEszJ2B0a2 = yse280u.AAnYcst.eszJ2B0a(i29, sFMiYa2, 0);
                            int i30 = KPH7ZX6.bank_pps_dimen_12sp;
                            long jQ1ORKN2 = N5qkh45.q1ORKN(i30, sFMiYa2);
                            androidx.compose.ui.text.font.VI3TfJlk.MY3jR mY3jR11 = androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA;
                            androidx.compose.ui.text.font.RNKsLmd rNKsLmdZDWsfFRp2 = mY3jR11.zDWsfFRp();
                            androidx.compose.ui.text.font.ZKBAd.MY3jR mY3jR12 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA;
                            androidx.compose.runtime.SFMiYa sFMiYa7 = sFMiYa2;
                            androidx.compose.material.HTDmd.aXYSYCVY(field, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(jEszJ2B0a2, jQ1ORKN2, mY3jR12.oZ7qYn(), null, null, rNKsLmdZDWsfFRp2, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777176, null), sFMiYa7, 0, 0, 65534);
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU3, mY3jR5, 1.0f, false, 2, null), sFMiYa7, 0);
                            value = bankPPSPairDetails2.getValue();
                            if (value == null) {
                                str9 = "";
                            } else {
                                str9 = value;
                            }
                            androidx.compose.material.HTDmd.aXYSYCVY(str9, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(yse280u.AAnYcst.eszJ2B0a(i29, sFMiYa7, 0), N5qkh45.q1ORKN(i30, sFMiYa7), mY3jR12.oZ7qYn(), null, null, mY3jR11.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777176, null), sFMiYa7, 0, 0, 65534);
                            sFMiYa2 = sFMiYa7;
                            sFMiYa2.dUI84();
                            sFMiYa2.rJCQt16(-516837697);
                            if (num != null || num.intValue() != i21) {
                                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR5, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_20dp, sFMiYa2, 0)), sFMiYa2, 0);
                            }
                            sFMiYa2.uYRSwDm();
                            str5 = str17;
                            i21 = i28;
                            numValueOf = num;
                            i19 = 1;
                        }
                        str6 = str5;
                        i22 = 0;
                        Unit unit2 = Unit.INSTANCE;
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH.MY3jR mY3jR13 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    int i31 = KPH7ZX6.dimen_5dp;
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR13, yse280u.XbU7b.eszJ2B0a(i31, sFMiYa2, i22)), sFMiYa2, i22);
                    androidx.compose.material.LksRT6.eszJ2B0a(null, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.eLbhX59K(), fxz8mb.GU39Hcg.qLLw0g((float) 0.5d), 0.0f, sFMiYa2, 432, 9);
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR13, yse280u.XbU7b.eszJ2B0a(i31, sFMiYa2, i22)), sFMiYa2, i22);
                    convertedDetails = bankPPSInternationalTxnDetails.getConvertedDetails();
                    if (convertedDetails != null) {
                        numValueOf2 = Integer.valueOf(CollectionsKt.getLastIndex(convertedDetails));
                    } else {
                        numValueOf2 = null;
                    }
                    convertedDetails2 = bankPPSInternationalTxnDetails.getConvertedDetails();
                    sFMiYa2.rJCQt16(-516817955);
                    if (convertedDetails2 == null) {
                        i24 = 0;
                    } else {
                        i23 = 0;
                        for (Object obj2 : convertedDetails2) {
                            int i32 = i23 + 1;
                            if (i23 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            bankPPSPairDetails = (BankPPSPairDetails) obj2;
                            mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            androidx.compose.ui.JQAVH jqavhOZ7qYn4 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR6, 0.0f, 1, null);
                            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYa2, 48);
                            iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYa2.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhOZ7qYn4);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR14 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            function0EszJ2B0a4 = mY3jR14.eszJ2B0a();
                            if (sFMiYa2.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa2.rjljd6i();
                            if (sFMiYa2.eImdmIyv()) {
                                sFMiYa2.rrOpSI(function0EszJ2B0a4);
                            } else {
                                sFMiYa2.ivfTYNl();
                            }
                            sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdAXYSYCVY3, mY3jR14.ivfTYNl());
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR14.dUI84());
                            function2AXYSYCVY4 = mY3jR14.aXYSYCVY();
                            if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                            }
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR14.osx7Pl0E());
                            bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            field2 = bankPPSPairDetails.getField();
                            if (field2 == null && StringsKt.equals(field2, "Conversion Rate", true)) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                sFMiYa2.rJCQt16(-1993234554);
                                str13 = bankPPSPairDetails.getField() + ": ";
                                if (str13 == null) {
                                    str13 = "";
                                }
                                androidx.compose.runtime.SFMiYa sFMiYa8 = sFMiYa2;
                                str10 = "Conversion Rate";
                                androidx.compose.material.HTDmd.aXYSYCVY(str13, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(yse280u.AAnYcst.eszJ2B0a(PxxW8Q1.bank_pps_color_8a101010, sFMiYa2, 0), N5qkh45.q1ORKN(KPH7ZX6.bank_pps_dimen_12sp, sFMiYa2), null, null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777180, null), sFMiYa8, 0, 0, 65534);
                                sFMiYa4 = sFMiYa8;
                                sFMiYa4.uYRSwDm();
                            } else {
                                str10 = "Conversion Rate";
                                sFMiYa2.rJCQt16(-1992737841);
                                field3 = bankPPSPairDetails.getField();
                                if (field3 == null) {
                                    field3 = "";
                                }
                                androidx.compose.runtime.SFMiYa sFMiYa9 = sFMiYa2;
                                androidx.compose.material.HTDmd.aXYSYCVY(field3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(yse280u.AAnYcst.eszJ2B0a(PxxW8Q1.bank_pps_color_101010, sFMiYa2, 0), N5qkh45.q1ORKN(KPH7ZX6.bank_pps_dimen_12sp, sFMiYa2), null, null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777180, null), sFMiYa9, 0, 0, 65534);
                                sFMiYa4 = sFMiYa9;
                                sFMiYa4.uYRSwDm();
                            }
                            sFMiYa4.rJCQt16(905565331);
                            field4 = bankPPSPairDetails.getField();
                            if (field4 != null || StringsKt.equals(field4, str10, true)) {
                                z13 = false;
                            } else {
                                z13 = true;
                            }
                            if (z13) {
                                mY3jR7 = mY3jR6;
                                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR7, 1.0f, false, 2, null), sFMiYa4, 0);
                            } else {
                                mY3jR7 = mY3jR6;
                            }
                            sFMiYa4.uYRSwDm();
                            field5 = bankPPSPairDetails.getField();
                            if (field5 == null && StringsKt.equals(field5, str10, true)) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa4.rJCQt16(-1992010643);
                                value3 = bankPPSPairDetails.getValue();
                                if (value3 == null) {
                                    str12 = "";
                                } else {
                                    str12 = value3;
                                }
                                androidx.compose.runtime.SFMiYa sFMiYa10 = sFMiYa4;
                                androidx.compose.material.HTDmd.aXYSYCVY(str12, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(yse280u.AAnYcst.eszJ2B0a(PxxW8Q1.bank_pps_color_8a101010, sFMiYa4, 0), N5qkh45.q1ORKN(KPH7ZX6.bank_pps_dimen_12sp, sFMiYa4), null, null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777180, null), sFMiYa10, 0, 0, 65534);
                                sFMiYa2 = sFMiYa10;
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa4.rJCQt16(-1991520657);
                                value2 = bankPPSPairDetails.getValue();
                                if (value2 == null) {
                                    str11 = "";
                                } else {
                                    str11 = value2;
                                }
                                androidx.compose.runtime.SFMiYa sFMiYa11 = sFMiYa4;
                                androidx.compose.material.HTDmd.aXYSYCVY(str11, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(yse280u.AAnYcst.eszJ2B0a(PxxW8Q1.bank_pps_color_101010, sFMiYa4, 0), N5qkh45.q1ORKN(KPH7ZX6.bank_pps_dimen_12sp, sFMiYa4), null, null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777180, null), sFMiYa11, 0, 0, 65534);
                                sFMiYa2 = sFMiYa11;
                                sFMiYa2.uYRSwDm();
                            }
                            sFMiYa2.dUI84();
                            sFMiYa2.rJCQt16(-516739286);
                            if (numValueOf2 != 0 || numValueOf2.intValue() != i23) {
                                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR7, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_4dp, sFMiYa2, 0)), sFMiYa2, 0);
                            }
                            sFMiYa2.uYRSwDm();
                            sFMiYa2.rJCQt16(-516734796);
                            if (numValueOf2 == 0 && i23 == numValueOf2.intValue() - 1) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (z15) {
                                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR7, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_8dp, sFMiYa2, 0)), sFMiYa2, 0);
                            }
                            sFMiYa2.uYRSwDm();
                            i23 = i32;
                            numValueOf2 = numValueOf2;
                        }
                        i24 = 0;
                        Unit unit3 = Unit.INSTANCE;
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH.MY3jR mY3jR15 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    int i33 = KPH7ZX6.dimen_23dp;
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR15, yse280u.XbU7b.eszJ2B0a(i33, sFMiYa2, i24)), sFMiYa2, i24);
                    N5qkh45.oZ7qYn(i24, sFMiYa2);
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR15, yse280u.XbU7b.eszJ2B0a(i33, sFMiYa2, i24)), sFMiYa2, i24);
                } else {
                    str6 = str5;
                }
                sFMiYa2.uYRSwDm();
                timeLine = bankPPSTxnMetadata.getTimeLine();
                sFMiYa2.rJCQt16(-516721891);
                if (timeLine != null) {
                    uYRSwDm(timeLine, bankPPSBalanceState, communicator, sFMiYa2, ((i16 >> 3) & 112) | ((i16 >> 6) & 896));
                    Unit unit4 = Unit.INSTANCE;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.rJCQt16(-516719246);
                bankPPSTxnReferenceInfo = bankPPSTxnMetadata.getBankPPSTxnReferenceInfo();
                if (bankPPSTxnReferenceInfo != null || (referenceSecondDescription = bankPPSTxnReferenceInfo.getReferenceSecondDescription()) == null) {
                    z11 = false;
                } else if (referenceSecondDescription.length() > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    androidx.compose.ui.JQAVH.MY3jR mY3jR16 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR16, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_15dp, sFMiYa2, 0)), sFMiYa2, 0);
                    N5qkh45.oZ7qYn(0, sFMiYa2);
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR16, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_16dp, sFMiYa2, 0)), sFMiYa2, 0);
                    sFMiYa3 = sFMiYa2;
                    B7jyquGm.zDWsfFRp(bankPPSTxnMetadata.getBankPPSTxnReferenceInfo().getReferenceSecondDescription(), null, new androidx.compose.ui.text.ZTkvew3(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.zDWsfFRp(1.5d), null, null, new androidx.compose.ui.text.style.GU39Hcg(androidx.compose.ui.text.style.GU39Hcg.MY3jR.eszJ2B0a.eszJ2B0a(), androidx.compose.ui.text.style.GU39Hcg.RFQ3AA8.eszJ2B0a.aXYSYCVY(), null), 0, 0, null, 15597531, null), false, 0, 0, null, null, N5qkh45.q1ORKN(KPH7ZX6.dimen_14sp, sFMiYa2), 0, null, sFMiYa3, 0, 0, 1786);
                } else {
                    sFMiYa3 = sFMiYa2;
                }
                sFMiYa3.uYRSwDm();
                sFMiYa3.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str7 = str6;
            } else {
                sFMiYaMK94T.qLLw0g();
                str7 = str2;
                sFMiYa3 = sFMiYaMK94T;
            }
            oTtpwHNyeBEo = sFMiYa3.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: M8.UUkLID
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return HX5kI.ivfTYNl(bankPPSTxnMetadata, str7, bankPPSBalanceState, bankPPSInternationalTxnDetails, communicator, i10, i11, (androidx.compose.runtime.SFMiYa) obj3, ((Integer) obj4).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        str2 = str;
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            if (sFMiYaMK94T.mTWLV(bankPPSBalanceState)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (sFMiYaMK94T.aNB31q(bankPPSInternationalTxnDetails)) {
                i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i14 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i12 |= i14;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            if ((i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) == 0) {
                zANB31q = sFMiYaMK94T.mTWLV(communicator);
            } else {
                zANB31q = sFMiYaMK94T.aNB31q(communicator);
            }
            if (zANB31q) {
                i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            } else {
                i15 = 8192;
            }
            i12 |= i15;
        }
        i16 = i12;
        if ((i16 & 9363) == 9362) {
            if (i26 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-722938660, i16, -1, "com.paytmbank.ppssdk.view.widget.TimeLineView (BankPPSUnifiedSheetView.kt:56)");
            }
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn5 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            mY3jR2 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY;
            androidx.compose.ui.JQAVH jqavhELbhX59K2 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhOZ7qYn5, mY3jR2.dUI84(), r11p5ikb.GU39Hcg.zDWsfFRp(5, 5, 0, 0, 12, null));
            i17 = KPH7ZX6.dimen_15dp;
            androidx.compose.ui.JQAVH jqavhQLLw0g2 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(jqavhELbhX59K2, yse280u.XbU7b.eszJ2B0a(i17, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_24dp, sFMiYaMK94T, 0));
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = n1vNRFSd2.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR17 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR17.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR18 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR18.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR18.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR18.dUI84());
            function2AXYSYCVY = mY3jR18.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR18.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn6 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY4 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd2.dUI84(), mY3jR17.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn6);
            function0EszJ2B0a2 = mY3jR18.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY4, mY3jR18.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR18.dUI84());
            function2AXYSYCVY2 = mY3jR18.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR18.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU4 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            header = bankPPSTxnMetadata.getHeader();
            if (header == null) {
                str4 = "";
            } else {
                str4 = header;
            }
            i18 = PxxW8Q1.bank_pps_color_101010;
            long jEszJ2B0a3 = yse280u.AAnYcst.eszJ2B0a(i18, sFMiYaMK94T, 0);
            long jQ1ORKN3 = N5qkh45.q1ORKN(KPH7ZX6.dimen_24sp, sFMiYaMK94T);
            mY3jR3 = androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA;
            androidx.compose.ui.text.font.RNKsLmd rNKsLmdZDWsfFRp3 = mY3jR3.zDWsfFRp();
            mY3jR4 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA;
            androidx.compose.ui.text.ZTkvew3 zTkvew4 = new androidx.compose.ui.text.ZTkvew3(jEszJ2B0a3, jQ1ORKN3, mY3jR4.aXYSYCVY(), null, null, rNKsLmdZDWsfFRp3, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777176, null);
            i19 = 1;
            androidx.compose.material.HTDmd.aXYSYCVY(str4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew4, sFMiYaMK94T, 0, 0, 65534);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU4, mY3jR, 1.0f, false, 2, null), sFMiYaMK94T, 0);
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K2 = yse280u.N1vNRFSd.eLbhX59K(S9Hj6Bxi.bank_pps_ic_pps_close, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhJAM6dcNA2 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_32dp, sFMiYaMK94T, 0));
            sFMiYaMK94T.rJCQt16(1440296282);
            i20 = i16 & 57344;
            if (i20 != 16384) {
                z10 = true;
            } else {
                z10 = true;
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10) {
                objSgXstV = new Function0() { // from class: M8.IulfvIP
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HX5kI.aXYSYCVY(communicator);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function0() { // from class: M8.IulfvIP
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HX5kI.aXYSYCVY(communicator);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K2, null, androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhJAM6dcNA2, true, null, null, (Function0) objSgXstV, 6, null), mY3jR17.osx7Pl0E(), null, 0.0f, null, sFMiYaMK94T, 3120, 112);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i17, sFMiYa2, 0)), sFMiYa2, 0);
            sFMiYa2.rJCQt16(-516976738);
            if (bankPPSTxnMetadata.getBankPPSTxnReferenceInfo() != null) {
                bankPPSTxnReferenceInfo2 = bankPPSTxnMetadata.getBankPPSTxnReferenceInfo();
                sFMiYa2.rJCQt16(-516972404);
                umnNo = bankPPSTxnReferenceInfo2.getUmnNo();
                if (umnNo != null) {
                    z16 = true;
                } else {
                    z16 = true;
                }
                if (!z16) {
                    String str18 = bankPPSTxnReferenceInfo2.getUmnLabel() + " " + bankPPSTxnReferenceInfo2.getUmnNo();
                    sFMiYa2.rJCQt16(-516967613);
                    boolean zANB31q4 = sFMiYa2.aNB31q(bankPPSTxnReferenceInfo2);
                    if (i20 != 16384) {
                        z19 = true;
                    } else {
                        z19 = true;
                    }
                    z20 = zANB31q4 | z19;
                    objSgXstV3 = sFMiYa2.sgXstV();
                    if (z20) {
                        objSgXstV3 = new Function0() { // from class: M8.AJaMBK
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HX5kI.osx7Pl0E(bankPPSTxnReferenceInfo2, communicator);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: M8.AJaMBK
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HX5kI.osx7Pl0E(bankPPSTxnReferenceInfo2, communicator);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV3);
                    }
                    sFMiYa2.uYRSwDm();
                    uTIfLNK0(str18, (Function0) objSgXstV3, sFMiYa2, 0);
                }
                sFMiYa2.uYRSwDm();
                int i210 = KPH7ZX6.bank_pps_dimen_10dp;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i210, sFMiYa2, 0)), sFMiYa2, 0);
                sFMiYa2.rJCQt16(-516956679);
                referenceNo = bankPPSTxnReferenceInfo2.getReferenceNo();
                if (referenceNo != null) {
                    z17 = true;
                } else {
                    z17 = true;
                }
                if (z17) {
                    String str19 = bankPPSTxnReferenceInfo2.getReferenceLabel() + " " + bankPPSTxnReferenceInfo2.getReferenceNo();
                    sFMiYa2.rJCQt16(-516951330);
                    if (i20 != 16384) {
                        z18 = true;
                    } else {
                        z18 = true;
                    }
                    zANB31q2 = z18 | sFMiYa2.aNB31q(bankPPSTxnReferenceInfo2);
                    objSgXstV2 = sFMiYa2.sgXstV();
                    if (zANB31q2) {
                        objSgXstV2 = new Function0() { // from class: M8.IstGFG
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HX5kI.eLbhX59K(communicator, bankPPSTxnReferenceInfo2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new Function0() { // from class: M8.IstGFG
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HX5kI.eLbhX59K(communicator, bankPPSTxnReferenceInfo2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV2);
                    }
                    sFMiYa2.uYRSwDm();
                    i25 = 0;
                    uTIfLNK0(str19, (Function0) objSgXstV2, sFMiYa2, 0);
                } else {
                    i25 = 0;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i210, sFMiYa2, i25)), sFMiYa2, i25);
                referenceDescription = bankPPSTxnReferenceInfo2.getReferenceDescription();
                sFMiYa2.rJCQt16(-516941778);
                if (referenceDescription != null) {
                    sFMiYa2.rJCQt16(-516941110);
                    if (!StringsKt.isBlank(referenceDescription)) {
                        androidx.compose.material.HTDmd.aXYSYCVY(referenceDescription, null, yse280u.AAnYcst.eszJ2B0a(i18, sFMiYa2, 0), N5qkh45.q1ORKN(KPH7ZX6.dimen_14sp, sFMiYa2), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(0L, 0L, mY3jR4.dUI84(), null, null, mY3jR3.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.zDWsfFRp(1.5d), null, null, null, 0, 0, null, 16646107, null), sFMiYa2, 0, 0, 65522);
                        sFMiYa2 = sFMiYa2;
                    }
                    sFMiYa2.uYRSwDm();
                    Unit unit5 = Unit.INSTANCE;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i17, sFMiYa2, 0)), sFMiYa2, 0);
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(-516919581);
            if (str3 == null) {
                str5 = str3;
            } else {
                String str110 = str3;
                androidx.compose.runtime.SFMiYa sFMiYa12 = sFMiYa2;
                androidx.compose.material.HTDmd.aXYSYCVY(str110, null, mY3jR2.eLbhX59K(), N5qkh45.q1ORKN(KPH7ZX6.bank_pps_dimen_13sp, sFMiYa2), null, mY3jR4.dUI84(), mY3jR3.zDWsfFRp(), 0L, null, null, N5qkh45.q1ORKN(KPH7ZX6.dimen_2sp, sFMiYa2), 0, false, 0, 0, null, null, sFMiYa12, 196992, 0, 129938);
                str5 = str110;
                sFMiYa2 = sFMiYa12;
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i17, sFMiYa2, 0)), sFMiYa2, 0);
            N5qkh45.oZ7qYn(0, sFMiYa2);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_20dp, sFMiYa2, 0)), sFMiYa2, 0);
            sFMiYa2.rJCQt16(-516895823);
            if (bankPPSInternationalTxnDetails != null) {
                header2 = bankPPSTxnMetadata.getHeader();
                if (header2 == null) {
                    str8 = "";
                } else {
                    str8 = header2;
                }
                androidx.compose.runtime.SFMiYa sFMiYa13 = sFMiYa2;
                androidx.compose.material.HTDmd.aXYSYCVY(str8, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(yse280u.AAnYcst.eszJ2B0a(i18, sFMiYa2, 0), N5qkh45.q1ORKN(KPH7ZX6.dimen_14sp, sFMiYa2), mY3jR4.aXYSYCVY(), null, null, mY3jR3.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777176, null), sFMiYa13, 0, 0, 65534);
                sFMiYa2 = sFMiYa13;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_16dp, sFMiYa2, 0)), sFMiYa2, 0);
                paymentDetails = bankPPSInternationalTxnDetails.getPaymentDetails();
                if (paymentDetails != null) {
                    numValueOf = Integer.valueOf(CollectionsKt.getLastIndex(paymentDetails));
                } else {
                    numValueOf = null;
                }
                paymentDetails2 = bankPPSInternationalTxnDetails.getPaymentDetails();
                sFMiYa2.rJCQt16(-516877611);
                if (paymentDetails2 == null) {
                    str6 = str5;
                    i22 = 0;
                } else {
                    i21 = 0;
                    while (r2.hasNext()) {
                        int i211 = i21 + 1;
                        if (i21 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        BankPPSPairDetails bankPPSPairDetails3 = (BankPPSPairDetails) obj;
                        mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhOZ7qYn7 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR5, 0.0f, i19, null);
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY5 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYa2, 48);
                        iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYa2.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhOZ7qYn7);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR19 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        String str111 = str5;
                        function0EszJ2B0a3 = mY3jR19.eszJ2B0a();
                        if (sFMiYa2.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa2.rjljd6i();
                        if (sFMiYa2.eImdmIyv()) {
                            sFMiYa2.rrOpSI(function0EszJ2B0a3);
                        } else {
                            sFMiYa2.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                        num = numValueOf;
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY5, mY3jR19.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp7, mY3jR19.dUI84());
                        function2AXYSYCVY3 = mY3jR19.aXYSYCVY();
                        if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                            sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                            sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                        } else {
                            sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                            sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E7, mY3jR19.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU5 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        field = bankPPSPairDetails3.getField();
                        if (field == null) {
                            field = "";
                        }
                        int i212 = PxxW8Q1.bank_pps_color_101010;
                        long jEszJ2B0a4 = yse280u.AAnYcst.eszJ2B0a(i212, sFMiYa2, 0);
                        int i34 = KPH7ZX6.bank_pps_dimen_12sp;
                        long jQ1ORKN4 = N5qkh45.q1ORKN(i34, sFMiYa2);
                        androidx.compose.ui.text.font.VI3TfJlk.MY3jR mY3jR110 = androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA;
                        androidx.compose.ui.text.font.RNKsLmd rNKsLmdZDWsfFRp4 = mY3jR110.zDWsfFRp();
                        androidx.compose.ui.text.font.ZKBAd.MY3jR mY3jR111 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA;
                        androidx.compose.runtime.SFMiYa sFMiYa14 = sFMiYa2;
                        androidx.compose.material.HTDmd.aXYSYCVY(field, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(jEszJ2B0a4, jQ1ORKN4, mY3jR111.oZ7qYn(), null, null, rNKsLmdZDWsfFRp4, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777176, null), sFMiYa14, 0, 0, 65534);
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU5, mY3jR5, 1.0f, false, 2, null), sFMiYa14, 0);
                        value = bankPPSPairDetails3.getValue();
                        if (value == null) {
                            str9 = "";
                        } else {
                            str9 = value;
                        }
                        androidx.compose.material.HTDmd.aXYSYCVY(str9, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(yse280u.AAnYcst.eszJ2B0a(i212, sFMiYa14, 0), N5qkh45.q1ORKN(i34, sFMiYa14), mY3jR111.oZ7qYn(), null, null, mY3jR110.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777176, null), sFMiYa14, 0, 0, 65534);
                        sFMiYa2 = sFMiYa14;
                        sFMiYa2.dUI84();
                        sFMiYa2.rJCQt16(-516837697);
                        if (num != null) {
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR5, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_20dp, sFMiYa2, 0)), sFMiYa2, 0);
                        }
                        sFMiYa2.uYRSwDm();
                        str5 = str111;
                        i21 = i211;
                        numValueOf = num;
                        i19 = 1;
                    }
                    str6 = str5;
                    i22 = 0;
                    Unit unit6 = Unit.INSTANCE;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH.MY3jR mY3jR112 = androidx.compose.ui.JQAVH.eszJ2B0a;
                int i35 = KPH7ZX6.dimen_5dp;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR112, yse280u.XbU7b.eszJ2B0a(i35, sFMiYa2, i22)), sFMiYa2, i22);
                androidx.compose.material.LksRT6.eszJ2B0a(null, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.eLbhX59K(), fxz8mb.GU39Hcg.qLLw0g((float) 0.5d), 0.0f, sFMiYa2, 432, 9);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR112, yse280u.XbU7b.eszJ2B0a(i35, sFMiYa2, i22)), sFMiYa2, i22);
                convertedDetails = bankPPSInternationalTxnDetails.getConvertedDetails();
                if (convertedDetails != null) {
                    numValueOf2 = Integer.valueOf(CollectionsKt.getLastIndex(convertedDetails));
                } else {
                    numValueOf2 = null;
                }
                convertedDetails2 = bankPPSInternationalTxnDetails.getConvertedDetails();
                sFMiYa2.rJCQt16(-516817955);
                if (convertedDetails2 == null) {
                    i24 = 0;
                } else {
                    i23 = 0;
                    while (r1.hasNext()) {
                        int i36 = i23 + 1;
                        if (i23 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        bankPPSPairDetails = (BankPPSPairDetails) obj2;
                        mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhOZ7qYn8 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR6, 0.0f, 1, null);
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY6 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYa2, 48);
                        iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYa2.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhOZ7qYn8);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR113 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a4 = mY3jR113.eszJ2B0a();
                        if (sFMiYa2.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa2.rjljd6i();
                        if (sFMiYa2.eImdmIyv()) {
                            sFMiYa2.rrOpSI(function0EszJ2B0a4);
                        } else {
                            sFMiYa2.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdAXYSYCVY6, mY3jR113.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp8, mY3jR113.dUI84());
                        function2AXYSYCVY4 = mY3jR113.aXYSYCVY();
                        if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                        } else {
                            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E8, mY3jR113.osx7Pl0E());
                        bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        field2 = bankPPSPairDetails.getField();
                        if (field2 == null) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            sFMiYa2.rJCQt16(-1993234554);
                            str13 = bankPPSPairDetails.getField() + ": ";
                            if (str13 == null) {
                                str13 = "";
                            }
                            androidx.compose.runtime.SFMiYa sFMiYa15 = sFMiYa2;
                            str10 = "Conversion Rate";
                            androidx.compose.material.HTDmd.aXYSYCVY(str13, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(yse280u.AAnYcst.eszJ2B0a(PxxW8Q1.bank_pps_color_8a101010, sFMiYa2, 0), N5qkh45.q1ORKN(KPH7ZX6.bank_pps_dimen_12sp, sFMiYa2), null, null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777180, null), sFMiYa15, 0, 0, 65534);
                            sFMiYa4 = sFMiYa15;
                            sFMiYa4.uYRSwDm();
                        } else {
                            str10 = "Conversion Rate";
                            sFMiYa2.rJCQt16(-1992737841);
                            field3 = bankPPSPairDetails.getField();
                            if (field3 == null) {
                                field3 = "";
                            }
                            androidx.compose.runtime.SFMiYa sFMiYa16 = sFMiYa2;
                            androidx.compose.material.HTDmd.aXYSYCVY(field3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(yse280u.AAnYcst.eszJ2B0a(PxxW8Q1.bank_pps_color_101010, sFMiYa2, 0), N5qkh45.q1ORKN(KPH7ZX6.bank_pps_dimen_12sp, sFMiYa2), null, null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777180, null), sFMiYa16, 0, 0, 65534);
                            sFMiYa4 = sFMiYa16;
                            sFMiYa4.uYRSwDm();
                        }
                        sFMiYa4.rJCQt16(905565331);
                        field4 = bankPPSPairDetails.getField();
                        if (field4 != null) {
                            z13 = false;
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            mY3jR7 = mY3jR6;
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR7, 1.0f, false, 2, null), sFMiYa4, 0);
                        } else {
                            mY3jR7 = mY3jR6;
                        }
                        sFMiYa4.uYRSwDm();
                        field5 = bankPPSPairDetails.getField();
                        if (field5 == null) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        if (z14) {
                            sFMiYa4.rJCQt16(-1992010643);
                            value3 = bankPPSPairDetails.getValue();
                            if (value3 == null) {
                                str12 = "";
                            } else {
                                str12 = value3;
                            }
                            androidx.compose.runtime.SFMiYa sFMiYa17 = sFMiYa4;
                            androidx.compose.material.HTDmd.aXYSYCVY(str12, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(yse280u.AAnYcst.eszJ2B0a(PxxW8Q1.bank_pps_color_8a101010, sFMiYa4, 0), N5qkh45.q1ORKN(KPH7ZX6.bank_pps_dimen_12sp, sFMiYa4), null, null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777180, null), sFMiYa17, 0, 0, 65534);
                            sFMiYa2 = sFMiYa17;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa4.rJCQt16(-1991520657);
                            value2 = bankPPSPairDetails.getValue();
                            if (value2 == null) {
                                str11 = "";
                            } else {
                                str11 = value2;
                            }
                            androidx.compose.runtime.SFMiYa sFMiYa18 = sFMiYa4;
                            androidx.compose.material.HTDmd.aXYSYCVY(str11, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(yse280u.AAnYcst.eszJ2B0a(PxxW8Q1.bank_pps_color_101010, sFMiYa4, 0), N5qkh45.q1ORKN(KPH7ZX6.bank_pps_dimen_12sp, sFMiYa4), null, null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777180, null), sFMiYa18, 0, 0, 65534);
                            sFMiYa2 = sFMiYa18;
                            sFMiYa2.uYRSwDm();
                        }
                        sFMiYa2.dUI84();
                        sFMiYa2.rJCQt16(-516739286);
                        if (numValueOf2 != 0) {
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR7, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_4dp, sFMiYa2, 0)), sFMiYa2, 0);
                        } else {
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR7, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_4dp, sFMiYa2, 0)), sFMiYa2, 0);
                        }
                        sFMiYa2.uYRSwDm();
                        sFMiYa2.rJCQt16(-516734796);
                        if (numValueOf2 == 0) {
                            z15 = false;
                        } else {
                            z15 = false;
                        }
                        if (z15) {
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR7, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_8dp, sFMiYa2, 0)), sFMiYa2, 0);
                        }
                        sFMiYa2.uYRSwDm();
                        i23 = i36;
                        numValueOf2 = numValueOf2;
                    }
                    i24 = 0;
                    Unit unit7 = Unit.INSTANCE;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH.MY3jR mY3jR114 = androidx.compose.ui.JQAVH.eszJ2B0a;
                int i37 = KPH7ZX6.dimen_23dp;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR114, yse280u.XbU7b.eszJ2B0a(i37, sFMiYa2, i24)), sFMiYa2, i24);
                N5qkh45.oZ7qYn(i24, sFMiYa2);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR114, yse280u.XbU7b.eszJ2B0a(i37, sFMiYa2, i24)), sFMiYa2, i24);
            } else {
                str6 = str5;
            }
            sFMiYa2.uYRSwDm();
            timeLine = bankPPSTxnMetadata.getTimeLine();
            sFMiYa2.rJCQt16(-516721891);
            if (timeLine != null) {
                uYRSwDm(timeLine, bankPPSBalanceState, communicator, sFMiYa2, ((i16 >> 3) & 112) | ((i16 >> 6) & 896));
                Unit unit8 = Unit.INSTANCE;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(-516719246);
            bankPPSTxnReferenceInfo = bankPPSTxnMetadata.getBankPPSTxnReferenceInfo();
            if (bankPPSTxnReferenceInfo != null) {
                z11 = false;
            } else {
                z11 = false;
            }
            if (z11) {
                androidx.compose.ui.JQAVH.MY3jR mY3jR115 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR115, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_15dp, sFMiYa2, 0)), sFMiYa2, 0);
                N5qkh45.oZ7qYn(0, sFMiYa2);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR115, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_16dp, sFMiYa2, 0)), sFMiYa2, 0);
                sFMiYa3 = sFMiYa2;
                B7jyquGm.zDWsfFRp(bankPPSTxnMetadata.getBankPPSTxnReferenceInfo().getReferenceSecondDescription(), null, new androidx.compose.ui.text.ZTkvew3(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.zDWsfFRp(1.5d), null, null, new androidx.compose.ui.text.style.GU39Hcg(androidx.compose.ui.text.style.GU39Hcg.MY3jR.eszJ2B0a.eszJ2B0a(), androidx.compose.ui.text.style.GU39Hcg.RFQ3AA8.eszJ2B0a.aXYSYCVY(), null), 0, 0, null, 15597531, null), false, 0, 0, null, null, N5qkh45.q1ORKN(KPH7ZX6.dimen_14sp, sFMiYa2), 0, null, sFMiYa3, 0, 0, 1786);
            } else {
                sFMiYa3 = sFMiYa2;
            }
            sFMiYa3.uYRSwDm();
            sFMiYa3.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str7 = str6;
        } else {
            if (i26 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-722938660, i16, -1, "com.paytmbank.ppssdk.view.widget.TimeLineView (BankPPSUnifiedSheetView.kt:56)");
            }
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn9 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            mY3jR2 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY;
            androidx.compose.ui.JQAVH jqavhELbhX59K3 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhOZ7qYn9, mY3jR2.dUI84(), r11p5ikb.GU39Hcg.zDWsfFRp(5, 5, 0, 0, 12, null));
            i17 = KPH7ZX6.dimen_15dp;
            androidx.compose.ui.JQAVH jqavhQLLw0g3 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(jqavhELbhX59K3, yse280u.XbU7b.eszJ2B0a(i17, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_24dp, sFMiYaMK94T, 0));
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = n1vNRFSd3.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR116 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR116.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR117 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR117.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR117.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR117.dUI84());
            function2AXYSYCVY = mY3jR117.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E9, mY3jR117.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn10 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY7 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd3.dUI84(), mY3jR116.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn10);
            function0EszJ2B0a2 = mY3jR117.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY7, mY3jR117.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp10, mY3jR117.dUI84());
            function2AXYSYCVY2 = mY3jR117.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E10, mY3jR117.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU6 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            header = bankPPSTxnMetadata.getHeader();
            if (header == null) {
                str4 = "";
            } else {
                str4 = header;
            }
            i18 = PxxW8Q1.bank_pps_color_101010;
            long jEszJ2B0a5 = yse280u.AAnYcst.eszJ2B0a(i18, sFMiYaMK94T, 0);
            long jQ1ORKN5 = N5qkh45.q1ORKN(KPH7ZX6.dimen_24sp, sFMiYaMK94T);
            mY3jR3 = androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA;
            androidx.compose.ui.text.font.RNKsLmd rNKsLmdZDWsfFRp5 = mY3jR3.zDWsfFRp();
            mY3jR4 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA;
            androidx.compose.ui.text.ZTkvew3 zTkvew5 = new androidx.compose.ui.text.ZTkvew3(jEszJ2B0a5, jQ1ORKN5, mY3jR4.aXYSYCVY(), null, null, rNKsLmdZDWsfFRp5, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777176, null);
            i19 = 1;
            androidx.compose.material.HTDmd.aXYSYCVY(str4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew5, sFMiYaMK94T, 0, 0, 65534);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU6, mY3jR, 1.0f, false, 2, null), sFMiYaMK94T, 0);
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K3 = yse280u.N1vNRFSd.eLbhX59K(S9Hj6Bxi.bank_pps_ic_pps_close, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhJAM6dcNA3 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_32dp, sFMiYaMK94T, 0));
            sFMiYaMK94T.rJCQt16(1440296282);
            i20 = i16 & 57344;
            if (i20 != 16384) {
                z10 = true;
            } else {
                z10 = true;
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10) {
                objSgXstV = new Function0() { // from class: M8.IulfvIP
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HX5kI.aXYSYCVY(communicator);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function0() { // from class: M8.IulfvIP
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HX5kI.aXYSYCVY(communicator);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K3, null, androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhJAM6dcNA3, true, null, null, (Function0) objSgXstV, 6, null), mY3jR116.osx7Pl0E(), null, 0.0f, null, sFMiYaMK94T, 3120, 112);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i17, sFMiYa2, 0)), sFMiYa2, 0);
            sFMiYa2.rJCQt16(-516976738);
            if (bankPPSTxnMetadata.getBankPPSTxnReferenceInfo() != null) {
                bankPPSTxnReferenceInfo2 = bankPPSTxnMetadata.getBankPPSTxnReferenceInfo();
                sFMiYa2.rJCQt16(-516972404);
                umnNo = bankPPSTxnReferenceInfo2.getUmnNo();
                if (umnNo != null) {
                    z16 = true;
                } else {
                    z16 = true;
                }
                if (!z16) {
                    String str112 = bankPPSTxnReferenceInfo2.getUmnLabel() + " " + bankPPSTxnReferenceInfo2.getUmnNo();
                    sFMiYa2.rJCQt16(-516967613);
                    boolean zANB31q5 = sFMiYa2.aNB31q(bankPPSTxnReferenceInfo2);
                    if (i20 != 16384) {
                        z19 = true;
                    } else {
                        z19 = true;
                    }
                    z20 = zANB31q5 | z19;
                    objSgXstV3 = sFMiYa2.sgXstV();
                    if (z20) {
                        objSgXstV3 = new Function0() { // from class: M8.AJaMBK
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HX5kI.osx7Pl0E(bankPPSTxnReferenceInfo2, communicator);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: M8.AJaMBK
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HX5kI.osx7Pl0E(bankPPSTxnReferenceInfo2, communicator);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV3);
                    }
                    sFMiYa2.uYRSwDm();
                    uTIfLNK0(str112, (Function0) objSgXstV3, sFMiYa2, 0);
                }
                sFMiYa2.uYRSwDm();
                int i213 = KPH7ZX6.bank_pps_dimen_10dp;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i213, sFMiYa2, 0)), sFMiYa2, 0);
                sFMiYa2.rJCQt16(-516956679);
                referenceNo = bankPPSTxnReferenceInfo2.getReferenceNo();
                if (referenceNo != null) {
                    z17 = true;
                } else {
                    z17 = true;
                }
                if (z17) {
                    String str113 = bankPPSTxnReferenceInfo2.getReferenceLabel() + " " + bankPPSTxnReferenceInfo2.getReferenceNo();
                    sFMiYa2.rJCQt16(-516951330);
                    if (i20 != 16384) {
                        z18 = true;
                    } else {
                        z18 = true;
                    }
                    zANB31q2 = z18 | sFMiYa2.aNB31q(bankPPSTxnReferenceInfo2);
                    objSgXstV2 = sFMiYa2.sgXstV();
                    if (zANB31q2) {
                        objSgXstV2 = new Function0() { // from class: M8.IstGFG
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HX5kI.eLbhX59K(communicator, bankPPSTxnReferenceInfo2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new Function0() { // from class: M8.IstGFG
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HX5kI.eLbhX59K(communicator, bankPPSTxnReferenceInfo2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV2);
                    }
                    sFMiYa2.uYRSwDm();
                    i25 = 0;
                    uTIfLNK0(str113, (Function0) objSgXstV2, sFMiYa2, 0);
                } else {
                    i25 = 0;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i213, sFMiYa2, i25)), sFMiYa2, i25);
                referenceDescription = bankPPSTxnReferenceInfo2.getReferenceDescription();
                sFMiYa2.rJCQt16(-516941778);
                if (referenceDescription != null) {
                    sFMiYa2.rJCQt16(-516941110);
                    if (!StringsKt.isBlank(referenceDescription)) {
                        androidx.compose.material.HTDmd.aXYSYCVY(referenceDescription, null, yse280u.AAnYcst.eszJ2B0a(i18, sFMiYa2, 0), N5qkh45.q1ORKN(KPH7ZX6.dimen_14sp, sFMiYa2), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(0L, 0L, mY3jR4.dUI84(), null, null, mY3jR3.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.zDWsfFRp(1.5d), null, null, null, 0, 0, null, 16646107, null), sFMiYa2, 0, 0, 65522);
                        sFMiYa2 = sFMiYa2;
                    }
                    sFMiYa2.uYRSwDm();
                    Unit unit9 = Unit.INSTANCE;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i17, sFMiYa2, 0)), sFMiYa2, 0);
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(-516919581);
            if (str3 == null) {
                str5 = str3;
            } else {
                String str114 = str3;
                androidx.compose.runtime.SFMiYa sFMiYa19 = sFMiYa2;
                androidx.compose.material.HTDmd.aXYSYCVY(str114, null, mY3jR2.eLbhX59K(), N5qkh45.q1ORKN(KPH7ZX6.bank_pps_dimen_13sp, sFMiYa2), null, mY3jR4.dUI84(), mY3jR3.zDWsfFRp(), 0L, null, null, N5qkh45.q1ORKN(KPH7ZX6.dimen_2sp, sFMiYa2), 0, false, 0, 0, null, null, sFMiYa19, 196992, 0, 129938);
                str5 = str114;
                sFMiYa2 = sFMiYa19;
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i17, sFMiYa2, 0)), sFMiYa2, 0);
            N5qkh45.oZ7qYn(0, sFMiYa2);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_20dp, sFMiYa2, 0)), sFMiYa2, 0);
            sFMiYa2.rJCQt16(-516895823);
            if (bankPPSInternationalTxnDetails != null) {
                header2 = bankPPSTxnMetadata.getHeader();
                if (header2 == null) {
                    str8 = "";
                } else {
                    str8 = header2;
                }
                androidx.compose.runtime.SFMiYa sFMiYa110 = sFMiYa2;
                androidx.compose.material.HTDmd.aXYSYCVY(str8, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(yse280u.AAnYcst.eszJ2B0a(i18, sFMiYa2, 0), N5qkh45.q1ORKN(KPH7ZX6.dimen_14sp, sFMiYa2), mY3jR4.aXYSYCVY(), null, null, mY3jR3.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777176, null), sFMiYa110, 0, 0, 65534);
                sFMiYa2 = sFMiYa110;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_16dp, sFMiYa2, 0)), sFMiYa2, 0);
                paymentDetails = bankPPSInternationalTxnDetails.getPaymentDetails();
                if (paymentDetails != null) {
                    numValueOf = Integer.valueOf(CollectionsKt.getLastIndex(paymentDetails));
                } else {
                    numValueOf = null;
                }
                paymentDetails2 = bankPPSInternationalTxnDetails.getPaymentDetails();
                sFMiYa2.rJCQt16(-516877611);
                if (paymentDetails2 == null) {
                    str6 = str5;
                    i22 = 0;
                } else {
                    i21 = 0;
                    while (r2.hasNext()) {
                        int i214 = i21 + 1;
                        if (i21 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        BankPPSPairDetails bankPPSPairDetails4 = (BankPPSPairDetails) obj;
                        mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhOZ7qYn11 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR5, 0.0f, i19, null);
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY8 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYa2, 48);
                        iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = sFMiYa2.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhOZ7qYn11);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR118 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        String str115 = str5;
                        function0EszJ2B0a3 = mY3jR118.eszJ2B0a();
                        if (sFMiYa2.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa2.rjljd6i();
                        if (sFMiYa2.eImdmIyv()) {
                            sFMiYa2.rrOpSI(function0EszJ2B0a3);
                        } else {
                            sFMiYa2.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                        num = numValueOf;
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY8, mY3jR118.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp11, mY3jR118.dUI84());
                        function2AXYSYCVY3 = mY3jR118.aXYSYCVY();
                        if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                            sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                            sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                        } else {
                            sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                            sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E11, mY3jR118.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU7 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        field = bankPPSPairDetails4.getField();
                        if (field == null) {
                            field = "";
                        }
                        int i215 = PxxW8Q1.bank_pps_color_101010;
                        long jEszJ2B0a6 = yse280u.AAnYcst.eszJ2B0a(i215, sFMiYa2, 0);
                        int i38 = KPH7ZX6.bank_pps_dimen_12sp;
                        long jQ1ORKN6 = N5qkh45.q1ORKN(i38, sFMiYa2);
                        androidx.compose.ui.text.font.VI3TfJlk.MY3jR mY3jR119 = androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA;
                        androidx.compose.ui.text.font.RNKsLmd rNKsLmdZDWsfFRp6 = mY3jR119.zDWsfFRp();
                        androidx.compose.ui.text.font.ZKBAd.MY3jR mY3jR1110 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA;
                        androidx.compose.runtime.SFMiYa sFMiYa111 = sFMiYa2;
                        androidx.compose.material.HTDmd.aXYSYCVY(field, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(jEszJ2B0a6, jQ1ORKN6, mY3jR1110.oZ7qYn(), null, null, rNKsLmdZDWsfFRp6, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777176, null), sFMiYa111, 0, 0, 65534);
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU7, mY3jR5, 1.0f, false, 2, null), sFMiYa111, 0);
                        value = bankPPSPairDetails4.getValue();
                        if (value == null) {
                            str9 = "";
                        } else {
                            str9 = value;
                        }
                        androidx.compose.material.HTDmd.aXYSYCVY(str9, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(yse280u.AAnYcst.eszJ2B0a(i215, sFMiYa111, 0), N5qkh45.q1ORKN(i38, sFMiYa111), mY3jR1110.oZ7qYn(), null, null, mY3jR119.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777176, null), sFMiYa111, 0, 0, 65534);
                        sFMiYa2 = sFMiYa111;
                        sFMiYa2.dUI84();
                        sFMiYa2.rJCQt16(-516837697);
                        if (num != null) {
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR5, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_20dp, sFMiYa2, 0)), sFMiYa2, 0);
                        }
                        sFMiYa2.uYRSwDm();
                        str5 = str115;
                        i21 = i214;
                        numValueOf = num;
                        i19 = 1;
                    }
                    str6 = str5;
                    i22 = 0;
                    Unit unit10 = Unit.INSTANCE;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH.MY3jR mY3jR1111 = androidx.compose.ui.JQAVH.eszJ2B0a;
                int i39 = KPH7ZX6.dimen_5dp;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR1111, yse280u.XbU7b.eszJ2B0a(i39, sFMiYa2, i22)), sFMiYa2, i22);
                androidx.compose.material.LksRT6.eszJ2B0a(null, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.eLbhX59K(), fxz8mb.GU39Hcg.qLLw0g((float) 0.5d), 0.0f, sFMiYa2, 432, 9);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR1111, yse280u.XbU7b.eszJ2B0a(i39, sFMiYa2, i22)), sFMiYa2, i22);
                convertedDetails = bankPPSInternationalTxnDetails.getConvertedDetails();
                if (convertedDetails != null) {
                    numValueOf2 = Integer.valueOf(CollectionsKt.getLastIndex(convertedDetails));
                } else {
                    numValueOf2 = null;
                }
                convertedDetails2 = bankPPSInternationalTxnDetails.getConvertedDetails();
                sFMiYa2.rJCQt16(-516817955);
                if (convertedDetails2 == null) {
                    i24 = 0;
                } else {
                    i23 = 0;
                    while (r1.hasNext()) {
                        int i310 = i23 + 1;
                        if (i23 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        bankPPSPairDetails = (BankPPSPairDetails) obj2;
                        mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhOZ7qYn12 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR6, 0.0f, 1, null);
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY9 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYa2, 48);
                        iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = sFMiYa2.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhOZ7qYn12);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1112 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a4 = mY3jR1112.eszJ2B0a();
                        if (sFMiYa2.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa2.rjljd6i();
                        if (sFMiYa2.eImdmIyv()) {
                            sFMiYa2.rrOpSI(function0EszJ2B0a4);
                        } else {
                            sFMiYa2.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdAXYSYCVY9, mY3jR1112.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp12, mY3jR1112.dUI84());
                        function2AXYSYCVY4 = mY3jR1112.aXYSYCVY();
                        if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                        } else {
                            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E12, mY3jR1112.osx7Pl0E());
                        bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        field2 = bankPPSPairDetails.getField();
                        if (field2 == null) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            sFMiYa2.rJCQt16(-1993234554);
                            str13 = bankPPSPairDetails.getField() + ": ";
                            if (str13 == null) {
                                str13 = "";
                            }
                            androidx.compose.runtime.SFMiYa sFMiYa112 = sFMiYa2;
                            str10 = "Conversion Rate";
                            androidx.compose.material.HTDmd.aXYSYCVY(str13, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(yse280u.AAnYcst.eszJ2B0a(PxxW8Q1.bank_pps_color_8a101010, sFMiYa2, 0), N5qkh45.q1ORKN(KPH7ZX6.bank_pps_dimen_12sp, sFMiYa2), null, null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777180, null), sFMiYa112, 0, 0, 65534);
                            sFMiYa4 = sFMiYa112;
                            sFMiYa4.uYRSwDm();
                        } else {
                            str10 = "Conversion Rate";
                            sFMiYa2.rJCQt16(-1992737841);
                            field3 = bankPPSPairDetails.getField();
                            if (field3 == null) {
                                field3 = "";
                            }
                            androidx.compose.runtime.SFMiYa sFMiYa113 = sFMiYa2;
                            androidx.compose.material.HTDmd.aXYSYCVY(field3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(yse280u.AAnYcst.eszJ2B0a(PxxW8Q1.bank_pps_color_101010, sFMiYa2, 0), N5qkh45.q1ORKN(KPH7ZX6.bank_pps_dimen_12sp, sFMiYa2), null, null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777180, null), sFMiYa113, 0, 0, 65534);
                            sFMiYa4 = sFMiYa113;
                            sFMiYa4.uYRSwDm();
                        }
                        sFMiYa4.rJCQt16(905565331);
                        field4 = bankPPSPairDetails.getField();
                        if (field4 != null) {
                            z13 = false;
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            mY3jR7 = mY3jR6;
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR7, 1.0f, false, 2, null), sFMiYa4, 0);
                        } else {
                            mY3jR7 = mY3jR6;
                        }
                        sFMiYa4.uYRSwDm();
                        field5 = bankPPSPairDetails.getField();
                        if (field5 == null) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        if (z14) {
                            sFMiYa4.rJCQt16(-1992010643);
                            value3 = bankPPSPairDetails.getValue();
                            if (value3 == null) {
                                str12 = "";
                            } else {
                                str12 = value3;
                            }
                            androidx.compose.runtime.SFMiYa sFMiYa114 = sFMiYa4;
                            androidx.compose.material.HTDmd.aXYSYCVY(str12, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(yse280u.AAnYcst.eszJ2B0a(PxxW8Q1.bank_pps_color_8a101010, sFMiYa4, 0), N5qkh45.q1ORKN(KPH7ZX6.bank_pps_dimen_12sp, sFMiYa4), null, null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777180, null), sFMiYa114, 0, 0, 65534);
                            sFMiYa2 = sFMiYa114;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa4.rJCQt16(-1991520657);
                            value2 = bankPPSPairDetails.getValue();
                            if (value2 == null) {
                                str11 = "";
                            } else {
                                str11 = value2;
                            }
                            androidx.compose.runtime.SFMiYa sFMiYa115 = sFMiYa4;
                            androidx.compose.material.HTDmd.aXYSYCVY(str11, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(yse280u.AAnYcst.eszJ2B0a(PxxW8Q1.bank_pps_color_101010, sFMiYa4, 0), N5qkh45.q1ORKN(KPH7ZX6.bank_pps_dimen_12sp, sFMiYa4), null, null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777180, null), sFMiYa115, 0, 0, 65534);
                            sFMiYa2 = sFMiYa115;
                            sFMiYa2.uYRSwDm();
                        }
                        sFMiYa2.dUI84();
                        sFMiYa2.rJCQt16(-516739286);
                        if (numValueOf2 != 0) {
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR7, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_4dp, sFMiYa2, 0)), sFMiYa2, 0);
                        } else {
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR7, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_4dp, sFMiYa2, 0)), sFMiYa2, 0);
                        }
                        sFMiYa2.uYRSwDm();
                        sFMiYa2.rJCQt16(-516734796);
                        if (numValueOf2 == 0) {
                            z15 = false;
                        } else {
                            z15 = false;
                        }
                        if (z15) {
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR7, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_8dp, sFMiYa2, 0)), sFMiYa2, 0);
                        }
                        sFMiYa2.uYRSwDm();
                        i23 = i310;
                        numValueOf2 = numValueOf2;
                    }
                    i24 = 0;
                    Unit unit11 = Unit.INSTANCE;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH.MY3jR mY3jR1113 = androidx.compose.ui.JQAVH.eszJ2B0a;
                int i311 = KPH7ZX6.dimen_23dp;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR1113, yse280u.XbU7b.eszJ2B0a(i311, sFMiYa2, i24)), sFMiYa2, i24);
                N5qkh45.oZ7qYn(i24, sFMiYa2);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR1113, yse280u.XbU7b.eszJ2B0a(i311, sFMiYa2, i24)), sFMiYa2, i24);
            } else {
                str6 = str5;
            }
            sFMiYa2.uYRSwDm();
            timeLine = bankPPSTxnMetadata.getTimeLine();
            sFMiYa2.rJCQt16(-516721891);
            if (timeLine != null) {
                uYRSwDm(timeLine, bankPPSBalanceState, communicator, sFMiYa2, ((i16 >> 3) & 112) | ((i16 >> 6) & 896));
                Unit unit12 = Unit.INSTANCE;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(-516719246);
            bankPPSTxnReferenceInfo = bankPPSTxnMetadata.getBankPPSTxnReferenceInfo();
            if (bankPPSTxnReferenceInfo != null) {
                z11 = false;
            } else {
                z11 = false;
            }
            if (z11) {
                androidx.compose.ui.JQAVH.MY3jR mY3jR1114 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR1114, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_15dp, sFMiYa2, 0)), sFMiYa2, 0);
                N5qkh45.oZ7qYn(0, sFMiYa2);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR1114, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_16dp, sFMiYa2, 0)), sFMiYa2, 0);
                sFMiYa3 = sFMiYa2;
                B7jyquGm.zDWsfFRp(bankPPSTxnMetadata.getBankPPSTxnReferenceInfo().getReferenceSecondDescription(), null, new androidx.compose.ui.text.ZTkvew3(0L, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.zDWsfFRp(1.5d), null, null, new androidx.compose.ui.text.style.GU39Hcg(androidx.compose.ui.text.style.GU39Hcg.MY3jR.eszJ2B0a.eszJ2B0a(), androidx.compose.ui.text.style.GU39Hcg.RFQ3AA8.eszJ2B0a.aXYSYCVY(), null), 0, 0, null, 15597531, null), false, 0, 0, null, null, N5qkh45.q1ORKN(KPH7ZX6.dimen_14sp, sFMiYa2), 0, null, sFMiYa3, 0, 0, 1786);
            } else {
                sFMiYa3 = sFMiYa2;
            }
            sFMiYa3.uYRSwDm();
            sFMiYa3.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str7 = str6;
        }
        oTtpwHNyeBEo = sFMiYa3.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: M8.UUkLID
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return HX5kI.ivfTYNl(bankPPSTxnMetadata, str7, bankPPSBalanceState, bankPPSInternationalTxnDetails, communicator, i10, i11, (androidx.compose.runtime.SFMiYa) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    public static final void qLLw0g(final BankPPSTimeline rowData, final BankPPSBalanceState bankPPSBalanceState, final boolean z10, final FgkUs1 communicator, final int i10, androidx.compose.runtime.SFMiYa sFMiYa, final int i11) {
        int i12;
        Intrinsics.checkNotNullParameter(rowData, "rowData");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1175760641);
        if ((i11 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(rowData) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(bankPPSBalanceState) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= (i11 & 4096) == 0 ? sFMiYaMK94T.mTWLV(communicator) : sFMiYaMK94T.aNB31q(communicator) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 24576) == 0) {
            i12 |= sFMiYaMK94T.n84TFkA9(i10) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i12 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1175760641, i12, -1, "com.paytmbank.ppssdk.view.widget.RowUI (BankPPSUnifiedSheetView.kt:331)");
            }
            sFMiYaMK94T.rJCQt16(148892100);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            float fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(KPH7ZX6.bank_pps_dimen_10dp, sFMiYaMK94T, 0);
            int i13 = KPH7ZX6.dimen_15dp;
            float fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0);
            float fEszJ2B0a3 = yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_20dp, sFMiYaMK94T, 0);
            float fEszJ2B0a4 = yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0);
            float fEszJ2B0a5 = yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_7dp, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYaMK94T.myMyVU(-270267587);
            sFMiYaMK94T.myMyVU(-3687241);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new androidx.constraintlayout.compose.XR9Xco();
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.bzHsCEa();
            androidx.constraintlayout.compose.XR9Xco xR9Xco = (androidx.constraintlayout.compose.XR9Xco) objSgXstV2;
            sFMiYaMK94T.myMyVU(-3687241);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new androidx.constraintlayout.compose.Bv3FS();
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.bzHsCEa();
            androidx.constraintlayout.compose.Bv3FS bv3FS = (androidx.constraintlayout.compose.Bv3FS) objSgXstV3;
            sFMiYaMK94T.myMyVU(-3687241);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.bzHsCEa();
            Pair pairOsx7Pl0E = androidx.constraintlayout.compose.JQAVH.osx7Pl0E(257, bv3FS, (androidx.compose.runtime.FjjWA4N) objSgXstV4, xR9Xco, sFMiYaMK94T, 4544);
            androidx.compose.ui.layout.UvR31Td uvR31Td = (androidx.compose.ui.layout.UvR31Td) pairOsx7Pl0E.component1();
            Function0 function0 = (Function0) pairOsx7Pl0E.component2();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, new PmBelf(xR9Xco), 1, null);
            androidx.compose.runtime.internal.MY3jR mY3jRAXYSYCVY = androidx.compose.runtime.internal.RFQ3AA8.aXYSYCVY(sFMiYaMK94T, -819894182, true, new Qx6rZux1(bv3FS, function0, rowData, z10, fEszJ2B0a5, bankPPSBalanceState, i10, fjjWA4N, fEszJ2B0a, fEszJ2B0a2, fEszJ2B0a3, fEszJ2B0a4, communicator));
            sFMiYaMK94T = sFMiYaMK94T;
            androidx.compose.ui.layout.PGzD6265.eszJ2B0a(jqavhZDWsfFRp, mY3jRAXYSYCVY, uvR31Td, sFMiYaMK94T, 48, 0);
            sFMiYaMK94T.bzHsCEa();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: M8.M5kWDf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HX5kI.zDWsfFRp(rowData, bankPPSBalanceState, z10, communicator, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit rjljd6i(List list, BankPPSBalanceState bankPPSBalanceState, FgkUs1 fgkUs1, androidx.compose.foundation.lazy.LksRT6 LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyColumn.rjljd6i(list.size(), null, new J91M57db(list), androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1091073711, true, new XDcqeica(list, bankPPSBalanceState, list.size() - 1, fgkUs1)));
        return Unit.INSTANCE;
    }

    public static final void uTIfLNK0(final String str, final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final Function0 function1 = function0;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-338083482);
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYaMK94T.mTWLV(str) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function1) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-338083482, i11, -1, "com.paytmbank.ppssdk.view.widget.TextWithCopy (BankPPSUnifiedSheetView.kt:275)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(mY3jR, androidx.compose.foundation.layout.FsJiNjAN.Max);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(yse280u.XbU7b.eszJ2B0a(KPH7ZX6.bank_pps_dimen_10dp, sFMiYaMK94T, 0)), androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            int i12 = KPH7ZX6.dimen_14sp;
            int i13 = i11;
            long jQ1ORKN = N5qkh45.q1ORKN(i12, sFMiYaMK94T);
            long jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(PxxW8Q1.bank_pps_color_101010, sFMiYaMK94T, 0);
            androidx.compose.ui.text.font.VI3TfJlk.MY3jR mY3jR3 = androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA;
            androidx.compose.ui.text.font.RNKsLmd rNKsLmdZDWsfFRp = mY3jR3.zDWsfFRp();
            androidx.compose.ui.text.font.ZKBAd.MY3jR mY3jR4 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA;
            androidx.compose.material.HTDmd.aXYSYCVY(str, androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR, 1.0f, false, 2, null), jEszJ2B0a, jQ1ORKN, null, mY3jR4.osx7Pl0E(), rNKsLmdZDWsfFRp, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYaMK94T, (i13 & 14) | 196608, 3120, 120720);
            androidx.compose.ui.JQAVH jqavhGA0EO = androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR, null, false, 3, null);
            sFMiYaMK94T.rJCQt16(1310208701);
            boolean z10 = (i13 & 112) == 32;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: M8.BlcPEwBI
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HX5kI.zPJpxWz(function0);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhGA0EO, false, null, null, (Function0) objSgXstV, 7, null);
            function1 = function0;
            androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(DfHk7.bank_pps_copy, sFMiYaMK94T, 0), jqavhZDWsfFRp, yse280u.AAnYcst.eszJ2B0a(PxxW8Q1.bank_pps_color_00b8f5, sFMiYaMK94T, 0), N5qkh45.q1ORKN(i12, sFMiYaMK94T), null, mY3jR4.osx7Pl0E(), mY3jR3.zDWsfFRp(), 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 196608, 0, 130960);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: M8.QxefRTf2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HX5kI.dUI84(str, function1, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void uYRSwDm(final List timeLineData, final BankPPSBalanceState bankPPSBalanceState, final FgkUs1 communicator, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(timeLineData, "timeLineData");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(2070823597);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(timeLineData) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(bankPPSBalanceState) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 ? sFMiYaMK94T.mTWLV(communicator) : sFMiYaMK94T.aNB31q(communicator) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2070823597, i11, -1, "com.paytmbank.ppssdk.view.widget.TimelineRow (BankPPSUnifiedSheetView.kt:308)");
            }
            boolean z10 = true;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
            sFMiYaMK94T.rJCQt16(-1119091542);
            boolean zANB31q = sFMiYaMK94T.aNB31q(timeLineData) | ((i11 & 112) == 32);
            if ((i11 & 896) != 256 && ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 || !sFMiYaMK94T.aNB31q(communicator))) {
                z10 = false;
            }
            boolean z11 = zANB31q | z10;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: M8.EKUrxa
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HX5kI.rjljd6i(timeLineData, bankPPSBalanceState, communicator, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavhOZ7qYn, null, null, false, null, null, null, false, (Function1) objSgXstV, sFMiYaMK94T, 6, 254);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: M8.WKileomV
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HX5kI.oZ7qYn(timeLineData, bankPPSBalanceState, communicator, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit zDWsfFRp(BankPPSTimeline bankPPSTimeline, BankPPSBalanceState bankPPSBalanceState, boolean z10, FgkUs1 fgkUs1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        qLLw0g(bankPPSTimeline, bankPPSBalanceState, z10, fgkUs1, i10, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }
}
