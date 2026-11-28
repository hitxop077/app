package Zj;

import java.util.Locale;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final Set aXYSYCVY = SetsKt.setOf((Object[]) new String[]{"1", "true", "on", "yes"});
    public static final Set eLbhX59K = SetsKt.setOf((Object[]) new String[]{"0", SDKConstants.FALSE, "off", "no"});
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        RELEASE,
        LAUNCH_TIME,
        STRICT,
        PERFORMANCE,
        DEBUG;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }
    }

    public final Boolean aXYSYCVY(String str) {
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod(CJRConstants.KEY_ACTION_GET, String.class, String.class).invoke(null, str, "");
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.String");
            String string = StringsKt.trim((CharSequence) objInvoke).toString();
            if (string.length() == 0) {
                return null;
            }
            String lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (aXYSYCVY.contains(lowerCase)) {
                return Boolean.TRUE;
            }
            if (eLbhX59K.contains(lowerCase)) {
                return Boolean.FALSE;
            }
            return null;
        } catch (Throwable unused) {
        }
    }

    public final boolean eszJ2B0a(EnumC0261MY3jR flag) {
        Intrinsics.checkNotNullParameter(flag, "flag");
        if (flag.getDisabledInRelease()) {
            Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
            if ((rfq3aa8Osx7Pl0E != null ? rfq3aa8Osx7Pl0E.eImdmIyv() : null) == AAnYcst.RELEASE) {
                return false;
            }
        }
        Boolean boolAXYSYCVY = aXYSYCVY(flag.getKey());
        return boolAXYSYCVY != null ? boolAXYSYCVY.booleanValue() : flag.getDefaultValue();
    }

    /* JADX INFO: renamed from: Zj.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public enum EnumC0261MY3jR {
        SKIP_MPIN("debug.paytm.skip_mpin", false, true);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final boolean defaultValue;
        private final boolean disabledInRelease;
        private final String key;

        EnumC0261MY3jR(String str, boolean z10, boolean z11) {
            this.key = str;
            this.defaultValue = z10;
            this.disabledInRelease = z11;
        }

        public static EnumEntries<EnumC0261MY3jR> getEntries() {
            return $ENTRIES;
        }

        public final boolean getDefaultValue() {
            return this.defaultValue;
        }

        public final boolean getDisabledInRelease() {
            return this.disabledInRelease;
        }

        public final String getKey() {
            return this.key;
        }

        /* synthetic */ EnumC0261MY3jR(String str, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? true : z11);
        }
    }
}
