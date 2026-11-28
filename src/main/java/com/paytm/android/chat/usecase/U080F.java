package com.paytm.android.chat.usecase;

import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import p217h2.ChatReminderButtonConfig;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class U080F implements SFMiYa {
    public final com.paytm.android.chat.data.MY3jR aXYSYCVY;
    public final UjGBKKw eLbhX59K;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return U080F.this.new AAnYcst(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:45:0x013d  */
        /* JADX WARN: Code duplicated, block: B:47:0x0166  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Long l10;
            String strDUI84;
            boolean z10;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ChatReminderButtonConfig chatReminderButtonConfigYdGaB1bU = U080F.this.aXYSYCVY.ydGaB1bU();
            if (Intrinsics.areEqual(chatReminderButtonConfigYdGaB1bU.getEnable(), Boxing.boxBoolean(false))) {
                U080F.this.osx7Pl0E("reminder config is disabled, dont show tooltip");
                return new VVpVRy(false, 0L, 0L);
            }
            Integer intervalMinutes = chatReminderButtonConfigYdGaB1bU.getIntervalMinutes();
            int iIntValue = intervalMinutes != null ? intervalMinutes.intValue() : 1440;
            Integer showCount = chatReminderButtonConfigYdGaB1bU.getShowCount();
            int iIntValue2 = showCount != null ? showCount.intValue() : 3;
            Long tooltipAutoDismissMillis = chatReminderButtonConfigYdGaB1bU.getTooltipAutoDismissMillis();
            long jLongValue = tooltipAutoDismissMillis != null ? tooltipAutoDismissMillis.longValue() : p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY;
            Long showAfterMillis = chatReminderButtonConfigYdGaB1bU.getShowAfterMillis();
            long jLongValue2 = showAfterMillis != null ? showAfterMillis.longValue() : 2000L;
            int iOsx7Pl0E = U080F.this.eszJ2B0a.osx7Pl0E();
            Long lYxejkub = U080F.this.eszJ2B0a.yxejkub();
            long jEszJ2B0a = com.paytm.android.chat.utils.SFMiYa.eszJ2B0a();
            U080F.this.osx7Pl0E("maxShowCount " + iIntValue2 + ", shownCount " + iOsx7Pl0E + ", canShow " + (iOsx7Pl0E < iIntValue2));
            U080F u080f = U080F.this;
            String strDUI85 = u080f.dUI84(jEszJ2B0a);
            if (lYxejkub != null) {
                l10 = lYxejkub;
                strDUI84 = U080F.this.dUI84(l10.longValue());
            } else {
                l10 = lYxejkub;
                strDUI84 = null;
            }
            u080f.osx7Pl0E("currentTime " + strDUI85 + ", lastShownTS " + strDUI84);
            if (iOsx7Pl0E >= iIntValue2) {
                U080F.this.osx7Pl0E("don't show tooltip");
                return new VVpVRy(false, jLongValue2, jLongValue);
            }
            if (l10 != null) {
                int iLongValue = (int) ((jEszJ2B0a - l10.longValue()) / ((long) 60000));
                U080F.this.osx7Pl0E(iLongValue + " minutes since last time tooltip shown");
                if (iLongValue < iIntValue) {
                    z10 = false;
                }
                U080F.this.osx7Pl0E("intervalTime of " + iIntValue + " minutes exceeded ? " + z10);
                if (z10) {
                    U080F.this.osx7Pl0E("don't show tooltip");
                    return new VVpVRy(false, jLongValue2, jLongValue);
                }
                U080F.this.osx7Pl0E("show tooltip");
                U080F.this.eszJ2B0a.eszJ2B0a(Boxing.boxLong(com.paytm.android.chat.utils.SFMiYa.eszJ2B0a()));
                U080F.this.eszJ2B0a.aXYSYCVY(iOsx7Pl0E + 1);
                return new VVpVRy(true, jLongValue2, jLongValue);
            }
            U080F.this.osx7Pl0E("lastShownTS is null, tooltip will be shown for first time");
            z10 = true;
            U080F.this.osx7Pl0E("intervalTime of " + iIntValue + " minutes exceeded ? " + z10);
            if (z10) {
                U080F.this.osx7Pl0E("don't show tooltip");
                return new VVpVRy(false, jLongValue2, jLongValue);
            }
            U080F.this.osx7Pl0E("show tooltip");
            U080F.this.eszJ2B0a.eszJ2B0a(Boxing.boxLong(com.paytm.android.chat.utils.SFMiYa.eszJ2B0a()));
            U080F.this.eszJ2B0a.aXYSYCVY(iOsx7Pl0E + 1);
            return new VVpVRy(true, jLongValue2, jLongValue);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super VVpVRy> continuation) {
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

    public U080F(com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR prefs, com.paytm.android.chat.data.MY3jR configStore, UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = prefs;
        this.aXYSYCVY = configStore;
        this.eLbhX59K = ioDispatcher;
    }

    public final String dUI84(long j10) {
        String str = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.ENGLISH).format(Long.valueOf(j10));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.paytm.android.chat.usecase.SFMiYa
    public Object eszJ2B0a(Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.eLbhX59K, new AAnYcst(null), continuation);
    }

    public final void osx7Pl0E(String str) {
    }
}
