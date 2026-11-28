package ljojwqbf;

import com.google.android.gms.common.Feature;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class GU39Hcg {
    public static final Feature aXYSYCVY;
    public static final Feature eLbhX59K;
    public static final Feature eszJ2B0a;
    public static final Feature ivfTYNl;
    public static final Feature[] osx7Pl0E;
    public static final Feature zDWsfFRp;

    static {
        Feature feature = new Feature("sms_code_autofill", 2L);
        eszJ2B0a = feature;
        Feature feature2 = new Feature("sms_code_browser", 2L);
        aXYSYCVY = feature2;
        Feature feature3 = new Feature("sms_retrieve", 1L);
        eLbhX59K = feature3;
        Feature feature4 = new Feature("user_consent", 3L);
        zDWsfFRp = feature4;
        Feature feature5 = new Feature("missed_call_retriever", 2L);
        ivfTYNl = feature5;
        osx7Pl0E = new Feature[]{feature, feature2, feature3, feature4, feature5};
    }
}
