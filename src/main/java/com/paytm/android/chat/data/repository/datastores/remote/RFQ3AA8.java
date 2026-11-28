package com.paytm.android.chat.data.repository.datastores.remote;

import com.paytm.android.chat.bean.jsonbean.PinnedChannelRequest;
import com.paytm.android.chat.bean.jsonbean.TxNotifyData;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.HashMap;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.HicDZW;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatBankBeneficiary;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import p340l2.UpdateSplitRequest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface RFQ3AA8 {
    Object aXYSYCVY(String str, CJRCommonNetworkCall.UserFacing userFacing, String str2, Continuation continuation);

    Object dUI84(PinnedChannelRequest pinnedChannelRequest, String str, Continuation continuation);

    Object eLbhX59K(CJRCommonNetworkCall.UserFacing userFacing, String str, boolean z10, Continuation continuation);

    Object eszJ2B0a(String str, Continuation continuation);

    Object gA0EO(Long l10, Continuation continuation);

    Object ivfTYNl(String str, Continuation continuation);

    Object jAM6dcNA(ChatPayeeUser chatPayeeUser, TxNotifyData txNotifyData, CJRCommonNetworkCall.UserFacing userFacing, String str, String str2, String str3, String str4, boolean z10, Continuation continuation);

    Object mTWLV(List list, Long l10, List list2, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation);

    Object oZ7qYn(String str, p309k2.AAnYcst aAnYcst, CJRCommonNetworkCall.UserFacing userFacing, String str2, Continuation continuation);

    Object osx7Pl0E(ChatBankBeneficiary chatBankBeneficiary, String str, Continuation continuation);

    Object q1ORKN(com.paytm.android.chat.bean.jsonbean.MY3jR mY3jR, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation);

    Object qLLw0g(p309k2.RFQ3AA8 rfq3aa8, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation);

    Object rJCQt16(p309k2.MY3jR mY3jR, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation);

    Object rjljd6i(p340l2.AAnYcst aAnYcst, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation);

    Object rtsRj(String str, p309k2.AAnYcst aAnYcst, CJRCommonNetworkCall.UserFacing userFacing, String str2, Continuation continuation);

    Object uTIfLNK0(com.paytm.android.chat.bean.jsonbean.MY3jR mY3jR, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation);

    Object uYRSwDm(String str, String str2, String str3, CJRCommonNetworkCall.UserFacing userFacing, String str4, Continuation continuation);

    HicDZW ydGaB1bU();

    Object yxejkub(String str, CJRCommonNetworkCall.UserFacing userFacing, String str2, HashMap map, Continuation continuation);

    Object zDWsfFRp(String str, CJRCommonNetworkCall.UserFacing userFacing, String str2, String str3, String str4, Continuation continuation);

    Object zPJpxWz(String str, UpdateSplitRequest updateSplitRequest, CJRCommonNetworkCall.UserFacing userFacing, String str2, Continuation continuation);
}
