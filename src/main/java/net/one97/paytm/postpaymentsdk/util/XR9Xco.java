package net.one97.paytm.postpaymentsdk.util;

import android.content.Context;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener;
import net.one97.paytm.postpaymentsdk.helper.PostPaymentAppCommunicator;
import net.one97.paytm.postpaymentsdk.model.PostPaymentAnalyticsDataModel;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.p002enum.PaymentInstrumentTypes;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class XR9Xco {
    public static final XR9Xco eszJ2B0a = new XR9Xco();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final String aXYSYCVY;
        public final Integer dUI84;
        public final String eLbhX59K;
        public final MY3jR eszJ2B0a;
        public final String ivfTYNl;
        public final Integer osx7Pl0E;
        public final String zDWsfFRp;

        public AAnYcst(MY3jR event, String cm1, String cm2, String str, String cm4, Integer num, Integer num2) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(cm1, "cm1");
            Intrinsics.checkNotNullParameter(cm2, "cm2");
            Intrinsics.checkNotNullParameter(cm4, "cm4");
            this.eszJ2B0a = event;
            this.aXYSYCVY = cm1;
            this.eLbhX59K = cm2;
            this.zDWsfFRp = str;
            this.ivfTYNl = cm4;
            this.osx7Pl0E = num;
            this.dUI84 = num2;
        }

        public final String aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final MY3jR dUI84() {
            return this.eszJ2B0a;
        }

        public final String eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return this.eszJ2B0a == aAnYcst.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, aAnYcst.dUI84);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31;
            String str = this.zDWsfFRp;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.ivfTYNl.hashCode()) * 31;
            Integer num = this.osx7Pl0E;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.dUI84;
            return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
        }

        public final Integer ivfTYNl() {
            return this.osx7Pl0E;
        }

        public final Integer osx7Pl0E() {
            return this.dUI84;
        }

        public String toString() {
            return "RiveTickLine(event=" + this.eszJ2B0a + ", cm1=" + this.aXYSYCVY + ", cm2=" + this.eLbhX59K + ", cm3=" + this.zDWsfFRp + ", cm4=" + this.ivfTYNl + ", cv=" + this.osx7Pl0E + ", cv1=" + this.dUI84 + ")";
        }

        public final String zDWsfFRp() {
            return this.ivfTYNl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        STARTED("rive_started"),
        STATE_CHANGED("rive_state_changed"),
        STATE_COMPLETED("rive_state_completed"),
        ENDED_PRIMARY_CARD_VISIBLE("rive_ended_primary_card_visible");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: cm, reason: collision with root package name */
        private final String f4005cm;

        MY3jR(String str) {
            this.f4005cm = str;
        }

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }

        public final String getCm() {
            return this.f4005cm;
        }
    }

    public final void aXYSYCVY(AAnYcst line, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        IPostPaymentListener ppsListener;
        Context applicationContext;
        Intrinsics.checkNotNullParameter(line, "line");
        try {
            if (Wk.MY3jR.eszJ2B0a.oG3PNj() && (ppsListener = PostPaymentAppCommunicator.getPpsListener()) != null && (applicationContext = ppsListener.getApplicationContext()) != null) {
                RFQ3AA8.zDWsfFRp(RFQ3AA8.eszJ2B0a, applicationContext, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_RIVE_TICK_V1, eszJ2B0a(line), null, null, postPaymentTransactionUIDataModel, 48, null);
            }
        } catch (Exception unused) {
        }
    }

    public final String eLbhX59K(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        PostPaymentAnalyticsDataModel analyticsDataModel;
        PaymentInstrumentTypes ppsPaymnetInstrumentType;
        String strName;
        if (postPaymentTransactionUIDataModel != null && (ppsPaymnetInstrumentType = postPaymentTransactionUIDataModel.getPpsPaymnetInstrumentType()) != null && (strName = ppsPaymnetInstrumentType.name()) != null) {
            return strName;
        }
        String labelPaymentMode = (postPaymentTransactionUIDataModel == null || (analyticsDataModel = postPaymentTransactionUIDataModel.getAnalyticsDataModel()) == null) ? null : analyticsDataModel.getLabelPaymentMode();
        return labelPaymentMode == null ? "" : labelPaymentMode;
    }

    public final String eszJ2B0a(AAnYcst line) {
        Intrinsics.checkNotNullParameter(line, "line");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(line.dUI84().getCm());
        sb2.append(";cm1=");
        sb2.append(line.eszJ2B0a());
        sb2.append(";cm2=");
        sb2.append(line.aXYSYCVY());
        String strELbhX59K = line.eLbhX59K();
        if (strELbhX59K != null) {
            sb2.append(";cm3=");
            sb2.append(strELbhX59K);
        }
        sb2.append(";cm4=");
        sb2.append(line.zDWsfFRp());
        Integer numIvfTYNl = line.ivfTYNl();
        if (numIvfTYNl != null) {
            int iIntValue = numIvfTYNl.intValue();
            sb2.append(";cv=");
            sb2.append(iIntValue);
        }
        Integer numOsx7Pl0E = line.osx7Pl0E();
        if (numOsx7Pl0E != null) {
            int iIntValue2 = numOsx7Pl0E.intValue();
            sb2.append(";cv1=");
            sb2.append(iIntValue2);
        }
        return sb2.toString();
    }
}
