package com.paytm.android.chat.data.repository;

import androidx.paging.ECK8f;
import com.paytm.android.chat.bean.jsonbean.PinnedChannelRequest;
import com.paytm.android.chat.bean.jsonbean.TxNotifyData;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.HicDZW;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatBankBeneficiary;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKPostPaymentResponse;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface RFQ3AA8 extends com.paytm.android.chat.data.repository.MY3jR, XbU7b, AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ ECK8f eszJ2B0a(RFQ3AA8 rfq3aa8, List list, int i10, int i11, boolean z10, boolean z11, long j10, boolean z12, boolean z13, boolean z14, int i12, Object obj) {
            if (obj == null) {
                return rfq3aa8.kOOHmYh(list, i10, i11, z10, z11, j10, z12, z13, (i12 & 256) != 0 ? true : z14);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getChannelsAsPagingSource");
        }
    }

    Object aB0u11(String str, CJRCommonNetworkCall.UserFacing userFacing, String str2, String str3, String str4, Continuation continuation);

    HicDZW aNB31q();

    Object aXYSYCVY(String str, CJRCommonNetworkCall.UserFacing userFacing, String str2, Continuation continuation);

    Object ajI4U(String str, Continuation continuation);

    Object ax4dV(TxNotifyData vVpVRy, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation);

    Object bJd1xA(List list, Continuation continuation);

    HicDZW baBvqf(U080F u080f, String str);

    HicDZW bzHsCEa(String str, List list, int i10, int i11, boolean z10, boolean z11, long j10, boolean z12, boolean z13, Map map, boolean z14);

    Object c1pvtY(String str, Continuation continuation);

    HicDZW cNOKsX(List list);

    Object cSo0B(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, Map map, U080F u080f, Boolean bool, Continuation continuation);

    Object ceTXybVl(long j10, int i10, Continuation continuation);

    Object cn2fu(List list, Continuation continuation);

    Object d3penA(long j10, boolean z10, Continuation continuation);

    Object dUI84(PinnedChannelRequest xbU7b, String str, Continuation continuation);

    Object dhljW(long j10, boolean z10, Continuation continuation);

    ECK8f e13FQ6(String str, String str2);

    Object eImdmIyv(String str, Continuation continuation);

    Object eLbhX59K(String str, Continuation continuation);

    Object egsKh(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, Continuation continuation);

    Object eszJ2B0a(List list, Continuation continuation);

    Object f4bPf(int i10, long j10, Continuation continuation);

    HicDZW fIz14cTt();

    Object fk0tr(long j10, Continuation continuation);

    Object gA0EO(Long l10, Continuation continuation);

    Object gOqrBax(long j10, boolean z10, Continuation continuation);

    Object gbFHS2(List list, Continuation continuation);

    Object hOK23P5(List list, Long l10, int i10, Continuation continuation);

    Object htsFy(List list, Continuation continuation);

    Object iQPti(boolean z10, Continuation continuation);

    Object ivfTYNl(String str, Continuation continuation);

    Object jAM6dcNA(Continuation continuation);

    HicDZW jNLC3lHE();

    Object jdF33N(Continuation continuation);

    Object jwHWK(List list, Continuation continuation);

    Object k1RnCK1W(List list, Continuation continuation);

    ECK8f kOOHmYh(List list, int i10, int i11, boolean z10, boolean z11, long j10, boolean z12, boolean z13, boolean z14);

    Object m7KrVcu(long j10, Continuation continuation);

    Object mK94T(List list, Continuation continuation);

    Object mTWLV(List list, Long l10, List list2, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation);

    Object myMyVU(List list, Continuation continuation);

    Object n84TFkA9(Continuation continuation);

    Object nZaGFW(Map map, boolean z10, Continuation continuation);

    Object nyeBEo(String str, p309k2.AAnYcst aAnYcst, CJRCommonNetworkCall.UserFacing userFacing, String str2, Continuation continuation);

    Object o2Yc6s8(U080F u080f, long j10, Continuation continuation);

    HicDZW oFBLnx7(String str);

    Object oG3PNj(List list, Continuation continuation);

    Object oZ7qYn(String str, p309k2.AAnYcst aAnYcst, CJRCommonNetworkCall.UserFacing userFacing, String str2, Continuation continuation);

    Object oZuW0(U080F u080f, Continuation continuation);

    Object oqgjooY(List list, Continuation continuation);

    Object osx7Pl0E(ChatBankBeneficiary chatBankBeneficiary, String str, Continuation continuation);

    Object oyaOvpOs(long j10, Continuation continuation);

    Object pGHyP(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, MTSDKPostPaymentResponse mTSDKPostPaymentResponse, Function1 function1, Function0 function0, String str, String str2, Continuation continuation);

    Object pIeOLUO0(U080F u080f, Continuation continuation);

    Object pXVfQS(Continuation continuation);

    HicDZW pfHToxF(String str);

    Object pv6OM(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, Map map, U080F u080f, U080F u080f2, Continuation continuation);

    Object q1ORKN(com.paytm.android.chat.bean.jsonbean.MY3jR mY3jR, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation);

    Object qCP0O(U080F u080f, p552s2.MY3jR mY3jR, Continuation continuation);

    Object r5PETn(String str, Continuation continuation);

    HicDZW rCZ0V(String str, int i10);

    Object rE2D9ww(String str, Continuation continuation);

    Object rrOpSI(Map map, U080F u080f, Continuation continuation);

    List rtsRj(List list);

    Object sMxPLer(Continuation continuation);

    Object sVizei(long j10, Long l10, Continuation continuation);

    Object sgCXktTD(CJRCommonNetworkCall.UserFacing userFacing, String str, boolean z10, Continuation continuation);

    HicDZW sgXstV(CJRCommonNetworkCall.VerticalId verticalId, String str, List list, int i10, boolean z10, long j10, boolean z11, boolean z12, Map map, boolean z13, boolean z14);

    Object supclA(ChatPayeeUser chatPayeeUser, CJRCommonNetworkCall.UserFacing userFacing, String str, String str2, String str3, String str4, boolean z10, Continuation continuation);

    Object uTIfLNK0(com.paytm.android.chat.bean.jsonbean.MY3jR mY3jR, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation);

    Object uYRSwDm(String str, String str2, String str3, CJRCommonNetworkCall.UserFacing userFacing, String str4, Continuation continuation);

    Object wZvYQ(Continuation continuation);

    Object wtGiK9b(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, Continuation continuation);

    Object yRhi0ouT(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, Continuation continuation);

    HicDZW ydGaB1bU();

    Object yiLiUsMh(long j10, String str, Continuation continuation);

    Object yxejkub(String str, CJRCommonNetworkCall.UserFacing userFacing, String str2, HashMap map, Continuation continuation);

    Object z3luKc(String str, Continuation continuation);

    Object zDWsfFRp(String str, Continuation continuation);

    Object zgyCN88q(U080F u080f, Continuation continuation);

    Object zlPyDfl(p552s2.MY3jR mY3jR, Continuation continuation);
}
