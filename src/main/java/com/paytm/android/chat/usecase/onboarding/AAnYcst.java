package com.paytm.android.chat.usecase.onboarding;

import G2.VI3TfJlk;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.LksRT6;
import com.paytm.android.chat.bean.UserType;
import com.paytm.android.chat.data.models.sync.base.CPCSyncState;
import com.paytm.android.chat.data.models.users.payments.MobileNumberChatPayeeUser;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.GMtmhHQ;
import com.paytm.android.chat.view.PayButtonView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;
import net.one97.paytm.common.entity.chat.moneytransfer.CustomerChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverUserState;
import net.one97.paytm.common.entity.chat.moneytransfer.SubTitleDetails;
import p217h2.PGzD6265;
import p217h2.ZKBAd;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst implements com.paytm.android.chat.usecase.onboarding.MY3jR {
    public final p126e3.LNd998w aXYSYCVY;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR eLbhX59K;
    public final com.paytm.android.chat.data.MY3jR eszJ2B0a;
    public final UjGBKKw ivfTYNl;
    public final com.paytm.android.chat.AAnYcst zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final int dUI84 = 8;

    /* JADX INFO: renamed from: com.paytm.android.chat.usecase.onboarding.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C1028AAnYcst {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eLbhX59K;
        public static final /* synthetic */ int[] eszJ2B0a;
        public static final /* synthetic */ int[] zDWsfFRp;

        static {
            int[] iArr = new int[UserType.values().length];
            try {
                iArr[UserType.BANK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UserType.VPA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UserType.VPAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[UserType.CUSTOMER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[UserType.MERCHANT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[UserType.STORE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[ChatUserType.values().length];
            try {
                iArr2[ChatUserType.CUSTOMER.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ChatUserType.VPA.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[ChatUserType.BANK.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[ChatUserType.MERCHANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[ChatUserType.MOBILE_NUMBER.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            aXYSYCVY = iArr2;
            int[] iArr3 = new int[CPCSyncState.values().length];
            try {
                iArr3[CPCSyncState.SYNCED.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[CPCSyncState.UNSYNCED.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            eLbhX59K = iArr3;
            int[] iArr4 = new int[ReceiverUserState.values().length];
            try {
                iArr4[ReceiverUserState.DORMANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[ReceiverUserState.INVITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[ReceiverUserState.WALLET.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[ReceiverUserState.USER_NOT_SEEDED_ON_MAPPER.ordinal()] = 4;
            } catch (NoSuchFieldError unused17) {
            }
            zDWsfFRp = iArr4;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        int label;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new GU39Hcg(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return AAnYcst.this.eszJ2B0a.oyaOvpOs();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super ZKBAd> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.aXYSYCVY(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        int label;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new JQAVH(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return AAnYcst.this.eszJ2B0a.oyaOvpOs();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super ZKBAd> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.zDWsfFRp(null, null, null, null, this);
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
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return AAnYcst.this.eszJ2B0a.oyaOvpOs();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super ZKBAd> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.dUI84(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.eLbhX59K(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxInt(AAnYcst.this.eszJ2B0a.dUI84());
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Integer> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AAnYcst(com.paytm.android.chat.data.MY3jR configStore, p126e3.LNd998w utilityUseCase, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefs, com.paytm.android.chat.AAnYcst chatCommunicator, UjGBKKw coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(utilityUseCase, "utilityUseCase");
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.eszJ2B0a = configStore;
        this.aXYSYCVY = utilityUseCase;
        this.eLbhX59K = sharedPrefs;
        this.zDWsfFRp = chatCommunicator;
        this.ivfTYNl = coroutineDispatcher;
    }

    public static final com.paytm.android.chat.usecase.onboarding.RFQ3AA8 oZ7qYn(AAnYcst aAnYcst, String str, U080F u080f, boolean z10, boolean z11, boolean z12) {
        uTIfLNK0(aAnYcst, "user is Bank Type", null, 2, null);
        return new com.paytm.android.chat.usecase.onboarding.RFQ3AA8(str == null ? u080f.aB0u11() : str, u080f.iQPti(), null, null, null, str == null ? u080f.aB0u11() : str, u080f.e13FQ6(), z10, z11, z12, true, null, null, null, false, false, false, false, null, null, null, null, null, false, null, null, 67092480, null);
    }

    public static final com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rjljd6i(AAnYcst aAnYcst, p217h2.MY3jR mY3jR, String str, U080F u080f, ZKBAd zKBAd, String str2, boolean z10, boolean z11, boolean z12, String str3) {
        Pair pair;
        String contactName;
        String strIQPti;
        String contactNumber;
        String str4;
        String str5;
        String str6;
        p643v2.MY3jR mY3jRYdGaB1bU;
        uTIfLNK0(aAnYcst, "user is Customer/Merchant", null, 2, null);
        SubTitleDetails subTitleDetails = mY3jR.getSubTitleDetails();
        if (subTitleDetails instanceof SubTitleDetails.UpiId) {
            SubTitleDetails.UpiId upiId = (SubTitleDetails.UpiId) subTitleDetails;
            pair = new Pair(Bv3FS.zPJpxWz(upiId.getBankingInfo()), upiId.getBankingInfo().getPrimaryBankDetail());
        } else if (subTitleDetails instanceof SubTitleDetails.Vpa) {
            SubTitleDetails.Vpa vpa = (SubTitleDetails.Vpa) subTitleDetails;
            pair = new Pair(Bv3FS.zPJpxWz(vpa.getBankingInfo()), vpa.getBankingInfo().getPrimaryBankDetail());
        } else if (subTitleDetails instanceof SubTitleDetails.Other) {
            SubTitleDetails.Other other = (SubTitleDetails.Other) subTitleDetails;
            pair = new Pair(Bv3FS.zPJpxWz(other.getBankingInfo()), other.getBankingInfo().getPrimaryBankDetail());
        } else {
            pair = new Pair(null, null);
        }
        String str7 = (String) pair.component1();
        String str8 = (String) pair.component2();
        String phoneName = mY3jR.getPhoneName();
        if (phoneName == null) {
            ChatPayeeUser receiver = mY3jR.getReceiver();
            MobileNumberChatPayeeUser mobileNumberChatPayeeUser = receiver instanceof MobileNumberChatPayeeUser ? (MobileNumberChatPayeeUser) receiver : null;
            phoneName = mobileNumberChatPayeeUser != null ? mobileNumberChatPayeeUser.getName() : null;
            if (phoneName == null) {
                phoneName = u080f.aB0u11();
            }
        }
        VI3TfJlk vI3TfJlkZDWsfFRp = x2.N1vNRFSd.MY3jR.zDWsfFRp(u080f.oG3PNj(), null, 1, null);
        if (vI3TfJlkZDWsfFRp == null || (mY3jRYdGaB1bU = vI3TfJlkZDWsfFRp.ydGaB1bU()) == null || (contactName = mY3jRYdGaB1bU.eLbhX59K()) == null) {
            contactName = mY3jR.getSubTitleDetails() instanceof SubTitleDetails.Other ? ((SubTitleDetails.Other) mY3jR.getSubTitleDetails()).getContactName() : null;
        }
        SubTitleDetails subTitleDetails2 = mY3jR.getSubTitleDetails();
        if (subTitleDetails2 instanceof SubTitleDetails.UpiId) {
            strIQPti = AppUtilKt.qLLw0g(((SubTitleDetails.UpiId) subTitleDetails2).getId());
        } else if (subTitleDetails2 instanceof SubTitleDetails.Vpa) {
            strIQPti = ((SubTitleDetails.Vpa) subTitleDetails2).getVpa();
        } else if (subTitleDetails2 instanceof SubTitleDetails.Other) {
            String contactNumber2 = ((SubTitleDetails.Other) subTitleDetails2).getContactNumber();
            if (contactNumber2 == null) {
                contactNumber2 = "";
            }
            strIQPti = AppUtilKt.qLLw0g(contactNumber2);
        } else {
            strIQPti = u080f.iQPti();
        }
        SubTitleDetails subTitleDetails3 = mY3jR.getSubTitleDetails();
        if (subTitleDetails3 instanceof SubTitleDetails.UpiId) {
            contactNumber = ((SubTitleDetails.UpiId) subTitleDetails3).getId();
        } else if (subTitleDetails3 instanceof SubTitleDetails.Vpa) {
            contactNumber = ((SubTitleDetails.Vpa) subTitleDetails3).getVpa();
        } else {
            contactNumber = subTitleDetails3 instanceof SubTitleDetails.Other ? ((SubTitleDetails.Other) subTitleDetails3).getContactNumber() : u080f.iQPti();
        }
        if (contactName == null || StringsKt.isBlank(contactName)) {
            str4 = (mY3jR.getSubTitleDetails() == null || str7 == null || StringsKt.isBlank(str7) ? !Intrinsics.areEqual(phoneName, contactNumber) : !Intrinsics.areEqual(phoneName, str7)) ? phoneName : strIQPti;
        } else {
            str4 = contactName;
        }
        String str9 = (str7 == null || StringsKt.isBlank(str7) ? !Intrinsics.areEqual(phoneName, contactNumber) : !(Intrinsics.areEqual(str7, phoneName) && (contactName == null || StringsKt.isBlank(contactName)))) ? strIQPti : null;
        Boolean verifiedName = zKBAd.getVerifiedName();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(verifiedName, bool)) {
            String strGA0EO = Bv3FS.gA0EO(str7);
            str5 = strGA0EO == null ? str : strGA0EO;
        } else {
            str5 = null;
        }
        if (Intrinsics.areEqual(zKBAd.getLinkedBank(), bool)) {
            str6 = str8 == null ? str2 : str8;
        } else {
            str6 = null;
        }
        return new com.paytm.android.chat.usecase.onboarding.RFQ3AA8(str4, str9, str5, null, str6, u080f.aB0u11(), u080f.e13FQ6(), z10, z11, z12, false, Intrinsics.areEqual(zKBAd.getJoinedOn(), bool) ? str3 : null, null, null, false, false, false, false, null, null, null, null, null, false, null, null, 67092480, null);
    }

    public static /* synthetic */ void uTIfLNK0(AAnYcst aAnYcst, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        aAnYcst.q1ORKN(str, str2);
    }

    public static final com.paytm.android.chat.usecase.onboarding.RFQ3AA8 zPJpxWz(AAnYcst aAnYcst, p217h2.MY3jR mY3jR, String str, U080F u080f, ZKBAd zKBAd, String str2, boolean z10, boolean z11, boolean z12) {
        Pair pair;
        U080F u080f2;
        Triple triple;
        String strIQPti;
        String strAB0u11;
        String str3;
        String str4;
        String strAB0u12;
        uTIfLNK0(aAnYcst, "user is VPA", null, 2, null);
        SubTitleDetails subTitleDetails = mY3jR.getSubTitleDetails();
        if (subTitleDetails instanceof SubTitleDetails.UpiId) {
            SubTitleDetails.UpiId upiId = (SubTitleDetails.UpiId) subTitleDetails;
            String strGA0EO = Bv3FS.gA0EO(upiId.getBankingInfo().getBankVerifiedName());
            if (strGA0EO == null) {
                strGA0EO = str;
            }
            pair = new Pair(strGA0EO, upiId.getBankingInfo().getPrimaryBankDetail());
        } else if (subTitleDetails instanceof SubTitleDetails.Vpa) {
            SubTitleDetails.Vpa vpa = (SubTitleDetails.Vpa) subTitleDetails;
            String strGA0EO2 = Bv3FS.gA0EO(vpa.getBankingInfo().getBankVerifiedName());
            if (strGA0EO2 == null) {
                strGA0EO2 = str;
            }
            pair = new Pair(strGA0EO2, vpa.getBankingInfo().getPrimaryBankDetail());
        } else if (subTitleDetails instanceof SubTitleDetails.Other) {
            SubTitleDetails.Other other = (SubTitleDetails.Other) subTitleDetails;
            String strGA0EO3 = Bv3FS.gA0EO(other.getBankingInfo().getBankVerifiedName());
            if (strGA0EO3 == null) {
                strGA0EO3 = str;
            }
            pair = new Pair(strGA0EO3, other.getBankingInfo().getPrimaryBankDetail());
        } else {
            pair = new Pair(u080f.aB0u11(), null);
        }
        String str5 = (String) pair.component1();
        String str6 = (String) pair.component2();
        SubTitleDetails subTitleDetails2 = mY3jR.getSubTitleDetails();
        if (subTitleDetails2 instanceof SubTitleDetails.UpiId) {
            SubTitleDetails.UpiId upiId2 = (SubTitleDetails.UpiId) subTitleDetails2;
            if (str5 == null) {
                strAB0u12 = str == null ? u080f.aB0u11() : str;
            } else {
                strAB0u12 = str5;
            }
            u080f2 = u080f;
            triple = aAnYcst.qLLw0g(upiId2, u080f2, strAB0u12, mY3jR.getVpaFlowMobilePayeeUser());
        } else {
            u080f2 = u080f;
            if (subTitleDetails2 instanceof SubTitleDetails.Vpa) {
                String vpa2 = ((SubTitleDetails.Vpa) subTitleDetails2).getVpa();
                if (str5 == null) {
                    strAB0u11 = str == null ? u080f2.aB0u11() : str;
                } else {
                    strAB0u11 = str5;
                }
                triple = new Triple(vpa2, null, strAB0u11);
            } else if (subTitleDetails2 instanceof SubTitleDetails.Other) {
                SubTitleDetails.Other other2 = (SubTitleDetails.Other) subTitleDetails2;
                String contactName = other2.getContactName();
                String contactNumber = other2.getContactNumber();
                if (contactName == null || StringsKt.isBlank(contactName)) {
                    strIQPti = (contactNumber == null || StringsKt.isBlank(contactNumber)) ? u080f2.iQPti() : contactNumber;
                } else {
                    strIQPti = contactName;
                }
                String str7 = (contactNumber == null || StringsKt.isBlank(contactNumber)) ? null : contactNumber;
                if (contactName == null || StringsKt.isBlank(contactName)) {
                    contactName = (contactNumber == null || StringsKt.isBlank(contactNumber)) ? u080f2.iQPti() : contactNumber;
                }
                triple = new Triple(strIQPti, str7, contactName);
            } else {
                triple = new Triple(u080f2.aB0u11(), u080f2.iQPti(), u080f2.aB0u11());
            }
        }
        String str8 = (String) triple.component1();
        String str9 = (String) triple.component2();
        String str10 = (String) triple.component3();
        Boolean verifiedName = zKBAd.getVerifiedName();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(verifiedName, bool)) {
            str3 = str5 == null ? str : str5;
        } else {
            str3 = null;
        }
        if (Intrinsics.areEqual(zKBAd.getLinkedBank(), bool)) {
            str4 = str6 == null ? str2 : str6;
        } else {
            str4 = null;
        }
        return new com.paytm.android.chat.usecase.onboarding.RFQ3AA8(str8, str9, str3, null, str4, str10, u080f2.e13FQ6(), z10, z11, z12, false, null, null, null, false, false, false, false, null, null, null, null, null, false, null, null, 67092480, null);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02bb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:101:0x02bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x02be  */
    /* JADX WARN: Code duplicated, block: B:104:0x02fb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x011e  */
    /* JADX WARN: Code duplicated, block: B:43:0x012c  */
    /* JADX WARN: Code duplicated, block: B:49:0x014d  */
    /* JADX WARN: Code duplicated, block: B:52:0x015d  */
    /* JADX WARN: Code duplicated, block: B:54:0x016c  */
    /* JADX WARN: Code duplicated, block: B:57:0x017c  */
    /* JADX WARN: Code duplicated, block: B:63:0x019d  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x01de  */
    /* JADX WARN: Code duplicated, block: B:78:0x0219 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x0259  */
    /* JADX WARN: Code duplicated, block: B:87:0x0261  */
    /* JADX WARN: Code duplicated, block: B:89:0x0267  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:97:0x027c  */
    @Override // com.paytm.android.chat.usecase.onboarding.MY3jR
    public Object aXYSYCVY(U080F u080f, p217h2.MY3jR mY3jR, ReceiverUserState receiverUserState, GMtmhHQ gMtmhHQ, String str, Continuation continuation) {
        HicDZW hicDZW;
        ReceiverUserState receiverUserState2;
        U080F u080f2;
        Object obj;
        GMtmhHQ gMtmhHQ2;
        String str2;
        p217h2.MY3jR mY3jR2;
        U080F u080f3;
        p217h2.MY3jR mY3jR3;
        PGzD6265 pGzD6265;
        com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa8;
        SubTitleDetails subTitleDetails;
        SubTitleDetails.Other other;
        String contactNumber;
        String contactName;
        String strIQPti;
        com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa9;
        String str3;
        boolean zAreEqual;
        String str4;
        String str5;
        String strGA0EO;
        String strGA0EO2;
        String strGA0EO3;
        if (continuation instanceof HicDZW) {
            hicDZW = (HicDZW) continuation;
            int i10 = hicDZW.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hicDZW.label = i10 - Integer.MIN_VALUE;
            } else {
                hicDZW = new HicDZW(continuation);
            }
        } else {
            hicDZW = new HicDZW(continuation);
        }
        HicDZW hicDZW2 = hicDZW;
        Object objZDWsfFRp = hicDZW2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = hicDZW2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objZDWsfFRp);
            q1ORKN("Getting Config for user state: " + receiverUserState, str + ": getConfigForUserState");
            UjGBKKw ujGBKKw = this.ivfTYNl;
            JQAVH jqavh = new JQAVH(null);
            hicDZW2.L$0 = u080f;
            hicDZW2.L$1 = mY3jR;
            hicDZW2.L$2 = receiverUserState;
            hicDZW2.L$3 = gMtmhHQ;
            hicDZW2.L$4 = str;
            hicDZW2.label = 1;
            Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, jqavh, hicDZW2);
            if (objDUI84 != coroutine_suspended) {
                receiverUserState2 = receiverUserState;
                u080f2 = u080f;
                obj = objDUI84;
                gMtmhHQ2 = gMtmhHQ;
                str2 = str;
                mY3jR2 = mY3jR;
            }
            return coroutine_suspended;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                ResultKt.throwOnFailure(objZDWsfFRp);
                return objZDWsfFRp;
            }
            if (i11 == 3) {
                ResultKt.throwOnFailure(objZDWsfFRp);
                return objZDWsfFRp;
            }
            if (i11 == 4) {
                mY3jR3 = (p217h2.MY3jR) hicDZW2.L$1;
                u080f3 = (U080F) hicDZW2.L$0;
                ResultKt.throwOnFailure(objZDWsfFRp);
                rfq3aa8 = (com.paytm.android.chat.usecase.onboarding.RFQ3AA8) objZDWsfFRp;
                subTitleDetails = mY3jR3.getSubTitleDetails();
                if (subTitleDetails instanceof SubTitleDetails.Other) {
                    if (rfq3aa8 != null) {
                        return com.paytm.android.chat.usecase.onboarding.RFQ3AA8.aXYSYCVY(rfq3aa8, null, null, null, null, null, null, null, false, false, false, false, null, null, null, false, false, true, false, null, null, null, null, null, false, null, null, 67043327, null);
                    }
                    return null;
                }
                other = (SubTitleDetails.Other) subTitleDetails;
                contactNumber = other.getContactNumber();
                if (rfq3aa8 != null) {
                    return null;
                }
                contactName = other.getContactName();
                if (contactName == null) {
                    contactName = u080f3.aB0u11();
                }
                String str6 = contactName;
                if (contactNumber != null || StringsKt.isBlank(contactNumber)) {
                    strIQPti = u080f3.iQPti();
                } else {
                    strIQPti = AppUtilKt.qLLw0g(contactNumber);
                }
                return com.paytm.android.chat.usecase.onboarding.RFQ3AA8.aXYSYCVY(rfq3aa8, str6, strIQPti, null, null, null, null, null, false, false, false, false, null, null, null, false, false, true, false, null, null, null, null, null, false, null, null, 67043324, null);
            }
            if (i11 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pGzD6265 = (PGzD6265) hicDZW2.L$0;
            ResultKt.throwOnFailure(objZDWsfFRp);
            rfq3aa9 = (com.paytm.android.chat.usecase.onboarding.RFQ3AA8) objZDWsfFRp;
            if (rfq3aa9 != null) {
                return null;
            }
            if (Intrinsics.areEqual(pGzD6265.getShowDesc(), Boxing.boxBoolean(true))) {
                strGA0EO3 = Bv3FS.gA0EO(this.zDWsfFRp.zDWsfFRp(pGzD6265.getDescCopyLocalized()));
                if (strGA0EO3 == null && (strGA0EO3 = pGzD6265.getDescCopy()) == null) {
                    strGA0EO3 = this.aXYSYCVY.getString(LksRT6.chat_mapper_invite_onb_desc);
                }
                str3 = strGA0EO3;
            } else {
                str3 = null;
            }
            if (Intrinsics.areEqual(pGzD6265.getShowFilledCta(), Boxing.boxBoolean(true))) {
                zAreEqual = Intrinsics.areEqual(pGzD6265.getShowFilledCtaIcon(), Boxing.boxBoolean(true));
            } else {
                zAreEqual = false;
            }
            boolean z10 = zAreEqual;
            if (Intrinsics.areEqual(pGzD6265.getShowFilledCta(), Boxing.boxBoolean(true))) {
                strGA0EO2 = Bv3FS.gA0EO(this.zDWsfFRp.zDWsfFRp(pGzD6265.getFilledCtaCopyLocalized()));
                if (strGA0EO2 == null && (strGA0EO2 = pGzD6265.getFilledCtaCopy()) == null) {
                    strGA0EO2 = this.aXYSYCVY.getString(LksRT6.chat_mapper_invite_onb_filled_cta);
                }
                str4 = strGA0EO2;
            } else {
                str4 = null;
            }
            if (Intrinsics.areEqual(pGzD6265.getShowTextCta(), Boxing.boxBoolean(true))) {
                strGA0EO = Bv3FS.gA0EO(this.zDWsfFRp.zDWsfFRp(pGzD6265.getTextCtaCopyLocalized()));
                if (strGA0EO == null && (strGA0EO = pGzD6265.getTextCtaCopy()) == null) {
                    strGA0EO = this.aXYSYCVY.getString(LksRT6.chat_mapper_invite_onb_text_cta);
                }
                str5 = strGA0EO;
            } else {
                str5 = null;
            }
            return com.paytm.android.chat.usecase.onboarding.RFQ3AA8.aXYSYCVY(rfq3aa9, null, null, null, null, null, null, null, false, false, false, false, null, null, null, z10, true, false, true, str3, null, str4, str5, Intrinsics.areEqual(pGzD6265.getShowTextCta(), Boxing.boxBoolean(true)) ? pGzD6265.getTextCtaDeeplink() : null, true, pGzD6265.getWhatsappMessage(), null, 34157695, null);
        }
        String str7 = (String) hicDZW2.L$4;
        GMtmhHQ gMtmhHQ3 = (GMtmhHQ) hicDZW2.L$3;
        receiverUserState2 = (ReceiverUserState) hicDZW2.L$2;
        p217h2.MY3jR mY3jR4 = (p217h2.MY3jR) hicDZW2.L$1;
        U080F u080f4 = (U080F) hicDZW2.L$0;
        ResultKt.throwOnFailure(objZDWsfFRp);
        gMtmhHQ2 = gMtmhHQ3;
        mY3jR2 = mY3jR4;
        obj = objZDWsfFRp;
        str2 = str7;
        u080f2 = u080f4;
        ZKBAd zKBAd = (ZKBAd) obj;
        int i12 = C1028AAnYcst.zDWsfFRp[receiverUserState2.ordinal()];
        if (i12 == 1) {
            String str8 = str2;
            ReceiverUserState receiverUserState3 = ReceiverUserState.DORMANT;
            hicDZW2.L$0 = null;
            hicDZW2.L$1 = null;
            hicDZW2.L$2 = null;
            hicDZW2.L$3 = null;
            hicDZW2.L$4 = null;
            hicDZW2.label = 2;
            Object objDUI85 = dUI84(u080f2, mY3jR2, gMtmhHQ2, str8, receiverUserState3, zKBAd, hicDZW2);
            if (objDUI85 != coroutine_suspended) {
                return objDUI85;
            }
        } else if (i12 == 2) {
            String str9 = str2;
            ReceiverUserState receiverUserState4 = ReceiverUserState.INVITE;
            hicDZW2.L$0 = null;
            hicDZW2.L$1 = null;
            hicDZW2.L$2 = null;
            hicDZW2.L$3 = null;
            hicDZW2.L$4 = null;
            hicDZW2.label = 3;
            Object objDUI86 = dUI84(u080f2, mY3jR2, gMtmhHQ2, str9, receiverUserState4, zKBAd, hicDZW2);
            if (objDUI86 != coroutine_suspended) {
                return objDUI86;
            }
        } else if (i12 == 3) {
            hicDZW2.L$0 = u080f2;
            hicDZW2.L$1 = mY3jR2;
            hicDZW2.L$2 = null;
            hicDZW2.L$3 = null;
            hicDZW2.L$4 = null;
            hicDZW2.label = 4;
            objZDWsfFRp = zDWsfFRp(u080f2, mY3jR2, gMtmhHQ2, str2 + ": getConfigForUserState", hicDZW2);
            if (objZDWsfFRp != coroutine_suspended) {
                p217h2.MY3jR mY3jR5 = mY3jR2;
                u080f3 = u080f2;
                mY3jR3 = mY3jR5;
                rfq3aa8 = (com.paytm.android.chat.usecase.onboarding.RFQ3AA8) objZDWsfFRp;
                subTitleDetails = mY3jR3.getSubTitleDetails();
                if (subTitleDetails instanceof SubTitleDetails.Other) {
                    if (rfq3aa8 != null) {
                        return com.paytm.android.chat.usecase.onboarding.RFQ3AA8.aXYSYCVY(rfq3aa8, null, null, null, null, null, null, null, false, false, false, false, null, null, null, false, false, true, false, null, null, null, null, null, false, null, null, 67043327, null);
                    }
                    return null;
                }
                other = (SubTitleDetails.Other) subTitleDetails;
                contactNumber = other.getContactNumber();
                if (rfq3aa8 != null) {
                    return null;
                }
                contactName = other.getContactName();
                if (contactName == null) {
                    contactName = u080f3.aB0u11();
                }
                String str10 = contactName;
                if (contactNumber != null) {
                    strIQPti = u080f3.iQPti();
                } else {
                    strIQPti = u080f3.iQPti();
                }
                return com.paytm.android.chat.usecase.onboarding.RFQ3AA8.aXYSYCVY(rfq3aa8, str10, strIQPti, null, null, null, null, null, false, false, false, false, null, null, null, false, false, true, false, null, null, null, null, null, false, null, null, 67043324, null);
            }
        } else {
            if (i12 != 4) {
                return null;
            }
            PGzD6265 pGzD6265IvfTYNl = this.eszJ2B0a.ivfTYNl();
            hicDZW2.L$0 = pGzD6265IvfTYNl;
            hicDZW2.L$1 = null;
            hicDZW2.L$2 = null;
            hicDZW2.L$3 = null;
            hicDZW2.L$4 = null;
            hicDZW2.label = 5;
            objZDWsfFRp = zDWsfFRp(u080f2, mY3jR2, gMtmhHQ2, str2 + ": getConfigForUserState", hicDZW2);
            if (objZDWsfFRp != coroutine_suspended) {
                pGzD6265 = pGzD6265IvfTYNl;
                rfq3aa9 = (com.paytm.android.chat.usecase.onboarding.RFQ3AA8) objZDWsfFRp;
                if (rfq3aa9 != null) {
                    return null;
                }
                if (Intrinsics.areEqual(pGzD6265.getShowDesc(), Boxing.boxBoolean(true))) {
                    strGA0EO3 = Bv3FS.gA0EO(this.zDWsfFRp.zDWsfFRp(pGzD6265.getDescCopyLocalized()));
                    if (strGA0EO3 == null) {
                        strGA0EO3 = this.aXYSYCVY.getString(LksRT6.chat_mapper_invite_onb_desc);
                    }
                    str3 = strGA0EO3;
                } else {
                    str3 = null;
                }
                if (Intrinsics.areEqual(pGzD6265.getShowFilledCta(), Boxing.boxBoolean(true))) {
                    zAreEqual = Intrinsics.areEqual(pGzD6265.getShowFilledCtaIcon(), Boxing.boxBoolean(true));
                } else {
                    zAreEqual = false;
                }
                boolean z11 = zAreEqual;
                if (Intrinsics.areEqual(pGzD6265.getShowFilledCta(), Boxing.boxBoolean(true))) {
                    strGA0EO2 = Bv3FS.gA0EO(this.zDWsfFRp.zDWsfFRp(pGzD6265.getFilledCtaCopyLocalized()));
                    if (strGA0EO2 == null) {
                        strGA0EO2 = this.aXYSYCVY.getString(LksRT6.chat_mapper_invite_onb_filled_cta);
                    }
                    str4 = strGA0EO2;
                } else {
                    str4 = null;
                }
                if (Intrinsics.areEqual(pGzD6265.getShowTextCta(), Boxing.boxBoolean(true))) {
                    strGA0EO = Bv3FS.gA0EO(this.zDWsfFRp.zDWsfFRp(pGzD6265.getTextCtaCopyLocalized()));
                    if (strGA0EO == null) {
                        strGA0EO = this.aXYSYCVY.getString(LksRT6.chat_mapper_invite_onb_text_cta);
                    }
                    str5 = strGA0EO;
                } else {
                    str5 = null;
                }
                return com.paytm.android.chat.usecase.onboarding.RFQ3AA8.aXYSYCVY(rfq3aa9, null, null, null, null, null, null, null, false, false, false, false, null, null, null, z11, true, false, true, str3, null, str4, str5, Intrinsics.areEqual(pGzD6265.getShowTextCta(), Boxing.boxBoolean(true)) ? pGzD6265.getTextCtaDeeplink() : null, true, pGzD6265.getWhatsappMessage(), null, 34157695, null);
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0117  */
    /* JADX WARN: Code duplicated, block: B:66:0x017a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object dUI84(U080F u080f, p217h2.MY3jR mY3jR, GMtmhHQ gMtmhHQ, String str, ReceiverUserState receiverUserState, ZKBAd zKBAd, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        ReceiverUserState receiverUserState2;
        ZKBAd zKBAd2;
        U080F u080f2;
        p217h2.MY3jR mY3jR2;
        com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa9;
        String string;
        String str2;
        String string2;
        String str3;
        com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa8AXYSYCVY;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        RFQ3AA8 rfq3aa10 = rfq3aa8;
        Object obj = rfq3aa10.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa10.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            rfq3aa10.L$0 = u080f;
            rfq3aa10.L$1 = mY3jR;
            receiverUserState2 = receiverUserState;
            rfq3aa10.L$2 = receiverUserState2;
            zKBAd2 = zKBAd;
            rfq3aa10.L$3 = zKBAd2;
            rfq3aa10.label = 1;
            Object objZDWsfFRp = zDWsfFRp(u080f, mY3jR, gMtmhHQ, str, rfq3aa10);
            if (objZDWsfFRp == coroutine_suspended) {
                return coroutine_suspended;
            }
            u080f2 = u080f;
            mY3jR2 = mY3jR;
            obj = objZDWsfFRp;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ZKBAd zKBAd3 = (ZKBAd) rfq3aa10.L$3;
            ReceiverUserState receiverUserState3 = (ReceiverUserState) rfq3aa10.L$2;
            mY3jR2 = (p217h2.MY3jR) rfq3aa10.L$1;
            u080f2 = (U080F) rfq3aa10.L$0;
            ResultKt.throwOnFailure(obj);
            zKBAd2 = zKBAd3;
            receiverUserState2 = receiverUserState3;
        }
        com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa11 = (com.paytm.android.chat.usecase.onboarding.RFQ3AA8) obj;
        SubTitleDetails subTitleDetails = mY3jR2.getSubTitleDetails();
        String string3 = this.eLbhX59K.getString("ReferralOffer", "");
        if (subTitleDetails instanceof SubTitleDetails.Other) {
            SubTitleDetails.Other other = (SubTitleDetails.Other) subTitleDetails;
            String contactNumber = other.getContactNumber();
            if (rfq3aa11 != null) {
                String contactName = other.getContactName();
                if (contactName == null) {
                    contactName = u080f2.aB0u11();
                }
                rfq3aa8AXYSYCVY = com.paytm.android.chat.usecase.onboarding.RFQ3AA8.aXYSYCVY(rfq3aa11, contactName, (contactNumber == null || StringsKt.isBlank(contactNumber)) ? null : AppUtilKt.qLLw0g(contactNumber), null, null, null, null, null, false, false, false, false, null, null, null, false, false, false, false, null, null, null, null, null, false, null, null, 67108860, null);
            } else {
                rfq3aa8AXYSYCVY = null;
            }
            rfq3aa9 = rfq3aa8AXYSYCVY;
        } else {
            rfq3aa9 = rfq3aa11;
        }
        int[] iArr = C1028AAnYcst.zDWsfFRp;
        Boolean showInviteCtaIcon = iArr[receiverUserState2.ordinal()] == 2 ? zKBAd2.getShowInviteCtaIcon() : zKBAd2.getShowDormantCtaIcon();
        if (iArr[receiverUserState2.ordinal()] == 2) {
            if (Intrinsics.areEqual(zKBAd2.getShowInviteSubtitle(), Boxing.boxBoolean(true))) {
                string = this.aXYSYCVY.getString(LksRT6.chat_contact_not_on_paytm);
                str2 = string;
            } else {
                str2 = null;
            }
        } else if (Intrinsics.areEqual(zKBAd2.getShowDormatSubtitle(), Boxing.boxBoolean(true))) {
            string = this.aXYSYCVY.getString(LksRT6.chat_contacts_bank_not_linked_to_paytm_upi);
            str2 = string;
        } else {
            str2 = null;
        }
        if (iArr[receiverUserState2.ordinal()] == 2) {
            if (StringsKt.isBlank(string3)) {
                string3 = this.aXYSYCVY.getString(LksRT6.chat_refer_to_paytm);
            }
        } else if (StringsKt.isBlank(string3)) {
            string3 = this.aXYSYCVY.getString(LksRT6.chat_ask_dormant_user_to_link_bank_account);
        }
        String str4 = string3;
        if (iArr[receiverUserState2.ordinal()] == 2) {
            if (Intrinsics.areEqual(zKBAd2.getShowReferralInviteSubtitle(), Boxing.boxBoolean(true))) {
                string2 = this.aXYSYCVY.getString(LksRT6.chat_refer_subtext);
                str3 = string2;
            } else {
                str3 = null;
            }
        } else if (Intrinsics.areEqual(zKBAd2.getShowReferralDormantSubtitle(), Boxing.boxBoolean(true))) {
            string2 = this.aXYSYCVY.getString(LksRT6.chat_refer_dormant_subtext);
            str3 = string2;
        } else {
            str3 = null;
        }
        int i12 = iArr[receiverUserState2.ordinal()] == 2 ? LksRT6.chat_onboarding_invite_to_paytm : LksRT6.chat_invite_to_paytm_upi;
        String strEImdmIyv = (receiverUserState2 == ReceiverUserState.DORMANT || receiverUserState2 == ReceiverUserState.INVITE || rfq3aa11 == null) ? null : rfq3aa11.eImdmIyv();
        if (rfq3aa9 != null) {
            return com.paytm.android.chat.usecase.onboarding.RFQ3AA8.aXYSYCVY(rfq3aa9, null, null, strEImdmIyv, null, null, null, null, false, false, false, false, str2, null, null, showInviteCtaIcon != null ? showInviteCtaIcon.booleanValue() : false, true, false, true, str4, str3, this.aXYSYCVY.getString(i12), null, null, false, null, null, 65090683, null);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.paytm.android.chat.usecase.onboarding.MY3jR
    public Object eLbhX59K(ChatPayeeUser chatPayeeUser, Continuation continuation) {
        W7Cnq5 w7Cnq5;
        com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa8;
        if (continuation instanceof W7Cnq5) {
            w7Cnq5 = (W7Cnq5) continuation;
            int i10 = w7Cnq5.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w7Cnq5.label = i10 - Integer.MIN_VALUE;
            } else {
                w7Cnq5 = new W7Cnq5(continuation);
            }
        } else {
            w7Cnq5 = new W7Cnq5(continuation);
        }
        Object obj = w7Cnq5.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = w7Cnq5.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            uTIfLNK0(this, "Getting Config for Invite Flow Without Channel", null, 2, null);
            com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa8EszJ2B0a = eszJ2B0a(chatPayeeUser);
            UjGBKKw ujGBKKw = this.ivfTYNl;
            GU39Hcg gU39Hcg = new GU39Hcg(null);
            w7Cnq5.L$0 = rfq3aa8EszJ2B0a;
            w7Cnq5.label = 1;
            Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, gU39Hcg, w7Cnq5);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
            rfq3aa8 = rfq3aa8EszJ2B0a;
            obj = objDUI84;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa9 = (com.paytm.android.chat.usecase.onboarding.RFQ3AA8) w7Cnq5.L$0;
            ResultKt.throwOnFailure(obj);
            rfq3aa8 = rfq3aa9;
        }
        ZKBAd zKBAd = (ZKBAd) obj;
        String string = this.eLbhX59K.getString("ReferralOffer", "");
        String string2 = this.aXYSYCVY.getString(LksRT6.chat_refer_subtext);
        if (StringsKt.isBlank(string2)) {
            string2 = null;
        }
        String string3 = Intrinsics.areEqual(zKBAd.getShowInviteSubtitle(), Boxing.boxBoolean(true)) ? this.aXYSYCVY.getString(LksRT6.chat_contact_not_on_paytm) : null;
        Boolean showInviteCtaIcon = zKBAd.getShowInviteCtaIcon();
        boolean zBooleanValue = showInviteCtaIcon != null ? showInviteCtaIcon.booleanValue() : false;
        String str = Intrinsics.areEqual(zKBAd.getShowReferralInviteSubtitle(), Boxing.boxBoolean(true)) ? string2 : null;
        if (StringsKt.isBlank(string)) {
            string = this.aXYSYCVY.getString(LksRT6.chat_refer_to_paytm);
        }
        return com.paytm.android.chat.usecase.onboarding.RFQ3AA8.aXYSYCVY(rfq3aa8, null, null, null, null, null, null, null, false, false, false, false, string3, null, null, zBooleanValue, true, false, true, string, str, this.aXYSYCVY.getString(LksRT6.chat_onboarding_invite_to_paytm), null, null, false, null, null, 65090687, null);
    }

    @Override // com.paytm.android.chat.usecase.onboarding.MY3jR
    public com.paytm.android.chat.usecase.onboarding.RFQ3AA8 eszJ2B0a(ChatPayeeUser receiver) {
        Pair pair;
        String mobileNo;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        uTIfLNK0(this, "Getting Config for Receiver " + receiver, null, 2, null);
        if (receiver instanceof MobileNumberChatPayeeUser) {
            String displayName = receiver.getDisplayName();
            if (displayName == null && (displayName = ((MobileNumberChatPayeeUser) receiver).getName()) == null) {
                displayName = receiver.getIdentifier();
            }
            pair = new Pair(displayName, !Intrinsics.areEqual(displayName, receiver.getIdentifier()) ? AppUtilKt.qLLw0g(receiver.getIdentifier()) : null);
        } else if (receiver instanceof CustomerChatPayeeUser) {
            String displayName2 = receiver.getDisplayName();
            if (displayName2 == null) {
                displayName2 = ((CustomerChatPayeeUser) receiver).getMobileNo();
            }
            CustomerChatPayeeUser customerChatPayeeUser = (CustomerChatPayeeUser) receiver;
            pair = new Pair(displayName2, (Intrinsics.areEqual(displayName2, customerChatPayeeUser.getMobileNo()) || (mobileNo = customerChatPayeeUser.getMobileNo()) == null) ? null : AppUtilKt.qLLw0g(mobileNo));
        } else {
            pair = new Pair(receiver.getDisplayName(), null);
        }
        String str3 = (String) pair.component1();
        String str4 = (String) pair.component2();
        if (str3 == null) {
            str = str4 == null ? "" : str4;
        } else {
            str = str3;
        }
        uTIfLNK0(this, "Title = " + str3 + " & Subtitle = " + str4 + ", Profile Avatar = " + str, null, 2, null);
        String str5 = str3 == null ? "" : str3;
        if (str3 == null) {
            str2 = str4 == null ? "" : str4;
        } else {
            str2 = str3;
        }
        return new com.paytm.android.chat.usecase.onboarding.RFQ3AA8(str5, str4, null, null, null, str2, receiver.getDisplayPicture(), true, false, false, false, null, null, null, false, false, false, false, null, null, null, null, null, false, null, null, 67092480, null);
    }

    public final Triple qLLw0g(SubTitleDetails.UpiId upiId, U080F u080f, String str, MobileNumberChatPayeeUser mobileNumberChatPayeeUser) {
        String id2 = upiId.getId();
        int length = id2.length();
        String strQLLw0g = null;
        if (8 <= length && length < 10) {
            return new Triple(id2, null, str);
        }
        if (Intrinsics.areEqual(u080f.iQPti(), id2)) {
            return new Triple(id2, null, str);
        }
        if (mobileNumberChatPayeeUser == null) {
            return Intrinsics.areEqual(str, u080f.aB0u11()) ? new Triple(AppUtilKt.qLLw0g(id2), null, str) : new Triple(u080f.aB0u11(), AppUtilKt.qLLw0g(id2), str);
        }
        String strGA0EO = Bv3FS.gA0EO(mobileNumberChatPayeeUser.getName());
        if (strGA0EO == null) {
            strGA0EO = AppUtilKt.qLLw0g(mobileNumberChatPayeeUser.getIdentifier());
        }
        String name = mobileNumberChatPayeeUser.getName();
        if (name != null && name.length() > 0 && !Intrinsics.areEqual(mobileNumberChatPayeeUser.getName(), mobileNumberChatPayeeUser.getIdentifier())) {
            strQLLw0g = AppUtilKt.qLLw0g(id2);
        }
        String strGA0EO2 = Bv3FS.gA0EO(mobileNumberChatPayeeUser.getName());
        if (strGA0EO2 == null) {
            strGA0EO2 = mobileNumberChatPayeeUser.getIdentifier();
        }
        return new Triple(strGA0EO, strQLLw0g, strGA0EO2);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x022a  */
    /* JADX WARN: Code duplicated, block: B:102:0x0232  */
    /* JADX WARN: Code duplicated, block: B:103:0x0237  */
    /* JADX WARN: Code duplicated, block: B:106:0x0244  */
    /* JADX WARN: Code duplicated, block: B:113:0x025a  */
    /* JADX WARN: Code duplicated, block: B:114:0x025d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x025f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0273  */
    /* JADX WARN: Code duplicated, block: B:119:0x027a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0292  */
    /* JADX WARN: Code duplicated, block: B:125:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:127:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:129:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:131:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:133:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:134:0x0301  */
    /* JADX WARN: Code duplicated, block: B:136:0x0305  */
    /* JADX WARN: Code duplicated, block: B:137:0x030a  */
    /* JADX WARN: Code duplicated, block: B:144:0x0321  */
    /* JADX WARN: Code duplicated, block: B:146:0x0328  */
    /* JADX WARN: Code duplicated, block: B:147:0x032f  */
    /* JADX WARN: Code duplicated, block: B:149:0x0333  */
    /* JADX WARN: Code duplicated, block: B:150:0x033a  */
    /* JADX WARN: Code duplicated, block: B:153:0x0371  */
    /* JADX WARN: Code duplicated, block: B:155:0x037d  */
    /* JADX WARN: Code duplicated, block: B:36:0x012e  */
    /* JADX WARN: Code duplicated, block: B:41:0x013d  */
    /* JADX WARN: Code duplicated, block: B:49:0x015a  */
    /* JADX WARN: Code duplicated, block: B:50:0x015f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0163  */
    /* JADX WARN: Code duplicated, block: B:55:0x0166  */
    /* JADX WARN: Code duplicated, block: B:57:0x0171 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0173 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x0174  */
    /* JADX WARN: Code duplicated, block: B:61:0x017f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0184  */
    /* JADX WARN: Code duplicated, block: B:64:0x0187  */
    /* JADX WARN: Code duplicated, block: B:65:0x0189  */
    /* JADX WARN: Code duplicated, block: B:67:0x0193  */
    /* JADX WARN: Code duplicated, block: B:69:0x0196 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0198  */
    /* JADX WARN: Code duplicated, block: B:72:0x019b  */
    /* JADX WARN: Code duplicated, block: B:74:0x019e  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:90:0x01fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:93:0x020e  */
    /* JADX WARN: Code duplicated, block: B:95:0x021b  */
    /* JADX WARN: Code duplicated, block: B:97:0x021f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0226  */
    @Override // com.paytm.android.chat.usecase.onboarding.MY3jR
    public Object zDWsfFRp(U080F u080f, p217h2.MY3jR mY3jR, GMtmhHQ gMtmhHQ, String str, Continuation continuation) {
        LNd998w lNd998w;
        String customerCreationText;
        GMtmhHQ gMtmhHQ2;
        UserType userType;
        String str2;
        String str3;
        U080F u080f2;
        p701x2.LNd998w lNd998w2;
        p217h2.MY3jR mY3jR2;
        com.paytm.android.chat.bean.jsonbean.U080F u080fYRhi0ouT;
        ZKBAd zKBAd;
        String str4;
        p701x2.LNd998w lNd998w3;
        String str5;
        int iIntValue;
        boolean z10;
        boolean z11;
        VI3TfJlk vI3TfJlkZDWsfFRp;
        VI3TfJlk vI3TfJlkZDWsfFRp2;
        CPCSyncState cPCSyncStateELbhX59K;
        int i10;
        String str6;
        String str7;
        U080F u080f3;
        SubTitleDetails subTitleDetails;
        String strAB0u11;
        String strAB0u12;
        String strAB0u13;
        SubTitleDetails subTitleDetails2;
        String strAB0u14;
        SubTitleDetails subTitleDetails3;
        String strIQPti;
        String str8;
        String strEszJ2B0a;
        String contactNumber;
        VI3TfJlk vI3TfJlkGbFHS2;
        ChatUserType chatUserTypeSgXstV;
        int i11;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i12 = lNd998w.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i12 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object obj = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i13 = lNd998w.label;
        if (i13 == 0) {
            ResultKt.throwOnFailure(obj);
            q1ORKN("Getting Config from Channel", str);
            p701x2.LNd998w lNd998wOG3PNj = u080f.oG3PNj();
            String strOZ7qYn = x2.AAnYcst.MY3jR.oZ7qYn(lNd998wOG3PNj, null, 1, null);
            String strOsx7Pl0E = x2.AAnYcst.MY3jR.osx7Pl0E(lNd998wOG3PNj, null, 1, null);
            VI3TfJlk vI3TfJlkZDWsfFRp3 = x2.N1vNRFSd.MY3jR.zDWsfFRp(u080f.oG3PNj(), null, 1, null);
            customerCreationText = (vI3TfJlkZDWsfFRp3 == null || (u080fYRhi0ouT = vI3TfJlkZDWsfFRp3.yRhi0ouT()) == null) ? null : u080fYRhi0ouT.getCustomerCreationText();
            UserType userTypeOsx7Pl0E = x2.N1vNRFSd.MY3jR.osx7Pl0E(lNd998wOG3PNj, null, 1, null);
            gMtmhHQ.uTIfLNK0(u080f);
            UjGBKKw ujGBKKw = this.ivfTYNl;
            N1vNRFSd n1vNRFSd = new N1vNRFSd(null);
            lNd998w.L$0 = u080f;
            lNd998w.L$1 = mY3jR;
            lNd998w.L$2 = gMtmhHQ;
            lNd998w.L$3 = lNd998wOG3PNj;
            lNd998w.L$4 = strOZ7qYn;
            lNd998w.L$5 = strOsx7Pl0E;
            lNd998w.L$6 = customerCreationText;
            lNd998w.L$7 = userTypeOsx7Pl0E;
            lNd998w.label = 1;
            Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, n1vNRFSd, lNd998w);
            if (objDUI84 != coroutine_suspended) {
                gMtmhHQ2 = gMtmhHQ;
                userType = userTypeOsx7Pl0E;
                str2 = strOZ7qYn;
                str3 = strOsx7Pl0E;
                u080f2 = u080f;
                lNd998w2 = lNd998wOG3PNj;
                obj = objDUI84;
                mY3jR2 = mY3jR;
            }
            return coroutine_suspended;
        }
        if (i13 == 1) {
            UserType userType2 = (UserType) lNd998w.L$7;
            String str9 = (String) lNd998w.L$6;
            str3 = (String) lNd998w.L$5;
            str2 = (String) lNd998w.L$4;
            p701x2.LNd998w lNd998w4 = (p701x2.LNd998w) lNd998w.L$3;
            gMtmhHQ2 = (GMtmhHQ) lNd998w.L$2;
            mY3jR2 = (p217h2.MY3jR) lNd998w.L$1;
            u080f2 = (U080F) lNd998w.L$0;
            ResultKt.throwOnFailure(obj);
            userType = userType2;
            lNd998w2 = lNd998w4;
            customerCreationText = str9;
        } else {
            if (i13 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ZKBAd zKBAd2 = (ZKBAd) lNd998w.L$8;
            userType = (UserType) lNd998w.L$7;
            str4 = (String) lNd998w.L$6;
            str3 = (String) lNd998w.L$5;
            str2 = (String) lNd998w.L$4;
            lNd998w3 = (p701x2.LNd998w) lNd998w.L$3;
            gMtmhHQ2 = (GMtmhHQ) lNd998w.L$2;
            mY3jR2 = (p217h2.MY3jR) lNd998w.L$1;
            U080F u080f4 = (U080F) lNd998w.L$0;
            ResultKt.throwOnFailure(obj);
            u080f2 = u080f4;
            zKBAd = zKBAd2;
        }
        str5 = str2;
        iIntValue = ((Number) obj).intValue();
        if (iIntValue == 1 || gMtmhHQ2.q1ORKN() != PayButtonView.Type.PAY_BUTTON) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (iIntValue == 1 || gMtmhHQ2.q1ORKN() != PayButtonView.Type.SCAN_BUTTON) {
            z11 = false;
        } else {
            z11 = true;
        }
        vI3TfJlkZDWsfFRp = x2.N1vNRFSd.MY3jR.zDWsfFRp(u080f2.oG3PNj(), null, 1, null);
        if (vI3TfJlkZDWsfFRp == null && vI3TfJlkZDWsfFRp.rE2D9ww()) {
            return null;
        }
        vI3TfJlkZDWsfFRp2 = x2.N1vNRFSd.MY3jR.zDWsfFRp(u080f2.oG3PNj(), null, 1, null);
        if (vI3TfJlkZDWsfFRp2 != null) {
            cPCSyncStateELbhX59K = vI3TfJlkZDWsfFRp2.eLbhX59K();
        } else {
            cPCSyncStateELbhX59K = null;
        }
        if (cPCSyncStateELbhX59K == null) {
            i10 = -1;
        } else {
            i10 = C1028AAnYcst.eLbhX59K[cPCSyncStateELbhX59K.ordinal()];
        }
        if (i10 != 1) {
            if (i10 != 2) {
                return null;
            }
            uTIfLNK0(this, "Offline Case...", null, 2, null);
            vI3TfJlkGbFHS2 = u080f2.gbFHS2();
            if (vI3TfJlkGbFHS2 != null) {
                chatUserTypeSgXstV = vI3TfJlkGbFHS2.sgXstV();
            } else {
                chatUserTypeSgXstV = null;
            }
            if (chatUserTypeSgXstV == null) {
                i11 = -1;
            } else {
                i11 = C1028AAnYcst.aXYSYCVY[chatUserTypeSgXstV.ordinal()];
            }
            if (i11 != -1) {
                return null;
            }
            if (i11 != 1) {
                return rjljd6i(this, mY3jR2, str5, u080f2, zKBAd, str3, z10, z11, false, str4);
            }
            if (i11 != 2) {
                return zPJpxWz(this, mY3jR2, str5, u080f2, zKBAd, str3, z10, z11, false);
            }
            if (i11 != 3) {
                return oZ7qYn(this, str5, u080f2, z10, z11, false);
            }
            if (i11 != 4) {
                return rjljd6i(this, mY3jR2, str5, u080f2, zKBAd, str3, z10, z11, false, str4);
            }
            if (i11 == 5) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        str6 = str3;
        str7 = str4;
        u080f3 = u080f2;
        uTIfLNK0(this, "Online Case...", null, 2, null);
        switch (C1028AAnYcst.eszJ2B0a[userType.ordinal()]) {
            case 1:
                return oZ7qYn(this, str5, u080f3, z10, z11, false);
            case 2:
                return zPJpxWz(this, mY3jR2, str5, u080f3, zKBAd, str6, z10, z11, false);
            case 3:
                p217h2.MY3jR mY3jR3 = mY3jR2;
                boolean z12 = z10;
                uTIfLNK0(this, "user is VPAM", null, 2, null);
                subTitleDetails = mY3jR3.getSubTitleDetails();
                if (subTitleDetails instanceof SubTitleDetails.UpiId) {
                    strAB0u11 = AppUtilKt.qLLw0g(((SubTitleDetails.UpiId) subTitleDetails).getId());
                } else if (subTitleDetails instanceof SubTitleDetails.Vpa) {
                    strAB0u11 = ((SubTitleDetails.Vpa) subTitleDetails).getVpa();
                } else if (subTitleDetails instanceof SubTitleDetails.Other) {
                    strAB0u11 = u080f3.iQPti();
                } else {
                    strAB0u11 = u080f3.aB0u11();
                }
                String str10 = strAB0u11;
                String strIQPti2 = (mY3jR3.getSubTitleDetails() != null || (mY3jR3.getSubTitleDetails() instanceof SubTitleDetails.Other)) ? u080f3.iQPti() : null;
                if (str5 == null) {
                    strAB0u12 = u080f3.aB0u11();
                } else {
                    strAB0u12 = str5;
                }
                if (str5 == null) {
                    strAB0u13 = u080f3.aB0u11();
                } else {
                    strAB0u13 = str5;
                }
                return new com.paytm.android.chat.usecase.onboarding.RFQ3AA8(str10, strIQPti2, null, strAB0u12, null, strAB0u13, u080f3.e13FQ6(), z12, z11, false, false, null, null, null, false, false, false, false, null, null, null, null, null, false, null, null, 67092480, null);
            case 4:
            case 5:
                return rjljd6i(this, mY3jR2, str5, u080f3, zKBAd, str6, z10, z11, false, str7);
            case 6:
                uTIfLNK0(this, "user is Store", null, 2, null);
                subTitleDetails2 = mY3jR2.getSubTitleDetails();
                if (subTitleDetails2 instanceof SubTitleDetails.UpiId) {
                    strAB0u14 = AppUtilKt.qLLw0g(((SubTitleDetails.UpiId) subTitleDetails2).getId());
                } else if (subTitleDetails2 instanceof SubTitleDetails.Vpa) {
                    strAB0u14 = ((SubTitleDetails.Vpa) subTitleDetails2).getVpa();
                } else if (subTitleDetails2 instanceof SubTitleDetails.Other) {
                    strAB0u14 = ((SubTitleDetails.Other) subTitleDetails2).getContactName();
                    if (strAB0u14 == null) {
                        strAB0u14 = u080f3.iQPti();
                    }
                } else {
                    strAB0u14 = u080f3.aB0u11();
                }
                String str11 = strAB0u14;
                subTitleDetails3 = mY3jR2.getSubTitleDetails();
                if (subTitleDetails3 instanceof SubTitleDetails.Other) {
                    contactNumber = ((SubTitleDetails.Other) subTitleDetails3).getContactNumber();
                    if (contactNumber != null || StringsKt.isBlank(contactNumber)) {
                        str8 = null;
                    } else {
                        strIQPti = AppUtilKt.qLLw0g(contactNumber);
                        str8 = strIQPti;
                    }
                } else if (subTitleDetails3 == null) {
                    strIQPti = u080f3.iQPti();
                    str8 = strIQPti;
                } else {
                    str8 = null;
                }
                if (Intrinsics.areEqual(zKBAd.getBusinessName(), Boxing.boxBoolean(true))) {
                    strEszJ2B0a = x2.AAnYcst.MY3jR.eszJ2B0a(lNd998w3, null, 1, null);
                } else {
                    strEszJ2B0a = null;
                }
                return new com.paytm.android.chat.usecase.onboarding.RFQ3AA8(str11, str8, null, strEszJ2B0a, null, u080f3.aB0u11(), u080f3.e13FQ6(), z10, z11, false, false, null, null, Intrinsics.areEqual(zKBAd.getBusinessTag(), Boxing.boxBoolean(true)) ? this.aXYSYCVY.getString(LksRT6.chat_business_profile) : null, false, false, false, false, null, null, null, null, null, false, null, null, 67092480, null);
            default:
                return null;
        }
        ZKBAd zKBAd3 = (ZKBAd) obj;
        UjGBKKw ujGBKKw2 = this.ivfTYNl;
        XbU7b xbU7b = new XbU7b(null);
        lNd998w.L$0 = u080f2;
        lNd998w.L$1 = mY3jR2;
        lNd998w.L$2 = gMtmhHQ2;
        lNd998w.L$3 = lNd998w2;
        lNd998w.L$4 = str2;
        lNd998w.L$5 = str3;
        lNd998w.L$6 = customerCreationText;
        lNd998w.L$7 = userType;
        lNd998w.L$8 = zKBAd3;
        lNd998w.label = 2;
        Object objDUI85 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw2, xbU7b, lNd998w);
        if (objDUI85 != coroutine_suspended) {
            zKBAd = zKBAd3;
            obj = objDUI85;
            str4 = customerCreationText;
            lNd998w3 = lNd998w2;
            str5 = str2;
            iIntValue = ((Number) obj).intValue();
            if (iIntValue == 1) {
                z10 = false;
            } else {
                z10 = false;
            }
            if (iIntValue == 1) {
                z11 = false;
            } else {
                z11 = false;
            }
            vI3TfJlkZDWsfFRp = x2.N1vNRFSd.MY3jR.zDWsfFRp(u080f2.oG3PNj(), null, 1, null);
            if (vI3TfJlkZDWsfFRp == null) {
            }
            vI3TfJlkZDWsfFRp2 = x2.N1vNRFSd.MY3jR.zDWsfFRp(u080f2.oG3PNj(), null, 1, null);
            if (vI3TfJlkZDWsfFRp2 != null) {
                cPCSyncStateELbhX59K = vI3TfJlkZDWsfFRp2.eLbhX59K();
            } else {
                cPCSyncStateELbhX59K = null;
            }
            if (cPCSyncStateELbhX59K == null) {
                i10 = -1;
            } else {
                i10 = C1028AAnYcst.eLbhX59K[cPCSyncStateELbhX59K.ordinal()];
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    return null;
                }
                uTIfLNK0(this, "Offline Case...", null, 2, null);
                vI3TfJlkGbFHS2 = u080f2.gbFHS2();
                if (vI3TfJlkGbFHS2 != null) {
                    chatUserTypeSgXstV = vI3TfJlkGbFHS2.sgXstV();
                } else {
                    chatUserTypeSgXstV = null;
                }
                if (chatUserTypeSgXstV == null) {
                    i11 = -1;
                } else {
                    i11 = C1028AAnYcst.aXYSYCVY[chatUserTypeSgXstV.ordinal()];
                }
                if (i11 != -1) {
                    return null;
                }
                if (i11 != 1) {
                    return rjljd6i(this, mY3jR2, str5, u080f2, zKBAd, str3, z10, z11, false, str4);
                }
                if (i11 != 2) {
                    return zPJpxWz(this, mY3jR2, str5, u080f2, zKBAd, str3, z10, z11, false);
                }
                if (i11 != 3) {
                    return oZ7qYn(this, str5, u080f2, z10, z11, false);
                }
                if (i11 != 4) {
                    return rjljd6i(this, mY3jR2, str5, u080f2, zKBAd, str3, z10, z11, false, str4);
                }
                if (i11 == 5) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
            str6 = str3;
            str7 = str4;
            u080f3 = u080f2;
            uTIfLNK0(this, "Online Case...", null, 2, null);
            switch (C1028AAnYcst.eszJ2B0a[userType.ordinal()]) {
                case 1:
                    return oZ7qYn(this, str5, u080f3, z10, z11, false);
                case 2:
                    return zPJpxWz(this, mY3jR2, str5, u080f3, zKBAd, str6, z10, z11, false);
                case 3:
                    p217h2.MY3jR mY3jR4 = mY3jR2;
                    boolean z13 = z10;
                    uTIfLNK0(this, "user is VPAM", null, 2, null);
                    subTitleDetails = mY3jR4.getSubTitleDetails();
                    if (subTitleDetails instanceof SubTitleDetails.UpiId) {
                        strAB0u11 = AppUtilKt.qLLw0g(((SubTitleDetails.UpiId) subTitleDetails).getId());
                    } else if (subTitleDetails instanceof SubTitleDetails.Vpa) {
                        strAB0u11 = ((SubTitleDetails.Vpa) subTitleDetails).getVpa();
                    } else if (subTitleDetails instanceof SubTitleDetails.Other) {
                        strAB0u11 = u080f3.iQPti();
                    } else {
                        strAB0u11 = u080f3.aB0u11();
                    }
                    String str12 = strAB0u11;
                    String strIQPti3 = (mY3jR4.getSubTitleDetails() != null || (mY3jR4.getSubTitleDetails() instanceof SubTitleDetails.Other)) ? u080f3.iQPti() : null;
                    if (str5 == null) {
                        strAB0u12 = u080f3.aB0u11();
                    } else {
                        strAB0u12 = str5;
                    }
                    if (str5 == null) {
                        strAB0u13 = u080f3.aB0u11();
                    } else {
                        strAB0u13 = str5;
                    }
                    return new com.paytm.android.chat.usecase.onboarding.RFQ3AA8(str12, strIQPti3, null, strAB0u12, null, strAB0u13, u080f3.e13FQ6(), z13, z11, false, false, null, null, null, false, false, false, false, null, null, null, null, null, false, null, null, 67092480, null);
                case 4:
                case 5:
                    return rjljd6i(this, mY3jR2, str5, u080f3, zKBAd, str6, z10, z11, false, str7);
                case 6:
                    uTIfLNK0(this, "user is Store", null, 2, null);
                    subTitleDetails2 = mY3jR2.getSubTitleDetails();
                    if (subTitleDetails2 instanceof SubTitleDetails.UpiId) {
                        strAB0u14 = AppUtilKt.qLLw0g(((SubTitleDetails.UpiId) subTitleDetails2).getId());
                    } else if (subTitleDetails2 instanceof SubTitleDetails.Vpa) {
                        strAB0u14 = ((SubTitleDetails.Vpa) subTitleDetails2).getVpa();
                    } else if (subTitleDetails2 instanceof SubTitleDetails.Other) {
                        strAB0u14 = ((SubTitleDetails.Other) subTitleDetails2).getContactName();
                        if (strAB0u14 == null) {
                            strAB0u14 = u080f3.iQPti();
                        }
                    } else {
                        strAB0u14 = u080f3.aB0u11();
                    }
                    String str13 = strAB0u14;
                    subTitleDetails3 = mY3jR2.getSubTitleDetails();
                    if (subTitleDetails3 instanceof SubTitleDetails.Other) {
                        contactNumber = ((SubTitleDetails.Other) subTitleDetails3).getContactNumber();
                        if (contactNumber != null) {
                        }
                        str8 = null;
                        break;
                    } else if (subTitleDetails3 == null) {
                        strIQPti = u080f3.iQPti();
                        str8 = strIQPti;
                    } else {
                        str8 = null;
                    }
                    if (Intrinsics.areEqual(zKBAd.getBusinessName(), Boxing.boxBoolean(true))) {
                        strEszJ2B0a = x2.AAnYcst.MY3jR.eszJ2B0a(lNd998w3, null, 1, null);
                    } else {
                        strEszJ2B0a = null;
                    }
                    return new com.paytm.android.chat.usecase.onboarding.RFQ3AA8(str13, str8, null, strEszJ2B0a, null, u080f3.aB0u11(), u080f3.e13FQ6(), z10, z11, false, false, null, null, Intrinsics.areEqual(zKBAd.getBusinessTag(), Boxing.boxBoolean(true)) ? this.aXYSYCVY.getString(LksRT6.chat_business_profile) : null, false, false, false, false, null, null, null, null, null, false, null, null, 67092480, null);
                default:
                    return null;
            }
        }
        return coroutine_suspended;
    }

    public final void q1ORKN(String str, String str2) {
    }
}
