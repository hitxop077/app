package net.one97.paytm.phoenix.analytics;

import com.paytmbank.walletnew.utilitycommon.GAConstants;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.util.ContainerType;
import net.one97.storefront.utils.GAUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class W7Cnq5 {
    public String aXYSYCVY;
    public String bsO5Vo;
    public String c1pvtY;
    public String dUI84;
    public String eImdmIyv;
    public final ContainerType eLbhX59K;
    public String eTQUrp;
    public String egsKh;
    public String eszJ2B0a;
    public String fk0tr;
    public String gA0EO;
    public String ivfTYNl;
    public String jAM6dcNA;
    public String jdF33N;
    public String mK94T;
    public String mTWLV;
    public String n84TFkA9;
    public String nyeBEo;
    public String oZ7qYn;
    public String osx7Pl0E;
    public String oyaOvpOs;
    public String q1ORKN;
    public String qLLw0g;
    public String rJCQt16;
    public String rjljd6i;
    public String rtsRj;
    public String sMxPLer;
    public String uTIfLNK0;
    public String uYRSwDm;
    public String wtGiK9b;
    public String yxejkub;
    public String z3luKc;
    public final String zDWsfFRp;
    public String zPJpxWz;

    public W7Cnq5(String eventCategory, String screenName, ContainerType containerType) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.eszJ2B0a = eventCategory;
        this.aXYSYCVY = screenName;
        this.eLbhX59K = containerType;
        this.zDWsfFRp = GU39Hcg.zDWsfFRp();
        this.ivfTYNl = GU39Hcg.aXYSYCVY();
        this.osx7Pl0E = GU39Hcg.aXYSYCVY();
        this.dUI84 = GU39Hcg.eszJ2B0a();
    }

    public final W7Cnq5 aXYSYCVY(String eventAction) {
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        this.dUI84 = eventAction;
        return this;
    }

    public final W7Cnq5 bsO5Vo(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.sMxPLer = value;
        return this;
    }

    public final W7Cnq5 c1pvtY(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.eImdmIyv = value;
        return this;
    }

    public final String ceTXybVl() {
        return this.osx7Pl0E;
    }

    public final String d3penA() {
        return this.nyeBEo;
    }

    public final W7Cnq5 dUI84(String eventLabel) {
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        this.qLLw0g = eventLabel;
        return this;
    }

    public final W7Cnq5 eImdmIyv(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.eTQUrp = value;
        return this;
    }

    public final W7Cnq5 eLbhX59K(String eventLabel) {
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        this.oZ7qYn = eventLabel;
        return this;
    }

    public final W7Cnq5 eTQUrp(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.z3luKc = value;
        return this;
    }

    public final String egsKh() {
        return this.rJCQt16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, w7Cnq5.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, w7Cnq5.aXYSYCVY) && this.eLbhX59K == w7Cnq5.eLbhX59K;
    }

    public final W7Cnq5 eszJ2B0a(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.ivfTYNl = value;
        return this;
    }

    public final String f4bPf() {
        return this.eTQUrp;
    }

    public final String fk0tr() {
        return this.ivfTYNl;
    }

    public final HashMap gA0EO() {
        HashMap map = new HashMap();
        map.put("vertical_name", this.zDWsfFRp);
        map.put("event_category", this.eszJ2B0a);
        map.put("event_action", this.dUI84);
        map.put("screenName", this.aXYSYCVY);
        String str = this.oZ7qYn;
        if (str != null) {
            map.put("event_label", str);
        }
        String str2 = this.rjljd6i;
        if (str2 != null) {
            map.put(SDKConstants.EVENT_KEY_EVENT_LABEL1, str2);
        }
        String str3 = this.zPJpxWz;
        if (str3 != null) {
            map.put("event_label2", str3);
        }
        String str4 = this.qLLw0g;
        if (str4 != null) {
            map.put("event_label3", str4);
        }
        String str5 = this.q1ORKN;
        if (str5 != null) {
            map.put("event_label4", str5);
        }
        String str6 = this.uTIfLNK0;
        if (str6 != null) {
            map.put("event_label5", str6);
        }
        String str7 = this.uYRSwDm;
        if (str7 != null) {
            map.put("event_label6", str7);
        }
        String str8 = this.yxejkub;
        if (str8 != null) {
            map.put("event_label7", str8);
        }
        String str9 = this.mTWLV;
        if (str9 != null) {
            map.put("event_label8", str9);
        }
        String str10 = this.rJCQt16;
        if (str10 != null) {
            map.put("event_label9", str10);
        }
        String str11 = this.jAM6dcNA;
        if (str11 != null) {
            map.put("event_label10", str11);
        }
        String str12 = this.rtsRj;
        if (str12 != null) {
            map.put(GAConstants.PULSE_HC1, str12);
        }
        String str13 = this.oyaOvpOs;
        if (str13 != null) {
            map.put(GAConstants.PULSE_HC2, str13);
        }
        String str14 = this.n84TFkA9;
        if (str14 != null) {
            map.put("pulse_hc3", str14);
        }
        String str15 = this.bsO5Vo;
        if (str15 != null) {
            map.put("pulse_hc4", str15);
        }
        String str16 = this.sMxPLer;
        if (str16 != null) {
            map.put("pulse_hc5", str16);
        }
        String str17 = this.c1pvtY;
        if (str17 != null) {
            map.put("pulse_hc6", str17);
        }
        String str18 = this.eImdmIyv;
        if (str18 != null) {
            map.put("pulse_hc7", str18);
        }
        String strEszJ2B0a = this.eTQUrp;
        if (strEszJ2B0a == null) {
            strEszJ2B0a = net.one97.paytm.phoenix.util.LNd998w.eszJ2B0a(this.eLbhX59K);
        }
        map.put("pulse_hc8", strEszJ2B0a);
        String str19 = this.mK94T;
        if (str19 != null) {
            map.put("pulse_hc9", str19);
        }
        String str20 = this.nyeBEo;
        if (str20 != null) {
            map.put("pulse_hc10", str20);
        }
        String str21 = this.wtGiK9b;
        if (str21 != null) {
            map.put("utm_source", str21);
        }
        String str22 = this.jdF33N;
        if (str22 != null) {
            map.put("utm_campaign", str22);
        }
        String str23 = this.gA0EO;
        if (str23 != null) {
            map.put("utm_medium", str23);
        }
        String str24 = this.fk0tr;
        if (str24 != null) {
            map.put("eventLabelReferrer", str24);
        }
        String str25 = this.z3luKc;
        if (str25 != null) {
            map.put("sessionDuration", str25);
        }
        map.put(GAUtil.EVENT, this.ivfTYNl);
        map.put("eventType", this.osx7Pl0E);
        String str26 = this.egsKh;
        if (str26 != null) {
            map.put(SFMiYa.KEY_EVENT_NAME, str26);
        }
        return map;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        ContainerType containerType = this.eLbhX59K;
        return iHashCode + (containerType == null ? 0 : containerType.hashCode());
    }

    public final W7Cnq5 ivfTYNl(String eventLabel) {
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        this.jAM6dcNA = eventLabel;
        return this;
    }

    public final W7Cnq5 jAM6dcNA(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.nyeBEo = value;
        return this;
    }

    public final W7Cnq5 jdF33N(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.wtGiK9b = value;
        return this;
    }

    public final W7Cnq5 mK94T(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.mK94T = value;
        return this;
    }

    public final W7Cnq5 mTWLV(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.osx7Pl0E = value;
        return this;
    }

    public final W7Cnq5 n84TFkA9(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.bsO5Vo = value;
        return this;
    }

    public final W7Cnq5 nyeBEo(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.jdF33N = value;
        return this;
    }

    public final W7Cnq5 oZ7qYn(String eventLabel) {
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        this.q1ORKN = eventLabel;
        return this;
    }

    public final W7Cnq5 osx7Pl0E(String eventLabel) {
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        this.zPJpxWz = eventLabel;
        return this;
    }

    public final W7Cnq5 oyaOvpOs(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.n84TFkA9 = value;
        return this;
    }

    public final W7Cnq5 q1ORKN(String eventLabel) {
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        this.mTWLV = eventLabel;
        return this;
    }

    public final W7Cnq5 qLLw0g(String eventLabel) {
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        this.yxejkub = eventLabel;
        return this;
    }

    public final W7Cnq5 rJCQt16(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.rtsRj = value;
        return this;
    }

    public final W7Cnq5 rjljd6i(String eventLabel) {
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        this.uTIfLNK0 = eventLabel;
        return this;
    }

    public final W7Cnq5 rtsRj(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.oyaOvpOs = value;
        return this;
    }

    public final W7Cnq5 sMxPLer(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.c1pvtY = value;
        return this;
    }

    public String toString() {
        return "PhoenixPulseAnalyticsData(eventCategory=" + this.eszJ2B0a + ", screenName=" + this.aXYSYCVY + ", containerType=" + this.eLbhX59K + ")";
    }

    public final W7Cnq5 uTIfLNK0(String eventLabel) {
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        this.rJCQt16 = eventLabel;
        return this;
    }

    public final W7Cnq5 uYRSwDm(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.fk0tr = value;
        return this;
    }

    public final W7Cnq5 wtGiK9b(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.gA0EO = value;
        return this;
    }

    public final W7Cnq5 yxejkub(String str) {
        this.egsKh = str;
        return this;
    }

    public final String z3luKc() {
        return this.zPJpxWz;
    }

    public final W7Cnq5 zDWsfFRp(String eventLabel) {
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        this.rjljd6i = eventLabel;
        return this;
    }

    public final W7Cnq5 zPJpxWz(String eventLabel) {
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        this.uYRSwDm = eventLabel;
        return this;
    }
}
