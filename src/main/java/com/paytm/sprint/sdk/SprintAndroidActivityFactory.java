package com.paytm.sprint.sdk;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lcom/paytm/sprint/sdk/SprintAndroidActivityFactory;", "", "createActivityClass", "Ljava/lang/Class;", "Lcom/paytm/sprint/sdk/SprintActivity;", "sprintModel", "Lcom/paytm/sprint/sdk/SprintModelParcelable;", SprintAndroidPresentationHooksKt.ACTIVITY_TAG_KEY, "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SprintAndroidActivityFactory {
    Class<? extends SprintActivity> createActivityClass(SprintModelParcelable sprintModel, String activityTag);
}
