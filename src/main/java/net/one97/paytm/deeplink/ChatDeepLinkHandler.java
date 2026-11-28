package net.one97.paytm.deeplink;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import com.google.firebase.messaging.RemoteMessage;
import com.paytm.android.chat.activity.ChatSearchActivity;
import com.paytm.android.chat.data.models.messages.MPCPreviewDrawable;
import com.paytm.contactsSdk.contactsync.AccountContactManager;
import com.paytm.contactsSdk.models.ContactModel;
import com.paytm.network.CJRCommonNetworkCall;
import easypay.manager.Constants;
import java.util.List;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.MNBnd;
import kotlinx.coroutines.OhhnIqrf;
import net.one97.paytm.R;
import net.one97.paytm.chat.ChatCommunicatorImpl;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.ChatLaunchOption;
import net.one97.paytm.common.entity.chat.content.model.EPCChannelFishnetOptions;
import net.one97.paytm.common.entity.chat.content.model.EPCChannelFishnetResult;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.moneytransfer.BankChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatBankBeneficiary;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatMTResult;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatMobileUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;
import net.one97.paytm.common.entity.chat.moneytransfer.CustomerChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.MerchantChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.SubTitleDetails;
import net.one97.paytm.common.entity.chat.moneytransfer.TintedDrawable;
import net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.chat.split.SplitLaunchDetail;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKPostPaymentResponse;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.PassbookImplProvider;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.pd.PDCommunicatorImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class ChatDeepLinkHandler {
    public static AAnYcst aXYSYCVY;
    public static BroadcastReceiver eLbhX59K;
    public static final ChatDeepLinkHandler eszJ2B0a = new ChatDeepLinkHandler();
    public static final wjvz9nzo.GU39Hcg zDWsfFRp = new wjvz9nzo.GU39Hcg(2);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public interface AAnYcst {
        void akPTh9t(Context context, ChatPayeeUser chatPayeeUser, ChatMobileUser chatMobileUser, IJRDataModel iJRDataModel, String str, Boolean bool, SubTitleDetails subTitleDetails, MPCChatSourceTracker mPCChatSourceTracker, String str2, boolean z10, boolean z11);

        void baBvqf();

        void bzHsCEa(Context context, ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, MTSDKPostPaymentResponse mTSDKPostPaymentResponse, ChatLaunchOption chatLaunchOption, String str, MPCChatSourceTracker mPCChatSourceTracker, String str2);

        void ceTXybVl();

        void e13FQ6(Context context, ChatPayeeUser chatPayeeUser, CJRCommonNetworkCall.VerticalId verticalId, Boolean bool, String str, String str2);

        void eImdmIyv(Context context, String str);

        void eTQUrp(Context context, ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, ChatLaunchOption chatLaunchOption, String str, boolean z10, com.paytm.android.chat.managers.channel.MY3jR.RFQ3AA8 rfq3aa8, com.paytm.android.chat.managers.channel.MY3jR.LNd998w lNd998w, MPCChatSourceTracker mPCChatSourceTracker, String str2);

        void egsKh(Context context, String str, String str2, String str3);

        void fk0tr(Context context, MPCChatSourceTracker mPCChatSourceTracker);

        void gbFHS2(Context context, CJRCommonNetworkCall.VerticalId verticalId, MPCChatChannel mPCChatChannel, String str, MPCChatSourceTracker mPCChatSourceTracker, String str2, boolean z10, boolean z11, boolean z12);

        void ivfTYNl(Context context, SplitLaunchDetail splitLaunchDetail);

        void jAM6dcNA(Context context, ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, ChatLaunchOption chatLaunchOption, String str, boolean z10, com.paytm.android.chat.managers.channel.MY3jR.RFQ3AA8 rfq3aa8, com.paytm.android.chat.managers.channel.MY3jR.LNd998w lNd998w, String str2, String str3);

        void m7KrVcu(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, boolean z11, String str8, String str9, boolean z12, String str10, String str11);

        void mK94T(com.paytm.android.chat.usecase.Bv3FS bv3FS);

        void myMyVU(Context context, String str, String str2, String str3);

        void oFBLnx7(Context context, Uri uri);

        void oyaOvpOs(Context context, ChatPayeeUser chatPayeeUser, CJRCommonNetworkCall.VerticalId verticalId, Boolean bool, MPCChatSourceTracker mPCChatSourceTracker, String str);

        void pXVfQS(Context context, Double d10, String str, String str2);

        void qCP0O(Context context, ChatUserType chatUserType, String str, String str2, MPCChatSourceTracker mPCChatSourceTracker);

        Object qLLw0g(ChatPayeeUser chatPayeeUser, EPCChannelFishnetOptions ePCChannelFishnetOptions, Continuation continuation);

        void rrOpSI(List list);

        Object rtsRj(ChatBankBeneficiary chatBankBeneficiary, MPCChatSourceTracker mPCChatSourceTracker, Continuation continuation);

        void sgXstV(Context context, ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, IJRDataModel iJRDataModel, String str, Boolean bool, SubTitleDetails subTitleDetails, MPCChatSourceTracker mPCChatSourceTracker, String str2, boolean z10, boolean z11);

        void wtGiK9b();

        void z3luKc(Context context, boolean z10, boolean z11);

        androidx.lifecycle.AfGFIA zlPyDfl();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<androidx.lifecycle.AfGFIA, Unit> $callback;
        final /* synthetic */ Context $context;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Function1<androidx.lifecycle.AfGFIA, Unit> $callback;
            final /* synthetic */ androidx.lifecycle.AfGFIA $liveData;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(Function1<? super androidx.lifecycle.AfGFIA, Unit> function1, androidx.lifecycle.AfGFIA afGFIA, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$callback = function1;
                this.$liveData = afGFIA;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$callback, this.$liveData, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$callback.invoke(this.$liveData);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(Context context, Function1<? super androidx.lifecycle.AfGFIA, Unit> function1, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$context, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            androidx.lifecycle.AfGFIA afGFIAZlPyDfl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ChatDeepLinkHandler.eszJ2B0a.wtGiK9b(this.$context);
                AAnYcst aAnYcst = ChatDeepLinkHandler.aXYSYCVY;
                if (aAnYcst != null && (afGFIAZlPyDfl = aAnYcst.zlPyDfl()) != null) {
                    Function1<androidx.lifecycle.AfGFIA, Unit> function1 = this.$callback;
                    MNBnd mNBndELbhX59K = kotlinx.coroutines.Q5YIo.eLbhX59K();
                    MY3jR mY3jR = new MY3jR(function1, afGFIAZlPyDfl, null);
                    this.label = 1;
                    if (kotlinx.coroutines.HicDZW.dUI84(mNBndELbhX59K, mY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class MY3jR {
        public static final MY3jR eszJ2B0a = new MY3jR();
        public static final String aXYSYCVY = "com.paytm.android.chat.receiver.ChatNotificationReceiver";

        public final String eszJ2B0a() {
            return aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class N1vNRFSd extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatDeepLinkHandler.this.oqgjooY(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ IDClkQ0 $initJob;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(IDClkQ0 iDClkQ0, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$initJob = iDClkQ0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$initJob, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                IDClkQ0 iDClkQ0 = this.$initJob;
                this.label = 1;
                if (iDClkQ0.rrOpSI(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static /* synthetic */ void aNB31q(ChatDeepLinkHandler chatDeepLinkHandler, Context context, ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, IJRDataModel iJRDataModel, String str, Boolean bool, SubTitleDetails subTitleDetails, MPCChatSourceTracker mPCChatSourceTracker, boolean z10, boolean z11, int i10, Object obj) {
        chatDeepLinkHandler.sgXstV(context, chatPayeeUser, chatPayeeUser2, iJRDataModel, str, bool, subTitleDetails, mPCChatSourceTracker, (i10 & 256) != 0 ? true : z10, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z11);
    }

    public static final void akPTh9t(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        eszJ2B0a.wtGiK9b(context);
        AAnYcst aAnYcst = aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.wtGiK9b();
        }
    }

    public static /* synthetic */ void d3penA(ChatDeepLinkHandler chatDeepLinkHandler, Context context, CJRCommonNetworkCall.VerticalId verticalId, MPCChatChannel mPCChatChannel, String str, MPCChatSourceTracker mPCChatSourceTracker, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        chatDeepLinkHandler.ceTXybVl(context, verticalId, mPCChatChannel, str, mPCChatSourceTracker, (i10 & 32) != 0 ? true : z10, (i10 & 64) != 0 ? false : z11, (i10 & 128) != 0 ? false : z12);
    }

    public static final void ivfTYNl(String refId, net.one97.paytm.pd.search.GU39Hcg details) {
        Intrinsics.checkNotNullParameter(refId, "refId");
        Intrinsics.checkNotNullParameter(details, "details");
        zDWsfFRp.qLLw0g(refId, details);
    }

    public static /* synthetic */ void m7KrVcu(ChatDeepLinkHandler chatDeepLinkHandler, Context context, AAnYcst aAnYcst, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        chatDeepLinkHandler.sVizei(context, aAnYcst, z10, z11);
    }

    public static /* synthetic */ String mTWLV(ChatDeepLinkHandler chatDeepLinkHandler, String str, String str2, MPCChatSourceTracker mPCChatSourceTracker, String str3, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        return chatDeepLinkHandler.yxejkub(str, str2, mPCChatSourceTracker, str3);
    }

    public static final void oFBLnx7(Context context, com.paytm.android.chat.usecase.Bv3FS bv3FS) {
        Intrinsics.checkNotNullParameter(context, "context");
        eszJ2B0a.wtGiK9b(context);
        AAnYcst aAnYcst = aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.mK94T(bv3FS);
        }
        PassbookImplProvider.INSTANCE.eszJ2B0a();
        p477pi.HicDZW.eszJ2B0a.jdF33N(bv3FS != null ? bv3FS.eszJ2B0a() : null);
    }

    public static final void rtsRj(IDClkQ0 iDClkQ0) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new RFQ3AA8(iDClkQ0, null), 2, null);
    }

    public static final com.paytm.android.chat.RFQ3AA8 uTIfLNK0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        eszJ2B0a.wtGiK9b(context);
        return N2.MY3jR.eszJ2B0a().q1ORKN();
    }

    public static /* synthetic */ void ydGaB1bU(ChatDeepLinkHandler chatDeepLinkHandler, Context context, ChatPayeeUser chatPayeeUser, ChatMobileUser chatMobileUser, IJRDataModel iJRDataModel, String str, Boolean bool, SubTitleDetails subTitleDetails, MPCChatSourceTracker mPCChatSourceTracker, boolean z10, boolean z11, int i10, Object obj) {
        chatDeepLinkHandler.myMyVU(context, chatPayeeUser, chatMobileUser, iJRDataModel, str, bool, subTitleDetails, mPCChatSourceTracker, (i10 & 256) != 0 ? true : z10, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z11);
    }

    public static /* synthetic */ void yiLiUsMh(ChatDeepLinkHandler chatDeepLinkHandler, Context context, AAnYcst aAnYcst, String str, Uri uri, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z10 = true;
        }
        if ((i10 & 32) != 0) {
            z11 = true;
        }
        chatDeepLinkHandler.hOK23P5(context, aAnYcst, str, uri, z10, z11);
    }

    public final ChatPayeeUser baBvqf(Uri uri) {
        String queryParameter = uri.getQueryParameter("identifier");
        String queryParameter2 = uri.getQueryParameter("userType");
        if (queryParameter2 != null) {
            int iHashCode = queryParameter2.hashCode();
            if (iHashCode != 277330376) {
                if (iHashCode == 1388802014 && queryParameter2.equals("CUSTOMER")) {
                    String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(uri.getQueryParameter("name"));
                    if (strGA0EO == null) {
                        strGA0EO = uri.getQueryParameter("custName");
                    }
                    String str = strGA0EO;
                    String strGA0EO2 = com.paytm.android.chat.Bv3FS.gA0EO(uri.getQueryParameter("mobileNo"));
                    if (strGA0EO2 == null) {
                        strGA0EO2 = uri.getQueryParameter("custPhone");
                    }
                    String str2 = strGA0EO2;
                    if (queryParameter == null || StringsKt.isBlank(queryParameter)) {
                        return null;
                    }
                    return new CustomerChatPayeeUser(queryParameter, str, str2, null, null);
                }
            } else if (queryParameter2.equals("MERCHANT")) {
                String strGA0EO3 = com.paytm.android.chat.Bv3FS.gA0EO(uri.getQueryParameter("name"));
                if (strGA0EO3 == null) {
                    strGA0EO3 = uri.getQueryParameter("merchantName");
                }
                if (queryParameter != null && !StringsKt.isBlank(queryParameter) && strGA0EO3 != null && !StringsKt.isBlank(strGA0EO3)) {
                    return new MerchantChatPayeeUser(queryParameter, strGA0EO3, null, null);
                }
            }
        }
        return null;
    }

    public final TintedDrawable bsO5Vo(int i10) {
        if (i10 == MPCPreviewDrawable.FAIL.ordinal()) {
            return new TintedDrawable(R.drawable.failed_themed_v3, null, null, 6, null);
        }
        if (i10 == MPCPreviewDrawable.PHOTO.ordinal()) {
            return new TintedDrawable(R.drawable.image, null, Integer.valueOf(R.attr.iconPrimaryMedium), 2, null);
        }
        if (i10 == MPCPreviewDrawable.RUPEE.ordinal()) {
            return new TintedDrawable(R.drawable.ic_rupee_filled, null, null, 6, null);
        }
        return i10 == MPCPreviewDrawable.PENDING.ordinal() ? new TintedDrawable(R.drawable.processing_themed_v3, null, null, 6, null) : n84TFkA9(i10);
    }

    public final JmXmcSi bzHsCEa(Context context, AAnYcst aAnYcst, Uri uri) {
        ChatPayeeUser chatPayeeUserBaBvqf = baBvqf(uri);
        String strC1pvtY = c1pvtY(uri.getQueryParameter("source"));
        if (chatPayeeUserBaBvqf != null) {
            aAnYcst.e13FQ6(context, chatPayeeUserBaBvqf, CJRCommonNetworkCall.VerticalId.CHAT, null, strC1pvtY, "deeplink");
        } else {
            m7KrVcu(this, context, aAnYcst, false, false, 12, null);
        }
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final String c1pvtY(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return "dl_nf";
        }
        return "dl_" + str;
    }

    public final void ceTXybVl(Context context, CJRCommonNetworkCall.VerticalId verticalId, MPCChatChannel channel, String str, MPCChatSourceTracker sourceTracker, boolean z10, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        wtGiK9b(context);
        AAnYcst aAnYcst = aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.gbFHS2(context, verticalId, channel, str, sourceTracker, "interface", z10, z11, z12);
        }
    }

    public final boolean dUI84(Context context, Intent intent, ContentResolver contentResolver) {
        ContactModel intentDataForContact;
        String sanitisedNumber;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        boolean z10 = false;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (Intrinsics.areEqual("vnd.android.cursor.item/net.one97.paytm.chat", intent != null ? intent.getType() : null) && (intentDataForContact = AccountContactManager.INSTANCE.getIntentDataForContact(intent, contentResolver)) != null && (sanitisedNumber = intentDataForContact.getSanitisedNumber()) != null && !StringsKt.isBlank(sanitisedNumber)) {
                z10 = true;
                Gyx10a.MY3jR.qLLw0g(Gyx10a.eszJ2B0a, context, "paytmmp://chat?featuretype=start_chat&phone=" + intentDataForContact.getSanitisedNumber() + "&phoneName=" + intentDataForContact.getName(), null, null, 8, null);
            }
            Result.m429constructorimpl(Unit.INSTANCE);
            return z10;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
            return z10;
        }
    }

    public final void dhljW(AAnYcst listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        aXYSYCVY = listener;
    }

    public final JmXmcSi eImdmIyv(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        AAnYcst aAnYcst = aXYSYCVY;
        if (aAnYcst == null) {
            wtGiK9b(context);
            aAnYcst = aXYSYCVY;
        }
        AAnYcst aAnYcst2 = aAnYcst;
        if (aAnYcst2 == null) {
            wtGiK9b(context);
        }
        if (aAnYcst2 == null) {
            return new JmXmcSi.MY3jR("Chat not initialized");
        }
        if ("sheroes".equals(deepLinkData.getUrlType())) {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("sheroes_deeplink", "paytmmp://mini-app?aId=f0361c49ef15490d8e3b8f976c0f56b7&data=eyJwYXRoIjoiL2ZlZWQiLCJwYXJhbXMiOiI/c291cmNlPXBheXRtIiwic3BhcmFtcyI6e319");
            Gyx10a.MY3jR.qLLw0g(Gyx10a.eszJ2B0a, context, (strKHUok5hr == null || StringsKt.isBlank(strKHUok5hr)) ? "paytmmp://mini-app?aId=f0361c49ef15490d8e3b8f976c0f56b7&data=eyJwYXRoIjoiL2ZlZWQiLCJwYXJhbXMiOiI/c291cmNlPXBheXRtIiwic3BhcmFtcyI6e319" : strKHUok5hr, null, null, 8, null);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (Intrinsics.areEqual(p524r4.HicDZW.FEATURE_TYPE_START_CHAT, deepLinkData.getMFeatureType())) {
            return z3luKc(context, aAnYcst2, deepLinkData);
        }
        if (Intrinsics.areEqual("money_transfer", deepLinkData.getMFeatureType())) {
            return z3luKc(context, aAnYcst2, deepLinkData);
        }
        if (Intrinsics.areEqual("click_notify", deepLinkData.getMFeatureType())) {
            return z3luKc(context, aAnYcst2, deepLinkData);
        }
        if (Intrinsics.areEqual("handle_fcm", deepLinkData.getMFeatureType())) {
            return mK94T(context, deepLinkData);
        }
        if (Intrinsics.areEqual("start_profile", deepLinkData.getMFeatureType())) {
            return gOqrBax(context, aAnYcst2, deepLinkData);
        }
        if (Intrinsics.areEqual("split", deepLinkData.getMFeatureType())) {
            return rjljd6i(context, aAnYcst2, deepLinkData);
        }
        if (Intrinsics.areEqual("new_chat", deepLinkData.getMFeatureType())) {
            Intent intent = new Intent(context, (Class<?>) ChatSearchActivity.class);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (Intrinsics.areEqual("split_detail", deepLinkData.getMFeatureType())) {
            return zPJpxWz(context, aAnYcst2, deepLinkData);
        }
        if (Intrinsics.areEqual("invite_via_link", deepLinkData.getMFeatureType())) {
            return oZ7qYn(context, aAnYcst2, deepLinkData);
        }
        if (Intrinsics.areEqual("open_self_transfer_chat", deepLinkData.getMFeatureType())) {
            return wZvYQ(context, aAnYcst2, deepLinkData);
        }
        if (Intrinsics.areEqual(p524r4.HicDZW.FEATURE_TYPE_START_EXISTING_CHAT, deepLinkData.getMFeatureType())) {
            return eTQUrp(context, aAnYcst2, deepLinkData);
        }
        m7KrVcu(this, context, aAnYcst2, false, false, 12, null);
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x0087  */
    public final JmXmcSi eTQUrp(Context context, AAnYcst aAnYcst, DeepLinkData deepLinkData) {
        String strGA0EO;
        String queryParameter;
        ChatUserType chatUserType;
        String str;
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        if (mDeepLinkUri == null) {
            return new JmXmcSi.MY3jR("Invalid deeplink");
        }
        String queryParameter2 = mDeepLinkUri.getQueryParameter("source");
        if (queryParameter2 == null || (strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(queryParameter2)) == null) {
            strGA0EO = "OpenExistingChatDeeplink";
        }
        String str2 = strGA0EO;
        String queryParameter3 = mDeepLinkUri.getQueryParameter("userType");
        String queryParameter4 = null;
        if (queryParameter3 != null) {
            switch (queryParameter3) {
                case "VPA":
                    chatUserType = ChatUserType.VPA;
                    queryParameter = mDeepLinkUri.getQueryParameter("vpa");
                    str = queryParameter4;
                    break;
                case "BANK":
                    queryParameter4 = mDeepLinkUri.getQueryParameter("name");
                    chatUserType = ChatUserType.BANK;
                    queryParameter = mDeepLinkUri.getQueryParameter(p524r4.HicDZW.KEY_ACC_REF_ID);
                    str = queryParameter4;
                    break;
                case "MERCHANT":
                    chatUserType = ChatUserType.MERCHANT;
                    queryParameter = mDeepLinkUri.getQueryParameter("mid");
                    str = queryParameter4;
                    break;
                case "CUSTOMER":
                    chatUserType = ChatUserType.CUSTOMER;
                    queryParameter = mDeepLinkUri.getQueryParameter("custId");
                    str = queryParameter4;
                    break;
                default:
                    queryParameter = null;
                    chatUserType = null;
                    str = null;
                    break;
            }
        } else {
            queryParameter = null;
            chatUserType = null;
            str = null;
        }
        MPCChatSourceTracker mPCChatSourceTracker = new MPCChatSourceTracker(str2, CJRCommonNetworkCall.VerticalId.CHAT, null, null, 12, null);
        if (chatUserType == null || queryParameter == null || StringsKt.isBlank(queryParameter)) {
            return new JmXmcSi.MY3jR("Not Enough data, Invalid deeplink");
        }
        aAnYcst.qCP0O(context, chatUserType, queryParameter, str, mPCChatSourceTracker);
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final void egsKh(Context context, CJRCommonNetworkCall.VerticalId verticalId, MPCChatChannel channel, String str, MPCChatSourceTracker sourceTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        d3penA(this, context, verticalId, channel, str, sourceTracker, false, false, false, 224, null);
    }

    public final void f4bPf(Context context, ChatPayeeUser sender, ChatMobileUser receiver, IJRDataModel iJRDataModel, String str, Boolean bool, SubTitleDetails subTitleDetails, MPCChatSourceTracker sourceTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        ydGaB1bU(this, context, sender, receiver, iJRDataModel, str, bool, subTitleDetails, sourceTracker, false, false, 768, null);
    }

    public final void fIz14cTt(Context context, SplitLaunchDetail splitDetail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(splitDetail, "splitDetail");
        AAnYcst aAnYcst = aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.ivfTYNl(context, splitDetail);
        }
    }

    public final boolean fk0tr(DeepLinkData deepLinkData) {
        return StringsKt.equals$default(deepLinkData.getUrlType(), "paytmupdate", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "notification", false, 2, null);
    }

    public final boolean gA0EO(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return jdF33N(deepLinkData);
    }

    public final JmXmcSi gOqrBax(Context context, AAnYcst aAnYcst, DeepLinkData deepLinkData) {
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        if (mDeepLinkUri == null) {
            return new JmXmcSi.MY3jR("Invalid deeplink");
        }
        String queryParameter = mDeepLinkUri.getQueryParameter("userType");
        if (queryParameter != null && !StringsKt.isBlank(queryParameter)) {
            return bzHsCEa(context, aAnYcst, mDeepLinkUri);
        }
        String queryParameter2 = mDeepLinkUri.getQueryParameter(p524r4.HicDZW.KEY_CHANNEL_URL);
        String queryParameter3 = mDeepLinkUri.getQueryParameter(p524r4.HicDZW.KEY_PHONE);
        String strC1pvtY = c1pvtY(String.valueOf(mDeepLinkUri.getQueryParameter("source")));
        if ((queryParameter2 == null || StringsKt.isBlank(queryParameter2)) && (queryParameter3 == null || StringsKt.isBlank(queryParameter3))) {
            m7KrVcu(this, context, aAnYcst, false, false, 12, null);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (queryParameter2 == null) {
            return new JmXmcSi.MY3jR("ChannelUrl and PhoneNumber are both null");
        }
        aAnYcst.myMyVU(context, queryParameter2, strC1pvtY, "deeplink");
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final void hOK23P5(Context context, AAnYcst aAnYcst, String str, Uri uri, boolean z10, boolean z11) {
        ChatPayeeUser vpaChatPayeeUser;
        CustomerChatPayeeUser customerChatPayeeUserSMxPLer = sMxPLer();
        String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(uri.getQueryParameter("txnId"));
        String strGA0EO2 = com.paytm.android.chat.Bv3FS.gA0EO(uri.getQueryParameter("txnDate"));
        String strC1pvtY = c1pvtY(uri.getQueryParameter("source"));
        String strGA0EO3 = com.paytm.android.chat.Bv3FS.gA0EO(uri.getQueryParameter(TxnTagBottomSheetV3.STREAM_SOURCE));
        switch (str) {
            case "VPA":
                String queryParameter = uri.getQueryParameter("vpa");
                String queryParameter2 = uri.getQueryParameter(p524r4.HicDZW.KEY_TXN_CATEGORY);
                vpaChatPayeeUser = (queryParameter != null && !StringsKt.isBlank(queryParameter) && queryParameter2 != null && !StringsKt.isBlank(queryParameter2)) ? new VpaChatPayeeUser(queryParameter, queryParameter, queryParameter2, null, null, null, null, null, null) : null;
                break;
            case "BANK":
                String queryParameter3 = uri.getQueryParameter("name");
                String queryParameter4 = uri.getQueryParameter(Constants.EVENTS_BANK_NAME);
                String queryParameter5 = uri.getQueryParameter(p524r4.HicDZW.KEY_ACC_REF_ID);
                String queryParameter6 = uri.getQueryParameter("maskedAccNo");
                vpaChatPayeeUser = (queryParameter5 != null && !StringsKt.isBlank(queryParameter5) && queryParameter4 != null && !StringsKt.isBlank(queryParameter4) && queryParameter6 != null && !StringsKt.isBlank(queryParameter6)) ? new BankChatPayeeUser(queryParameter5, queryParameter4, queryParameter5, queryParameter6, queryParameter3, null, null, uri.getQueryParameter("ifsc"), null, null) : null;
                break;
            case "MERCHANT":
                String queryParameter7 = uri.getQueryParameter("mid");
                String queryParameter8 = uri.getQueryParameter("name");
                vpaChatPayeeUser = (queryParameter7 != null && !StringsKt.isBlank(queryParameter7) && queryParameter8 != null && !StringsKt.isBlank(queryParameter8)) ? new MerchantChatPayeeUser(queryParameter7, queryParameter8, null, null) : null;
                break;
            case "CUSTOMER":
                String queryParameter9 = uri.getQueryParameter("custId");
                vpaChatPayeeUser = (queryParameter9 != null && !StringsKt.isBlank(queryParameter9) && !StringsKt.equals(queryParameter9, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL, true)) ? new CustomerChatPayeeUser(queryParameter9, uri.getQueryParameter("custName"), uri.getQueryParameter("custPhone"), null, null) : null;
                break;
            default:
                vpaChatPayeeUser = null;
                break;
        }
        if (vpaChatPayeeUser == null) {
            m7KrVcu(this, context, aAnYcst, false, false, 12, null);
            return;
        }
        com.paytm.android.chat.managers.channel.MY3jR.LNd998w c0966MY3jR = (strGA0EO == null || strGA0EO3 == null) ? new com.paytm.android.chat.managers.channel.MY3jR.LNd998w.C0966MY3jR() : new com.paytm.android.chat.managers.channel.MY3jR.LNd998w.AAnYcst(strGA0EO, strGA0EO2, strGA0EO3);
        String queryParameter10 = uri.getQueryParameter("defaultMessage");
        String queryParameter11 = uri.getQueryParameter("autoSend");
        q1ORKN(context, customerChatPayeeUserSMxPLer, vpaChatPayeeUser, (queryParameter10 == null || StringsKt.isBlank(queryParameter10)) ? new ChatLaunchOption.LaunchChat() : new ChatLaunchOption.LaunchChatWithMessage(queryParameter10, queryParameter11 != null ? StringsKt.equals(queryParameter11, "true", true) : false), null, z10, CollectionsKt.listOf((Object[]) new String[]{SDKConstants.TYPE_BANK, "VPA"}).contains(str) ? com.paytm.android.chat.managers.channel.MY3jR.RFQ3AA8.EXTERNAL : null, c0966MY3jR, strC1pvtY);
    }

    public final void htsFy(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (eLbhX59K == null) {
            eLbhX59K = new BroadcastReceiver() { // from class: net.one97.paytm.deeplink.ChatDeepLinkHandler$registerBroadcast$1

                /* JADX INFO: compiled from: Obfuscated */
                public static final class MY3jR extends SuspendLambda implements Function2 {
                    final /* synthetic */ Context $context;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public MY3jR(Context context, Continuation<? super MY3jR> continuation) {
                        super(2, continuation);
                        this.$context = context;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new MY3jR(this.$context, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        ChatDeepLinkHandler.eszJ2B0a.wtGiK9b(this.$context);
                        ChatDeepLinkHandler.AAnYcst aAnYcst = ChatDeepLinkHandler.aXYSYCVY;
                        if (aAnYcst != null) {
                            aAnYcst.ceTXybVl();
                        }
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                        return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    boolean zYwA25jds = p497q7.Lx1jI.ywA25jds(context2);
                    String.valueOf(zYwA25jds);
                    if (zYwA25jds) {
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new MY3jR(context2, null), 2, null);
                    }
                }
            };
        }
        aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(context);
        BroadcastReceiver broadcastReceiver = eLbhX59K;
        Intrinsics.checkNotNull(broadcastReceiver);
        mY3jRAXYSYCVY.eLbhX59K(broadcastReceiver, new IntentFilter("action_update_login_status"));
    }

    public final void jAM6dcNA(Context context, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final IDClkQ0 iDClkQ0ELbhX59K = kotlinx.coroutines.HicDZW.eLbhX59K(OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), kotlinx.coroutines.CWlPQz9u.LAZY, new LNd998w(context, callback, null));
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.deeplink.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                ChatDeepLinkHandler.rtsRj(iDClkQ0ELbhX59K);
            }
        }, 400L);
    }

    public final void jNLC3lHE(Context context) {
        wtGiK9b(context);
        AAnYcst aAnYcst = aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.baBvqf();
        }
    }

    public final boolean jdF33N(DeepLinkData deepLinkData) {
        return StringsKt.equals$default(deepLinkData.getUrlType(), "chat", false, 2, null) || (StringsKt.equals$default(deepLinkData.getUrlType(), "chatv2", false, 2, null) && (StringsKt.equals(deepLinkData.getMFeatureType(), "money_transfer", true) || StringsKt.equals$default(deepLinkData.getMFeatureType(), p524r4.HicDZW.FEATURE_TYPE_START_CHAT, false, 2, null) || StringsKt.equals$default(deepLinkData.getMFeatureType(), "click_notify", false, 2, null) || StringsKt.equals$default(deepLinkData.getMFeatureType(), "handle_fcm", false, 2, null) || StringsKt.equals$default(deepLinkData.getMFeatureType(), "start_profile", false, 2, null) || StringsKt.equals$default(deepLinkData.getMFeatureType(), "split_detail", false, 2, null) || StringsKt.equals$default(deepLinkData.getMFeatureType(), "invite_via_link", false, 2, null) || StringsKt.equals$default(deepLinkData.getMFeatureType(), "open_self_transfer_chat", false, 2, null) || StringsKt.equals$default(deepLinkData.getMFeatureType(), p524r4.HicDZW.FEATURE_TYPE_START_EXISTING_CHAT, false, 2, null))) || fk0tr(deepLinkData) || StringsKt.equals$default(deepLinkData.getUrlType(), "sheroes", false, 2, null);
    }

    public final boolean kOOHmYh(Context context, net.one97.paytm.pd.search.GU39Hcg gU39Hcg) {
        com.paytm.android.pd.tomobile.entity.VVpVRy vVpVRyZDWsfFRp;
        kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a;
        Objects.toString(gU39Hcg);
        PDCommunicatorImpl pDCommunicatorImplEszJ2B0a = PDCommunicatorImpl.INSTANCE.eszJ2B0a();
        if (pDCommunicatorImplEszJ2B0a == null || (vVpVRyZDWsfFRp = gU39Hcg.zDWsfFRp()) == null) {
            return false;
        }
        int mode = vVpVRyZDWsfFRp.getMode();
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity == null || (qLaNltKDEszJ2B0a = androidx.lifecycle.IMpOqqn.eszJ2B0a(fragmentActivity)) == null) {
            qLaNltKDEszJ2B0a = kotlinx.coroutines.YcaGN.eszJ2B0a(EmptyCoroutineContext.INSTANCE);
        }
        PDCommunicatorImpl.r1Qlf(pDCommunicatorImplEszJ2B0a, context, mode, gU39Hcg.eszJ2B0a(), gU39Hcg.aXYSYCVY(), gU39Hcg.ivfTYNl(), gU39Hcg.eLbhX59K(), gU39Hcg.osx7Pl0E(), qLaNltKDEszJ2B0a, false, 256, null);
        return true;
    }

    public final JmXmcSi mK94T(Context context, DeepLinkData deepLinkData) {
        RemoteMessage remoteMessage;
        Intent intent = new Intent();
        intent.setClassName(context, MY3jR.eszJ2B0a.eszJ2B0a());
        Bundle mBundle = deepLinkData.getMBundle();
        if (mBundle != null && (remoteMessage = (RemoteMessage) mBundle.getParcelable("remote_message")) != null) {
            intent.putExtra("remote_message", remoteMessage);
        }
        context.sendBroadcast(intent);
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final void myMyVU(Context context, ChatPayeeUser sender, ChatMobileUser receiver, IJRDataModel iJRDataModel, String str, Boolean bool, SubTitleDetails subTitleDetails, MPCChatSourceTracker sourceTracker, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        wtGiK9b(context);
        AAnYcst aAnYcst = aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.akPTh9t(context, sender, receiver, iJRDataModel, str, bool, subTitleDetails, sourceTracker, "interface", z10, z11);
        }
    }

    public final TintedDrawable n84TFkA9(int i10) {
        if (i10 == MPCPreviewDrawable.FAIL.ordinal()) {
            return new TintedDrawable(R.drawable.failed_themed, null, null, 6, null);
        }
        if (i10 == MPCPreviewDrawable.FILE.ordinal()) {
            return new TintedDrawable(R.drawable.statement, null, Integer.valueOf(R.attr.iconNeutralMedium), 2, null);
        }
        if (i10 == MPCPreviewDrawable.AUDIO.ordinal()) {
            return new TintedDrawable(R.drawable.volume_up, null, Integer.valueOf(R.attr.iconNeutralMedium), 2, null);
        }
        if (i10 == MPCPreviewDrawable.PHOTO.ordinal()) {
            return new TintedDrawable(R.drawable.image, null, Integer.valueOf(R.attr.iconPrimaryStrong), 2, null);
        }
        if (i10 == MPCPreviewDrawable.RUPEE.ordinal()) {
            return new TintedDrawable(R.drawable.ic_rupee_filled, null, null, 6, null);
        }
        if (i10 == MPCPreviewDrawable.CONTACT.ordinal()) {
            return new TintedDrawable(R.drawable.contacts, null, Integer.valueOf(R.attr.iconNeutralMedium), 2, null);
        }
        if (i10 == MPCPreviewDrawable.PENDING.ordinal()) {
            return new TintedDrawable(R.drawable.processing_themed, null, null, 6, null);
        }
        if (i10 == MPCPreviewDrawable.UPI_REQUESTED.ordinal()) {
            return new TintedDrawable(R.drawable.chat_ic_payment_requested, null, null, 6, null);
        }
        if (i10 == MPCPreviewDrawable.LOCAL.ordinal()) {
            return new TintedDrawable(R.drawable.processing, null, Integer.valueOf(R.attr.iconNeutralMedium), 2, null);
        }
        return null;
    }

    public final void nyeBEo(Context context, ChatPayeeUser sender, ChatPayeeUser receiver, MTSDKPostPaymentResponse txDetail, String str, ChatLaunchOption launchOption, MPCChatSourceTracker sourceTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(txDetail, "txDetail");
        Intrinsics.checkNotNullParameter(launchOption, "launchOption");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        wtGiK9b(context);
        AAnYcst aAnYcst = aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.bzHsCEa(context, sender, receiver, txDetail, launchOption, str, sourceTracker, "interface");
        }
    }

    public final JmXmcSi oZ7qYn(Context context, AAnYcst aAnYcst, DeepLinkData deepLinkData) {
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        if (mDeepLinkUri == null) {
            return new JmXmcSi.MY3jR("Invalid deeplink");
        }
        aAnYcst.oFBLnx7(context, mDeepLinkUri);
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object oqgjooY(Context context, ChatBankBeneficiary chatBankBeneficiary, MPCChatSourceTracker mPCChatSourceTracker, Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        Object objRtsRj = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objRtsRj);
            wtGiK9b(context);
            AAnYcst aAnYcst = aXYSYCVY;
            if (aAnYcst != null) {
                n1vNRFSd.label = 1;
                objRtsRj = aAnYcst.rtsRj(chatBankBeneficiary, mPCChatSourceTracker, n1vNRFSd);
                if (objRtsRj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new ChatMTResult.Error("Listener not registered", 0);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objRtsRj);
        ChatMTResult chatMTResult = (ChatMTResult) objRtsRj;
        if (chatMTResult != null) {
            return chatMTResult;
        }
        return new ChatMTResult.Error("Listener not registered", 0);
    }

    public final boolean osx7Pl0E(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return jdF33N(deepLinkData);
    }

    public final String oyaOvpOs() {
        return p745yi.MY3jR.zDWsfFRp() + "chat?featuretype=handle_fcm";
    }

    public final void pXVfQS(Context context, List txnIdList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(txnIdList, "txnIdList");
        wtGiK9b(context);
        AAnYcst aAnYcst = aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.rrOpSI(txnIdList);
        }
    }

    public final void q1ORKN(Context context, ChatPayeeUser sender, ChatPayeeUser receiver, ChatLaunchOption launchOption, String str, boolean z10, com.paytm.android.chat.managers.channel.MY3jR.RFQ3AA8 rfq3aa8, com.paytm.android.chat.managers.channel.MY3jR.LNd998w lNd998w, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(launchOption, "launchOption");
        Intrinsics.checkNotNullParameter(source, "source");
        wtGiK9b(context);
        AAnYcst aAnYcst = aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.jAM6dcNA(context, sender, receiver, launchOption, str, z10, rfq3aa8, lNd998w, source, "deeplink");
        }
    }

    public final void qLLw0g(Context context, ChatPayeeUser receiver, ChatLaunchOption launchOptions, MPCChatSourceTracker sourceTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(launchOptions, "launchOptions");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        wtGiK9b(context);
        CustomerChatPayeeUser customerChatPayeeUserSMxPLer = sMxPLer();
        AAnYcst aAnYcst = aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.eTQUrp(context, customerChatPayeeUserSMxPLer, receiver, launchOptions, null, false, null, null, sourceTracker, "interface");
        }
    }

    public final O2.MY3jR rJCQt16(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        wtGiK9b(context);
        return N2.MY3jR.eszJ2B0a();
    }

    public final JmXmcSi rjljd6i(Context context, AAnYcst aAnYcst, DeepLinkData deepLinkData) {
        String strGA0EO;
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        if (mDeepLinkUri == null) {
            return new JmXmcSi.MY3jR("Invalid deeplink");
        }
        String queryParameter = mDeepLinkUri.getQueryParameter("amount");
        String queryParameter2 = mDeepLinkUri.getQueryParameter("note");
        String queryParameter3 = mDeepLinkUri.getQueryParameter("source");
        if (queryParameter3 == null || (strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(queryParameter3)) == null) {
            strGA0EO = "Deeplink";
        }
        aAnYcst.pXVfQS(context, queryParameter != null ? StringsKt.toDoubleOrNull(queryParameter) : null, queryParameter2, strGA0EO);
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final void rrOpSI(Context context, ChatPayeeUser receiver, CJRCommonNetworkCall.VerticalId verticalID, Boolean bool, MPCChatSourceTracker sourceTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(verticalID, "verticalID");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        wtGiK9b(context);
        AAnYcst aAnYcst = aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.oyaOvpOs(context, receiver, verticalID, bool, sourceTracker, "interface");
        }
    }

    public final CustomerChatPayeeUser sMxPLer() {
        com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jRMK94T = N2.MY3jR.eszJ2B0a().mK94T();
        return new CustomerChatPayeeUser(mY3jRMK94T.eImdmIyv(), mY3jRMK94T.sMxPLer(), mY3jRMK94T.getMobileNumber(), null, null);
    }

    public final void sVizei(Context context, AAnYcst aAnYcst, boolean z10, boolean z11) {
        aAnYcst.z3luKc(context, z10, z11);
    }

    public final void sgXstV(Context context, ChatPayeeUser sender, ChatPayeeUser receiver, IJRDataModel iJRDataModel, String str, Boolean bool, SubTitleDetails subTitleDetails, MPCChatSourceTracker sourceTracker, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        wtGiK9b(context);
        AAnYcst aAnYcst = aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.sgXstV(context, sender, receiver, iJRDataModel, str, bool, subTitleDetails, sourceTracker, "interface", z10, z11);
        }
    }

    public final String uYRSwDm(String channelUrl, MPCChatSourceTracker sourceTracker) {
        String strName;
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        String name = sourceTracker.getName();
        if (name == null || StringsKt.isBlank(name)) {
            strName = sourceTracker.getVerticalID().name();
        } else {
            strName = sourceTracker.getVerticalID() + "_" + sourceTracker.getName();
        }
        return "paytmmp://chat?featuretype=start_chat&groupChannelUrl=" + channelUrl + "&source=" + strName;
    }

    public final JmXmcSi wZvYQ(Context context, AAnYcst aAnYcst, DeepLinkData deepLinkData) {
        String strGA0EO;
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        if (mDeepLinkUri == null) {
            return new JmXmcSi.MY3jR("Invalid deeplink");
        }
        String queryParameter = mDeepLinkUri.getQueryParameter("source");
        if (queryParameter == null || (strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(queryParameter)) == null) {
            strGA0EO = "SelfTransferDeeplink";
        }
        aAnYcst.fk0tr(context, new MPCChatSourceTracker(strGA0EO, CJRCommonNetworkCall.VerticalId.CHAT, null, null, 12, null));
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final void wtGiK9b(Context context) {
        Context applicationContext;
        if (context != null) {
            try {
                applicationContext = context.getApplicationContext();
            } catch (Exception unused) {
                return;
            }
        } else {
            applicationContext = null;
        }
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            ChatCommunicatorImpl.INSTANCE.ivfTYNl(application);
        }
    }

    public final String yxejkub(String str, String phoneNumber, MPCChatSourceTracker sourceTracker, String str2) {
        String strName;
        String str3;
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        String name = sourceTracker.getName();
        if (name == null || StringsKt.isBlank(name)) {
            strName = sourceTracker.getVerticalID().name();
        } else {
            strName = sourceTracker.getVerticalID() + "_" + sourceTracker.getName();
        }
        String str4 = "";
        if (str != null) {
            str3 = "&phoneName=" + str;
        } else {
            str3 = "";
        }
        if (str2 != null && !StringsKt.isBlank(str2)) {
            str4 = "&profileRefID=" + str2;
        }
        return "paytmmp://chat?featuretype=start_chat&phone=" + phoneNumber + str3 + "&source=" + strName + str4;
    }

    public final JmXmcSi z3luKc(Context context, AAnYcst aAnYcst, DeepLinkData deepLinkData) {
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        if (mDeepLinkUri == null) {
            return new JmXmcSi.MY3jR("Invalid deeplink");
        }
        String queryParameter = mDeepLinkUri.getQueryParameter("userType");
        String queryParameter2 = mDeepLinkUri.getQueryParameter("profileRefID");
        net.one97.paytm.pd.search.GU39Hcg gU39Hcg = (queryParameter2 == null || StringsKt.isBlank(queryParameter2)) ? null : (net.one97.paytm.pd.search.GU39Hcg) zDWsfFRp.dUI84(queryParameter2);
        if (queryParameter2 != null) {
            aAnYcst.eImdmIyv(context, gU39Hcg != null ? "profileRefIdMapping_Hits" : "profileRefIdMapping_Miss");
        }
        if (gU39Hcg != null && kOOHmYh(context, gU39Hcg)) {
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (queryParameter == null || StringsKt.isBlank(queryParameter)) {
            String queryParameter3 = mDeepLinkUri.getQueryParameter(p524r4.HicDZW.KEY_CHANNEL_URL);
            boolean zEquals = StringsKt.equals("true", mDeepLinkUri.getQueryParameter("fromFCM"), true);
            boolean zEquals2 = StringsKt.equals("true", mDeepLinkUri.getQueryParameter("fromNotification"), false);
            boolean zEquals3 = StringsKt.equals("true", mDeepLinkUri.getQueryParameter("showSnackBarIfChannelNA"), false);
            String queryParameter4 = mDeepLinkUri.getQueryParameter("paytm_channel_id");
            String queryParameter5 = mDeepLinkUri.getQueryParameter("phoneName");
            String queryParameter6 = mDeepLinkUri.getQueryParameter(p524r4.HicDZW.KEY_PHONE);
            String queryParameter7 = mDeepLinkUri.getQueryParameter("defaultMessage");
            String queryParameter8 = mDeepLinkUri.getQueryParameter("chat_type");
            String queryParameter9 = mDeepLinkUri.getQueryParameter("source");
            String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(mDeepLinkUri.getQueryParameter("channelCustomType"));
            String strGA0EO2 = com.paytm.android.chat.Bv3FS.gA0EO(mDeepLinkUri.getQueryParameter("messageCustomType"));
            String queryParameter10 = mDeepLinkUri.getQueryParameter("autoSend");
            boolean zEquals4 = queryParameter10 != null ? StringsKt.equals(queryParameter10, "true", true) : false;
            if ((queryParameter3 == null || StringsKt.isBlank(queryParameter3)) && ((queryParameter6 == null || StringsKt.isBlank(queryParameter6)) && (queryParameter4 == null || StringsKt.isBlank(queryParameter4)))) {
                ChatDeepLinkHandler chatDeepLinkHandler = this;
                chatDeepLinkHandler.sVizei(context, aAnYcst, zEquals, zEquals3);
            } else {
                aAnYcst.m7KrVcu(context, queryParameter3, queryParameter5, queryParameter6, queryParameter4, queryParameter8, deepLinkData.getMDeepLinkUrl(), queryParameter7, zEquals, zEquals2, strGA0EO, strGA0EO2, zEquals4, c1pvtY(queryParameter9), "deeplink");
            }
        } else {
            yiLiUsMh(this, context, aAnYcst, queryParameter, mDeepLinkUri, false, false, 48, null);
        }
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final Object zDWsfFRp(Context context, ChatPayeeUser chatPayeeUser, EPCChannelFishnetOptions ePCChannelFishnetOptions, Continuation continuation) {
        AAnYcst aAnYcst = aXYSYCVY;
        wtGiK9b(context);
        return aAnYcst == null ? EPCChannelFishnetResult.NO_EXISTING_CHANNEL : aAnYcst.qLLw0g(chatPayeeUser, ePCChannelFishnetOptions, continuation);
    }

    public final JmXmcSi zPJpxWz(Context context, AAnYcst aAnYcst, DeepLinkData deepLinkData) {
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        if (mDeepLinkUri == null) {
            return new JmXmcSi.MY3jR("Invalid deeplink");
        }
        String queryParameter = mDeepLinkUri.getQueryParameter("messageID");
        String queryParameter2 = mDeepLinkUri.getQueryParameter(p524r4.HicDZW.KEY_CHANNEL_URL);
        String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(mDeepLinkUri.getQueryParameter("source"));
        if (strGA0EO == null) {
            strGA0EO = "Deeplink";
        }
        if (queryParameter == null || StringsKt.isBlank(queryParameter) || queryParameter2 == null || StringsKt.isBlank(queryParameter2)) {
            m7KrVcu(this, context, aAnYcst, false, false, 12, null);
        } else {
            aAnYcst.egsKh(context, queryParameter, queryParameter2, strGA0EO);
        }
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final void zlPyDfl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BroadcastReceiver broadcastReceiver = eLbhX59K;
        if (broadcastReceiver != null) {
            aedbszp.MY3jR.aXYSYCVY(context).osx7Pl0E(broadcastReceiver);
        }
    }
}
