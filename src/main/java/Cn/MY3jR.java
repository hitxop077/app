package Cn;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import com.paytm.sprint.sdk.SprintFragment;
import com.paytm.sprint.sdk.SprintSDK;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.sprintSdk.JmXmcSi;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\bJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006)"}, d2 = {"LCn/MY3jR;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "", "source", "fNlKEW8", "(Ljava/lang/String;)V", "catQJwg", "()Ljava/lang/String;", "Lcom/paytm/sprint/sdk/SprintFragment;", "ekiPo", "()Lcom/paytm/sprint/sdk/SprintFragment;", "", "njNibPNp", "Z", "isSprintInitialized", "", "vo5p9AUA", "I", "containerId", "gmzPK", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR extends Fragment {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int zYD7SXW6 = 8;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean isSprintInitialized;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public int containerId = -1;

    /* JADX INFO: renamed from: Cn.MY3jR$MY3jR, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a(Bundle bundle) {
            MY3jR mY3jR = new MY3jR();
            if (bundle != null) {
                mY3jR.setArguments(bundle);
            }
            return mY3jR;
        }

        public Companion() {
        }
    }

    public final String catQJwg() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("sprint_deeplink")) == null || StringsKt.isBlank(string)) {
            return null;
        }
        return string;
    }

    public final SprintFragment ekiPo() {
        if (JmXmcSi.eszJ2B0a.ivfTYNl() && SprintSDK.INSTANCE.isInitialized()) {
            try {
                String strCatQJwg = catQJwg();
                if (strCatQJwg != null) {
                    return SprintFragment.INSTANCE.newInstance(strCatQJwg);
                }
                return null;
            } catch (Throwable th2) {
                th2.getMessage();
            }
        }
        return null;
    }

    public final void fNlKEW8(String source) {
        SprintFragment sprintFragmentEkiPo;
        if (this.isSprintInitialized || (sprintFragmentEkiPo = ekiPo()) == null || getView() == null || !isAdded()) {
            return;
        }
        try {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            UvR31Td uvR31TdRtsRj = childFragmentManager.rtsRj();
            uvR31TdRtsRj.n84TFkA9(this.containerId, sprintFragmentEkiPo, "sprint_child_fragment");
            uvR31TdRtsRj.zPJpxWz();
            this.isSprintInitialized = true;
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            this.containerId = savedInstanceState.getInt("state_sprint_container_id", -1);
            this.isSprintInitialized = savedInstanceState.getBoolean("state_sprint_initialized", false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FrameLayout frameLayout = new FrameLayout(requireContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        int iGenerateViewId = this.containerId;
        if (iGenerateViewId == -1) {
            iGenerateViewId = View.generateViewId();
        }
        frameLayout.setId(iGenerateViewId);
        this.containerId = frameLayout.getId();
        if (getChildFragmentManager().iQPti("sprint_child_fragment") != null) {
            this.isSprintInitialized = true;
        }
        return frameLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.isSprintInitialized) {
            return;
        }
        fNlKEW8("onResume");
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putInt("state_sprint_container_id", this.containerId);
        outState.putBoolean("state_sprint_initialized", this.isSprintInitialized);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        fNlKEW8("onViewCreated");
    }
}
