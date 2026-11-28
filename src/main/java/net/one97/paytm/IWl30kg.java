package net.one97.paytm;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class IWl30kg {
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends IWl30kg {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final Function1 zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String settingName, String buttonText, Function1 buttonAction) {
            super(settingName, null);
            Intrinsics.checkNotNullParameter(settingName, "settingName");
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            Intrinsics.checkNotNullParameter(buttonAction, "buttonAction");
            this.aXYSYCVY = settingName;
            this.eLbhX59K = buttonText;
            this.zDWsfFRp = buttonAction;
        }

        public final Function1 aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final String eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp);
        }

        public int hashCode() {
            return (((this.aXYSYCVY.hashCode() * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode();
        }

        public String toString() {
            return "SettingEditText(settingName=" + this.aXYSYCVY + ", buttonText=" + this.eLbhX59K + ", buttonAction=" + this.zDWsfFRp + ")";
        }

        public final String zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends IWl30kg {
        public final String aXYSYCVY;
        public final Function0 eLbhX59K;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String settingName, Function0 buttonAction) {
            super(settingName, null);
            Intrinsics.checkNotNullParameter(settingName, "settingName");
            Intrinsics.checkNotNullParameter(buttonAction, "buttonAction");
            this.aXYSYCVY = settingName;
            this.eLbhX59K = buttonAction;
        }

        public final Function0 aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final String eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
        }

        public int hashCode() {
            return (this.aXYSYCVY.hashCode() * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "SettingButton(settingName=" + this.aXYSYCVY + ", buttonAction=" + this.eLbhX59K + ")";
        }
    }

    public /* synthetic */ IWl30kg(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends IWl30kg {
        public final String aXYSYCVY;
        public final net.one97.paytm.phoenix.util.TPlO3 eLbhX59K;
        public final String zDWsfFRp;

        public /* synthetic */ RFQ3AA8(String str, net.one97.paytm.phoenix.util.TPlO3 tPlO3, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, tPlO3, (i10 & 4) != 0 ? "" : str2);
        }

        public final String aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final net.one97.paytm.phoenix.util.TPlO3 eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && this.eLbhX59K == rfq3aa8.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, rfq3aa8.zDWsfFRp);
        }

        public int hashCode() {
            return (((this.aXYSYCVY.hashCode() * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode();
        }

        public String toString() {
            return "SettingSwitch(settingName=" + this.aXYSYCVY + ", settingKey=" + this.eLbhX59K + ", settingDescription=" + this.zDWsfFRp + ")";
        }

        public final String zDWsfFRp() {
            return this.aXYSYCVY;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String settingName, net.one97.paytm.phoenix.util.TPlO3 settingKey, String settingDescription) {
            super(settingName, null);
            Intrinsics.checkNotNullParameter(settingName, "settingName");
            Intrinsics.checkNotNullParameter(settingKey, "settingKey");
            Intrinsics.checkNotNullParameter(settingDescription, "settingDescription");
            this.aXYSYCVY = settingName;
            this.eLbhX59K = settingKey;
            this.zDWsfFRp = settingDescription;
        }
    }

    public IWl30kg(String str) {
        this.eszJ2B0a = str;
    }
}
