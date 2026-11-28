package net.one97.storefront.widgets.callback;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\b\u0007\u0018\u00002\u00020\u0001:\u00014Bg\b\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00065"}, d2 = {"Lnet/one97/storefront/widgets/callback/CustomAction;", "", "activityListener", "Lnet/one97/storefront/widgets/callback/ActivityListener;", "perfCustomListener", "Lnet/one97/storefront/widgets/callback/PerfCustomizationListener;", "sfListener", "Lnet/one97/storefront/widgets/callback/SFListener;", "lifeCycleOwnerListener", "Lnet/one97/storefront/widgets/callback/LifeCycleModelListener;", "verticalClickListener", "Lnet/one97/storefront/widgets/callback/VerticalVHClickListener;", "isfContainerDataProvider", "Lnet/one97/storefront/widgets/callback/ISFContainerDataProvider;", "sfRVProvider", "Lnet/one97/storefront/widgets/callback/ISFRVObsProvider;", "sfJankManagerEnabled", "", "<init>", "(Lnet/one97/storefront/widgets/callback/ActivityListener;Lnet/one97/storefront/widgets/callback/PerfCustomizationListener;Lnet/one97/storefront/widgets/callback/SFListener;Lnet/one97/storefront/widgets/callback/LifeCycleModelListener;Lnet/one97/storefront/widgets/callback/VerticalVHClickListener;Lnet/one97/storefront/widgets/callback/ISFContainerDataProvider;Lnet/one97/storefront/widgets/callback/ISFRVObsProvider;Z)V", "getActivityListener", "()Lnet/one97/storefront/widgets/callback/ActivityListener;", "setActivityListener", "(Lnet/one97/storefront/widgets/callback/ActivityListener;)V", "getPerfCustomListener", "()Lnet/one97/storefront/widgets/callback/PerfCustomizationListener;", "setPerfCustomListener", "(Lnet/one97/storefront/widgets/callback/PerfCustomizationListener;)V", "getSfListener", "()Lnet/one97/storefront/widgets/callback/SFListener;", "setSfListener", "(Lnet/one97/storefront/widgets/callback/SFListener;)V", "getLifeCycleOwnerListener", "()Lnet/one97/storefront/widgets/callback/LifeCycleModelListener;", "setLifeCycleOwnerListener", "(Lnet/one97/storefront/widgets/callback/LifeCycleModelListener;)V", "getVerticalClickListener", "()Lnet/one97/storefront/widgets/callback/VerticalVHClickListener;", "setVerticalClickListener", "(Lnet/one97/storefront/widgets/callback/VerticalVHClickListener;)V", "getIsfContainerDataProvider", "()Lnet/one97/storefront/widgets/callback/ISFContainerDataProvider;", "setIsfContainerDataProvider", "(Lnet/one97/storefront/widgets/callback/ISFContainerDataProvider;)V", "getSfRVProvider", "()Lnet/one97/storefront/widgets/callback/ISFRVObsProvider;", "setSfRVProvider", "(Lnet/one97/storefront/widgets/callback/ISFRVObsProvider;)V", "getSfJankManagerEnabled", "()Z", "setSfJankManagerEnabled", "(Z)V", "Builder", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomAction {
    public static final int $stable = 8;
    private ActivityListener activityListener;
    private ISFContainerDataProvider isfContainerDataProvider;
    private LifeCycleModelListener lifeCycleOwnerListener;
    private PerfCustomizationListener perfCustomListener;
    private boolean sfJankManagerEnabled;
    private SFListener sfListener;
    private ISFRVObsProvider sfRVProvider;
    private VerticalVHClickListener verticalClickListener;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u001c\u001a\u00020\u0000J\u0006\u0010\u001d\u001a\u00020\u001eJ+\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020#0\"H\u0000¢\u0006\u0002\b$R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lnet/one97/storefront/widgets/callback/CustomAction$Builder;", "", "<init>", "()V", "activityListener", "Lnet/one97/storefront/widgets/callback/ActivityListener;", "perfCustomListener", "Lnet/one97/storefront/widgets/callback/PerfCustomizationListener;", "sfListener", "Lnet/one97/storefront/widgets/callback/SFListener;", "verticalClickListener", "Lnet/one97/storefront/widgets/callback/VerticalVHClickListener;", "lifeCycleOwnerListener", "Lnet/one97/storefront/widgets/callback/LifeCycleModelListener;", "isfContainerDataProvider", "Lnet/one97/storefront/widgets/callback/ISFContainerDataProvider;", "sfRVProvider", "Lnet/one97/storefront/widgets/callback/ISFRVObsProvider;", "sfJankManagerEnabled", "", "hostActivityListener", "hostPerfHelper", "hostVerticalClickListener", "hostSFListener", "hostLifeCycleOwnerListener", "setISFContainerDataProvider", "hostRVObserver", "rvObsProvider", "enableJankManager", "build", "Lnet/one97/storefront/widgets/callback/CustomAction;", "clone", "customActionVertical", "funcToCall", "Lkotlin/Function1;", "", "clone$storefront_release", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private ActivityListener activityListener;
        private ISFContainerDataProvider isfContainerDataProvider;
        private LifeCycleModelListener lifeCycleOwnerListener;
        private PerfCustomizationListener perfCustomListener;
        private boolean sfJankManagerEnabled;
        private SFListener sfListener;
        private ISFRVObsProvider sfRVProvider;
        private VerticalVHClickListener verticalClickListener;

        public final CustomAction build() {
            CustomAction customAction = new CustomAction(null, null, null, null, null, null, null, false, 255, null);
            customAction.setActivityListener(this.activityListener);
            customAction.setPerfCustomListener(this.perfCustomListener);
            customAction.setSfListener(this.sfListener);
            customAction.setVerticalClickListener(this.verticalClickListener);
            customAction.setLifeCycleOwnerListener(this.lifeCycleOwnerListener);
            customAction.setIsfContainerDataProvider(this.isfContainerDataProvider);
            customAction.setSfRVProvider(this.sfRVProvider);
            customAction.setSfJankManagerEnabled(this.sfJankManagerEnabled);
            return customAction;
        }

        public final CustomAction clone$storefront_release(CustomAction customActionVertical, Function1<? super Builder, Unit> funcToCall) {
            Intrinsics.checkNotNullParameter(funcToCall, "funcToCall");
            if (customActionVertical != null) {
                ActivityListener activityListener = customActionVertical.getActivityListener();
                if (activityListener != null) {
                    hostActivityListener(activityListener);
                }
                PerfCustomizationListener perfCustomListener = customActionVertical.getPerfCustomListener();
                if (perfCustomListener != null) {
                    hostPerfHelper(perfCustomListener);
                }
                VerticalVHClickListener verticalClickListener = customActionVertical.getVerticalClickListener();
                if (verticalClickListener != null) {
                    hostVerticalClickListener(verticalClickListener);
                }
                LifeCycleModelListener lifeCycleOwnerListener = customActionVertical.getLifeCycleOwnerListener();
                if (lifeCycleOwnerListener != null) {
                    hostLifeCycleOwnerListener(lifeCycleOwnerListener);
                }
                ISFContainerDataProvider isfContainerDataProvider = customActionVertical.getIsfContainerDataProvider();
                if (isfContainerDataProvider != null) {
                    setISFContainerDataProvider(isfContainerDataProvider);
                }
                ISFRVObsProvider sfRVProvider = customActionVertical.getSfRVProvider();
                if (sfRVProvider != null) {
                    hostRVObserver(sfRVProvider);
                }
                if (customActionVertical.getSfJankManagerEnabled()) {
                    enableJankManager();
                }
            }
            funcToCall.invoke(this);
            return build();
        }

        public final Builder enableJankManager() {
            this.sfJankManagerEnabled = true;
            return this;
        }

        public final Builder hostActivityListener(ActivityListener activityListener) {
            this.activityListener = activityListener;
            return this;
        }

        public final Builder hostLifeCycleOwnerListener(LifeCycleModelListener lifeCycleOwnerListener) {
            Intrinsics.checkNotNullParameter(lifeCycleOwnerListener, "lifeCycleOwnerListener");
            this.lifeCycleOwnerListener = lifeCycleOwnerListener;
            return this;
        }

        public final Builder hostPerfHelper(PerfCustomizationListener perfCustomListener) {
            Intrinsics.checkNotNullParameter(perfCustomListener, "perfCustomListener");
            this.perfCustomListener = perfCustomListener;
            return this;
        }

        public final Builder hostRVObserver(ISFRVObsProvider rvObsProvider) {
            this.sfRVProvider = rvObsProvider;
            return this;
        }

        public final Builder hostSFListener(SFListener sfListener) {
            Intrinsics.checkNotNullParameter(sfListener, "sfListener");
            this.sfListener = sfListener;
            return this;
        }

        public final Builder hostVerticalClickListener(VerticalVHClickListener verticalClickListener) {
            Intrinsics.checkNotNullParameter(verticalClickListener, "verticalClickListener");
            this.verticalClickListener = verticalClickListener;
            return this;
        }

        public final Builder setISFContainerDataProvider(ISFContainerDataProvider isfContainerDataProvider) {
            Intrinsics.checkNotNullParameter(isfContainerDataProvider, "isfContainerDataProvider");
            this.isfContainerDataProvider = isfContainerDataProvider;
            return this;
        }
    }

    private CustomAction(ActivityListener activityListener, PerfCustomizationListener perfCustomizationListener, SFListener sFListener, LifeCycleModelListener lifeCycleModelListener, VerticalVHClickListener verticalVHClickListener, ISFContainerDataProvider iSFContainerDataProvider, ISFRVObsProvider iSFRVObsProvider, boolean z10) {
        this.activityListener = activityListener;
        this.perfCustomListener = perfCustomizationListener;
        this.sfListener = sFListener;
        this.lifeCycleOwnerListener = lifeCycleModelListener;
        this.verticalClickListener = verticalVHClickListener;
        this.isfContainerDataProvider = iSFContainerDataProvider;
        this.sfRVProvider = iSFRVObsProvider;
        this.sfJankManagerEnabled = z10;
    }

    public final ActivityListener getActivityListener() {
        return this.activityListener;
    }

    public final ISFContainerDataProvider getIsfContainerDataProvider() {
        return this.isfContainerDataProvider;
    }

    public final LifeCycleModelListener getLifeCycleOwnerListener() {
        return this.lifeCycleOwnerListener;
    }

    public final PerfCustomizationListener getPerfCustomListener() {
        return this.perfCustomListener;
    }

    public final boolean getSfJankManagerEnabled() {
        return this.sfJankManagerEnabled;
    }

    public final SFListener getSfListener() {
        return this.sfListener;
    }

    public final ISFRVObsProvider getSfRVProvider() {
        return this.sfRVProvider;
    }

    public final VerticalVHClickListener getVerticalClickListener() {
        return this.verticalClickListener;
    }

    public final void setActivityListener(ActivityListener activityListener) {
        this.activityListener = activityListener;
    }

    public final void setIsfContainerDataProvider(ISFContainerDataProvider iSFContainerDataProvider) {
        this.isfContainerDataProvider = iSFContainerDataProvider;
    }

    public final void setLifeCycleOwnerListener(LifeCycleModelListener lifeCycleModelListener) {
        this.lifeCycleOwnerListener = lifeCycleModelListener;
    }

    public final void setPerfCustomListener(PerfCustomizationListener perfCustomizationListener) {
        this.perfCustomListener = perfCustomizationListener;
    }

    public final void setSfJankManagerEnabled(boolean z10) {
        this.sfJankManagerEnabled = z10;
    }

    public final void setSfListener(SFListener sFListener) {
        this.sfListener = sFListener;
    }

    public final void setSfRVProvider(ISFRVObsProvider iSFRVObsProvider) {
        this.sfRVProvider = iSFRVObsProvider;
    }

    public final void setVerticalClickListener(VerticalVHClickListener verticalVHClickListener) {
        this.verticalClickListener = verticalVHClickListener;
    }

    public /* synthetic */ CustomAction(ActivityListener activityListener, PerfCustomizationListener perfCustomizationListener, SFListener sFListener, LifeCycleModelListener lifeCycleModelListener, VerticalVHClickListener verticalVHClickListener, ISFContainerDataProvider iSFContainerDataProvider, ISFRVObsProvider iSFRVObsProvider, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : activityListener, (i10 & 2) != 0 ? null : perfCustomizationListener, (i10 & 4) != 0 ? null : sFListener, (i10 & 8) != 0 ? null : lifeCycleModelListener, (i10 & 16) != 0 ? null : verticalVHClickListener, (i10 & 32) != 0 ? null : iSFContainerDataProvider, (i10 & 64) != 0 ? null : iSFRVObsProvider, (i10 & 128) != 0 ? false : z10);
    }
}
