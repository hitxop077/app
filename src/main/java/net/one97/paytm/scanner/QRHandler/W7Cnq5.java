package net.one97.paytm.scanner.QRHandler;

import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class W7Cnq5 {
    public final String aXYSYCVY;
    public String dUI84;
    public String eLbhX59K;
    public final String eszJ2B0a;
    public String ivfTYNl;
    public HashMap mTWLV;
    public String oZ7qYn;
    public String osx7Pl0E;
    public String q1ORKN;
    public String qLLw0g;
    public HashMap rJCQt16;
    public String rjljd6i;
    public String uTIfLNK0;
    public String uYRSwDm;
    public HashMap yxejkub;
    public String zDWsfFRp;
    public String zPJpxWz;

    public W7Cnq5(String eventCategory, String screenName) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.eszJ2B0a = eventCategory;
        this.aXYSYCVY = screenName;
    }

    public final W7Cnq5 aXYSYCVY(String str) {
        this.eLbhX59K = str;
        return this;
    }

    public final W7Cnq5 dUI84(String str) {
        this.oZ7qYn = str;
        return this;
    }

    public final W7Cnq5 eLbhX59K(String str) {
        this.zDWsfFRp = str;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, w7Cnq5.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, w7Cnq5.aXYSYCVY);
    }

    public final W7Cnq5 eszJ2B0a(String eventAction) {
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        this.uTIfLNK0 = eventAction;
        return this;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public final W7Cnq5 ivfTYNl(String str) {
        this.osx7Pl0E = str;
        return this;
    }

    public final W7Cnq5 oZ7qYn(String eventLabel) {
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        this.rjljd6i = eventLabel;
        return this;
    }

    public final W7Cnq5 osx7Pl0E(String eventLabel) {
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        this.dUI84 = eventLabel;
        return this;
    }

    public final W7Cnq5 q1ORKN(HashMap map) {
        this.mTWLV = map;
        return this;
    }

    public final W7Cnq5 qLLw0g(HashMap map) {
        this.yxejkub = map;
        return this;
    }

    public final W7Cnq5 rjljd6i(String str) {
        this.uYRSwDm = str;
        return this;
    }

    public String toString() {
        return this.eszJ2B0a + " " + this.aXYSYCVY + " " + this.uTIfLNK0 + " " + this.eLbhX59K + " " + this.uYRSwDm + " " + this.yxejkub + " " + this.zDWsfFRp + " " + this.ivfTYNl + " " + this.osx7Pl0E + " " + this.dUI84 + " " + this.oZ7qYn + " " + this.rjljd6i;
    }

    public final HashMap uYRSwDm() {
        HashMap map = new HashMap();
        map.put("vertical_name", "WALLET");
        map.put("event_category", this.eszJ2B0a);
        map.put("event_action", String.valueOf(this.uTIfLNK0));
        map.put("screenName", this.aXYSYCVY);
        map.put("device_class", Integer.valueOf(p763z6.AAnYcst.Provider.eszJ2B0a().getCode()));
        String str = this.eLbhX59K;
        if (str != null) {
            map.put("event_label", str);
        }
        String str2 = this.zDWsfFRp;
        if (str2 != null) {
            map.put("event_label2", str2);
        }
        String str3 = this.ivfTYNl;
        if (str3 != null) {
            map.put("event_label3", str3);
        }
        String str4 = this.osx7Pl0E;
        if (str4 != null) {
            map.put("event_label4", str4);
        }
        String str5 = this.dUI84;
        if (str5 != null) {
            map.put("event_label5", str5);
        }
        String str6 = this.oZ7qYn;
        if (str6 != null) {
            map.put("event_label6", str6);
        }
        String str7 = this.rjljd6i;
        if (str7 != null) {
            map.put("event_label7", str7);
        }
        String str8 = this.zPJpxWz;
        if (str8 != null) {
            map.put("event_label8", str8);
        }
        String str9 = this.qLLw0g;
        if (str9 != null) {
            map.put("event_label9", str9);
        }
        String str10 = this.q1ORKN;
        if (str10 != null) {
            map.put("event_label10", str10);
        }
        String str11 = this.uYRSwDm;
        if (str11 != null) {
            map.put("event_value", str11);
        }
        HashMap map2 = this.yxejkub;
        if (map2 != null) {
            map.put(GAUtil.KEY_PAGE_EXP, map2);
        }
        HashMap map3 = this.rJCQt16;
        if (map3 != null) {
            map.put(GAUtil.KEY_ITEM_EXP, map3);
        }
        HashMap map4 = this.mTWLV;
        if (map4 != null) {
            map.put(GAUtil.KEY_VIEW_EXP, map4);
        }
        return map;
    }

    public final W7Cnq5 zDWsfFRp(String str) {
        this.ivfTYNl = str;
        return this;
    }

    public final W7Cnq5 zPJpxWz(HashMap map) {
        this.rJCQt16 = map;
        return this;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ W7Cnq5(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i10 & 1) != 0 ? "offline_payments_1" : str;
        if ((i10 & 2) != 0) {
            if (Sm.W7Cnq5.qLLw0g()) {
                str2 = p454op.AAnYcst.zDWsfFRp().getScannerCoreRevampPulseScreenName();
                Intrinsics.checkNotNullExpressionValue(str2, "getScannerCoreRevampPulseScreenName(...)");
            } else {
                str2 = "scanning_QR";
            }
        }
        this(str, str2);
    }

    public final W7Cnq5 uTIfLNK0() {
        return this;
    }
}
