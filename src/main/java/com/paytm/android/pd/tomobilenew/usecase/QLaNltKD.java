package com.paytm.android.pd.tomobilenew.usecase;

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

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class QLaNltKD implements O0DWnU {
    public final H3.MY3jR aXYSYCVY;
    public final kotlinx.coroutines.UjGBKKw eLbhX59K;
    public final K3.MY3jR eszJ2B0a;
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
            return QLaNltKD.this.new AAnYcst(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:45:0x013d  */
        /* JADX WARN: Code duplicated, block: B:47:0x0168  */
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
            p524r4.AXWzg4r aXWzg4rUTIfLNK0 = QLaNltKD.this.aXYSYCVY.uTIfLNK0();
            if (Intrinsics.areEqual(aXWzg4rUTIfLNK0.getEnable(), Boxing.boxBoolean(false))) {
                QLaNltKD.this.osx7Pl0E("reminder config is disabled, now showing reminder button");
                return new FsJiNjAN(false, false, false, 0L, 0L);
            }
            Integer intervalMinutes = aXWzg4rUTIfLNK0.getIntervalMinutes();
            int iIntValue = intervalMinutes != null ? intervalMinutes.intValue() : 1440;
            Integer showCount = aXWzg4rUTIfLNK0.getShowCount();
            int iIntValue2 = showCount != null ? showCount.intValue() : 3;
            Long tooltipAutoDismissMillis = aXWzg4rUTIfLNK0.getTooltipAutoDismissMillis();
            long jLongValue = tooltipAutoDismissMillis != null ? tooltipAutoDismissMillis.longValue() : p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY;
            Long showAfterMillis = aXWzg4rUTIfLNK0.getShowAfterMillis();
            long jLongValue2 = showAfterMillis != null ? showAfterMillis.longValue() : 2000L;
            int iBsO5Vo = QLaNltKD.this.eszJ2B0a.bsO5Vo();
            Long lUYRSwDm = QLaNltKD.this.eszJ2B0a.uYRSwDm();
            long jCurrentTimeMillis = System.currentTimeMillis();
            QLaNltKD.this.osx7Pl0E("maxShowCount " + iIntValue2 + ", shownCount " + iBsO5Vo + ", canShow " + (iBsO5Vo < iIntValue2));
            QLaNltKD qLaNltKD = QLaNltKD.this;
            String strDUI85 = qLaNltKD.dUI84(jCurrentTimeMillis);
            if (lUYRSwDm != null) {
                l10 = lUYRSwDm;
                strDUI84 = QLaNltKD.this.dUI84(l10.longValue());
            } else {
                l10 = lUYRSwDm;
                strDUI84 = null;
            }
            qLaNltKD.osx7Pl0E("currentTime " + strDUI85 + ", lastShownTS " + strDUI84);
            if (iBsO5Vo >= iIntValue2) {
                return new FsJiNjAN(true, false, false, jLongValue2, jLongValue);
            }
            if (l10 != null) {
                int iLongValue = (int) ((jCurrentTimeMillis - l10.longValue()) / ((long) 60000));
                QLaNltKD.this.osx7Pl0E(iLongValue + " minutes since last time anim and tooltip shown");
                if (iLongValue < iIntValue) {
                    z10 = false;
                }
                QLaNltKD.this.osx7Pl0E("intervalTime of " + iIntValue + " minutes exceeded ? " + z10);
                if (z10) {
                    QLaNltKD.this.osx7Pl0E("show reminder without animation and don't show tooltip");
                    return new FsJiNjAN(true, false, false, jLongValue2, jLongValue);
                }
                QLaNltKD.this.osx7Pl0E("show tooltip and reminder with animation");
                QLaNltKD.this.eszJ2B0a.eszJ2B0a(Boxing.boxLong(System.currentTimeMillis()));
                QLaNltKD.this.eszJ2B0a.aXYSYCVY(iBsO5Vo + 1);
                return new FsJiNjAN(true, true, true, jLongValue2, jLongValue);
            }
            QLaNltKD.this.osx7Pl0E("lastShownTS is null, reminder anim and tooltip will be shown for first time");
            z10 = true;
            QLaNltKD.this.osx7Pl0E("intervalTime of " + iIntValue + " minutes exceeded ? " + z10);
            if (z10) {
                QLaNltKD.this.osx7Pl0E("show reminder without animation and don't show tooltip");
                return new FsJiNjAN(true, false, false, jLongValue2, jLongValue);
            }
            QLaNltKD.this.osx7Pl0E("show tooltip and reminder with animation");
            QLaNltKD.this.eszJ2B0a.eszJ2B0a(Boxing.boxLong(System.currentTimeMillis()));
            QLaNltKD.this.eszJ2B0a.aXYSYCVY(iBsO5Vo + 1);
            return new FsJiNjAN(true, true, true, jLongValue2, jLongValue);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super FsJiNjAN> continuation) {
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

    public QLaNltKD(K3.MY3jR prefs, H3.MY3jR configStore, kotlinx.coroutines.UjGBKKw ioDispatcher) {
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

    @Override // com.paytm.android.pd.tomobilenew.usecase.O0DWnU
    public Object eszJ2B0a(Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.eLbhX59K, new AAnYcst(null), continuation);
    }

    public final void osx7Pl0E(String str) {
    }
}
