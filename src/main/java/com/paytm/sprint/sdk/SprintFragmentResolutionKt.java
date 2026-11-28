package com.paytm.sprint.sdk;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001\u001a\u0012\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u0014\u0010\b\u001a\u0004\u0018\u00010\t*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001\u001a\u0012\u0010\b\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"RESOLVE_LOG_TAG", "", "createFragment", "Landroidx/fragment/app/Fragment;", "Lcom/paytm/sprint/sdk/SprintSDK;", "deeplinkUrl", "model", "Lcom/paytm/sprint/sdk/SprintModelParcelable;", "resolveFragmentRequest", "Lcom/paytm/sprint/sdk/SprintFragmentRequest;", "parseModelOrNull", "Lcom/paytm/sprint/sdk/SprintModel;", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SprintFragmentResolutionKt {
    private static final String RESOLVE_LOG_TAG = "SprintFragmentResolve";

    public static final Fragment createFragment(SprintSDK sprintSDK, String deeplinkUrl) {
        Intrinsics.checkNotNullParameter(sprintSDK, "<this>");
        Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
        SprintModel modelOrNull = parseModelOrNull(deeplinkUrl);
        if (modelOrNull == null) {
            return null;
        }
        return createFragment(sprintSDK, SprintModelParcelable.INSTANCE.fromSprintModel(modelOrNull));
    }

    private static final SprintModel parseModelOrNull(String str) {
        DeeplinkParseResult deeplink = SprintDeeplinkHandlerKt.parseDeeplink(str);
        if (deeplink instanceof DeeplinkParseResult.Success) {
            return ((DeeplinkParseResult.Success) deeplink).getModel();
        }
        if (!(deeplink instanceof DeeplinkParseResult.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        ((DeeplinkParseResult.Error) deeplink).getMessage();
        return null;
    }

    public static final SprintFragmentRequest resolveFragmentRequest(SprintSDK sprintSDK, String deeplinkUrl) {
        Intrinsics.checkNotNullParameter(sprintSDK, "<this>");
        Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
        SprintModel modelOrNull = parseModelOrNull(deeplinkUrl);
        if (modelOrNull == null) {
            return null;
        }
        return resolveFragmentRequest(sprintSDK, SprintModelParcelable.INSTANCE.fromSprintModel(modelOrNull));
    }

    public static final Fragment createFragment(SprintSDK sprintSDK, SprintModelParcelable model) {
        Intrinsics.checkNotNullParameter(sprintSDK, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        return SprintAndroidPresentationHooksKt.createSprintFragmentForPresentation(model);
    }

    public static final SprintFragmentRequest resolveFragmentRequest(SprintSDK sprintSDK, SprintModelParcelable model) {
        Intrinsics.checkNotNullParameter(sprintSDK, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        Fragment fragmentCreateSprintFragmentForPresentation = SprintAndroidPresentationHooksKt.createSprintFragmentForPresentation(model);
        Bundle arguments = fragmentCreateSprintFragmentForPresentation.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
            arguments.putParcelable(SprintFragment.ARG_MODEL, model);
        }
        return new SprintFragmentRequest(fragmentCreateSprintFragmentForPresentation.getClass(), arguments, model.getExtras().get("screen"));
    }
}
