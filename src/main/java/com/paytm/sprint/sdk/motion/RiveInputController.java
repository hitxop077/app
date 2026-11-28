package com.paytm.sprint.sdk.motion;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/motion/RiveInputController;", "", "applyInput", "", "input", "", "value", "stateMachine", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RiveInputController {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void applyInput$default(RiveInputController riveInputController, String str, String str2, String str3, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyInput");
            }
            if ((i10 & 4) != 0) {
                str3 = null;
            }
            riveInputController.applyInput(str, str2, str3);
        }
    }

    void applyInput(String input, String value, String stateMachine);
}
