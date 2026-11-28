package com.paytm.android.chat.utils.notification;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.bean.jsonbean.PushBean;
import com.paytm.android.chat.bean.jsonbean.SenderBean;
import com.paytm.android.chat.managers.connectivity.HicDZW;
import com.paytm.android.chat.utils.SFMiYa;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.Jg4Z0Io9;
import kotlinx.coroutines.flow.RNKsLmd;
import kotlinx.coroutines.flow.U080F;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import org.json.JSONObject;
import ypmo8tp.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements com.paytm.android.chat.utils.notification.N1vNRFSd {
    public final HicDZW aXYSYCVY;
    public final com.paytm.android.chat.data.MY3jR dUI84;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eLbhX59K;
    public final Context eszJ2B0a;
    public final S2.MY3jR ivfTYNl;
    public Map jAM6dcNA;
    public boolean mTWLV;
    public final com.paytm.android.chat.AAnYcst oZ7qYn;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR osx7Pl0E;
    public final com.paytm.android.chat.usecase.messaging.MY3jR q1ORKN;
    public final p126e3.LNd998w qLLw0g;
    public boolean rJCQt16;
    public final R2.N1vNRFSd rjljd6i;
    public final QLaNltKD rtsRj;
    public final UjGBKKw uTIfLNK0;
    public AliKj1I uYRSwDm;
    public O5Z56VT6.N1vNRFSd yxejkub;
    public final com.paytm.android.chat.utils.notification.XbU7b zDWsfFRp;
    public final com.paytm.android.chat.managers.file.MY3jR zPJpxWz;
    public static final AAnYcst oyaOvpOs = new AAnYcst(null);
    public static final int n84TFkA9 = 8;
    public static final String bsO5Vo = "paytm_chat_channel_id";
    public static final String sMxPLer = "paytm_chat_channel_id_v2";
    public static final String c1pvtY = "paytm_chat_silent_channel_id";
    public static final String eImdmIyv = "paytm_chat_silent_channel_id_v2";
    public static final String mK94T = "Chat Channel";
    public static final String eTQUrp = "Internal Chat Channel";
    public static String nyeBEo = "net.one97.paytm.chat.CHAT";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class GU39Hcg extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.n84TFkA9(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFQ3AA8.this.new LNd998w(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x006c, code lost:
        
            if (r6.akPTh9t(r5) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L6f
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L30
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                com.paytm.android.chat.utils.notification.RFQ3AA8 r6 = com.paytm.android.chat.utils.notification.RFQ3AA8.this
                com.paytm.android.chat.data.repository.RFQ3AA8 r6 = com.paytm.android.chat.utils.notification.RFQ3AA8.dUI84(r6)
                r5.label = r3
                java.lang.Object r6 = r6.bsO5Vo(r5)
                if (r6 != r0) goto L30
                goto L6e
            L30:
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                com.paytm.android.chat.utils.notification.RFQ3AA8 r1 = com.paytm.android.chat.utils.notification.RFQ3AA8.this
                java.util.Iterator r6 = r6.iterator()
            L38:
                boolean r3 = r6.hasNext()
                if (r3 == 0) goto L54
                java.lang.Object r3 = r6.next()
                s2.N1vNRFSd r3 = (p552s2.N1vNRFSd) r3
                java.lang.String r3 = r3.eszJ2B0a()
                int r3 = com.paytm.android.chat.utils.notification.RFQ3AA8.ivfTYNl(r1, r3)
                com.paytm.android.chat.utils.notification.XbU7b r4 = com.paytm.android.chat.utils.notification.RFQ3AA8.osx7Pl0E(r1)
                r4.ivfTYNl(r3)
                goto L38
            L54:
                com.paytm.android.chat.utils.notification.RFQ3AA8 r6 = com.paytm.android.chat.utils.notification.RFQ3AA8.this
                com.paytm.android.chat.utils.notification.XbU7b r6 = com.paytm.android.chat.utils.notification.RFQ3AA8.osx7Pl0E(r6)
                r1 = 666060660(0x27b34774, float:4.975995E-15)
                r6.ivfTYNl(r1)
                com.paytm.android.chat.utils.notification.RFQ3AA8 r6 = com.paytm.android.chat.utils.notification.RFQ3AA8.this
                com.paytm.android.chat.data.repository.RFQ3AA8 r6 = com.paytm.android.chat.utils.notification.RFQ3AA8.dUI84(r6)
                r5.label = r2
                java.lang.Object r6 = r6.akPTh9t(r5)
                if (r6 != r0) goto L6f
            L6e:
                return r0
            L6f:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.utils.notification.RFQ3AA8.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.paytm.android.chat.utils.notification.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1043MY3jR implements JQAVH {
            public final /* synthetic */ RFQ3AA8 njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.chat.utils.notification.RFQ3AA8$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            /* JADX INFO: loaded from: classes9.dex */
            public static final class C1044MY3jR extends ContinuationImpl {
                int label;
                /* synthetic */ Object result;

                public C1044MY3jR(Continuation<? super C1044MY3jR> continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C1043MY3jR.this.emit(null, this);
                }
            }

            public C1043MY3jR(RFQ3AA8 rfq3aa8) {
                this.njNibPNp = rfq3aa8;
            }

            /* JADX WARN: Code duplicated, block: B:32:0x00b9 A[LOOP:0: B:30:0x00b3->B:32:0x00b9, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:8:0x0014  */
            /* JADX WARN: Code restructure failed: missing block: B:34:0x00df, code lost:
            
                if (r12.n84TFkA9(r1, r11, r7) == r0) goto L35;
             */
            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(com.paytm.android.chat.bean.jsonbean.PushBean r11, kotlin.coroutines.Continuation r12) {
                /*
                    Method dump skipped, instruction units count: 232
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.utils.notification.RFQ3AA8.MY3jR.C1043MY3jR.emit(com.paytm.android.chat.bean.jsonbean.GU39Hcg, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFQ3AA8.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWOsx7Pl0E = Jg4Z0Io9.osx7Pl0E(U080F.aXYSYCVY(RFQ3AA8.this.uYRSwDm, 0, null, 3, null), 0L, null, 3, null);
                C1043MY3jR c1043MY3jR = new C1043MY3jR(RFQ3AA8.this);
                this.label = 1;
                if (hicDZWOsx7Pl0E.collect(c1043MY3jR, this) == coroutine_suspended) {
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
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.yxejkub(null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.utils.notification.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C1045RFQ3AA8 {
        public final String aXYSYCVY;
        public final long dUI84;
        public final String eLbhX59K;
        public final long eszJ2B0a;
        public final String ivfTYNl;
        public final String oZ7qYn;
        public final String osx7Pl0E;
        public final boolean q1ORKN;
        public final String qLLw0g;
        public final String rjljd6i;
        public final String uTIfLNK0;
        public final String zDWsfFRp;
        public final String zPJpxWz;

        public C1045RFQ3AA8(long j10, String str, String str2, String str3, String senderName, String senderIconUrl, long j11, String str4, String str5, String str6, String str7, boolean z10, String str8) {
            Intrinsics.checkNotNullParameter(senderName, "senderName");
            Intrinsics.checkNotNullParameter(senderIconUrl, "senderIconUrl");
            this.eszJ2B0a = j10;
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
            this.zDWsfFRp = str3;
            this.ivfTYNl = senderName;
            this.osx7Pl0E = senderIconUrl;
            this.dUI84 = j11;
            this.oZ7qYn = str4;
            this.rjljd6i = str5;
            this.zPJpxWz = str6;
            this.qLLw0g = str7;
            this.q1ORKN = z10;
            this.uTIfLNK0 = str8;
        }

        public final long aXYSYCVY() {
            return this.dUI84;
        }

        public final String dUI84() {
            return this.oZ7qYn;
        }

        public final String eLbhX59K() {
            return this.rjljd6i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1045RFQ3AA8)) {
                return false;
            }
            C1045RFQ3AA8 c1045rfq3aa8 = (C1045RFQ3AA8) obj;
            return this.eszJ2B0a == c1045rfq3aa8.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, c1045rfq3aa8.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, c1045rfq3aa8.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, c1045rfq3aa8.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, c1045rfq3aa8.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, c1045rfq3aa8.osx7Pl0E) && this.dUI84 == c1045rfq3aa8.dUI84 && Intrinsics.areEqual(this.oZ7qYn, c1045rfq3aa8.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, c1045rfq3aa8.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, c1045rfq3aa8.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, c1045rfq3aa8.qLLw0g) && this.q1ORKN == c1045rfq3aa8.q1ORKN && Intrinsics.areEqual(this.uTIfLNK0, c1045rfq3aa8.uTIfLNK0);
        }

        public final String eszJ2B0a() {
            return this.qLLw0g;
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.eszJ2B0a) * 31;
            String str = this.aXYSYCVY;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.eLbhX59K;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.zDWsfFRp;
            int iHashCode4 = (((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode()) * 31) + Long.hashCode(this.dUI84)) * 31;
            String str4 = this.oZ7qYn;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.rjljd6i;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.zPJpxWz;
            int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.qLLw0g;
            int iHashCode8 = (((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31) + Boolean.hashCode(this.q1ORKN)) * 31;
            String str8 = this.uTIfLNK0;
            return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
        }

        public final String ivfTYNl() {
            return this.zPJpxWz;
        }

        public final String oZ7qYn() {
            return this.aXYSYCVY;
        }

        public final String osx7Pl0E() {
            return this.eLbhX59K;
        }

        public final String rjljd6i() {
            return this.osx7Pl0E;
        }

        public String toString() {
            return "NotificationContentWrapper(messageId=" + this.eszJ2B0a + ", notificationContent=" + this.aXYSYCVY + ", groupName=" + this.eLbhX59K + ", groupIconUrl=" + this.zDWsfFRp + ", senderName=" + this.ivfTYNl + ", senderIconUrl=" + this.osx7Pl0E + ", createdAt=" + this.dUI84 + ", messageCustomType=" + this.oZ7qYn + ", fileCustomType=" + this.rjljd6i + ", fileUrl=" + this.zPJpxWz + ", channelCustomType=" + this.qLLw0g + ", isFromLocalReply=" + this.q1ORKN + ", fileName=" + this.uTIfLNK0 + ")";
        }

        public final String zDWsfFRp() {
            return this.uTIfLNK0;
        }

        public final String zPJpxWz() {
            return this.ivfTYNl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class XbU7b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.oyaOvpOs(null, null, this);
        }
    }

    public RFQ3AA8(Context context, HicDZW nexusManager, com.paytm.android.chat.data.repository.RFQ3AA8 repository, com.paytm.android.chat.utils.notification.XbU7b notificationManager, S2.MY3jR sessionManager, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR prefs, com.paytm.android.chat.data.MY3jR configStore, com.paytm.android.chat.AAnYcst chatCommunicator, R2.N1vNRFSd analyticsManager, com.paytm.android.chat.managers.file.MY3jR fileCacheManager, p126e3.LNd998w utility, com.paytm.android.chat.usecase.messaging.MY3jR daakRolloutUseCase, UjGBKKw dispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nexusManager, "nexusManager");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(fileCacheManager, "fileCacheManager");
        Intrinsics.checkNotNullParameter(utility, "utility");
        Intrinsics.checkNotNullParameter(daakRolloutUseCase, "daakRolloutUseCase");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.eszJ2B0a = context;
        this.aXYSYCVY = nexusManager;
        this.eLbhX59K = repository;
        this.zDWsfFRp = notificationManager;
        this.ivfTYNl = sessionManager;
        this.osx7Pl0E = prefs;
        this.dUI84 = configStore;
        this.oZ7qYn = chatCommunicator;
        this.rjljd6i = analyticsManager;
        this.zPJpxWz = fileCacheManager;
        this.qLLw0g = utility;
        this.q1ORKN = daakRolloutUseCase;
        this.uTIfLNK0 = dispatcher;
        this.uYRSwDm = RNKsLmd.aXYSYCVY(1, 0, null, 6, null);
        this.jAM6dcNA = MapsKt.emptyMap();
        QLaNltKD qLaNltKDEszJ2B0a = YcaGN.eszJ2B0a(dispatcher.plus(S104V.aXYSYCVY(null, 1, null)).plus(new W7Cnq5(QChIE25g.mK94T)));
        this.rtsRj = qLaNltKDEszJ2B0a;
        Lx1jI.zDWsfFRp(qLaNltKDEszJ2B0a, null, null, new MY3jR(null), 3, null);
    }

    public static final String mTWLV(String str) {
        if (str != null && !StringsKt.isBlank(str)) {
            try {
                return new JSONObject(str).optString("channelName");
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // com.paytm.android.chat.utils.notification.N1vNRFSd
    public void eszJ2B0a() {
        Lx1jI.zDWsfFRp(this.rtsRj, null, null, new LNd998w(null), 3, null);
    }

    public final Notification jAM6dcNA(Context context, int i10, int i11, int i12) {
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        String str2;
        if (i12 > 1) {
            sb2 = new StringBuilder();
            sb2.append(i12);
            str = " chats";
        } else {
            sb2 = new StringBuilder();
            sb2.append(i12);
            str = " chat";
        }
        sb2.append(str);
        String string = sb2.toString();
        if (i11 > 1) {
            sb3 = new StringBuilder();
            sb3.append(i11);
            str2 = " messages";
        } else {
            sb3 = new StringBuilder();
            sb3.append(i11);
            str2 = " message";
        }
        sb3.append(str2);
        String str3 = sb3.toString() + " from " + string;
        O5Z56VT6.N1vNRFSd n1vNRFSdSMxPLer = new O5Z56VT6.N1vNRFSd(context).uYRSwDm(str3).uTIfLNK0(rtsRj(context, i10)).z3luKc(this.oZ7qYn.c1pvtY()).rtsRj(7).ceTXybVl(new O5Z56VT6.W7Cnq5().oZ7qYn(str3)).bsO5Vo(nyeBEo).sMxPLer(true);
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdSMxPLer, "setGroupSummary(...)");
        if (this.mTWLV) {
            n1vNRFSdSMxPLer.rjljd6i(eImdmIyv);
        } else {
            n1vNRFSdSMxPLer.rjljd6i(sMxPLer);
        }
        Notification notificationELbhX59K = n1vNRFSdSMxPLer.eLbhX59K();
        Intrinsics.checkNotNullExpressionValue(notificationELbhX59K, "build(...)");
        return notificationELbhX59K;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:35:0x0115  */
    /* JADX WARN: Code duplicated, block: B:39:0x0149  */
    /* JADX WARN: Code duplicated, block: B:42:0x0151  */
    /* JADX WARN: Code duplicated, block: B:46:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0149 -> B:40:0x014d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object n84TFkA9(android.content.Context r13, java.util.List r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instruction units count: 373
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.utils.notification.RFQ3AA8.n84TFkA9(android.content.Context, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e6 A[Catch: Exception -> 0x00ed, TRY_LEAVE, TryCatch #1 {Exception -> 0x00ed, blocks: (B:35:0x00c7, B:37:0x00e6), top: B:71:0x00c7 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:42:0x0100  */
    /* JADX WARN: Code duplicated, block: B:46:0x011e  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0149 -> B:54:0x014c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0167 -> B:62:0x0168). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object oyaOvpOs(com.paytm.android.chat.utils.notification.RFQ3AA8.C1045RFQ3AA8 r13, java.util.List r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instruction units count: 411
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.utils.notification.RFQ3AA8.oyaOvpOs(com.paytm.android.chat.utils.notification.RFQ3AA8$RFQ3AA8, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String q1ORKN(String str) {
        return str == null ? String.valueOf(SFMiYa.eszJ2B0a()) : str;
    }

    public final void qLLw0g() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.zDWsfFRp.aXYSYCVY(c1pvtY);
            com.paytm.android.chat.utils.notification.XbU7b xbU7b = this.zDWsfFRp;
            String str = eImdmIyv;
            if (xbU7b.zDWsfFRp(str)) {
                return;
            }
            t3jmd7k.AliKj1I.eszJ2B0a();
            NotificationChannel notificationChannelEszJ2B0a = y2bg43qq.W7Cnq5.eszJ2B0a(str, eTQUrp, 2);
            notificationChannelEszJ2B0a.enableLights(false);
            notificationChannelEszJ2B0a.enableVibration(false);
            notificationChannelEszJ2B0a.setShowBadge(false);
            this.zDWsfFRp.eLbhX59K(notificationChannelEszJ2B0a);
        }
    }

    public final int rJCQt16(String str) {
        return Math.abs(str != null ? str.hashCode() : 0) + 90909;
    }

    public final void rjljd6i() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.zDWsfFRp.aXYSYCVY(bsO5Vo);
            com.paytm.android.chat.utils.notification.XbU7b xbU7b = this.zDWsfFRp;
            String str = sMxPLer;
            if (xbU7b.zDWsfFRp(str)) {
                return;
            }
            t3jmd7k.AliKj1I.eszJ2B0a();
            NotificationChannel notificationChannelEszJ2B0a = y2bg43qq.W7Cnq5.eszJ2B0a(str, mK94T, 4);
            notificationChannelEszJ2B0a.enableLights(true);
            notificationChannelEszJ2B0a.enableVibration(true);
            notificationChannelEszJ2B0a.setShowBadge(false);
            this.zDWsfFRp.eLbhX59K(notificationChannelEszJ2B0a);
        }
    }

    public final PendingIntent rtsRj(Context context, int i10) {
        if (context == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("fromFCM", String.valueOf(!this.rJCQt16));
        bundle.putBoolean("fromNotification", true);
        bundle.putString("launch_page", "channel_list");
        bundle.putString(p497q7.SFMiYa.DEEP_LINK_URL, "chat");
        bundle.putString("url", "paytmmp://paytmupdate?featuretype=chat");
        Intent intentUYRSwDm = uYRSwDm(bundle);
        intentUYRSwDm.setPackage(context.getPackageName());
        return PendingIntent.getActivity(context, i10, intentUYRSwDm, 167772160);
    }

    public final PendingIntent uTIfLNK0(String str, int i10, String str2, String str3) {
        if (str == null || Bv3FS.gA0EO(str) == null) {
            return null;
        }
        String strValueOf = String.valueOf(!this.rJCQt16);
        String str4 = this.rJCQt16 ? "InAppChatPushNotification" : "ChatSystemPushNotification";
        Bundle bundle = new Bundle();
        bundle.putString(p524r4.HicDZW.KEY_CHANNEL_URL, str);
        bundle.putString("fromFCM", strValueOf);
        bundle.putBoolean("fromNotification", true);
        bundle.putString("launch_page", "channel");
        bundle.putString(p497q7.SFMiYa.DEEP_LINK_URL, "chat");
        bundle.putString("customType", str2);
        bundle.putString("messageCustomType", str3);
        bundle.putString("url", "paytmmp://chat?featuretype=click_notify&groupChannelUrl=" + str + "&fromFCM=" + strValueOf + "&channelCustomType=" + str2 + "&messageCustomType=" + str3 + "&fromNotification=true&source=" + str4);
        Intent intentUYRSwDm = uYRSwDm(bundle);
        intentUYRSwDm.setPackage(this.eszJ2B0a.getPackageName());
        return PendingIntent.getActivity(this.eszJ2B0a, i10, intentUYRSwDm, 167772160);
    }

    public final Intent uYRSwDm(Bundle bundle) {
        Intent intentNyeBEo = this.oZ7qYn.nyeBEo();
        intentNyeBEo.setAction("com.paytm.notification.OPENED");
        intentNyeBEo.putExtra(p497q7.SFMiYa.NOTIFICATION_BUNDLE, bundle);
        intentNyeBEo.putExtra(p497q7.SFMiYa.IS_FROM_NOTIFICATION, true);
        return intentNyeBEo;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:109:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:116:0x020f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0224  */
    /* JADX WARN: Code duplicated, block: B:124:0x0227  */
    /* JADX WARN: Code duplicated, block: B:127:0x0232  */
    /* JADX WARN: Code duplicated, block: B:25:0x0080  */
    /* JADX WARN: Code duplicated, block: B:27:0x0086  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3 A[PHI: r3 r10 r11
  0x00c3: PHI (r3v13 java.lang.String) = (r3v3 java.lang.String), (r3v14 java.lang.String) binds: [B:48:0x0108, B:36:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x00c3: PHI (r10v7 boolean) = (r10v2 boolean), (r10v8 boolean) binds: [B:48:0x0108, B:36:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x00c3: PHI (r11v15 java.lang.String) = (r11v5 java.lang.String), (r11v18 java.lang.String) binds: [B:48:0x0108, B:36:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v6, types: [T, java.lang.String] */
    public final Object yxejkub(PushBean pushBean, Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        SenderBean senderBean;
        PushBean pushBean2;
        String message;
        T t10;
        boolean zEquals$default;
        String name;
        String profile_url;
        String str;
        String strE13FQ6;
        List<com.paytm.android.chat.bean.jsonbean.LNd998w> files;
        com.paytm.android.chat.bean.jsonbean.LNd998w lNd998w;
        T url;
        T t11;
        com.paytm.android.chat.bean.jsonbean.N1vNRFSd n1vNRFSd2;
        String strAB0u11;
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
        Object obj = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            SenderBean sender = pushBean.getSender();
            com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.eLbhX59K;
            String channel_url = pushBean.getChannel().getChannel_url();
            n1vNRFSd.L$0 = pushBean;
            n1vNRFSd.L$1 = sender;
            n1vNRFSd.label = 1;
            Object objR5PETn = rfq3aa8.r5PETn(channel_url, n1vNRFSd);
            if (objR5PETn == coroutine_suspended) {
                return coroutine_suspended;
            }
            senderBean = sender;
            obj = objR5PETn;
            pushBean2 = pushBean;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            senderBean = (SenderBean) n1vNRFSd.L$1;
            pushBean2 = (PushBean) n1vNRFSd.L$0;
            ResultKt.throwOnFailure(obj);
        }
        p672w2.U080F u080f = (p672w2.U080F) obj;
        long createdAt = pushBean2.getCreatedAt();
        String type = pushBean2.getType();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str2 = "";
        if (u080f == null) {
            message = pushBean2.getMessage();
            t10 = message;
            if (message == null) {
                t10 = "";
            }
        } else {
            String message2 = pushBean2.getMessage();
            if (message2 == null) {
                message2 = "";
            }
            String strCNOKsX = u080f.cNOKsX(message2);
            t10 = strCNOKsX;
            if (strCNOKsX == null) {
                message = pushBean2.getMessage();
                t10 = message;
                if (message == null) {
                    t10 = "";
                }
            }
        }
        objectRef.element = t10;
        String customType = pushBean2.getCustomType();
        String custom_type = pushBean2.getChannel().getCustom_type();
        String lowerCase = null;
        if (u080f != null) {
            zEquals$default = u080f.gGesuy64();
            name = u080f.oG3PNj().oZ7qYn(senderBean.getId());
            if (name == null) {
                name = senderBean.getName();
            }
            String strJAM6dcNA = u080f.oG3PNj().jAM6dcNA(senderBean.getId());
            if (strJAM6dcNA == null) {
                profile_url = senderBean.getProfile_url();
                if (profile_url != null) {
                    str2 = profile_url;
                }
            } else {
                str2 = strJAM6dcNA;
            }
        } else {
            zEquals$default = StringsKt.equals$default(pushBean2.getChannel().getCustom_type(), "p2p::group", false, 2, null);
            if (!ChannelCustomType.Types.P2BK.BANK.equals(pushBean2.getChannel().getCustom_type()) || (name = Bv3FS.gA0EO(mTWLV(pushBean2.getChannel().getData()))) == null) {
                name = senderBean.getName();
            }
            profile_url = senderBean.getProfile_url();
            if (profile_url != null) {
                str2 = profile_url;
            }
        }
        String str3 = str2;
        String str4 = name;
        if (zEquals$default) {
            String name2 = com.paytm.android.chat.utils.GU39Hcg.q1ORKN(com.paytm.android.chat.utils.GU39Hcg.eszJ2B0a, pushBean2.getChannel().getName(), null, 1, null) ? "Group Chat" : pushBean2.getChannel().getName();
            if (u080f != null && (strAB0u11 = u080f.aB0u11()) != null) {
                name2 = strAB0u11;
            }
            strE13FQ6 = u080f != null ? u080f.e13FQ6() : null;
            str = name2;
        } else {
            str = null;
            strE13FQ6 = null;
        }
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
        if (Intrinsics.areEqual(type, "MESG")) {
            objectRef.element = (Intrinsics.areEqual(customType, p497q7.SFMiYa.CONTACT_MSG) || Intrinsics.areEqual(customType, "Contact")) ? "👤 " + objectRef.element : (String) objectRef.element;
        } else if (Intrinsics.areEqual(type, "FILE") && (files = pushBean2.getFiles()) != null && (lNd998w = (com.paytm.android.chat.bean.jsonbean.LNd998w) CollectionsKt.firstOrNull((List) files)) != null) {
            objectRef2.element = lNd998w.getCustom_type();
            List<com.paytm.android.chat.bean.jsonbean.N1vNRFSd> thumbnails = lNd998w.getThumbnails();
            if (thumbnails == null || (n1vNRFSd2 = (com.paytm.android.chat.bean.jsonbean.N1vNRFSd) CollectionsKt.firstOrNull((List) thumbnails)) == null) {
                url = lNd998w.getUrl();
            } else {
                String url2 = n1vNRFSd2.getUrl();
                url = url2;
                if (url2 == null) {
                    url = lNd998w.getUrl();
                }
            }
            objectRef3.element = url;
            String str5 = (String) objectRef2.element;
            if (str5 != null) {
                lowerCase = str5.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            String str6 = "File";
            if (lowerCase != null) {
                switch (lowerCase) {
                    case "image/gif":
                    case "image/png":
                        t11 = "📷 Photo";
                        break;
                    case "File":
                    case "file":
                        t11 = "📄 Document";
                        break;
                    case "Audio":
                        t11 = "🎵 Audio";
                        break;
                    case "Image":
                        t11 = "📷 Photo";
                        break;
                    case "audio":
                        t11 = "🎵 Audio";
                        break;
                    case "image":
                        t11 = "📷 Photo";
                        break;
                    default:
                        t11 = str6;
                        if (!TextUtils.isEmpty((CharSequence) objectRef.element)) {
                            t11 = (String) objectRef.element;
                        }
                        break;
                }
            } else {
                t11 = str6;
                if (!TextUtils.isEmpty((CharSequence) objectRef.element)) {
                    t11 = (String) objectRef.element;
                }
            }
            objectRef.element = t11;
            objectRef4.element = lNd998w.getName();
        }
        return new C1045RFQ3AA8(pushBean2.getMessageId(), (String) objectRef.element, str, strE13FQ6, str4, str3, createdAt, customType, (String) objectRef2.element, (String) objectRef3.element, custom_type, pushBean2.isLocalReplyMsg(), (String) objectRef4.element);
    }

    public final O5Z56VT6.N1vNRFSd zPJpxWz(String str, int i10, C1045RFQ3AA8 c1045rfq3aa8) {
        return new O5Z56VT6.N1vNRFSd(this.eszJ2B0a).yxejkub(c1045rfq3aa8.zPJpxWz()).uYRSwDm(c1045rfq3aa8.oZ7qYn()).uTIfLNK0(uTIfLNK0(str, i10, c1045rfq3aa8.eszJ2B0a(), c1045rfq3aa8.dUI84())).dUI84(true).z3luKc(this.oZ7qYn.c1pvtY()).bsO5Vo(nyeBEo).rjljd6i(eImdmIyv).aNB31q(c1045rfq3aa8.aXYSYCVY()).gA0EO(true);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends AbstractCoroutineContextElement implements QChIE25g {
        public W7Cnq5(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
        }
    }
}
