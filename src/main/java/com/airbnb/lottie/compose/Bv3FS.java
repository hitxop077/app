package com.airbnb.lottie.compose;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.H8UuVVi;
import kotlinx.coroutines.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Bv3FS implements Lx1jI {
    public final H8UuVVi njNibPNp = RkdvoZ.aXYSYCVY(null, 1, null);
    public final FjjWA4N vo5p9AUA = AWBQ0Hz.ivfTYNl(null, null, 2, null);
    public final FjjWA4N gmzPK = AWBQ0Hz.ivfTYNl(null, null, 2, null);
    public final QwG7ExJ zYD7SXW6 = SvaBAkIt.ivfTYNl(new RFQ3AA8());
    public final QwG7ExJ xINpNt2d = SvaBAkIt.ivfTYNl(new MY3jR());
    public final QwG7ExJ fdmP9GD = SvaBAkIt.ivfTYNl(new AAnYcst());
    public final QwG7ExJ vskcqLTQ = SvaBAkIt.ivfTYNl(new LNd998w());

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        public AAnYcst() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(Bv3FS.this.aXYSYCVY() != null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        public LNd998w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(Bv3FS.this.getValue() != null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf((Bv3FS.this.getValue() == null && Bv3FS.this.aXYSYCVY() == null) ? false : true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        public RFQ3AA8() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(Bv3FS.this.getValue() == null && Bv3FS.this.aXYSYCVY() == null);
        }
    }

    @Override // com.airbnb.lottie.compose.Lx1jI
    public Throwable aXYSYCVY() {
        return (Throwable) this.gmzPK.getValue();
    }

    public final void fk0tr(com.airbnb.lottie.HicDZW hicDZW) {
        this.vo5p9AUA.setValue(hicDZW);
    }

    public final void gA0EO(Throwable th2) {
        this.gmzPK.setValue(th2);
    }

    public boolean jdF33N() {
        return ((Boolean) this.vskcqLTQ.getValue()).booleanValue();
    }

    public final synchronized void q1ORKN(com.airbnb.lottie.HicDZW composition) {
        Intrinsics.checkNotNullParameter(composition, "composition");
        if (sMxPLer()) {
            return;
        }
        fk0tr(composition);
        this.njNibPNp.uYRSwDm(composition);
    }

    @Override // com.airbnb.lottie.compose.Lx1jI
    public boolean rtsRj() {
        return ((Boolean) this.fdmP9GD.getValue()).booleanValue();
    }

    public boolean sMxPLer() {
        return ((Boolean) this.xINpNt2d.getValue()).booleanValue();
    }

    public final synchronized void yxejkub(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (sMxPLer()) {
            return;
        }
        gA0EO(error);
        this.njNibPNp.eszJ2B0a(error);
    }

    @Override // androidx.compose.runtime.QwG7ExJ
    public com.airbnb.lottie.HicDZW getValue() {
        return (com.airbnb.lottie.HicDZW) this.vo5p9AUA.getValue();
    }
}
