package com.paytm.sprint.sdk;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B+\b\u0000\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0019\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/paytm/sprint/sdk/SprintFragmentRequest;", "", "fragmentClass", "Ljava/lang/Class;", "Landroidx/fragment/app/Fragment;", "arguments", "Landroid/os/Bundle;", "screenTag", "", "<init>", "(Ljava/lang/Class;Landroid/os/Bundle;Ljava/lang/String;)V", "getFragmentClass", "()Ljava/lang/Class;", "getArguments", "()Landroid/os/Bundle;", "getScreenTag", "()Ljava/lang/String;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintFragmentRequest {
    public static final int $stable = 8;
    private final Bundle arguments;
    private final Class<? extends Fragment> fragmentClass;
    private final String screenTag;

    public SprintFragmentRequest(Class<? extends Fragment> fragmentClass, Bundle arguments, String str) {
        Intrinsics.checkNotNullParameter(fragmentClass, "fragmentClass");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.fragmentClass = fragmentClass;
        this.arguments = arguments;
        this.screenTag = str;
    }

    public final Bundle getArguments() {
        return this.arguments;
    }

    public final Class<? extends Fragment> getFragmentClass() {
        return this.fragmentClass;
    }

    public final String getScreenTag() {
        return this.screenTag;
    }
}
