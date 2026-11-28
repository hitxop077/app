package com.paytm.android.chat.data;

import B2.GroupsCoverImage;
import android.content.res.Resources;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.paytm.android.chat.utils.AppUtilKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;
import p217h2.BusinessTagConfig;
import p217h2.ChannelPayStatusFilter;
import p217h2.ChannelsMaxRefresh;
import p217h2.ChatHeadBusinessTagConfig;
import p217h2.ChatReminderButtonConfig;
import p217h2.CollectAndIntentNoteConfig;
import p217h2.FraudReportDetails;
import p217h2.GoToBusinessAcConfig;
import p217h2.GroupH5Config;
import p217h2.HomeTabFilter;
import p217h2.InviteUserToGroupViaLinkConfig;
import p217h2.ReferAndEarnWidgetConfig;
import p217h2.ShareSplitFilter;
import p217h2.SplitEligibility;
import p217h2.TaggingSendbirdConfig;
import p217h2.TransferCardsConfiguration;
import p217h2.VerifiedTickConfig;
import p248i2.EventFluxFilterItem;
import p248i2.EventFluxVersionConfigItem;
import p248i2.EventFluxVersionFilter;
import p371m2.MapperSeedingConfigV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ChatConfigStoreImpl implements com.paytm.android.chat.data.MY3jR {
    public final Lazy aB0u11;
    public final Lazy aNB31q;
    public final Resources aXYSYCVY;
    public final Lazy ajI4U;
    public final Lazy akPTh9t;
    public final Lazy asrpyB;
    public final Lazy ax4dV;
    public final Lazy bJd1xA;
    public final Lazy baBvqf;
    public final Lazy bsO5Vo;
    public final Lazy bzHsCEa;
    public final Lazy c1pvtY;
    public final Lazy cNOKsX;
    public final Lazy cSo0B;
    public final Lazy ceTXybVl;
    public final Lazy cn2fu;
    public final Lazy d3penA;
    public final Lazy dUI84;
    public final Lazy dhljW;
    public final Lazy e13FQ6;
    public final Lazy eImdmIyv;
    public final kotlinx.coroutines.UjGBKKw eLbhX59K;
    public final Lazy eTQUrp;
    public final Lazy egsKh;
    public final Lazy elpzZmY;
    public final p134eb.MY3jR eszJ2B0a;
    public final Lazy f4bPf;
    public final Lazy fIz14cTt;
    public final Lazy fk0tr;
    public final Lazy gA0EO;
    public final Lazy gGesuy64;
    public final Lazy gOqrBax;
    public final Lazy gbFHS2;
    public final Lazy h50zL1N;
    public final Lazy hFmLjv;
    public final Lazy hOK23P5;
    public final Lazy htsFy;
    public final Lazy iQPti;
    public final Lazy ivfTYNl;
    public final Lazy ixFdeR;
    public final Lazy jAM6dcNA;
    public final Lazy jNLC3lHE;
    public final Lazy jQ1un5PA;
    public final Lazy jdF33N;
    public final Lazy jwHWK;
    public final Lazy k1RnCK1W;
    public final Lazy k85yoboL;
    public final Lazy kOOHmYh;
    public final Lazy m7KrVcu;
    public final Lazy mK94T;
    public final Lazy mTWLV;
    public final Lazy myMyVU;
    public final Lazy n84TFkA9;
    public final Lazy nCkWf;
    public final Lazy nZaGFW;
    public final Lazy nyeBEo;
    public final Lazy o2Yc6s8;
    public final Lazy oFBLnx7;
    public final Lazy oG3PNj;
    public final Lazy oZ7qYn;
    public final Lazy oZuW0;
    public final Lazy oqgjooY;
    public final Lazy osx7Pl0E;
    public final Lazy oyaOvpOs;
    public final Lazy pGHyP;
    public final Lazy pIeOLUO0;
    public final Lazy pXVfQS;
    public final Lazy pfHToxF;
    public final Lazy pjLCAo;
    public final Lazy pv6OM;
    public final Lazy pwNLHN6;
    public final Lazy q1ORKN;
    public final Lazy qCP0O;
    public final Lazy qLLw0g;
    public final Lazy r5PETn;
    public final Lazy rCZ0V;
    public final Lazy rD35B;
    public final Lazy rE2D9ww;
    public final Lazy rJCQt16;
    public final Lazy rjljd6i;
    public final Lazy rrOpSI;
    public final Lazy rtsRj;
    public final Lazy rxiMtKDl;
    public final Lazy sMxPLer;
    public final Lazy sVizei;
    public final Lazy sgCXktTD;
    public final Lazy sgXstV;
    public final Lazy supclA;
    public final Lazy sxIF4R1;
    public final Lazy tV9jQB5;
    public final Lazy u4hrVG5i;
    public final Lazy uTIfLNK0;
    public final Lazy uYRSwDm;
    public final Lazy wZvYQ;
    public final Lazy wtGiK9b;
    public final Lazy xAepMXB;
    public final Lazy yRhi0ouT;
    public final Lazy ydGaB1bU;
    public final Lazy yeAakhkZ;
    public final Lazy yiLiUsMh;
    public final Lazy yxejkub;
    public final Lazy z3luKc;
    public final kotlinx.coroutines.QLaNltKD zDWsfFRp;
    public final Lazy zPJpxWz;
    public final Lazy zgyCN88q;
    public final Lazy zlPyDfl;
    public static final MY3jR wzitIAJ8 = new MY3jR(null);
    public static final int g6RGH0 = 8;
    public static final String bYzRfh = "ChatConfigStoreImpl";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = ChatConfigStoreImpl.this.new AAnYcst(continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ChatConfigStoreImpl chatConfigStoreImpl = ChatConfigStoreImpl.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                chatConfigStoreImpl.egsKh();
                chatConfigStoreImpl.r5PETn();
                chatConfigStoreImpl.bJd1xA();
                chatConfigStoreImpl.aXYSYCVY();
                chatConfigStoreImpl.supclA();
                chatConfigStoreImpl.oyaOvpOs();
                Result.m429constructorimpl(chatConfigStoreImpl.ajI4U());
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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

    public ChatConfigStoreImpl(p134eb.MY3jR communicator, Resources resources, kotlinx.coroutines.UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = communicator;
        this.aXYSYCVY = resources;
        this.eLbhX59K = ioDispatcher;
        this.zDWsfFRp = kotlinx.coroutines.YcaGN.eszJ2B0a(ioDispatcher);
        this.ivfTYNl = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(ChatConfigStoreImpl.smw6jwGK(this.njNibPNp));
            }
        });
        this.osx7Pl0E = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(ChatConfigStoreImpl.sgsBv(this.njNibPNp));
            }
        });
        this.dUI84 = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.AXWzg4r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.ytgMq(this.njNibPNp);
            }
        });
        this.oZ7qYn = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.ZKBAd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(ChatConfigStoreImpl.rJf1uA1G(this.njNibPNp));
            }
        });
        this.rjljd6i = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.CWlPQz9u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.dqdxF(this.njNibPNp);
            }
        });
        this.zPJpxWz = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.Db8eU7XV
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(ChatConfigStoreImpl.neHFWC(this.njNibPNp));
            }
        });
        this.qLLw0g = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.BcXKTU
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(ChatConfigStoreImpl.hob1ko(this.njNibPNp));
            }
        });
        this.q1ORKN = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.IvVqPzQ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(ChatConfigStoreImpl.gW1Jxr(this.njNibPNp));
            }
        });
        this.uTIfLNK0 = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.F2eIDhA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(ChatConfigStoreImpl.jeZdGEk(this.njNibPNp));
            }
        });
        this.uYRSwDm = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(ChatConfigStoreImpl.eeLOeo0r(this.njNibPNp));
            }
        });
        this.yxejkub = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.I1KGSb0S
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(ChatConfigStoreImpl.nDrscDv(this.njNibPNp));
            }
        });
        this.mTWLV = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.ECK8f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ChatConfigStoreImpl.fdmP9GD(this.njNibPNp));
            }
        });
        this.rJCQt16 = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.CuakH3s9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ChatConfigStoreImpl.jHZuq(this.njNibPNp));
            }
        });
        this.jAM6dcNA = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.Wg91SLQ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(ChatConfigStoreImpl.yTRok27e(this.njNibPNp));
            }
        });
        this.rtsRj = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.IDClkQ0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ChatConfigStoreImpl.p7HVIC(this.njNibPNp));
            }
        });
        this.oyaOvpOs = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.XaeRKn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(ChatConfigStoreImpl.hLnhOuCL(this.njNibPNp));
            }
        });
        this.n84TFkA9 = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.S104V
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.bxY7oY(this.njNibPNp);
            }
        });
        this.bsO5Vo = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.hvhb3(this.njNibPNp);
            }
        });
        this.sMxPLer = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.jbLylZb7(this.njNibPNp);
            }
        });
        this.c1pvtY = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.x2wCHV(this.njNibPNp);
            }
        });
        this.eImdmIyv = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.i79wcYC(this.njNibPNp);
            }
        });
        this.mK94T = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.cOkM2(this.njNibPNp);
            }
        });
        this.eTQUrp = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.Lx1jI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.xnFvJEz(this.njNibPNp);
            }
        });
        this.nyeBEo = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.Bv3FS
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.pVONR3(this.njNibPNp);
            }
        });
        this.wtGiK9b = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.VVpVRy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.ovlLw(this.njNibPNp);
            }
        });
        this.jdF33N = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.ewis9(this.njNibPNp);
            }
        });
        this.gA0EO = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.VI3TfJlk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.f65E22u(this.njNibPNp);
            }
        });
        this.fk0tr = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.Gyx10a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.sjlceay(this.njNibPNp);
            }
        });
        this.z3luKc = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.NUIvmoc
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.mam7B(this.njNibPNp);
            }
        });
        this.egsKh = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.O5Z56VT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.um2Aw(this.njNibPNp);
            }
        });
        this.ceTXybVl = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.JmXmcSi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.lw3QOa(this.njNibPNp);
            }
        });
        this.d3penA = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.cC1u7(this.njNibPNp);
            }
        });
        this.f4bPf = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.XR9Xco
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.kbvYIwF(this.njNibPNp);
            }
        });
        this.myMyVU = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.H8UuVVi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.z4RQA(this.njNibPNp);
            }
        });
        this.sgXstV = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.LksRT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.ahGz5t(this.njNibPNp);
            }
        });
        this.ydGaB1bU = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.IMpOqqn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.sisiEl(this.njNibPNp);
            }
        });
        this.aNB31q = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.PGzD6265
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.gQqCm(this.njNibPNp);
            }
        });
        this.fIz14cTt = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.AliKj1I
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.vvJ24K(this.njNibPNp);
            }
        });
        this.sVizei = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.ItX6BnZf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.qIyFhFZs(this.njNibPNp);
            }
        });
        this.m7KrVcu = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.GMtmhHQ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.gSaZIdj(this.njNibPNp);
            }
        });
        this.rrOpSI = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.EY5bX
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.bx8pGa(this.njNibPNp);
            }
        });
        this.hOK23P5 = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.Qq2TyU2J
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.lOS5q(this.njNibPNp);
            }
        });
        this.yiLiUsMh = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.AfGFIA
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.tsmgBj0M(this.njNibPNp);
            }
        });
        this.gOqrBax = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.RNKsLmd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.c8t6q(this.njNibPNp);
            }
        });
        this.bzHsCEa = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.UjGBKKw
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.wbdsoq(this.njNibPNp);
            }
        });
        this.jNLC3lHE = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.QChIE25g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.cSLNcU(this.njNibPNp);
            }
        });
        this.kOOHmYh = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.UvR31Td
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.pz7TsV(this.njNibPNp);
            }
        });
        this.wZvYQ = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.O0DWnU
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.yFlnvGrD(this.njNibPNp);
            }
        });
        this.akPTh9t = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.QLaNltKD
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.aVvcBYIN(this.njNibPNp);
            }
        });
        this.oqgjooY = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.YcaGN
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.uahdTd(this.njNibPNp);
            }
        });
        this.htsFy = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.BgOcqi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.kD6QDVn(this.njNibPNp);
            }
        });
        this.dhljW = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.FsJiNjAN
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.m9CVKvQy(this.njNibPNp);
            }
        });
        this.pXVfQS = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.Kuh1mAB7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.c7h0nDNJ(this.njNibPNp);
            }
        });
        this.baBvqf = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.ZTkvew3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.njNibPNp(this.njNibPNp);
            }
        });
        this.zlPyDfl = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.ZQB7k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.zigsCJW(this.njNibPNp);
            }
        });
        this.oFBLnx7 = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.AL02fFI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.pOWyalWZ(this.njNibPNp);
            }
        });
        this.gbFHS2 = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.VX4rr
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.i2VlO(this.njNibPNp);
            }
        });
        this.supclA = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.ZnYtB8l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.xAtQNfA(this.njNibPNp);
            }
        });
        this.cn2fu = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.DrXCNOo9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.iAHTCl(this.njNibPNp);
            }
        });
        this.qCP0O = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.B7egvu
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.sRtu3PUY(this.njNibPNp);
            }
        });
        this.e13FQ6 = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.TPlO3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ChatConfigStoreImpl.p9kPGd(this.njNibPNp));
            }
        });
        this.ajI4U = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.Q5YIo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ChatConfigStoreImpl.mVyDwN(this.njNibPNp));
            }
        });
        this.yRhi0ouT = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.IJQvNt
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ChatConfigStoreImpl.xINpNt2d(this.njNibPNp));
            }
        });
        this.iQPti = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.D4KLUvX
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ChatConfigStoreImpl.l7N8t(this.njNibPNp));
            }
        });
        this.rCZ0V = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.KpPYc30
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ChatConfigStoreImpl.vo5p9AUA(this.njNibPNp));
            }
        });
        this.pGHyP = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.FtRxP0tp
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ChatConfigStoreImpl.jZtQfzH(this.njNibPNp));
            }
        });
        this.zgyCN88q = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.PNhZ1c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.quq9gmL(this.njNibPNp);
            }
        });
        this.ax4dV = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.VaiTyLF
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ChatConfigStoreImpl.zYD7SXW6(this.njNibPNp));
            }
        });
        this.asrpyB = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.ROakya
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ChatConfigStoreImpl.vOPeUOp(this.njNibPNp));
            }
        });
        this.k1RnCK1W = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.CPitRVD
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.gmzPK(this.njNibPNp);
            }
        });
        this.pIeOLUO0 = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.AjKBk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.d1Kf5(this.njNibPNp);
            }
        });
        this.cNOKsX = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.ZIAa4n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.mVdmkF(this.njNibPNp);
            }
        });
        this.u4hrVG5i = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.FjjWA4N
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.rjEcYLh(this.njNibPNp);
            }
        });
        this.aB0u11 = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.Ctz0A
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.b1ka9(this.njNibPNp);
            }
        });
        this.sgCXktTD = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.OhhnIqrf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.fRUMnd(this.njNibPNp);
            }
        });
        this.pv6OM = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.MCUSO
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.vskcqLTQ(this.njNibPNp);
            }
        });
        this.nZaGFW = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.HUwff
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.ioVdxLDA(this.njNibPNp);
            }
        });
        this.rE2D9ww = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.LzHtV
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.ca3iT(this.njNibPNp);
            }
        });
        this.oG3PNj = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.ANa7XE
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.ziEMq(this.njNibPNp);
            }
        });
        this.gGesuy64 = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.CpUzy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.e6rmnLZn(this.njNibPNp);
            }
        });
        this.jwHWK = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.PI2oT3rO
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.w3z30k(this.njNibPNp);
            }
        });
        this.r5PETn = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.IGmZk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.wAaBOFLE(this.njNibPNp);
            }
        });
        this.pfHToxF = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.FtzTzIH2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.nMgzJAb(this.njNibPNp);
            }
        });
        this.o2Yc6s8 = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.HUx1xD
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.roOlr(this.njNibPNp);
            }
        });
        this.cSo0B = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.HTDmd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.rq4qoQ(this.njNibPNp);
            }
        });
        this.bJd1xA = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.GJpNs6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.pdXyh7Bq(this.njNibPNp);
            }
        });
        this.oZuW0 = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.EfnyevO
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.ldrPnFf5(this.njNibPNp);
            }
        });
        this.rD35B = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.FOuNY
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.puVo4fuE(this.njNibPNp);
            }
        });
        this.pwNLHN6 = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.C7hy1o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.cD2sVQK(this.njNibPNp);
            }
        });
        this.h50zL1N = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.MNBnd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.vZVj6pRS(this.njNibPNp);
            }
        });
        this.xAepMXB = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.CadWAic
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.lyNDS(this.njNibPNp);
            }
        });
        this.tV9jQB5 = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.MkXy0K3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.adXMZ(this.njNibPNp);
            }
        });
        this.sxIF4R1 = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.B7jyquGm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.sTQ00MK(this.njNibPNp);
            }
        });
        this.hFmLjv = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.IGWlX
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.iu8f9oI(this.njNibPNp);
            }
        });
        this.elpzZmY = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.Wl27nX2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.dNE3s(this.njNibPNp);
            }
        });
        this.rxiMtKDl = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.Sk4GIh
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.mHsPVeZ1(this.njNibPNp);
            }
        });
        this.jQ1un5PA = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.UhFXwfhx
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.nimiGA(this.njNibPNp);
            }
        });
        this.k85yoboL = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.OTtpwH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.csdTuPIG(this.njNibPNp);
            }
        });
        this.pjLCAo = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.QeEV5ji
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.fgJ48(this.njNibPNp);
            }
        });
        this.ixFdeR = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.hE6Cgm(this.njNibPNp);
            }
        });
        this.yeAakhkZ = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.U080F
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.dPwO8aR(this.njNibPNp);
            }
        });
        this.nCkWf = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.data.RkdvoZ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatConfigStoreImpl.bBHqyf(this.njNibPNp);
            }
        });
    }

    public static final EventFluxFilterItem aVvcBYIN(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object objM429constructorimpl;
        EventFluxFilterItem eventFluxFilterItemCopy$default;
        try {
            Result.Companion companion = Result.INSTANCE;
            EventFluxFilterItem eventFluxFilterItem = (EventFluxFilterItem) chatConfigStoreImpl.dalcauvV(new TypeToken<EventFluxFilterItem>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$eventFluxFilter_delegate$lambda$55$lambda$53$$inlined$getObjectOrNull$default$1
            }, "chat_eventFluxFilterConfigV1", null);
            if (eventFluxFilterItem == null) {
                eventFluxFilterItemCopy$default = null;
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int i10 = 0;
                for (Object obj : eventFluxFilterItem.getChannelTypes()) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    linkedHashMap.put((String) obj, Integer.valueOf(i10));
                    i10 = i11;
                }
                eventFluxFilterItemCopy$default = EventFluxFilterItem.copy$default(eventFluxFilterItem, null, 0, false, 0, 0L, null, linkedHashMap, 63, null);
            }
            objM429constructorimpl = Result.m429constructorimpl(eventFluxFilterItemCopy$default);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
        return (EventFluxFilterItem) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
    }

    public static final p371m2.MY3jR adXMZ(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object mY3jR = new p371m2.MY3jR("1", "paytmmp://mini-app?aId=bf0fde1e742c426bbaacadab0e33b09e&data=eyJzcGFyYW1zIjp7ImNhblB1bGxEb3duIjpmYWxzZSwic2hvd1RpdGxlQmFyIjpmYWxzZX0sInBhdGgiOiIvIy9tdC91cGktbWFwcGVyIn0=", "https://paytmfirstchat-animation.paytm.com/chat/prod/images/2024/6/upi_number_banner.png");
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<p371m2.MY3jR>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$mapperMessageInfo_delegate$lambda$104$$inlined$getObjectElseDefault$default$1
        }, "mprInfoConf", null);
        if (objDalcauvV != null) {
            mY3jR = objDalcauvV;
        }
        return (p371m2.MY3jR) mY3jR;
    }

    public static final String ahGz5t(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.jU0WYe("daakBulkUrl", StringsKt.contains$default((CharSequence) ((com.paytm.android.chat.AAnYcst) chatConfigStoreImpl.eszJ2B0a.get()).getBuildType(), (CharSequence) SDKConstants.KEY_STAGING_API, false, 2, (Object) null) ? "https://digitalapiproxy-staging.paytm.com/daak/v1/channel/list" : "https://digitalapiproxy.paytm.com/daak/v1/channel/list");
    }

    public static final ChatHeadBusinessTagConfig b1ka9(ChatConfigStoreImpl chatConfigStoreImpl) {
        return (ChatHeadBusinessTagConfig) chatConfigStoreImpl.dalcauvV(new TypeToken<ChatHeadBusinessTagConfig>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$chatHeadBusinessTagConfig_delegate$lambda$81$$inlined$getObjectOrNull$default$1
        }, "chat_headBusinessTagConfig_Android", null);
    }

    public static final List bBHqyf(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object objListOf = CollectionsKt.listOf((Object[]) new String[]{"p2p::group", "p2c::vertical", "p2c::mini_app", "p2c::brand", "p2c::mnotif"});
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<List<? extends String>>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$unSupportedCustomTypesForFavourites_delegate$lambda$114$$inlined$getObjectElseDefault$default$1
        }, "chat_unSupportedCTForFav", null);
        if (objDalcauvV != null) {
            objListOf = objDalcauvV;
        }
        return (List) objListOf;
    }

    public static final GroupsCoverImage bx8pGa(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object groupsCoverImage = new GroupsCoverImage(null, null, null, 7, null);
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<GroupsCoverImage>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$groupCoverImages_delegate$lambda$40$$inlined$getObjectElseDefault$default$1
        }, "chat_groupsDP", null);
        if (objDalcauvV != null) {
            groupsCoverImage = objDalcauvV;
        }
        return (GroupsCoverImage) groupsCoverImage;
    }

    public static final String bxY7oY(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.jU0WYe("chat_visit_store_cta", "paytmmp://nearbuy?h5_url=https://mystore.paytmstores.com/store/{store_id}");
    }

    public static final List c7h0nDNJ(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object objEmptyList = CollectionsKt.emptyList();
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<List<? extends String>>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$payAgainCtaVisibilityCustomTypes_delegate$lambda$60$$inlined$getObjectElseDefault$default$1
        }, "chat_payAgainCtaVisibilityCustomTypes", null);
        if (objDalcauvV != null) {
            objEmptyList = objDalcauvV;
        }
        return (List) objEmptyList;
    }

    public static final List c8t6q(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object objEmptyList = CollectionsKt.emptyList();
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<List<? extends String>>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$chatCtaOnProfileCustomTypes_delegate$lambda$43$$inlined$getObjectElseDefault$default$1
        }, "chat_profileChatCTA", null);
        if (objDalcauvV != null) {
            objEmptyList = objDalcauvV;
        }
        return (List) objEmptyList;
    }

    public static final String cC1u7(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.jU0WYe("daakBatchUrl", StringsKt.contains$default((CharSequence) ((com.paytm.android.chat.AAnYcst) chatConfigStoreImpl.eszJ2B0a.get()).getBuildType(), (CharSequence) SDKConstants.KEY_STAGING_API, false, 2, (Object) null) ? "https://digitalapiproxy-staging.paytm.com/daak/v1/channel/batch" : "https://digitalapiproxy.paytm.com/daak/v1/channel/batch");
    }

    public static final p217h2.AliKj1I cD2sVQK(ChatConfigStoreImpl chatConfigStoreImpl) {
        Boolean bool = Boolean.TRUE;
        Object aliKj1I = new p217h2.AliKj1I(bool, "This contact can't accept UPI payments on their phone number", "chat_mapper_invite_note_desc", bool, "chat_mapper_invite_note_cta", "Invite them to link UPI number", "Hey, I'm using Paytm for payments, recharges, shopping & more. Join me & get ₹50 cashback on your first payment. Click here to download: \n \n https://p.paytm.me/xCTH/mqkrfmzd", "https://assetscdn1.paytm.com/images/catalog/view_item/1715174419810.png");
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<p217h2.AliKj1I>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$mapperInviteNoteConfig_delegate$lambda$101$$inlined$getObjectElseDefault$default$1
        }, "chat_mapperInvite_note_android", null);
        if (objDalcauvV != null) {
            aliKj1I = objDalcauvV;
        }
        return (p217h2.AliKj1I) aliKj1I;
    }

    public static final String cOkM2(ChatConfigStoreImpl chatConfigStoreImpl) {
        String string = chatConfigStoreImpl.aXYSYCVY.getString(com.paytm.android.chat.LksRT6.chat_app_update_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return chatConfigStoreImpl.jU0WYe("chatAndroidUpdateTitle", string);
    }

    public static final E2.MY3jR cSLNcU(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<JsonObject>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$changeLogInAppNotificationConfig_delegate$lambda$48$lambda$47$$inlined$getObjectOrNull$default$1
            }, "chat_InAppNotifications", null);
            Intrinsics.checkNotNull(objDalcauvV);
            JsonObject jsonObject = (JsonObject) objDalcauvV;
            JsonArray asJsonArray = jsonObject.get("channelType").getAsJsonArray();
            Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(asJsonArray, 10));
            Iterator<JsonElement> it2 = asJsonArray.iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next().getAsString());
            }
            JsonArray asJsonArray2 = jsonObject.get("messageType").getAsJsonArray();
            Intrinsics.checkNotNullExpressionValue(asJsonArray2, "getAsJsonArray(...)");
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(asJsonArray2, 10));
            Iterator<JsonElement> it3 = asJsonArray2.iterator();
            while (it3.hasNext()) {
                arrayList2.add(it3.next().getAsString());
            }
            objM429constructorimpl = Result.m429constructorimpl(new E2.MY3jR(arrayList, arrayList2, TimeUnit.SECONDS.toMillis(jsonObject.get("pushDelay").getAsLong()), jsonObject.get("unreadMessageMaxCount").getAsInt(), jsonObject.get("rollOutPercent").getAsInt()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return (E2.MY3jR) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
    }

    public static final p217h2.Lx1jI ca3iT(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object lx1jI = new p217h2.Lx1jI(Boolean.TRUE, CollectionsKt.listOf((Object[]) new String[]{"p2c::vertical", "p2c::self_transfer"}));
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<p217h2.Lx1jI>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$twoLineChannelTitleConfig_delegate$lambda$88$$inlined$getObjectElseDefault$default$1
        }, "chat_twoLineChannelTitle_Android", null);
        if (objDalcauvV != null) {
            lx1jI = objDalcauvV;
        }
        return (p217h2.Lx1jI) lx1jI;
    }

    public static final List csdTuPIG(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object objListOf = CollectionsKt.listOf((Object[]) new String[]{ChannelCustomType.Types.P2P.USER, ChannelCustomType.Types.P2P.MERCHANT, ChannelCustomType.Types.P2BK.BANK, ChannelCustomType.Types.P2C.VPA, ChannelCustomType.Types.P2C.VPAM, "p2c::merchant", ChannelCustomType.Types.P2C.STORE, "p2c::self_transfer"});
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<List<? extends String>>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$messagesFromUTHCustomTypes_delegate$lambda$110$$inlined$getObjectElseDefault$default$1
        }, "chat_messagesFromUthCustomTypes", null);
        if (objDalcauvV != null) {
            objListOf = objDalcauvV;
        }
        return (List) objListOf;
    }

    public static final p217h2.RNKsLmd d1Kf5(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object rNKsLmd = new p217h2.RNKsLmd(Boolean.TRUE, 12);
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<p217h2.RNKsLmd>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$olderPaymentCardConfig_delegate$lambda$78$$inlined$getObjectElseDefault$default$1
        }, "chat_oldPaymentCardConfig_Android", null);
        if (objDalcauvV != null) {
            rNKsLmd = objDalcauvV;
        }
        return (p217h2.RNKsLmd) rNKsLmd;
    }

    public static final p217h2.ZTkvew3 dNE3s(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object zTkvew3 = new p217h2.ZTkvew3(Boolean.TRUE);
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<p217h2.ZTkvew3>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$splitCreationViaMLPConfig_delegate$lambda$107$$inlined$getObjectElseDefault$default$1
        }, "split_creation_via_mlp_config", null);
        if (objDalcauvV != null) {
            zTkvew3 = objDalcauvV;
        }
        return (p217h2.ZTkvew3) zTkvew3;
    }

    public static final GroupH5Config dPwO8aR(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object groupH5Config = new GroupH5Config("https://webappsstatic.paytm.com/tessera/split-bills", "https://webappsstatic.paytm.com/tessera/group-view", "00a501d31c2f4cafa62135b4ca59b00d");
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<GroupH5Config>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$groupH5Config_delegate$lambda$113$$inlined$getObjectElseDefault$default$1
        }, "chatGrpH5Config", null);
        if (objDalcauvV != null) {
            groupH5Config = objDalcauvV;
        }
        return (GroupH5Config) groupH5Config;
    }

    public static final Long dqdxF(ChatConfigStoreImpl chatConfigStoreImpl) {
        String strEexffCIX = chatConfigStoreImpl.eexffCIX("chat_offline_cutoff_time", null);
        if (strEexffCIX != null) {
            return StringsKt.toLongOrNull(strEexffCIX);
        }
        return null;
    }

    public static final p217h2.LNd998w e6rmnLZn(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object lNd998w = new p217h2.LNd998w(Boolean.TRUE, Boolean.FALSE);
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<p217h2.LNd998w>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$bankDetailsConfig_delegate$lambda$90$$inlined$getObjectElseDefault$default$1
        }, "chat_displayaccountdetails_Android", null);
        if (objDalcauvV != null) {
            lNd998w = objDalcauvV;
        }
        return (p217h2.LNd998w) lNd998w;
    }

    public static final int eeLOeo0r(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.vX83xAS8("chat_accumulator_limit_android", 200);
    }

    public static final String ewis9(ChatConfigStoreImpl chatConfigStoreImpl) {
        String string = chatConfigStoreImpl.aXYSYCVY.getString(com.paytm.android.chat.LksRT6.chat_update_offline_fallback_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return chatConfigStoreImpl.jU0WYe("chatAndroidFallbackMessage", string);
    }

    public static final String f65E22u(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.jU0WYe("chat_groupProfile_userType", "");
    }

    public static final Map fRUMnd(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object objM429constructorimpl;
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("default", CollectionsKt.listOf((Object[]) new String[]{"0", "1", "2", "3"})));
        try {
            Result.Companion companion = Result.INSTANCE;
            Map linkedHashMap = new LinkedHashMap();
            JsonObject jsonObject = (JsonObject) chatConfigStoreImpl.dalcauvV(new TypeToken<JsonObject>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$payStatusPriorityConfig_delegate$lambda$85$lambda$84$$inlined$getObjectOrNull$default$1
            }, "chat_payStatusPriority_Android_vT", null);
            if (jsonObject != null && (setEntrySet = jsonObject.entrySet()) != null) {
                Iterator<T> it2 = setEntrySet.iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    Object key = entry.getKey();
                    JsonArray asJsonArray = ((JsonElement) entry.getValue()).getAsJsonArray();
                    Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(asJsonArray, 10));
                    Iterator<JsonElement> it3 = asJsonArray.iterator();
                    while (it3.hasNext()) {
                        arrayList.add(it3.next().getAsString());
                    }
                    linkedHashMap.put(key, arrayList);
                }
            }
            if (linkedHashMap.isEmpty()) {
                linkedHashMap = mapMutableMapOf;
            }
            objM429constructorimpl = Result.m429constructorimpl(linkedHashMap);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Map map = (Map) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        return map == null ? mapMutableMapOf : map;
    }

    public static final boolean fdmP9GD(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.bJqVw("chat_showSentSplitNotification", false);
    }

    public static final p217h2.ItX6BnZf fgJ48(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object itX6BnZf = new p217h2.ItX6BnZf(Boolean.TRUE, "paytmmp://contactus", 1095);
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<p217h2.ItX6BnZf>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$maxHistoryNoteConfig_delegate$lambda$111$$inlined$getObjectElseDefault$default$1
        }, "maxHistoryNoteConfig", null);
        if (objDalcauvV != null) {
            itX6BnZf = objDalcauvV;
        }
        return (p217h2.ItX6BnZf) itX6BnZf;
    }

    public static final String gQqCm(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.eexffCIX("chat_getHelpDL", null);
    }

    public static final FraudReportDetails gSaZIdj(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object fraudReportDetails = new FraudReportDetails(null, null, 3, null);
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<FraudReportDetails>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$fraudReportDetails_delegate$lambda$39$$inlined$getObjectElseDefault$default$1
        }, "chat_reportFraud_Android", null);
        if (objDalcauvV != null) {
            fraudReportDetails = objDalcauvV;
        }
        return (FraudReportDetails) fraudReportDetails;
    }

    public static final int gW1Jxr(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.vX83xAS8(ScanPayGtmKeys.CHAT_MAX_CHANNEL_PINNED_COUNT_ANDROID, 5);
    }

    public static final GoToBusinessAcConfig gmzPK(ChatConfigStoreImpl chatConfigStoreImpl) {
        Boolean bool = Boolean.TRUE;
        Object goToBusinessAcConfig = new GoToBusinessAcConfig(bool, bool, "chat_business_widget_text_key", "chat_business_widget_cta_key", "All payments to this merchant go to their Registered Business A/c", "Go to Business A/c");
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<GoToBusinessAcConfig>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$showBusinessAcNote_delegate$lambda$77$$inlined$getObjectElseDefault$default$1
        }, "chat_show_business_widget_on_p2p_chat_vT_Android", null);
        if (objDalcauvV != null) {
            goToBusinessAcConfig = objDalcauvV;
        }
        return (GoToBusinessAcConfig) goToBusinessAcConfig;
    }

    public static final ReferAndEarnWidgetConfig hE6Cgm(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object referAndEarnWidgetConfig = new ReferAndEarnWidgetConfig(Boolean.TRUE, "paytmmp://referral?tag=referral_all&flow=new&group=GLOBAL&sfname=https://storefront.paytm.com/v2/h/refer-and-earn&utm_source=chatchannel");
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<ReferAndEarnWidgetConfig>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$referAndEarnWidgetConfig_delegate$lambda$112$$inlined$getObjectElseDefault$default$1
        }, "chatReferWidgetConfig", null);
        if (objDalcauvV != null) {
            referAndEarnWidgetConfig = objDalcauvV;
        }
        return (ReferAndEarnWidgetConfig) referAndEarnWidgetConfig;
    }

    public static final int hLnhOuCL(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.vX83xAS8("chatChannelIdentifierDays", 1095);
    }

    public static final int hob1ko(ChatConfigStoreImpl chatConfigStoreImpl) {
        Integer intOrNull = StringsKt.toIntOrNull(chatConfigStoreImpl.jU0WYe("chat_noOfChannelsAllowedToSelectToShare", "5"));
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 5;
    }

    public static final String hvhb3(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.jU0WYe("chat_local_txn_deeplink", "paytmmp://cash_wallet?featuretype=cash_ledger&tab=payment_history&id={{id}}&streamSource={{source}}&openSource=Chat");
    }

    public static final TaggingSendbirdConfig i2VlO(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object taggingSendbirdConfig = new TaggingSendbirdConfig(null, null, 3, null);
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<TaggingSendbirdConfig>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$taggingSendbirdCharCount_delegate$lambda$64$$inlined$getObjectElseDefault$default$1
        }, "chat_sendbirdCharCount", null);
        if (objDalcauvV != null) {
            taggingSendbirdConfig = objDalcauvV;
        }
        return (TaggingSendbirdConfig) taggingSendbirdConfig;
    }

    public static final String i79wcYC(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.jU0WYe("chat_local_sender_pending_preview", "Your payment of ₹{replace} is pending");
    }

    public static final p217h2.ZKBAd iAHTCl(ChatConfigStoreImpl chatConfigStoreImpl) {
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{ChannelCustomType.Types.P2C.STORE, "p2c::vertical"});
        Boolean bool = Boolean.TRUE;
        Object zKBAd = new p217h2.ZKBAd(bool, bool, bool, Boolean.FALSE, bool, bool, listListOf, bool, bool, bool, bool, bool, bool);
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<p217h2.ZKBAd>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$messageListOnboardingConfig_delegate$lambda$66$$inlined$getObjectElseDefault$default$1
        }, "chat_mlOnboardingConfig_Android", null);
        if (objDalcauvV != null) {
            zKBAd = objDalcauvV;
        }
        return (p217h2.ZKBAd) zKBAd;
    }

    public static final p217h2.AfGFIA ioVdxLDA(ChatConfigStoreImpl chatConfigStoreImpl) {
        Boolean bool = Boolean.TRUE;
        Object afGFIA = new p217h2.AfGFIA(bool, Boolean.FALSE, bool);
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<p217h2.AfGFIA>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$offlineCardConfig_delegate$lambda$87$$inlined$getObjectElseDefault$default$1
        }, "chat_offlineCardConfig_Android", null);
        if (objDalcauvV != null) {
            afGFIA = objDalcauvV;
        }
        return (p217h2.AfGFIA) afGFIA;
    }

    public static final p217h2.W7Cnq5 iu8f9oI(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object w7Cnq5 = new p217h2.W7Cnq5(CollectionsKt.listOf(ChannelCustomType.Types.P2BK.BANK), 1, 1, 100, Boolean.TRUE);
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<p217h2.W7Cnq5>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$fishnetChannelConfig_delegate$lambda$106$$inlined$getObjectElseDefault$default$1
        }, "chat_channel_fishnet_config_android", null);
        if (objDalcauvV != null) {
            w7Cnq5 = objDalcauvV;
        }
        return (p217h2.W7Cnq5) w7Cnq5;
    }

    public static final boolean jHZuq(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.bJqVw("chat_EnableRecoLogging_Android", false);
    }

    public static final boolean jZtQfzH(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.bJqVw("chat_oc234_masking_enabled_v2", false);
    }

    public static final String jbLylZb7(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.jU0WYe("chat_local_sender_preview_v2", "{replace} Sent");
    }

    public static final long jeZdGEk(ChatConfigStoreImpl chatConfigStoreImpl) {
        Long longOrNull;
        String strEexffCIX = chatConfigStoreImpl.eexffCIX("chat_getUserInfoShortTTL_android", "180000");
        if (strEexffCIX == null || (longOrNull = StringsKt.toLongOrNull(strEexffCIX)) == null) {
            return 180000L;
        }
        return longOrNull.longValue();
    }

    public static final ChannelPayStatusFilter kD6QDVn(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object channelPayStatusFilter = new ChannelPayStatusFilter(2, CollectionsKt.listOf((Object[]) new String[]{ChannelCustomType.Types.P2P.USER, ChannelCustomType.Types.P2P.MERCHANT, "p2c::vertical", ChannelCustomType.Types.P2BK.BANK, ChannelCustomType.Types.P2C.VPA, "p2c::mini_app", "p2p::self", "p2p::group", "p2c::self_transfer"}), CollectionsKt.listOf(0), true);
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<ChannelPayStatusFilter>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$channelPayStatusFilter_delegate$lambda$58$$inlined$getObjectElseDefault$default$1
        }, "chat_nonPayChannelVisibility_vT2", null);
        if (objDalcauvV != null) {
            channelPayStatusFilter = objDalcauvV;
        }
        return (ChannelPayStatusFilter) channelPayStatusFilter;
    }

    public static final String kbvYIwF(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.jU0WYe("chatRnUrl", StringsKt.contains$default((CharSequence) ((com.paytm.android.chat.AAnYcst) chatConfigStoreImpl.eszJ2B0a.get()).getBuildType(), (CharSequence) SDKConstants.KEY_STAGING_API, false, 2, (Object) null) ? "https://digitalapiproxy-staging.paytm.com/pcchat/v1/api/user/registerNotify" : "https://digitalapiproxy.paytm.com/pcchat/v1/api/user/registerNotify");
    }

    public static final boolean l7N8t(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object objEmptyMap = MapsKt.emptyMap();
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<Map<String, ? extends Object>>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$chatRecentLongPressEnabled_delegate$lambda$71$$inlined$getObjectElseDefault$default$1
        }, "rcntLongPressSheetConfig", null);
        if (objDalcauvV != null) {
            objEmptyMap = objDalcauvV;
        }
        Object obj = ((Map) objEmptyMap).get("enableLongPress");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public static final List lOS5q(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object objListOf = CollectionsKt.listOf(new HomeTabFilter(p497q7.SFMiYa.YOUR_ORDERS_ALL_LIST, null, CollectionsKt.listOf((Object[]) new String[]{ChannelCustomType.Types.P2P.USER, ChannelCustomType.Types.P2P.MERCHANT, ChannelCustomType.Types.P2C.VPA, ChannelCustomType.Types.P2BK.BANK, ChannelCustomType.Types.P2C.VPAM, "p2c::merchant", ChannelCustomType.Types.P2C.STORE, "p2c::brand", "p2c::vertical", "p2c::mini_app", "p2c::self_transfer"})));
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<List<? extends HomeTabFilter>>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$homeTabFilters_delegate$lambda$41$$inlined$getObjectElseDefault$default$1
        }, "chat_filterTabV7_vT_Android", null);
        if (objDalcauvV != null) {
            objListOf = objDalcauvV;
        }
        return (List) objListOf;
    }

    public static final p217h2.YcaGN ldrPnFf5(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object ycaGN = new p217h2.YcaGN(CollectionsKt.emptyList());
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<p217h2.YcaGN>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$selfTransferChannelNameConfig_delegate$lambda$99$$inlined$getObjectElseDefault$default$1
        }, "chat_selfTransferChannelNameConfig_android", null);
        if (objDalcauvV != null) {
            ycaGN = objDalcauvV;
        }
        return (p217h2.YcaGN) ycaGN;
    }

    public static final String lw3QOa(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.eexffCIX("cHideTxnDL", null);
    }

    public static final MapperSeedingConfigV2 lyNDS(ChatConfigStoreImpl chatConfigStoreImpl) {
        return (MapperSeedingConfigV2) chatConfigStoreImpl.dalcauvV(new TypeToken<MapperSeedingConfigV2>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$mapperSeedingConfigV2_delegate$lambda$103$$inlined$getObjectOrNull$default$1
        }, "cMprWdgtConf", null);
    }

    public static final ChannelsMaxRefresh m9CVKvQy(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object channelsMaxRefresh = new ChannelsMaxRefresh(10, true);
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<ChannelsMaxRefresh>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$channelsRefresh_delegate$lambda$59$$inlined$getObjectElseDefault$default$1
        }, "chat_maxRefresh_Android", null);
        if (objDalcauvV != null) {
            channelsMaxRefresh = objDalcauvV;
        }
        return (ChannelsMaxRefresh) channelsMaxRefresh;
    }

    public static final List mHsPVeZ1(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object objEmptyList = CollectionsKt.emptyList();
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<List<? extends String>>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$filterRecentUserFromContactSearchConfig_delegate$lambda$108$$inlined$getObjectElseDefault$default$1
        }, "cFilterUserType", null);
        if (objDalcauvV != null) {
            objEmptyList = objDalcauvV;
        }
        return (List) objEmptyList;
    }

    public static final CollectAndIntentNoteConfig mVdmkF(ChatConfigStoreImpl chatConfigStoreImpl) {
        return (CollectAndIntentNoteConfig) chatConfigStoreImpl.dalcauvV(new TypeToken<CollectAndIntentNoteConfig>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$chatNoteObject_delegate$lambda$79$$inlined$getObjectOrNull$default$1
        }, "chat_collectAndIntentRequest_AndroidV2", null);
    }

    public static final boolean mVyDwN(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.bJqVw("chat_show_pinned_chat_on_chathome_Android", true);
    }

    public static final String mam7B(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.jU0WYe("chat_enter_bank_details_deeplink_url", "paytmmp://cash_wallet?featuretype=money_transfer_enter_bankaccount");
    }

    public static final int nDrscDv(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.vX83xAS8("chat_message_char_limit_android", 5000);
    }

    public static final p217h2.N1vNRFSd nMgzJAb(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object n1vNRFSd = new p217h2.N1vNRFSd(Boolean.TRUE, CollectionsKt.listOf((Object[]) new String[]{"^netc\\.[a-zA-Z0-9]+@paytm$", "^\\d{10}\\.wallet@paytm$"}));
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<p217h2.N1vNRFSd>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$blackListedVpaConfig_delegate$lambda$93$$inlined$getObjectElseDefault$default$1
        }, "chat_blacklist_pay_vpa_android", null);
        if (objDalcauvV != null) {
            n1vNRFSd = objDalcauvV;
        }
        return (p217h2.N1vNRFSd) n1vNRFSd;
    }

    public static final int neHFWC(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.vX83xAS8("chat_onboardingScreenPayVisibility_Android", 1);
    }

    public static final ChatReminderButtonConfig nimiGA(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object chatReminderButtonConfig = new ChatReminderButtonConfig(Boolean.TRUE, 3, 1440, Long.valueOf(p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY), 2000L, CollectionsKt.listOf((Object[]) new String[]{ChannelCustomType.Types.P2P.USER, ChannelCustomType.Types.P2P.MERCHANT, ChannelCustomType.Types.P2BK.BANK, ChannelCustomType.Types.P2C.VPA}));
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<ChatReminderButtonConfig>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$reminderBtnTooltipConfig_delegate$lambda$109$$inlined$getObjectElseDefault$default$1
        }, "chatRmndBtnConfig", null);
        if (objDalcauvV != null) {
            chatReminderButtonConfig = objDalcauvV;
        }
        return (ChatReminderButtonConfig) chatReminderButtonConfig;
    }

    public static final ShareSplitFilter njNibPNp(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object shareSplitFilter = new ShareSplitFilter(1, true);
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<ShareSplitFilter>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$shareSplitFilter_delegate$lambda$61$$inlined$getObjectElseDefault$default$1
        }, "chat_ShareSplit_Android", null);
        if (objDalcauvV != null) {
            shareSplitFilter = objDalcauvV;
        }
        return (ShareSplitFilter) shareSplitFilter;
    }

    public static final String ovlLw(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.eexffCIX("chat_HomeHeaderJSON_AndroidV3", null);
    }

    public static final boolean p7HVIC(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.bJqVw("chatLogSbLatency", true);
    }

    public static final boolean p9kPGd(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.bJqVw("chat_scanQrLblVisibility_Android", false);
    }

    public static final String pOWyalWZ(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.jU0WYe("chat_cashWalletUpiDeeplink_android_vT", "paytmmp://cash_wallet?featuretype=cash_ledger&tab=payment_history&id={{id}}&streamSource={{source}}&openSource=Chat");
    }

    public static final String pVONR3(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.eexffCIX("chat_masked_number_regex", null);
    }

    public static final String pdXyh7Bq(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.jU0WYe("chat_selfTransferChannelIconUrl_android", "https://pwebassets.paytm.com/ocl-upi/MT/files/selftransferchannel.png");
    }

    public static final p217h2.PGzD6265 puVo4fuE(ChatConfigStoreImpl chatConfigStoreImpl) {
        Boolean bool = Boolean.TRUE;
        Object pGzD6265 = new p217h2.PGzD6265(bool, "Invite your friends to Paytm", "chat_mapper_invite_onb_desc", bool, bool, "Invite them to link UPI number", "chat_mapper_invite_onb_filled_cta", bool, "Transfer to UPI ID", "chat_mapper_invite_onb_text_cta", "paytmmp://sflandingslider?url=https://storefront.paytm.com/v2/h/mt-to-mobile-sliderv2&screen=ToMobileNumber&keyboard_state=1&keyboard_type=2&variant=toUPI&button=toUPINumber", "Hey, I'm using Paytm for payments, recharges, shopping & more. Join me & get ₹50 cashback on your first payment. Click here to download: \n \n https://p.paytm.me/xCTH/mqkrfmzd", "https://paytmfirstchat-animation.paytm.com/chat/prod/images/2024/6/invitetomapper.png");
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<p217h2.PGzD6265>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$mapperInviteConfig_delegate$lambda$100$$inlined$getObjectElseDefault$default$1
        }, "chat_mapperInvite_onb_android", null);
        if (objDalcauvV != null) {
            pGzD6265 = objDalcauvV;
        }
        return (p217h2.PGzD6265) pGzD6265;
    }

    public static final E2.AAnYcst pz7TsV(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object aAnYcst = new E2.AAnYcst(Boolean.FALSE, CollectionsKt.emptyList());
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<E2.AAnYcst>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$socketInAppNotificationConfig_delegate$lambda$49$$inlined$getObjectElseDefault$default$1
        }, "chat_socketInAppNotificationConfig", null);
        if (objDalcauvV != null) {
            aAnYcst = objDalcauvV;
        }
        return (E2.AAnYcst) aAnYcst;
    }

    public static final SplitEligibility qIyFhFZs(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object splitEligibility = new SplitEligibility(null, null, null, null, 15, null);
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<SplitEligibility>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$chatSplitEligibility_delegate$lambda$38$$inlined$getObjectElseDefault$default$1
        }, "chat_SplitEligibility_Android", null);
        if (objDalcauvV != null) {
            splitEligibility = objDalcauvV;
        }
        return (SplitEligibility) splitEligibility;
    }

    public static final String quq9gmL(ChatConfigStoreImpl chatConfigStoreImpl) {
        String strEexffCIX = chatConfigStoreImpl.eexffCIX("chat_masking_paytm_handles", "paytm|ptaxis|ptsbi|pthdfc|ptyes");
        return strEexffCIX == null ? "paytm|ptaxis|ptsbi|pthdfc|ptyes" : strEexffCIX;
    }

    public static final int rJf1uA1G(ChatConfigStoreImpl chatConfigStoreImpl) {
        Integer intOrNull = StringsKt.toIntOrNull(chatConfigStoreImpl.jU0WYe("chat_groupsMaxMember", "10"));
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 10;
    }

    public static final BusinessTagConfig rjEcYLh(ChatConfigStoreImpl chatConfigStoreImpl) {
        return (BusinessTagConfig) chatConfigStoreImpl.dalcauvV(new TypeToken<BusinessTagConfig>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$businessTagConfig_delegate$lambda$80$$inlined$getObjectOrNull$default$1
        }, "chat_businessTagConfig_Android", null);
    }

    public static final Map roOlr(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object objM429constructorimpl;
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(w2.U080F.MY3jR.OLD_MIGRATED_ACCREFID.getAsString(), "pay"), TuplesKt.to(w2.U080F.MY3jR.NEW_ACCREFID.getAsString(), "pay"), TuplesKt.to("default", "pay"));
        try {
            Result.Companion companion = Result.INSTANCE;
            Map linkedHashMap = new LinkedHashMap();
            JsonObject jsonObject = (JsonObject) chatConfigStoreImpl.dalcauvV(new TypeToken<JsonObject>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$bankCTATypeBasedOnAccRefIdTypeConfig_delegate$lambda$96$lambda$95$$inlined$getObjectOrNull$default$1
            }, "chat_bankPayctaTypeBasedOnAccRefIDType_android", null);
            if (jsonObject != null && (setEntrySet = jsonObject.entrySet()) != null) {
                Iterator<T> it2 = setEntrySet.iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    linkedHashMap.put(entry.getKey(), ((JsonElement) entry.getValue()).getAsString());
                }
            }
            if (linkedHashMap.isEmpty()) {
                linkedHashMap = mapMutableMapOf;
            }
            objM429constructorimpl = Result.m429constructorimpl(linkedHashMap);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Map map = (Map) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        return map == null ? mapMutableMapOf : map;
    }

    public static final p217h2.CWlPQz9u rq4qoQ(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object cWlPQz9u = new p217h2.CWlPQz9u("", "", CollectionsKt.listOf("p2c::self_transfer"), null);
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<p217h2.CWlPQz9u>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$selfTransferCtaConfig_delegate$lambda$97$$inlined$getObjectElseDefault$default$1
        }, "chat_selfTransferCTA_android", null);
        if (objDalcauvV != null) {
            cWlPQz9u = objDalcauvV;
        }
        return (p217h2.CWlPQz9u) cWlPQz9u;
    }

    public static final VerifiedTickConfig sRtu3PUY(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object verifiedTickConfig = new VerifiedTickConfig(Boolean.FALSE, CollectionsKt.emptyList(), CollectionsKt.emptyList());
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<VerifiedTickConfig>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$verifiedTickConfig_delegate$lambda$67$$inlined$getObjectElseDefault$default$1
        }, "chat_showVerifiedTag_android_v2", null);
        if (objDalcauvV != null) {
            verifiedTickConfig = objDalcauvV;
        }
        return (VerifiedTickConfig) verifiedTickConfig;
    }

    public static final p217h2.QChIE25g sTQ00MK(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object qChIE25g = new p217h2.QChIE25g(Boolean.FALSE, 0L);
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<p217h2.QChIE25g>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$pendingToFailureCardConfig_delegate$lambda$105$$inlined$getObjectElseDefault$default$1
        }, "chat_pending_to_failure_config", null);
        if (objDalcauvV != null) {
            qChIE25g = objDalcauvV;
        }
        return (p217h2.QChIE25g) qChIE25g;
    }

    public static final int sgsBv(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.vX83xAS8("chat_paginated_channels_a1", 20);
    }

    public static final String sisiEl(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.jU0WYe("daakChangeLogUrl", StringsKt.contains$default((CharSequence) ((com.paytm.android.chat.AAnYcst) chatConfigStoreImpl.eszJ2B0a.get()).getBuildType(), (CharSequence) SDKConstants.KEY_STAGING_API, false, 2, (Object) null) ? "https://digitalapiproxy-staging.paytm.com/daak/v1/channel/changelog" : "https://digitalapiproxy.paytm.com/daak/v1/channel/changelog");
    }

    public static final String sjlceay(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.jU0WYe("chat_contact_access_privacy_policy_url", "https://paytm.com/company/terms-and-conditions?company=one97&tab=privacy");
    }

    public static final int smw6jwGK(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.vX83xAS8("chat_loader_wait", 900);
    }

    public static final List tsmgBj0M(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object objListOf = CollectionsKt.listOf(new HomeTabFilter(p497q7.SFMiYa.YOUR_ORDERS_ALL_LIST, null, CollectionsKt.listOf((Object[]) new String[]{ChannelCustomType.Types.P2P.USER, ChannelCustomType.Types.P2P.MERCHANT, ChannelCustomType.Types.P2C.VPA, ChannelCustomType.Types.P2BK.BANK, ChannelCustomType.Types.P2C.VPAM, "p2c::merchant", ChannelCustomType.Types.P2C.STORE, "p2c::self_transfer"})));
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<List<? extends HomeTabFilter>>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$homeTabFiltersDaak_delegate$lambda$42$$inlined$getObjectElseDefault$default$1
        }, "chat_filterTabV2_daak_Android", null);
        if (objDalcauvV != null) {
            objListOf = objDalcauvV;
        }
        return (List) objListOf;
    }

    /* JADX WARN: Code duplicated, block: B:5:0x0012 A[EDGE_INSN: B:5:0x0012->B:16:0x004f BREAK  A[LOOP:0: B:8:0x0023->B:13:0x004b]] */
    public static final EventFluxVersionConfigItem uahdTd(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object objM429constructorimpl;
        EventFluxVersionConfigItem eventFluxVersionConfigItem;
        try {
            Result.Companion companion = Result.INSTANCE;
            EventFluxVersionFilter eventFluxVersionFilter = (EventFluxVersionFilter) chatConfigStoreImpl.dalcauvV(new TypeToken<EventFluxVersionFilter>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$eventFluxVersionFilter_delegate$lambda$57$lambda$56$$inlined$getObjectOrNull$default$1
            }, "chat_eventFluxVersionConfig_Android", null);
            if (eventFluxVersionFilter != null) {
                List<EventFluxVersionConfigItem> versionConfigs = eventFluxVersionFilter.getVersionConfigs();
                int size = versionConfigs.size() - 1;
                if (size < 0) {
                    eventFluxVersionConfigItem = null;
                    break;
                }
                while (true) {
                    int i10 = size - 1;
                    eventFluxVersionConfigItem = versionConfigs.get(size);
                    if (Long.parseLong(((com.paytm.android.chat.AAnYcst) chatConfigStoreImpl.eszJ2B0a.get()).htsFy()) >= Long.parseLong(eventFluxVersionConfigItem.getVersionCode())) {
                        break;
                    }
                    if (i10 < 0) {
                        eventFluxVersionConfigItem = null;
                        break;
                    }
                    size = i10;
                }
            } else {
                eventFluxVersionConfigItem = null;
                break;
            }
            objM429constructorimpl = Result.m429constructorimpl(eventFluxVersionConfigItem);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return (EventFluxVersionConfigItem) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
    }

    public static final String um2Aw(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.jU0WYe("chat_scan_qr_deeplink_url", "paytmmp://pay-scanqr");
    }

    public static final boolean vOPeUOp(ChatConfigStoreImpl chatConfigStoreImpl) {
        return ((com.paytm.android.chat.AAnYcst) chatConfigStoreImpl.eszJ2B0a.get()).aXYSYCVY("chat_enable_batched_db_operations");
    }

    public static final InviteUserToGroupViaLinkConfig vZVj6pRS(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object inviteUserToGroupViaLinkConfig = new InviteUserToGroupViaLinkConfig(Boolean.FALSE, 0);
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<InviteUserToGroupViaLinkConfig>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$inviteUserToGroupViaLinkConfig_delegate$lambda$102$$inlined$getObjectElseDefault$default$1
        }, "chat_invite_user_toGroup_via_link_Android", null);
        if (objDalcauvV != null) {
            inviteUserToGroupViaLinkConfig = objDalcauvV;
        }
        return (InviteUserToGroupViaLinkConfig) inviteUserToGroupViaLinkConfig;
    }

    public static final boolean vo5p9AUA(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.bJqVw("chat_shouldShowUnmaskedPhoneNo", false);
    }

    public static final p217h2.ECK8f vskcqLTQ(ChatConfigStoreImpl chatConfigStoreImpl) {
        Boolean bool = Boolean.FALSE;
        Object eCK8f = new p217h2.ECK8f(bool, bool);
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<p217h2.ECK8f>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$snapArrowConfig_delegate$lambda$86$$inlined$getObjectElseDefault$default$1
        }, "chat_snapToTopBottomConfig_Android", null);
        if (objDalcauvV != null) {
            eCK8f = objDalcauvV;
        }
        return (p217h2.ECK8f) eCK8f;
    }

    public static final List vvJ24K(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object objEmptyList = CollectionsKt.emptyList();
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<List<? extends String>>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$chatWhitelistedUsers_delegate$lambda$37$$inlined$getObjectElseDefault$default$1
        }, "chat_whitelistedUser", null);
        if (objDalcauvV != null) {
            objEmptyList = objDalcauvV;
        }
        return (List) objEmptyList;
    }

    public static final p217h2.UvR31Td w3z30k(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object uvR31Td = new p217h2.UvR31Td(Boolean.FALSE, "");
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<p217h2.UvR31Td>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$pendingToFailureConfig_delegate$lambda$91$$inlined$getObjectElseDefault$default$1
        }, "chat_pending_to_failure_config_Android", null);
        if (objDalcauvV != null) {
            uvR31Td = objDalcauvV;
        }
        return (p217h2.UvR31Td) uvR31Td;
    }

    public static final p217h2.I1KGSb0S wAaBOFLE(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object i1KGSb0S = new p217h2.I1KGSb0S(Boolean.FALSE, CollectionsKt.emptyList(), "");
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<p217h2.I1KGSb0S>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$onBoardingSendMoneyConfig_delegate$lambda$92$$inlined$getObjectElseDefault$default$1
        }, "sendMoneyConfigV2", null);
        if (objDalcauvV != null) {
            i1KGSb0S = objDalcauvV;
        }
        return (p217h2.I1KGSb0S) i1KGSb0S;
    }

    public static final p278j2.MY3jR wbdsoq(ChatConfigStoreImpl chatConfigStoreImpl) {
        return (p278j2.MY3jR) chatConfigStoreImpl.dalcauvV(new TypeToken<p278j2.MY3jR>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$bottomBarHint_delegate$lambda$44$$inlined$getObjectOrNull$default$1
        }, "chat_bottom_bar_hint_text_v1", null);
    }

    public static final String x2wCHV(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.jU0WYe("chat_local_sender_failed_preview", "Your payment of ₹{replace} failed");
    }

    public static final p217h2.GMtmhHQ xAtQNfA(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object gMtmhHQ = new p217h2.GMtmhHQ();
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<p217h2.GMtmhHQ>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$messageFlushLimitConfiguration_delegate$lambda$65$$inlined$getObjectElseDefault$default$1
        }, "messageFlushLimit_Android", null);
        if (objDalcauvV != null) {
            gMtmhHQ = objDalcauvV;
        }
        return (p217h2.GMtmhHQ) gMtmhHQ;
    }

    public static final boolean xINpNt2d(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.bJqVw("mt_recent_pay_cta", true);
    }

    public static final String xnFvJEz(ChatConfigStoreImpl chatConfigStoreImpl) {
        String string = chatConfigStoreImpl.aXYSYCVY.getString(com.paytm.android.chat.LksRT6.chat_app_update_desc);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return chatConfigStoreImpl.jU0WYe("chatAndroidUpdateDesc", string);
    }

    public static final p217h2.IMpOqqn yFlnvGrD(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl((p217h2.IMpOqqn) chatConfigStoreImpl.dalcauvV(new TypeToken<p217h2.IMpOqqn>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$adsDetail_delegate$lambda$51$lambda$50$$inlined$getObjectOrNull$default$1
            }, "chat_Ads_Android_V2", null));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return (p217h2.IMpOqqn) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
    }

    public static final int yTRok27e(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.vX83xAS8("chat_invite_link_expiration_days_android", 15);
    }

    public static final p217h2.IJQvNt ytgMq(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object iJQvNt = new p217h2.IJQvNt(5, 1);
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<p217h2.IJQvNt>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$verticalChatCTAShimmerStatus_delegate$lambda$2$$inlined$getObjectElseDefault$default$1
        }, "chat_vertical_channel_cta_shimmer_status_v2", null);
        if (objDalcauvV != null) {
            iJQvNt = objDalcauvV;
        }
        return (p217h2.IJQvNt) iJQvNt;
    }

    public static final String z4RQA(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.jU0WYe("chatRegisterBeneficiaryUrl", StringsKt.contains$default((CharSequence) ((com.paytm.android.chat.AAnYcst) chatConfigStoreImpl.eszJ2B0a.get()).getBuildType(), (CharSequence) SDKConstants.KEY_STAGING_API, false, 2, (Object) null) ? "https://digitalapiproxy-staging.paytm.com/pcchat/api/v1/user/registerBeneficiary" : "https://digitalapiproxy.paytm.com/pcchat/api/v1/user/registerBeneficiary");
    }

    public static final boolean zYD7SXW6(ChatConfigStoreImpl chatConfigStoreImpl) {
        return chatConfigStoreImpl.bJqVw("chat_shouldShowIndianCountryCode", true);
    }

    public static final p217h2.AXWzg4r ziEMq(ChatConfigStoreImpl chatConfigStoreImpl) {
        Boolean bool = Boolean.TRUE;
        Object aXWzg4r = new p217h2.AXWzg4r(bool, bool, "chat_dormant_widget_text_key", "chat_dormant_widget_cta_key", "User’s bank account is not linked on Paytm. Refer them & Win rewards", "Refer now");
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<p217h2.AXWzg4r>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$dormantNoteConfig_delegate$lambda$89$$inlined$getObjectElseDefault$default$1
        }, "chat_dormant_note_config_Android", null);
        if (objDalcauvV != null) {
            aXWzg4r = objDalcauvV;
        }
        return (p217h2.AXWzg4r) aXWzg4r;
    }

    public static final TransferCardsConfiguration zigsCJW(ChatConfigStoreImpl chatConfigStoreImpl) {
        Object transferCardsConfiguration = new TransferCardsConfiguration(null, null, null, null, null, null, null, null, 255, null);
        Object objDalcauvV = chatConfigStoreImpl.dalcauvV(new TypeToken<TransferCardsConfiguration>() { // from class: com.paytm.android.chat.data.ChatConfigStoreImpl$transferCardsEligibility_delegate$lambda$62$$inlined$getObjectElseDefault$default$1
        }, "chat_transferCardCTAConfig_Android", null);
        if (objDalcauvV != null) {
            transferCardsConfiguration = objDalcauvV;
        }
        return (TransferCardsConfiguration) transferCardsConfiguration;
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public String aB0u11() {
        return (String) this.fk0tr.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public String aNB31q() {
        return (String) this.jdF33N.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public boolean aXYSYCVY() {
        return ((Boolean) this.pGHyP.getValue()).booleanValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public p217h2.ECK8f ajI4U() {
        return (p217h2.ECK8f) this.pv6OM.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public String akPTh9t() {
        return (String) this.bJd1xA.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public EventFluxFilterItem asrpyB() {
        return (EventFluxFilterItem) this.akPTh9t.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public GoToBusinessAcConfig ax4dV() {
        return (GoToBusinessAcConfig) this.k1RnCK1W.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public boolean bJd1xA() {
        return ((Boolean) this.rCZ0V.getValue()).booleanValue();
    }

    public final boolean bJqVw(String str, boolean z10) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(((com.paytm.android.chat.AAnYcst) this.eszJ2B0a.get()).getBooleanFromGTM(str, z10)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
        Boolean boolValueOf = Boolean.valueOf(z10);
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = boolValueOf;
        }
        return ((Boolean) objM429constructorimpl).booleanValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public EventFluxVersionConfigItem baBvqf() {
        return (EventFluxVersionConfigItem) this.oqgjooY.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public ChatHeadBusinessTagConfig bsO5Vo() {
        return (ChatHeadBusinessTagConfig) this.aB0u11.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public String bzHsCEa() {
        return (String) this.wtGiK9b.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public ReferAndEarnWidgetConfig c1pvtY() {
        return (ReferAndEarnWidgetConfig) this.ixFdeR.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public p278j2.MY3jR cNOKsX() {
        return (p278j2.MY3jR) this.bzHsCEa.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public p217h2.GMtmhHQ cSo0B() {
        return (p217h2.GMtmhHQ) this.supclA.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public String ceTXybVl() {
        return (String) this.f4bPf.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public InviteUserToGroupViaLinkConfig cn2fu() {
        return (InviteUserToGroupViaLinkConfig) this.h50zL1N.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public String d3penA() {
        return (String) this.ceTXybVl.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public int dUI84() {
        return ((Number) this.zPJpxWz.getValue()).intValue();
    }

    public final Object dalcauvV(TypeToken typeToken, String str, String str2) {
        Object objM429constructorimpl;
        String strEexffCIX = eexffCIX(str, str2);
        if (strEexffCIX == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(AppUtilKt.sMxPLer().fromJson(strEexffCIX, typeToken.getType()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
            AppUtilKt.zDWsfFRp("Error occurred while parsing key '" + str + "'", "Having JSON value: " + strEexffCIX);
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            return null;
        }
        return objM429constructorimpl;
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public p217h2.IJQvNt dhljW() {
        return (p217h2.IJQvNt) this.dUI84.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public String e13FQ6() {
        return (String) this.mK94T.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public List eImdmIyv() {
        return (List) this.rxiMtKDl.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public boolean eLbhX59K() {
        return ((Boolean) this.yRhi0ouT.getValue()).booleanValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public p217h2.RNKsLmd eTQUrp() {
        return (p217h2.RNKsLmd) this.pIeOLUO0.getValue();
    }

    public final String eexffCIX(String str, String str2) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            String strELbhX59K = ((com.paytm.android.chat.AAnYcst) this.eszJ2B0a.get()).eLbhX59K(str, str2);
            String str3 = strELbhX59K;
            if (strELbhX59K == null) {
                str3 = str2;
            }
            objM429constructorimpl = Result.m429constructorimpl(str3);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
        Object obj = str2;
        if (!Result.m435isFailureimpl(objM429constructorimpl)) {
            obj = objM429constructorimpl;
        }
        return (String) obj;
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public boolean egsKh() {
        return ((Boolean) this.ajI4U.getValue()).booleanValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public int eszJ2B0a() {
        return ((Number) this.oyaOvpOs.getValue()).intValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public int f4bPf() {
        return ((Number) this.osx7Pl0E.getValue()).intValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public String fIz14cTt() {
        String strEexffCIX = eexffCIX("splitH5SParamsV2", null);
        return strEexffCIX == null ? "{\n  \"paytmShowTitleBar\": false,\n  \"showTitleBar\": false,\n  \"phoenixPopup\": false,\n  \"loader_opaqueness\": 0,\n  \"renderWithinSafeArea\": false\n}" : strEexffCIX;
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public int fk0tr() {
        return ((Number) this.yxejkub.getValue()).intValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public p217h2.AliKj1I gA0EO() {
        return (p217h2.AliKj1I) this.pwNLHN6.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public p217h2.LNd998w gGesuy64() {
        return (p217h2.LNd998w) this.gGesuy64.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public List gOqrBax() {
        return (List) this.hOK23P5.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public CollectAndIntentNoteConfig gbFHS2() {
        return (CollectAndIntentNoteConfig) this.cNOKsX.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public String hOK23P5() {
        return (String) this.aNB31q.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public TaggingSendbirdConfig htsFy() {
        return (TaggingSendbirdConfig) this.gbFHS2.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public TransferCardsConfiguration iQPti() {
        return (TransferCardsConfiguration) this.zlPyDfl.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public p217h2.PGzD6265 ivfTYNl() {
        return (p217h2.PGzD6265) this.rD35B.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public Map jAM6dcNA() {
        return (Map) this.o2Yc6s8.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public Map jNLC3lHE() {
        return (Map) this.sgCXktTD.getValue();
    }

    public final String jU0WYe(String str, String str2) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            String strELbhX59K = ((com.paytm.android.chat.AAnYcst) this.eszJ2B0a.get()).eLbhX59K(str, str2);
            String str3 = strELbhX59K;
            if (strELbhX59K == null) {
                str3 = str2;
            }
            objM429constructorimpl = Result.m429constructorimpl(str3);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
        Object obj = str2;
        if (!Result.m435isFailureimpl(objM429constructorimpl)) {
            obj = objM429constructorimpl;
        }
        return (String) obj;
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public ShareSplitFilter jdF33N() {
        return (ShareSplitFilter) this.baBvqf.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public boolean jwHWK() {
        return ((Boolean) this.asrpyB.getValue()).booleanValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public p217h2.ZTkvew3 k1RnCK1W() {
        return (p217h2.ZTkvew3) this.elpzZmY.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public p217h2.AfGFIA kOOHmYh() {
        return (p217h2.AfGFIA) this.nZaGFW.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public String m7KrVcu() {
        return (String) this.egsKh.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public boolean mK94T() {
        return ((Boolean) this.mTWLV.getValue()).booleanValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public boolean mTWLV() {
        return ((Boolean) this.rJCQt16.getValue()).booleanValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public ChannelsMaxRefresh myMyVU() {
        return (ChannelsMaxRefresh) this.dhljW.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public p217h2.CWlPQz9u n84TFkA9() {
        return (p217h2.CWlPQz9u) this.cSo0B.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public String nZaGFW() {
        return (String) this.eTQUrp.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public p217h2.N1vNRFSd nyeBEo() {
        return (p217h2.N1vNRFSd) this.pfHToxF.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public SplitEligibility o2Yc6s8() {
        return (SplitEligibility) this.sVizei.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public boolean oFBLnx7() {
        return ((Boolean) this.ax4dV.getValue()).booleanValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public Long oG3PNj() {
        return (Long) this.rjljd6i.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public String oZ7qYn() {
        return (String) this.sMxPLer.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public long oZuW0() {
        return ((Number) this.uTIfLNK0.getValue()).longValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public int oqgjooY() {
        return ((Number) this.oZ7qYn.getValue()).intValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public p217h2.Lx1jI osx7Pl0E() {
        return (p217h2.Lx1jI) this.rE2D9ww.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public p217h2.ZKBAd oyaOvpOs() {
        return (p217h2.ZKBAd) this.cn2fu.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public int pGHyP() {
        return ((Number) this.q1ORKN.getValue()).intValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public p217h2.ItX6BnZf pIeOLUO0() {
        return (p217h2.ItX6BnZf) this.pjLCAo.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public List pXVfQS() {
        return (List) this.nCkWf.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public VerifiedTickConfig pfHToxF() {
        return (VerifiedTickConfig) this.qCP0O.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public GroupsCoverImage pv6OM() {
        return (GroupsCoverImage) this.rrOpSI.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public void q1ORKN() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.zDWsfFRp, null, null, new AAnYcst(null), 3, null);
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public String qCP0O() {
        return (String) this.sgXstV.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public GroupH5Config qLLw0g() {
        return (GroupH5Config) this.yeAakhkZ.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public ChannelPayStatusFilter r5PETn() {
        return (ChannelPayStatusFilter) this.htsFy.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public String rCZ0V() {
        return (String) this.d3penA.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public int rE2D9ww() {
        return ((Number) this.ivfTYNl.getValue()).intValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public String rJCQt16() {
        return (String) this.ydGaB1bU.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public p217h2.YcaGN rjljd6i() {
        return (p217h2.YcaGN) this.oZuW0.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public MapperSeedingConfigV2 rrOpSI() {
        return (MapperSeedingConfigV2) this.xAepMXB.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public String rtsRj() {
        return (String) this.gA0EO.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public p371m2.MY3jR sMxPLer() {
        return (p371m2.MY3jR) this.tV9jQB5.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public boolean sVizei() {
        return ((Boolean) this.iQPti.getValue()).booleanValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public int sgCXktTD() {
        return ((Number) this.jAM6dcNA.getValue()).intValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public p217h2.AXWzg4r sgXstV() {
        return (p217h2.AXWzg4r) this.oG3PNj.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public String supclA() {
        return (String) this.zgyCN88q.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public List u4hrVG5i() {
        return (List) this.yiLiUsMh.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public String uTIfLNK0() {
        return (String) this.oFBLnx7.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public int uYRSwDm() {
        return ((Number) this.uYRSwDm.getValue()).intValue();
    }

    public final int vX83xAS8(String str, int i10) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Integer.valueOf(((com.paytm.android.chat.AAnYcst) this.eszJ2B0a.get()).getIntFromGTM(str, i10)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
        Integer numValueOf = Integer.valueOf(i10);
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = numValueOf;
        }
        return ((Number) objM429constructorimpl).intValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public String wZvYQ() {
        return (String) this.eImdmIyv.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public p217h2.QChIE25g wtGiK9b() {
        return (p217h2.QChIE25g) this.sxIF4R1.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public p217h2.IMpOqqn yRhi0ouT() {
        return (p217h2.IMpOqqn) this.wZvYQ.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public ChatReminderButtonConfig ydGaB1bU() {
        return (ChatReminderButtonConfig) this.jQ1un5PA.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public String yiLiUsMh() {
        return (String) this.z3luKc.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public String yxejkub() {
        return (String) this.myMyVU.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public String z3luKc() {
        return (String) this.c1pvtY.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public BusinessTagConfig zDWsfFRp() {
        return (BusinessTagConfig) this.u4hrVG5i.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public List zPJpxWz() {
        return (List) this.fIz14cTt.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public p217h2.W7Cnq5 zgyCN88q() {
        return (p217h2.W7Cnq5) this.hFmLjv.getValue();
    }

    @Override // com.paytm.android.chat.data.MY3jR
    public p217h2.I1KGSb0S zlPyDfl() {
        return (p217h2.I1KGSb0S) this.r5PETn.getValue();
    }
}
