package com.paytm.android.chat.data.repository.datastores.sharedPreference;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.paytm.network.CJRCommonNetworkCall;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.channels.JmXmcSi;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR {
    public final UjGBKKw aXYSYCVY;
    public C6.AAnYcst eLbhX59K;
    public final Context eszJ2B0a;
    public String ivfTYNl;
    public SharedPreferences zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final int dUI84 = 8;

    /* JADX INFO: renamed from: com.paytm.android.chat.data.repository.datastores.sharedPreference.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C0961AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public C0961AAnYcst(Continuation<? super C0961AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new C0961AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxInt(AAnYcst.this.zDWsfFRp.getInt("key_display_unread_count", -1));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Integer> continuation) {
            return ((C0961AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(AAnYcst.this.zDWsfFRp.getBoolean("key_has_reset_display_unread_count", false));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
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
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.eLbhX59K(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ JmXmcSi $$this$callbackFlow;
            final /* synthetic */ String $key;
            int label;
            final /* synthetic */ AAnYcst this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(String str, AAnYcst aAnYcst, JmXmcSi jmXmcSi, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$key = str;
                this.this$0 = aAnYcst;
                this.$$this$callbackFlow = jmXmcSi;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$key, this.this$0, this.$$this$callbackFlow, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (Intrinsics.areEqual("key_display_unread_count", this.$key)) {
                        AAnYcst aAnYcst = this.this$0;
                        this.label = 1;
                        obj = aAnYcst.eTQUrp(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$$this$callbackFlow.eLbhX59K(Boxing.boxInt(((Number) obj).intValue()));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(JmXmcSi jmXmcSi, AAnYcst aAnYcst, SharedPreferences sharedPreferences, String str) {
            Lx1jI.zDWsfFRp(jmXmcSi, p310k3.MY3jR.aXYSYCVY(), null, new MY3jR(str, aAnYcst, jmXmcSi, null), 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(AAnYcst aAnYcst, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
            aAnYcst.zDWsfFRp.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = AAnYcst.this.new RFQ3AA8(continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0063, code lost:
        
            if (kotlinx.coroutines.channels.O5Z56VT6.aXYSYCVY(r3, r4, r5) == r0) goto L16;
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
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L66
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.L$1
                kotlinx.coroutines.channels.JmXmcSi r1 = (kotlinx.coroutines.channels.JmXmcSi) r1
                java.lang.Object r3 = r5.L$0
                kotlinx.coroutines.channels.JmXmcSi r3 = (kotlinx.coroutines.channels.JmXmcSi) r3
                kotlin.ResultKt.throwOnFailure(r6)
                goto L3e
            L26:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = r5.L$0
                r1 = r6
                kotlinx.coroutines.channels.JmXmcSi r1 = (kotlinx.coroutines.channels.JmXmcSi) r1
                com.paytm.android.chat.data.repository.datastores.sharedPreference.AAnYcst r6 = com.paytm.android.chat.data.repository.datastores.sharedPreference.AAnYcst.this
                r5.L$0 = r1
                r5.L$1 = r1
                r5.label = r3
                java.lang.Object r6 = r6.eTQUrp(r5)
                if (r6 != r0) goto L3d
                goto L65
            L3d:
                r3 = r1
            L3e:
                r1.eLbhX59K(r6)
                com.paytm.android.chat.data.repository.datastores.sharedPreference.AAnYcst r6 = com.paytm.android.chat.data.repository.datastores.sharedPreference.AAnYcst.this
                com.paytm.android.chat.data.repository.datastores.sharedPreference.RFQ3AA8 r1 = new com.paytm.android.chat.data.repository.datastores.sharedPreference.RFQ3AA8
                r1.<init>()
                com.paytm.android.chat.data.repository.datastores.sharedPreference.AAnYcst r6 = com.paytm.android.chat.data.repository.datastores.sharedPreference.AAnYcst.this
                android.content.SharedPreferences r6 = com.paytm.android.chat.data.repository.datastores.sharedPreference.AAnYcst.mK94T(r6)
                r6.registerOnSharedPreferenceChangeListener(r1)
                com.paytm.android.chat.data.repository.datastores.sharedPreference.AAnYcst r6 = com.paytm.android.chat.data.repository.datastores.sharedPreference.AAnYcst.this
                com.paytm.android.chat.data.repository.datastores.sharedPreference.LNd998w r4 = new com.paytm.android.chat.data.repository.datastores.sharedPreference.LNd998w
                r4.<init>()
                r6 = 0
                r5.L$0 = r6
                r5.L$1 = r6
                r5.label = r2
                java.lang.Object r6 = kotlinx.coroutines.channels.O5Z56VT6.aXYSYCVY(r3, r4, r5)
                if (r6 != r0) goto L66
            L65:
                return r0
            L66:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.repository.datastores.sharedPreference.AAnYcst.RFQ3AA8.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AAnYcst(Context context, UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = context;
        this.aXYSYCVY = ioDispatcher;
        this.eLbhX59K = C6.AAnYcst.aXYSYCVY.dUI84(context, CJRCommonNetworkCall.VerticalId.CHAT, U080F.FEED);
        SharedPreferences sharedPreferences = context.getSharedPreferences("unread_count_prefs", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.zDWsfFRp = sharedPreferences;
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public void aXYSYCVY(int i10) {
        this.eLbhX59K.eTQUrp("chat_reminder_tooltip_shown_count", i10, false);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public void bsO5Vo(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.eLbhX59K.wtGiK9b(key, str, false);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public String c1pvtY() {
        String str = this.ivfTYNl;
        if (str != null && !Intrinsics.areEqual(str, "-1")) {
            return this.ivfTYNl;
        }
        String userId = getUserId();
        this.ivfTYNl = userId;
        return userId;
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public void clear() {
        this.eLbhX59K.rjljd6i();
        this.ivfTYNl = null;
        this.zDWsfFRp.edit().clear().apply();
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public void dUI84(String key, long j10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.eLbhX59K.nyeBEo(key, j10, false);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public String eImdmIyv() {
        String strMdZSo = p497q7.Lx1jI.mdZSo(this.eszJ2B0a);
        return strMdZSo == null ? "" : strMdZSo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public Object eLbhX59K(Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        SharedPreferences.Editor editor;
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
            SharedPreferences.Editor editorEdit = this.zDWsfFRp.edit();
            n1vNRFSd.L$0 = editorEdit;
            n1vNRFSd.label = 1;
            Object objETQUrp = eTQUrp(n1vNRFSd);
            if (objETQUrp == coroutine_suspended) {
                return coroutine_suspended;
            }
            editor = editorEdit;
            obj = objETQUrp;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            editor = (SharedPreferences.Editor) n1vNRFSd.L$0;
            ResultKt.throwOnFailure(obj);
        }
        int iIntValue = ((Number) obj).intValue();
        editor.putInt("key_display_unread_count", iIntValue == -1 ? 0 : iIntValue + 1);
        editor.apply();
        return Unit.INSTANCE;
    }

    public Object eTQUrp(Continuation continuation) {
        return HicDZW.dUI84(this.aXYSYCVY, new C0961AAnYcst(null), continuation);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public void eszJ2B0a(Long l10) {
        if (l10 == null) {
            this.eLbhX59K.oZ7qYn("chat_last_shown_reminder_tooltip_ts", false);
        } else {
            this.eLbhX59K.nyeBEo("chat_last_shown_reminder_tooltip_ts", l10.longValue(), false);
        }
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public boolean getBoolean(String str, boolean z10) {
        return str == null ? z10 : C6.AAnYcst.q1ORKN(this.eLbhX59K, str, z10, false, 4, null);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public long getLong(String str, long j10) {
        return str == null ? j10 : C6.AAnYcst.oyaOvpOs(this.eLbhX59K, str, j10, false, 4, null);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public String getMobileNumber() {
        return getString("self_profile_mobile_number", "");
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public String getString(String str, String defValue) {
        Intrinsics.checkNotNullParameter(defValue, "defValue");
        if (str == null) {
            return defValue;
        }
        String strSMxPLer = C6.AAnYcst.sMxPLer(this.eLbhX59K, str, defValue, false, 4, null);
        return strSMxPLer == null ? defValue : strSMxPLer;
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public String getUserId() {
        return getString("self_profile_id", "-1");
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public String ivfTYNl() {
        return C6.AAnYcst.sMxPLer(this.eLbhX59K, "mapper-seeding-status", null, false, 4, null);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public void jAM6dcNA(boolean z10) {
        mTWLV("is_regist", z10);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public void mTWLV(String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.eLbhX59K.eImdmIyv(key, z10, false);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public void n84TFkA9(String str) {
        bsO5Vo("self_profile_id", str);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public Object oZ7qYn(Continuation continuation) {
        return HicDZW.dUI84(this.aXYSYCVY, new LNd998w(null), continuation);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public int osx7Pl0E() {
        return this.eLbhX59K.rJCQt16("chat_reminder_tooltip_shown_count", 0, false);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public Object oyaOvpOs(Continuation continuation) {
        SharedPreferences.Editor editorEdit = this.zDWsfFRp.edit();
        editorEdit.putInt("key_display_unread_count", 0);
        editorEdit.putBoolean("key_has_reset_display_unread_count", true);
        editorEdit.apply();
        return Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public boolean q1ORKN() {
        return getBoolean("is_regist", false);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public kotlinx.coroutines.flow.HicDZW qLLw0g() {
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new RFQ3AA8(null));
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public void rJCQt16(Context context) {
        if (context != null) {
            String strUeK9oLv = p497q7.Lx1jI.ueK9oLv(context);
            if (TextUtils.isEmpty(strUeK9oLv)) {
                strUeK9oLv = p497q7.Lx1jI.jQ1un5PA(context);
            }
            bsO5Vo("pf_id", p497q7.Lx1jI.mdZSo(context));
            rjljd6i(strUeK9oLv);
            bsO5Vo("self_profile_mobile_number", p497q7.Lx1jI.jQ1un5PA(context));
            uTIfLNK0(p497q7.Lx1jI.pRC4y(context));
        }
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public void remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.eLbhX59K.oZ7qYn(key, false);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public void rjljd6i(String str) {
        bsO5Vo("self_profile_NAME", str);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public String rtsRj() {
        return getString("self_profile_img", "");
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public String sMxPLer() {
        return getString("self_profile_NAME", "");
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public void uTIfLNK0(String str) {
        bsO5Vo("self_profile_img", str);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public void uYRSwDm() {
        this.eszJ2B0a.deleteSharedPreferences("share_data");
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public Long yxejkub() {
        long jRtsRj = this.eLbhX59K.rtsRj("chat_last_shown_reminder_tooltip_ts", -1L, false);
        if (jRtsRj == -1) {
            return null;
        }
        return Long.valueOf(jRtsRj);
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public boolean zDWsfFRp() {
        return !Intrinsics.areEqual(getUserId(), "-1");
    }

    @Override // com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR
    public void zPJpxWz(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        bsO5Vo("mapper-seeding-status", str);
    }
}
