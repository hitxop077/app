package Zk;

import android.graphics.RectF;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class HicDZW {
    public final TextView aXYSYCVY;
    public final RectF dUI84;
    public final LottieAnimationView eLbhX59K;
    public final TextView eszJ2B0a;
    public final RectF ivfTYNl;
    public final RectF oZ7qYn;
    public final RectF osx7Pl0E;
    public final RectF rjljd6i;
    public final RectF zDWsfFRp;
    public final float zPJpxWz;

    public HicDZW(TextView nameLabel, TextView amountLabel, LottieAnimationView statusIcon, RectF primaryNameFrame, RectF primaryAmountFrame, RectF primaryStatusIconFrame, RectF stickyNameFrame, RectF stickyAmountFrame, RectF stickyStatusIconFrame, float f10) {
        Intrinsics.checkNotNullParameter(nameLabel, "nameLabel");
        Intrinsics.checkNotNullParameter(amountLabel, "amountLabel");
        Intrinsics.checkNotNullParameter(statusIcon, "statusIcon");
        Intrinsics.checkNotNullParameter(primaryNameFrame, "primaryNameFrame");
        Intrinsics.checkNotNullParameter(primaryAmountFrame, "primaryAmountFrame");
        Intrinsics.checkNotNullParameter(primaryStatusIconFrame, "primaryStatusIconFrame");
        Intrinsics.checkNotNullParameter(stickyNameFrame, "stickyNameFrame");
        Intrinsics.checkNotNullParameter(stickyAmountFrame, "stickyAmountFrame");
        Intrinsics.checkNotNullParameter(stickyStatusIconFrame, "stickyStatusIconFrame");
        this.eszJ2B0a = nameLabel;
        this.aXYSYCVY = amountLabel;
        this.eLbhX59K = statusIcon;
        this.zDWsfFRp = primaryNameFrame;
        this.ivfTYNl = primaryAmountFrame;
        this.osx7Pl0E = primaryStatusIconFrame;
        this.dUI84 = stickyNameFrame;
        this.oZ7qYn = stickyAmountFrame;
        this.rjljd6i = stickyStatusIconFrame;
        this.zPJpxWz = f10;
    }

    public final float aXYSYCVY() {
        return this.zPJpxWz;
    }

    public final LottieAnimationView dUI84() {
        return this.eLbhX59K;
    }

    public final TextView eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HicDZW)) {
            return false;
        }
        HicDZW hicDZW = (HicDZW) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, hicDZW.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, hicDZW.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, hicDZW.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, hicDZW.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, hicDZW.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, hicDZW.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, hicDZW.dUI84) && Intrinsics.areEqual(this.oZ7qYn, hicDZW.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, hicDZW.rjljd6i) && Float.compare(this.zPJpxWz, hicDZW.zPJpxWz) == 0;
    }

    public final TextView eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode()) * 31) + this.oZ7qYn.hashCode()) * 31) + this.rjljd6i.hashCode()) * 31) + Float.hashCode(this.zPJpxWz);
    }

    public final RectF ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final RectF oZ7qYn() {
        return this.oZ7qYn;
    }

    public final RectF osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public final RectF rjljd6i() {
        return this.dUI84;
    }

    public String toString() {
        return "PostPaymentStickyDataModel(nameLabel=" + this.eszJ2B0a + ", amountLabel=" + this.aXYSYCVY + ", statusIcon=" + this.eLbhX59K + ", primaryNameFrame=" + this.zDWsfFRp + ", primaryAmountFrame=" + this.ivfTYNl + ", primaryStatusIconFrame=" + this.osx7Pl0E + ", stickyNameFrame=" + this.dUI84 + ", stickyAmountFrame=" + this.oZ7qYn + ", stickyStatusIconFrame=" + this.rjljd6i + ", animationDistance=" + this.zPJpxWz + ")";
    }

    public final RectF zDWsfFRp() {
        return this.ivfTYNl;
    }

    public final RectF zPJpxWz() {
        return this.rjljd6i;
    }
}
