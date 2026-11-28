package p535rg;

import com.paytm.sprint.sdk.SprintAndroidBottomSheetFactory;
import com.paytm.sprint.sdk.SprintBottomSheetFragment;
import com.paytm.sprint.sdk.SprintModelParcelable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.oauth.sprint.login.host.AL02fFI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();
    public static final SprintAndroidBottomSheetFactory aXYSYCVY = new SprintAndroidBottomSheetFactory() { // from class: rg.N1vNRFSd
        @Override // com.paytm.sprint.sdk.SprintAndroidBottomSheetFactory
        public final SprintBottomSheetFragment createBottomSheet(SprintModelParcelable sprintModelParcelable, String str) {
            return XbU7b.eLbhX59K(sprintModelParcelable, str);
        }
    };
    public static final int eLbhX59K = 8;

    public static final SprintBottomSheetFragment eLbhX59K(SprintModelParcelable model, String str) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (eszJ2B0a.aXYSYCVY(model, str)) {
            return new AL02fFI();
        }
        return null;
    }

    public final boolean aXYSYCVY(SprintModelParcelable model, String str) {
        Intrinsics.checkNotNullParameter(model, "model");
        return Intrinsics.areEqual(str, "oauth_login_country_picker") || StringsKt.contains$default((CharSequence) model.getLayoutUrl(), (CharSequence) "oauth_login_country_picker", false, 2, (Object) null);
    }
}
