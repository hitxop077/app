package com.paytm.android.chat.data.repository.datastores.remote;

import com.paytm.android.chat.bean.jsonbean.PinnedChannelRequest;
import com.paytm.android.chat.bean.jsonbean.TxNotifyData;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.HashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.HicDZW;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatBankBeneficiary;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.storefront.view.viewmodel.HomeResponse;
import p340l2.UpdateSplitRequest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR implements RFQ3AA8 {
    public final com.paytm.android.chat.network.MY3jR eszJ2B0a;

    /* JADX INFO: renamed from: com.paytm.android.chat.data.repository.datastores.remote.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C0960MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ HashMap<String, String> $headers;
        final /* synthetic */ String $screenName;
        final /* synthetic */ String $url;
        final /* synthetic */ CJRCommonNetworkCall.UserFacing $userFacing;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0960MY3jR(String str, CJRCommonNetworkCall.UserFacing userFacing, String str2, HashMap<String, String> map, Continuation<? super C0960MY3jR> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$userFacing = userFacing;
            this.$screenName = str2;
            this.$headers = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new C0960MY3jR(this.$url, this.$userFacing, this.$screenName, this.$headers, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            com.paytm.android.chat.network.MY3jR mY3jR = MY3jR.this.eszJ2B0a;
            String str = this.$url;
            CJRCommonNetworkCall.UserFacing userFacing = this.$userFacing;
            String str2 = this.$screenName;
            HashMap<String, String> map = this.$headers;
            this.label = 1;
            Object objYxejkub = mY3jR.yxejkub(str, userFacing, str2, map, this);
            return objYxejkub == coroutine_suspended ? coroutine_suspended : objYxejkub;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super HomeResponse> continuation) {
            return ((C0960MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MY3jR(com.paytm.android.chat.network.MY3jR networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.eszJ2B0a = networkClient;
    }

    @Override // com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8
    public Object aXYSYCVY(String str, CJRCommonNetworkCall.UserFacing userFacing, String str2, Continuation continuation) {
        return this.eszJ2B0a.aXYSYCVY(str, userFacing, str2, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8
    public Object dUI84(PinnedChannelRequest pinnedChannelRequest, String str, Continuation continuation) {
        return this.eszJ2B0a.dUI84(pinnedChannelRequest, str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8
    public Object eLbhX59K(CJRCommonNetworkCall.UserFacing userFacing, String str, boolean z10, Continuation continuation) {
        return this.eszJ2B0a.eLbhX59K(userFacing, str, z10, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8
    public Object eszJ2B0a(String str, Continuation continuation) {
        return this.eszJ2B0a.eszJ2B0a(str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8
    public Object gA0EO(Long l10, Continuation continuation) {
        return this.eszJ2B0a.rtsRj(l10, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8
    public Object ivfTYNl(String str, Continuation continuation) {
        return this.eszJ2B0a.ivfTYNl(str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8
    public Object jAM6dcNA(ChatPayeeUser chatPayeeUser, TxNotifyData txNotifyData, CJRCommonNetworkCall.UserFacing userFacing, String str, String str2, String str3, String str4, boolean z10, Continuation continuation) {
        return this.eszJ2B0a.zDWsfFRp(chatPayeeUser, txNotifyData, userFacing, str, str2, str3, str4, z10, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8
    public Object mTWLV(List list, Long l10, List list2, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation) {
        return this.eszJ2B0a.mTWLV(list, l10, list2, userFacing, str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8
    public Object oZ7qYn(String str, p309k2.AAnYcst aAnYcst, CJRCommonNetworkCall.UserFacing userFacing, String str2, Continuation continuation) {
        return this.eszJ2B0a.oZ7qYn(str, aAnYcst, userFacing, str2, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8
    public Object osx7Pl0E(ChatBankBeneficiary chatBankBeneficiary, String str, Continuation continuation) {
        return this.eszJ2B0a.osx7Pl0E(chatBankBeneficiary, str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8
    public Object q1ORKN(com.paytm.android.chat.bean.jsonbean.MY3jR mY3jR, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation) {
        return this.eszJ2B0a.q1ORKN(mY3jR, userFacing, str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8
    public Object qLLw0g(p309k2.RFQ3AA8 rfq3aa8, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation) {
        return this.eszJ2B0a.qLLw0g(rfq3aa8, userFacing, str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8
    public Object rJCQt16(p309k2.MY3jR mY3jR, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation) {
        return this.eszJ2B0a.rJCQt16(mY3jR, userFacing, str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8
    public Object rjljd6i(p340l2.AAnYcst aAnYcst, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation) {
        return this.eszJ2B0a.rjljd6i(aAnYcst, userFacing, str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8
    public Object rtsRj(String str, p309k2.AAnYcst aAnYcst, CJRCommonNetworkCall.UserFacing userFacing, String str2, Continuation continuation) {
        return this.eszJ2B0a.nyeBEo(str, aAnYcst, userFacing, str2, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8
    public Object uTIfLNK0(com.paytm.android.chat.bean.jsonbean.MY3jR mY3jR, CJRCommonNetworkCall.UserFacing userFacing, String str, Continuation continuation) {
        return this.eszJ2B0a.uTIfLNK0(mY3jR, userFacing, str, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8
    public Object uYRSwDm(String str, String str2, String str3, CJRCommonNetworkCall.UserFacing userFacing, String str4, Continuation continuation) {
        return this.eszJ2B0a.uYRSwDm(str, str2, str3, userFacing, str4, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8
    public HicDZW ydGaB1bU() {
        return this.eszJ2B0a.oyaOvpOs();
    }

    @Override // com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8
    public Object yxejkub(String str, CJRCommonNetworkCall.UserFacing userFacing, String str2, HashMap map, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(p310k3.MY3jR.eszJ2B0a(), new C0960MY3jR(str, userFacing, str2, map, null), continuation);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8
    public Object zDWsfFRp(String str, CJRCommonNetworkCall.UserFacing userFacing, String str2, String str3, String str4, Continuation continuation) {
        return this.eszJ2B0a.jAM6dcNA(str, userFacing, str2, str3, str4, continuation);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8
    public Object zPJpxWz(String str, UpdateSplitRequest updateSplitRequest, CJRCommonNetworkCall.UserFacing userFacing, String str2, Continuation continuation) {
        return this.eszJ2B0a.zPJpxWz(str, updateSplitRequest, userFacing, str2, continuation);
    }
}
