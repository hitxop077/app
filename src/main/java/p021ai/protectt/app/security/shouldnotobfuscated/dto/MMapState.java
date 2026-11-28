package p021ai.protectt.app.security.shouldnotobfuscated.dto;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.YEvqLi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b0\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001Bs\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b¢\u0006\u0002\u0010\u000fJ\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\bHÆ\u0003J\t\u00101\u001a\u00020\bHÆ\u0003J\t\u00102\u001a\u00020\bHÆ\u0003J\t\u00103\u001a\u00020\bHÆ\u0003J\t\u00104\u001a\u00020\bHÆ\u0003Jw\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\bHÆ\u0001J\u0013\u00106\u001a\u00020\u00032\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\bHÖ\u0001R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u000e\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R\u001a\u0010\f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\u0013R\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010\u0019¨\u0006;"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/MMapState;", "", "jniCalled", "", "mmapCreated", "writeCompleted", "readCompleted", "createTimeUs", "", "lib2ResolveUs", "lib2WriteUs", "readTimeUs", "loadedFlags", "readValue", "exception", "(ZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCreateTimeUs", "()Ljava/lang/String;", "setCreateTimeUs", "(Ljava/lang/String;)V", "getException", "setException", "getJniCalled", "()Z", "setJniCalled", "(Z)V", "getLib2ResolveUs", "setLib2ResolveUs", "getLib2WriteUs", "setLib2WriteUs", "getLoadedFlags", "setLoadedFlags", "getMmapCreated", "setMmapCreated", "getReadCompleted", "setReadCompleted", "getReadTimeUs", "setReadTimeUs", "getReadValue", "setReadValue", "getWriteCompleted", "setWriteCompleted", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class MMapState {
    private String createTimeUs;
    private String exception;
    private boolean jniCalled;
    private String lib2ResolveUs;
    private String lib2WriteUs;
    private String loadedFlags;
    private boolean mmapCreated;
    private boolean readCompleted;
    private String readTimeUs;
    private String readValue;
    private boolean writeCompleted;

    public MMapState() {
        this(false, false, false, false, null, null, null, null, null, null, null, 2047, null);
    }

    public static /* synthetic */ MMapState copy$default(MMapState mMapState, boolean z10, boolean z11, boolean z12, boolean z13, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = mMapState.jniCalled;
        }
        if ((i10 & 2) != 0) {
            z11 = mMapState.mmapCreated;
        }
        if ((i10 & 4) != 0) {
            z12 = mMapState.writeCompleted;
        }
        if ((i10 & 8) != 0) {
            z13 = mMapState.readCompleted;
        }
        if ((i10 & 16) != 0) {
            str = mMapState.createTimeUs;
        }
        if ((i10 & 32) != 0) {
            str2 = mMapState.lib2ResolveUs;
        }
        if ((i10 & 64) != 0) {
            str3 = mMapState.lib2WriteUs;
        }
        if ((i10 & 128) != 0) {
            str4 = mMapState.readTimeUs;
        }
        if ((i10 & 256) != 0) {
            str5 = mMapState.loadedFlags;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str6 = mMapState.readValue;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str7 = mMapState.exception;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        String str12 = str2;
        String str13 = str3;
        String str14 = str;
        boolean z14 = z12;
        return mMapState.copy(z10, z11, z14, z13, str14, str12, str13, str10, str11, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getJniCalled() {
        return this.jniCalled;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getReadValue() {
        return this.readValue;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getException() {
        return this.exception;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getMmapCreated() {
        return this.mmapCreated;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getWriteCompleted() {
        return this.writeCompleted;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getReadCompleted() {
        return this.readCompleted;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCreateTimeUs() {
        return this.createTimeUs;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLib2ResolveUs() {
        return this.lib2ResolveUs;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLib2WriteUs() {
        return this.lib2WriteUs;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getReadTimeUs() {
        return this.readTimeUs;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLoadedFlags() {
        return this.loadedFlags;
    }

    public final MMapState copy(boolean jniCalled, boolean mmapCreated, boolean writeCompleted, boolean readCompleted, String createTimeUs, String lib2ResolveUs, String lib2WriteUs, String readTimeUs, String loadedFlags, String readValue, String exception) {
        Intrinsics.checkNotNullParameter(createTimeUs, "createTimeUs");
        Intrinsics.checkNotNullParameter(lib2ResolveUs, "lib2ResolveUs");
        Intrinsics.checkNotNullParameter(lib2WriteUs, "lib2WriteUs");
        Intrinsics.checkNotNullParameter(readTimeUs, "readTimeUs");
        Intrinsics.checkNotNullParameter(loadedFlags, "loadedFlags");
        Intrinsics.checkNotNullParameter(readValue, "readValue");
        Intrinsics.checkNotNullParameter(exception, "exception");
        return new MMapState(jniCalled, mmapCreated, writeCompleted, readCompleted, createTimeUs, lib2ResolveUs, lib2WriteUs, readTimeUs, loadedFlags, readValue, exception);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MMapState)) {
            return false;
        }
        MMapState mMapState = (MMapState) other;
        return this.jniCalled == mMapState.jniCalled && this.mmapCreated == mMapState.mmapCreated && this.writeCompleted == mMapState.writeCompleted && this.readCompleted == mMapState.readCompleted && Intrinsics.areEqual(this.createTimeUs, mMapState.createTimeUs) && Intrinsics.areEqual(this.lib2ResolveUs, mMapState.lib2ResolveUs) && Intrinsics.areEqual(this.lib2WriteUs, mMapState.lib2WriteUs) && Intrinsics.areEqual(this.readTimeUs, mMapState.readTimeUs) && Intrinsics.areEqual(this.loadedFlags, mMapState.loadedFlags) && Intrinsics.areEqual(this.readValue, mMapState.readValue) && Intrinsics.areEqual(this.exception, mMapState.exception);
    }

    public final String getCreateTimeUs() {
        return this.createTimeUs;
    }

    public final String getException() {
        return this.exception;
    }

    public final boolean getJniCalled() {
        return this.jniCalled;
    }

    public final String getLib2ResolveUs() {
        return this.lib2ResolveUs;
    }

    public final String getLib2WriteUs() {
        return this.lib2WriteUs;
    }

    public final String getLoadedFlags() {
        return this.loadedFlags;
    }

    public final boolean getMmapCreated() {
        return this.mmapCreated;
    }

    public final boolean getReadCompleted() {
        return this.readCompleted;
    }

    public final String getReadTimeUs() {
        return this.readTimeUs;
    }

    public final String getReadValue() {
        return this.readValue;
    }

    public final boolean getWriteCompleted() {
        return this.writeCompleted;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public int hashCode() {
        boolean z10 = this.jniCalled;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int i10 = r10 * 31;
        boolean z11 = this.mmapCreated;
        ?? r11 = z11;
        if (z11) {
            r11 = 1;
        }
        int i11 = (i10 + r11) * 31;
        boolean z12 = this.writeCompleted;
        ?? r12 = z12;
        if (z12) {
            r12 = 1;
        }
        int i12 = (i11 + r12) * 31;
        boolean z13 = this.readCompleted;
        return this.exception.hashCode() + YEvqLi.ihueSqAL(this.readValue, YEvqLi.ihueSqAL(this.loadedFlags, YEvqLi.ihueSqAL(this.readTimeUs, YEvqLi.ihueSqAL(this.lib2WriteUs, YEvqLi.ihueSqAL(this.lib2ResolveUs, YEvqLi.ihueSqAL(this.createTimeUs, (i12 + (z13 ? 1 : z13)) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final void setCreateTimeUs(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.createTimeUs = str;
    }

    public final void setException(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.exception = str;
    }

    public final void setJniCalled(boolean z10) {
        this.jniCalled = z10;
    }

    public final void setLib2ResolveUs(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lib2ResolveUs = str;
    }

    public final void setLib2WriteUs(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lib2WriteUs = str;
    }

    public final void setLoadedFlags(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.loadedFlags = str;
    }

    public final void setMmapCreated(boolean z10) {
        this.mmapCreated = z10;
    }

    public final void setReadCompleted(boolean z10) {
        this.readCompleted = z10;
    }

    public final void setReadTimeUs(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.readTimeUs = str;
    }

    public final void setReadValue(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.readValue = str;
    }

    public final void setWriteCompleted(boolean z10) {
        this.writeCompleted = z10;
    }

    public String toString() {
        return "MMapState(jniCalled=" + this.jniCalled + ", mmapCreated=" + this.mmapCreated + ", writeCompleted=" + this.writeCompleted + ", readCompleted=" + this.readCompleted + ", createTimeUs=" + this.createTimeUs + ", lib2ResolveUs=" + this.lib2ResolveUs + ", lib2WriteUs=" + this.lib2WriteUs + ", readTimeUs=" + this.readTimeUs + ", loadedFlags=" + this.loadedFlags + ", readValue=" + this.readValue + ", exception=" + this.exception + ")";
    }

    public MMapState(boolean z10, boolean z11, boolean z12, boolean z13, String createTimeUs, String lib2ResolveUs, String lib2WriteUs, String readTimeUs, String loadedFlags, String readValue, String exception) {
        Intrinsics.checkNotNullParameter(createTimeUs, "createTimeUs");
        Intrinsics.checkNotNullParameter(lib2ResolveUs, "lib2ResolveUs");
        Intrinsics.checkNotNullParameter(lib2WriteUs, "lib2WriteUs");
        Intrinsics.checkNotNullParameter(readTimeUs, "readTimeUs");
        Intrinsics.checkNotNullParameter(loadedFlags, "loadedFlags");
        Intrinsics.checkNotNullParameter(readValue, "readValue");
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.jniCalled = z10;
        this.mmapCreated = z11;
        this.writeCompleted = z12;
        this.readCompleted = z13;
        this.createTimeUs = createTimeUs;
        this.lib2ResolveUs = lib2ResolveUs;
        this.lib2WriteUs = lib2WriteUs;
        this.readTimeUs = readTimeUs;
        this.loadedFlags = loadedFlags;
        this.readValue = readValue;
        this.exception = exception;
    }

    public /* synthetic */ MMapState(boolean z10, boolean z11, boolean z12, boolean z13, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? false : z13, (i10 & 16) != 0 ? "0" : str, (i10 & 32) != 0 ? "0" : str2, (i10 & 64) != 0 ? "0" : str3, (i10 & 128) != 0 ? "0" : str4, (i10 & 256) != 0 ? "0" : str5, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "" : str6, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "none" : str7);
    }
}
