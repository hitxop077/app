package net.one97.paytm.vipcashback.adapter;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class VI3TfJlk {
    public SFMiYa aXYSYCVY;
    public SFMiYa eszJ2B0a;

    public VI3TfJlk(SFMiYa previousCardState, SFMiYa currentCardState) {
        Intrinsics.checkNotNullParameter(previousCardState, "previousCardState");
        Intrinsics.checkNotNullParameter(currentCardState, "currentCardState");
        this.eszJ2B0a = previousCardState;
        this.aXYSYCVY = currentCardState;
    }

    public static /* synthetic */ VI3TfJlk aXYSYCVY(VI3TfJlk vI3TfJlk, SFMiYa sFMiYa, SFMiYa sFMiYa2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            sFMiYa = vI3TfJlk.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            sFMiYa2 = vI3TfJlk.aXYSYCVY;
        }
        return vI3TfJlk.eszJ2B0a(sFMiYa, sFMiYa2);
    }

    public final SFMiYa eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VI3TfJlk)) {
            return false;
        }
        VI3TfJlk vI3TfJlk = (VI3TfJlk) obj;
        return this.eszJ2B0a == vI3TfJlk.eszJ2B0a && this.aXYSYCVY == vI3TfJlk.aXYSYCVY;
    }

    public final VI3TfJlk eszJ2B0a(SFMiYa previousCardState, SFMiYa currentCardState) {
        Intrinsics.checkNotNullParameter(previousCardState, "previousCardState");
        Intrinsics.checkNotNullParameter(currentCardState, "currentCardState");
        return new VI3TfJlk(previousCardState, currentCardState);
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "ScTxnAnimationState(previousCardState=" + this.eszJ2B0a + ", currentCardState=" + this.aXYSYCVY + ")";
    }

    public final SFMiYa zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ VI3TfJlk(SFMiYa sFMiYa, SFMiYa sFMiYa2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? SFMiYa.NO_CARDS : sFMiYa, (i10 & 2) != 0 ? SFMiYa.CARD_SINGLE_1 : sFMiYa2);
    }
}
