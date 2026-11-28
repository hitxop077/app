package net.one97.paytm.cllibsdk.helper;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0005J\n\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0007R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lnet/one97/paytm/cllibsdk/helper/CllibSdkAppCommunicator;", "", "<init>", "()V", "iCllibSdkListener", "Lnet/one97/paytm/cllibsdk/helper/ICllibSdkListener;", "getICllibSdkListener", "()Lnet/one97/paytm/cllibsdk/helper/ICllibSdkListener;", "setICllibSdkListener", "(Lnet/one97/paytm/cllibsdk/helper/ICllibSdkListener;)V", "init", "", "getClibListener", "cl-lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CllibSdkAppCommunicator {
    public static final CllibSdkAppCommunicator INSTANCE = new CllibSdkAppCommunicator();
    private static ICllibSdkListener iCllibSdkListener;

    private CllibSdkAppCommunicator() {
    }

    @JvmStatic
    public static final ICllibSdkListener getClibListener() {
        return iCllibSdkListener;
    }

    public final ICllibSdkListener getICllibSdkListener() {
        return iCllibSdkListener;
    }

    public final void init(ICllibSdkListener iCllibSdkListener2) {
        Intrinsics.checkNotNullParameter(iCllibSdkListener2, "iCllibSdkListener");
        iCllibSdkListener = iCllibSdkListener2;
    }

    public final void setICllibSdkListener(ICllibSdkListener iCllibSdkListener2) {
        iCllibSdkListener = iCllibSdkListener2;
    }
}
