package dagger.hilt.android.internal.modules;

import X9.HicDZW;
import X9.JQAVH;
import X9.N1vNRFSd;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ActivityModule_ProvideFragmentActivityFactory implements N1vNRFSd {
    private final JQAVH activityProvider;

    private ActivityModule_ProvideFragmentActivityFactory(JQAVH jqavh) {
        this.activityProvider = jqavh;
    }

    public static ActivityModule_ProvideFragmentActivityFactory create(JQAVH jqavh) {
        return new ActivityModule_ProvideFragmentActivityFactory(jqavh);
    }

    public static FragmentActivity provideFragmentActivity(Activity activity) {
        return (FragmentActivity) HicDZW.ivfTYNl(ActivityModule.provideFragmentActivity(activity));
    }

    @Override // p134eb.MY3jR
    public FragmentActivity get() {
        return provideFragmentActivity((Activity) this.activityProvider.get());
    }
}
