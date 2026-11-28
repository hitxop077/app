package p658vi;

import fxz8mb.GU39Hcg;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.v2.home.ui.MY3jR;
import p506qh.AAnYcst;
import p537ri.Instrument;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 {
    public final Instrument aXYSYCVY;
    public final MY3jR dUI84;
    public final AAnYcst eLbhX59K;
    public final String eszJ2B0a;
    public final float ivfTYNl;
    public final List osx7Pl0E;
    public final float zDWsfFRp;

    public /* synthetic */ RFQ3AA8(String str, Instrument instrument, AAnYcst aAnYcst, float f10, float f11, List list, MY3jR mY3jR, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, instrument, aAnYcst, f10, f11, list, mY3jR);
    }

    public static /* synthetic */ RFQ3AA8 aXYSYCVY(RFQ3AA8 rfq3aa8, String str, Instrument instrument, AAnYcst aAnYcst, float f10, float f11, List list, MY3jR mY3jR, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = rfq3aa8.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            instrument = rfq3aa8.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            aAnYcst = rfq3aa8.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            f10 = rfq3aa8.zDWsfFRp;
        }
        if ((i10 & 16) != 0) {
            f11 = rfq3aa8.ivfTYNl;
        }
        if ((i10 & 32) != 0) {
            list = rfq3aa8.osx7Pl0E;
        }
        if ((i10 & 64) != 0) {
            mY3jR = rfq3aa8.dUI84;
        }
        List list2 = list;
        MY3jR mY3jR2 = mY3jR;
        float f12 = f11;
        AAnYcst aAnYcst2 = aAnYcst;
        return rfq3aa8.eszJ2B0a(str, instrument, aAnYcst2, f10, f12, list2, mY3jR2);
    }

    public final String dUI84() {
        return this.eszJ2B0a;
    }

    public final MY3jR eLbhX59K() {
        return this.dUI84;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && this.eLbhX59K == rfq3aa8.eLbhX59K && GU39Hcg.uTIfLNK0(this.zDWsfFRp, rfq3aa8.zDWsfFRp) && GU39Hcg.uTIfLNK0(this.ivfTYNl, rfq3aa8.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, rfq3aa8.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, rfq3aa8.dUI84);
    }

    public final RFQ3AA8 eszJ2B0a(String str, Instrument instrument, AAnYcst widgetType, float f10, float f11, List list, MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        return new RFQ3AA8(str, instrument, widgetType, f10, f11, list, mY3jR, null);
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Instrument instrument = this.aXYSYCVY;
        int iHashCode2 = (((((((iHashCode + (instrument == null ? 0 : instrument.hashCode())) * 31) + this.eLbhX59K.hashCode()) * 31) + GU39Hcg.uYRSwDm(this.zDWsfFRp)) * 31) + GU39Hcg.uYRSwDm(this.ivfTYNl)) * 31;
        List list = this.osx7Pl0E;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        MY3jR mY3jR = this.dUI84;
        return iHashCode3 + (mY3jR != null ? mY3jR.hashCode() : 0);
    }

    public final float ivfTYNl() {
        return this.ivfTYNl;
    }

    public final AAnYcst oZ7qYn() {
        return this.eLbhX59K;
    }

    public final Instrument osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public final float rjljd6i() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "InstrumentWithTab(tabId=" + this.eszJ2B0a + ", instrument=" + this.aXYSYCVY + ", widgetType=" + this.eLbhX59K + ", width=" + GU39Hcg.yxejkub(this.zDWsfFRp) + ", height=" + GU39Hcg.yxejkub(this.ivfTYNl) + ", gradientColors=" + this.osx7Pl0E + ", checkBalanceState=" + this.dUI84 + ")";
    }

    public final List zDWsfFRp() {
        return this.osx7Pl0E;
    }

    public RFQ3AA8(String str, Instrument instrument, AAnYcst widgetType, float f10, float f11, List list, MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        this.eszJ2B0a = str;
        this.aXYSYCVY = instrument;
        this.eLbhX59K = widgetType;
        this.zDWsfFRp = f10;
        this.ivfTYNl = f11;
        this.osx7Pl0E = list;
        this.dUI84 = mY3jR;
    }

    public /* synthetic */ RFQ3AA8(String str, Instrument instrument, AAnYcst aAnYcst, float f10, float f11, List list, MY3jR mY3jR, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : instrument, aAnYcst, (i10 & 8) != 0 ? GU39Hcg.qLLw0g(0) : f10, (i10 & 16) != 0 ? GU39Hcg.qLLw0g(0) : f11, (i10 & 32) != 0 ? null : list, (i10 & 64) != 0 ? null : mY3jR, null);
    }
}
