package com.paytm.android.chat.managers.channel;

import com.paytm.android.chat.bean.RegistrationStatus;
import com.paytm.android.chat.data.models.users.payments.MobileNumberChatPayeeUser;
import com.paytm.android.chat.viewmodels.VPCChat;
import java.util.HashMap;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;
import net.one97.paytm.common.entity.chat.moneytransfer.CustomerChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.MTPaymentTransactionMode;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public final com.paytm.android.chat.data.repository.RFQ3AA8 aXYSYCVY;
    public final UjGBKKw dUI84;
    public final N1vNRFSd eLbhX59K;
    public final com.paytm.android.chat.managers.connectivity.HicDZW eszJ2B0a;
    public final String ivfTYNl;
    public boolean oZ7qYn;
    public final Boolean osx7Pl0E;
    public final QLaNltKD rjljd6i;
    public final com.paytm.android.chat.AAnYcst zDWsfFRp;
    public static final AAnYcst zPJpxWz = new AAnYcst(null);
    public static final int qLLw0g = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public Bv3FS(Continuation<? super Bv3FS> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.jAM6dcNA(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.uTIfLNK0(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public Gyx10a(Continuation<? super Gyx10a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.eTQUrp(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.uYRSwDm(null, null, false, null, null, null, null, null, false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.mTWLV(null, null, false, null, null, false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class LNd998w implements IJRDataModel {
        public static final int $stable = 0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends LNd998w {
            public static final int $stable = 0;
            private final String streamSource;
            private final String txnDate;
            private final String txnId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(String txnId, String str, String streamSource) {
                super(null);
                Intrinsics.checkNotNullParameter(txnId, "txnId");
                Intrinsics.checkNotNullParameter(streamSource, "streamSource");
                this.txnId = txnId;
                this.txnDate = str;
                this.streamSource = streamSource;
            }

            public static /* synthetic */ AAnYcst copy$default(AAnYcst aAnYcst, String str, String str2, String str3, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = aAnYcst.txnId;
                }
                if ((i10 & 2) != 0) {
                    str2 = aAnYcst.txnDate;
                }
                if ((i10 & 4) != 0) {
                    str3 = aAnYcst.streamSource;
                }
                return aAnYcst.copy(str, str2, str3);
            }

            public final String component1() {
                return this.txnId;
            }

            public final String component2() {
                return this.txnDate;
            }

            public final String component3() {
                return this.streamSource;
            }

            public final AAnYcst copy(String txnId, String str, String streamSource) {
                Intrinsics.checkNotNullParameter(txnId, "txnId");
                Intrinsics.checkNotNullParameter(streamSource, "streamSource");
                return new AAnYcst(txnId, str, streamSource);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AAnYcst)) {
                    return false;
                }
                AAnYcst aAnYcst = (AAnYcst) obj;
                return Intrinsics.areEqual(this.txnId, aAnYcst.txnId) && Intrinsics.areEqual(this.txnDate, aAnYcst.txnDate) && Intrinsics.areEqual(this.streamSource, aAnYcst.streamSource);
            }

            public final String getStreamSource() {
                return this.streamSource;
            }

            public final String getTxnDate() {
                return this.txnDate;
            }

            public final String getTxnId() {
                return this.txnId;
            }

            public int hashCode() {
                int iHashCode = this.txnId.hashCode() * 31;
                String str = this.txnDate;
                return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.streamSource.hashCode();
            }

            public String toString() {
                return "PassbookTxnDetails(txnId=" + this.txnId + ", txnDate=" + this.txnDate + ", streamSource=" + this.streamSource + ")";
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.chat.managers.channel.MY3jR$LNd998w$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0966MY3jR extends LNd998w {
            public static final int $stable = 0;

            public C0966MY3jR() {
                super(null);
            }
        }

        public /* synthetic */ LNd998w(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private LNd998w() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.rJCQt16(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final boolean ivfTYNl;
        public final String zDWsfFRp;

        public N1vNRFSd(String sendBirdId, String name, String customerID, String mobileNo, boolean z10) {
            Intrinsics.checkNotNullParameter(sendBirdId, "sendBirdId");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(customerID, "customerID");
            Intrinsics.checkNotNullParameter(mobileNo, "mobileNo");
            this.eszJ2B0a = sendBirdId;
            this.aXYSYCVY = name;
            this.eLbhX59K = customerID;
            this.zDWsfFRp = mobileNo;
            this.ivfTYNl = z10;
        }

        public final String aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final String eLbhX59K() {
            return this.aXYSYCVY;
        }

        public final String eszJ2B0a() {
            return this.eLbhX59K;
        }

        public final boolean zDWsfFRp() {
            return this.ivfTYNl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends AbstractCoroutineContextElement implements QChIE25g {
        public NUIvmoc(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) throws Throwable {
            RuntimeException runtimeException = new RuntimeException("Failed in CPCChannelResolver", th2);
            th2.getMessage();
            Ac.HicDZW.zDWsfFRp(runtimeException);
            if (com.paytm.android.chat.base.Bv3FS.aXYSYCVY()) {
                runtimeException.printStackTrace();
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isFromMt;
        final /* synthetic */ p672w2.U080F $mpcChannel;
        final /* synthetic */ ChatPayeeUser $receiver;
        final /* synthetic */ Boolean $shouldShowUnmaskedMobileNo;
        int label;
        final /* synthetic */ MY3jR this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O5Z56VT6(boolean z10, p672w2.U080F u080f, ChatPayeeUser chatPayeeUser, Boolean bool, MY3jR mY3jR, Continuation<? super O5Z56VT6> continuation) {
            super(2, continuation);
            this.$isFromMt = z10;
            this.$mpcChannel = u080f;
            this.$receiver = chatPayeeUser;
            this.$shouldShowUnmaskedMobileNo = bool;
            this.this$0 = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new O5Z56VT6(this.$isFromMt, this.$mpcChannel, this.$receiver, this.$shouldShowUnmaskedMobileNo, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$isFromMt) {
                    G2.VI3TfJlk vI3TfJlkGbFHS2 = this.$mpcChannel.gbFHS2();
                    if (vI3TfJlkGbFHS2 != null) {
                        vI3TfJlkGbFHS2.o2Yc6s8(this.$receiver.getDisplayName());
                    }
                    G2.VI3TfJlk vI3TfJlkGbFHS3 = this.$mpcChannel.gbFHS2();
                    if (vI3TfJlkGbFHS3 != null) {
                        vI3TfJlkGbFHS3.cSo0B(this.$receiver.getDisplayPicture());
                    }
                    G2.VI3TfJlk vI3TfJlkGbFHS4 = this.$mpcChannel.gbFHS2();
                    if (vI3TfJlkGbFHS4 != null) {
                        vI3TfJlkGbFHS4.rD35B(this.$shouldShowUnmaskedMobileNo);
                    }
                }
                com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.this$0.aXYSYCVY;
                p672w2.U080F u080f = this.$mpcChannel;
                this.label = 1;
                if (rfq3aa8.pIeOLUO0(u080f, this) == coroutine_suspended) {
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((O5Z56VT6) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        EXTERNAL,
        INTERNAL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<RFQ3AA8> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public SFMiYa(Continuation<? super SFMiYa> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.sMxPLer(null, null, false, null, null, null, false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        int label;

        public U080F(Continuation<? super U080F> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((Throwable) this.L$0).getLocalizedMessage();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
            U080F u080f = new U080F(continuation);
            u080f.L$0 = th2;
            return u080f.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk implements kotlinx.coroutines.flow.JQAVH {
        public final /* synthetic */ String fdmP9GD;
        public final /* synthetic */ Ref.ObjectRef gmzPK;
        public final /* synthetic */ boolean pz7TsV;
        public final /* synthetic */ ChatPayeeUser vo5p9AUA;
        public final /* synthetic */ String vskcqLTQ;
        public final /* synthetic */ MobileNumberChatPayeeUser xINpNt2d;
        public final /* synthetic */ boolean zYD7SXW6;

        /* JADX INFO: renamed from: com.paytm.android.chat.managers.channel.MY3jR$VI3TfJlk$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0968MY3jR extends ContinuationImpl {
            Object L$0;
            Object L$1;
            int label;
            /* synthetic */ Object result;

            public C0968MY3jR(Continuation<? super C0968MY3jR> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return VI3TfJlk.this.emit(null, this);
            }
        }

        public VI3TfJlk(ChatPayeeUser chatPayeeUser, Ref.ObjectRef objectRef, boolean z10, MobileNumberChatPayeeUser mobileNumberChatPayeeUser, String str, String str2, boolean z11) {
            this.vo5p9AUA = chatPayeeUser;
            this.gmzPK = objectRef;
            this.zYD7SXW6 = z10;
            this.xINpNt2d = mobileNumberChatPayeeUser;
            this.fdmP9GD = str;
            this.vskcqLTQ = str2;
            this.pz7TsV = z11;
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:37:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:39:0x00dd  */
        /* JADX WARN: Code duplicated, block: B:8:0x0014  */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x009b, code lost:
        
            if (r12 == r0) goto L36;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v6, types: [T, com.paytm.android.chat.connectivity.RFQ3AA8$MY3jR] */
        /* JADX WARN: Type inference failed for: r12v7, types: [T, com.paytm.android.chat.connectivity.RFQ3AA8$MY3jR] */
        @Override // kotlinx.coroutines.flow.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(com.paytm.android.chat.SFMiYa r11, kotlin.coroutines.Continuation r12) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 302
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.managers.channel.MY3jR.VI3TfJlk.emit(com.paytm.android.chat.SFMiYa, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public VVpVRy(Continuation<? super VVpVRy> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.bsO5Vo(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class W7Cnq5 {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RFQ3AA8.values().length];
            try {
                iArr[RFQ3AA8.EXTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RFQ3AA8.INTERNAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[ChatUserType.values().length];
            try {
                iArr2[ChatUserType.VPA.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ChatUserType.BANK.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ChatUserType.CUSTOMER.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ChatUserType.MERCHANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ChatUserType.MOBILE_NUMBER.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            aXYSYCVY = iArr2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class XbU7b {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends XbU7b {
            public final ChatPayeeUser aXYSYCVY;
            public final HashMap dUI84;
            public final boolean eLbhX59K;
            public final ChatPayeeUser eszJ2B0a;
            public final String ivfTYNl;
            public final Integer oZ7qYn;
            public final String osx7Pl0E;
            public final String zDWsfFRp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(ChatPayeeUser receiver, ChatPayeeUser chatPayeeUser, boolean z10, String str, String str2, String str3, HashMap map, Integer num) {
                super(null);
                Intrinsics.checkNotNullParameter(receiver, "receiver");
                this.eszJ2B0a = receiver;
                this.aXYSYCVY = chatPayeeUser;
                this.eLbhX59K = z10;
                this.zDWsfFRp = str;
                this.ivfTYNl = str2;
                this.osx7Pl0E = str3;
                this.dUI84 = map;
                this.oZ7qYn = num;
            }

            public final String aXYSYCVY() {
                return this.osx7Pl0E;
            }

            public final String dUI84() {
                return this.ivfTYNl;
            }

            public final ChatPayeeUser eLbhX59K() {
                return this.eszJ2B0a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AAnYcst)) {
                    return false;
                }
                AAnYcst aAnYcst = (AAnYcst) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && this.eLbhX59K == aAnYcst.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, aAnYcst.dUI84) && Intrinsics.areEqual(this.oZ7qYn, aAnYcst.oZ7qYn);
            }

            public final HashMap eszJ2B0a() {
                return this.dUI84;
            }

            public int hashCode() {
                int iHashCode = this.eszJ2B0a.hashCode() * 31;
                ChatPayeeUser chatPayeeUser = this.aXYSYCVY;
                int iHashCode2 = (((iHashCode + (chatPayeeUser == null ? 0 : chatPayeeUser.hashCode())) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31;
                String str = this.zDWsfFRp;
                int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.ivfTYNl;
                int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.osx7Pl0E;
                int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
                HashMap map = this.dUI84;
                int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
                Integer num = this.oZ7qYn;
                return iHashCode6 + (num != null ? num.hashCode() : 0);
            }

            public final ChatPayeeUser ivfTYNl() {
                return this.aXYSYCVY;
            }

            public final boolean oZ7qYn() {
                return this.eLbhX59K;
            }

            public final String osx7Pl0E() {
                return this.zDWsfFRp;
            }

            public String toString() {
                return "ChatUser(receiver=" + this.eszJ2B0a + ", sender=" + this.aXYSYCVY + ", isFromMT=" + this.eLbhX59K + ", source=" + this.zDWsfFRp + ", sourceMethod=" + this.ivfTYNl + ", phoneNumber=" + this.osx7Pl0E + ", extraInfo=" + this.dUI84 + ", repeatCta=" + this.oZ7qYn + ")";
            }

            public final Integer zDWsfFRp() {
                return this.oZ7qYn;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends XbU7b {
            public final String aXYSYCVY;
            public final String eLbhX59K;
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(String sendBirdId, String str, String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(sendBirdId, "sendBirdId");
                this.eszJ2B0a = sendBirdId;
                this.aXYSYCVY = str;
                this.eLbhX59K = str2;
            }

            public final String aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public final String eLbhX59K() {
                return this.eLbhX59K;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof LNd998w)) {
                    return false;
                }
                LNd998w lNd998w = (LNd998w) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                int iHashCode = this.eszJ2B0a.hashCode() * 31;
                String str = this.aXYSYCVY;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.eLbhX59K;
                return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                return "SendBirdId(sendBirdId=" + this.eszJ2B0a + ", source=" + this.aXYSYCVY + ", sourceMethod=" + this.eLbhX59K + ")";
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.chat.managers.channel.MY3jR$XbU7b$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0969MY3jR extends XbU7b {
            public final String eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0969MY3jR(String url) {
                super(null);
                Intrinsics.checkNotNullParameter(url, "url");
                this.eszJ2B0a = url;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0969MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((C0969MY3jR) obj).eszJ2B0a);
            }

            public final String eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "ChannelUrl(url=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends XbU7b {
            public final ChatPayeeUser aXYSYCVY;
            public final RFQ3AA8 eLbhX59K;
            public final ChatPayeeUser eszJ2B0a;
            public final LNd998w zDWsfFRp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(ChatPayeeUser receiver, ChatPayeeUser chatPayeeUser, RFQ3AA8 rfq3aa8, LNd998w lNd998w) {
                super(null);
                Intrinsics.checkNotNullParameter(receiver, "receiver");
                this.eszJ2B0a = receiver;
                this.aXYSYCVY = chatPayeeUser;
                this.eLbhX59K = rfq3aa8;
                this.zDWsfFRp = lNd998w;
            }

            public final LNd998w aXYSYCVY() {
                return this.zDWsfFRp;
            }

            public final ChatPayeeUser eLbhX59K() {
                return this.eszJ2B0a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof RFQ3AA8)) {
                    return false;
                }
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && this.eLbhX59K == rfq3aa8.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, rfq3aa8.zDWsfFRp);
            }

            public final RFQ3AA8 eszJ2B0a() {
                return this.eLbhX59K;
            }

            public int hashCode() {
                int iHashCode = this.eszJ2B0a.hashCode() * 31;
                ChatPayeeUser chatPayeeUser = this.aXYSYCVY;
                int iHashCode2 = (iHashCode + (chatPayeeUser == null ? 0 : chatPayeeUser.hashCode())) * 31;
                RFQ3AA8 rfq3aa8 = this.eLbhX59K;
                int iHashCode3 = (iHashCode2 + (rfq3aa8 == null ? 0 : rfq3aa8.hashCode())) * 31;
                LNd998w lNd998w = this.zDWsfFRp;
                return iHashCode3 + (lNd998w != null ? lNd998w.hashCode() : 0);
            }

            public String toString() {
                return "DeepLink(receiver=" + this.eszJ2B0a + ", sender=" + this.aXYSYCVY + ", deepLinkType=" + this.eLbhX59K + ", fallbackNavigation=" + this.zDWsfFRp + ")";
            }

            public final ChatPayeeUser zDWsfFRp() {
                return this.aXYSYCVY;
            }
        }

        public /* synthetic */ XbU7b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public XbU7b() {
        }
    }

    public MY3jR(com.paytm.android.chat.managers.connectivity.HicDZW nexusManager, com.paytm.android.chat.data.repository.RFQ3AA8 repository, N1vNRFSd user, com.paytm.android.chat.AAnYcst chatCommunicator, String str, Boolean bool, UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(nexusManager, "nexusManager");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = nexusManager;
        this.aXYSYCVY = repository;
        this.eLbhX59K = user;
        this.zDWsfFRp = chatCommunicator;
        this.ivfTYNl = str;
        this.osx7Pl0E = bool;
        this.dUI84 = ioDispatcher;
        this.rjljd6i = YcaGN.eszJ2B0a(ioDispatcher.plus(S104V.aXYSYCVY(null, 1, null)).plus(new NUIvmoc(QChIE25g.mK94T)));
    }

    public static /* synthetic */ String n84TFkA9(MY3jR mY3jR, ChatUserType chatUserType, String str, String str2, HashMap map, boolean z10, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        return mY3jR.oyaOvpOs(chatUserType, str, str2, map, z10);
    }

    public static /* synthetic */ Object yxejkub(MY3jR mY3jR, ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, boolean z10, String str, String str2, String str3, HashMap map, Integer num, boolean z11, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            chatPayeeUser2 = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        if ((i10 & 128) != 0) {
            num = null;
        }
        return mY3jR.uYRSwDm(chatPayeeUser, chatPayeeUser2, z10, str, str2, str3, map, num, z11, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object bsO5Vo(String str, Continuation continuation) {
        VVpVRy vVpVRy;
        Object objM429constructorimpl;
        if (continuation instanceof VVpVRy) {
            vVpVRy = (VVpVRy) continuation;
            int i10 = vVpVRy.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                vVpVRy.label = i10 - Integer.MIN_VALUE;
            } else {
                vVpVRy = new VVpVRy(continuation);
            }
        } else {
            vVpVRy = new VVpVRy(continuation);
        }
        Object objRE2D9ww = vVpVRy.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = vVpVRy.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objRE2D9ww);
                Result.Companion companion = Result.INSTANCE;
                com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
                vVpVRy.label = 1;
                objRE2D9ww = rfq3aa8.rE2D9ww(str, vVpVRy);
                if (objRE2D9ww == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objRE2D9ww);
            }
            objM429constructorimpl = Result.m429constructorimpl((com.paytm.android.chat.connectivity.RFQ3AA8) objRE2D9ww);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        com.paytm.android.chat.connectivity.RFQ3AA8 rfq3aa9 = (com.paytm.android.chat.connectivity.RFQ3AA8) objM429constructorimpl;
        if (rfq3aa9 == null) {
            return new com.paytm.android.chat.connectivity.RFQ3AA8.MY3jR(null, 1, null);
        }
        if (rfq3aa9 instanceof com.paytm.android.chat.connectivity.RFQ3AA8.MY3jR) {
            return new com.paytm.android.chat.connectivity.RFQ3AA8.MY3jR(((com.paytm.android.chat.connectivity.RFQ3AA8.MY3jR) rfq3aa9).eszJ2B0a());
        }
        if (!(rfq3aa9 instanceof com.paytm.android.chat.connectivity.RFQ3AA8.AAnYcst)) {
            throw new NoWhenBranchMatchedException();
        }
        return new com.paytm.android.chat.connectivity.RFQ3AA8.AAnYcst(new C0967MY3jR((p672w2.U080F) ((com.paytm.android.chat.connectivity.RFQ3AA8.AAnYcst) rfq3aa9).eszJ2B0a(), this.oZ7qYn, null, 4, null));
    }

    public final String c1pvtY(Integer num) {
        if (num != null && num.intValue() == 7) {
            return "0";
        }
        if (num != null && num.intValue() == 8) {
            return "1";
        }
        if (num != null && num.intValue() == 9) {
            return "2";
        }
        return null;
    }

    public final ChatPayeeUser eImdmIyv(ChatPayeeUser chatPayeeUser) {
        return chatPayeeUser == null ? new CustomerChatPayeeUser(this.eLbhX59K.eszJ2B0a(), this.eLbhX59K.eLbhX59K(), this.eLbhX59K.aXYSYCVY(), null, null) : chatPayeeUser;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eTQUrp(String str, Continuation continuation) {
        Gyx10a gyx10a;
        if (continuation instanceof Gyx10a) {
            gyx10a = (Gyx10a) continuation;
            int i10 = gyx10a.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gyx10a.label = i10 - Integer.MIN_VALUE;
            } else {
                gyx10a = new Gyx10a(continuation);
            }
        } else {
            gyx10a = new Gyx10a(continuation);
        }
        Object objBsO5Vo = gyx10a.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gyx10a.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objBsO5Vo);
            gyx10a.label = 1;
            objBsO5Vo = bsO5Vo(str, gyx10a);
            if (objBsO5Vo == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objBsO5Vo);
        }
        com.paytm.android.chat.connectivity.RFQ3AA8 rfq3aa8 = (com.paytm.android.chat.connectivity.RFQ3AA8) objBsO5Vo;
        Objects.toString(rfq3aa8);
        return rfq3aa8;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
    
        if (r15 == r0) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object jAM6dcNA(java.lang.String r12, java.lang.String r13, java.lang.String r14, kotlin.coroutines.Continuation r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof com.paytm.android.chat.managers.channel.MY3jR.Bv3FS
            if (r0 == 0) goto L14
            r0 = r15
            com.paytm.android.chat.managers.channel.MY3jR$Bv3FS r0 = (com.paytm.android.chat.managers.channel.MY3jR.Bv3FS) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            com.paytm.android.chat.managers.channel.MY3jR$Bv3FS r0 = new com.paytm.android.chat.managers.channel.MY3jR$Bv3FS
            r0.<init>(r15)
            goto L12
        L1a:
            java.lang.Object r15 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            java.lang.String r8 = "Failure..."
            r9 = 3
            r10 = 2
            r2 = 1
            if (r1 == 0) goto L47
            if (r1 == r2) goto L43
            if (r1 == r10) goto L3f
            if (r1 != r9) goto L37
            kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Exception -> L33
            goto L91
        L33:
            r0 = move-exception
            r12 = r0
            goto L9f
        L37:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3f:
            kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Exception -> L33
            goto L82
        L43:
            kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Exception -> L33
            goto L64
        L47:
            kotlin.ResultKt.throwOnFailure(r15)
            com.paytm.android.chat.managers.connectivity.HicDZW r15 = r11.eszJ2B0a
            boolean r15 = r15.eszJ2B0a()
            if (r15 == 0) goto La8
            com.paytm.android.chat.data.repository.RFQ3AA8 r1 = r11.aXYSYCVY     // Catch: java.lang.Exception -> L33
            com.paytm.network.CJRCommonNetworkCall$UserFacing r3 = com.paytm.network.CJRCommonNetworkCall.UserFacing.USER_FACING     // Catch: java.lang.Exception -> L33
            java.lang.String r4 = "ChatSingleChat"
            r7.label = r2     // Catch: java.lang.Exception -> L33
            r2 = r12
            r5 = r13
            r6 = r14
            java.lang.Object r15 = r1.aB0u11(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L33
            if (r15 != r0) goto L64
            goto L90
        L64:
            V2.AAnYcst r15 = (V2.AAnYcst) r15     // Catch: java.lang.Exception -> L33
            boolean r12 = r15 instanceof V2.AAnYcst.C0207AAnYcst     // Catch: java.lang.Exception -> L33
            if (r12 == 0) goto L94
            r12 = r15
            V2.AAnYcst$AAnYcst r12 = (V2.AAnYcst.C0207AAnYcst) r12     // Catch: java.lang.Exception -> L33
            java.util.Map r12 = r12.zDWsfFRp()     // Catch: java.lang.Exception -> L33
            com.paytm.android.chat.data.repository.RFQ3AA8 r13 = r11.aXYSYCVY     // Catch: java.lang.Exception -> L33
            V2.AAnYcst$AAnYcst r15 = (V2.AAnYcst.C0207AAnYcst) r15     // Catch: java.lang.Exception -> L33
            w2.U080F r14 = r15.eLbhX59K()     // Catch: java.lang.Exception -> L33
            r7.label = r10     // Catch: java.lang.Exception -> L33
            java.lang.Object r15 = r13.rrOpSI(r12, r14, r7)     // Catch: java.lang.Exception -> L33
            if (r15 != r0) goto L82
            goto L90
        L82:
            w2.U080F r15 = (p672w2.U080F) r15     // Catch: java.lang.Exception -> L33
            java.lang.String r12 = r15.myMyVU()     // Catch: java.lang.Exception -> L33
            r7.label = r9     // Catch: java.lang.Exception -> L33
            java.lang.Object r15 = r11.bsO5Vo(r12, r7)     // Catch: java.lang.Exception -> L33
            if (r15 != r0) goto L91
        L90:
            return r0
        L91:
            com.paytm.android.chat.connectivity.RFQ3AA8 r15 = (com.paytm.android.chat.connectivity.RFQ3AA8) r15     // Catch: java.lang.Exception -> L33
            goto La7
        L94:
            com.paytm.android.chat.connectivity.RFQ3AA8$MY3jR r15 = new com.paytm.android.chat.connectivity.RFQ3AA8$MY3jR     // Catch: java.lang.Exception -> L33
            java.lang.Exception r12 = new java.lang.Exception     // Catch: java.lang.Exception -> L33
            r12.<init>(r8)     // Catch: java.lang.Exception -> L33
            r15.<init>(r12)     // Catch: java.lang.Exception -> L33
            goto La7
        L9f:
            r12.getLocalizedMessage()
            com.paytm.android.chat.connectivity.RFQ3AA8$MY3jR r15 = new com.paytm.android.chat.connectivity.RFQ3AA8$MY3jR
            r15.<init>(r12)
        La7:
            return r15
        La8:
            com.paytm.android.chat.connectivity.RFQ3AA8$MY3jR r12 = new com.paytm.android.chat.connectivity.RFQ3AA8$MY3jR
            java.lang.Exception r13 = new java.lang.Exception
            r13.<init>(r8)
            r12.<init>(r13)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.managers.channel.MY3jR.jAM6dcNA(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object mK94T(XbU7b xbU7b, Continuation continuation) {
        if (xbU7b instanceof XbU7b.C0969MY3jR) {
            XbU7b.C0969MY3jR c0969MY3jR = (XbU7b.C0969MY3jR) xbU7b;
            c0969MY3jR.eszJ2B0a();
            return eTQUrp(c0969MY3jR.eszJ2B0a(), continuation);
        }
        if (xbU7b instanceof XbU7b.AAnYcst) {
            XbU7b.AAnYcst aAnYcst = (XbU7b.AAnYcst) xbU7b;
            Objects.toString(aAnYcst.eLbhX59K());
            ChatPayeeUser chatPayeeUserIvfTYNl = aAnYcst.ivfTYNl();
            return uYRSwDm(aAnYcst.eLbhX59K(), chatPayeeUserIvfTYNl, aAnYcst.oZ7qYn(), aAnYcst.osx7Pl0E(), aAnYcst.dUI84(), aAnYcst.aXYSYCVY(), aAnYcst.eszJ2B0a(), aAnYcst.zDWsfFRp(), false, continuation);
        }
        if (xbU7b instanceof XbU7b.LNd998w) {
            XbU7b.LNd998w lNd998w = (XbU7b.LNd998w) xbU7b;
            lNd998w.eszJ2B0a();
            return jAM6dcNA(lNd998w.eszJ2B0a(), lNd998w.aXYSYCVY(), lNd998w.eLbhX59K(), continuation);
        }
        if (!(xbU7b instanceof XbU7b.RFQ3AA8)) {
            throw new NoWhenBranchMatchedException();
        }
        XbU7b.RFQ3AA8 rfq3aa8 = (XbU7b.RFQ3AA8) xbU7b;
        RFQ3AA8 rfq3aa8EszJ2B0a = rfq3aa8.eszJ2B0a();
        LNd998w lNd998wAXYSYCVY = rfq3aa8.aXYSYCVY();
        Objects.toString(rfq3aa8EszJ2B0a);
        Objects.toString(lNd998wAXYSYCVY);
        return rJCQt16(rfq3aa8.zDWsfFRp(), rfq3aa8.eLbhX59K(), rfq3aa8.eszJ2B0a(), rfq3aa8.aXYSYCVY(), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00df  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00f9, code lost:
    
        if (r3 == r4) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mTWLV(net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser r17, net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser r18, boolean r19, java.lang.String r20, java.lang.String r21, boolean r22, kotlin.coroutines.Continuation r23) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.managers.channel.MY3jR.mTWLV(net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser, net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser, boolean, java.lang.String, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object nyeBEo(V2.AAnYcst aAnYcst, ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, Continuation continuation) throws Exception {
        V2.AAnYcst.C0207AAnYcst c0207AAnYcstEszJ2B0a = aAnYcst.eszJ2B0a();
        if (c0207AAnYcstEszJ2B0a == null) {
            throw new Exception("Failed to get channel details");
        }
        this.oZ7qYn = c0207AAnYcstEszJ2B0a.ivfTYNl();
        return this.aXYSYCVY.cSo0B(chatPayeeUser2, chatPayeeUser, c0207AAnYcstEszJ2B0a.zDWsfFRp(), c0207AAnYcstEszJ2B0a.eLbhX59K(), this.osx7Pl0E, continuation);
    }

    public final String oyaOvpOs(ChatUserType chatUserType, String str, String str2, HashMap map, boolean z10) {
        MTPaymentTransactionMode vpa;
        Objects.toString(chatUserType);
        int i10 = W7Cnq5.aXYSYCVY[chatUserType.ordinal()];
        if (i10 == 1) {
            vpa = new MTPaymentTransactionMode.VPA(str, z10, str2);
        } else if (i10 == 2) {
            vpa = new MTPaymentTransactionMode.BankAccountWithAccRefId(str, str2);
        } else if (i10 == 3) {
            vpa = new MTPaymentTransactionMode.CustomerID(str, str2);
        } else if (i10 == 4) {
            vpa = new MTPaymentTransactionMode.Merchant(str);
        } else {
            if (i10 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            vpa = new MTPaymentTransactionMode.MobileNumber(str, str2);
        }
        return this.zDWsfFRp.jdF33N(this.rjljd6i, vpa, map, z10);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008f, code lost:
    
        if (r1 == r13) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object rJCQt16(net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser r15, net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser r16, com.paytm.android.chat.managers.channel.MY3jR.RFQ3AA8 r17, com.paytm.android.chat.managers.channel.MY3jR.LNd998w r18, kotlin.coroutines.Continuation r19) {
        /*
            r14 = this;
            r1 = r19
            boolean r2 = r1 instanceof com.paytm.android.chat.managers.channel.MY3jR.Lx1jI
            if (r2 == 0) goto L16
            r2 = r1
            com.paytm.android.chat.managers.channel.MY3jR$Lx1jI r2 = (com.paytm.android.chat.managers.channel.MY3jR.Lx1jI) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r2.label = r3
        L14:
            r10 = r2
            goto L1c
        L16:
            com.paytm.android.chat.managers.channel.MY3jR$Lx1jI r2 = new com.paytm.android.chat.managers.channel.MY3jR$Lx1jI
            r2.<init>(r1)
            goto L14
        L1c:
            java.lang.Object r1 = r10.result
            java.lang.Object r13 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r10.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            kotlin.ResultKt.throwOnFailure(r1)
            return r1
        L30:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L38:
            java.lang.Object r2 = r10.L$0
            com.paytm.android.chat.managers.channel.MY3jR$LNd998w r2 = (com.paytm.android.chat.managers.channel.MY3jR.LNd998w) r2
            kotlin.ResultKt.throwOnFailure(r1)
            goto L92
        L40:
            kotlin.ResultKt.throwOnFailure(r1)
            if (r17 != 0) goto L48
            com.paytm.android.chat.managers.channel.MY3jR$RFQ3AA8 r1 = com.paytm.android.chat.managers.channel.MY3jR.RFQ3AA8.EXTERNAL
            goto L4a
        L48:
            r1 = r17
        L4a:
            if (r18 != 0) goto L52
            com.paytm.android.chat.managers.channel.MY3jR$LNd998w$MY3jR r2 = new com.paytm.android.chat.managers.channel.MY3jR$LNd998w$MY3jR
            r2.<init>()
            goto L54
        L52:
            r2 = r18
        L54:
            net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser r5 = r14.eImdmIyv(r15)
            int[] r6 = com.paytm.android.chat.managers.channel.MY3jR.W7Cnq5.eszJ2B0a
            int r1 = r1.ordinal()
            r1 = r6[r1]
            if (r1 == r4) goto L82
            if (r1 != r3) goto L7c
            r10.label = r3
            r3 = 0
            r4 = 0
            r2 = r5
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 132(0x84, float:1.85E-43)
            r12 = 0
            r0 = r14
            r1 = r16
            java.lang.Object r1 = yxejkub(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            if (r1 != r13) goto L7b
            goto L91
        L7b:
            return r1
        L7c:
            kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
            r1.<init>()
            throw r1
        L82:
            r1 = r5
            com.paytm.android.chat.data.repository.RFQ3AA8 r3 = r14.aXYSYCVY
            r10.L$0 = r2
            r10.label = r4
            r4 = r16
            java.lang.Object r1 = r3.egsKh(r1, r4, r10)
            if (r1 != r13) goto L92
        L91:
            return r13
        L92:
            r4 = r1
            w2.U080F r4 = (p672w2.U080F) r4
            if (r4 == 0) goto La7
            com.paytm.android.chat.connectivity.RFQ3AA8$AAnYcst r1 = new com.paytm.android.chat.connectivity.RFQ3AA8$AAnYcst
            com.paytm.android.chat.managers.channel.MY3jR$MY3jR r3 = new com.paytm.android.chat.managers.channel.MY3jR$MY3jR
            boolean r5 = r14.oZ7qYn
            r7 = 4
            r8 = 0
            r6 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            r1.<init>(r3)
            return r1
        La7:
            com.paytm.android.chat.connectivity.RFQ3AA8$MY3jR r1 = new com.paytm.android.chat.connectivity.RFQ3AA8$MY3jR
            com.paytm.android.chat.viewmodels.VPCChat$MY3jR r3 = new com.paytm.android.chat.viewmodels.VPCChat$MY3jR
            r3.<init>(r2)
            r1.<init>(r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.managers.channel.MY3jR.rJCQt16(net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser, net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser, com.paytm.android.chat.managers.channel.MY3jR$RFQ3AA8, com.paytm.android.chat.managers.channel.MY3jR$LNd998w, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object rtsRj(ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, Continuation continuation) {
        return this.aXYSYCVY.wtGiK9b(chatPayeeUser, chatPayeeUser2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0163  */
    /* JADX WARN: Code duplicated, block: B:53:0x01af  */
    /* JADX WARN: Code duplicated, block: B:55:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:57:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object sMxPLer(ChatPayeeUser chatPayeeUser, MobileNumberChatPayeeUser mobileNumberChatPayeeUser, boolean z10, String str, String str2, HashMap map, boolean z11, Continuation continuation) throws Exception {
        SFMiYa sFMiYa;
        HashMap map2;
        boolean z12;
        String str3;
        String str4;
        MobileNumberChatPayeeUser mobileNumberChatPayeeUser2;
        ChatPayeeUser chatPayeeUser2;
        boolean z13;
        p672w2.U080F u080f;
        boolean z14;
        MobileNumberChatPayeeUser mobileNumberChatPayeeUser3;
        ChatPayeeUser chatPayeeUser3;
        Ref.ObjectRef objectRef;
        MobileNumberChatPayeeUser mobileNumberChatPayeeUser4;
        com.paytm.android.chat.connectivity.RFQ3AA8 rfq3aa8;
        p672w2.U080F u080f2;
        Object objWtGiK9b;
        MY3jR mY3jR;
        p672w2.U080F u080f3;
        MY3jR mY3jR2 = this;
        if (continuation instanceof SFMiYa) {
            sFMiYa = (SFMiYa) continuation;
            int i10 = sFMiYa.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                sFMiYa.label = i10 - Integer.MIN_VALUE;
            } else {
                sFMiYa = mY3jR2.new SFMiYa(continuation);
            }
        } else {
            sFMiYa = mY3jR2.new SFMiYa(continuation);
        }
        SFMiYa sFMiYa2 = sFMiYa;
        Object objR5PETn = sFMiYa2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = sFMiYa2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objR5PETn);
            if (!mY3jR2.eszJ2B0a.eszJ2B0a()) {
                return new com.paytm.android.chat.connectivity.RFQ3AA8.MY3jR(new VPCChat.N1vNRFSd(chatPayeeUser, mobileNumberChatPayeeUser));
            }
            sFMiYa2.L$0 = chatPayeeUser;
            sFMiYa2.L$1 = mobileNumberChatPayeeUser;
            sFMiYa2.L$2 = str;
            sFMiYa2.L$3 = str2;
            map2 = map;
            sFMiYa2.L$4 = map2;
            sFMiYa2.Z$0 = z10;
            sFMiYa2.Z$1 = z11;
            sFMiYa2.label = 1;
            Object objMTWLV = mY3jR2.mTWLV(chatPayeeUser, mobileNumberChatPayeeUser, z10, str, str2, z11, sFMiYa2);
            if (objMTWLV != coroutine_suspended) {
                z12 = z10;
                str3 = str;
                str4 = str2;
                mobileNumberChatPayeeUser2 = mobileNumberChatPayeeUser;
                objR5PETn = objMTWLV;
                chatPayeeUser2 = chatPayeeUser;
                z13 = z11;
            }
            return coroutine_suspended;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                objectRef = (Ref.ObjectRef) sFMiYa2.L$2;
                mobileNumberChatPayeeUser4 = (MobileNumberChatPayeeUser) sFMiYa2.L$1;
                chatPayeeUser3 = (ChatPayeeUser) sFMiYa2.L$0;
                ResultKt.throwOnFailure(objR5PETn);
                rfq3aa8 = (com.paytm.android.chat.connectivity.RFQ3AA8) objectRef.element;
                if (rfq3aa8 == null) {
                    return new com.paytm.android.chat.connectivity.RFQ3AA8.MY3jR(new VPCChat.N1vNRFSd(chatPayeeUser3, mobileNumberChatPayeeUser4));
                }
                return rfq3aa8;
            }
            if (i11 == 3) {
                z14 = sFMiYa2.Z$0;
                u080f = (p672w2.U080F) sFMiYa2.L$1;
                mobileNumberChatPayeeUser3 = (MobileNumberChatPayeeUser) sFMiYa2.L$0;
                ResultKt.throwOnFailure(objR5PETn);
                sFMiYa2 = sFMiYa2;
                u080f2 = (p672w2.U080F) objR5PETn;
                Boolean bool = mY3jR2.osx7Pl0E;
                sFMiYa2.L$0 = u080f;
                sFMiYa2.L$1 = u080f2;
                sFMiYa2.label = 4;
                objWtGiK9b = mY3jR2.wtGiK9b(z14, u080f, mobileNumberChatPayeeUser3, bool, sFMiYa2);
                mY3jR = mY3jR2;
                if (objWtGiK9b != coroutine_suspended) {
                    u080f3 = u080f2;
                }
                return coroutine_suspended;
            }
            if (i11 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            u080f3 = (p672w2.U080F) sFMiYa2.L$1;
            u080f = (p672w2.U080F) sFMiYa2.L$0;
            ResultKt.throwOnFailure(objR5PETn);
            mY3jR = mY3jR2;
            if (u080f3 != null) {
                return new com.paytm.android.chat.connectivity.RFQ3AA8.AAnYcst(new C0967MY3jR(u080f, mY3jR.oZ7qYn, null, 4, null));
            }
            u080f3.e0iijGfH(u080f, false);
            return new com.paytm.android.chat.connectivity.RFQ3AA8.AAnYcst(new C0967MY3jR(u080f3, mY3jR.oZ7qYn, null, 4, null));
        }
        boolean z15 = sFMiYa2.Z$1;
        boolean z16 = sFMiYa2.Z$0;
        HashMap map3 = (HashMap) sFMiYa2.L$4;
        String str5 = (String) sFMiYa2.L$3;
        str3 = (String) sFMiYa2.L$2;
        MobileNumberChatPayeeUser mobileNumberChatPayeeUser5 = (MobileNumberChatPayeeUser) sFMiYa2.L$1;
        ChatPayeeUser chatPayeeUser4 = (ChatPayeeUser) sFMiYa2.L$0;
        ResultKt.throwOnFailure(objR5PETn);
        z13 = z15;
        str4 = str5;
        mobileNumberChatPayeeUser2 = mobileNumberChatPayeeUser5;
        map2 = map3;
        z12 = z16;
        chatPayeeUser2 = chatPayeeUser4;
        p672w2.U080F u080f4 = (p672w2.U080F) objR5PETn;
        if (u080f4 == null) {
            return new com.paytm.android.chat.connectivity.RFQ3AA8.MY3jR(new VPCChat.N1vNRFSd(chatPayeeUser2, mobileNumberChatPayeeUser2));
        }
        Objects.toString(x2.N1vNRFSd.MY3jR.aXYSYCVY(u080f4.oG3PNj(), null, 1, null));
        if (x2.N1vNRFSd.MY3jR.aXYSYCVY(u080f4.oG3PNj(), null, 1, null) != RegistrationStatus.NOT_ON_PAYTM) {
            com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa9 = mY3jR2.aXYSYCVY;
            String strMyMyVU = u080f4.myMyVU();
            sFMiYa2.L$0 = mobileNumberChatPayeeUser2;
            sFMiYa2.L$1 = u080f4;
            sFMiYa2.L$2 = null;
            sFMiYa2.L$3 = null;
            sFMiYa2.L$4 = null;
            sFMiYa2.Z$0 = z12;
            sFMiYa2.label = 3;
            objR5PETn = rfq3aa9.r5PETn(strMyMyVU, sFMiYa2);
            if (objR5PETn != coroutine_suspended) {
                u080f = u080f4;
                z14 = z12;
                mobileNumberChatPayeeUser3 = mobileNumberChatPayeeUser2;
                u080f2 = (p672w2.U080F) objR5PETn;
                Boolean bool2 = mY3jR2.osx7Pl0E;
                sFMiYa2.L$0 = u080f;
                sFMiYa2.L$1 = u080f2;
                sFMiYa2.label = 4;
                objWtGiK9b = mY3jR2.wtGiK9b(z14, u080f, mobileNumberChatPayeeUser3, bool2, sFMiYa2);
                mY3jR = mY3jR2;
                if (objWtGiK9b != coroutine_suspended) {
                    u080f3 = u080f2;
                    if (u080f3 != null) {
                        return new com.paytm.android.chat.connectivity.RFQ3AA8.AAnYcst(new C0967MY3jR(u080f, mY3jR.oZ7qYn, null, 4, null));
                    }
                    u080f3.e0iijGfH(u080f, false);
                    return new com.paytm.android.chat.connectivity.RFQ3AA8.AAnYcst(new C0967MY3jR(u080f3, mY3jR.oZ7qYn, null, 4, null));
                }
            }
            return coroutine_suspended;
        }
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        String strName = u080f4.gGesuy64() ? null : x2.N1vNRFSd.MY3jR.osx7Pl0E(u080f4.oG3PNj(), null, 1, null).name();
        String strN84TFkA9 = mY3jR2.ivfTYNl;
        if (strN84TFkA9 == null) {
            strN84TFkA9 = n84TFkA9(mY3jR2, mobileNumberChatPayeeUser2.getType(), mobileNumberChatPayeeUser2.getIdentifier(), strName, map2, false, 16, null);
        }
        kotlinx.coroutines.flow.HicDZW hicDZWDUI84 = kotlinx.coroutines.flow.Lx1jI.dUI84(mY3jR2.zDWsfFRp.ajI4U(strN84TFkA9), new U080F(null));
        VI3TfJlk vI3TfJlk = new VI3TfJlk(chatPayeeUser2, objectRef2, z12, mobileNumberChatPayeeUser2, str3, str4, z13);
        mY3jR2 = this;
        sFMiYa2.L$0 = chatPayeeUser2;
        sFMiYa2.L$1 = mobileNumberChatPayeeUser2;
        sFMiYa2.L$2 = objectRef2;
        sFMiYa2.L$3 = null;
        sFMiYa2.L$4 = null;
        sFMiYa2.label = 2;
        if (hicDZWDUI84.collect(vI3TfJlk, sFMiYa2) != coroutine_suspended) {
            chatPayeeUser3 = chatPayeeUser2;
            objectRef = objectRef2;
            mobileNumberChatPayeeUser4 = mobileNumberChatPayeeUser2;
            rfq3aa8 = (com.paytm.android.chat.connectivity.RFQ3AA8) objectRef.element;
            if (rfq3aa8 == null) {
                return new com.paytm.android.chat.connectivity.RFQ3AA8.MY3jR(new VPCChat.N1vNRFSd(chatPayeeUser3, mobileNumberChatPayeeUser4));
            }
            return rfq3aa8;
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object uTIfLNK0(Exception exc, Continuation continuation) throws Exception {
        GU39Hcg gU39Hcg;
        if (continuation instanceof GU39Hcg) {
            gU39Hcg = (GU39Hcg) continuation;
            int i10 = gU39Hcg.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gU39Hcg.label = i10 - Integer.MIN_VALUE;
            } else {
                gU39Hcg = new GU39Hcg(continuation);
            }
        } else {
            gU39Hcg = new GU39Hcg(continuation);
        }
        Object objELbhX59K = gU39Hcg.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gU39Hcg.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objELbhX59K);
            if (!this.eLbhX59K.zDWsfFRp()) {
                com.paytm.android.chat.managers.connectivity.HicDZW hicDZW = this.eszJ2B0a;
                gU39Hcg.L$0 = exc;
                gU39Hcg.label = 1;
                objELbhX59K = hicDZW.eLbhX59K("CPCChannelResolver", gU39Hcg);
                if (objELbhX59K == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        exc = (Exception) gU39Hcg.L$0;
        ResultKt.throwOnFailure(objELbhX59K);
        if (((com.paytm.android.chat.managers.connectivity.W7Cnq5) objELbhX59K) instanceof com.paytm.android.chat.managers.connectivity.W7Cnq5.AAnYcst) {
            throw exc;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:114:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:122:0x0329  */
    /* JADX WARN: Code duplicated, block: B:124:0x032c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0147  */
    /* JADX WARN: Code duplicated, block: B:42:0x014d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0154 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0156  */
    /* JADX WARN: Code duplicated, block: B:47:0x015b  */
    /* JADX WARN: Code duplicated, block: B:49:0x015e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0171  */
    /* JADX WARN: Code duplicated, block: B:56:0x0177  */
    /* JADX WARN: Code duplicated, block: B:60:0x0197  */
    /* JADX WARN: Code duplicated, block: B:67:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:69:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:79:0x0237  */
    /* JADX WARN: Code duplicated, block: B:82:0x0241  */
    /* JADX WARN: Code duplicated, block: B:84:0x0249  */
    /* JADX WARN: Code duplicated, block: B:88:0x0264  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0286  */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x033e, code lost:
    
        if (r2 == r10) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01ca, code lost:
    
        if (r1 == r10) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01ce, code lost:
    
        r4 = r11;
        r11 = r7;
        r7 = r4;
        r4 = r2;
        r5 = r3;
        r3 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0233, code lost:
    
        if (r9.wtGiK9b(false, r2, r12, r1, r14) == r10) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x025c, code lost:
    
        if (r2 == r10) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x02c1, code lost:
    
        if (r2 == r10) goto L126;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object uYRSwDm(net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser r18, net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser r19, boolean r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.util.HashMap r24, java.lang.Integer r25, boolean r26, kotlin.coroutines.Continuation r27) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 890
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.managers.channel.MY3jR.uYRSwDm(net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser, net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser, boolean, java.lang.String, java.lang.String, java.lang.String, java.util.HashMap, java.lang.Integer, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object wtGiK9b(boolean z10, p672w2.U080F u080f, ChatPayeeUser chatPayeeUser, Boolean bool, Continuation continuation) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.rjljd6i, null, null, new O5Z56VT6(z10, u080f, chatPayeeUser, bool, this, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.managers.channel.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0967MY3jR {
        public final boolean aXYSYCVY;
        public final MobileNumberChatPayeeUser eLbhX59K;
        public final p672w2.U080F eszJ2B0a;

        public C0967MY3jR(p672w2.U080F channel, boolean z10, MobileNumberChatPayeeUser mobileNumberChatPayeeUser) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            this.eszJ2B0a = channel;
            this.aXYSYCVY = z10;
            this.eLbhX59K = mobileNumberChatPayeeUser;
        }

        public final MobileNumberChatPayeeUser aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final boolean eLbhX59K() {
            return this.aXYSYCVY;
        }

        public final p672w2.U080F eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ C0967MY3jR(p672w2.U080F u080f, boolean z10, MobileNumberChatPayeeUser mobileNumberChatPayeeUser, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(u080f, z10, (i10 & 4) != 0 ? null : mobileNumberChatPayeeUser);
        }
    }
}
