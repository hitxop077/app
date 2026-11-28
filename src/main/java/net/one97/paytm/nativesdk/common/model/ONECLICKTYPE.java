package net.one97.paytm.nativesdk.common.model;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Retention(RetentionPolicy.SOURCE)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/ONECLICKTYPE;", "", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface ONECLICKTYPE {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int ENROLLMENT_DEAD = 103;
    public static final int ENROLLMENT_FAILED = 102;
    public static final int ENROLLMENT_LIVE = 105;
    public static final int ENROLLMENT_LIVE_STEP_UP = 104;
    public static final int ENROLLMENT_NOT_REQUESTED = 100;
    public static final int ENROLLMENT_SUCCESS = 101;
    public static final int UNKNOWN = 106;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/ONECLICKTYPE$Companion;", "", "<init>", "()V", "ENROLLMENT_NOT_REQUESTED", "", "ENROLLMENT_SUCCESS", "ENROLLMENT_FAILED", "ENROLLMENT_DEAD", "ENROLLMENT_LIVE_STEP_UP", "ENROLLMENT_LIVE", "UNKNOWN", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int ENROLLMENT_DEAD = 103;
        public static final int ENROLLMENT_FAILED = 102;
        public static final int ENROLLMENT_LIVE = 105;
        public static final int ENROLLMENT_LIVE_STEP_UP = 104;
        public static final int ENROLLMENT_NOT_REQUESTED = 100;
        public static final int ENROLLMENT_SUCCESS = 101;
        public static final int UNKNOWN = 106;

        private Companion() {
        }
    }
}
