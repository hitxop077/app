package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.monitoring.NoOpMonitor;
import com.paytm.sprint.sdk.sdui.dependencies.SprintScreenDependencies;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"requireSprintScreenHostApi", "Lcom/paytm/sprint/sdk/SprintScreenHostApi;", "Lcom/paytm/sprint/sdk/SprintFragment;", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SprintFragmentHostApiKt {
    public static final SprintScreenHostApi requireSprintScreenHostApi(SprintFragment sprintFragment) {
        Intrinsics.checkNotNullParameter(sprintFragment, "<this>");
        androidx.lifecycle.KpPYc30.RFQ3AA8 rfq3aa8CreateSprintScreenViewModelFactory = SprintScreenViewModelFactory_androidKt.createSprintScreenViewModelFactory(SprintScreenDependencies.INSTANCE.m357default(), NoOpMonitor.INSTANCE);
        if (rfq3aa8CreateSprintScreenViewModelFactory != null) {
            return new SprintScreenHostApiImpl((SprintScreenViewModel) new androidx.lifecycle.KpPYc30(sprintFragment, rfq3aa8CreateSprintScreenViewModelFactory).eszJ2B0a(SprintScreenViewModel.class));
        }
        throw new IllegalArgumentException("SprintScreenViewModel factory unavailable");
    }
}
