package net.one97.paytm.oauth.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.OauthModule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJC\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/oauth/fragment/BaseBottomSheetDialogFragment;", "Lsd/W7Cnq5;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "screenName", "category", "action", "Ljava/util/ArrayList;", "labels", "value", "sendGAEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V", "getGaPreviousScreen", "()Ljava/lang/String;", "sendOpenScreenEvent", "(Ljava/lang/String;)V", "previousScreen", "Ljava/lang/String;", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BaseBottomSheetDialogFragment extends p562sd.W7Cnq5 {
    public static final int $stable = 8;
    private String previousScreen;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendGAEvent$default(BaseBottomSheetDialogFragment baseBottomSheetDialogFragment, String str, String str2, String str3, ArrayList arrayList, String str4, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendGAEvent");
        }
        if ((i10 & 8) != 0) {
            arrayList = new ArrayList();
        }
        ArrayList arrayList2 = arrayList;
        if ((i10 & 16) != 0) {
            str4 = null;
        }
        baseBottomSheetDialogFragment.sendGAEvent(str, str2, str3, arrayList2, str4);
    }

    public final String getGaPreviousScreen() {
        String str = this.previousScreen;
        return str == null ? "" : str;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(p497q7.SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME, "") : null;
        this.previousScreen = string;
        if (TextUtils.isEmpty(string)) {
            Bundle extras = requireActivity().getIntent().getExtras();
            this.previousScreen = extras != null ? extras.getString(p497q7.SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME, "") : null;
        }
    }

    public final void sendGAEvent(String screenName, String category, String action, ArrayList<String> labels, String value) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(labels, "labels");
        p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), OauthModule.uTIfLNK0().getApplicationContext(), category, action, labels, value, screenName, "oauth", null, 128, null);
    }

    public final void sendOpenScreenEvent(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        OauthModule.uTIfLNK0().sendOpenScreenWithDeviceInfo(screenName, "oauth", OauthModule.uTIfLNK0().getApplicationContext());
    }
}
