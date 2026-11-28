package net.one97.paytm.moneytransfer.sprint.bioauth;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class H8UuVVi {
    public static final H8UuVVi eszJ2B0a = new H8UuVVi();
    public static final Gson aXYSYCVY = new Gson();
    public static final int eLbhX59K = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p168ff.MY3jR.values().length];
            try {
                iArr[p168ff.MY3jR.DARK_PATTERN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p168ff.MY3jR.INLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p168ff.MY3jR.CHECK_BALANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public final boolean aXYSYCVY(String str) {
        String string = StringsKt.trim((CharSequence) str).toString();
        return StringsKt.startsWith(string, "http://", true) || StringsKt.startsWith(string, "https://", true);
    }

    public final BioActivationSprintAssetsGtmConfig eLbhX59K() {
        try {
            JsonObject jsonObjectUYRSwDm = p557s7.XbU7b.eszJ2B0a.uYRSwDm("bio_activation_sprint_assets_config");
            if (jsonObjectUYRSwDm != null && !jsonObjectUYRSwDm.isJsonNull() && !jsonObjectUYRSwDm.entrySet().isEmpty()) {
                String string = jsonObjectUYRSwDm.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return ivfTYNl(string);
            }
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final LksRT6 eszJ2B0a(p168ff.MY3jR mY3jR) {
        int i10 = MY3jR.eszJ2B0a[mY3jR.ordinal()];
        if (i10 == 1) {
            return new LksRT6("sprint/bio_activation_dark_flow.layout.json", "sprint/bio_activation_dark_flow.data.json", "localjson", "localjson");
        }
        if (i10 == 2) {
            return new LksRT6("sprint/bio_activation_inline_flow.layout.json", "sprint/bio_activation_inline_flow.data.json", "localjson", "localjson");
        }
        if (i10 == 3) {
            return new LksRT6("sprint/bio_activation_check_balance_flow.layout.json", "sprint/bio_activation_check_balance_flow.data.json", "localjson", "localjson");
        }
        throw new NoWhenBranchMatchedException();
    }

    public final BioActivationSprintAssetsGtmConfig ivfTYNl(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        if (StringsKt.isBlank(json)) {
            return null;
        }
        try {
            return (BioActivationSprintAssetsGtmConfig) aXYSYCVY.fromJson(json, BioActivationSprintAssetsGtmConfig.class);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final LksRT6 osx7Pl0E(p168ff.MY3jR sheetVariant) {
        Map flows;
        Intrinsics.checkNotNullParameter(sheetVariant, "sheetVariant");
        LksRT6 lksRT6EszJ2B0a = eszJ2B0a(sheetVariant);
        String strName = sheetVariant.name();
        BioActivationSprintAssetsGtmConfig bioActivationSprintAssetsGtmConfigELbhX59K = eLbhX59K();
        BioActivationSprintFlowGtmConfig bioActivationSprintFlowGtmConfig = (bioActivationSprintAssetsGtmConfigELbhX59K == null || (flows = bioActivationSprintAssetsGtmConfigELbhX59K.getFlows()) == null) ? null : (BioActivationSprintFlowGtmConfig) flows.get(strName);
        if (bioActivationSprintFlowGtmConfig == null) {
            lksRT6EszJ2B0a.zDWsfFRp();
            lksRT6EszJ2B0a.aXYSYCVY();
            sheetVariant.toString();
            return lksRT6EszJ2B0a;
        }
        LksRT6 lksRT6ZDWsfFRp = zDWsfFRp(lksRT6EszJ2B0a, bioActivationSprintFlowGtmConfig);
        bioActivationSprintFlowGtmConfig.getLayoutUrl();
        bioActivationSprintFlowGtmConfig.getDataUrl();
        lksRT6ZDWsfFRp.eLbhX59K();
        lksRT6ZDWsfFRp.zDWsfFRp();
        lksRT6ZDWsfFRp.eszJ2B0a();
        lksRT6ZDWsfFRp.aXYSYCVY();
        sheetVariant.toString();
        return lksRT6ZDWsfFRp;
    }

    public final LksRT6 zDWsfFRp(LksRT6 lksRT6, BioActivationSprintFlowGtmConfig bioActivationSprintFlowGtmConfig) {
        String string;
        String string2;
        String layoutUrl = bioActivationSprintFlowGtmConfig.getLayoutUrl();
        String str = null;
        if (layoutUrl == null || (string = StringsKt.trim((CharSequence) layoutUrl).toString()) == null || string.length() <= 0 || !eszJ2B0a.aXYSYCVY(string)) {
            string = null;
        }
        String dataUrl = bioActivationSprintFlowGtmConfig.getDataUrl();
        if (dataUrl != null && (string2 = StringsKt.trim((CharSequence) dataUrl).toString()) != null && string2.length() > 0 && eszJ2B0a.aXYSYCVY(string2)) {
            str = string2;
        }
        return (string == null || str == null) ? lksRT6 : new LksRT6(string, str, "network", "network");
    }
}
