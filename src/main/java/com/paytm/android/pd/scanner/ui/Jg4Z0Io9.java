package com.paytm.android.pd.scanner.ui;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Jg4Z0Io9 {
    public final boolean aXYSYCVY;
    public final Vibrator eLbhX59K;
    public final boolean eszJ2B0a;
    public final int zDWsfFRp;
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final int osx7Pl0E = 8;
    public static final int[] dUI84 = {93, 98, 103, 108, 113, 118, 123, 129};

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int[] aXYSYCVY() {
            return Jg4Z0Io9.dUI84;
        }

        public final long[] eLbhX59K() {
            return ArraysKt.plus(new long[]{0}, ivfTYNl());
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002a  */
        public final Jg4Z0Io9 eszJ2B0a(Context context, boolean z10, boolean z11) {
            Object objM429constructorimpl;
            Vibrator defaultVibrator;
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                Result.Companion companion = Result.INSTANCE;
                if (Build.VERSION.SDK_INT >= 31) {
                    Object systemService = context.getSystemService("vibrator_manager");
                    VibratorManager vibratorManagerEszJ2B0a = O5Z56VT6.eszJ2B0a(systemService) ? AXWzg4r.eszJ2B0a(systemService) : null;
                    if (vibratorManagerEszJ2B0a != null) {
                        defaultVibrator = vibratorManagerEszJ2B0a.getDefaultVibrator();
                    } else {
                        defaultVibrator = null;
                    }
                } else {
                    Object systemService2 = context.getSystemService("vibrator");
                    if (systemService2 instanceof Vibrator) {
                        defaultVibrator = (Vibrator) systemService2;
                    } else {
                        defaultVibrator = null;
                    }
                }
                objM429constructorimpl = Result.m429constructorimpl(defaultVibrator);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            return new Jg4Z0Io9(z10, z11, (Vibrator) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl), 0, 8, null);
        }

        public final long[] ivfTYNl() {
            int length = (aXYSYCVY().length * 2) - 1;
            long[] jArr = new long[length];
            for (int i10 = 0; i10 < length; i10++) {
                jArr[i10] = i10 % 2 == 0 ? 20L : 51L;
            }
            return jArr;
        }

        public final int[] zDWsfFRp() {
            int length = (aXYSYCVY().length * 2) - 1;
            int[] iArr = new int[length];
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = i10 % 2 == 0 ? Jg4Z0Io9.ivfTYNl.aXYSYCVY()[i10 / 2] : 0;
            }
            return iArr;
        }

        public MY3jR() {
        }
    }

    public Jg4Z0Io9(boolean z10, boolean z11, Vibrator vibrator, int i10) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = vibrator;
        this.zDWsfFRp = i10;
    }

    public final void aXYSYCVY() {
        Unit unit;
        if (zDWsfFRp()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Vibrator vibrator = this.eLbhX59K;
                if (vibrator != null) {
                    vibrator.cancel();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m429constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    public final void eLbhX59K() {
        Vibrator vibrator;
        VibrationEffect vibrationEffectCreateWaveform;
        if (zDWsfFRp() && ivfTYNl() && (vibrator = this.eLbhX59K) != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                if (vibrator.hasVibrator()) {
                    if (vibrator.hasAmplitudeControl()) {
                        MY3jR mY3jR = ivfTYNl;
                        vibrationEffectCreateWaveform = VibrationEffect.createWaveform(mY3jR.ivfTYNl(), mY3jR.zDWsfFRp(), -1);
                    } else {
                        vibrationEffectCreateWaveform = VibrationEffect.createWaveform(ivfTYNl.eLbhX59K(), -1);
                    }
                    vibrator.vibrate(vibrationEffectCreateWaveform);
                    Result.m429constructorimpl(Unit.INSTANCE);
                }
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    public final boolean ivfTYNl() {
        return this.zDWsfFRp >= 26;
    }

    public final boolean zDWsfFRp() {
        return this.eszJ2B0a && this.aXYSYCVY;
    }

    public /* synthetic */ Jg4Z0Io9(boolean z10, boolean z11, Vibrator vibrator, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, z11, vibrator, (i11 & 8) != 0 ? Build.VERSION.SDK_INT : i10);
    }
}
