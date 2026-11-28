package com.paytm.sprint.sdk;

import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0002\u001a\u00020\u0003*\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005H\u0002\u001a\u0014\u0010\u0007\u001a\u00020\u0003*\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\t\u001a\u0014\u0010\n\u001a\u00020\u0003*\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u000b\u001a\u0014\u0010\f\u001a\u00020\u0003*\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\r\u001a\u0014\u0010\u000e\u001a\u00020\u0003*\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u000f\u001a\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0000\u001a\u0018\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u00152\u0006\u0010\u0012\u001a\u00020\u0013H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"ACTIVITY_TAG_KEY", "", "mergeAndroidHooks", "Lcom/paytm/sprint/sdk/SprintConfig$Builder;", "transform", "Lkotlin/Function1;", "Lcom/paytm/sprint/sdk/AndroidSprintPresentationHooks;", "androidSprintFragmentFactory", "factory", "Lcom/paytm/sprint/sdk/SprintAndroidFragmentFactory;", "androidSprintActivityFactory", "Lcom/paytm/sprint/sdk/SprintAndroidActivityFactory;", "androidSprintBottomSheetFactory", "Lcom/paytm/sprint/sdk/SprintAndroidBottomSheetFactory;", "androidSprintDialogFactory", "Lcom/paytm/sprint/sdk/SprintAndroidDialogFactory;", "createSprintFragmentForPresentation", "Landroidx/fragment/app/Fragment;", "model", "Lcom/paytm/sprint/sdk/SprintModelParcelable;", "resolveSprintActivityClass", "Ljava/lang/Class;", "Lcom/paytm/sprint/sdk/SprintActivity;", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SprintAndroidPresentationHooksKt {
    public static final String ACTIVITY_TAG_KEY = "activityTag";

    public static final SprintConfig.Builder androidSprintActivityFactory(SprintConfig.Builder builder, final SprintAndroidActivityFactory sprintAndroidActivityFactory) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        return mergeAndroidHooks(builder, new Function1() { // from class: com.paytm.sprint.sdk.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SprintAndroidPresentationHooksKt.androidSprintActivityFactory$lambda$2(sprintAndroidActivityFactory, (AndroidSprintPresentationHooks) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidSprintPresentationHooks androidSprintActivityFactory$lambda$2(SprintAndroidActivityFactory sprintAndroidActivityFactory, AndroidSprintPresentationHooks it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return AndroidSprintPresentationHooks.copy$default(it2, null, sprintAndroidActivityFactory, null, null, 13, null);
    }

    public static final SprintConfig.Builder androidSprintBottomSheetFactory(SprintConfig.Builder builder, final SprintAndroidBottomSheetFactory sprintAndroidBottomSheetFactory) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        return mergeAndroidHooks(builder, new Function1() { // from class: com.paytm.sprint.sdk.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SprintAndroidPresentationHooksKt.androidSprintBottomSheetFactory$lambda$3(sprintAndroidBottomSheetFactory, (AndroidSprintPresentationHooks) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidSprintPresentationHooks androidSprintBottomSheetFactory$lambda$3(SprintAndroidBottomSheetFactory sprintAndroidBottomSheetFactory, AndroidSprintPresentationHooks it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return AndroidSprintPresentationHooks.copy$default(it2, null, null, sprintAndroidBottomSheetFactory, null, 11, null);
    }

    public static final SprintConfig.Builder androidSprintDialogFactory(SprintConfig.Builder builder, final SprintAndroidDialogFactory sprintAndroidDialogFactory) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        return mergeAndroidHooks(builder, new Function1() { // from class: com.paytm.sprint.sdk.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SprintAndroidPresentationHooksKt.androidSprintDialogFactory$lambda$4(sprintAndroidDialogFactory, (AndroidSprintPresentationHooks) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidSprintPresentationHooks androidSprintDialogFactory$lambda$4(SprintAndroidDialogFactory sprintAndroidDialogFactory, AndroidSprintPresentationHooks it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return AndroidSprintPresentationHooks.copy$default(it2, null, null, null, sprintAndroidDialogFactory, 7, null);
    }

    public static final SprintConfig.Builder androidSprintFragmentFactory(SprintConfig.Builder builder, final SprintAndroidFragmentFactory sprintAndroidFragmentFactory) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        return mergeAndroidHooks(builder, new Function1() { // from class: com.paytm.sprint.sdk.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SprintAndroidPresentationHooksKt.androidSprintFragmentFactory$lambda$1(sprintAndroidFragmentFactory, (AndroidSprintPresentationHooks) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidSprintPresentationHooks androidSprintFragmentFactory$lambda$1(SprintAndroidFragmentFactory sprintAndroidFragmentFactory, AndroidSprintPresentationHooks it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return AndroidSprintPresentationHooks.copy$default(it2, sprintAndroidFragmentFactory, null, null, null, 14, null);
    }

    public static final Fragment createSprintFragmentForPresentation(SprintModelParcelable model) {
        Intrinsics.checkNotNullParameter(model, "model");
        String str = model.getExtras().get("screen");
        SprintConfig config = SprintSDK.INSTANCE.getConfig();
        SprintPresentationHooks presentationHooks = config != null ? config.getPresentationHooks() : null;
        AndroidSprintPresentationHooks androidSprintPresentationHooks = presentationHooks instanceof AndroidSprintPresentationHooks ? (AndroidSprintPresentationHooks) presentationHooks : null;
        SprintAndroidFragmentFactory sprintFragmentFactory = androidSprintPresentationHooks != null ? androidSprintPresentationHooks.getSprintFragmentFactory() : null;
        Fragment fragmentCreateFragment = sprintFragmentFactory != null ? sprintFragmentFactory.createFragment(model, str) : null;
        return fragmentCreateFragment == null ? SprintFragment.INSTANCE.newInstance(model) : fragmentCreateFragment;
    }

    private static final SprintConfig.Builder mergeAndroidHooks(SprintConfig.Builder builder, Function1<? super AndroidSprintPresentationHooks, AndroidSprintPresentationHooks> function1) {
        SprintPresentationHooks presentationHooks = builder.getPresentationHooks();
        AndroidSprintPresentationHooks androidSprintPresentationHooks = presentationHooks instanceof AndroidSprintPresentationHooks ? (AndroidSprintPresentationHooks) presentationHooks : null;
        if (androidSprintPresentationHooks == null) {
            androidSprintPresentationHooks = new AndroidSprintPresentationHooks(null, null, null, null, 15, null);
        }
        AndroidSprintPresentationHooks androidSprintPresentationHooksInvoke = function1.invoke(androidSprintPresentationHooks);
        builder.presentationHooks(androidSprintPresentationHooksInvoke.isEmpty$sprint_sdk_release() ? null : androidSprintPresentationHooksInvoke);
        return builder;
    }

    public static final Class<? extends SprintActivity> resolveSprintActivityClass(SprintModelParcelable model) {
        Class<? extends SprintActivity> clsCreateActivityClass;
        Intrinsics.checkNotNullParameter(model, "model");
        String str = model.getExtras().get(ACTIVITY_TAG_KEY);
        SprintConfig config = SprintSDK.INSTANCE.getConfig();
        SprintPresentationHooks presentationHooks = config != null ? config.getPresentationHooks() : null;
        AndroidSprintPresentationHooks androidSprintPresentationHooks = presentationHooks instanceof AndroidSprintPresentationHooks ? (AndroidSprintPresentationHooks) presentationHooks : null;
        SprintAndroidActivityFactory sprintActivityFactory = androidSprintPresentationHooks != null ? androidSprintPresentationHooks.getSprintActivityFactory() : null;
        return (sprintActivityFactory == null || (clsCreateActivityClass = sprintActivityFactory.createActivityClass(model, str)) == null) ? SprintActivity.class : clsCreateActivityClass;
    }
}
