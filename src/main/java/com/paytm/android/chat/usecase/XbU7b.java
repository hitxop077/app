package com.paytm.android.chat.usecase;

import android.content.Context;
import com.paytm.android.chat.LksRT6;
import com.paytm.android.chat.data.models.messages.ComposeList;
import com.paytm.android.chat.data.models.messages.H8UuVVi;
import com.paytm.android.chat.ui.components.message.ZnYtB8l;
import com.paytm.android.chat.utils.ChatMessageState;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.RNKsLmd;
import p371m2.MapperSeedingConfigV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b implements N1vNRFSd {
    public static int q1ORKN;
    public final com.paytm.android.chat.data.MY3jR aXYSYCVY;
    public final UjGBKKw dUI84;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR eLbhX59K;
    public final Context eszJ2B0a;
    public final p126e3.LNd998w ivfTYNl;
    public final AliKj1I oZ7qYn;
    public final R2.N1vNRFSd osx7Pl0E;
    public final kotlinx.coroutines.flow.HicDZW rjljd6i;
    public final com.paytm.android.chat.AAnYcst zDWsfFRp;
    public static final MY3jR zPJpxWz = new MY3jR(null);
    public static final int qLLw0g = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $channelCustomType;
        final /* synthetic */ com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd $mapperMessage;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd n1vNRFSd, String str, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$mapperMessage = n1vNRFSd;
            this.$channelCustomType = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XbU7b.this.new AAnYcst(this.$mapperMessage, this.$channelCustomType, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            XbU7b.eImdmIyv(XbU7b.this, "convertToSeededMessage", null, 2, null);
            p371m2.MY3jR mY3jRSMxPLer = XbU7b.this.aXYSYCVY.sMxPLer();
            String type = mY3jRSMxPLer.getType();
            String strSMxPLer = XbU7b.this.sMxPLer(true, type);
            String strBsO5Vo = XbU7b.this.bsO5Vo(true, type);
            com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd n1vNRFSd = this.$mapperMessage;
            com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd n1vNRFSdQ1ORKN = com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd.q1ORKN(n1vNRFSd, null, null, false, null, 0L, 0L, null, false, null, null, null, null, null, null, null, false, null, ZnYtB8l.aXYSYCVY(n1vNRFSd.yxejkub(), null, strSMxPLer, strBsO5Vo, null, CollectionsKt.emptyList(), null, 41, null), null, null, null, false, 0, 0, false, false, null, false, 268304383, null);
            XbU7b xbU7b = XbU7b.this;
            String str = this.$channelCustomType;
            String type2 = mY3jRSMxPLer.getType();
            if (type2 == null) {
                type2 = "1";
            }
            xbU7b.rtsRj(str, type2);
            return new com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst(n1vNRFSdQ1ORKN, n1vNRFSdQ1ORKN.zPJpxWz());
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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
            return XbU7b.this.new LNd998w(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x00ae, code lost:
        
            if (r1.emit(r8, r7) == r0) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 1
                r3 = 2
                r4 = 0
                if (r1 == 0) goto L20
                if (r1 == r2) goto L1c
                if (r1 != r3) goto L14
                kotlin.ResultKt.throwOnFailure(r8)
                goto Lb1
            L14:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1c:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L40
            L20:
                kotlin.ResultKt.throwOnFailure(r8)
                com.paytm.android.chat.usecase.XbU7b r8 = com.paytm.android.chat.usecase.XbU7b.this
                java.lang.String r1 = "Refreshing messages state"
                com.paytm.android.chat.usecase.XbU7b.eImdmIyv(r8, r1, r4, r3, r4)
                com.paytm.android.chat.usecase.XbU7b r8 = com.paytm.android.chat.usecase.XbU7b.this
                com.paytm.android.chat.AAnYcst r8 = com.paytm.android.chat.usecase.XbU7b.rjljd6i(r8)
                com.paytm.android.chat.usecase.XbU7b r1 = com.paytm.android.chat.usecase.XbU7b.this
                android.content.Context r1 = com.paytm.android.chat.usecase.XbU7b.qLLw0g(r1)
                r7.label = r2
                r2 = 0
                java.lang.Object r8 = r8.n84TFkA9(r1, r2, r7)
                if (r8 != r0) goto L40
                goto Lb0
            L40:
                com.paytm.android.chat.usecase.Bv3FS r8 = (com.paytm.android.chat.usecase.Bv3FS) r8
                if (r8 != 0) goto L47
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L47:
                com.paytm.android.chat.usecase.XbU7b r1 = com.paytm.android.chat.usecase.XbU7b.this
                java.lang.String r2 = r8.eszJ2B0a()
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                java.lang.String r6 = "New state: "
                r5.append(r6)
                r5.append(r2)
                java.lang.String r2 = r5.toString()
                com.paytm.android.chat.usecase.XbU7b.eImdmIyv(r1, r2, r4, r3, r4)
                com.paytm.android.chat.usecase.XbU7b r1 = com.paytm.android.chat.usecase.XbU7b.this
                com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR r1 = com.paytm.android.chat.usecase.XbU7b.uTIfLNK0(r1)
                java.lang.String r1 = r1.ivfTYNl()
                if (r1 == 0) goto L7f
                java.lang.String r2 = r8.eszJ2B0a()
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
                if (r1 == 0) goto L7f
                com.paytm.android.chat.usecase.XbU7b r1 = com.paytm.android.chat.usecase.XbU7b.this
                java.lang.String r2 = "Old state is same as new state, not updating"
                com.paytm.android.chat.usecase.XbU7b.eImdmIyv(r1, r2, r4, r3, r4)
                goto L8c
            L7f:
                com.paytm.android.chat.usecase.XbU7b r1 = com.paytm.android.chat.usecase.XbU7b.this
                com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR r1 = com.paytm.android.chat.usecase.XbU7b.uTIfLNK0(r1)
                java.lang.String r2 = r8.eszJ2B0a()
                r1.zPJpxWz(r2)
            L8c:
                com.paytm.android.chat.usecase.XbU7b r1 = com.paytm.android.chat.usecase.XbU7b.this
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r5 = "emitting status change to "
                r2.append(r5)
                r2.append(r8)
                java.lang.String r2 = r2.toString()
                com.paytm.android.chat.usecase.XbU7b.eImdmIyv(r1, r2, r4, r3, r4)
                com.paytm.android.chat.usecase.XbU7b r1 = com.paytm.android.chat.usecase.XbU7b.this
                kotlinx.coroutines.flow.AliKj1I r1 = com.paytm.android.chat.usecase.XbU7b.mTWLV(r1)
                r7.label = r3
                java.lang.Object r8 = r1.emit(r8, r7)
                if (r8 != r0) goto Lb1
            Lb0:
                return r0
            Lb1:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.usecase.XbU7b.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $customType;
        final /* synthetic */ boolean $isSenderOfLastMessage;
        final /* synthetic */ String $source;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, String str2, boolean z10, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$customType = str;
            this.$source = str2;
            this.$isSenderOfLastMessage = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = XbU7b.this.new RFQ3AA8(this.$customType, this.$source, this.$isSenderOfLastMessage, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            XbU7b.eImdmIyv(XbU7b.this, "Handling getMapperNonSeededMessage", null, 2, null);
            XbU7b.eImdmIyv(XbU7b.this, "Checking if in rollout", null, 2, null);
            if (!XbU7b.this.zDWsfFRp.uTIfLNK0("mapperWidgetEnable")) {
                XbU7b.eImdmIyv(XbU7b.this, "Not in rollout", null, 2, null);
                return null;
            }
            MapperSeedingConfigV2 mapperSeedingConfigV2RrOpSI = XbU7b.this.aXYSYCVY.rrOpSI();
            XbU7b.eImdmIyv(XbU7b.this, "mapperSeedingConfigV2 " + mapperSeedingConfigV2RrOpSI, null, 2, null);
            if (mapperSeedingConfigV2RrOpSI == null) {
                XbU7b.eImdmIyv(XbU7b.this, "mapperSeedingConfigV2 not available", null, 2, null);
                return null;
            }
            String strIvfTYNl = XbU7b.this.eLbhX59K.ivfTYNl();
            XbU7b.eImdmIyv(XbU7b.this, "Current Mapper seeding status " + strIvfTYNl, null, 2, null);
            if (strIvfTYNl == null || Intrinsics.areEqual(strIvfTYNl, "ACTIVE")) {
                XbU7b.eImdmIyv(XbU7b.this, "Already seeded or no response available, status: " + strIvfTYNl, null, 2, null);
                return null;
            }
            XbU7b.eImdmIyv(XbU7b.this, "Checking for custom type, source customType " + this.$customType, null, 2, null);
            List customType = mapperSeedingConfigV2RrOpSI.getCustomType();
            if (customType == null || customType.isEmpty() || !mapperSeedingConfigV2RrOpSI.getCustomType().contains(this.$customType)) {
                XbU7b.eImdmIyv(XbU7b.this, "Custom type not present in config, custom type: " + this.$customType, null, 2, null);
                return null;
            }
            XbU7b.eImdmIyv(XbU7b.this, "Checking for already shown count " + XbU7b.q1ORKN, null, 2, null);
            int i10 = XbU7b.q1ORKN;
            Integer sessionLimit = mapperSeedingConfigV2RrOpSI.getSessionLimit();
            if (i10 >= (sessionLimit != null ? sessionLimit.intValue() : 0)) {
                XbU7b.eImdmIyv(XbU7b.this, "Not showing as session limit reached, sessionLimit " + mapperSeedingConfigV2RrOpSI.getSessionLimit(), null, 2, null);
                return null;
            }
            XbU7b.q1ORKN++;
            XbU7b.eImdmIyv(XbU7b.this, "Checking for source: " + this.$source, null, 2, null);
            List ipms = mapperSeedingConfigV2RrOpSI.getIpms();
            if (ipms == null) {
                ipms = CollectionsKt.emptyList();
            }
            List opms = mapperSeedingConfigV2RrOpSI.getOpms();
            if (opms == null) {
                opms = CollectionsKt.emptyList();
            }
            if (this.$isSenderOfLastMessage) {
                List list = ipms;
                String str = this.$source;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    do {
                        if (it2.hasNext()) {
                        }
                    } while (!StringsKt.contains((CharSequence) str, (CharSequence) it2.next(), true));
                }
                XbU7b.eImdmIyv(XbU7b.this, "Source not present in ipms", null, 2, null);
                return null;
            }
            List list2 = opms;
            String str2 = this.$source;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it3 = list2.iterator();
                do {
                    if (it3.hasNext()) {
                    }
                } while (!StringsKt.contains((CharSequence) str2, (CharSequence) it3.next(), true));
            }
            XbU7b.eImdmIyv(XbU7b.this, "Source not present in opms", null, 2, null);
            return null;
            XbU7b.eImdmIyv(XbU7b.this, "all conditions met, creating mapper seeding message", null, 2, null);
            p371m2.MY3jR mY3jRSMxPLer = XbU7b.this.aXYSYCVY.sMxPLer();
            com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd n1vNRFSdJAM6dcNA = XbU7b.this.jAM6dcNA(mY3jRSMxPLer, false);
            XbU7b xbU7b = XbU7b.this;
            String str3 = this.$customType;
            String type = mY3jRSMxPLer.getType();
            if (type == null) {
                type = "1";
            }
            xbU7b.oyaOvpOs(str3, strIvfTYNl, type);
            return new com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst(n1vNRFSdJAM6dcNA, "runtime_mapper_widget_id");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public XbU7b(Context context, com.paytm.android.chat.data.MY3jR configStore, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefs, com.paytm.android.chat.AAnYcst communicator, p126e3.LNd998w utility, R2.N1vNRFSd analytics, UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(utility, "utility");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = context;
        this.aXYSYCVY = configStore;
        this.eLbhX59K = sharedPrefs;
        this.zDWsfFRp = communicator;
        this.ivfTYNl = utility;
        this.osx7Pl0E = analytics;
        this.dUI84 = ioDispatcher;
        AliKj1I aliKj1IAXYSYCVY = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this.oZ7qYn = aliKj1IAXYSYCVY;
        this.rjljd6i = kotlinx.coroutines.flow.Lx1jI.eszJ2B0a(aliKj1IAXYSYCVY);
    }

    public static /* synthetic */ void eImdmIyv(XbU7b xbU7b, String str, Throwable th2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th2 = null;
        }
        xbU7b.c1pvtY(str, th2);
    }

    @Override // com.paytm.android.chat.usecase.N1vNRFSd
    public Object aXYSYCVY(Bv3FS bv3FS, Continuation continuation) {
        if (bv3FS == null) {
            return Unit.INSTANCE;
        }
        String strIvfTYNl = this.eLbhX59K.ivfTYNl();
        if (strIvfTYNl != null && Intrinsics.areEqual(strIvfTYNl, bv3FS.eszJ2B0a())) {
            return Unit.INSTANCE;
        }
        this.eLbhX59K.zPJpxWz(bv3FS.eszJ2B0a());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String bsO5Vo(boolean z10, String str) {
        if (z10) {
            return this.ivfTYNl.getString(LksRT6.chat_mapper_widget_success_desc);
        }
        if (str != null) {
            switch (str.hashCode()) {
                case 49:
                    if (str.equals("1")) {
                        return this.ivfTYNl.q1ORKN(LksRT6.chat_mapper_widget_type_1_desc, this.eLbhX59K.getMobileNumber());
                    }
                    break;
                case 50:
                    if (str.equals("2")) {
                        return this.ivfTYNl.q1ORKN(LksRT6.chat_mapper_widget_type_2_desc, this.eLbhX59K.getMobileNumber());
                    }
                    break;
                case 51:
                    if (str.equals("3")) {
                        return this.ivfTYNl.q1ORKN(LksRT6.chat_mapper_widget_type_3_desc, this.eLbhX59K.getMobileNumber());
                    }
                    break;
            }
        }
        return this.ivfTYNl.q1ORKN(LksRT6.chat_mapper_widget_type_1_desc, this.eLbhX59K.getMobileNumber());
    }

    @Override // com.paytm.android.chat.usecase.N1vNRFSd
    public Object eLbhX59K(String str, boolean z10, String str2, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.dUI84, new RFQ3AA8(str, str2, z10, null), continuation);
    }

    @Override // com.paytm.android.chat.usecase.N1vNRFSd
    public Object eszJ2B0a(Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.dUI84, new LNd998w(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.usecase.N1vNRFSd
    public kotlinx.coroutines.flow.HicDZW ivfTYNl() {
        return this.rjljd6i;
    }

    public final com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd jAM6dcNA(p371m2.MY3jR mY3jR, boolean z10) {
        String type = mY3jR.getType();
        String imageUrl = mY3jR.getImageUrl();
        if (imageUrl == null) {
            imageUrl = "https://paytmfirstchat-animation.paytm.com/chat/prod/images/2024/6/upi_number_banner.png";
        }
        String str = imageUrl;
        String strN84TFkA9 = n84TFkA9(type);
        String ctaDeeplink = mY3jR.getCtaDeeplink();
        if (ctaDeeplink == null) {
            ctaDeeplink = "paytmmp://mini-app?aId=bf0fde1e742c426bbaacadab0e33b09e&data=eyJzcGFyYW1zIjp7ImNhblB1bGxEb3duIjpmYWxzZSwic2hvd1RpdGxlQmFyIjpmYWxzZX0sInBhdGgiOiIvIy9tdC91cGktbWFwcGVyIn0=";
        }
        long jEszJ2B0a = com.paytm.android.chat.utils.SFMiYa.eszJ2B0a();
        ZnYtB8l znYtB8l = new ZnYtB8l(null, sMxPLer(z10, type), bsO5Vo(z10, type), str, CollectionsKt.listOf(new H8UuVVi(strN84TFkA9, ctaDeeplink, "DEEPLINK")), null);
        C2.RFQ3AA8 rfq3aa8 = new C2.RFQ3AA8(new androidx.compose.ui.text.LNd998w("", null, null, 6, null), ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList()));
        ChatMessageState chatMessageState = ChatMessageState.READ;
        String strIvfTYNl = com.paytm.android.chat.utils.NUIvmoc.ivfTYNl(jEszJ2B0a);
        Intrinsics.checkNotNullExpressionValue(strIvfTYNl, "formatTimeWithMarker(...)");
        com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd n1vNRFSd = new com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd("runtime_mapper_widget_id", rfq3aa8, true, "", jEszJ2B0a, jEszJ2B0a, "GENERIC_NOTIF", false, "runtime_mapper_widget_id", null, null, null, null, this.ivfTYNl.uTIfLNK0(jEszJ2B0a), null, false, chatMessageState, znYtB8l, strIvfTYNl, null, null, false, 0, 0, false, true, type, false, 14680192, null);
        eImdmIyv(this, "returning mapper widget " + n1vNRFSd, null, 2, null);
        return n1vNRFSd;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String n84TFkA9(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case 49:
                    if (str.equals("1")) {
                        return this.ivfTYNl.getString(LksRT6.chat_mapper_widget_type_1_cta);
                    }
                    break;
                case 50:
                    if (str.equals("2")) {
                        return this.ivfTYNl.getString(LksRT6.chat_mapper_widget_type_2_cta);
                    }
                    break;
                case 51:
                    if (str.equals("3")) {
                        return this.ivfTYNl.getString(LksRT6.chat_mapper_widget_type_3_cta);
                    }
                    break;
            }
        }
        return this.ivfTYNl.getString(LksRT6.chat_mapper_widget_type_1_cta);
    }

    public final void oyaOvpOs(String str, String str2, String str3) {
        R2.N1vNRFSd n1vNRFSd = this.osx7Pl0E;
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.VIEW_MAPPER_WIDGET;
        if (str == null) {
            str = "NA";
        }
        if (str2 == null) {
            str2 = "NA";
        }
        R2.N1vNRFSd.uTIfLNK0(n1vNRFSd, "main-chat-screen", w7Cnq5, new String[]{str, str2}, new String[]{str3}, null, 16, null);
    }

    public final void rtsRj(String str, String str2) {
        R2.N1vNRFSd n1vNRFSd = this.osx7Pl0E;
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.MAPPER_WIDGET_UPDATED;
        if (str == null) {
            str = "NA";
        }
        R2.N1vNRFSd.uTIfLNK0(n1vNRFSd, "main-chat-screen", w7Cnq5, new String[]{str}, new String[]{str2}, null, 16, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String sMxPLer(boolean z10, String str) {
        if (z10) {
            return this.ivfTYNl.getString(LksRT6.chat_mapper_widget_success_title);
        }
        if (str != null) {
            switch (str.hashCode()) {
                case 49:
                    if (str.equals("1")) {
                        return this.ivfTYNl.q1ORKN(LksRT6.chat_mapper_widget_type_1_title, this.eLbhX59K.getMobileNumber());
                    }
                    break;
                case 50:
                    if (str.equals("2")) {
                        return this.ivfTYNl.q1ORKN(LksRT6.chat_mapper_widget_type_2_title, this.eLbhX59K.getMobileNumber());
                    }
                    break;
                case 51:
                    if (str.equals("3")) {
                        return this.ivfTYNl.q1ORKN(LksRT6.chat_mapper_widget_type_3_title, this.eLbhX59K.getMobileNumber());
                    }
                    break;
            }
        }
        return this.ivfTYNl.q1ORKN(LksRT6.chat_mapper_widget_type_1_title, this.eLbhX59K.getMobileNumber());
    }

    @Override // com.paytm.android.chat.usecase.N1vNRFSd
    public Object zDWsfFRp(String str, com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd n1vNRFSd, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.dUI84, new AAnYcst(n1vNRFSd, str, null), continuation);
    }

    public final void c1pvtY(String str, Throwable th2) {
    }
}
