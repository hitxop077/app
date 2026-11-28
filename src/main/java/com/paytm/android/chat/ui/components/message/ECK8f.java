package com.paytm.android.chat.ui.components.message;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface ECK8f {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements ECK8f {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        public AAnYcst(String buttonText, String str) {
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            this.eszJ2B0a = buttonText;
            this.aXYSYCVY = str;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            String str = this.aXYSYCVY;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "ReferralMessageClick(buttonText=" + this.eszJ2B0a + ", campaignId=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements ECK8f {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final int eszJ2B0a;
        public final String ivfTYNl;
        public final boolean zDWsfFRp;

        public MY3jR(int i10, String buttonText, String str, boolean z10, String str2) {
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            this.eszJ2B0a = i10;
            this.aXYSYCVY = buttonText;
            this.eLbhX59K = str;
            this.zDWsfFRp = z10;
            this.ivfTYNl = str2;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && this.zDWsfFRp == mY3jR.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl);
        }

        public final int eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31;
            String str = this.eLbhX59K;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31;
            String str2 = this.ivfTYNl;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public final boolean ivfTYNl() {
            return this.zDWsfFRp;
        }

        public String toString() {
            return "MainChatScreenGenericCTAClicked(buttonNumber=" + this.eszJ2B0a + ", buttonText=" + this.aXYSYCVY + ", campaignId=" + this.eLbhX59K + ", isMapperMessage=" + this.zDWsfFRp + ", mapperInfoType=" + this.ivfTYNl + ")";
        }

        public final String zDWsfFRp() {
            return this.ivfTYNl;
        }

        public /* synthetic */ MY3jR(int i10, String str, String str2, boolean z10, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, str, str2, (i11 & 8) != 0 ? false : z10, (i11 & 16) != 0 ? null : str3);
        }
    }
}
