package com.paytm.android.chat.usecase.channel;

import com.paytm.android.chat.data.models.users.payments.MobileNumberChatPayeeUser;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.CustomerChatPayeeUser;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class CWlPQz9u implements YcaGN {
    public final com.paytm.android.chat.data.repository.RFQ3AA8 aXYSYCVY;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR eLbhX59K;
    public final com.paytm.android.chat.managers.connectivity.HicDZW eszJ2B0a;
    public final kotlinx.coroutines.UjGBKKw ivfTYNl;
    public final com.paytm.android.chat.usecase.messaging.MY3jR zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final int dUI84 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objRJCQt16 = CWlPQz9u.this.rJCQt16(null, null, this);
            return objRJCQt16 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRJCQt16 : Result.m428boximpl(objRJCQt16);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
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
            Object objZPJpxWz = CWlPQz9u.this.zPJpxWz(null, null, this);
            return objZPJpxWz == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZPJpxWz : Result.m428boximpl(objZPJpxWz);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class GU39Hcg extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objRtsRj = CWlPQz9u.this.rtsRj(null, null, this);
            return objRtsRj == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRtsRj : Result.m428boximpl(objRtsRj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ ChatPayeeUser $chatPayeeUser;
        final /* synthetic */ String $source;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(ChatPayeeUser chatPayeeUser, String str, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$chatPayeeUser = chatPayeeUser;
            this.$source = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CWlPQz9u.this.new HicDZW(this.$chatPayeeUser, this.$source, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objZPJpxWz;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                T2.MY3jR.eszJ2B0a.jdF33N("ByChatPayeeUser");
                CWlPQz9u cWlPQz9u = CWlPQz9u.this;
                ChatPayeeUser chatPayeeUser = this.$chatPayeeUser;
                String str = this.$source;
                this.label = 1;
                objZPJpxWz = cWlPQz9u.zPJpxWz(chatPayeeUser, str, this);
                if (objZPJpxWz == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objZPJpxWz = ((Result) obj).getValue();
            }
            return Result.m428boximpl(objZPJpxWz);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Result<MPCChatChannel>> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class JQAVH extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objJAM6dcNA = CWlPQz9u.this.jAM6dcNA(null, null, null, this);
            return objJAM6dcNA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJAM6dcNA : Result.m428boximpl(objJAM6dcNA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objIvfTYNl = CWlPQz9u.this.ivfTYNl(null, null, this);
            return objIvfTYNl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIvfTYNl : Result.m428boximpl(objIvfTYNl);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ String $phoneName;
        final /* synthetic */ String $phoneNumber;
        final /* synthetic */ String $source;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(String str, String str2, String str3, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$phoneNumber = str;
            this.$phoneName = str2;
            this.$source = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CWlPQz9u.this.new Lx1jI(this.$phoneNumber, this.$phoneName, this.$source, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objZPJpxWz;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                T2.MY3jR.eszJ2B0a.jdF33N("ByPhoneNumber");
                CWlPQz9u cWlPQz9u = CWlPQz9u.this;
                String str = this.$phoneNumber;
                String str2 = this.$phoneName;
                MobileNumberChatPayeeUser mobileNumberChatPayeeUser = new MobileNumberChatPayeeUser(str, str2, str2, null);
                String str3 = this.$source;
                this.label = 1;
                objZPJpxWz = cWlPQz9u.zPJpxWz(mobileNumberChatPayeeUser, str3, this);
                if (objZPJpxWz == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objZPJpxWz = ((Result) obj).getValue();
            }
            return Result.m428boximpl(objZPJpxWz);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Result<MPCChatChannel>> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ ChatPayeeUser $chatPayeeUser;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ CWlPQz9u this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(ChatPayeeUser chatPayeeUser, CWlPQz9u cWlPQz9u, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$chatPayeeUser = chatPayeeUser;
            this.this$0 = cWlPQz9u;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(this.$chatPayeeUser, this.this$0, continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CustomerChatPayeeUser customerChatPayeeUser;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                Objects.toString(this.$chatPayeeUser);
                if (this.$chatPayeeUser instanceof MobileNumberChatPayeeUser) {
                    Result.Companion companion = Result.INSTANCE;
                    return Result.m428boximpl(Result.m429constructorimpl(ResultKt.createFailure(new Exception("Cannot Resolve Local Channel by Mobile Number"))));
                }
                T2.MY3jR.eszJ2B0a.wtGiK9b("ByChatPayeeUser");
                CustomerChatPayeeUser customerChatPayeeUserRjljd6i = this.this$0.rjljd6i();
                com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.this$0.aXYSYCVY;
                ChatPayeeUser chatPayeeUser = this.$chatPayeeUser;
                this.L$0 = qLaNltKD;
                this.L$1 = customerChatPayeeUserRjljd6i;
                this.label = 1;
                obj = rfq3aa8.egsKh(customerChatPayeeUserRjljd6i, chatPayeeUser, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                customerChatPayeeUser = customerChatPayeeUserRjljd6i;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                customerChatPayeeUser = (CustomerChatPayeeUser) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            p672w2.U080F u080f = (p672w2.U080F) obj;
            if (u080f != null) {
                u080f.myMyVU();
                Result.Companion companion2 = Result.INSTANCE;
                return Result.m428boximpl(Result.m429constructorimpl(com.paytm.android.chat.data.models.channels.converter.AAnYcst.osx7Pl0E(u080f, false, false, this.this$0.zDWsfFRp.eLbhX59K())));
            }
            ChatPayeeUser chatPayeeUser2 = this.$chatPayeeUser;
            Objects.toString(customerChatPayeeUser);
            Objects.toString(chatPayeeUser2);
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m428boximpl(Result.m429constructorimpl(ResultKt.createFailure(new Exception("Channel not found in local DB"))));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Result<MPCChatChannel>> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $channelUrl;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ CWlPQz9u this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, CWlPQz9u cWlPQz9u, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$channelUrl = str;
            this.this$0 = cWlPQz9u;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$channelUrl, this.this$0, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                T2.MY3jR.eszJ2B0a.wtGiK9b("ByChannelUrl");
                com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.this$0.aXYSYCVY;
                String str = this.$channelUrl;
                this.L$0 = qLaNltKD;
                this.label = 1;
                obj = rfq3aa8.r5PETn(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            p672w2.U080F u080f = (p672w2.U080F) obj;
            if (u080f == null) {
                Result.Companion companion = Result.INSTANCE;
                return Result.m428boximpl(Result.m429constructorimpl(ResultKt.createFailure(new Exception("Channel not found in local DB"))));
            }
            u080f.myMyVU();
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m428boximpl(Result.m429constructorimpl(com.paytm.android.chat.data.models.channels.converter.AAnYcst.osx7Pl0E(u080f, false, false, this.this$0.zDWsfFRp.eLbhX59K())));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Result<MPCChatChannel>> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ ChatPayeeUser $chatPayeeUser;
        final /* synthetic */ String $source;
        Object L$0;
        int label;
        final /* synthetic */ CWlPQz9u this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(ChatPayeeUser chatPayeeUser, CWlPQz9u cWlPQz9u, String str, Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
            this.$chatPayeeUser = chatPayeeUser;
            this.this$0 = cWlPQz9u;
            this.$source = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new VVpVRy(this.$chatPayeeUser, this.this$0, this.$source, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:33:0x00be A[Catch: all -> 0x0030, PHI: r0
  0x00be: PHI (r0v31 java.lang.Object) = (r0v22 java.lang.Object), (r0v52 java.lang.Object) binds: [B:31:0x00bb, B:13:0x002d] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0030, blocks: (B:12:0x002a, B:33:0x00be, B:30:0x009c), top: B:54:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:36:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:39:0x00d9 A[PHI: r0
  0x00d9: PHI (r0v40 java.lang.Object) = (r0v39 java.lang.Object), (r0v53 java.lang.Object) binds: [B:37:0x00d6, B:11:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:41:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:50:0x0131  */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x007c, code lost:
        
            if (r0 == r9) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0113, code lost:
        
            if (r1.pIeOLUO0(r3, r14) == r9) goto L47;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 374
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.usecase.channel.CWlPQz9u.VVpVRy.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Result<MPCChatChannel>> continuation) {
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $channelUrl;
        int label;
        final /* synthetic */ CWlPQz9u this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(String str, CWlPQz9u cWlPQz9u, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$channelUrl = str;
            this.this$0 = cWlPQz9u;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(this.$channelUrl, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.this$0.aXYSYCVY;
                    String str = this.$channelUrl;
                    this.label = 1;
                    obj = rfq3aa8.ivfTYNl(str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                p672w2.U080F u080f = (p672w2.U080F) obj;
                if (u080f == null) {
                    Result.Companion companion = Result.INSTANCE;
                    return Result.m428boximpl(Result.m429constructorimpl(ResultKt.createFailure(new Exception("Channel not found in remote DB"))));
                }
                u080f.myMyVU();
                Result.Companion companion2 = Result.INSTANCE;
                return Result.m428boximpl(Result.m429constructorimpl(com.paytm.android.chat.data.models.channels.converter.AAnYcst.osx7Pl0E(u080f, false, false, this.this$0.zDWsfFRp.eLbhX59K())));
            } catch (Exception unused) {
                Result.Companion companion3 = Result.INSTANCE;
                return Result.m428boximpl(Result.m429constructorimpl(ResultKt.createFailure(new Exception("Channel not found in remote DB"))));
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Result<MPCChatChannel>> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class XbU7b extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objMTWLV = CWlPQz9u.this.mTWLV(null, null, this);
            return objMTWLV == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMTWLV : Result.m428boximpl(objMTWLV);
        }
    }

    public CWlPQz9u(com.paytm.android.chat.managers.connectivity.HicDZW nexusManager, com.paytm.android.chat.data.repository.RFQ3AA8 repository, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefs, com.paytm.android.chat.usecase.messaging.MY3jR daakRolloutUseCase, kotlinx.coroutines.UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(nexusManager, "nexusManager");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        Intrinsics.checkNotNullParameter(daakRolloutUseCase, "daakRolloutUseCase");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = nexusManager;
        this.aXYSYCVY = repository;
        this.eLbhX59K = sharedPrefs;
        this.zDWsfFRp = daakRolloutUseCase;
        this.ivfTYNl = ioDispatcher;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.chat.usecase.channel.YcaGN
    public Object ivfTYNl(ChatPayeeUser chatPayeeUser, String str, Continuation continuation) {
        LNd998w lNd998w;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object objDUI84 = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            kotlinx.coroutines.UjGBKKw ujGBKKw = this.ivfTYNl;
            N1vNRFSd n1vNRFSd = new N1vNRFSd(chatPayeeUser, this, null);
            lNd998w.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, n1vNRFSd, lNd998w);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        Result result = (Result) objDUI84;
        T2.MY3jR.eszJ2B0a.cn2fu(Result.m436isSuccessimpl(result.getValue()));
        return result.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.chat.usecase.channel.YcaGN
    public Object jAM6dcNA(String str, String str2, String str3, Continuation continuation) {
        JQAVH jqavh;
        if (continuation instanceof JQAVH) {
            jqavh = (JQAVH) continuation;
            int i10 = jqavh.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jqavh.label = i10 - Integer.MIN_VALUE;
            } else {
                jqavh = new JQAVH(continuation);
            }
        } else {
            jqavh = new JQAVH(continuation);
        }
        Object objDUI84 = jqavh.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = jqavh.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            kotlinx.coroutines.UjGBKKw ujGBKKw = this.ivfTYNl;
            Lx1jI lx1jI = new Lx1jI(str, str2, str3, null);
            jqavh.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, lx1jI, jqavh);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        Result result = (Result) objDUI84;
        T2.MY3jR.eszJ2B0a.qCP0O(Result.m436isSuccessimpl(result.getValue()));
        return result.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.chat.usecase.channel.YcaGN
    public Object mTWLV(String str, String str2, Continuation continuation) {
        XbU7b xbU7b;
        if (continuation instanceof XbU7b) {
            xbU7b = (XbU7b) continuation;
            int i10 = xbU7b.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xbU7b.label = i10 - Integer.MIN_VALUE;
            } else {
                xbU7b = new XbU7b(continuation);
            }
        } else {
            xbU7b = new XbU7b(continuation);
        }
        Object objDUI84 = xbU7b.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = xbU7b.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            kotlinx.coroutines.UjGBKKw ujGBKKw = this.ivfTYNl;
            W7Cnq5 w7Cnq5 = new W7Cnq5(str, this, null);
            xbU7b.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, w7Cnq5, xbU7b);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        Result result = (Result) objDUI84;
        T2.MY3jR.eszJ2B0a.qCP0O(Result.m436isSuccessimpl(result.getValue()));
        return result.getValue();
    }

    public final Object qLLw0g(V2.AAnYcst aAnYcst, ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, Continuation continuation) throws Exception {
        V2.AAnYcst.C0207AAnYcst c0207AAnYcstEszJ2B0a = aAnYcst.eszJ2B0a();
        if (c0207AAnYcstEszJ2B0a != null) {
            return this.aXYSYCVY.cSo0B(chatPayeeUser2, chatPayeeUser, c0207AAnYcstEszJ2B0a.zDWsfFRp(), c0207AAnYcstEszJ2B0a.eLbhX59K(), Boxing.boxBoolean(false), continuation);
        }
        throw new Exception("Failed to get channel details");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.chat.usecase.channel.YcaGN
    public Object rJCQt16(String str, String str2, Continuation continuation) {
        AAnYcst aAnYcst;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object objDUI84 = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            kotlinx.coroutines.UjGBKKw ujGBKKw = this.ivfTYNl;
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(str, this, null);
            aAnYcst.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, rfq3aa8, aAnYcst);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        Result result = (Result) objDUI84;
        T2.MY3jR.eszJ2B0a.cn2fu(Result.m436isSuccessimpl(result.getValue()));
        return result.getValue();
    }

    public final CustomerChatPayeeUser rjljd6i() {
        return new CustomerChatPayeeUser(this.eLbhX59K.eImdmIyv(), this.eLbhX59K.sMxPLer(), this.eLbhX59K.getMobileNumber(), null, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.chat.usecase.channel.YcaGN
    public Object rtsRj(ChatPayeeUser chatPayeeUser, String str, Continuation continuation) {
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
        Object objDUI84 = gU39Hcg.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gU39Hcg.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            kotlinx.coroutines.UjGBKKw ujGBKKw = this.ivfTYNl;
            HicDZW hicDZW = new HicDZW(chatPayeeUser, str, null);
            gU39Hcg.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, hicDZW, gU39Hcg);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        Result result = (Result) objDUI84;
        T2.MY3jR.eszJ2B0a.qCP0O(Result.m436isSuccessimpl(result.getValue()));
        return result.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zPJpxWz(ChatPayeeUser chatPayeeUser, String str, Continuation continuation) {
        Bv3FS bv3FS;
        if (continuation instanceof Bv3FS) {
            bv3FS = (Bv3FS) continuation;
            int i10 = bv3FS.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bv3FS.label = i10 - Integer.MIN_VALUE;
            } else {
                bv3FS = new Bv3FS(continuation);
            }
        } else {
            bv3FS = new Bv3FS(continuation);
        }
        Object objDUI84 = bv3FS.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = bv3FS.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            kotlinx.coroutines.UjGBKKw ujGBKKw = this.ivfTYNl;
            VVpVRy vVpVRy = new VVpVRy(chatPayeeUser, this, str, null);
            bv3FS.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, vVpVRy, bv3FS);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        return ((Result) objDUI84).getValue();
    }
}
