package t1e0723;

import com.google.android.gms.common.Feature;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Lx1jI {
    public static final Feature aXYSYCVY;
    public static final Feature dUI84;
    public static final Feature eLbhX59K;
    public static final Feature eszJ2B0a;
    public static final Feature ivfTYNl;
    public static final Feature oZ7qYn;
    public static final Feature osx7Pl0E;
    public static final Feature[] rjljd6i;
    public static final Feature zDWsfFRp;

    static {
        Feature feature = new Feature("auth_api_credentials_begin_sign_in", 8L);
        eszJ2B0a = feature;
        Feature feature2 = new Feature("auth_api_credentials_sign_out", 2L);
        aXYSYCVY = feature2;
        Feature feature3 = new Feature("auth_api_credentials_authorize", 1L);
        eLbhX59K = feature3;
        Feature feature4 = new Feature("auth_api_credentials_revoke_access", 1L);
        zDWsfFRp = feature4;
        Feature feature5 = new Feature("auth_api_credentials_save_password", 4L);
        ivfTYNl = feature5;
        Feature feature6 = new Feature("auth_api_credentials_get_sign_in_intent", 6L);
        osx7Pl0E = feature6;
        Feature feature7 = new Feature("auth_api_credentials_save_account_linking_token", 3L);
        dUI84 = feature7;
        Feature feature8 = new Feature("auth_api_credentials_get_phone_number_hint_intent", 3L);
        oZ7qYn = feature8;
        rjljd6i = new Feature[]{feature, feature2, feature3, feature4, feature5, feature6, feature7, feature8};
    }
}
