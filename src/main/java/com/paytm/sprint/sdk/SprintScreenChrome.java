package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tB'\b\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\nJ*\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0007J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/SprintScreenChrome;", "", "pageBackground", "", OAuthDataProviderImpl.IS_DARK_MODE, "", "pageBackgroundCandidate", "pageBackgroundSource", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;ZLjava/lang/String;)V", "getPageBackground", "()Ljava/lang/String;", "()Z", "getPageBackgroundCandidate", "getPageBackgroundSource", "copy", "component1", "component2", "component3", "component4", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SprintScreenChrome {
    public static final int $stable = 0;
    private final boolean isDarkMode;
    private final String pageBackground;
    private final String pageBackgroundCandidate;
    private final String pageBackgroundSource;

    public SprintScreenChrome(String str, boolean z10, String str2, String str3) {
        this.pageBackground = str;
        this.isDarkMode = z10;
        this.pageBackgroundCandidate = str2;
        this.pageBackgroundSource = str3;
    }

    public static /* synthetic */ SprintScreenChrome copy$default(SprintScreenChrome sprintScreenChrome, String str, boolean z10, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = sprintScreenChrome.pageBackground;
        }
        if ((i10 & 2) != 0) {
            z10 = sprintScreenChrome.isDarkMode;
        }
        if ((i10 & 4) != 0) {
            str2 = sprintScreenChrome.pageBackgroundCandidate;
        }
        if ((i10 & 8) != 0) {
            str3 = sprintScreenChrome.pageBackgroundSource;
        }
        return sprintScreenChrome.copy(str, z10, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageBackground() {
        return this.pageBackground;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsDarkMode() {
        return this.isDarkMode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPageBackgroundCandidate() {
        return this.pageBackgroundCandidate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPageBackgroundSource() {
        return this.pageBackgroundSource;
    }

    public final SprintScreenChrome copy(String pageBackground, boolean isDarkMode, String pageBackgroundCandidate, String pageBackgroundSource) {
        return new SprintScreenChrome(pageBackground, isDarkMode, pageBackgroundCandidate, pageBackgroundSource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SprintScreenChrome)) {
            return false;
        }
        SprintScreenChrome sprintScreenChrome = (SprintScreenChrome) other;
        return Intrinsics.areEqual(this.pageBackground, sprintScreenChrome.pageBackground) && this.isDarkMode == sprintScreenChrome.isDarkMode && Intrinsics.areEqual(this.pageBackgroundCandidate, sprintScreenChrome.pageBackgroundCandidate) && Intrinsics.areEqual(this.pageBackgroundSource, sprintScreenChrome.pageBackgroundSource);
    }

    public final String getPageBackground() {
        return this.pageBackground;
    }

    public final String getPageBackgroundCandidate() {
        return this.pageBackgroundCandidate;
    }

    public final String getPageBackgroundSource() {
        return this.pageBackgroundSource;
    }

    public int hashCode() {
        String str = this.pageBackground;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isDarkMode)) * 31;
        String str2 = this.pageBackgroundCandidate;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pageBackgroundSource;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final boolean isDarkMode() {
        return this.isDarkMode;
    }

    public String toString() {
        return "SprintScreenChrome(pageBackground=" + this.pageBackground + ", isDarkMode=" + this.isDarkMode + ", pageBackgroundCandidate=" + this.pageBackgroundCandidate + ", pageBackgroundSource=" + this.pageBackgroundSource + ")";
    }

    public static /* synthetic */ SprintScreenChrome copy$default(SprintScreenChrome sprintScreenChrome, String str, boolean z10, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = sprintScreenChrome.pageBackground;
        }
        if ((i10 & 2) != 0) {
            z10 = sprintScreenChrome.isDarkMode;
        }
        if ((i10 & 4) != 0) {
            str2 = sprintScreenChrome.pageBackgroundCandidate;
        }
        return sprintScreenChrome.copy(str, z10, str2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility only")
    public final /* synthetic */ SprintScreenChrome copy(String pageBackground, boolean isDarkMode, String pageBackgroundCandidate) {
        return copy$default(this, pageBackground, isDarkMode, pageBackgroundCandidate, null, 8, null);
    }

    public /* synthetic */ SprintScreenChrome(String str, boolean z10, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z10, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3);
    }

    public /* synthetic */ SprintScreenChrome(String str, boolean z10, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z10, (i10 & 4) != 0 ? null : str2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility only")
    public /* synthetic */ SprintScreenChrome(String str, boolean z10, String str2) {
        this(str, z10, str2, null);
    }
}
