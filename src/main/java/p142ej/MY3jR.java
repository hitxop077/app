package p142ej;

import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public static final C1350MY3jR q1ORKN = new C1350MY3jR(null);
    public static final int uTIfLNK0 = 0;
    public final String aXYSYCVY;
    public final int dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final boolean ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final String qLLw0g;
    public final Integer rjljd6i;
    public final boolean zDWsfFRp;
    public final String zPJpxWz;

    /* JADX INFO: renamed from: ej.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1350MY3jR {
        public /* synthetic */ C1350MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a(AAnYcst type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return new MY3jR(type.eLbhX59K(), type.ivfTYNl(), type.aXYSYCVY(), type.zDWsfFRp(), type.osx7Pl0E(), type.dUI84(), type.eszJ2B0a(), type.oZ7qYn(), null, null, null);
        }

        public C1350MY3jR() {
        }
    }

    public MY3jR(String title, String description, String imageName, boolean z10, boolean z11, String retryButtonText, int i10, String analyticsFlowName, Integer num, String str, String str2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(imageName, "imageName");
        Intrinsics.checkNotNullParameter(retryButtonText, "retryButtonText");
        Intrinsics.checkNotNullParameter(analyticsFlowName, "analyticsFlowName");
        this.eszJ2B0a = title;
        this.aXYSYCVY = description;
        this.eLbhX59K = imageName;
        this.zDWsfFRp = z10;
        this.ivfTYNl = z11;
        this.osx7Pl0E = retryButtonText;
        this.dUI84 = i10;
        this.oZ7qYn = analyticsFlowName;
        this.rjljd6i = num;
        this.zPJpxWz = str;
        this.qLLw0g = str2;
    }

    public static /* synthetic */ MY3jR aXYSYCVY(MY3jR mY3jR, String str, String str2, String str3, boolean z10, boolean z11, String str4, int i10, String str5, Integer num, String str6, String str7, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = mY3jR.eszJ2B0a;
        }
        if ((i11 & 2) != 0) {
            str2 = mY3jR.aXYSYCVY;
        }
        if ((i11 & 4) != 0) {
            str3 = mY3jR.eLbhX59K;
        }
        if ((i11 & 8) != 0) {
            z10 = mY3jR.zDWsfFRp;
        }
        if ((i11 & 16) != 0) {
            z11 = mY3jR.ivfTYNl;
        }
        if ((i11 & 32) != 0) {
            str4 = mY3jR.osx7Pl0E;
        }
        if ((i11 & 64) != 0) {
            i10 = mY3jR.dUI84;
        }
        if ((i11 & 128) != 0) {
            str5 = mY3jR.oZ7qYn;
        }
        if ((i11 & 256) != 0) {
            num = mY3jR.rjljd6i;
        }
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str6 = mY3jR.zPJpxWz;
        }
        if ((i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str7 = mY3jR.qLLw0g;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        Integer num2 = num;
        String str11 = str4;
        int i12 = i10;
        boolean z12 = z11;
        String str12 = str3;
        return mY3jR.eszJ2B0a(str, str2, str12, z10, z12, str11, i12, str10, num2, str8, str9);
    }

    public final String dUI84() {
        return this.osx7Pl0E;
    }

    public final String eLbhX59K() {
        return this.oZ7qYn;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && this.zDWsfFRp == mY3jR.zDWsfFRp && this.ivfTYNl == mY3jR.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E) && this.dUI84 == mY3jR.dUI84 && Intrinsics.areEqual(this.oZ7qYn, mY3jR.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, mY3jR.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, mY3jR.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, mY3jR.qLLw0g);
    }

    public final MY3jR eszJ2B0a(String title, String description, String imageName, boolean z10, boolean z11, String retryButtonText, int i10, String analyticsFlowName, Integer num, String str, String str2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(imageName, "imageName");
        Intrinsics.checkNotNullParameter(retryButtonText, "retryButtonText");
        Intrinsics.checkNotNullParameter(analyticsFlowName, "analyticsFlowName");
        return new MY3jR(title, description, imageName, z10, z11, retryButtonText, i10, analyticsFlowName, num, str, str2);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode()) * 31) + Integer.hashCode(this.dUI84)) * 31) + this.oZ7qYn.hashCode()) * 31;
        Integer num = this.rjljd6i;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.zPJpxWz;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.qLLw0g;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final int ivfTYNl() {
        return this.dUI84;
    }

    public final boolean oZ7qYn() {
        return this.zDWsfFRp;
    }

    public final String osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final String rjljd6i() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "ErrorDisplayContent(title=" + this.eszJ2B0a + ", description=" + this.aXYSYCVY + ", imageName=" + this.eLbhX59K + ", showRetry=" + this.zDWsfFRp + ", showGoBack=" + this.ivfTYNl + ", retryButtonText=" + this.osx7Pl0E + ", errorCode=" + this.dUI84 + ", analyticsFlowName=" + this.oZ7qYn + ", webViewErrorCode=" + this.rjljd6i + ", webViewErrorDescription=" + this.zPJpxWz + ", errorOccurredOnUrl=" + this.qLLw0g + ")";
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public final String zPJpxWz() {
        return this.zPJpxWz;
    }
}
