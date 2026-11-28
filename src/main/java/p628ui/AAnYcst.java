package p628ui;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p537ri.BioAuthCredAllowed;
import p537ri.BioAuthInvite;
import p537ri.Instrument;
import p537ri.Meta;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final boolean aXYSYCVY(String str, Function0 function0) {
        String string = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
        if (Intrinsics.areEqual(string, "1")) {
            return true;
        }
        if (Intrinsics.areEqual(string, "2")) {
            return false;
        }
        return ((Boolean) function0.invoke()).booleanValue();
    }

    public final boolean eLbhX59K(Instrument instrument) {
        String title;
        String logoUrl;
        Meta meta;
        BioAuthInvite bioAuthInvite;
        String accRefID;
        String vpa;
        String bioAuthRef;
        List<BioAuthCredAllowed> credsAllowed;
        return (instrument == null || (title = instrument.getTitle()) == null || StringsKt.isBlank(title) || (logoUrl = instrument.getLogoUrl()) == null || StringsKt.isBlank(logoUrl) || (meta = instrument.getMeta()) == null || (bioAuthInvite = meta.getBioAuthInvite()) == null || (accRefID = bioAuthInvite.getAccRefID()) == null || StringsKt.isBlank(accRefID) || (vpa = bioAuthInvite.getVpa()) == null || StringsKt.isBlank(vpa) || eszJ2B0a(bioAuthInvite.getVpa()) == null || (bioAuthRef = bioAuthInvite.getBioAuthRef()) == null || StringsKt.isBlank(bioAuthRef) || (credsAllowed = bioAuthInvite.getCredsAllowed()) == null || credsAllowed.isEmpty()) ? false : true;
    }

    public final String eszJ2B0a(String str) {
        int iLastIndexOf$default;
        if (str != null && !StringsKt.isBlank(str) && (iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, '@', 0, false, 6, (Object) null)) >= 0 && iLastIndexOf$default != StringsKt.getLastIndex(str)) {
            String strSubstring = str.substring(iLastIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String string = StringsKt.trim((CharSequence) strSubstring).toString();
            if (string.length() > 0) {
                return string;
            }
        }
        return null;
    }

    public final boolean zDWsfFRp(Instrument instrument, MY3jR completion, Function0 isOneStepBioAuthRolloutEnabled) {
        Meta meta;
        BioAuthInvite bioAuthInvite;
        Intrinsics.checkNotNullParameter(completion, "completion");
        Intrinsics.checkNotNullParameter(isOneStepBioAuthRolloutEnabled, "isOneStepBioAuthRolloutEnabled");
        if (completion.ivfTYNl()) {
            return aXYSYCVY((instrument == null || (meta = instrument.getMeta()) == null || (bioAuthInvite = meta.getBioAuthInvite()) == null) ? null : bioAuthInvite.getBioAuthInviteCheckBalType(), isOneStepBioAuthRolloutEnabled);
        }
        return false;
    }
}
