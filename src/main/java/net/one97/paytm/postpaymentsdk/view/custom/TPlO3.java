package net.one97.paytm.postpaymentsdk.view.custom;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.postpaymentsdk.model.PostPaymentMandateInfoDataModel;
import net.one97.paytm.postpaymentsdk.model.PostPaymentMandateItemList;
import net.one97.paytm.postpaymentsdk.model.TxnMeta;
import net.one97.paytm.postpaymentsdk.model.TxnReferenceInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class TPlO3 {
    /* JADX WARN: Code duplicated, block: B:101:0x036c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0376  */
    /* JADX WARN: Code duplicated, block: B:104:0x0382  */
    /* JADX WARN: Code duplicated, block: B:105:0x041c  */
    /* JADX WARN: Code duplicated, block: B:109:0x042e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0433  */
    /* JADX WARN: Code duplicated, block: B:113:0x043d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0440  */
    /* JADX WARN: Code duplicated, block: B:117:0x0467  */
    /* JADX WARN: Code duplicated, block: B:118:0x046c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0470  */
    /* JADX WARN: Code duplicated, block: B:124:0x0479  */
    /* JADX WARN: Code duplicated, block: B:127:0x047f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0494  */
    /* JADX WARN: Code duplicated, block: B:130:0x0499  */
    /* JADX WARN: Code duplicated, block: B:132:0x049d  */
    /* JADX WARN: Code duplicated, block: B:133:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:136:0x0513  */
    /* JADX WARN: Code duplicated, block: B:142:0x0520  */
    /* JADX WARN: Code duplicated, block: B:145:0x0529  */
    /* JADX WARN: Code duplicated, block: B:147:0x052f  */
    /* JADX WARN: Code duplicated, block: B:149:0x0543  */
    /* JADX WARN: Code duplicated, block: B:152:0x0550  */
    /* JADX WARN: Code duplicated, block: B:153:0x0555  */
    /* JADX WARN: Code duplicated, block: B:155:0x0559  */
    /* JADX WARN: Code duplicated, block: B:159:0x0562  */
    /* JADX WARN: Code duplicated, block: B:161:0x0566  */
    /* JADX WARN: Code duplicated, block: B:163:0x057b  */
    /* JADX WARN: Code duplicated, block: B:164:0x0580  */
    /* JADX WARN: Code duplicated, block: B:166:0x0584  */
    /* JADX WARN: Code duplicated, block: B:167:0x0589  */
    /* JADX WARN: Code duplicated, block: B:170:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:176:0x0605  */
    /* JADX WARN: Code duplicated, block: B:179:0x060e  */
    /* JADX WARN: Code duplicated, block: B:181:0x0614  */
    /* JADX WARN: Code duplicated, block: B:185:0x0645  */
    /* JADX WARN: Code duplicated, block: B:189:0x0650  */
    /* JADX WARN: Code duplicated, block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0083  */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:47:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:56:0x0128  */
    /* JADX WARN: Code duplicated, block: B:59:0x0134  */
    /* JADX WARN: Code duplicated, block: B:60:0x0138  */
    /* JADX WARN: Code duplicated, block: B:63:0x0159  */
    /* JADX WARN: Code duplicated, block: B:65:0x0167  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x01be  */
    /* JADX WARN: Code duplicated, block: B:75:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:77:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:80:0x0208  */
    /* JADX WARN: Code duplicated, block: B:83:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:89:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:92:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:94:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:97:0x0358  */
    /* JADX WARN: Code duplicated, block: B:98:0x0362  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v59 */
    public static final void dUI84(final TxnMeta txnMetadata, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, final net.one97.paytm.postpaymentsdk.util.AAnYcst communicator, final String str, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel2;
        boolean zANB31q;
        int i13;
        int i14;
        PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel3;
        Context context;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        p205gl.O5Z56VT6 o5z56vt6;
        int i15;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR2;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel4;
        Function2 function2AXYSYCVY;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        String header;
        int i16;
        boolean z10;
        Object objSgXstV2;
        int i17;
        TxnReferenceInfo txnReferenceInfo;
        String referenceDescription;
        TxnReferenceInfo txnReferenceInfo2;
        androidx.compose.ui.JQAVH.MY3jR mY3jR3;
        int i18;
        String str2;
        ?? itemList;
        androidx.compose.ui.JQAVH.MY3jR mY3jR4;
        final TxnReferenceInfo txnReferenceInfo3;
        String umnNo;
        boolean z11;
        int i19;
        String referenceNo;
        boolean z12;
        final PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel5;
        String referenceLabel;
        String referenceNo2;
        boolean z13;
        boolean z14;
        Object objSgXstV3;
        String umnLabel;
        String umnNo2;
        boolean z15;
        boolean z16;
        Object objSgXstV4;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(txnMetadata, "txnMetadata");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1283300734);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(txnMetadata) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i20 = i11 & 2;
        if (i20 == 0) {
            if ((i10 & 48) == 0) {
                postPaymentMandateInfoDataModel2 = postPaymentMandateInfoDataModel;
                i12 |= sFMiYaMK94T.aNB31q(postPaymentMandateInfoDataModel2) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= 384;
            } else if ((i10 & 384) == 0) {
                if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0) {
                    zANB31q = sFMiYaMK94T.mTWLV(communicator);
                } else {
                    zANB31q = sFMiYaMK94T.aNB31q(communicator);
                }
                if (zANB31q) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            i14 = i12;
            if ((i14 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i20 != 0) {
                    postPaymentMandateInfoDataModel3 = null;
                } else {
                    postPaymentMandateInfoDataModel3 = postPaymentMandateInfoDataModel2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1283300734, i14, -1, "net.one97.paytm.postpaymentsdk.view.custom.MandateDetailsView (MandateDetailsComposeView.kt:60)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
                o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhOZ7qYn, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.m7KrVcu(context)), r11p5ikb.GU39Hcg.zDWsfFRp(5, 5, 0, 0, 12, null));
                int i21 = Sk.RFQ3AA8.dimen_15dp;
                float fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(i21, sFMiYaMK94T, 0);
                i15 = Sk.RFQ3AA8.dimen_24dp;
                androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(jqavhELbhX59K, fEszJ2B0a, yse280u.XbU7b.eszJ2B0a(i15, sFMiYaMK94T, 0));
                sFMiYaMK94T.rJCQt16(2006120323);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR2.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.postpaymentsdk.view.custom.AL02fFI
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TPlO3.oZ7qYn((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQLLw0g, false, (Function1) objSgXstV, 1, null), "net.one97.paytm:id/columnMandateDetailsView");
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR5 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR5.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR6.eszJ2B0a();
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
                postPaymentMandateInfoDataModel4 = postPaymentMandateInfoDataModel3;
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR6.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR6.dUI84());
                function2AXYSYCVY = mY3jR6.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR6.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), "net.one97.paytm:id/rowMandateDetailsView");
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR5.q1ORKN(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
                function0EszJ2B0a2 = mY3jR6.eszJ2B0a();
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
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR6.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR6.dUI84());
                function2AXYSYCVY2 = mY3jR6.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR6.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                header = txnMetadata.getHeader();
                if (header == null) {
                    header = "";
                }
                AfGFIA.yiLiUsMh(header, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bcXKTU.eLbhX59K(mY3jR, mY3jR5.rjljd6i()), "net.one97.paytm:id/txnMetaHeaderMandateDetailsView"), androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), false, 0, 0, null, null, 0L, 0, null, sFMiYaMK94T, 0, 0, 2040);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR, 1.0f, false, 2, null), "net.one97.paytm:id/spacerMandateDetailsViewOne"), sFMiYaMK94T, 0);
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.dismiss, sFMiYaMK94T, 0);
                androidx.compose.ui.graphics.CpUzy cpUzyAXYSYCVY = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.jdF33N(context)), 0, 2, null);
                String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(Sk.GU39Hcg.pps_close_cta_title, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_32dp, sFMiYaMK94T, 0));
                sFMiYaMK94T.rJCQt16(-1901368593);
                i16 = i14 & 896;
                if (i16 != 256 || ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 && sFMiYaMK94T.aNB31q(communicator))) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z10 || objSgXstV2 == mY3jR2.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.VX4rr
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TPlO3.zPJpxWz(communicator);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, strAXYSYCVY, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhJAM6dcNA, true, null, null, (Function0) objSgXstV2, 6, null), "net.one97.paytm:id/imageMandateDetailsView"), mY3jR5.uTIfLNK0(), null, 0.0f, cpUzyAXYSYCVY, sFMiYaMK94T, 3072, 48);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.dUI84();
                i17 = Sk.RFQ3AA8.dimen_8dp;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i17, sFMiYaMK94T, 0)), "net.one97.paytm:id/spacerMandateDetailsViewTwo"), sFMiYaMK94T, 0);
                txnReferenceInfo = txnMetadata.getTxnReferenceInfo();
                if (txnReferenceInfo != null) {
                    referenceDescription = txnReferenceInfo.getReferenceDescription();
                } else {
                    referenceDescription = null;
                }
                sFMiYaMK94T.rJCQt16(1783962949);
                if (referenceDescription == null) {
                    txnReferenceInfo2 = txnReferenceInfo;
                    mY3jR3 = mY3jR;
                    i18 = i17;
                    str2 = null;
                } else {
                    sFMiYaMK94T.rJCQt16(1783963617);
                    if (StringsKt.isBlank(referenceDescription)) {
                        txnReferenceInfo2 = txnReferenceInfo;
                        mY3jR3 = mY3jR;
                        i18 = i17;
                        str2 = null;
                    } else {
                        str2 = null;
                        txnReferenceInfo2 = txnReferenceInfo;
                        i18 = i17;
                        mY3jR3 = mY3jR;
                        AfGFIA.yiLiUsMh(referenceDescription, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "net.one97.paytm:id/textTxnRefDescription"), androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.zDWsfFRp(1.5d), null, null, new androidx.compose.ui.text.style.GU39Hcg(androidx.compose.ui.text.style.GU39Hcg.MY3jR.eszJ2B0a.eszJ2B0a(), androidx.compose.ui.text.style.GU39Hcg.RFQ3AA8.eszJ2B0a.aXYSYCVY(), null), 0, 0, null, 15597566, null), false, 0, 0, null, null, 0L, 0, null, sFMiYaMK94T, 48, 0, 2040);
                        sFMiYaMK94T = sFMiYaMK94T;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                if (postPaymentMandateInfoDataModel4 != null) {
                    itemList = postPaymentMandateInfoDataModel4.getItemList();
                } else {
                    itemList = str2;
                }
                sFMiYaMK94T.rJCQt16(1783989386);
                if (itemList == 0) {
                    mY3jR4 = mY3jR3;
                } else {
                    mY3jR4 = mY3jR3;
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_16dp, sFMiYaMK94T, 0)), "net.one97.paytm:id/spacerMandateDetailsViewThree"), sFMiYaMK94T, 0);
                    uTIfLNK0(itemList, sFMiYaMK94T, 0);
                    Unit unit2 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1783996519);
                txnReferenceInfo3 = txnReferenceInfo2;
                if (txnReferenceInfo3 != null) {
                    umnNo = txnReferenceInfo3.getUmnNo();
                } else {
                    umnNo = str2;
                }
                if (umnNo != null || umnNo.length() == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    i19 = i16;
                } else {
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, yse280u.XbU7b.eszJ2B0a(i15, sFMiYaMK94T, 0)), "net.one97.paytm:id/spacerMandateDetailsViewFour"), sFMiYaMK94T, 0);
                    if (txnReferenceInfo3 != null) {
                        umnLabel = txnReferenceInfo3.getUmnLabel();
                    } else {
                        umnLabel = str2;
                    }
                    if (txnReferenceInfo3 != null) {
                        umnNo2 = txnReferenceInfo3.getUmnNo();
                    } else {
                        umnNo2 = str2;
                    }
                    String str3 = umnLabel + " " + umnNo2;
                    androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                    sFMiYaMK94T.rJCQt16(1784010765);
                    boolean zANB31q2 = sFMiYaMK94T.aNB31q(txnReferenceInfo3);
                    i19 = i16;
                    if (i19 != 256 || ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 && sFMiYaMK94T.aNB31q(communicator))) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = zANB31q2 | z15;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (z16 || objSgXstV4 == mY3jR2.eszJ2B0a()) {
                        objSgXstV4 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.ZnYtB8l
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TPlO3.qLLw0g(txnReferenceInfo3, communicator);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    ZTkvew3.oyaOvpOs("net.one97.paytm:id/textViewUMNNo", str3, zTkvew3IvfTYNl, (Function0) objSgXstV4, sFMiYaMK94T, 6);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1784015492);
                if (txnReferenceInfo3 != null) {
                    referenceNo = txnReferenceInfo3.getReferenceNo();
                } else {
                    referenceNo = str2;
                }
                if (referenceNo != null || referenceNo.length() == 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12) {
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, yse280u.XbU7b.eszJ2B0a(i18, sFMiYaMK94T, 0)), "net.one97.paytm:id/spacerMandateDetailsViewFive"), sFMiYaMK94T, 0);
                    if (txnReferenceInfo3 != null) {
                        referenceLabel = txnReferenceInfo3.getReferenceLabel();
                    } else {
                        referenceLabel = str2;
                    }
                    if (txnReferenceInfo3 != null) {
                        referenceNo2 = txnReferenceInfo3.getReferenceNo();
                    } else {
                        referenceNo2 = str2;
                    }
                    String str4 = referenceLabel + " " + referenceNo2;
                    androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl2 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                    sFMiYaMK94T.rJCQt16(1784030451);
                    boolean zANB31q3 = sFMiYaMK94T.aNB31q(txnReferenceInfo3);
                    if (i19 != 256 || ((i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 && sFMiYaMK94T.aNB31q(communicator))) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zANB31q3 | z13;
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z14 || objSgXstV3 == mY3jR2.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.DrXCNOo9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TPlO3.rjljd6i(txnReferenceInfo3, communicator);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    ZTkvew3.oyaOvpOs("net.one97.paytm:id/textViewReferenceNo", str4, zTkvew3IvfTYNl2, (Function0) objSgXstV3, sFMiYaMK94T, 6);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, yse280u.XbU7b.eszJ2B0a(i21, sFMiYaMK94T, 0)), "net.one97.paytm:id/spacerMandateDetailsViewsix"), sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                postPaymentMandateInfoDataModel5 = postPaymentMandateInfoDataModel4;
            } else {
                sFMiYaMK94T.qLLw0g();
                postPaymentMandateInfoDataModel5 = postPaymentMandateInfoDataModel2;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.B7egvu
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TPlO3.q1ORKN(txnMetadata, postPaymentMandateInfoDataModel5, communicator, str, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        postPaymentMandateInfoDataModel2 = postPaymentMandateInfoDataModel;
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0) {
                zANB31q = sFMiYaMK94T.mTWLV(communicator);
            } else {
                zANB31q = sFMiYaMK94T.aNB31q(communicator);
            }
            if (zANB31q) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        }
        i14 = i12;
        if ((i14 & 147) == 146) {
            if (i20 != 0) {
                postPaymentMandateInfoDataModel3 = null;
            } else {
                postPaymentMandateInfoDataModel3 = postPaymentMandateInfoDataModel2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1283300734, i14, -1, "net.one97.paytm.postpaymentsdk.view.custom.MandateDetailsView (MandateDetailsComposeView.kt:60)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn2 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhELbhX59K2 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhOZ7qYn2, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.m7KrVcu(context)), r11p5ikb.GU39Hcg.zDWsfFRp(5, 5, 0, 0, 12, null));
            int i22 = Sk.RFQ3AA8.dimen_15dp;
            float fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(i22, sFMiYaMK94T, 0);
            i15 = Sk.RFQ3AA8.dimen_24dp;
            androidx.compose.ui.JQAVH jqavhQLLw0g2 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(jqavhELbhX59K2, fEszJ2B0a2, yse280u.XbU7b.eszJ2B0a(i15, sFMiYaMK94T, 0));
            sFMiYaMK94T.rJCQt16(2006120323);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR2.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.postpaymentsdk.view.custom.AL02fFI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TPlO3.oZ7qYn((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQLLw0g2, false, (Function1) objSgXstV, 1, null), "net.one97.paytm:id/columnMandateDetailsView");
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = n1vNRFSd2.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR7 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR7.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR8 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR8.eszJ2B0a();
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
            postPaymentMandateInfoDataModel4 = postPaymentMandateInfoDataModel3;
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR8.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR8.dUI84());
            function2AXYSYCVY = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR8.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), "net.one97.paytm:id/rowMandateDetailsView");
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd2.dUI84(), mY3jR7.q1ORKN(), sFMiYaMK94T, 0);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a4);
            function0EszJ2B0a2 = mY3jR8.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR8.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp4, mY3jR8.dUI84());
            function2AXYSYCVY2 = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR8.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU2 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            header = txnMetadata.getHeader();
            if (header == null) {
                header = "";
            }
            AfGFIA.yiLiUsMh(header, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bcXKTU2.eLbhX59K(mY3jR, mY3jR7.rjljd6i()), "net.one97.paytm:id/txnMetaHeaderMandateDetailsView"), androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), false, 0, 0, null, null, 0L, 0, null, sFMiYaMK94T, 0, 0, 2040);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU2, mY3jR, 1.0f, false, 2, null), "net.one97.paytm:id/spacerMandateDetailsViewOne"), sFMiYaMK94T, 0);
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K2 = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.dismiss, sFMiYaMK94T, 0);
            androidx.compose.ui.graphics.CpUzy cpUzyAXYSYCVY2 = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.jdF33N(context)), 0, 2, null);
            String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(Sk.GU39Hcg.pps_close_cta_title, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhJAM6dcNA2 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_32dp, sFMiYaMK94T, 0));
            sFMiYaMK94T.rJCQt16(-1901368593);
            i16 = i14 & 896;
            if (i16 != 256) {
                z10 = true;
            } else {
                z10 = true;
            }
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z10) {
                objSgXstV2 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.VX4rr
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TPlO3.zPJpxWz(communicator);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.VX4rr
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TPlO3.zPJpxWz(communicator);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K2, strAXYSYCVY2, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhJAM6dcNA2, true, null, null, (Function0) objSgXstV2, 6, null), "net.one97.paytm:id/imageMandateDetailsView"), mY3jR7.uTIfLNK0(), null, 0.0f, cpUzyAXYSYCVY2, sFMiYaMK94T, 3072, 48);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            i17 = Sk.RFQ3AA8.dimen_8dp;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i17, sFMiYaMK94T, 0)), "net.one97.paytm:id/spacerMandateDetailsViewTwo"), sFMiYaMK94T, 0);
            txnReferenceInfo = txnMetadata.getTxnReferenceInfo();
            if (txnReferenceInfo != null) {
                referenceDescription = txnReferenceInfo.getReferenceDescription();
            } else {
                referenceDescription = null;
            }
            sFMiYaMK94T.rJCQt16(1783962949);
            if (referenceDescription == null) {
                txnReferenceInfo2 = txnReferenceInfo;
                mY3jR3 = mY3jR;
                i18 = i17;
                str2 = null;
            } else {
                sFMiYaMK94T.rJCQt16(1783963617);
                if (StringsKt.isBlank(referenceDescription)) {
                    str2 = null;
                    txnReferenceInfo2 = txnReferenceInfo;
                    i18 = i17;
                    mY3jR3 = mY3jR;
                    AfGFIA.yiLiUsMh(referenceDescription, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "net.one97.paytm:id/textTxnRefDescription"), androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.zDWsfFRp(1.5d), null, null, new androidx.compose.ui.text.style.GU39Hcg(androidx.compose.ui.text.style.GU39Hcg.MY3jR.eszJ2B0a.eszJ2B0a(), androidx.compose.ui.text.style.GU39Hcg.RFQ3AA8.eszJ2B0a.aXYSYCVY(), null), 0, 0, null, 15597566, null), false, 0, 0, null, null, 0L, 0, null, sFMiYaMK94T, 48, 0, 2040);
                    sFMiYaMK94T = sFMiYaMK94T;
                } else {
                    txnReferenceInfo2 = txnReferenceInfo;
                    mY3jR3 = mY3jR;
                    i18 = i17;
                    str2 = null;
                }
                sFMiYaMK94T.uYRSwDm();
                Unit unit3 = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            if (postPaymentMandateInfoDataModel4 != null) {
                itemList = postPaymentMandateInfoDataModel4.getItemList();
            } else {
                itemList = str2;
            }
            sFMiYaMK94T.rJCQt16(1783989386);
            if (itemList == 0) {
                mY3jR4 = mY3jR3;
            } else {
                mY3jR4 = mY3jR3;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_16dp, sFMiYaMK94T, 0)), "net.one97.paytm:id/spacerMandateDetailsViewThree"), sFMiYaMK94T, 0);
                uTIfLNK0(itemList, sFMiYaMK94T, 0);
                Unit unit4 = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1783996519);
            txnReferenceInfo3 = txnReferenceInfo2;
            if (txnReferenceInfo3 != null) {
                umnNo = txnReferenceInfo3.getUmnNo();
            } else {
                umnNo = str2;
            }
            if (umnNo != null) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (z11) {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, yse280u.XbU7b.eszJ2B0a(i15, sFMiYaMK94T, 0)), "net.one97.paytm:id/spacerMandateDetailsViewFour"), sFMiYaMK94T, 0);
                if (txnReferenceInfo3 != null) {
                    umnLabel = txnReferenceInfo3.getUmnLabel();
                } else {
                    umnLabel = str2;
                }
                if (txnReferenceInfo3 != null) {
                    umnNo2 = txnReferenceInfo3.getUmnNo();
                } else {
                    umnNo2 = str2;
                }
                String str5 = umnLabel + " " + umnNo2;
                androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl3 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                sFMiYaMK94T.rJCQt16(1784010765);
                boolean zANB31q4 = sFMiYaMK94T.aNB31q(txnReferenceInfo3);
                i19 = i16;
                if (i19 != 256) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                z16 = zANB31q4 | z15;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV4 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.ZnYtB8l
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TPlO3.qLLw0g(txnReferenceInfo3, communicator);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.ZnYtB8l
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TPlO3.qLLw0g(txnReferenceInfo3, communicator);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                ZTkvew3.oyaOvpOs("net.one97.paytm:id/textViewUMNNo", str5, zTkvew3IvfTYNl3, (Function0) objSgXstV4, sFMiYaMK94T, 6);
            } else {
                i19 = i16;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1784015492);
            if (txnReferenceInfo3 != null) {
                referenceNo = txnReferenceInfo3.getReferenceNo();
            } else {
                referenceNo = str2;
            }
            if (referenceNo != null) {
                z12 = true;
            } else {
                z12 = true;
            }
            if (!z12) {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, yse280u.XbU7b.eszJ2B0a(i18, sFMiYaMK94T, 0)), "net.one97.paytm:id/spacerMandateDetailsViewFive"), sFMiYaMK94T, 0);
                if (txnReferenceInfo3 != null) {
                    referenceLabel = txnReferenceInfo3.getReferenceLabel();
                } else {
                    referenceLabel = str2;
                }
                if (txnReferenceInfo3 != null) {
                    referenceNo2 = txnReferenceInfo3.getReferenceNo();
                } else {
                    referenceNo2 = str2;
                }
                String str6 = referenceLabel + " " + referenceNo2;
                androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl4 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                sFMiYaMK94T.rJCQt16(1784030451);
                boolean zANB31q5 = sFMiYaMK94T.aNB31q(txnReferenceInfo3);
                if (i19 != 256) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                z14 = zANB31q5 | z13;
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z14) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.DrXCNOo9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TPlO3.rjljd6i(txnReferenceInfo3, communicator);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.DrXCNOo9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TPlO3.rjljd6i(txnReferenceInfo3, communicator);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                ZTkvew3.oyaOvpOs("net.one97.paytm:id/textViewReferenceNo", str6, zTkvew3IvfTYNl4, (Function0) objSgXstV3, sFMiYaMK94T, 6);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, yse280u.XbU7b.eszJ2B0a(i22, sFMiYaMK94T, 0)), "net.one97.paytm:id/spacerMandateDetailsViewsix"), sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            postPaymentMandateInfoDataModel5 = postPaymentMandateInfoDataModel4;
        } else {
            if (i20 != 0) {
                postPaymentMandateInfoDataModel3 = null;
            } else {
                postPaymentMandateInfoDataModel3 = postPaymentMandateInfoDataModel2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1283300734, i14, -1, "net.one97.paytm.postpaymentsdk.view.custom.MandateDetailsView (MandateDetailsComposeView.kt:60)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn3 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhELbhX59K3 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhOZ7qYn3, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.m7KrVcu(context)), r11p5ikb.GU39Hcg.zDWsfFRp(5, 5, 0, 0, 12, null));
            int i23 = Sk.RFQ3AA8.dimen_15dp;
            float fEszJ2B0a3 = yse280u.XbU7b.eszJ2B0a(i23, sFMiYaMK94T, 0);
            i15 = Sk.RFQ3AA8.dimen_24dp;
            androidx.compose.ui.JQAVH jqavhQLLw0g3 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(jqavhELbhX59K3, fEszJ2B0a3, yse280u.XbU7b.eszJ2B0a(i15, sFMiYaMK94T, 0));
            sFMiYaMK94T.rJCQt16(2006120323);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR2.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.postpaymentsdk.view.custom.AL02fFI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TPlO3.oZ7qYn((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQLLw0g3, false, (Function1) objSgXstV, 1, null), "net.one97.paytm:id/columnMandateDetailsView");
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = n1vNRFSd3.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR9 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR9.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a5);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR10 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR10.eszJ2B0a();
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
            postPaymentMandateInfoDataModel4 = postPaymentMandateInfoDataModel3;
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR10.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR10.dUI84());
            function2AXYSYCVY = mY3jR10.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR10.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), "net.one97.paytm:id/rowMandateDetailsView");
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd3.dUI84(), mY3jR9.q1ORKN(), sFMiYaMK94T, 0);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a6);
            function0EszJ2B0a2 = mY3jR10.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY3, mY3jR10.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR10.dUI84());
            function2AXYSYCVY2 = mY3jR10.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR10.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU3 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            header = txnMetadata.getHeader();
            if (header == null) {
                header = "";
            }
            AfGFIA.yiLiUsMh(header, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bcXKTU3.eLbhX59K(mY3jR, mY3jR9.rjljd6i()), "net.one97.paytm:id/txnMetaHeaderMandateDetailsView"), androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), false, 0, 0, null, null, 0L, 0, null, sFMiYaMK94T, 0, 0, 2040);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU3, mY3jR, 1.0f, false, 2, null), "net.one97.paytm:id/spacerMandateDetailsViewOne"), sFMiYaMK94T, 0);
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K3 = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.dismiss, sFMiYaMK94T, 0);
            androidx.compose.ui.graphics.CpUzy cpUzyAXYSYCVY3 = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.jdF33N(context)), 0, 2, null);
            String strAXYSYCVY3 = yse280u.JQAVH.aXYSYCVY(Sk.GU39Hcg.pps_close_cta_title, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhJAM6dcNA3 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_32dp, sFMiYaMK94T, 0));
            sFMiYaMK94T.rJCQt16(-1901368593);
            i16 = i14 & 896;
            if (i16 != 256) {
                z10 = true;
            } else {
                z10 = true;
            }
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z10) {
                objSgXstV2 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.VX4rr
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TPlO3.zPJpxWz(communicator);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.VX4rr
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TPlO3.zPJpxWz(communicator);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K3, strAXYSYCVY3, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhJAM6dcNA3, true, null, null, (Function0) objSgXstV2, 6, null), "net.one97.paytm:id/imageMandateDetailsView"), mY3jR9.uTIfLNK0(), null, 0.0f, cpUzyAXYSYCVY3, sFMiYaMK94T, 3072, 48);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            i17 = Sk.RFQ3AA8.dimen_8dp;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i17, sFMiYaMK94T, 0)), "net.one97.paytm:id/spacerMandateDetailsViewTwo"), sFMiYaMK94T, 0);
            txnReferenceInfo = txnMetadata.getTxnReferenceInfo();
            if (txnReferenceInfo != null) {
                referenceDescription = txnReferenceInfo.getReferenceDescription();
            } else {
                referenceDescription = null;
            }
            sFMiYaMK94T.rJCQt16(1783962949);
            if (referenceDescription == null) {
                txnReferenceInfo2 = txnReferenceInfo;
                mY3jR3 = mY3jR;
                i18 = i17;
                str2 = null;
            } else {
                sFMiYaMK94T.rJCQt16(1783963617);
                if (StringsKt.isBlank(referenceDescription)) {
                    str2 = null;
                    txnReferenceInfo2 = txnReferenceInfo;
                    i18 = i17;
                    mY3jR3 = mY3jR;
                    AfGFIA.yiLiUsMh(referenceDescription, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "net.one97.paytm:id/textTxnRefDescription"), androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.zDWsfFRp(1.5d), null, null, new androidx.compose.ui.text.style.GU39Hcg(androidx.compose.ui.text.style.GU39Hcg.MY3jR.eszJ2B0a.eszJ2B0a(), androidx.compose.ui.text.style.GU39Hcg.RFQ3AA8.eszJ2B0a.aXYSYCVY(), null), 0, 0, null, 15597566, null), false, 0, 0, null, null, 0L, 0, null, sFMiYaMK94T, 48, 0, 2040);
                    sFMiYaMK94T = sFMiYaMK94T;
                } else {
                    txnReferenceInfo2 = txnReferenceInfo;
                    mY3jR3 = mY3jR;
                    i18 = i17;
                    str2 = null;
                }
                sFMiYaMK94T.uYRSwDm();
                Unit unit5 = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            if (postPaymentMandateInfoDataModel4 != null) {
                itemList = postPaymentMandateInfoDataModel4.getItemList();
            } else {
                itemList = str2;
            }
            sFMiYaMK94T.rJCQt16(1783989386);
            if (itemList == 0) {
                mY3jR4 = mY3jR3;
            } else {
                mY3jR4 = mY3jR3;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_16dp, sFMiYaMK94T, 0)), "net.one97.paytm:id/spacerMandateDetailsViewThree"), sFMiYaMK94T, 0);
                uTIfLNK0(itemList, sFMiYaMK94T, 0);
                Unit unit6 = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1783996519);
            txnReferenceInfo3 = txnReferenceInfo2;
            if (txnReferenceInfo3 != null) {
                umnNo = txnReferenceInfo3.getUmnNo();
            } else {
                umnNo = str2;
            }
            if (umnNo != null) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (z11) {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, yse280u.XbU7b.eszJ2B0a(i15, sFMiYaMK94T, 0)), "net.one97.paytm:id/spacerMandateDetailsViewFour"), sFMiYaMK94T, 0);
                if (txnReferenceInfo3 != null) {
                    umnLabel = txnReferenceInfo3.getUmnLabel();
                } else {
                    umnLabel = str2;
                }
                if (txnReferenceInfo3 != null) {
                    umnNo2 = txnReferenceInfo3.getUmnNo();
                } else {
                    umnNo2 = str2;
                }
                String str7 = umnLabel + " " + umnNo2;
                androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl5 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                sFMiYaMK94T.rJCQt16(1784010765);
                boolean zANB31q6 = sFMiYaMK94T.aNB31q(txnReferenceInfo3);
                i19 = i16;
                if (i19 != 256) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                z16 = zANB31q6 | z15;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV4 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.ZnYtB8l
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TPlO3.qLLw0g(txnReferenceInfo3, communicator);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.ZnYtB8l
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TPlO3.qLLw0g(txnReferenceInfo3, communicator);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                ZTkvew3.oyaOvpOs("net.one97.paytm:id/textViewUMNNo", str7, zTkvew3IvfTYNl5, (Function0) objSgXstV4, sFMiYaMK94T, 6);
            } else {
                i19 = i16;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1784015492);
            if (txnReferenceInfo3 != null) {
                referenceNo = txnReferenceInfo3.getReferenceNo();
            } else {
                referenceNo = str2;
            }
            if (referenceNo != null) {
                z12 = true;
            } else {
                z12 = true;
            }
            if (!z12) {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, yse280u.XbU7b.eszJ2B0a(i18, sFMiYaMK94T, 0)), "net.one97.paytm:id/spacerMandateDetailsViewFive"), sFMiYaMK94T, 0);
                if (txnReferenceInfo3 != null) {
                    referenceLabel = txnReferenceInfo3.getReferenceLabel();
                } else {
                    referenceLabel = str2;
                }
                if (txnReferenceInfo3 != null) {
                    referenceNo2 = txnReferenceInfo3.getReferenceNo();
                } else {
                    referenceNo2 = str2;
                }
                String str8 = referenceLabel + " " + referenceNo2;
                androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl6 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                sFMiYaMK94T.rJCQt16(1784030451);
                boolean zANB31q7 = sFMiYaMK94T.aNB31q(txnReferenceInfo3);
                if (i19 != 256) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                z14 = zANB31q7 | z13;
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z14) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.DrXCNOo9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TPlO3.rjljd6i(txnReferenceInfo3, communicator);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.DrXCNOo9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TPlO3.rjljd6i(txnReferenceInfo3, communicator);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                ZTkvew3.oyaOvpOs("net.one97.paytm:id/textViewReferenceNo", str8, zTkvew3IvfTYNl6, (Function0) objSgXstV3, sFMiYaMK94T, 6);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, yse280u.XbU7b.eszJ2B0a(i23, sFMiYaMK94T, 0)), "net.one97.paytm:id/spacerMandateDetailsViewsix"), sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            postPaymentMandateInfoDataModel5 = postPaymentMandateInfoDataModel4;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.B7egvu
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TPlO3.q1ORKN(txnMetadata, postPaymentMandateInfoDataModel5, communicator, str, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit oZ7qYn(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.JmXmcSi.eszJ2B0a(semantics, true);
        return Unit.INSTANCE;
    }

    public static final Unit q1ORKN(TxnMeta txnMeta, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, net.one97.paytm.postpaymentsdk.util.AAnYcst aAnYcst, String str, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        dUI84(txnMeta, postPaymentMandateInfoDataModel, aAnYcst, str, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(TxnReferenceInfo txnReferenceInfo, net.one97.paytm.postpaymentsdk.util.AAnYcst aAnYcst) {
        String umnNo;
        if (txnReferenceInfo != null && (umnNo = txnReferenceInfo.getUmnNo()) != null) {
            aAnYcst.qLLw0g(umnNo);
        }
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i(TxnReferenceInfo txnReferenceInfo, net.one97.paytm.postpaymentsdk.util.AAnYcst aAnYcst) {
        String referenceNo;
        if (txnReferenceInfo != null && (referenceNo = txnReferenceInfo.getReferenceNo()) != null) {
            aAnYcst.qLLw0g(referenceNo);
        }
        return Unit.INSTANCE;
    }

    public static final void uTIfLNK0(final List metaInfo, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYa2;
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(901515675);
        int i11 = 6;
        int i12 = (i10 & 6) == 0 ? i10 | (sFMiYaMK94T.aNB31q(metaInfo) ? 4 : 2) : i10;
        if ((i12 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(901515675, i12, -1, "net.one97.paytm.postpaymentsdk.view.custom.MandateItemView (MandateDetailsComposeView.kt:140)");
            }
            Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            float f10 = 0.0f;
            Object obj = null;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
            p205gl.O5Z56VT6 o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
            int i13 = 5;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhOZ7qYn, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.m7KrVcu(context)), r11p5ikb.GU39Hcg.aXYSYCVY(5, 5, 5, 5)), yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_1dp, sFMiYaMK94T, 0), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.jAM6dcNA(context)), r11p5ikb.GU39Hcg.eszJ2B0a(5)), yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_16dp, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_11dp, sFMiYaMK94T, 0)), "net.one97.paytm:id/columnMandateItemView");
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-1132258286);
            int i14 = 0;
            for (Object obj2 : metaInfo) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PostPaymentMandateItemList postPaymentMandateItemList = (PostPaymentMandateItemList) obj2;
                androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                float f11 = i13;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, f10, 1, obj), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 5, null), "net.one97.paytm:id/rowMandateItemView" + i14);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bIvfTYNl = n1vNRFSd.ivfTYNl();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bIvfTYNl, mY3jR3.q1ORKN(), sFMiYaMK94T, i11);
                int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR4.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                Function2 function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR2, 1.5f, false, 2, null), "net.one97.paytm:id/metaInfoKey" + i14);
                String title = postPaymentMandateItemList.getTitle();
                String str = "";
                if (title == null) {
                    title = "";
                }
                androidx.compose.ui.text.ZTkvew3 zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                p205gl.O5Z56VT6 o5z56vt8 = p205gl.O5Z56VT6.eszJ2B0a;
                androidx.compose.runtime.SFMiYa sFMiYa3 = sFMiYaMK94T;
                int i16 = i14;
                int i17 = i13;
                AfGFIA.yiLiUsMh(title, jqavhEszJ2B0a3, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3EszJ2B0a, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt8.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), false, 0, 0, null, null, 0L, 0, null, sFMiYa3, 0, 0, 2040);
                float f12 = 4;
                androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR2, "net.one97.paytm:id/columnMetaInfoView" + i16), 0.0f, 1, null), 3.5f, false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f12), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 0.0f, 10, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR3.qLLw0g(), sFMiYa3, 0);
                int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYa3.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhUYRSwDm);
                Function0 function0EszJ2B0a3 = mY3jR4.eszJ2B0a();
                if (sFMiYa3.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa3.rjljd6i();
                if (sFMiYa3.eImdmIyv()) {
                    sFMiYa3.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYa3.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa3);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a2, mY3jR4.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
                Function2 function2AXYSYCVY3 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                String value = postPaymentMandateItemList.getValue();
                if (value != null) {
                    str = value;
                }
                AfGFIA.yiLiUsMh(str, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR2, "net.one97.paytm:id/metaInfoValue" + i16), androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa3.gA0EO(Xc.XbU7b.uYRSwDm())).zDWsfFRp(), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt8.kOOHmYh(context)), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), false, 0, 0, null, null, 0L, 0, null, sFMiYa3, 0, 0, 2040);
                sFMiYa3.dUI84();
                sFMiYa3.dUI84();
                sFMiYaMK94T = sFMiYa3;
                i14 = i15;
                i11 = 6;
                i13 = i17;
                f10 = 0.0f;
                obj = null;
            }
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.Db8eU7XV
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return TPlO3.uYRSwDm(metaInfo, i10, (androidx.compose.runtime.SFMiYa) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    public static final Unit uYRSwDm(List list, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        uTIfLNK0(list, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(net.one97.paytm.postpaymentsdk.util.AAnYcst aAnYcst) {
        aAnYcst.oZ7qYn();
        return Unit.INSTANCE;
    }
}
