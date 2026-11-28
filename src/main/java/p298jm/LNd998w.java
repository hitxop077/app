package p298jm;

import android.content.Context;
import android.text.SpannableString;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.entity.shopping.CJRRefund;
import net.one97.paytm.common.entity.shopping.CJRTransactionDetails;
import net.one97.paytm.recharge.model.CJRContributionData;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public interface LNd998w {
    String aB0u11(Context context);

    String aNB31q(Context context, CJROrderedCart cJROrderedCart);

    String akPTh9t(Context context, CJROrderedCart cJROrderedCart);

    SpannableString asrpyB(Context context, CJROrderedCart cJROrderedCart);

    String ax4dV(CJROSActionResponseV2 cJROSActionResponseV2);

    String bJd1xA(Context context, CJROrderedCart cJROrderedCart, CJROSActionResponseV2 cJROSActionResponseV2);

    boolean bYzRfh(CJROrderedCart cJROrderedCart);

    boolean bsO5Vo(CJROrderedCart cJROrderedCart);

    String c1pvtY(Context context);

    void ceTXybVl(CJROrderSummaryViewModel cJROrderSummaryViewModel);

    SpannableString d3penA(Context context, CJROSActionResponseV2 cJROSActionResponseV2);

    String dSqtT(Context context, List list);

    String dUI84(Context context, CJRContributionData cJRContributionData, CJROrderedCart cJROrderedCart);

    List dhljW(Context context);

    String e13FQ6(Context context);

    String eImdmIyv(Context context);

    String eTQUrp(Context context);

    String egsKh(Context context);

    String elpzZmY(Context context);

    SpannableString f4bPf(Context context);

    String fIz14cTt();

    String fk0tr(Context context, boolean z10);

    String gA0EO(Context context);

    String gGesuy64(Context context);

    int gOqrBax(Context context, CJROrderedCart cJROrderedCart, boolean z10);

    SpannableString gbFHS2(Context context, CJRTransactionDetails cJRTransactionDetails);

    SpannableString h50zL1N(Context context);

    String hFmLjv(Context context);

    StringBuilder hOK23P5(Context context);

    String htsFy(Context context);

    String hykDcAq();

    boolean iH2Sq1o7(CJROrderedCart cJROrderedCart);

    String iQJlO(Context context);

    String iQPti(Context context);

    String iqeJCB(Context context);

    String ixFdeR(Context context);

    List jAMNa31d(Context context);

    String jNLC3lHE(Context context);

    String jQ1un5PA(Context context);

    String jwHWK(Context context, CJROrderedCart cJROrderedCart);

    String k85yoboL(ArrayList arrayList);

    Pair kOOHmYh(Context context, CJROrderedCart cJROrderedCart);

    String ksKCnVS(Context context);

    String leZeY(Context context);

    String m7KrVcu(Context context, CJROrderedCart cJROrderedCart);

    String mTWLV();

    String n84TFkA9(Context context, CJROrderedCart cJROrderedCart);

    String nCkWf();

    boolean nZaGFW(IJRPaytmDataModel iJRPaytmDataModel, CJROrderedCart cJROrderedCart);

    String o2Yc6s8(Context context);

    String oZ7qYn(Context context);

    String oZuW0(Context context);

    String oqgjooY(Context context);

    String osx7Pl0E(Context context);

    String owktvLvb(Context context, CJROrderedCart cJROrderedCart);

    SpannableString oyaOvpOs(Context context, CJROSActionResponseV2 cJROSActionResponseV2);

    String pGHyP(Context context);

    String pIeOLUO0(Context context);

    SpannableString pe41HzYS(Context context);

    Pair pfHToxF(Context context);

    String pjLCAo(Context context, CJRRefund cJRRefund);

    String pv6OM(Context context, CJROrderedCart cJROrderedCart);

    String pwNLHN6(Context context);

    String qLLw0g(String str, String str2, Context context);

    String qTUhfZ(Context context, CJROrderedCart cJROrderedCart);

    String r5PETn(Context context, CJRTransactionDetails cJRTransactionDetails);

    String rE2D9ww(Context context, CJROrderedCart cJROrderedCart);

    String rJCQt16(CJROSActionResponseV2 cJROSActionResponseV2);

    String rjljd6i(Context context);

    String rrOpSI(Context context, CJROrderedCart cJROrderedCart, CJROSActionResponseV2 cJROSActionResponseV2);

    String rxiMtKDl(Context context, CJRTransactionDetails cJRTransactionDetails);

    String sMxPLer(Context context);

    SpannableString sgXstV(Context context, boolean z10, CJROrderedCart cJROrderedCart, boolean z11);

    List supclA(Context context);

    String sxIF4R1(Context context);

    String tF6en9aP(Context context);

    String tLvuDX9(Context context, CJRTransactionDetails cJRTransactionDetails, CJRRefund cJRRefund);

    String tV9jQB5(Context context);

    ArrayList uTIfLNK0(Context context);

    void uYRSwDm(CJROrderSummary cJROrderSummary);

    boolean wZvYQ();

    String wzitIAJ8(Context context);

    String xAepMXB(Context context, CJROrderedCart cJROrderedCart);

    String yRR2N(Context context);

    boolean yRhi0ouT(Context context, CJROrderedCart cJROrderedCart);

    String ydGaB1bU(Context context);

    String yeAakhkZ(Context context);

    String yxejkub(CJROrderedCart cJROrderedCart);

    Pair z3luKc(Context context);

    String zPJpxWz(Context context, CJROrderedCart cJROrderedCart);

    String zgyCN88q(Context context);

    String zlPyDfl(Context context);
}
