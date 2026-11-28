package p498q8;

import com.paytmbank.oauth.OauthModule;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst eszJ2B0a() {
            return new AAnYcst();
        }

        public MY3jR() {
        }
    }

    public static /* synthetic */ String bsO5Vo(AAnYcst aAnYcst, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        return aAnYcst.n84TFkA9(str, str2);
    }

    public final String aXYSYCVY() {
        return bsO5Vo(this, "oauthFetchUserDetailsUrl", null, 2, null);
    }

    public final boolean c1pvtY() {
        return eLbhX59K("gtmOauthDebContinueIntervene", true);
    }

    public final int dUI84() {
        return mTWLV("gtmDefaultDeBTimeout", 30);
    }

    public final boolean eLbhX59K(String key, boolean z10) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            boolValueOf = OauthModule.getOathDataProvider().getBooleanFromGTM(key, z10);
        } catch (Exception e10) {
            e10.printStackTrace();
            boolValueOf = null;
        }
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(p558s8.MY3jR.eszJ2B0a.eszJ2B0a(key, z10, OauthModule.getConfig().isStaging()));
        }
        return boolValueOf.booleanValue();
    }

    public final boolean eszJ2B0a() {
        return eLbhX59K("gtmOauthCheckSmsDeliveredReceipt", true);
    }

    public final String ivfTYNl() {
        return bsO5Vo(this, "oauthClientSecret", null, 2, null);
    }

    public final int jAM6dcNA() {
        return mTWLV("gtmKeyMaxSMSFailureAllowed", 1);
    }

    public final int mTWLV(String key, int i10) {
        int intFromGTM;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            intFromGTM = OauthModule.getOathDataProvider().getIntFromGTM(key, i10);
        } catch (Exception e10) {
            e10.printStackTrace();
            intFromGTM = 0;
        }
        return intFromGTM == 0 ? p558s8.MY3jR.eszJ2B0a.aXYSYCVY(key, i10, OauthModule.getConfig().isStaging()) : intFromGTM;
    }

    public final String n84TFkA9(String key, String defaultValue) {
        String stringFromGTM;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        try {
            stringFromGTM = OauthModule.getOathDataProvider().getStringFromGTM(key);
        } catch (Exception e10) {
            e10.printStackTrace();
            stringFromGTM = null;
        }
        if (stringFromGTM != null) {
            int length = stringFromGTM.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.compare((int) stringFromGTM.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            if (stringFromGTM.subSequence(i10, length + 1).toString().length() != 0) {
                return stringFromGTM;
            }
        }
        return p558s8.MY3jR.eszJ2B0a.eLbhX59K(key, OauthModule.getConfig().isStaging(), defaultValue);
    }

    public final int oZ7qYn() {
        return mTWLV("gtmDefaultDeBPollingDelay", 3);
    }

    public final int osx7Pl0E() {
        return mTWLV("gtmOauthDebVerifyCross", 10);
    }

    public final String oyaOvpOs() {
        return bsO5Vo(this, "privacyPolicyUrl", null, 2, null);
    }

    public final int q1ORKN() {
        return mTWLV("gtmOauthDebVerifyInitialTimer", 20);
    }

    public final String qLLw0g() {
        return bsO5Vo(this, "oauthDeviceBindingStatusUrl", null, 2, null);
    }

    public final String rJCQt16() {
        return bsO5Vo(this, "oauthLoginTCUrl", null, 2, null);
    }

    public final int rjljd6i() {
        return mTWLV("gtmDefaultDeBPollingThreshold", 15);
    }

    public final String rtsRj() {
        return bsO5Vo(this, "operator_icons_mapping", null, 2, null);
    }

    public final String sMxPLer() {
        return bsO5Vo(this, "oauthCountryList", null, 2, null);
    }

    public final String uTIfLNK0() {
        return bsO5Vo(this, "oauthInitiateDebUrl", null, 2, null);
    }

    public final String uYRSwDm() {
        return bsO5Vo(this, "oauthInitiateV2ClientTokenUrl", null, 2, null);
    }

    public final String yxejkub() {
        return bsO5Vo(this, "oauthInitiateWorkflowUrl", null, 2, null);
    }

    public final String zDWsfFRp() {
        return bsO5Vo(this, "oauthClientID", null, 2, null);
    }

    public final int zPJpxWz() {
        return mTWLV("gtmKeySendSMSTimeout", 5);
    }
}
