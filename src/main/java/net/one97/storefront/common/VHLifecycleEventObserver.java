package net.one97.storefront.common;

import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import androidx.lifecycle.XR9Xco;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u00002\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u000bH&¢\u0006\u0004\b\t\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lnet/one97/storefront/common/VHLifecycleEventObserver;", "Landroidx/lifecycle/XR9Xco;", "<init>", "()V", "Landroidx/lifecycle/RkdvoZ;", "source", "Landroidx/lifecycle/VI3TfJlk$MY3jR;", GAUtil.EVENT, "", "onStateChanged", "(Landroidx/lifecycle/RkdvoZ;Landroidx/lifecycle/VI3TfJlk$MY3jR;)V", "", "(Landroidx/lifecycle/RkdvoZ;I)V", "Lnet/one97/storefront/common/VHLifecycle;", "lifecycleModel", "Lnet/one97/storefront/common/VHLifecycle;", "getLifecycleModel", "()Lnet/one97/storefront/common/VHLifecycle;", "setLifecycleModel", "(Lnet/one97/storefront/common/VHLifecycle;)V", "VHLifecycleEvent", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class VHLifecycleEventObserver implements XR9Xco {
    public static final int $stable = 8;
    public VHLifecycle lifecycleModel;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u0000 \u00032\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/storefront/common/VHLifecycleEventObserver$VHLifecycleEvent;", "", "VHLifeCycle", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface VHLifecycleEvent {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final int ERROR = -2;
        public static final int ON_ANY = -1;
        public static final int ON_ATTACH = 3;
        public static final int ON_CREATE = 0;
        public static final int ON_DEATTACH = 4;
        public static final int ON_DESTROY = 7;
        public static final int ON_PAUSE = 5;
        public static final int ON_RESUME = 2;
        public static final int ON_START = 1;
        public static final int ON_STOP = 6;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\u0013\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\rR\u0014\u0010\u0015\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\r¨\u0006\u0017"}, d2 = {"Lnet/one97/storefront/common/VHLifecycleEventObserver$VHLifecycleEvent$Companion;", "", "<init>", "()V", "Landroidx/lifecycle/VI3TfJlk$MY3jR;", GAUtil.EVENT, "", "getEvent", "(Landroidx/lifecycle/VI3TfJlk$MY3jR;)I", "", "getEventInString", "(I)Ljava/lang/String;", "ON_CREATE", "I", "ON_START", SFMiYa.ON_RESUME, "ON_ATTACH", "ON_DEATTACH", "ON_PAUSE", "ON_STOP", "ON_DESTROY", "ON_ANY", "ERROR", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int ERROR = -2;
            public static final int ON_ANY = -1;
            public static final int ON_ATTACH = 3;
            public static final int ON_CREATE = 0;
            public static final int ON_DEATTACH = 4;
            public static final int ON_DESTROY = 7;
            public static final int ON_PAUSE = 5;
            public static final int ON_RESUME = 2;
            public static final int ON_START = 1;
            public static final int ON_STOP = 6;

            /* JADX INFO: compiled from: Obfuscated */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[VI3TfJlk.MY3jR.values().length];
                    try {
                        iArr[VI3TfJlk.MY3jR.ON_CREATE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[VI3TfJlk.MY3jR.ON_START.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[VI3TfJlk.MY3jR.ON_RESUME.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[VI3TfJlk.MY3jR.ON_PAUSE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[VI3TfJlk.MY3jR.ON_STOP.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr[VI3TfJlk.MY3jR.ON_DESTROY.ordinal()] = 6;
                    } catch (NoSuchFieldError unused6) {
                    }
                    try {
                        iArr[VI3TfJlk.MY3jR.ON_ANY.ordinal()] = 7;
                    } catch (NoSuchFieldError unused7) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            private Companion() {
            }

            @VHLifeCycle
            public final int getEvent(VI3TfJlk.MY3jR event) {
                Intrinsics.checkNotNullParameter(event, "event");
                switch (WhenMappings.$EnumSwitchMapping$0[event.ordinal()]) {
                    case 1:
                        return 0;
                    case 2:
                        return 1;
                    case 3:
                        return 2;
                    case 4:
                        return 5;
                    case 5:
                        return 6;
                    case 6:
                        return 7;
                    case 7:
                        return -1;
                    default:
                        return -2;
                }
            }

            public final String getEventInString(@VHLifeCycle int event) {
                switch (event) {
                    case -1:
                        return "ON_ANY";
                    case 0:
                        return "ON_CREATE";
                    case 1:
                        return "ON_START";
                    case 2:
                        return SFMiYa.ON_RESUME;
                    case 3:
                        return "ON_ATTACH";
                    case 4:
                        return "ON_DEATTACH";
                    case 5:
                        return "ON_PAUSE";
                    case 6:
                        return "ON_STOP";
                    case 7:
                        return "ON_DESTROY";
                    default:
                        return "ERROR";
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        @Retention(RetentionPolicy.RUNTIME)
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lnet/one97/storefront/common/VHLifecycleEventObserver$VHLifecycleEvent$VHLifeCycle;", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public @interface VHLifeCycle {
        }
    }

    public final VHLifecycle getLifecycleModel() {
        VHLifecycle vHLifecycle = this.lifecycleModel;
        if (vHLifecycle != null) {
            return vHLifecycle;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lifecycleModel");
        return null;
    }

    public abstract void onStateChanged(RkdvoZ source, @VHLifecycleEvent.VHLifeCycle int event);

    @Override // androidx.lifecycle.XR9Xco
    public final void onStateChanged(RkdvoZ source, VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int event2 = VHLifecycleEvent.INSTANCE.getEvent(event);
        onStateChanged(source, event2);
        if (event2 == 2 && getLifecycleModel().getIsVHAttached()) {
            onStateChanged(source, 3);
        }
    }

    public final void setLifecycleModel(VHLifecycle vHLifecycle) {
        Intrinsics.checkNotNullParameter(vHLifecycle, "<set-?>");
        this.lifecycleModel = vHLifecycle;
    }
}
